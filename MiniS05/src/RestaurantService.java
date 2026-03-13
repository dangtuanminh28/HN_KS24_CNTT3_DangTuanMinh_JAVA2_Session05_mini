import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class RestaurantService {
    private List<MenuItem> menu = new ArrayList<>();

    public void addMenu(MenuItem item) {
        menu.add(item);
    }

    public List<MenuItem> findMenuPrice(double min, double max) {
        return menu.stream()
                .filter(item -> item.calculatePrice() >= min && item.calculatePrice() <= max)
                .collect(Collectors.toList());
    }

    public Optional<MenuItem> findMenuId(String id) {
        return menu.stream()
                .filter(item -> item.getId().equals(id))
                .findFirst();
    }

    public double totalPrice(List<MenuItem> soldItems) {
        return soldItems.stream()
                .mapToDouble(MenuItem::calculatePrice)
                .sum();
    }
}