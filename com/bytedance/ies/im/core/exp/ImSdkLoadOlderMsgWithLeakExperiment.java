package com.bytedance.ies.im.core.exp;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;

@ABKey("im_sdk_load_older_with_leak_fix")
/* loaded from: classes.dex */
public final class ImSdkLoadOlderMsgWithLeakExperiment {

    @Group(isDefault = true, value = "默认为线上状态")
    public static final boolean DEFAULT = false;
    public static final ImSdkLoadOlderMsgWithLeakExperiment INSTANCE = new ImSdkLoadOlderMsgWithLeakExperiment();
    public static final Lazy isEnable$delegate = LazyKt__LazyJVMKt.lazy((AnonymousClass2) new Function0<Boolean>() { // from class: com.bytedance.ies.im.core.exp.ImSdkLoadOlderMsgWithLeakExperiment.isEnable.2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            Object objCreateFailure;
            try {
                objCreateFailure = Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "im_sdk_load_older_with_leak_fix", 31744, false));
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ie.i.co.exp1.ImSdkLoadOlderMsgWithLeakExperiment$isEnable$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
                objCreateFailure = Boolean.FALSE;
            }
            boolean zBooleanValue = ((Boolean) objCreateFailure).booleanValue();
            CrashlyticsWrapper.log("im_sdk_load_older_with_leak_fix=" + zBooleanValue);
            return Boolean.valueOf(zBooleanValue);
        }
    });

    public final boolean isEnable() {
        return ((Boolean) isEnable$delegate.getValue()).booleanValue();
    }
}
