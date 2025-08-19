package com.ss.android.ugc.aweme.experiment;

import X.C432201fR;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("slide_business_thread_suspend_xab")
/* loaded from: classes.dex */
public final class BusinessSuspendExperiment {

    @Group(isDefault = true)
    public static final C432201fR LIZ = new C432201fR("", -1, null, Boolean.FALSE, -1, null);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((BusinessSuspendExperiment$value$2) new Function0<C432201fR>() { // from class: com.ss.android.ugc.aweme.experiment.BusinessSuspendExperiment$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ C432201fR invoke() {
            try {
                ABManager aBManager = ABManager.getInstance();
                C432201fR c432201fR = BusinessSuspendExperiment.LIZ;
                C432201fR c432201fR2 = (C432201fR) aBManager.getValueSafely(true, "slide_business_thread_suspend_xab", 31744, C432201fR.class, c432201fR);
                if (c432201fR2 != null) {
                    return c432201fR2;
                }
                return c432201fR;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ex.BusinessSuspendExperiment$value$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return BusinessSuspendExperiment.LIZ;
            }
        }
    });
}
