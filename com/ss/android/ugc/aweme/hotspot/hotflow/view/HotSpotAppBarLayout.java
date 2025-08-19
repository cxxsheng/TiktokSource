package com.ss.android.ugc.aweme.hotspot.hotflow.view;

import X.C0XNL;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.android.material.appbar.AppBarLayout;
import com.im.infra.utils.DuxUnitExtensionKt;
import com.ss.android.ugc.aweme.utils.ViewExKt;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class HotSpotAppBarLayout extends AppBarLayout {
    public final Paint a;
    public boolean b;
    public boolean c;
    public final Lazy d;
    public View e;
    public View f;
    public Function1<? super Integer, Unit> g;

    public final View getMBgView() {
        return this.e;
    }

    public final Function1<Integer, Unit> getMHeightChangeListener() {
        return this.g;
    }

    public final View getMViewPager() {
        return this.f;
    }

    public final boolean getOnlyShowViewPoint() {
        return this.c;
    }

    public final boolean getShouldUseGrayStyle() {
        return this.b;
    }

    private final int getMStatusBarHeight() {
        return ((Number) this.d.getValue()).intValue();
    }

    public final void LIZ() {
        ViewGroup.LayoutParams layoutParams;
        int measuredHeight = getMeasuredHeight();
        if (measuredHeight > 0) {
            View view = this.e;
            if (view != null) {
                layoutParams = view.getLayoutParams();
            } else {
                layoutParams = null;
            }
            if (this.c) {
                if (layoutParams != null) {
                    layoutParams.height = getMStatusBarHeight() + measuredHeight + DuxUnitExtensionKt.dp2px(20);
                }
                View view2 = this.f;
                if (view2 != null) {
                    ViewExKt.LIZJ(DuxUnitExtensionKt.dp2px(20), view2);
                }
            } else if (layoutParams != null) {
                layoutParams.height = getMStatusBarHeight() + measuredHeight;
            }
            View view3 = this.e;
            if (view3 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view3, layoutParams);
            }
        }
        Function1<? super Integer, Unit> function1 = this.g;
        if (function1 != null) {
            function1.invoke(Integer.valueOf(measuredHeight));
        }
    }

    public final void setMHeightChangeListener(Function1<? super Integer, Unit> function1) {
        this.g = function1;
    }

    public final void setMViewPager(View view) {
        this.f = view;
    }

    public final void setOnlyShowViewPoint(boolean z) {
        this.c = z;
    }

    public final void setShouldUseGrayStyle(boolean z) {
        this.b = z;
    }

    public final void setMBgView(View view) {
        this.e = view;
        LIZ();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        if (this.b) {
            canvas.saveLayer(null, this.a, 31);
            super.dispatchDraw(canvas);
            canvas.restore();
            return;
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        if (this.b) {
            canvas.saveLayer(null, this.a, 31);
            super.draw(canvas);
            canvas.restore();
            return;
        }
        super.draw(canvas);
    }

    @Override // com.google.android.material.appbar.AppBarLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.hot.hot2.v.HotSpotAppBarLayout", "com_ss_android_ugc_aweme_hotspot_hotflow_view_HotSpotAppBarLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // com.google.android.material.appbar.AppBarLayout, android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        LIZ();
    }

    public HotSpotAppBarLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Paint paint = new Paint();
        this.a = paint;
        ColorMatrix colorMatrix = new ColorMatrix();
        colorMatrix.setSaturation(0.0f);
        paint.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(context, 285));
    }
}
