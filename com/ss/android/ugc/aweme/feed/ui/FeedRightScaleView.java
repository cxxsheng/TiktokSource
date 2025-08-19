package com.ss.android.ugc.aweme.feed.ui;

import X.C0XNG;
import X.C0XNL;
import X.C1CRW;
import X.C2146908Mm;
import X.C2265751DfW;
import X.C2265771DfY;
import X.C290140BIr;
import X.C805640VcF;
import X.C807250Veq;
import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.crash.Ensure;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.pad.exp.FeedLargeScreenAdaption;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.uisize.utils.UiSizeChangeExtKt;
import com.ss.android.ugc.aweme.pad_api.business.feed.right_menu.bean.PadRightSafeAreaClazz;
import com.ss.android.ugc.aweme.pad_api.fold.IFoldCommonServiceDelegate;
import defpackage.v2;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes13.dex */
public final class FeedRightScaleView extends C1CRW {
    public FeedRightScaleView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4);
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        C0XNG.LIZ(Integer.valueOf(getVisibility()), Integer.valueOf(i), "setVisibility");
        super.setVisibility(i);
    }

    @Override // X.C1CRW, X.C0B6J, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ui.FeedRightScaleView", "com_ss_android_ugc_aweme_feed_ui_FeedRightScaleView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public void setScaleX(float f) {
        C0XNG.LIZ(Float.valueOf(getScaleX()), Float.valueOf(f), "setScaleX");
        if (f < 0.0f) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("FeedRightScaleView.setScaleX: scaleX = ");
            sb.append(f);
            sb.append(" < 0");
            Ensure.ensureNotReachHere(StringBuilderCache.release(sb));
            return;
        }
        super.setScaleX(f);
    }

    @Override // android.view.View
    public void setScaleY(float f) {
        C0XNG.LIZ(Float.valueOf(getScaleY()), Float.valueOf(f), "setScaleY");
        if (f < 0.0f) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("FeedRightScaleView.setScaleY: scaleY = ");
            sb.append(f);
            sb.append(" < 0");
            Ensure.ensureNotReachHere(StringBuilderCache.release(sb));
            return;
        }
        super.setScaleY(f);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        PadRightSafeAreaClazz padRightSafeAreaClazz;
        int i3;
        if (!FeedLargeScreenAdaption.LIZJ() && !C2265751DfW.LIZIZ.LIZJ() && !IFoldCommonServiceDelegate.INSTANCE.LJ()) {
            super.onMeasure(i, i2);
            return;
        }
        C2265751DfW c2265751DfW = C2265751DfW.LIZIZ;
        Context context = getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        C807250Veq c807250VeqLIZLLL = c2265751DfW.LIZLLL((FragmentActivity) context);
        if (c807250VeqLIZLLL == null || (padRightSafeAreaClazz = c807250VeqLIZLLL.LIZ) == null || ((i3 = C2265771DfY.LIZ[padRightSafeAreaClazz.ordinal()]) != 1 && i3 != 2 && i3 != 3 && i3 != 4)) {
            super.onMeasure(i, i2);
        } else {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        }
    }

    public FeedRightScaleView(Context context, AttributeSet attributeSet, int i) {
        super(context, (i & 2) != 0 ? null : attributeSet, 0);
    }

    @Override // X.C0B6J, android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View child, long j) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(child, "child");
        if (C290140BIr.LIZ(child) && super.drawChild(canvas, child, j)) {
            return true;
        }
        return false;
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        float fRoundToInt;
        View view;
        View view2;
        View viewLJIIZILJ;
        ViewGroup viewGroupLIZ;
        super.onLayout(z, i, i2, i3, i4);
        int height = 0;
        float height2 = 0.0f;
        if (FeedLargeScreenAdaption.LIZJ()) {
            if (getMeasuredWidth() != 0 && getMeasuredHeight() != 0 && (viewGroupLIZ = C2146908Mm.LIZ(this)) != null) {
                int bottom = ((viewGroupLIZ.getBottom() - UIUtils.getStatusBarHeight(getContext())) - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 44, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))) - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                View viewLJIIZILJ2 = UiSizeChangeExtKt.LJIIZILJ(R.id._4ld_res_0x7f0ac674, viewGroupLIZ);
                if (viewLJIIZILJ2 != null && viewLJIIZILJ2.getVisibility() != 8) {
                    height = viewLJIIZILJ2.getHeight();
                }
                float height3 = getHeight() + height;
                float f = bottom;
                if (height3 > f) {
                    float f2 = f / height3;
                    if (f2 <= 0.0f) {
                        Ensure.ensureNotReachHere("FeedRightScaleView.scaleV2: scale <= 0");
                        return;
                    }
                    setPivotX(getWidth());
                    setPivotY(getHeight() + height);
                    setScaleX(f2);
                    setScaleY(f2);
                    if (viewLJIIZILJ2 != null) {
                        viewLJIIZILJ2.setPivotX(viewLJIIZILJ2.getWidth());
                        viewLJIIZILJ2.setPivotY(viewLJIIZILJ2.getHeight());
                        viewLJIIZILJ2.setScaleX(f2);
                        viewLJIIZILJ2.setScaleY(f2);
                    }
                } else {
                    setScaleX(1.0f);
                    setScaleY(1.0f);
                    setPivotX(getWidth() / 2.0f);
                    setPivotY(getHeight() / 2.0f);
                    if (viewLJIIZILJ2 != null) {
                        viewLJIIZILJ2.setPivotX(viewLJIIZILJ2.getWidth() / 2.0f);
                        viewLJIIZILJ2.setPivotY(viewLJIIZILJ2.getHeight() / 2.0f);
                        viewLJIIZILJ2.setScaleX(1.0f);
                        viewLJIIZILJ2.setScaleY(1.0f);
                    }
                }
                View viewLJIIZILJ3 = UiSizeChangeExtKt.LJIIZILJ(R.id.oof, viewGroupLIZ);
                if (viewLJIIZILJ3 == null) {
                    return;
                }
                viewLJIIZILJ3.setPivotX(getPivotX());
                viewLJIIZILJ3.setPivotY(getPivotY());
                viewLJIIZILJ3.setScaleX(getScaleX());
                viewLJIIZILJ3.setScaleY(getScaleY());
                return;
            }
            return;
        }
        if (getMeasuredWidth() == 0 || getMeasuredHeight() == 0) {
            return;
        }
        C805640VcF.LIZ(new ALambdaS850S0100000_19(this, 480), null, null, null);
        if (!IFoldCommonServiceDelegate.INSTANCE.LJ()) {
            return;
        }
        C2265751DfW c2265751DfW = C2265751DfW.LIZIZ;
        Context context = getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        C807250Veq c807250VeqLIZLLL = c2265751DfW.LIZLLL((FragmentActivity) context);
        if (c807250VeqLIZLLL == null) {
            return;
        }
        int i5 = C2265771DfY.LIZ[c807250VeqLIZLLL.LIZ.ordinal()];
        if (i5 != 1 && i5 != 2 && i5 != 3 && i5 != 4) {
            setPivotY(0.0f);
            setPivotX(0.0f);
            setScaleX(1.0f);
            setScaleY(1.0f);
            return;
        }
        float f3 = c807250VeqLIZLLL.LIZIZ / 418.0f;
        if (f3 <= 0.0f) {
            Ensure.ensureNotReachHere("FeedRightScaleView.doScaleOnFold: scaleValue <= 0");
            return;
        }
        Object parent = getParent();
        if ((parent instanceof ViewGroup) && (view2 = (View) parent) != null && (viewLJIIZILJ = UiSizeChangeExtKt.LJIIZILJ(R.id._4ld_res_0x7f0ac674, view2)) != null && viewLJIIZILJ.getVisibility() == 8) {
            height = 1;
        }
        if (height != 0) {
            Object parent2 = getParent();
            if ((parent2 instanceof View) && (view = (View) parent2) != null) {
                height2 = view.getHeight();
            }
            fRoundToInt = (height2 - ((getHeight() - height2) * f3)) - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 45, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        } else {
            fRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 45, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) + getHeight();
        }
        setPivotY(fRoundToInt);
        setPivotX(getWidth());
        setScaleX(f3);
        setScaleY(f3);
    }
}
