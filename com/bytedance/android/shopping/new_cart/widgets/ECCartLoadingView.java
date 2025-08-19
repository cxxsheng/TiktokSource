package com.bytedance.android.shopping.new_cart.widgets;

import X.C0XNL;
import X.C360930Dyi;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.ui.ec.widget.loading.ECDuxLoadingAnimationView;
import com.bytedance.android.ui.ec.widget.loading.ECSloganLoadingAnimationView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class ECCartLoadingView extends ConstraintLayout {
    public final Lazy a;
    public final Lazy b;
    public final Lazy c;
    public final AtomicBoolean d;
    public C360930Dyi e;

    public final ECDuxLoadingAnimationView getBallAnimationView() {
        Object value = this.c.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ECDuxLoadingAnimationView) value;
    }

    public final C360930Dyi getCartObjectContainer() {
        C360930Dyi c360930Dyi = this.e;
        if (c360930Dyi != null) {
            return c360930Dyi;
        }
        Intrinsics.throwUninitializedPropertyAccessException("cartObjectContainer");
        return null;
    }

    public final View getRlBar() {
        Object value = this.a.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (View) value;
    }

    public final ECSloganLoadingAnimationView getSloganAnimationView() {
        Object value = this.b.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ECSloganLoadingAnimationView) value;
    }

    public final void setCartObjectContainer(C360930Dyi c360930Dyi) {
        Intrinsics.checkNotNullParameter(c360930Dyi, "<set-?>");
        this.e = c360930Dyi;
    }

    public final void setNeedHint(boolean z) {
        this.d.set(z);
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.new7.wid.ECCartLoadingView", "com_bytedance_android_shopping_new_cart_widgets_ECCartLoadingView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ECCartLoadingView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECCartLoadingView(Context context, AttributeSet attributeSet, int i) throws Throwable {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 741));
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 742));
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 740));
        this.d = new AtomicBoolean(true);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d0c6b, this, true);
    }
}
