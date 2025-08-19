package com.bytedance.android.shopping.slice.elements.overlay;

import X.C0XNL;
import X.C324120CgR;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.android.ecom.arch.slice.render.context.SlcDisplayMetrics;
import com.bytedance.android.ecom.arch.slice.render.widget.roundcorner.SlcRoundFrameLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.slice.PdpPageConfig;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class PDPOverLayVG extends SlcRoundFrameLayout {
    public SlcDisplayMetrics c;
    public final Lazy d;
    public final Lazy e;
    public C324120CgR f;

    public final SlcDisplayMetrics getSlcDisplayMetrics() {
        return this.c;
    }

    private final int getDp16() {
        return ((Number) this.d.getValue()).intValue();
    }

    private final int getDp24() {
        return ((Number) this.e.getValue()).intValue();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchHoverEvent(MotionEvent motionEvent) {
        return super.dispatchHoverEvent(motionEvent);
    }

    public final void setSlcDisplayMetrics(SlcDisplayMetrics slcDisplayMetrics) {
        Intrinsics.checkNotNullParameter(slcDisplayMetrics, "<set-?>");
        this.c = slcDisplayMetrics;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PDPOverLayVG(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        Lazy lazy = PdpPageConfig.LIZ;
        this.c = (SlcDisplayMetrics) PdpPageConfig.LIZ.getValue();
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 1010));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 1011));
    }

    @Override // com.bytedance.android.ecom.arch.slice.render.widget.roundcorner.SlcRoundFrameLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.sl.ele.ov.PDPOverLayVG", "com_bytedance_android_shopping_slice_elements_overlay_PDPOverLayVG_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (getChildCount() == 2) {
            View childAt = getChildAt(0);
            Intrinsics.checkNotNullExpressionValue(childAt, "getChildAt(...)");
            View childAt2 = getChildAt(1);
            Intrinsics.checkNotNullExpressionValue(childAt2, "getChildAt(...)");
            int i5 = i3 - i;
            int i6 = i4 - i2;
            if (childAt.getMeasuredWidth() + (childAt2.getMeasuredWidth() - getDp24()) + getDp16() > i5) {
                childAt2.layout(i5 - childAt2.getMeasuredWidth(), 0, i5, i6);
                C324120CgR c324120CgR = this.f;
                if (c324120CgR != null) {
                    c324120CgR.LIZ(true);
                    return;
                }
                return;
            }
            int measuredWidth = (childAt.getMeasuredWidth() + getDp16()) - getDp24();
            childAt2.layout(measuredWidth, 0, childAt2.getMeasuredWidth() + measuredWidth, i6);
        }
    }
}
