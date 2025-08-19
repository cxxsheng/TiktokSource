package com.ss.android.ugc.aweme.discover.lynx.abtest;

import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;

@SettingsKey("change_theme_settings")
/* loaded from: classes15.dex */
public final class ChangeThemeSettings {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(221));

    @JvmStatic
    public static final boolean LIZ() {
        return ((Boolean) LIZ.getValue()).booleanValue();
    }
}
