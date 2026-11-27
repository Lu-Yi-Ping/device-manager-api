CREATE TABLE device (
                        id          BIGINT PRIMARY KEY AUTO_INCREMENT,
                        name        VARCHAR(50)  NOT NULL COMMENT '设备名称',
                        status      VARCHAR(20)  NOT NULL DEFAULT '离线' COMMENT '在线/离线',
                        location    VARCHAR(100) COMMENT '安装位置',
                        create_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
                        update_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='设备表';

INSERT INTO device (name, status, location) VALUES
                                                ('温度传感器', '在线', '1号车间'),
                                                ('湿度传感器', '离线', '2号车间'),
                                                ('光学传感器', '离线', '3号车间');
