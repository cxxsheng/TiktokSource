package com.ss.android.ugc.aweme.searcharticle.detail.presenter;

import X.AbstractC2377509De;
import X.C1068460dnl;
import X.C511210JuW;
import X.InterfaceC1226770hv6;
import android.graphics.Rect;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import androidx.core.widget.NestedScrollView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.searcharticle.detail.presenter.ArticleNestedPresenter;
import com.ss.android.ugc.aweme.searcharticle.detail.view.ArticleNestedLinearLayout;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* loaded from: classes20.dex */
public final class ArticleNestedPresenter extends AbstractC2377509De implements InterfaceC1226770hv6 {
    public ArticleNestedLinearLayout b;
    public View c;
    public NestedScrollView d;
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 1161));

    @Override // X.InterfaceC1226770hv6
    public final void LLLLZIL() {
        Y();
    }

    public final C1068460dnl X() {
        return (C1068460dnl) this.e.getValue();
    }

    @Override // X.AbstractC2377409Dd
    public final void U() {
        this.b = (ArticleNestedLinearLayout) T(R.id.a43);
        this.c = T(R.id.a4q);
        this.d = (NestedScrollView) T(R.id.a4r);
        View view = new View(getQContext().context());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, new ViewGroup.LayoutParams(-1, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 100, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))));
        ArticleNestedLinearLayout articleNestedLinearLayout = this.b;
        NestedScrollView nestedScrollView = null;
        if (articleNestedLinearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nestedView");
            articleNestedLinearLayout = null;
        }
        articleNestedLinearLayout.addView(view);
        ArticleNestedLinearLayout articleNestedLinearLayout2 = this.b;
        if (articleNestedLinearLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nestedView");
            articleNestedLinearLayout2 = null;
        }
        TimonTransmit.android_view_View_post(articleNestedLinearLayout2, new Runnable() { // from class: X.0hv4
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ArticleNestedLinearLayout articleNestedLinearLayout3 = this.a.b;
                if (articleNestedLinearLayout3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("nestedView");
                    articleNestedLinearLayout3 = null;
                }
                ArticleNestedPresenter listener = this.a;
                articleNestedLinearLayout3.getClass();
                Intrinsics.checkNotNullParameter(listener, "listener");
                if (articleNestedLinearLayout3.d > 0) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(articleNestedLinearLayout3);
                    listener.Y();
                }
                articleNestedLinearLayout3.i.add(listener);
            }
        });
        NestedScrollView nestedScrollView2 = this.d;
        if (nestedScrollView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lynxContainer");
        } else {
            nestedScrollView = nestedScrollView2;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(nestedScrollView.getViewTreeObserver(), new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0hv5
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                this.a.Y();
                ArticleNestedLinearLayout articleNestedLinearLayout3 = this.a.b;
                ArticleNestedLinearLayout articleNestedLinearLayout4 = null;
                if (articleNestedLinearLayout3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("nestedView");
                    articleNestedLinearLayout3 = null;
                }
                if (articleNestedLinearLayout3.g) {
                    ArticleNestedLinearLayout articleNestedLinearLayout5 = this.a.b;
                    if (articleNestedLinearLayout5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("nestedView");
                    } else {
                        articleNestedLinearLayout4 = articleNestedLinearLayout5;
                    }
                    articleNestedLinearLayout4.LIZ();
                }
            }
        });
    }

    @Override // X.AbstractC2377409Dd
    public final void V() {
        X().c.observe(getFragment(), new C511210JuW(new ALambdaS910S0100000_26(this, 686)));
        X().d.observe(getFragment(), new C511210JuW(new ALambdaS910S0100000_26(this, 687)));
        X().f2887m.observe(getFragment(), new C511210JuW(new ALambdaS910S0100000_26(this, 688)));
    }

    public final void Y() {
        Rect rect = new Rect();
        NestedScrollView nestedScrollView = this.d;
        View view = null;
        if (nestedScrollView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lynxContainer");
            nestedScrollView = null;
        }
        X().e.postValue(Boolean.valueOf(nestedScrollView.getGlobalVisibleRect(rect)));
        Rect rect2 = new Rect();
        View view2 = this.c;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("commentView");
        } else {
            view = view2;
        }
        X().b.postValue(Boolean.valueOf(view.getGlobalVisibleRect(rect2)));
    }
}
