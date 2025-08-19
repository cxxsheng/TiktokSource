package com.ss.android.ugc.aweme.c2recommend.experiment;

import X.C1BHZ;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;

@ABKey("c2_show_snackbar_config")
/* loaded from: classes42.dex */
public final class C2SwitchDirectlySnackBarExp {

    @Group(isDefault = true, value = "线上")
    public static final C1BHZ LIZ = new C1BHZ(0, 0, 0, 0, 0, "设置单击切换模式,一键发现更多兴趣内容", "确认", 0);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(184));

    public static C1BHZ LIZ() {
        return (C1BHZ) LIZIZ.getValue();
    }
}
