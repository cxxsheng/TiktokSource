package com.ss.android.ugc.aweme.setting;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;

@SettingsKey("reset_app_theme_key")
/* loaded from: classes20.dex */
public final class ResetAppThemeSetting {

    @Group(isDefault = true, value = "开启")
    public static final int ENABLE = 1;
    public static final ResetAppThemeSetting INSTANCE = new ResetAppThemeSetting();
    public static final Lazy isEnable$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(971));

    public final boolean isEnable() {
        return ((Boolean) isEnable$delegate.getValue()).booleanValue();
    }
}
