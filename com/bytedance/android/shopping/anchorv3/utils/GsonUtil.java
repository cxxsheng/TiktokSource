package com.bytedance.android.shopping.anchorv3.utils;

import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;

/* loaded from: classes53.dex */
public class GsonUtil {
    public static Gson LIZ;

    public static String toJson(Object obj) {
        if (LIZ == null) {
            LIZ = new Gson();
        }
        return GsonProtectorUtils.toJson(LIZ, obj);
    }
}
