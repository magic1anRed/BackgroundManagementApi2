package cn.magic.backgroundmanagement.service;

import cn.magic.backgroundmanagement.entity.LoginlogEntity;
import cn.magic.backgroundmanagement.entity.proxy.LoginlogEntityProxy;
import cn.magic.backgroundmanagement.utils.R;
import com.easy.query.api.proxy.client.EasyEntityQuery;
import com.easy.query.core.api.pagination.EasyPageResult;
import com.easy.query.solon.annotation.Db;
import org.noear.solon.annotation.Component;

import javax.xml.stream.events.StartDocument;

@Component
public class LoginlogService {

    @Db
    private EasyEntityQuery easyEntityQuery;

    public R list(String address,Long startTime,Long endTime,Integer currentPage,Integer pageSize){
        EasyPageResult<LoginlogEntity> pageResult = easyEntityQuery.queryable(LoginlogEntity.class)
                .include(LoginlogEntityProxy::user)
                .where(u -> {
                    u.address().like(address);
                    u.timestamp().gt(startTime);
                    u.timestamp().lt(endTime);
                }).toPageResult(currentPage, pageSize);
        return R.ok("查询登录日志成功",pageResult);
    }

    public R delete(Integer id){
        easyEntityQuery.deletable(LoginlogEntity.class)
                .where(u -> u.id().eq(id))
                .allowDeleteStatement(true)
                .executeRows();
        return R.ok("删除登录日志成功");
    }

    public R deleteAll(){
        easyEntityQuery.deletable(LoginlogEntity.class)
                .where(o -> o.isNotNull(true))
                .allowDeleteStatement(true)
                .executeRows();
        return R.ok("删除所有登录日志成功");
    }
}
