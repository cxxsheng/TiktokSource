package com.bytedance.android.shopping.inflow.cardui.mixed.productcard.indicator;

import X.C0XNL;
import X.C342420DNt;
import X.RunnableC342430DNu;
import Y.AUListenerS194S0100000_7;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.inflow.cardui.mixed.productcard.indicator.MixedProductCardProgressIndicator;
import com.bytedance.android.shopping.inflow.cardui.product.header.indicator.ProductCardProgressIndicator;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.ALambdaS891S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes53.dex */
public final class MixedProductCardProgressIndicator extends FrameLayout {
    public static final /* synthetic */ int k = 0;
    public RecyclerView a;
    public final ProductCardProgressIndicator b;
    public int c;
    public int d;
    public Function1<? super Integer, Boolean> e;
    public final Lazy f;
    public final C342420DNt g;
    public final AUListenerS194S0100000_7 h;
    public RunnableC342430DNu i;
    public boolean j;

    public final Function1<Integer, Boolean> getSelectListener() {
        return this.e;
    }

    public final ValueAnimator getAnimator() {
        Object value = this.f.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ValueAnimator) value;
    }

    public final void LIZIZ() {
        getAnimator().removeAllUpdateListeners();
        getAnimator().removeAllListeners();
        getAnimator().cancel();
    }

    public final void LIZ() {
        if (this.j || this.d >= this.c || getAnimator().isRunning()) {
            return;
        }
        getAnimator().addUpdateListener(this.h);
        TimonTransmit.android_animation_Animator_addListener(getAnimator(), this.g);
        getAnimator().start();
    }

    public final void setSelectListener(Function1<? super Integer, Boolean> function1) {
        this.e = function1;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.sh.inf6.cardui.mix7.pro104.ind1.MixedProductCardProgressIndicator", "com_bytedance_android_shopping_inflow_cardui_mixed_productcard_indicator_MixedProductCardProgressIndicator_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZJ(float f, boolean z) {
        this.b.LIZJ(f);
        if (z) {
            int i = this.d + 1;
            if (i <= this.c) {
                this.i = new RunnableC342430DNu(this);
                RecyclerView recyclerView = this.a;
                if (recyclerView != null) {
                    recyclerView.smoothScrollToPosition(i);
                    return;
                }
                return;
            }
            this.j = true;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v10, types: [X.0DNt] */
    public MixedProductCardProgressIndicator(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(30));
        this.h = new AUListenerS194S0100000_7(this, 10);
        FrameLayout.inflate(context, R.layout.__res_0x7f0d34d5, this);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ivj);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.b = (ProductCardProgressIndicator) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.g = new AnimatorListenerAdapter() { // from class: X.0DNt
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.a.getAnimator().removeAllUpdateListeners();
                this.a.getAnimator().removeAllListeners();
                this.a.LIZJ(1.0f, true);
                MixedProductCardProgressIndicator mixedProductCardProgressIndicator = this.a;
                if (mixedProductCardProgressIndicator.d + 1 == mixedProductCardProgressIndicator.c) {
                    ProductCardProgressIndicator productCardProgressIndicator = mixedProductCardProgressIndicator.b;
                    if (productCardProgressIndicator != null) {
                        productCardProgressIndicator.LIZIZ(0.0f, 0);
                    }
                    RecyclerView recyclerView = this.a.a;
                    if (recyclerView != null) {
                        recyclerView.scrollToPosition(0);
                    }
                    MixedProductCardProgressIndicator mixedProductCardProgressIndicator2 = this.a;
                    mixedProductCardProgressIndicator2.d = 0;
                    mixedProductCardProgressIndicator2.LIZ();
                }
            }
        };
        this.e = new ALambdaS891S0100000_7(this, 388);
    }
}
