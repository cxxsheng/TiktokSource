package com.ss.android.ugc.aweme.shortvideo;

import X.C1G59;
import X.C530450KkS;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS371S0000000_16;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public final class MicVerificationRealRun implements Runnable {
    public CallbackRunnable _d_p;

    @Override // java.lang.Runnable
    public final void run() {
        try {
            TerminalMonitor.monitorStatusRate("vesdk_event_mic_close", -1, new JSONObject());
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sho.mic16", "ru", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        CreativeMonitorExperiment.LJII("vesdk_event_device_close_error", AFLambdaS371S0000000_16.get$arr$(179));
        C1G59.LIZLLL(C530450KkS.LIZIZ, "te_type", ProfileManager.VERSION);
    }
}
