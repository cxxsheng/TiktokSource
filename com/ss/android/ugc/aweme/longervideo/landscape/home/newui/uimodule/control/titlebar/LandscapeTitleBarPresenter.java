package com.ss.android.ugc.aweme.longervideo.landscape.home.newui.uimodule.control.titlebar;

import X.C1501905na;
import X.C20224513y4;
import X.C956703hq;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.PathInterpolator;
import androidx.fragment.app.Fragment;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.longervideo.landscape.home.experiment.LandscapeLayoutUIOpt;
import com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS477S0200000_4;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class LandscapeTitleBarPresenter extends LandscapeFragmentBasePresenter {
    public View A;
    public final Lazy B;
    public final List<View> u;
    public View v;
    public View w;
    public View x;
    public View y;
    public View z;

    public final ValueAnimator LLLIL() {
        Object value = this.B.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ValueAnimator) value;
    }

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter, com.ss.android.ugc.aweme.kiwi.viewpager.QLifecycleFragmentPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onUnBind() {
        super.onUnBind();
        LLLIL().cancel();
    }

    public final TimeInterpolator LLLIILIL() {
        if (LandscapeLayoutUIOpt.LIZIZ()) {
            return new PathInterpolator(0.58f, 0.0f, 0.16f, 1.0f);
        }
        return new AccelerateDecelerateInterpolator();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LandscapeTitleBarPresenter(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.u = new ArrayList();
        this.B = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 332));
    }

    public final void LLLIZZ(boolean z) {
        long j;
        ViewExtensionsKt.LJIIIIZZ(getView());
        if (z) {
            ViewPropertyAnimator viewPropertyAnimatorAlpha = getView().animate().alpha(1.0f);
            if (LandscapeLayoutUIOpt.LIZIZ()) {
                viewPropertyAnimatorAlpha.translationY(0.0f);
            }
            if (LandscapeLayoutUIOpt.LIZIZ()) {
                j = 400;
            } else {
                j = 300;
            }
            viewPropertyAnimatorAlpha.setDuration(j);
            viewPropertyAnimatorAlpha.setInterpolator(LLLIILIL()).start();
            return;
        }
        getView().animate().cancel();
        getView().setAlpha(1.0f);
        if (!LandscapeLayoutUIOpt.LIZIZ()) {
            return;
        }
        getView().setTranslationY(0.0f);
    }

    public final void LLLILZJ(boolean z) {
        long j;
        if (Intrinsics.areEqual(LLJLLL().a.getValue(), Boolean.TRUE)) {
            return;
        }
        if (z) {
            ViewPropertyAnimator viewPropertyAnimatorAlpha = getView().animate().alpha(0.0f);
            if (LandscapeLayoutUIOpt.LIZIZ()) {
                viewPropertyAnimatorAlpha.translationY(-C1501905na.LIZ(120.0f));
            }
            if (LandscapeLayoutUIOpt.LIZIZ()) {
                j = 400;
            } else {
                j = 300;
            }
            viewPropertyAnimatorAlpha.setDuration(j);
            viewPropertyAnimatorAlpha.withEndAction(new Runnable() { // from class: X.03qw
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ViewExtensionsKt.makeGone(this.a.getView());
                }
            }).setInterpolator(LLLIILIL()).start();
            return;
        }
        getView().animate().cancel();
        getView().setAlpha(0.0f);
        ViewExtensionsKt.makeGone(getView());
        if (!LandscapeLayoutUIOpt.LIZIZ()) {
            return;
        }
        getView().setTranslationY(-C1501905na.LIZ(120.0f));
    }

    public final void LLLILZ(boolean z, boolean z2) {
        float f;
        if (z2) {
            if (LLLIL().isRunning()) {
                LLLIL().cancel();
            }
            if (z) {
                LLLIL().start();
                return;
            } else {
                LLLIL().reverse();
                return;
            }
        }
        List<View> list = this.u;
        if (z) {
            f = 0.0f;
        } else {
            f = 1.0f;
        }
        Iterator it = ((ArrayList) list).iterator();
        while (it.hasNext()) {
            ((View) it.next()).setAlpha(f);
        }
    }

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter
    public final void LLLFZ(View view, QModel qModel) {
        LandscapeFeedItem landscapeFeedItem;
        Intrinsics.checkNotNullParameter(view, "view");
        this.x = getQuery().find(R.id.longer_video_landscape_close).viewNullable();
        this.y = getQuery().find(R.id.p7n).viewNullable();
        this.z = getQuery().find(R.id.longer_video_landscape_user_layout).viewNullable();
        this.v = getQuery().find(R.id.p7o).viewNullable();
        this.w = getQuery().find(R.id.p7k).viewNullable();
        this.A = getQuery().find(R.id.p57).viewNullable();
        List<View> list = this.u;
        C20224513y4.LIZIZ(list, this.v);
        C20224513y4.LIZIZ(list, this.y);
        C20224513y4.LIZIZ(list, this.x);
        C20224513y4.LIZIZ(list, this.z);
        C20224513y4.LIZIZ(list, this.A);
        if (qModel instanceof LandscapeFeedItem) {
            landscapeFeedItem = (LandscapeFeedItem) qModel;
        } else {
            landscapeFeedItem = null;
        }
        LLJLLL().B.observe(getQContext().lifecycleOwner(), new C956703hq(new ALambdaS888S0100000_4(this, 433)));
        LLJZIJLIL().v1.observe(getQContext().lifecycleOwner(), new C956703hq(new ALambdaS477S0200000_4(this, landscapeFeedItem, 64)));
        LLJZIJLIL().i.observe(getQContext().lifecycleOwner(), new C956703hq(new ALambdaS888S0100000_4(this, 434)));
    }
}
