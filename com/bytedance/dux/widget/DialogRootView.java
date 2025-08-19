package com.bytedance.dux.widget;

import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.core.view.ViewGroupKt;
import androidx.core.widget.NestedScrollView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.common.DuxConfig;
import com.bytedance.dux.common.PadAdaptScene;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes14.dex */
public final class DialogRootView extends RadiusLayout {
    public FrameLayout h;

    public final FrameLayout getContentContainer() {
        return this.h;
    }

    private final int getMaxHeight() {
        boolean z = DuxConfig.LIZ;
        if (!DuxConfig.LIZIZ(PadAdaptScene.DIALOG)) {
            Intrinsics.checkNotNullExpressionValue(getContext(), "getContext(...)");
            return (int) (DuxUnitExtensionKt.LIZIZ(r0) * 0.8d);
        }
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        DuxWindowAdaptManager.INSTANCE.getClass();
        int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, DuxWindowAdaptManager.LJII(context).getHeight(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        if (iRoundToInt >= MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 705, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))) {
            return MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 460, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        }
        return Math.min((int) (iRoundToInt * 0.73d), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 460, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
    }

    public final void setContentContainer(FrameLayout frameLayout) {
        this.h = frameLayout;
    }

    @Override // com.bytedance.dux.widget.RadiusLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.du.w.DialogRootView", "com_bytedance_dux_widget_DialogRootView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DialogRootView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int iMakeMeasureSpec;
        int maxHeight = getMaxHeight();
        int size = View.MeasureSpec.getSize(i2);
        int mode = View.MeasureSpec.getMode(i2);
        if (mode != Integer.MIN_VALUE) {
            if (mode != 0) {
                iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(Math.min(size, maxHeight), 1073741824);
            } else {
                iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(maxHeight, Integer.MIN_VALUE);
            }
        } else {
            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(Math.min(size, maxHeight), Integer.MIN_VALUE);
        }
        super.onMeasure(i, iMakeMeasureSpec);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        FrameLayout frameLayout = this.h;
        if (frameLayout == null) {
            super.addView(view, i, layoutParams);
        } else {
            frameLayout.addView(view, i, layoutParams);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DialogRootView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        boolean z = DuxConfig.LIZ;
        if (DuxConfig.LIZIZ(PadAdaptScene.DIALOG)) {
            NestedScrollView nestedScrollView = new NestedScrollView(context);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(nestedScrollView, new FrameLayout.LayoutParams(-1, -2));
            FrameLayout frameLayout = new FrameLayout(context);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, new FrameLayout.LayoutParams(-1, -2));
            this.h = frameLayout;
            for (View view : ViewGroupKt.getChildren(this)) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this, view);
                FrameLayout frameLayout2 = this.h;
                if (frameLayout2 != null) {
                    frameLayout2.addView(view);
                }
            }
            FrameLayout frameLayout3 = this.h;
            Intrinsics.checkNotNull(frameLayout3);
            nestedScrollView.addView(frameLayout3);
            super.addView(nestedScrollView, -1, nestedScrollView.getLayoutParams());
        }
    }
}
