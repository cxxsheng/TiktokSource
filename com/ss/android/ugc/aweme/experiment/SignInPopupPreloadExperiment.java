package com.ss.android.ugc.aweme.experiment;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("sign_in_popup_preload")
/* loaded from: classes.dex */
public final class SignInPopupPreloadExperiment {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((SignInPopupPreloadExperiment$value$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.experiment.SignInPopupPreloadExperiment$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            boolean booleanValue = false;
            try {
                booleanValue = ABManager.getInstance().getBooleanValue(true, "sign_in_popup_preload", 31744, false);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ex.SignInPopupPreloadExperiment$value$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                Lazy lazy = SignInPopupPreloadExperiment.LIZ;
            }
            return Boolean.valueOf(booleanValue);
        }
    });
}
