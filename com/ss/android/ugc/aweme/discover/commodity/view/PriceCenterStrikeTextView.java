package com.ss.android.ugc.aweme.discover.commodity.view;

import X.C0XNL;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.discover.commodity.PriceTextView;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class PriceCenterStrikeTextView extends PriceTextView {
    public final Paint p;
    public float q;

    @Override // com.ss.android.ugc.aweme.discover.commodity.PriceTextView
    public Typeface getTypeface() {
        Typeface DEFAULT = Typeface.DEFAULT;
        Intrinsics.checkNotNullExpressionValue(DEFAULT, "DEFAULT");
        return DEFAULT;
    }

    private final TextView getMostHeightTextView() {
        DmtTextView dmtTextView;
        DmtTextView dmtTextView2;
        if (this.h.getHeight() >= this.g.getHeight()) {
            if (this.h.getHeight() >= this.i.getHeight()) {
                dmtTextView2 = this.h;
            } else {
                dmtTextView2 = this.i;
            }
            Intrinsics.checkNotNull(dmtTextView2);
            return dmtTextView2;
        }
        if (this.g.getHeight() >= this.i.getHeight()) {
            dmtTextView = this.g;
        } else {
            dmtTextView = this.i;
        }
        Intrinsics.checkNotNull(dmtTextView);
        return dmtTextView;
    }

    public final void setStrikeHeight(float f) {
        this.q = f;
        this.p.setStrokeWidth(f);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        float height = getHeight();
        Paint.FontMetrics fontMetrics = getMostHeightTextView().getPaint().getFontMetrics();
        float f = 2;
        float f2 = height - ((fontMetrics.bottom - (fontMetrics.descent / f)) - (fontMetrics.ascent / f));
        canvas.drawLine(getPaddingLeft(), f2, getWidth() - getPaddingRight(), f2, this.p);
    }

    @Override // com.ss.android.ugc.aweme.discover.commodity.PriceTextView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.com5.v.PriceCenterStrikeTextView", "com_ss_android_ugc_aweme_discover_commodity_view_PriceCenterStrikeTextView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PriceCenterStrikeTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        Paint paint = new Paint(1);
        this.p = paint;
        this.q = TypedValue.applyDimension(1, 0.5f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
        setWillNotDraw(false);
        paint.setStrokeWidth(this.q);
    }

    @Override // com.ss.android.ugc.aweme.discover.commodity.PriceTextView
    public final void LIZLLL(float f, float f2, float f3, int i, int i2) {
        this.p.setColor(i2);
        super.LIZLLL(f, f2, f3, i, i2);
    }

    @Override // com.ss.android.ugc.aweme.discover.commodity.PriceTextView
    public final void LJ(float f, float f2, float f3, int i, int i2, boolean z) {
        this.p.setColor(i2);
        super.LJ(f, 11.0f, 11.0f, i, i2, false);
    }
}
