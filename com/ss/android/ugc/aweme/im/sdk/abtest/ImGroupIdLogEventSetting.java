package com.ss.android.ugc.aweme.im.sdk.abtest;

import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;

@SettingsKey("im_group_id_log_event_switch")
/* loaded from: classes29.dex */
public final class ImGroupIdLogEventSetting {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(556));

    public static boolean LIZ() {
        if (((Number) LIZ.getValue()).intValue() == 1) {
            return true;
        }
        return false;
    }
}
