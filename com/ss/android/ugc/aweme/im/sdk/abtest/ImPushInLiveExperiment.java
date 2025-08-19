package com.ss.android.ugc.aweme.im.sdk.abtest;

import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;

@SettingsKey("im_inner_push_show_in_live_strategy")
/* loaded from: classes44.dex */
public final class ImPushInLiveExperiment {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS346S0000000_48.get$arr$(259));

    public static boolean LIZ() {
        if (((Number) LIZ.getValue()).intValue() > 0) {
            return true;
        }
        return false;
    }
}
