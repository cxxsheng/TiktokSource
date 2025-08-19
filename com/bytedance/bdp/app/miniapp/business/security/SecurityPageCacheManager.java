package com.bytedance.bdp.app.miniapp.business.security;

import com.bytedance.bdp.appbase.base.utils.SimpleLruCache;
import com.tt.miniapp.settings.data.MiniAppSettingsHelper;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class SecurityPageCacheManager {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy((SecurityPageCacheManager$pathCacheSize$2) new Function0<Integer>() { // from class: com.bytedance.bdp.app.miniapp.business.security.SecurityPageCacheManager$pathCacheSize$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            JSONObject settings = MiniAppSettingsHelper.getSettings("bdp_client_ai_config");
            int iOptInt = 30;
            if (settings != null) {
                iOptInt = settings.optInt("max_path_cache_size", 30);
            }
            return Integer.valueOf(iOptInt);
        }
    });
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((SecurityPageCacheManager$pathCacheDuration$2) new Function0<Long>() { // from class: com.bytedance.bdp.app.miniapp.business.security.SecurityPageCacheManager$pathCacheDuration$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Long invoke() {
            JSONObject settings = MiniAppSettingsHelper.getSettings("bdp_client_ai_config");
            long jOptLong = 1200000;
            if (settings != null) {
                jOptLong = settings.optLong("max_path_cache_duration", 1200000L);
            }
            return Long.valueOf(jOptLong);
        }
    });
    public final ConcurrentHashMap<String, SimpleLruCache<String, Long>> LIZJ = new ConcurrentHashMap<>();

    public final boolean LIZ(String pageId, String taskType) {
        Long l;
        Intrinsics.checkNotNullParameter(pageId, "pageId");
        Intrinsics.checkNotNullParameter(taskType, "taskType");
        SimpleLruCache<String, Long> simpleLruCache = this.LIZJ.get(taskType);
        if (simpleLruCache != null && (l = simpleLruCache.get(pageId)) != null) {
            if (System.currentTimeMillis() - l.longValue() < ((Number) this.LIZIZ.getValue()).longValue()) {
                return true;
            }
            SimpleLruCache<String, Long> simpleLruCache2 = this.LIZJ.get(taskType);
            if (simpleLruCache2 != null) {
                simpleLruCache2.LIZ(pageId);
                return false;
            }
            return false;
        }
        return false;
    }
}
