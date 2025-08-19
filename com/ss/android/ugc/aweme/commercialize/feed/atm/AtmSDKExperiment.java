package com.ss.android.ugc.aweme.commercialize.feed.atm;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;

@ABKey("atm_auto_rules_config")
/* loaded from: classes.dex */
public final class AtmSDKExperiment {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((AtmSDKExperiment$value$2) new Function0<String>() { // from class: com.ss.android.ugc.aweme.commercialize.feed.atm.AtmSDKExperiment$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String invoke() {
            Object objCreateFailure;
            try {
                ABManager aBManager = ABManager.getInstance();
                Lazy lazy = AtmSDKExperiment.LIZ;
                objCreateFailure = String.valueOf(aBManager.getValueSafely(true, "atm_auto_rules_config", 31744, JsonObject.class, null));
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com1.f.atm.AtmSDKExperiment$value$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
                objCreateFailure = null;
            }
            return (String) objCreateFailure;
        }
    });
}
