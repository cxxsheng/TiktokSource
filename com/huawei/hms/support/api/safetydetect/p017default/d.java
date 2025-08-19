package com.huawei.hms.support.api.safetydetect.p017default;

import android.util.Base64;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes52.dex */
public class d {
    public static byte[] a(String str) {
        byte[] bArrDecode = new byte[0];
        if (str == null) {
            return new byte[0];
        }
        try {
            bArrDecode = Base64.decode(str, 2);
            return bArrDecode;
        } catch (Exception e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Base64 Decode failed, ");
            sb.append(e.getMessage());
            StringBuilderCache.release(sb);
            return bArrDecode;
        }
    }
}
