package com.ss.android.ugc.aweme.feed.cache.unconsumed;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;

/* loaded from: classes21.dex */
public final class UnConsumedFeedCacheService {
    public static final Lazy<UnConsumedFeedCacheService> LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(845));
    public final AtomicBoolean LIZ = new AtomicBoolean(false);

    public final void LIZ(int i) {
        if (!this.LIZ.compareAndSet(false, true)) {
            return;
        }
        try {
            LIZIZ(i);
        } finally {
            this.LIZ.set(false);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:135:0x0301  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0406  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x007c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(int r23) {
        /*
            Method dump skipped, instructions count: 1058
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.cache.unconsumed.UnConsumedFeedCacheService.LIZIZ(int):void");
    }

    public static void LIZJ(String str, Map map, boolean z) {
        String str2;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        if (z) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "0";
        }
        linkedHashMap.put("success", str2);
        linkedHashMap.put(MiPushCommandMessage.KEY_REASON, str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("unread_feed_cache_save", linkedHashMap, "com.ss.android.ugc.aweme.feed.cache.unconsumed.UnConsumedFeedCacheService", "com.ss.android.ugc.aweme.feed.cache.unconsumed.UnConsumedFeedCacheService", "mobSaveCache", "(ZLjava/lang/String;Ljava/util/Map;)V", "0");
    }
}
