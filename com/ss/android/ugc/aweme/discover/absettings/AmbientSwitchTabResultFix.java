package com.ss.android.ugc.aweme.discover.absettings;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;

@SettingsKey("ambient_switch_tab_result_fix")
/* loaded from: classes15.dex */
public final class AmbientSwitchTabResultFix {
    public static final AmbientSwitchTabResultFix INSTANCE = new AmbientSwitchTabResultFix();

    @Group(isDefault = true, value = "默认打开")
    public static final int LIZ = 1;
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(58));

    public final boolean getEnable() {
        return ((Boolean) LIZIZ.getValue()).booleanValue();
    }
}
