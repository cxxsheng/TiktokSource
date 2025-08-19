package com.ss.android.ugc.aweme.feed.model;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;

@SettingsKey("one_station_monitor_rule")
/* loaded from: classes13.dex */
public final class OneStationMonitorSettings {
    public static final OneStationMonitorSettings INSTANCE = new OneStationMonitorSettings();

    @Group
    public static final OneStationRule DEFAULT = new OneStationRule();
    public static final Lazy rules$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(580));
}
