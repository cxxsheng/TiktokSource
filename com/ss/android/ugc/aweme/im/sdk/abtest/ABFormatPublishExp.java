package com.ss.android.ugc.aweme.im.sdk.abtest;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;

@ABKey("im_format_message_publish")
/* loaded from: classes.dex */
public final class ABFormatPublishExp {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((ABFormatPublishExp$enable$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.im.sdk.abtest.ABFormatPublishExp$enable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            boolean z;
            if (!((Boolean) ABFormatPublishExp.LIZIZ.getValue()).booleanValue() && !((Boolean) IMFormatHistoryPublishV2Exp.LIZ.getValue()).booleanValue()) {
                z = false;
            } else {
                z = true;
            }
            return Boolean.valueOf(z);
        }
    });
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((ABFormatPublishExp$expValue$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.im.sdk.abtest.ABFormatPublishExp$expValue$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            Object objCreateFailure;
            Lazy lazy = ABFormatPublishExp.LIZ;
            boolean zBooleanValue = false;
            try {
                objCreateFailure = Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "im_format_message_publish", 31744, false));
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.sd.ab.ABFormatPublishExp$expValue$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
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

    public static boolean LIZ() {
        return ((Boolean) LIZ.getValue()).booleanValue();
    }
}
