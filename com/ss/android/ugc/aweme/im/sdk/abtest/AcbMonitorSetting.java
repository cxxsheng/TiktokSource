package com.ss.android.ugc.aweme.im.sdk.abtest;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;

@SettingsKey("im_acb_monitor_setting")
/* loaded from: classes29.dex */
public final class AcbMonitorSetting {

    @Group(isDefault = true, value = "默认扩展名")
    public static final Map<String, Boolean> LIZ;
    public static final Lazy LIZIZ;

    static {
        Boolean bool = Boolean.TRUE;
        LIZ = MapsKt__MapsKt.mapOf(TuplesKt.to("strategy_data_monitor", bool), TuplesKt.to("acb_show_monitor", bool), TuplesKt.to("acb_reload_diff", bool), TuplesKt.to("acb_leave_chat_diff", bool), TuplesKt.to("acb_total_time", bool));
        LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(503));
    }
}
