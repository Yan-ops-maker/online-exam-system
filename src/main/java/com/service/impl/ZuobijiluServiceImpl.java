package com.service.impl;

import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.List;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.baomidou.mybatisplus.plugins.Page;
import com.baomidou.mybatisplus.service.impl.ServiceImpl;
import com.utils.PageUtils;
import com.utils.Query;


import com.dao.ZuobijiluDao;
import com.entity.ZuobijiluEntity;
import com.service.ZuobijiluService;
import com.entity.vo.ZuobijiluVO;
import com.entity.view.ZuobijiluView;

@Service("zuobijiluService")
public class ZuobijiluServiceImpl extends ServiceImpl<ZuobijiluDao, ZuobijiluEntity> implements ZuobijiluService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<ZuobijiluEntity> page = this.selectPage(
                new Query<ZuobijiluEntity>(params).getPage(),
                new EntityWrapper<ZuobijiluEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<ZuobijiluEntity> wrapper) {
		  Page<ZuobijiluView> page =new Query<ZuobijiluView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}

    
    @Override
	public List<ZuobijiluVO> selectListVO(Wrapper<ZuobijiluEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public ZuobijiluVO selectVO(Wrapper<ZuobijiluEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<ZuobijiluView> selectListView(Wrapper<ZuobijiluEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public ZuobijiluView selectView(Wrapper<ZuobijiluEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}


}
