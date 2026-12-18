package com.controller;

import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.text.ParseException;
import java.util.*;
import java.lang.*;
import java.math.*;
import java.util.stream.Collectors;
import javax.servlet.http.HttpServletRequest;
import com.utils.ValidatorUtils;
import com.utils.DeSensUtil;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.annotation.IgnoreAuth;

import com.entity.ZuobijiluEntity;
import com.entity.view.ZuobijiluView;

import com.service.ZuobijiluService;
import com.service.TokenService;
import com.utils.PageUtils;
import com.utils.R;
import com.utils.MPUtil;
import com.utils.MapUtils;
import com.utils.CommonUtil;
import java.io.IOException;

/**
 * 作弊记录
 * 后端接口
 * @author 
 * @email 
 * @date 2025-05-13 12:01:06
 */
@RestController
@RequestMapping("/zuobijilu")
public class ZuobijiluController {
    @Autowired
    private ZuobijiluService zuobijiluService;






    



    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,ZuobijiluEntity zuobijilu,
		HttpServletRequest request){
		String tableName = request.getSession().getAttribute("tableName").toString();
		if(tableName.equals("jiaoshi")) {
			zuobijilu.setJiaoshigonghao((String)request.getSession().getAttribute("username"));
		}
		if(tableName.equals("xuesheng")) {
			zuobijilu.setXueshengzhanghao((String)request.getSession().getAttribute("username"));
		}
        //设置查询条件
        EntityWrapper<ZuobijiluEntity> ew = new EntityWrapper<ZuobijiluEntity>();


        //查询结果
		PageUtils page = zuobijiluService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, zuobijilu), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }
    
    /**
     * 前台列表
     */
	@IgnoreAuth
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params,ZuobijiluEntity zuobijilu, 
		HttpServletRequest request){
        //设置查询条件
        EntityWrapper<ZuobijiluEntity> ew = new EntityWrapper<ZuobijiluEntity>();

        //查询结果
		PageUtils page = zuobijiluService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, zuobijilu), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }



	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( ZuobijiluEntity zuobijilu){
       	EntityWrapper<ZuobijiluEntity> ew = new EntityWrapper<ZuobijiluEntity>();
      	ew.allEq(MPUtil.allEQMapPre( zuobijilu, "zuobijilu")); 
        return R.ok().put("data", zuobijiluService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(ZuobijiluEntity zuobijilu){
        EntityWrapper< ZuobijiluEntity> ew = new EntityWrapper< ZuobijiluEntity>();
 		ew.allEq(MPUtil.allEQMapPre( zuobijilu, "zuobijilu")); 
		ZuobijiluView zuobijiluView =  zuobijiluService.selectView(ew);
		return R.ok("查询作弊记录成功").put("data", zuobijiluView);
    }
	
    /**
     * 后台详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        ZuobijiluEntity zuobijilu = zuobijiluService.selectById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(zuobijilu,deSens);
        return R.ok().put("data", zuobijilu);
    }

    /**
     * 前台详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        ZuobijiluEntity zuobijilu = zuobijiluService.selectById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(zuobijilu,deSens);
        return R.ok().put("data", zuobijilu);
    }
    



    /**
     * 后台保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody ZuobijiluEntity zuobijilu, HttpServletRequest request){
        //ValidatorUtils.validateEntity(zuobijilu);
        zuobijiluService.insert(zuobijilu);
        return R.ok().put("data",zuobijilu.getId());
    }
    
    /**
     * 前台保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody ZuobijiluEntity zuobijilu, HttpServletRequest request){
        //ValidatorUtils.validateEntity(zuobijilu);
        zuobijiluService.insert(zuobijilu);
        return R.ok().put("data",zuobijilu.getId());
    }





    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    public R update(@RequestBody ZuobijiluEntity zuobijilu, HttpServletRequest request){
        //ValidatorUtils.validateEntity(zuobijilu);
        //全部更新
        zuobijiluService.updateById(zuobijilu);
        return R.ok();
    }



    

    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        zuobijiluService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }
    








}
