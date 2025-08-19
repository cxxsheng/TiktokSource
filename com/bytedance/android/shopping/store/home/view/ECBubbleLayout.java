package com.bytedance.android.shopping.store.home.view;

import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.store.tabkit.view.RedDotView;
import com.bytedance.android.ui.ec.widget.ecdraweeview.ECDraweeView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class ECBubbleLayout extends FrameLayout {
    public final Lazy a;
    public final Lazy b;
    public final Lazy c;

    private final ECDraweeView getBubbleView() {
        Object value = this.b.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ECDraweeView) value;
    }

    private final ECDraweeView getIconView() {
        Object value = this.a.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ECDraweeView) value;
    }

    private final RedDotView getRedDotView() {
        Object value = this.c.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (RedDotView) value;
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.sto.hom.v.ECBubbleLayout", "com_bytedance_android_shopping_store_home_view_ECBubbleLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        setMeasuredDimension(getIconView().getMeasuredWidth(), getIconView().getMeasuredHeight());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECBubbleLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 51));
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 50));
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 52));
        setClipChildren(false);
    }

    public static void LIZ(int i, int i2, View view) {
        view.layout(i2 - (view.getMeasuredWidth() / 2), i - (view.getMeasuredHeight() / 2), (i2 - (view.getMeasuredWidth() / 2)) + view.getMeasuredWidth(), (i - (view.getMeasuredHeight() / 2)) + view.getMeasuredHeight());
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int right = getIconView().getRight();
        int top = getIconView().getTop();
        LIZ(top, right, getRedDotView());
        LIZ(top, right, getBubbleView());
    }
}
