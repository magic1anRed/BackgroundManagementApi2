package cn.magic.backgroundmanagement.controller;


import cn.magic.backgroundmanagement.service.LoginlogService;
import cn.magic.backgroundmanagement.utils.R;
import org.noear.solon.annotation.*;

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

    @Delete
    @Mapping("/delete")
    public R delete(Integer id) {
        return loginlogService.delete(id);
    }

    @Delete
    @Mapping("/deleteAll")
    public R deleteAll() {
        return loginlogService.deleteAll();
    }
}
