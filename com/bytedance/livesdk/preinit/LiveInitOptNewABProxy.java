package com.bytedance.livesdk.preinit;

import com.bytedance.android.livesdkapi.init.LiveInitializeSettingConfig;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;

/* loaded from: classes21.dex */
public final class LiveInitOptNewABProxy {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(213));

    public static final LiveInitializeSettingConfig LIZ() {
        return (LiveInitializeSettingConfig) LIZ.getValue();
    }
}
