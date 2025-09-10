import javax.servlet.http.*;
import javax.servlet.annotation.WebServlet;
import java.awt.*;
import java.io.*;
import java.util.*;
import java.util.List;

import com.google.gson.Gson;

@WebServlet("/index")
public class MenuController extends HttpServlet {
    private static final MenuService menuService = new MenuService();
    private final Gson gson = new Gson();

    /*
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws IOException {
        resp.setContentType("application/json; charset=UTF-8");
        String json = gson.toJson(products);
        resp.getWriter().write(json);
    }
*/
    //메뉴 등록 요청
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse resp)
            throws IOException {

        // 한글 요청 처리
        request.setCharacterEncoding("UTF-8");
        //resp.setContentType("application/json; charset=UTF-8");

        // POST 요청으로 들어온 JSON 데이터를 읽기
        BufferedReader reader = request.getReader();
        Menu newMenu = gson.fromJson(reader, Menu.class);

        //newMenu.myString();

        //service에 데이터 저장 요청하기
        menuService.insertMenu(newMenu);
        resp.setStatus(HttpServletResponse.SC_CREATED);
    }
}

