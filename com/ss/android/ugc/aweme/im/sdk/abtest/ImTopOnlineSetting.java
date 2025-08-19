package com.ss.android.ugc.aweme.im.sdk.abtest;

import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;

@SettingsKey("im_top_online_fix_setting")
/* loaded from: classes31.dex */
public final class ImTopOnlineSetting {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(495));

    public static boolean LIZ() {
        if ((((Number) LIZ.getValue()).intValue() & 1) == 1) {
            return true;
        }
        return false;
    }
}
