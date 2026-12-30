package cz.osslite.smartiot.zigbee.core.controller;

import cz.osslite.smartiot.zigbee.core.service.ZigbeeDongleInitService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@Slf4j
@RequiredArgsConstructor
@RequestMapping("api")
public class ZigbeeController {
    private final ZigbeeDongleInitService service;

    @RequestMapping("serial")
    public ResponseEntity<Object> serial() throws Exception {
        return ResponseEntity.ok(service.getSerialPorts());
    }

    @RequestMapping("dongle")
    public ResponseEntity<Object> dongle(@RequestParam("port") String s) throws Exception {
        return ResponseEntity.ok(service.initializeDongle(s));
    }

    @RequestMapping("network")
    public ResponseEntity<Object> network() throws Exception {
        return ResponseEntity.ok(service.startNetworkManager());
    }

    @RequestMapping("permit")
    public ResponseEntity<Object> permit(@RequestParam Integer duration) throws Exception {
        return ResponseEntity.ok(service.permit(duration));
    }
}

