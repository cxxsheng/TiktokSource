package com.ss.android.ugc.aweme.payment.util;

import X.C2237021CaH;
import X.C2237031CaI;
import X.C2237041CaJ;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS331S0000000_33;

@SettingsKey("douyin_trace_monitor_config")
/* loaded from: classes28.dex */
public final class TraceMonitorConfigSetting {
    public static final TraceMonitorConfigSetting LIZ = new TraceMonitorConfigSetting();

    @Group(isDefault = true, value = "默认值")
    public static final C2237021CaH LIZIZ = new C2237021CaH(true, new C2237031CaI(0, 0), new C2237041CaJ(3, 81920), 30, CollectionsKt__CollectionsKt.emptyList(), 1, 40960, true, true);
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS331S0000000_33.get$arr$(675));
}
