package com.ss.android.ugc.aweme.poi.widget;

import X.C0XNL;
import android.content.Context;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.Interpolator;
import android.widget.LinearLayout;
import android.widget.Scroller;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes7.dex */
public final class PoiScoreNumberView extends LinearLayout {
    public Scroller a;
    public Interpolator b;
    public int[] c;
    public int d;
    public int e;
    public String f;
    public float g;
    public int h;

    public final int getCurrentIndex() {
        return this.d;
    }

    public final Integer getSize() {
        int[] iArr = this.c;
        if (iArr != null) {
            return Integer.valueOf(iArr.length);
        }
        return null;
    }

    @Override // android.view.View
    public final void computeScroll() {
        Scroller scroller = this.a;
        if (scroller != null && scroller.computeScrollOffset()) {
            scrollTo(scroller.getCurrX(), scroller.getCurrY());
            postInvalidate();
        }
    }

    public final void LIZLLL() {
        int iIntValue;
        Scroller scroller = this.a;
        if (scroller != null && !scroller.isFinished()) {
            Integer size = getSize();
            if (size != null) {
                iIntValue = size.intValue() - 1;
            } else {
                iIntValue = 0;
            }
            int iMin = Math.min((scroller.getCurrY() + (getHeight() / 2)) / getHeight(), iIntValue);
            scroller.abortAnimation();
            scrollTo(scroller.getCurrX(), getHeight() * iMin);
            this.d = iMin;
        }
    }

    public final void LIZ() {
        if (this.a != null) {
            return;
        }
        this.a = new Scroller(getContext(), this.b);
        int[] iArr = this.c;
        if (iArr != null) {
            for (int i : iArr) {
                TextView textView = new TextView(getContext());
                textView.setText(String.valueOf(i));
                textView.setGravity(80);
                textView.setTextSize(2, this.g);
                textView.setTextColor(this.h);
                String str = this.f;
                if (str != null) {
                    textView.setTypeface(Typeface.createFromAsset(getContext().getAssets(), str));
                }
                addView(textView);
            }
        }
        TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.0O2t
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                int iIntValue;
                Integer size = this.a.getSize();
                if (size != null) {
                    iIntValue = size.intValue() - 1;
                } else {
                    iIntValue = 0;
                }
                this.a.LIZIZ(iIntValue);
            }
        });
    }

    public final void setDuration(int i) {
        this.e = i;
    }

    public final void setTextColor(int i) {
        this.h = i;
    }

    public final void setTextSize(float f) {
        this.g = f;
    }

    public final void setData(int[] data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.c = data;
    }

    public final void setInterpolator(Interpolator interpolator) {
        Intrinsics.checkNotNullParameter(interpolator, "interpolator");
        this.b = interpolator;
    }

    public final void setTextFont(String font) {
        Intrinsics.checkNotNullParameter(font, "font");
        this.f = font;
    }

    public final void LIZIZ(int i) {
        int iIntValue;
        Integer size = getSize();
        int currX = 0;
        if (size != null) {
            iIntValue = size.intValue() - 1;
        } else {
            iIntValue = 0;
        }
        int iMin = Math.min(i, iIntValue);
        Scroller scroller = this.a;
        if (scroller != null) {
            currX = scroller.getCurrX();
        }
        scrollTo(currX, i * getHeight());
        this.d = iMin;
        invalidate();
    }

    public final void LIZJ(int i) {
        int iIntValue;
        Integer size = getSize();
        if (size != null) {
            iIntValue = size.intValue() - 1;
        } else {
            iIntValue = 0;
        }
        int iMin = Math.min(i, iIntValue);
        Scroller scroller = this.a;
        if (scroller != null) {
            scroller.startScroll(getScrollX(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this), getScrollX(), (getHeight() * iMin) - GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this), this.e);
        }
        this.d = iMin;
        invalidate();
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.w.PoiScoreNumberView", "com_ss_android_ugc_aweme_poi_widget_PoiScoreNumberView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PoiScoreNumberView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.e = 1000;
        this.g = 16.0f;
        this.h = ViewCompat.MEASURED_STATE_MASK;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int childCount = getChildCount();
        int iMax = 0;
        int iMax2 = 0;
        for (int i3 = 0; i3 < childCount; i3++) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i3);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, "getChildAt(...)");
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
            iMax = Math.max(iMax, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getMeasuredWidth());
            iMax2 = Math.max(iMax2, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getMeasuredHeight());
        }
        setMeasuredDimension(iMax, iMax2);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int childCount = getChildCount();
        int i5 = 0;
        while (i5 < childCount) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i5);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, "getChildAt(...)");
            int i6 = i4 - i2;
            i5++;
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.layout(0, i6 * i5, i3 - i, i6 * i5);
        }
    }
}
