package com.ss.android.ugc.aweme.live.experiments;

import X.C21005084q;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;

@ABKey("live_preview_scrollable_angle")
/* loaded from: classes45.dex */
public final class LivePreviewScrollableAngleOpt {

    @Group(isDefault = true, value = "默认配置")
    public static final C21005084q LIZ = new C21005084q();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(650));

    public static C21005084q LIZ() {
        return (C21005084q) LIZIZ.getValue();
    }
}
