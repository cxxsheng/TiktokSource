package com.ss.android.ugc.aweme.bizmodule.c2feed.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;

@ABKey("nearby_c2_feed_lynx_load_async")
/* loaded from: classes17.dex */
public final class NearbyC2FeedLynxLoadAsynctExp {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(272));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(273));
    public static boolean LIZJ = true;

    public static boolean LIZ() {
        if (!LIZJ || !((Boolean) LIZ.getValue()).booleanValue()) {
            if (!LIZJ && ((Boolean) LIZIZ.getValue()).booleanValue()) {
                return true;
            }
            return false;
        }
        return true;
    }
}
