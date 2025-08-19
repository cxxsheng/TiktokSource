package com.huawei.hms.kit.awareness.b.a;

import android.util.ArrayMap;
import com.GlobalProxyLancet;

/* loaded from: classes3.dex */
public class a {
    public static final ArrayMap<String, String> i;

    static {
        ArrayMap<String, String> arrayMap = new ArrayMap<>();
        i = arrayMap;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_activities_ActivitiesArrayMapLancet_put(arrayMap, "CN", "cn");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_activities_ActivitiesArrayMapLancet_put(arrayMap, "DE", "e");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_activities_ActivitiesArrayMapLancet_put(arrayMap, "RU", "ru");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_activities_ActivitiesArrayMapLancet_put(arrayMap, "SG", "a");
    }

    public static boolean a(String str) {
        return !com.huawei.hms.kit.awareness.barrier.internal.f.c.a(str) && i.containsKey(str);
    }

    public static String b(String str) {
        String str2 = i.get(str);
        return str2 == null ? "" : str2;
    }
}
