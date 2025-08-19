package com.ss.android.ugc.aweme.commercialize.ab;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;

@ABKey("v1card_form_to_log")
/* loaded from: classes.dex */
public final class V1CardFormToLokiExp {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((V1CardFormToLokiExp$isEnabled$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.commercialize.ab.V1CardFormToLokiExp$isEnabled$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            Object objCreateFailure;
            boolean zBooleanValue = true;
            try {
                objCreateFailure = Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "v1card_form_to_log", 31744, true));
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com1.ab.V1CardFormToLokiExp$isEnabled$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = null;
            }
            Boolean bool = (Boolean) objCreateFailure;
            if (bool != null) {
                zBooleanValue = bool.booleanValue();
            }
            return Boolean.valueOf(zBooleanValue);
        }
    });

    public static boolean LIZIZ() {
        return ((Boolean) LIZ.getValue()).booleanValue();
    }

    public static boolean LIZ(Integer num) {
        if (num == null) {
            return false;
        }
        num.intValue();
        if (num.intValue() != 1 && num.intValue() != 12 && num.intValue() != 2 && num.intValue() != 18 && num.intValue() != 6 && ((num.intValue() != 16 || !((Boolean) TopComplianceToLokiExp.LIZ.getValue()).booleanValue()) && num.intValue() != 11)) {
            num.intValue();
            if (num.intValue() != 4 && num.intValue() != 3) {
                return false;
            }
        }
        return true;
    }
}
