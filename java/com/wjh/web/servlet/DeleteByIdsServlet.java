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

@WebServlet("/deleteByIdsServlet")
public class DeleteByIdsServlet extends HttpServlet {

    private BrandService brandService = new BrandServiceImpl();
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        //接收id数组数据
        BufferedReader br = req.getReader();
        String params = br.readLine();//json字符串
        //json转为int[]
        int[] ids = JSON.parseObject(params, int[].class);
        //调用service
        brandService.deleteByIds(ids);
        //响应成功标识
        resp.getWriter().write("success");
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        this.doGet(req,resp);
    }
}
