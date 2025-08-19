package com.ss.android.ugc.aweme.feed.danmaku.model;

import X.C527850KgG;
import X.C527860KgH;
import com.google.gson.annotations.SerializedName;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes54.dex */
public final class DanmakuPlatformConfig extends BaseDanmakuResp {

    @SerializedName("pendant_config_list")
    public List<C527860KgH> a;

    @SerializedName("egg_config_list")
    public List<C527850KgG> b;
    public transient Map<String, C527860KgH> c;
    public transient Map<String, C527850KgG> d;

    public final List<C527850KgG> LJJLIIIJLJLI() {
        return this.b;
    }

    public final List<C527860KgH> LJJLIIJ() {
        return this.a;
    }

    public final Map<String, C527850KgG> LJJLIIIJLLLLLLLZ() {
        LinkedHashMap linkedHashMap;
        if (this.d == null) {
            List<C527850KgG> list = this.b;
            if (list != null) {
                linkedHashMap = new LinkedHashMap();
                for (Object obj : list) {
                    linkedHashMap.put(String.valueOf(((C527850KgG) obj).LIZIZ()), obj);
                }
            } else {
                linkedHashMap = null;
            }
            this.d = linkedHashMap;
        }
        return this.d;
    }

    public final Map<String, C527860KgH> LJJLJ() {
        LinkedHashMap linkedHashMap;
        if (this.c == null) {
            List<C527860KgH> list = this.a;
            if (list != null) {
                linkedHashMap = new LinkedHashMap();
                for (Object obj : list) {
                    linkedHashMap.put(String.valueOf(((C527860KgH) obj).LIZIZ()), obj);
                }
            } else {
                linkedHashMap = null;
            }
            this.c = linkedHashMap;
        }
        return this.c;
    }
}
