package com.bytedance.locallife.aweme.groupon.basic.ui;

import X.C0XNL;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.appcompat.view.ContextThemeWrapper;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.android.material.appbar.AppBarLayout;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes6.dex */
public final class AppCompatAppBarLayout extends AppBarLayout {
    public boolean a;
    public float b;
    public final float c;
    public final Drawable d;
    public final Drawable e;
    public int f;
    public int g;

    public final void setTabLayoutHeight(float f) {
        this.b = f;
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
                CatcherTrace.reportThrowable(e, "c.b.lo.aw.groupon.bas1.ui.AppCompatAppBarLayout", "com_bytedance_locallife_aweme_groupon_basic_ui_AppCompatAppBarLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        if (!this.a) {
            return;
        }
        this.f = 0;
        if (getHeight() > this.c + this.b) {
            this.f = (int) ((getHeight() - this.c) - this.b);
        }
        Drawable drawable = this.d;
        if (drawable != null) {
            drawable.setBounds(0, this.f, getWidth(), RangesKt___RangesKt.coerceAtLeast((int) (getHeight() - this.b), 0));
            drawable.draw(canvas);
        }
        this.g = 0;
        if (getHeight() > this.b) {
            this.g = (int) (getHeight() - this.b);
        }
        Drawable drawable2 = this.e;
        if (drawable2 != null) {
            drawable2.setBounds(0, this.g, getWidth(), getHeight());
            drawable2.draw(canvas);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppCompatAppBarLayout(Context context, AttributeSet attributeSet) {
        super(new ContextThemeWrapper(context, R.style.__res_0x7f120292), attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 44, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        this.c = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 86, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        this.d = AppCompatResources.getDrawable(getContext(), R.drawable.__res_0x7f084a4c);
        this.e = AppCompatResources.getDrawable(getContext(), R.drawable.__res_0x7f084a4d);
    }
}
