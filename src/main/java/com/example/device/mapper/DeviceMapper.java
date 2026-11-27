package com.example.device.mapper;

import com.example.device.entity.Device;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface DeviceMapper {

    @Select("SELECT * FROM device ORDER BY id")
    List<Device> selectAll();

    @Select("SELECT * FROM device WHERE id = #{id}")
    Device selectById(Long id);

    @Insert("INSERT INTO device (name, status, location) VALUES (#{name}, #{status}, #{location})")

    @Options(useGeneratedKeys = true, keyProperty = "id")

    int insert(Device device);

    @Update("UPDATE device SET name = #{name}, status = #{status}, location = #{location} WHERE id = #{id}")
    int update(Device device);

    @Delete("DELETE FROM device WHERE id = #{id}")

    int deleteById(Long id);

    List<Device> selectByPage(@Param("keyword") String keyword,
                              @Param("status") String status,
                              @Param("offset") int offset,
                              @Param("size") int size);

    long count(@Param("keyword") String keyword, @Param("status") String status);
}
