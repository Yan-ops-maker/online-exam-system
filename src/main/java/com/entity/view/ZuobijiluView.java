package com.entity.view;

import com.entity.ZuobijiluEntity;

import com.baomidou.mybatisplus.annotations.TableName;
import org.apache.commons.beanutils.BeanUtils;
import java.lang.reflect.InvocationTargetException;
import java.math.BigDecimal;

import java.io.Serializable;
import com.utils.EncryptUtil;
 

/**
 * 作弊记录
 * 后端返回视图实体辅助类   
 * （通常后端关联的表或者自定义的字段需要返回使用）
 * @author 
 * @email 
 * @date 2025-05-13 12:01:06
 */
@TableName("zuobijilu")
public class ZuobijiluView  extends ZuobijiluEntity implements Serializable {
	private static final long serialVersionUID = 1L;

	public ZuobijiluView(){
	}
 
 	public ZuobijiluView(ZuobijiluEntity zuobijiluEntity){
 	try {
			BeanUtils.copyProperties(this, zuobijiluEntity);
		} catch (IllegalAccessException | InvocationTargetException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
 		
	}


}
