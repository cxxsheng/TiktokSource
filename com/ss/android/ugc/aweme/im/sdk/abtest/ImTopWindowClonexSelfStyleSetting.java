package com.ss.android.ugc.aweme.im.sdk.abtest;

import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;

@SettingsKey("im_enable_self_virtual_config")
/* loaded from: classes31.dex */
public final class ImTopWindowClonexSelfStyleSetting {
    public static final Lazy LIZ;
    public static final boolean LIZIZ;

    static {
        Lazy lazy = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(496));
        LIZ = lazy;
        boolean zBooleanValue = ((Boolean) lazy.getValue()).booleanValue();
        boolean z = true;
        if (!zBooleanValue) {
            z = false;
        }
        LIZIZ = z;
    }
}
