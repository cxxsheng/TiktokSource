package com.ss.android.ugc.aweme.im.abtest;

import com.bytedance.ies.abmock.settings.SettingsKey;
import com.im.platform.PlatformAbility;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;

@SettingsKey("im_one_way_cf_adapt_settings")
/* loaded from: classes31.dex */
public final class IMOneWayCFSettings {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(290));

    public static boolean LIZ() {
        if (((Boolean) LIZ.getValue()).booleanValue() && PlatformAbility.LIZIZ.getFriends().LIZLLL()) {
            return true;
        }
        return false;
    }
}
