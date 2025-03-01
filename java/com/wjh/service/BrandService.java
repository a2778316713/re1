package com.wjh.service;

import com.wjh.pojo.Brand;
import com.wjh.pojo.PageBean;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface BrandService {

    List<Brand> selectAll();
    void add(Brand brand);
    void deleteByIds(int [] ids);
    void delete(int id);
    PageBean<Brand> selectByPage(int currentPage,int pageSize);
    PageBean<Brand> selectByPageAndCondition(int currentPage,int pageSize,Brand brand);
    void updateById(Brand brand);
}
