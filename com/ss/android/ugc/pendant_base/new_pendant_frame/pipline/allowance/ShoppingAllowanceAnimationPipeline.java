package com.ss.android.ugc.pendant_base.new_pendant_frame.pipline.allowance;

import X.C1128370fMO;
import X.C1128560fMh;
import X.C1129790fOg;
import X.InterfaceC1126390fJC;
import X.InterfaceC1128650fMq;
import X.InterfaceC1128660fMr;
import Y.AConsumerS112S0100000_25;
import android.animation.Animator;
import android.text.TextUtils;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.pendant.config.PendantState;
import com.ss.android.ugc.pendant_base.new_pendant_frame.allowance.AllowancePendantPresenter;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS909S0100000_25;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class ShoppingAllowanceAnimationPipeline extends C1128370fMO implements InterfaceC1128650fMq, Animator.AnimatorListener {
    public DelegateAnimatorListener _d_p;
    public final List<Function0<Unit>> b = new ArrayList();
    public C1129790fOg c;

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
    }

    @Override // X.InterfaceC1128650fMq
    public final void LJIIJJI() {
        AllowancePendantPresenter allowancePendantPresenter;
        int i;
        ALog.i("ShoppingAllowanceAnimationPipeline", "invokeAnimationEnd");
        C1128560fMh c1128560fMhLJFF = LJFF();
        PendantState pendantState = null;
        if (c1128560fMhLJFF != null) {
            pendantState = c1128560fMhLJFF.e;
        }
        if (pendantState == PendantState.FINISH) {
            C1129790fOg c1129790fOg = this.c;
            if (c1129790fOg != null) {
                i = c1129790fOg.LIZLLL;
            } else {
                i = 2;
            }
            Observable.timer(i, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).subscribeOn(Schedulers.io()).subscribe(new AConsumerS112S0100000_25((Function1) new ALambdaS909S0100000_25(this, 297), 157));
            return;
        }
        C1128560fMh c1128560fMhLJFF2 = LJFF();
        if (c1128560fMhLJFF2 != null) {
            c1128560fMhLJFF2.updatePendantState(c1128560fMhLJFF2.e, true);
        }
        Iterator it = ((ArrayList) this.b).iterator();
        while (it.hasNext()) {
            ((Function0) it.next()).invoke();
        }
        C1128560fMh c1128560fMhLJFF3 = LJFF();
        if (!(c1128560fMhLJFF3 instanceof AllowancePendantPresenter) || (allowancePendantPresenter = (AllowancePendantPresenter) c1128560fMhLJFF3) == null) {
            return;
        }
        InterfaceC1126390fJC interfaceC1126390fJCLLZZ = allowancePendantPresenter.getTopView();
        if (interfaceC1126390fJCLLZZ != null) {
            ((InterfaceC1128660fMr) interfaceC1126390fJCLLZZ).updateProgress(0.0f);
        }
        allowancePendantPresenter.l.LIZJ.LJ(0.0f);
        C1129790fOg c1129790fOg2 = this.c;
        if (c1129790fOg2 == null || !c1129790fOg2.LIZJ || !allowancePendantPresenter.LLZZJLIL()) {
            return;
        }
        allowancePendantPresenter.startPendantCount();
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        LJIIJJI();
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        LJIIJJI();
    }

    @Override // X.InterfaceC1128650fMq
    public final void LJIJI(C1129790fOg animationConfig, InterfaceC1128660fMr view, Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(animationConfig, "animationConfig");
        Intrinsics.checkNotNullParameter(view, "view");
        ALog.i("ShoppingAllowanceAnimationPipeline", "startAnimation");
        this.c = animationConfig;
        if (function0 != null) {
            ((ArrayList) this.b).add(function0);
        }
        if (animationConfig.LIZIZ && animationConfig.LIZ) {
            view.LLIFFJFJJ(animationConfig, this);
        }
        if (!TextUtils.isEmpty(animationConfig.LJ) && LJFF() != null) {
            String text = animationConfig.LJ;
            Intrinsics.checkNotNullParameter(text, "text");
        }
    }
}
