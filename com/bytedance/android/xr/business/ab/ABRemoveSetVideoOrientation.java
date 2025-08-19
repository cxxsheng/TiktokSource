package com.bytedance.android.xr.business.ab;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;

@ABKey("ab_remove_set_video_orientation")
/* loaded from: classes.dex */
public final class ABRemoveSetVideoOrientation {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((ABRemoveSetVideoOrientation$enable$2) new Function0<Boolean>() { // from class: com.bytedance.android.xr.business.ab.ABRemoveSetVideoOrientation$enable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            Object objCreateFailure;
            Lazy lazy = ABRemoveSetVideoOrientation.LIZ;
            boolean zBooleanValue = false;
            try {
                objCreateFailure = Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "ab_remove_set_video_orientation", 31744, false));
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.x.bu.ab.ABRemoveSetVideoOrientation$enable$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = null;
            }
            Boolean bool = (Boolean) objCreateFailure;
            if (bool != null) {
                zBooleanValue = bool.booleanValue();
            } else {
                Lazy lazy2 = ABRemoveSetVideoOrientation.LIZ;
            }
            return Boolean.valueOf(zBooleanValue);
        }
    });
}
