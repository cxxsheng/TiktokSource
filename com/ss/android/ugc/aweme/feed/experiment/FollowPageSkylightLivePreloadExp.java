package com.ss.android.ugc.aweme.feed.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;

@ABKey("follow_page_skylight_live_preload_settings")
/* loaded from: classes36.dex */
public final class FollowPageSkylightLivePreloadExp {
    public static final Lazy LIZ;
    public static final boolean LIZIZ;

    static {
        Lazy lazy = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(405));
        LIZ = lazy;
        boolean zBooleanValue = ((Boolean) lazy.getValue()).booleanValue();
        boolean z = true;
        if (!zBooleanValue) {
            z = false;
        }
        LIZIZ = z;
    }
}
