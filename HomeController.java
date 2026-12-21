// Добавьте package и импорт своих Repository.
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
@RequiredArgsConstructor
public class HomeController {
    private final CounterpartyRepository counterpartyRepository;
    private final ItemRepository itemRepository;
    private final PriceRepository priceRepository;
    private final OrderRepository orderRepository;
    private final SpecificationRepository specificationRepository;
    private final ProductionRepository productionRepository;
    private final OrderItemRepository orderItemRepository;
    private final SpecificationItemRepository specificationItemRepository;
    private final ProductionProductRepository productionProductRepository;
    private final ProductionMaterialRepository productionMaterialRepository;

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("counterparties", counterpartyRepository.count());
        model.addAttribute("items", itemRepository.count());
        model.addAttribute("prices", priceRepository.count());
        model.addAttribute("orders", orderRepository.count());
        model.addAttribute("specifications", specificationRepository.count());
        model.addAttribute("production", productionRepository.count());
        model.addAttribute("orderItems", orderItemRepository.count());
        model.addAttribute("specificationItems", specificationItemRepository.count());
        model.addAttribute("productionProducts", productionProductRepository.count());
        model.addAttribute("productionMaterials", productionMaterialRepository.count());
        return "index";
    }
}
