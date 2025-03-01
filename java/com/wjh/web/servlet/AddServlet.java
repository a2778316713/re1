package com.wjh.web.servlet;

import com.alibaba.fastjson.JSON;
import com.wjh.pojo.Brand;
import com.wjh.service.BrandService;
import com.wjh.service.impl.BrandServiceImpl;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.BufferedReader;
import java.io.IOException;
import java.util.List;
import com.alibaba.fastjson.JSON;

@WebServlet("/addServlet")
public class AddServlet extends HttpServlet {

    private BrandService brandService = new BrandServiceImpl();
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        //接收品牌数据
        BufferedReader br = req.getReader();
        String params = br.readLine();//json字符串
        //json转为brand对象
        Brand brand = JSON.parseObject(params, Brand.class);
        //调用service
        brandService.add(brand);
        //响应成功标识
        resp.getWriter().write("success");
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        this.doGet(req,resp);
    }
}
