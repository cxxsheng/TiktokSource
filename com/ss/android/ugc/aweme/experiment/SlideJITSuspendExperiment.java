package com.ss.android.ugc.aweme.experiment;

import X.C432101fQ;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("slide_jit_thread_suspend_xab")
/* loaded from: classes.dex */
public final class SlideJITSuspendExperiment {

    @Group(isDefault = true)
    public static final C432101fQ LIZ = new C432101fQ("", -1);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((SlideJITSuspendExperiment$value$2) new Function0<C432101fQ>() { // from class: com.ss.android.ugc.aweme.experiment.SlideJITSuspendExperiment$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ C432101fQ invoke() {
            try {
                ABManager aBManager = ABManager.getInstance();
                C432101fQ c432101fQ = SlideJITSuspendExperiment.LIZ;
                C432101fQ c432101fQ2 = (C432101fQ) aBManager.getValueSafely(true, "slide_jit_thread_suspend_xab", 31744, C432101fQ.class, c432101fQ);
                if (c432101fQ2 != null) {
                    return c432101fQ2;
                }
                return c432101fQ;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ex.SlideJITSuspendExperiment$value$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return SlideJITSuspendExperiment.LIZ;
            }
        }
    });
}
