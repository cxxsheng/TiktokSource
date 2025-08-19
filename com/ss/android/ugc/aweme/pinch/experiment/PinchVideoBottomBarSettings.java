package com.ss.android.ugc.aweme.pinch.experiment;

import X.C2028607qL;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;

@ABKey("pinch_video_bottom_bar_opt")
/* loaded from: classes45.dex */
public final class PinchVideoBottomBarSettings {

    @Group(isDefault = true, value = "线上对照")
    public static final C2028607qL LIZ = new C2028607qL(0, 60);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(800));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(802));
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(801));

    public static boolean LIZ() {
        return ((Boolean) LIZJ.getValue()).booleanValue();
    }
}
