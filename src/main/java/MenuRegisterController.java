import javax.servlet.http.*;
import javax.servlet.annotation.WebServlet;
import java.io.*;

import com.google.gson.Gson;

@WebServlet("/index")
public class MenuRegisterController extends HttpServlet {

    private static final MenuService menuService = MenuService.getInstance();
    private final Gson gson = new Gson();

    //메뉴 등록 요청
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse resp)
            throws IOException {

        // 한글 요청 처리
        request.setCharacterEncoding("UTF-8");

        // POST 요청으로 들어온 JSON 데이터를 읽기
        BufferedReader reader = request.getReader();
        Menu newMenu = gson.fromJson(reader, Menu.class);

        //System.out.println("menuService get :" + menuService.toString());

        //service에 데이터 저장 요청하기
        menuService.insertMenu(newMenu);
        resp.setStatus(HttpServletResponse.SC_CREATED);
    }
}
