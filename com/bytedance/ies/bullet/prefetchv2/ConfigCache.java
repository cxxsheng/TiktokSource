package com.bytedance.ies.bullet.prefetchv2;

import X.C1530300pof;
import X.C634702Sw;
import android.net.Uri;
import com.bytedance.ies.bullet.service.base.utils.ExtKt;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class ConfigCache {
    public static final ConfigCache INSTANCE = new ConfigCache();
    public static final ConcurrentHashMap<String, PrefetchConfig> LIZ = new ConcurrentHashMap<>();
    public static final ConcurrentHashMap<String, PrefetchConfig> LIZIZ = new ConcurrentHashMap<>();

    public static PrefetchConfig LIZ(String identifier) {
        Intrinsics.checkNotNullParameter(identifier, "identifier");
        PrefetchConfig prefetchConfig = LIZIZ.get(identifier);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Get config cache by identifier: ");
        sb.append(identifier);
        sb.append(", config: ");
        sb.append(prefetchConfig);
        C1530300pof.LIZ(StringBuilderCache.release(sb));
        return prefetchConfig;
    }

    public final PrefetchConfig getBySchemaUri(Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        String strLIZIZ = LIZIZ(this, uri);
        PrefetchConfig prefetchConfig = LIZ.get(strLIZIZ);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Get config cache by schema uri: ");
        sb.append(uri);
        sb.append(", configKey: ");
        sb.append(strLIZIZ);
        sb.append(", config: ");
        sb.append(prefetchConfig);
        C1530300pof.LIZ(StringBuilderCache.release(sb));
        return prefetchConfig;
    }

    public static String LIZIZ(ConfigCache configCache, Uri uri) {
        String strLIZIZ;
        configCache.getClass();
        String cdn = ExtKt.getCDN(uri, "default_bid");
        String strSafeGetQueryParameter = ExtKt.safeGetQueryParameter(uri, "prefetch_channel");
        String strSafeGetQueryParameter2 = ExtKt.safeGetQueryParameter(uri, "prefetch_bundle");
        if (strSafeGetQueryParameter == null || strSafeGetQueryParameter.length() == 0 || strSafeGetQueryParameter2 == null || strSafeGetQueryParameter2.length() == 0) {
            strSafeGetQueryParameter = ExtKt.safeGetQueryParameter(uri, "channel");
            strSafeGetQueryParameter2 = ExtKt.safeGetQueryParameter(uri, "bundle");
        }
        String strSafeGetQueryParameter3 = ExtKt.safeGetQueryParameter(uri, "prefetch_ak");
        StringBuilder sb = StringBuilderCache.get();
        String strLIZ = null;
        if (cdn != null) {
            strLIZIZ = C634702Sw.LIZIZ(cdn, "prefetch.json");
        } else {
            strLIZIZ = null;
        }
        sb.append(strLIZIZ);
        sb.append('_');
        sb.append(strSafeGetQueryParameter);
        sb.append('_');
        if (strSafeGetQueryParameter2 != null) {
            strLIZ = C634702Sw.LIZ(strSafeGetQueryParameter2, "prefetch.json");
        }
        sb.append(strLIZ);
        sb.append('_');
        sb.append(strSafeGetQueryParameter3);
        return StringBuilderCache.release(sb);
    }
}
