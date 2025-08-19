package com.bytedance.android.ug.expore.lowmau.ab;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;

@ABKey("low_active_widget_auto_install_exp")
/* loaded from: classes19.dex */
public final class LowMauWidgetAutoInstallExp {

    @Group(isDefault = true)
    public static final LowActiveWidgetAutoInstallConfig LIZ = new LowActiveWidgetAutoInstallConfig(false, "", 15, 1);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(30));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(31));

    public static LowActiveWidgetAutoInstallConfig LIZ() {
        return (LowActiveWidgetAutoInstallConfig) LIZIZ.getValue();
    }
}
