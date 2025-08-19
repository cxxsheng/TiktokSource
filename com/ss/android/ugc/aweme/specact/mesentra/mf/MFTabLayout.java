package com.ss.android.ugc.aweme.specact.mesentra.mf;

import X.C0XNL;
import X.InterfaceC851440XLn;
import android.animation.ValueAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class MFTabLayout extends DmtTabLayout {
    public InterfaceC851440XLn U;
    public final Lazy V;
    public ValueAnimator W;

    public final ValueAnimator getScrollAnimator() {
        return this.W;
    }

    private final float getMinOverScroll() {
        return ((Number) this.V.getValue()).floatValue();
    }

    public final void setOnOverScrollListener(InterfaceC851440XLn l) {
        Intrinsics.checkNotNullParameter(l, "l");
        this.U = l;
    }

    public final void setScrollAnimator(ValueAnimator valueAnimator) {
        Intrinsics.checkNotNullParameter(valueAnimator, "<set-?>");
        this.W = valueAnimator;
    }

    @Override // com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout, android.widget.HorizontalScrollView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.spe.mes4.mf.MFTabLayout", "com_ss_android_ugc_aweme_specact_mesentra_mf_MFTabLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    public final void scrollTo(int i, int i2) {
        super.scrollTo(i, i2);
        InterfaceC851440XLn interfaceC851440XLn = this.U;
        if (interfaceC851440XLn != null) {
            getScrollX();
            interfaceC851440XLn.LJLJJLL();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MFTabLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.V = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(context, 655));
        this.W = new ValueAnimator();
    }

    @Override // com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout, android.view.View
    public final boolean overScrollBy(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, boolean z) {
        float f = i3;
        if (f <= getMinOverScroll()) {
            InterfaceC851440XLn interfaceC851440XLn = this.U;
            if (interfaceC851440XLn != null) {
                interfaceC851440XLn.L(false, true);
            }
        } else if (f >= i5 - getMinOverScroll()) {
            InterfaceC851440XLn interfaceC851440XLn2 = this.U;
            if (interfaceC851440XLn2 != null) {
                interfaceC851440XLn2.L(true, false);
            }
        } else {
            InterfaceC851440XLn interfaceC851440XLn3 = this.U;
            if (interfaceC851440XLn3 != null) {
                interfaceC851440XLn3.L(true, true);
            }
        }
        return super.overScrollBy(i, i2, i3, i4, i5, i6, i7, i8, z);
    }
}
