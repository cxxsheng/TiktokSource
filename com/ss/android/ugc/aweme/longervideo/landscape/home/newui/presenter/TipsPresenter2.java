package com.ss.android.ugc.aweme.longervideo.landscape.home.newui.presenter;

import X.C1012703qs;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.PathInterpolator;
import androidx.fragment.app.Fragment;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.longervideo.landscape.home.experiment.LandscapeLayoutUIOpt;
import com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.fragment.TipsPresenter;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS477S0200000_4;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class TipsPresenter2 extends TipsPresenter {
    public final Lazy F;
    public float G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TipsPresenter2(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.F = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 378));
    }

    public final void LLLJ(boolean z) {
        ViewExtensionsKt.LJIIIIZZ(getView());
        getView().setTranslationY(this.G);
        ViewPropertyAnimator viewPropertyAnimatorAlpha = getView().animate().alpha(1.0f);
        viewPropertyAnimatorAlpha.setDuration(300L);
        viewPropertyAnimatorAlpha.setInterpolator(new AccelerateDecelerateInterpolator()).start();
    }

    public final void LLLILZJ(boolean z) {
        if (z) {
            ViewPropertyAnimator viewPropertyAnimatorAlpha = getView().animate().alpha(0.0f);
            viewPropertyAnimatorAlpha.setDuration(400L);
            viewPropertyAnimatorAlpha.withEndAction(new Runnable() { // from class: X.08te
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ViewExtensionsKt.makeGone(this.a.getView());
                    this.a.LLJZIJLIL().L.setValue(Boolean.FALSE);
                }
            }).start();
        } else {
            LLJZIJLIL().L.setValue(Boolean.FALSE);
            getView().animate().cancel();
            getView().setAlpha(0.0f);
            ViewExtensionsKt.makeGone(getView());
        }
    }

    public final void LLLIZZ(float f) {
        Boolean value = LLJZIJLIL().L.getValue();
        Boolean bool = Boolean.TRUE;
        if (Intrinsics.areEqual(value, bool)) {
            if (LandscapeLayoutUIOpt.LIZIZ()) {
                getView().animate().translationY(f).setDuration(300L).start();
            } else if (Intrinsics.areEqual(LLJZIJLIL().Z.getValue(), bool)) {
                getView().setAlpha(0.0f);
                getView().setTranslationY(f);
                ViewPropertyAnimator viewPropertyAnimatorAlpha = getView().animate().alpha(1.0f);
                viewPropertyAnimatorAlpha.setDuration(400L);
                viewPropertyAnimatorAlpha.setInterpolator(new PathInterpolator(0.58f, 0.0f, 0.16f, 1.0f)).start();
            } else {
                ViewPropertyAnimator viewPropertyAnimatorAlpha2 = getView().animate().alpha(0.0f);
                viewPropertyAnimatorAlpha2.setDuration(300L);
                viewPropertyAnimatorAlpha2.withEndAction(new Runnable() { // from class: X.08uw
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        if (Intrinsics.areEqual(this.a.LLJZIJLIL().L.getValue(), Boolean.TRUE)) {
                            this.a.LLLJ(true);
                        }
                    }
                }).setInterpolator(new PathInterpolator(0.58f, 0.0f, 0.16f, 1.0f)).start();
            }
        }
        this.G = f;
    }

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.fragment.TipsPresenter, com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter
    public final void LLLFZ(View view, QModel qModel) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.LLLFZ(view, qModel);
        LLJZIJLIL().f1298J.observe(getQContext().lifecycleOwner(), new C1012703qs(new ALambdaS477S0200000_4(view, this, 58)));
        LLJZIJLIL().P1.observe(getQContext().lifecycleOwner(), new C1012703qs(new ALambdaS888S0100000_4(this, 389)), true);
        LLJZIJLIL().Z.observe(getQContext().lifecycleOwner(), new C1012703qs(new ALambdaS888S0100000_4(this, 388)));
    }
}
