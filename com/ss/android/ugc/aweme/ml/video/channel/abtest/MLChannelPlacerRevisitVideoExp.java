package com.ss.android.ugc.aweme.ml.video.channel.abtest;

import X.C1B4A;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;

@ABKey("medium_chan_placer_revisit_video")
/* loaded from: classes42.dex */
public final class MLChannelPlacerRevisitVideoExp {

    @Group(isDefault = true, value = "线上对照")
    public static final C1B4A LIZ = new C1B4A();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(416));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(414));
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(415));

    public static boolean LIZ() {
        return ((Boolean) LIZJ.getValue()).booleanValue();
    }

    public static C1B4A LIZIZ() {
        return (C1B4A) LIZIZ.getValue();
    }
}
