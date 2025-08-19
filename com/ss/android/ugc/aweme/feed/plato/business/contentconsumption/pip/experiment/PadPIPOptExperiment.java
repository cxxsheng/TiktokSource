package com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.pip.experiment;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;

@ABKey("pad_pip_optimize_keva")
/* loaded from: classes.dex */
public final class PadPIPOptExperiment {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.pip.experiment.PadPIPOptExperiment$expValue$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            int intValue = 0;
            try {
                intValue = ABManager.getInstance().getIntValue(true, "pad_pip_optimize_keva", 31744, 0);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.pla1.bu.con6.pip.ex.PadPIPOptExperiment$expValue$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                Lazy lazy = PadPIPOptExperiment.LIZ;
            }
            return Integer.valueOf(intValue);
        }
    });
}
