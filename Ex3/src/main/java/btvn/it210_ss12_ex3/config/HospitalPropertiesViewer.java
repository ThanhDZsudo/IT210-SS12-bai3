package btvn.it210_ss12_ex3.config;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
@Slf4j
public class HospitalPropertiesViewer implements CommandLineRunner {

    @Value("${hospital.name}")
    private String hospitalName;

    @Value("${hospital.hotline}")
    private String hospitalHotline;

    @Value("${hospital.db.ip}")
    private String databaseIp;

    @Override
    public void run(String... args) throws Exception {
        log.info("====================================");
        log.info("KHỞI TẠO THÔNG TIN BỆNH VIỆN");
        log.info("Tên đơn vị : {}", hospitalName);
        log.info("Hotline    : {}", hospitalHotline);
        log.info("IP Database: {}", databaseIp);
        log.info("====================================");
    }
}
