package com.bytedance.ies.bullet.service.base.settings;

import com.google.gson.annotations.SerializedName;
import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes26.dex */
public final class MonitorSettingsConfig {
    public static final MonitorSettingsConfig LJIIIZ = new MonitorSettingsConfig();

    @SerializedName("log_switch")
    public boolean LIZ = true;

    @SerializedName("event_blacklist")
    public String[] LIZIZ = new String[0];

    @SerializedName("event_whitelist")
    public String[] LIZJ = new String[0];

    @SerializedName("url_whitelist")
    public String[] LIZLLL = new String[0];

    @SerializedName("channel_whitelist")
    public String[] LJ = new String[0];

    @SerializedName("match_rules")
    public Map<String, String> LJFF = new LinkedHashMap();

    @SerializedName("container_ab_config")
    public Map<String, String> LJI = new LinkedHashMap();

    @SerializedName("jssdk_disallow_list")
    public final String[] LJII = new String[0];

    @SerializedName("web_ssp_report")
    public boolean LJIIIIZZ = true;

    public final String[] LIZ() {
        return this.LJ;
    }

    public final Map<String, String> LIZIZ() {
        return this.LJI;
    }

    public final String[] LIZJ() {
        return this.LIZIZ;
    }

    public final String[] LIZLLL() {
        return this.LIZJ;
    }

    public final String[] LJ() {
        return this.LJII;
    }

    public final boolean LJFF() {
        return this.LIZ;
    }

    public final String[] LJI() {
        return this.LIZLLL;
    }

    public final boolean LJII() {
        return this.LJIIIIZZ;
    }
}
