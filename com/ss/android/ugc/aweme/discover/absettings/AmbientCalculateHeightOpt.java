package com.ss.android.ugc.aweme.discover.absettings;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;

@SettingsKey("ambient_calculate_height_opt")
/* loaded from: classes15.dex */
public final class AmbientCalculateHeightOpt {
    public static final AmbientCalculateHeightOpt INSTANCE = new AmbientCalculateHeightOpt();

    @Group(isDefault = true, value = "默认打开")
    public static final int LIZ = 1;
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(57));

    public final boolean getEnable() {
        return ((Boolean) LIZIZ.getValue()).booleanValue();
    }
}
