package com.ss.android.ugc.aweme.feed.experiment;

import android.os.SystemClock;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;

@ABKey("feed_cache_safe_check_exp")
/* loaded from: classes21.dex */
public final class FeedCacheSafeCheckExp {
    public static long LIZIZ;
    public static final FeedCacheSafeCheckExp LIZ = new FeedCacheSafeCheckExp();
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(857));

    public final boolean LIZ() {
        Lazy lazy = LIZJ;
        if (((Number) lazy.getValue()).intValue() <= -1) {
            return false;
        }
        if (((Number) lazy.getValue()).intValue() == 0) {
            return true;
        }
        synchronized (this) {
            long jUptimeMillis = SystemClock.uptimeMillis();
            if (jUptimeMillis - LIZIZ < ((Number) lazy.getValue()).intValue() * 1000) {
                return false;
            }
            LIZIZ = jUptimeMillis;
            return true;
        }
    }
}
