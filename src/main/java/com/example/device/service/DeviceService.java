package com.example.device.service;

import com.example.device.common.PageResult;
import com.example.device.entity.Device;
import com.example.device.exception.BusinessException;
import com.example.device.mapper.DeviceMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DeviceService {
    private final DeviceMapper deviceMapper;

    public DeviceService(DeviceMapper deviceMapper) {
        this.deviceMapper = deviceMapper;
    }

    public List<Device> list() {
        return deviceMapper.selectAll();
    }

    public Device getById(Long id) {
        Device device = deviceMapper.selectById(id);
        if (device == null) {
            throw new BusinessException("设备不存在");
        }
        return device;
    }

    public Long add(Device device) {
        if (device.getName() == null || device.getName().isBlank()) {
            throw new BusinessException("设备名称不能为空");
        }
        deviceMapper.insert(device);
        return device.getId();
    }

    public void update(Long id, Device device) {
        getById(id);
        device.setId(id);
        deviceMapper.update(device);
    }

    public void delete(Long id) {
        getById(id);
        deviceMapper.deleteById(id);
    }

    public PageResult<Device> page(int page, int size, String keyword, String status) {
        int offset = (page - 1) * size;
        long total = deviceMapper.count(keyword, status);
        List<Device> list = deviceMapper.selectByPage(keyword, status, offset, size);
        return new PageResult<>(total, list);
    }
}
