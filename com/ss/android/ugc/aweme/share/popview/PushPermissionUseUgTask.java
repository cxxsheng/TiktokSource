package com.ss.android.ugc.aweme.share.popview;

import X.C0HDD;
import X.C112J;
import X.C11FQ;
import X.C16EX;
import X.C20525315Dc;
import X.C454070HkY;
import X.C856600XcF;
import Y.AObjectS121S0000000_28;
import Y.AObjectS201S0200000_38;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.popviewmanager.SimpleCustomPopViewTask;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.uikit.base.AbsActivity;
import com.bytedance.pitaya.api.PitayaCoreFactory;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.awemepushapi.PermissionScene;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class PushPermissionUseUgTask extends SimpleCustomPopViewTask {
    @Override // X.AbstractC19821912aE, X.C11DT
    public final boolean canShowWithOtherTriggerPop() {
        return false;
    }

    @Override // X.InterfaceC1022400cbT
    public final boolean canShowBySync(C112J context) {
        Aweme awemeLIZJ;
        final AbsActivity absActivityLIZIZ;
        Intrinsics.checkNotNullParameter(context, "context");
        C16EX c16exLIZLLL = PublishSuccessPopViewUtils.LIZLLL();
        if (c16exLIZLLL == null || (awemeLIZJ = PublishSuccessPopViewUtils.LIZJ(c16exLIZLLL)) == null || PublishSuccessPopViewUtils.LJII(awemeLIZJ) || (absActivityLIZIZ = PublishSuccessPopViewUtils.LIZIZ(context)) == null) {
            return false;
        }
        final String strLJ = PublishSuccessPopViewUtils.LJ(c16exLIZLLL);
        if (strLJ != null) {
            if (Intrinsics.areEqual(ThreadMethodProxy.currentThread(), ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()))) {
                DmtToast.makeNeutralToast(absActivityLIZIZ, strLJ).show();
                return false;
            }
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "PushPermissionUseUgTask_canShowBySync");
            transmitHandler.post(new Runnable() { // from class: X.0ers
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    DmtToast.makeNeutralToast(absActivityLIZIZ, strLJ).show();
                }
            });
            return false;
        }
        if (ABManager.getInstance().getIntValue(false, "ug_uniform_push_permission_guide", 31744, 0) != 1 || !C11FQ.LIZ(c16exLIZLLL, awemeLIZJ) || C0HDD.LIZJ(absActivityLIZIZ)) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC19820312Zy
    public final void showPopView(C112J context, C856600XcF wrapper) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(wrapper, "wrapper");
        AbsActivity absActivityLIZIZ = PublishSuccessPopViewUtils.LIZIZ(context);
        if (absActivityLIZIZ == null) {
            wrapper.LIZJ();
            return;
        }
        ALambdaS922S0100000_38 aLambdaS922S0100000_38 = new ALambdaS922S0100000_38(wrapper, 859);
        boolean zLIZJ = C0HDD.LIZJ(absActivityLIZIZ);
        ((Boolean) AwemePaasTargetUtilsKt.call(new AObjectS121S0000000_28(6))).booleanValue();
        boolean zIsReady = PitayaCoreFactory.getCore(String.valueOf(AppContextManager.INSTANCE.getAppId())).isReady();
        if (!zLIZJ && zIsReady) {
            C20525315Dc c20525315Dc = new C20525315Dc();
            c20525315Dc.LIZ = new WeakReference<>(absActivityLIZIZ);
            c20525315Dc.LIZIZ = aLambdaS922S0100000_38;
            AwemePaasTargetUtilsKt.call(new AObjectS201S0200000_38(absActivityLIZIZ, c20525315Dc, 8));
            TrackerAttributionWrapper.LIZLLL("show_push_dialog_after_publish", "com.ss.android.ugc.aweme.utils.NotificationsHelper", "com.ss.android.ugc.aweme.utils.NotificationsHelper", "tryShowUGPublishPermissionPopupDialog", "(Landroid/content/Context;Lkotlin/jvm/functions/Function1;)V", ProfileManager.VERSION);
            return;
        }
        C454070HkY.LIZ().unregisterPitayaPushPermissionGuideTriggerListener(PermissionScene.SCENE_AFTER_PUBLISH);
        aLambdaS922S0100000_38.invoke(2);
    }
}
