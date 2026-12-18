package com.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.utils.PageUtils;
import com.entity.ZuobijiluEntity;
import java.util.List;
import java.util.Map;
import com.entity.vo.ZuobijiluVO;
import org.apache.ibatis.annotations.Param;
import com.entity.view.ZuobijiluView;


/**
 * 作弊记录
 *
 * @author 
 * @email 
 * @date 2025-05-13 12:01:06
 */
public interface ZuobijiluService extends IService<ZuobijiluEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<ZuobijiluVO> selectListVO(Wrapper<ZuobijiluEntity> wrapper);
   	
   	ZuobijiluVO selectVO(@Param("ew") Wrapper<ZuobijiluEntity> wrapper);
   	
   	List<ZuobijiluView> selectListView(Wrapper<ZuobijiluEntity> wrapper);
   	
   	ZuobijiluView selectView(@Param("ew") Wrapper<ZuobijiluEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<ZuobijiluEntity> wrapper);

   	

}

