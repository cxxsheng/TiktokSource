package com.ss.android.ugc.aweme.contact.popview;

import X.AbstractC1022380cbR;
import X.C112J;
import X.C1146250fpE;
import X.C19343610fH;
import X.C549160LYx;
import X.C727402lx;
import X.C808500Vgr;
import X.C856600XcF;
import X.InterfaceC19333710dg;
import Y.ADListenerS707S0100000_19;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.ug.legacy.userdialog.UserPopupStrategyImpl;
import com.bytedance.ies.popviewmanager.Trigger;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.ss.android.cloudcontrol.library.utils.Worker;
import com.ss.android.ugc.aweme.bind.BindGuideServiceImpl;
import com.ss.android.ugc.aweme.contact.utils.DouyinContactPermissionDialogHelper;
import com.ss.android.ugc.aweme.service.HomepageCommonService;
import com.ss.android.ugc.aweme.service.IBindGuideService;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class UpLoadBindDialogTask extends AbstractC1022380cbR {
    public final Trigger a;

    @Override // X.InterfaceC1022390cbS
    public final boolean canShowByAppEnvironment(C112J context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return true;
    }

    @Override // X.AbstractC19821912aE, X.C11DT
    public final boolean canShowWithOtherTriggerPop() {
        return false;
    }

    public UpLoadBindDialogTask(Trigger trigger) {
        Intrinsics.checkNotNullParameter(trigger, "trigger");
        this.a = trigger;
    }

    @Override // X.InterfaceC549150LYw
    public final void runAsyncTask(C112J context) {
        Intrinsics.checkNotNullParameter(context, "context");
        C549160LYx.LIZ(this, true);
    }

    @Override // X.InterfaceC1022400cbT
    public final boolean canShowBySync(C112J context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (C727402lx.LIZIZ.forbidShowContactUpLoadBindDialog() || UserPopupStrategyImpl.LIZIZ().LIZ("UpLoadBindDialogColdBootRegistry")) {
            return false;
        }
        IBindGuideService iBindGuideServiceLIZ = BindGuideServiceImpl.LIZ();
        C808500Vgr.LIZ(context);
        if ((!iBindGuideServiceLIZ.LIZJ() && !C19343610fH.LIZIZ.LIZ().LJII()) || !AppMonitor.INSTANCE.isHomeActivityTop() || HomepageCommonService.LJII().LJJIIZI()) {
            return false;
        }
        C19343610fH c19343610fH = C19343610fH.LIZIZ;
        if (c19343610fH.LIZIZ().LJIIIIZZ() && c19343610fH.LIZIZ().LIZLLL() != 2) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC19820312Zy
    public final void showPopView(C112J context, final C856600XcF wrapper) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(wrapper, "wrapper");
        InterfaceC19333710dg interfaceC19333710dgLIZ = C19343610fH.LIZIZ.LIZ();
        Context context2 = context.LIZ;
        C1146250fpE c1146250fpE = new C1146250fpE();
        c1146250fpE.LIZJ("homepage_hot");
        c1146250fpE.LJ("cold_launch");
        DouyinContactPermissionDialogHelper douyinContactPermissionDialogHelperLIZ = interfaceC19333710dgLIZ.LIZ(context2, c1146250fpE.LIZ());
        if (douyinContactPermissionDialogHelperLIZ != null) {
            douyinContactPermissionDialogHelperLIZ.LIZ();
            if (douyinContactPermissionDialogHelperLIZ.LIZIZ()) {
                douyinContactPermissionDialogHelperLIZ.LIZJ(new ALambdaS850S0100000_19(wrapper, 397));
                douyinContactPermissionDialogHelperLIZ.LIZLLL();
                return;
            }
        }
        final WeakReference weakReference = new WeakReference(context.LIZJ());
        Worker.postMain(new Runnable() { // from class: X.0Vsn
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                FragmentActivity fragmentActivity = weakReference.get();
                if (fragmentActivity != null && !fragmentActivity.isFinishing()) {
                    BindGuideServiceImpl.LIZ().LIZLLL(fragmentActivity, new ADListenerS707S0100000_19(wrapper, 11));
                } else {
                    wrapper.LIZIZ();
                }
            }
        }, (int) TimeUnit.SECONDS.toMillis(3L));
    }
}
