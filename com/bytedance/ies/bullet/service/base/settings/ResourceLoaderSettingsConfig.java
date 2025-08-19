package com.bytedance.ies.bullet.service.base.settings;

import com.google.gson.annotations.SerializedName;
import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes26.dex */
public final class ResourceLoaderSettingsConfig {

    @SerializedName("enable_redirect_default_cache")
    public boolean LJIIIZ;

    @SerializedName("enable_mem")
    public boolean LIZ = true;

    @SerializedName("mem_size")
    public int LIZIZ = 3000000;

    @SerializedName("enable_remote_config")
    public boolean LIZJ = true;

    @SerializedName("prefix2ak")
    public Map<String, String> LIZLLL = new LinkedHashMap();

    @SerializedName("enable_preload")
    public boolean LJ = true;

    @SerializedName("preload_template_size")
    public int LJFF = 10;

    @SerializedName("preload_sub_res_mem_size")
    public int LJI = 10;

    @SerializedName("preload_memory_warning_proportion")
    public double LJII = 0.1d;

    @SerializedName("enable_redirect_cache")
    public boolean LJIIIIZZ = true;

    @SerializedName("global_redirect_cache_size")
    public int LJIIJ = 1000;

    public final boolean LIZ() {
        return this.LJIIIIZZ;
    }

    public final boolean LIZIZ() {
        return this.LJIIIZ;
    }

    public final int LIZJ() {
        return this.LJIIJ;
    }

    public final double LIZLLL() {
        return this.LJII;
    }

    public final boolean getEnableMemCache() {
        return this.LIZ;
    }

    public final boolean getEnablePreload() {
        return this.LJ;
    }

    public final boolean getEnableRemoteConfig() {
        return this.LIZJ;
    }

    public final int getMemorySize() {
        return this.LIZIZ;
    }

    public final Map<String, String> getPrefix2ak() {
        return this.LIZLLL;
    }

    public final int getPreloadSubResMemSize() {
        return this.LJI;
    }

    public final int getPreloadTemplateSize() {
        return this.LJFF;
    }
}
