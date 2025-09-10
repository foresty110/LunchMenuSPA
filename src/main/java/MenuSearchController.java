import com.google.gson.Gson;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/list")
public class MenuSearchController extends HttpServlet {

    private static final MenuService menuService = MenuService.getInstance();
    private final Gson gson = new Gson();

    //목록 조회 요청
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws IOException {
        // 한글 요청 처리
        resp.setContentType("application/json; charset=UTF-8");

        //메뉴 목록 출력 요청
        String json = gson.toJson(menuService.getMenu());
        resp.getWriter().write(json);

        //System.out.println("getMenu(): " + menuService.getMenu());
    }

}

