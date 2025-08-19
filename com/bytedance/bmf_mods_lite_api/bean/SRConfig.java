package com.bytedance.bmf_mods_lite_api.bean;

import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes47.dex */
public class SRConfig {
    public final int LIZ;
    public final boolean LIZIZ;
    public final Map<String, String> LIZJ;
    public int LIZLLL = 0;
    public String LJ = "";

    public String getModelName() {
        return this.LJ;
    }

    public int getModelSource() {
        return this.LIZLLL;
    }

    public Map<String, String> getParamMap() {
        return this.LIZJ;
    }

    public int getSharpLevels() {
        return this.LIZ;
    }

    public boolean isAllowFallback() {
        return this.LIZIZ;
    }

    public static class a {
        public boolean LIZIZ;
        public int LIZ = -1;
        public final Map<String, String> LIZJ = new HashMap();
        public int LIZLLL = 0;
        public String LJ = "";

        public final SRConfig LIZ() {
            int i;
            if (!((HashMap) this.LIZJ).containsKey("host") || !((HashMap) this.LIZJ).containsKey("accessKey") || TextUtils.isEmpty((CharSequence) ((HashMap) this.LIZJ).get("host")) || TextUtils.isEmpty((CharSequence) ((HashMap) this.LIZJ).get("accessKey")) || (i = this.LIZ) < 0 || (i & 15) == 0) {
                return null;
            }
            SRConfig sRConfig = new SRConfig(i, this.LIZJ, this.LIZIZ);
            sRConfig.LIZLLL = this.LIZLLL;
            sRConfig.LJ = this.LJ;
            return sRConfig;
        }
    }

    public SRConfig(int i, Map map, boolean z) {
        this.LIZJ = map;
        this.LIZ = i;
        this.LIZIZ = z;
    }
}
