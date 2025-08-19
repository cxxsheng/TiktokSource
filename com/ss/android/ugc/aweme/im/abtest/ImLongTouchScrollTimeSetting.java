package com.ss.android.ugc.aweme.im.abtest;

import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;

@SettingsKey("im_long_touch_scroll_vibrate_time_key")
/* loaded from: classes29.dex */
public final class ImLongTouchScrollTimeSetting {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(249));

    public static final long LIZ() {
        return ((Number) LIZ.getValue()).longValue();
    }
}
