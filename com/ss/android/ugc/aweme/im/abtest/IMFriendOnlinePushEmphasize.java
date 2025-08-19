package com.ss.android.ugc.aweme.im.abtest;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

@ABKey("im_online_push_view_opt")
/* loaded from: classes.dex */
public final class IMFriendOnlinePushEmphasize {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((IMFriendOnlinePushEmphasize$value$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.im.abtest.IMFriendOnlinePushEmphasize$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            Object objCreateFailure;
            Lazy lazy = IMFriendOnlinePushEmphasize.LIZ;
            boolean zBooleanValue = false;
            try {
                objCreateFailure = Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "im_online_push_view_opt", 31744, false));
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.ab.IMFriendOnlinePushEmphasize$value$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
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

    public static boolean LIZ(String str) {
        if (!((Boolean) LIZ.getValue()).booleanValue()) {
            return false;
        }
        if (!Intrinsics.areEqual(str, "notify_online_friends") && !Intrinsics.areEqual(str, "launch_remind")) {
            return false;
        }
        return true;
    }
}
