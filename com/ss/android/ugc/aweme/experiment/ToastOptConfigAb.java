package com.ss.android.ugc.aweme.experiment;

import X.C1920870zyc;
import X.C1BXN;
import X.C319650CYe;
import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.share.viewmodel.DialogShowingManager;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;
import kotlin.jvm.internal.Intrinsics;

@ABKey("toast_position_optimize_config")
/* loaded from: classes44.dex */
public final class ToastOptConfigAb {
    public static final ToastOptConfigAb LIZ = new ToastOptConfigAb();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) AFLambdaS346S0000000_48.get$arr$(122));

    @JvmStatic
    public static final C1920870zyc LIZ(int i, Activity activity, boolean z) {
        C319650CYe c319650CYe;
        Set<String> setLIZIZ;
        Object objCreateFailure;
        Set<String> setLIZIZ2;
        Set<String> setLIZJ;
        String simpleName = "";
        boolean zBooleanValue = false;
        if (activity == null) {
            return new C1920870zyc("", false);
        }
        C1BXN c1bxn = C1BXN.LIZIZ;
        if (c1bxn.isMainActivity(activity)) {
            String strW7 = c1bxn.W7();
            if (strW7 != null) {
                simpleName = strW7;
            }
            LIZ.getClass();
            Lazy lazy = LIZIZ;
            C319650CYe c319650CYe2 = (C319650CYe) lazy.getValue();
            if (c319650CYe2 != null && c319650CYe2.LIZ() && !z && simpleName.length() != 0 && i != 80 && ((c319650CYe = (C319650CYe) lazy.getValue()) == null || (setLIZJ = c319650CYe.LIZJ()) == null || !setLIZJ.contains(simpleName))) {
                try {
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ex.ToastOptConfigAb", "commentDialogShowing", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
                if (!DialogShowingManager.Companion.getInstance(activity).isCommentPanelShowing(false)) {
                    try {
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.ex.ToastOptConfigAb", "ecAnchorPanelShowing", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th2));
                    }
                    if (!DialogShowingManager.Companion.getInstance(activity).isECAnchorShowing(false)) {
                        Lazy lazy2 = LIZIZ;
                        C319650CYe c319650CYe3 = (C319650CYe) lazy2.getValue();
                        if (c319650CYe3 != null && (setLIZIZ2 = c319650CYe3.LIZIZ()) != null && setLIZIZ2.contains("homepage_all")) {
                            zBooleanValue = true;
                        } else {
                            C319650CYe c319650CYe4 = (C319650CYe) lazy2.getValue();
                            if (c319650CYe4 != null && (setLIZIZ = c319650CYe4.LIZIZ()) != null && setLIZIZ.contains(simpleName)) {
                                try {
                                    C1BXN c1bxn2 = C1BXN.LIZIZ;
                                    Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                                    objCreateFailure = Boolean.valueOf(Intrinsics.areEqual(c1bxn2.N7((FragmentActivity) activity), "page_feed"));
                                    Result.m1866constructorimpl(objCreateFailure);
                                } catch (Throwable th3) {
                                    CatcherTrace.reportThrowable(th3, "c.s.a.u.aw.ex.ToastOptConfigAb", "isPageEnableOptToast", "java/lang/Throwable", ProfileManager.VERSION);
                                    objCreateFailure = ResultKt.createFailure(th3);
                                    Result.m1866constructorimpl(objCreateFailure);
                                }
                                if (Result.m1872isFailureimpl(objCreateFailure)) {
                                    objCreateFailure = null;
                                }
                                Boolean bool = (Boolean) objCreateFailure;
                                if (bool != null) {
                                    zBooleanValue = bool.booleanValue();
                                }
                            }
                        }
                    }
                }
            }
        } else {
            simpleName = activity.getClass().getSimpleName();
        }
        Intrinsics.checkNotNull(simpleName);
        return new C1920870zyc(simpleName, zBooleanValue);
    }
}
