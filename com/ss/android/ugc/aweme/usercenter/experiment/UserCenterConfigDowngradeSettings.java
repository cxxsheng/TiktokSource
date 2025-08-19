package com.ss.android.ugc.aweme.usercenter.experiment;

import X.C378850EmW;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS304S0000000_8;

@SettingsKey("local_user_center_config_downgrade")
/* loaded from: classes54.dex */
public final class UserCenterConfigDowngradeSettings {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) AFLambdaS304S0000000_8.get$arr$(366));

    public static C378850EmW LIZ() {
        return (C378850EmW) LIZ.getValue();
    }
}
