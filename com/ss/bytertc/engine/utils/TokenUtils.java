package com.ss.bytertc.engine.utils;

import android.util.Base64;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes3.dex */
public class TokenUtils {
    public static String buildToken(String str, String str2, String str3, String str4) {
        if (str != null && !str.isEmpty()) {
            if (!str.contains("Basic")) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Bearer ");
                sb.append(str);
                return StringBuilderCache.release(sb);
            }
            return str;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("Basic ");
        sb2.append(Base64.encodeToString(String.format("%s:%s:%s", str2, str3, str4).getBytes(), 2));
        return StringBuilderCache.release(sb2);
    }
}
