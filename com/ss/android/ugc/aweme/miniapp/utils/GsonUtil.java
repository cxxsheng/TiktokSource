package com.ss.android.ugc.aweme.miniapp.utils;

import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;

/* loaded from: classes.dex */
public class GsonUtil {
    public static Gson LIZ;

    public static <T> T fromJson(String str, Class<T> cls) {
        if (LIZ == null) {
            LIZ = new Gson();
        }
        return (T) GsonProtectorUtils.fromJson(LIZ, str, (Class) cls);
    }
}
