package com.bytedance.bdp.bdpbase.helper;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.UUID;

/* loaded from: classes4.dex */
public class BdpAppHelper {
    public static String createRouteId() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(UUID.randomUUID().toString().substring(0, 8));
        sb.append(System.nanoTime());
        return StringBuilderCache.release(sb);
    }
}
