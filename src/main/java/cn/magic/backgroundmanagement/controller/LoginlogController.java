package cn.magic.backgroundmanagement.controller;


import cn.magic.backgroundmanagement.service.LoginlogService;
import cn.magic.backgroundmanagement.utils.R;
import org.noear.solon.annotation.Controller;
import org.noear.solon.annotation.Get;
import org.noear.solon.annotation.Inject;
import org.noear.solon.annotation.Mapping;

@Controller
@Mapping("/system/Loginlog")
public class LoginlogController {

    @Inject
    private LoginlogService loginlogService;

    @Get
    @Mapping("/list")
    public R list(String address, Long startTime, Long endTime, Integer currentPage, Integer pageSize) {
        return loginlogService.list(address,startTime,endTime,currentPage,pageSize);
    }

}
