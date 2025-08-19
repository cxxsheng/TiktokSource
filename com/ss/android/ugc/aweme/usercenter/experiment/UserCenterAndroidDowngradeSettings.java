package com.ss.android.ugc.aweme.usercenter.experiment;

import X.C379310EnG;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS304S0000000_8;

@SettingsKey("user_center_android_downgrade")
/* loaded from: classes54.dex */
public final class UserCenterAndroidDowngradeSettings {

    @Group
    public static final C379310EnG LIZ = new C379310EnG();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) AFLambdaS304S0000000_8.get$arr$(364));

    public static C379310EnG LIZ() {
        return (C379310EnG) LIZIZ.getValue();
    }
}
