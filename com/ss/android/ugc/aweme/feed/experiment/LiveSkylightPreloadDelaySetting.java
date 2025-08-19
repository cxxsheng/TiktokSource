package com.ss.android.ugc.aweme.feed.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;

@ABKey("live_skylight_preload_delay_setting")
/* loaded from: classes16.dex */
public final class LiveSkylightPreloadDelaySetting {

    @Group(isDefault = true, value = "对照组，线上")
    public static final LiveSkylightPreloadConfig LIZ = new LiveSkylightPreloadConfig(300, 1190, 1390, false);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(773));
}
