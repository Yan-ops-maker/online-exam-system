package com.dao;

import com.entity.ZuobijiluEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.entity.vo.ZuobijiluVO;
import com.entity.view.ZuobijiluView;


/**
 * 作弊记录
 * 
 * @author 
 * @email 
 * @date 2025-05-13 12:01:06
 */
public interface ZuobijiluDao extends BaseMapper<ZuobijiluEntity> {
	
	List<ZuobijiluVO> selectListVO(@Param("ew") Wrapper<ZuobijiluEntity> wrapper);
	
	ZuobijiluVO selectVO(@Param("ew") Wrapper<ZuobijiluEntity> wrapper);
	
	List<ZuobijiluView> selectListView(@Param("ew") Wrapper<ZuobijiluEntity> wrapper);

	List<ZuobijiluView> selectListView(Pagination page,@Param("ew") Wrapper<ZuobijiluEntity> wrapper);

	
	ZuobijiluView selectView(@Param("ew") Wrapper<ZuobijiluEntity> wrapper);
	

}
