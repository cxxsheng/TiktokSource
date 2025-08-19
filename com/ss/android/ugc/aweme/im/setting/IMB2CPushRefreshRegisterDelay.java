package com.ss.android.ugc.aweme.im.setting;

import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;

@SettingsKey("im_b2c_push_refresh_register_delay_in_seconds")
/* loaded from: classes31.dex */
public final class IMB2CPushRefreshRegisterDelay {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(760));
    public static final long LIZIZ;

    static {
        LIZIZ = ((Number) r0.getValue()).intValue() * 1000;
    }
}
