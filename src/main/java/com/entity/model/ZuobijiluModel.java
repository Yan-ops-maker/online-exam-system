package com.entity.model;

import com.entity.ZuobijiluEntity;

import com.baomidou.mybatisplus.annotations.TableName;
import java.util.Date;
import org.springframework.format.annotation.DateTimeFormat;

import com.fasterxml.jackson.annotation.JsonFormat;
import java.io.Serializable;
 

/**
 * 作弊记录
 * 接收传参的实体类  
 *（实际开发中配合移动端接口开发手动去掉些没用的字段， 后端一般用entity就够用了） 
 * 取自ModelAndView 的model名称
 * @author 
 * @email 
 * @date 2025-05-13 12:01:06
 */
public class ZuobijiluModel  implements Serializable {
	private static final long serialVersionUID = 1L;

	 			
	/**
	 * 作弊照片
	 */
	
	private String zuobizhaopian;
		
	/**
	 * 作弊行为
	 */
	
	private String zuobixingwei;
		
	/**
	 * 记录时间
	 */
		
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat 
	private Date jilushijian;
		
	/**
	 * 处理详情
	 */
	
	private String chulixiangqing;
		
	/**
	 * 教师工号
	 */
	
	private String jiaoshigonghao;
		
	/**
	 * 学生账号
	 */
	
	private String xueshengzhanghao;
				
	
	/**
	 * 设置：作弊照片
	 */
	 
	public void setZuobizhaopian(String zuobizhaopian) {
		this.zuobizhaopian = zuobizhaopian;
	}
	
	/**
	 * 获取：作弊照片
	 */
	public String getZuobizhaopian() {
		return zuobizhaopian;
	}
				
	
	/**
	 * 设置：作弊行为
	 */
	 
	public void setZuobixingwei(String zuobixingwei) {
		this.zuobixingwei = zuobixingwei;
	}
	
	/**
	 * 获取：作弊行为
	 */
	public String getZuobixingwei() {
		return zuobixingwei;
	}
				
	
	/**
	 * 设置：记录时间
	 */
	 
	public void setJilushijian(Date jilushijian) {
		this.jilushijian = jilushijian;
	}
	
	/**
	 * 获取：记录时间
	 */
	public Date getJilushijian() {
		return jilushijian;
	}
				
	
	/**
	 * 设置：处理详情
	 */
	 
	public void setChulixiangqing(String chulixiangqing) {
		this.chulixiangqing = chulixiangqing;
	}
	
	/**
	 * 获取：处理详情
	 */
	public String getChulixiangqing() {
		return chulixiangqing;
	}
				
	
	/**
	 * 设置：教师工号
	 */
	 
	public void setJiaoshigonghao(String jiaoshigonghao) {
		this.jiaoshigonghao = jiaoshigonghao;
	}
	
	/**
	 * 获取：教师工号
	 */
	public String getJiaoshigonghao() {
		return jiaoshigonghao;
	}
				
	
	/**
	 * 设置：学生账号
	 */
	 
	public void setXueshengzhanghao(String xueshengzhanghao) {
		this.xueshengzhanghao = xueshengzhanghao;
	}
	
	/**
	 * 获取：学生账号
	 */
	public String getXueshengzhanghao() {
		return xueshengzhanghao;
	}
			
}
