package com.ss.android.ugc.aweme.experiment;

import X.C13K9;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;

@ABKey("feed_smart_volume_v2_exp")
/* loaded from: classes36.dex */
public final class FeedSmartVolumeV2Exp {

    @Group(isDefault = true, value = "对照组，线上样式")
    public static final C13K9 LIZ = new C13K9();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(286));

    public static C13K9 LIZ() {
        return (C13K9) LIZIZ.getValue();
    }
}
