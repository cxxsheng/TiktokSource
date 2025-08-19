package com.ss.android.ugc.aweme.profile.panda.traceMonitor;

import X.C776430URa;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.xiaomi.mipush.sdk.Constants;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;

@SettingsKey("profile_trace_monitor_config")
/* loaded from: classes13.dex */
public final class ProfileTraceMonitorConfigSettings {

    @Group(isDefault = true, value = "默认")
    public static final C776430URa LIZ = new C776430URa(Constants.ASSEMBLE_PUSH_RETRY_INTERVAL, 1000);
    public static final Lazy LIZIZ;
    public static final int LIZJ;
    public static final int LIZLLL;

    static {
        Lazy lazy = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(831));
        LIZIZ = lazy;
        LIZJ = ((C776430URa) lazy.getValue()).LIZIZ();
        LIZLLL = ((C776430URa) lazy.getValue()).LIZ() * 1000000;
    }
}
