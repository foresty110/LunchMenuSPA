import java.util.ArrayList;
import java.util.List;

public class MenuService {
    private static final MenuService instance = new MenuService();

    private List<Menu> menuList = new ArrayList<>();

    private MenuService() {}

    public static MenuService getInstance() {
        return instance;
    }

    public void insertMenu(Menu menu) {
        menuList.add(menu);
    }

    public List<Menu> getMenu() {
        return menuList;
    }

    @Override
    public String toString() {
        return super.toString();
    }
}
