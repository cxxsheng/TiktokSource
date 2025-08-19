package com.huawei.hms.framework.common.hianalytics;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.LinkedHashMap;

/* loaded from: classes45.dex */
public class LinkedHashMapPack {
    public LinkedHashMap<String, String> map = new LinkedHashMap<>();

    public LinkedHashMap<String, String> getAll() {
        return this.map;
    }

    public LinkedHashMapPack put(String str, String str2) {
        if (str != null && str2 != null) {
            this.map.put(str, str2);
        }
        return this;
    }

    public LinkedHashMapPack put(String str, boolean z) {
        if (str != null) {
            if (z) {
                this.map.put(str, ProfileManager.VERSION);
            } else {
                this.map.put(str, "0");
                return this;
            }
        }
        return this;
    }

    public LinkedHashMapPack put(String str, long j) {
        if (str != null) {
            LinkedHashMap<String, String> linkedHashMap = this.map;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("");
            sb.append(j);
            linkedHashMap.put(str, StringBuilderCache.release(sb));
        }
        return this;
    }

    public LinkedHashMapPack putIfNotDefault(String str, long j, long j2) {
        if (j == j2) {
            return this;
        }
        put(str, j);
        return this;
    }
}
