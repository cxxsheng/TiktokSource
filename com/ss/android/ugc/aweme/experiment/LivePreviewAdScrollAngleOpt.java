package com.ss.android.ugc.aweme.experiment;

import X.C21004084p;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;

@ABKey("live_preview_ad_scroll_angle")
/* loaded from: classes45.dex */
public final class LivePreviewAdScrollAngleOpt {

    @Group(isDefault = true, value = "默认配置")
    public static final C21004084p LIZ = new C21004084p();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(316));

    public static C21004084p LIZ() {
        return (C21004084p) LIZIZ.getValue();
    }
}
