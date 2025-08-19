package com.ss.android.ugc.aweme.closefriends.runtime.ab;

import X.C1771190w5C;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS333S0000000_35;

@SettingsKey("friends_moment_camera_config")
/* loaded from: classes30.dex */
public final class MomentCameraRemoteSettings {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) AFLambdaS333S0000000_35.get$arr$(120));

    public static C1771190w5C LIZ() {
        return (C1771190w5C) LIZ.getValue();
    }
}
