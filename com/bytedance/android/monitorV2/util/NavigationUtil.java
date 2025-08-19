package com.bytedance.android.monitorV2.util;

import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;
import java.util.UUID;

/* loaded from: classes51.dex */
public class NavigationUtil {
    public static String generateID() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(System.currentTimeMillis());
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
        sb.append(UUID.randomUUID().toString());
        return StringBuilderCache.release(sb);
    }
}
