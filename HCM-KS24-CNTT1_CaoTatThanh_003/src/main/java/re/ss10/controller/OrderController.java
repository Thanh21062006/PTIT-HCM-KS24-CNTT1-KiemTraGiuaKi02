package re.ss10.controller;

import jakarta.validation.Valid;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import re.ss10.model.Order;
import re.ss10.service.OrderService;

import java.time.LocalDate;
import java.util.List;

@Controller
@RequestMapping("/orders")
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
@RequiredArgsConstructor
public class OrderController {

    OrderService orderService;

    @GetMapping
    public String list(Model model,
                       @RequestParam(value = "keyword", required = false) String keyword) {

        List<Order> orders = (keyword != null && !keyword.isEmpty())
                ? orderService.search(keyword)
                : orderService.findAll();

        model.addAttribute("orders", orders);
        model.addAttribute("keyword", keyword);

        return "list";
    }

    @GetMapping("/create")
    public String showCreateForm(Model model) {
        model.addAttribute("order", new Order());
        return "form";
    }

    @PostMapping("/create")
    public String create(@Valid @ModelAttribute("order") Order order,
                         BindingResult result,
                         Model model) {

        // VALIDATION
        if (orderService.existsByOrderCode(order.getOrderCode())) {
            result.rejectValue("orderCode", "error", "Mã đơn đã tồn tại");
        }

        if (order.getTotalAmount() <= 0) {
            result.rejectValue("totalAmount", "error", "Phải > 0");
        }

//        if (order.getOrderDate().isAfter(LocalDate.now())) {
//            result.rejectValue("orderDate", "error", "Không được là tương lai");
//        }

        if (result.hasErrors()) {
            return "form";
        }

        orderService.save(order);
        return "redirect:/orders";
    }

    @GetMapping("/edit/{id}")
    public String edit(@PathVariable Long id, Model model) {
        model.addAttribute("order", orderService.findById(id));
        return "form";
    }

    @PostMapping("/edit")
    public String update(@ModelAttribute Order order) {
        orderService.update(order);
        return "redirect:/orders";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        orderService.delete(id);
        return "redirect:/orders";
    }
}
