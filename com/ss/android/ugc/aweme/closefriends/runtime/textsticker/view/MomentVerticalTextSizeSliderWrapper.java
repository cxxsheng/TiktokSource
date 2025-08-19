package com.ss.android.ugc.aweme.closefriends.runtime.textsticker.view;

import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes12.dex */
public final class MomentVerticalTextSizeSliderWrapper extends FrameLayout {
    public MomentTextSizeSlider a;

    public static /* synthetic */ void getSlider$annotations() {
    }

    public final MomentTextSizeSlider getSlider() {
        MomentTextSizeSlider momentTextSizeSlider = this.a;
        if (momentTextSizeSlider != null) {
            return momentTextSizeSlider;
        }
        "VerticalTextSizeSliderWrapper must include a TextSizeSlider as its child.".toString();
        throw new IllegalArgumentException("VerticalTextSizeSliderWrapper must include a TextSizeSlider as its child.");
    }

    @Override // android.view.ViewGroup
    public final void onViewAdded(View view) {
        super.onViewAdded(view);
        if (this.a == null && (view instanceof MomentTextSizeSlider)) {
            MomentTextSizeSlider momentTextSizeSlider = (MomentTextSizeSlider) view;
            momentTextSizeSlider.setRotation(270.0f);
            this.a = momentTextSizeSlider;
        }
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.clo.ru.tex34.v.MomentVerticalTextSizeSliderWrapper", "com_ss_android_ugc_aweme_closefriends_runtime_textsticker_view_MomentVerticalTextSizeSliderWrapper_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MomentVerticalTextSizeSliderWrapper(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        if (getSlider().getVisibility() != 8) {
            int paddingLeft = ((i3 - i) - getPaddingLeft()) - getPaddingRight();
            int paddingTop = ((i4 - i2) - getPaddingTop()) - getPaddingBottom();
            int paddingLeft2 = getPaddingLeft() + MathKt__MathJVMKt.roundToInt((paddingLeft - paddingTop) * 0.5f);
            int paddingTop2 = getPaddingTop() + MathKt__MathJVMKt.roundToInt((paddingTop - paddingLeft) * 0.5f);
            getSlider().layout(paddingLeft2, paddingTop2, paddingTop + paddingLeft2, paddingLeft + paddingTop2);
        }
    }
}
