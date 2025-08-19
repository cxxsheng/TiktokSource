package com.ss.android.ugc.aweme.experiment;

import X.C2237781CbV;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.keva.Keva;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;

@ABKey("feed_cache_delay_on_splash_opt")
/* loaded from: classes44.dex */
public final class FeedCacheDelayOnSplashOpt {

    @Group(isDefault = true, value = "默认")
    public static final C2237781CbV LIZ = new C2237781CbV(0, false, 50, 1000);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(650));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS346S0000000_48.get$arr$(105));
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS346S0000000_48.get$arr$(102));
    public static final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS346S0000000_48.get$arr$(103));
    public static final Lazy LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS346S0000000_48.get$arr$(104));

    public static Keva LIZ() {
        return (Keva) LIZIZ.getValue();
    }

    public static int LIZIZ() {
        return ((Number) LIZJ.getValue()).intValue();
    }

    @JvmStatic
    public static final void LIZJ() {
        C2237781CbV c2237781CbV = (C2237781CbV) ABManager.getInstance().getValueSafely(true, "feed_cache_delay_on_splash_opt", 31744, C2237781CbV.class, LIZ);
        if (c2237781CbV != null) {
            LIZ().storeInt("key_feed_cache_delay_on_splash_type", c2237781CbV.LJ());
            LIZ().storeBoolean("key_feed_cache_delay_on_splash_block", c2237781CbV.LIZ());
            LIZ().storeLong("key_feed_cache_delay_on_splash_delay", c2237781CbV.LIZIZ());
            LIZ().storeLong("key_feed_cache_delay_on_splash_timeout", c2237781CbV.LIZLLL());
        }
    }
}
