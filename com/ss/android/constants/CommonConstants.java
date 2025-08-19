package com.ss.android.constants;

import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes17.dex */
public class CommonConstants {
    public static final String API_URL_PREFIX_API;
    public static final String LIZ;
    public static final String LIZIZ;

    static {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://");
        sb.append(AppContextManager.getApiHost().API_HOST_I_SNSSDK);
        LIZ = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("https://");
        sb2.append(AppContextManager.getApiHost().API_HOST_I_SNSSDK);
        API_URL_PREFIX_API = StringBuilderCache.release(sb2);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("https://");
        sb3.append(AppContextManager.getApiHost().API_HOST_I_SNSSDK);
        StringBuilderCache.release(sb3);
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("https://");
        sb4.append(AppContextManager.getApiHost().API_HOST_I_CHANNEL);
        StringBuilderCache.release(sb4);
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("https://");
        sb5.append(AppContextManager.getApiHost().API_HOST_I_SNSSDK);
        LIZIZ = StringBuilderCache.release(sb5);
    }

    public static String LIZ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(LIZ);
        sb.append(str);
        return StringBuilderCache.release(sb);
    }
}
