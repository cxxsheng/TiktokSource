package com.bytedance.liko.memoryexplorer.report.model;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes21.dex */
public class UploadHeader {
    public String config_time;
    public String current_update_version_code;
    public int debug_fetch;
    public String device_brand;
    public String device_manufacturer;
    public String device_model;
    public int os_api;
    public String os_version;
    public String process_name;
    public String release_build;
    public int uid;
    public int aid = 4444;
    public String app_version = "102";
    public String channel = "localtest";
    public String update_version_code = "10212";
    public String device_id = "48144545262";
    public String os = "Android";
    public String device_platform = "android";
    public long sid = System.currentTimeMillis();
    public String version_name = "1.0";
    public int version_code = 1;
    public String region = "CN";
    public String monitor_version = "5.0.0-rc.3-alpha.90-SNAPSHOT";

    public UploadHeader() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("");
        sb.append(System.currentTimeMillis());
        this.config_time = StringBuilderCache.release(sb);
        this.current_update_version_code = "10212";
        this.debug_fetch = 0;
        this.uid = 123;
        this.release_build = "";
    }
}
