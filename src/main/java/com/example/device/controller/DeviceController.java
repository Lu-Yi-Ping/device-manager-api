package com.example.device.controller;

import com.example.device.common.PageResult;
import com.example.device.common.Result;
import com.example.device.entity.Device;
import com.example.device.service.DeviceService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;

@Tag(name = "设备管理", description = "设备的增删改查")
@RestController
@RequestMapping("/devices")
public class DeviceController {

    private final DeviceService deviceService;

    public DeviceController(DeviceService deviceService) {
        this.deviceService = deviceService;
    }
    @GetMapping
    @Operation(summary = "分页查询设备", description = "支持按名称模糊搜索、按状态筛选")
    public Result<PageResult<Device>> page(@RequestParam(defaultValue = "1") int page,
                                           @RequestParam(defaultValue = "5") int size,
                                           @RequestParam(required = false) String keyword,
                                           @RequestParam(required = false) String status) {
        return Result.ok(deviceService.page(page, size, keyword, status));
    }


    @GetMapping("/{id}")
    public Result<Device> getById(@PathVariable Long id) {
        return Result.ok(deviceService.getById(id));
    }

    @PostMapping
    public Result<Long> add(@RequestBody Device device) {
        return Result.ok(deviceService.add(device));
    }

    @PutMapping("/{id}")
    public Result<Void> update(@PathVariable Long id, @RequestBody Device device) {
        deviceService.update(id, device);
        return Result.ok(null);
    }

    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        deviceService.delete(id);
        return Result.ok(null);
    }
}
