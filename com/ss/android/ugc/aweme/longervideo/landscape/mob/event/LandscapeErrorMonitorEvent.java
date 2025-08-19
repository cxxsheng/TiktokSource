package com.ss.android.ugc.aweme.longervideo.landscape.mob.event;

import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.longervideo.landscape.mob.MobDSLKt;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class LandscapeErrorMonitorEvent {
    public String LIZ;
    public Integer LIZIZ;
    public String LIZJ;
    public Map<String, String> LIZLLL;

    public final void LIZLLL() {
        MobDSLKt.LIZIZ("landscape_error_monitor", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault(), new ALambdaS888S0100000_4(this, 528));
    }

    public final void LIZ(String enterFrom) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        this.LIZ = enterFrom;
    }

    public final void LIZIZ(int i) {
        this.LIZIZ = Integer.valueOf(i);
    }

    public final void LIZJ(Map extras) {
        Intrinsics.checkNotNullParameter(extras, "extras");
        this.LIZLLL = extras;
    }
}
