package com.ss.android.ugc.aweme.live.log;

import X.C920910Zxm;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class LiveLogParam {
    public static final C920910Zxm LJIIIZ = new Object() { // from class: X.0Zxm
    };
    public String LIZ;
    public String LIZIZ;
    public Long LIZJ;
    public String LIZLLL;
    public String LJ;
    public String LJFF;
    public String LJI;
    public HashMap<String, String> LJII = new HashMap<>();
    public Object LJIIIIZZ;

    public final HashMap<String, String> getExtra() {
        return this.LJII;
    }

    public final HashMap<String, String> toHashMap() {
        String string;
        HashMap<String, String> map = new HashMap<>();
        String str = this.LIZ;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        map.put("enter_from_merge", str);
        String str3 = this.LIZIZ;
        if (str3 == null) {
            str3 = "";
        }
        map.put("enter_method", str3);
        Long l = this.LIZJ;
        if (l == null || (string = l.toString()) == null) {
            string = "";
        }
        map.put("room_id", string);
        String str4 = this.LIZLLL;
        if (str4 == null) {
            str4 = "";
        }
        map.put("anchor_id", str4);
        String str5 = this.LJ;
        if (str5 == null) {
            str5 = "";
        }
        map.put("action_type", str5);
        String str6 = this.LJFF;
        if (str6 == null) {
            str6 = "";
        }
        map.put("request_id", str6);
        String str7 = this.LJI;
        if (str7 != null) {
            str2 = str7;
        }
        map.put("enter_component", str2);
        map.putAll(this.LJII);
        return map;
    }

    public final void LIZLLL(Map map) {
        if (map != null) {
            this.LJII.putAll(map);
        }
    }

    public final String LJ(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.LJII.get(key);
    }

    public final void LIZJ(String key, String str) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (str != null) {
            this.LJII.put(key, str);
        }
    }

    public final void LIZ(Integer num, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (num != null) {
            num.intValue();
            this.LJII.put(key, num.toString());
        }
    }

    public final void LIZIZ(Long l, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (l != null) {
            l.longValue();
            this.LJII.put(key, l.toString());
        }
    }
}
