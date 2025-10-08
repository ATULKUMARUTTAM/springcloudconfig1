package com.info.configdemo;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
@RestController

@RefreshScope
public class BuildInfoController
{

    @Value("${build.id:N/A}")
    //@Value("${OS:N/A}")
    private String buildId;
    @Value("${build.version:N/A}")
//    @Value("${userprofile:N/A}")
    private String buildVersion;
    @Value("${build.name:N/A}")
  //  @Value("${java_home:N/A}")
    private String buildName;

    @GetMapping("/buildinfo")
    public String getBuildinfo()
    {
        return "Build ID: " + buildId + ", Build Version: " + buildVersion + ", Build Name: " + buildName;
    }
//    @Autowired
//    private BuildInfo buildInfo;
//        @GetMapping("/buildinfo")
//    public String getBuildinfo()
//    {
//        return "Build ID: " + buildInfo.getId() + ", Build Version: " + buildInfo.getVersion() + ", Build Name: " + buildInfo.getName();
//    }
}
