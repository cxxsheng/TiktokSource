package com.ss.android.ugc.pendant_base.pipeline;

import X.C1129760fOd;
import X.C1129790fOg;
import X.C1131800fRv;
import X.InterfaceC1128650fMq;
import X.InterfaceC1128660fMr;
import Y.AConsumerS112S0100000_25;
import android.animation.Animator;
import android.text.TextUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.pendant.config.PendantState;
import com.ss.android.ugc.pendant_base.presenter.BasePendantPresenter;
import com.ss.android.ugc.pendant_base.presenter.VideoCountPresenter;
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
public class DefaultAnimationPipeline extends C1129760fOd implements InterfaceC1128650fMq, Animator.AnimatorListener {
    public DelegateAnimatorListener _d_p;
    public final List<Function0<Unit>> b = new ArrayList();
    public C1129790fOg c;

    public boolean LJJIFFI() {
        return true;
    }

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
        VideoCountPresenter videoCountPresenter;
        BasePendantPresenter basePendantPresenterLJJI = LJJI();
        PendantState pendantState = null;
        if (basePendantPresenterLJJI != null) {
            pendantState = basePendantPresenterLJJI.h;
        }
        if (pendantState == PendantState.FINISH) {
            Intrinsics.checkNotNull(this.c);
            Observable.timer(r0.LIZLLL, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).subscribeOn(Schedulers.io()).subscribe(new AConsumerS112S0100000_25((Function1) new ALambdaS909S0100000_25(this, 303), 161));
            return;
        }
        BasePendantPresenter basePendantPresenterLJJI2 = LJJI();
        if (basePendantPresenterLJJI2 != null) {
            basePendantPresenterLJJI2.updatePendantState(basePendantPresenterLJJI2.h, true);
        }
        Iterator it = ((ArrayList) this.b).iterator();
        while (it.hasNext()) {
            ((Function0) it.next()).invoke();
        }
        C1129790fOg c1129790fOg = this.c;
        Intrinsics.checkNotNull(c1129790fOg);
        if (!c1129790fOg.LIZJ) {
            return;
        }
        BasePendantPresenter basePendantPresenterLJJI3 = LJJI();
        if (!(basePendantPresenterLJJI3 instanceof VideoCountPresenter) || (videoCountPresenter = (VideoCountPresenter) basePendantPresenterLJJI3) == null) {
            return;
        }
        C1131800fRv c1131800fRv = videoCountPresenter.q;
        if (!c1131800fRv.c) {
            videoCountPresenter.updateProgress(0.0f);
        } else {
            if (c1131800fRv.LJJIJL()) {
                return;
            }
            videoCountPresenter.startPendantCount();
        }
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
        BasePendantPresenter basePendantPresenterLJJI;
        Intrinsics.checkNotNullParameter(animationConfig, "animationConfig");
        Intrinsics.checkNotNullParameter(view, "view");
        this.c = animationConfig;
        if (function0 != null) {
            ((ArrayList) this.b).add(function0);
        }
        if (LJJIFFI() && animationConfig.LIZIZ && animationConfig.LIZ) {
            view.LLIFFJFJJ(animationConfig, this);
        }
        if (!TextUtils.isEmpty(animationConfig.LJ) && (basePendantPresenterLJJI = LJJI()) != null) {
            basePendantPresenterLJJI.updateText(animationConfig.LJ);
        }
    }
}
