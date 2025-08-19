package com.ss.android.ugc.aweme.profile.panda.traceMonitor;

import X.C1990707kE;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.vivo.push.BuildConfig;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;

@SettingsKey("profile_trace_report_rate")
/* loaded from: classes44.dex */
public final class ProfileTraceReportRate {

    @Group(isDefault = true, value = "默认")
    public static final C1990707kE LIZ = new C1990707kE(0.0d);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS346S0000000_48.get$arr$(BuildConfig.VERSION_CODE));
}
