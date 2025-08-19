package com.ss.android.ugc.aweme.widget;

import X.C0XNL;
import X.C1803850wvs;
import X.C887380Ykn;
import X.C887390Yko;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.search.layout.DrawChildOptLinearLayout;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class SearchSuperEllipseLinearLayout extends DrawChildOptLinearLayout {
    public C1803850wvs a;
    public final Lazy b;

    public final C1803850wvs getRectWithSuperEllipseCorner() {
        return this.a;
    }

    private final View getRoundCornerMask() {
        return (View) this.b.getValue();
    }

    public final void setRectWithSuperEllipseCorner(C1803850wvs c1803850wvs) {
        this.a = c1803850wvs;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        C1803850wvs c1803850wvs = this.a;
        if (c1803850wvs != null) {
            c1803850wvs.LIZIZ(getMeasuredWidth(), getMeasuredHeight());
            canvas.clipPath(c1803850wvs.LIZ());
        }
        super.onDraw(canvas);
    }

    @Override // com.ss.android.ugc.aweme.search.layout.DrawChildOptLinearLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.w.SearchSuperEllipseLinearLayout", "com_ss_android_ugc_aweme_widget_SearchSuperEllipseLinearLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchSuperEllipseLinearLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0, 8);
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS852S0100000_21(this, 1058));
        setWillNotDraw(false);
    }

    public final void LIZ(float f, int i) {
        C887390Yko c887390Yko = new C887390Yko();
        c887390Yko.LIZIZ(f, f);
        c887390Yko.LIZ(i);
        getRoundCornerMask().setBackground(c887390Yko);
    }

    public final void LIZJ(int i, int i2) {
        C887380Ykn c887380Ykn = new C887380Ykn(i);
        if (i2 != c887380Ykn.LIZ.getColor()) {
            c887380Ykn.LIZ.setColor(i2);
            c887380Ykn.invalidateSelf();
        }
        getRoundCornerMask().setBackground(c887380Ykn);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        if (this.a == null && getRoundCornerMask().getParent() != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this, getRoundCornerMask());
        }
        super.onMeasure(i, i2);
    }

    public final void LIZIZ(float f, float f2, int i, int i2) {
        C887390Yko c887390Yko = new C887390Yko();
        c887390Yko.LIZIZ(f, f);
        c887390Yko.LIZ(i);
        c887390Yko.LJIIIZ = true;
        c887390Yko.LJIIJJI.setColor(i2);
        c887390Yko.LJIIJJI.setStrokeWidth(f2);
        c887390Yko.LJIIJJI.setStyle(Paint.Style.STROKE);
        c887390Yko.LIZJ = true;
        c887390Yko.invalidateSelf();
        getRoundCornerMask().setBackground(c887390Yko);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        C887380Ykn c887380Ykn;
        super.onLayout(z, i, i2, i3, i4);
        if (this.a == null) {
            if (getRoundCornerMask().getParent() == null) {
                addView(getRoundCornerMask());
            }
            getRoundCornerMask().measure(View.MeasureSpec.makeMeasureSpec(getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(getHeight(), 1073741824));
            Drawable background = getRoundCornerMask().getBackground();
            if ((background instanceof C887380Ykn) && (c887380Ykn = (C887380Ykn) background) != null) {
                c887380Ykn.LIZIZ.LIZIZ(getRoundCornerMask().getMeasuredWidth(), getRoundCornerMask().getMeasuredHeight());
            }
            getRoundCornerMask().layout(getPaddingLeft(), getPaddingTop(), getPaddingLeft() + getWidth(), getPaddingTop() + getHeight());
        }
    }
}
