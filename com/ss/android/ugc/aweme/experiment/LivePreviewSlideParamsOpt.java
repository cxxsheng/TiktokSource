package com.ss.android.ugc.aweme.experiment;

import X.C1965807gD;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;

@ABKey("live_preview_slide_params")
/* loaded from: classes45.dex */
public final class LivePreviewSlideParamsOpt {
    public static final LivePreviewSlideParamsOpt LIZ = new LivePreviewSlideParamsOpt();

    @Group(isDefault = true, value = "默认配置")
    public static final C1965807gD LIZIZ = new C1965807gD();
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(321));
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(320));

    public static C1965807gD LIZ() {
        return (C1965807gD) LIZJ.getValue();
    }
}
