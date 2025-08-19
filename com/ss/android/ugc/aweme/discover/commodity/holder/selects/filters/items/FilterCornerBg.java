package com.ss.android.ugc.aweme.discover.commodity.holder.selects.filters.items;

import X.C0XNL;
import X.C938603ev;
import android.content.Context;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.utils.ScreenUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public class FilterCornerBg extends View {
    public final Paint a;
    public final Paint b;
    public final Paint c;
    public final Path d;
    public final RectF e;
    public float f;
    public float g;
    public float h;
    public boolean i;
    public float j;
    public float k;
    public CornerType l;

    /* renamed from: m, reason: collision with root package name */
    public final float f9389m;
    public float n;
    public float o;

    public final float getBorderWidth() {
        return this.o;
    }

    public final float getBottomRadius() {
        return this.g;
    }

    public final float getExpandHeight() {
        return this.n;
    }

    public final float getLineBottomRadius() {
        return this.h;
    }

    public final float getTopRadius() {
        return this.f;
    }

    public final void setBottomRadius(float f) {
        this.g = f;
    }

    public final void setFromCommodity(boolean z) {
        this.i = z;
    }

    public final void setLineBottomRadius(float f) {
        this.h = f;
    }

    public final void setTopRadius(float f) {
        this.f = f;
    }

    public final void setBorderWidth(float f) {
        this.o = f;
        invalidate();
    }

    public final void setExpandHeight(float f) {
        this.n = f;
        invalidate();
    }

    public final void setPaintColor(int i) {
        this.a.setColor(i);
        invalidate();
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.com5.hol.selects.filters.ite.FilterCornerBg", "com_ss_android_ugc_aweme_discover_commodity_holder_selects_filters_items_FilterCornerBg_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00d6  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onDraw(android.graphics.Canvas r12) {
        /*
            Method dump skipped, instructions count: 397
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.commodity.holder.selects.filters.items.FilterCornerBg.onDraw(android.graphics.Canvas):void");
    }

    public final void LIZJ(float f, float f2) {
        this.l = CornerType.CUSTOM_CORNER;
        this.j = f;
        this.k = f2;
        invalidate();
    }

    public static void LIZLLL(FilterCornerBg filterCornerBg, int i) {
        Paint.Style style = Paint.Style.STROKE;
        float fApplyDimension = TypedValue.applyDimension(1, (float) 0.5d, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
        Intrinsics.checkNotNullParameter(style, "style");
        filterCornerBg.b.setColor(i);
        filterCornerBg.b.setStyle(style);
        filterCornerBg.b.setStrokeWidth(fApplyDimension);
        filterCornerBg.invalidate();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FilterCornerBg(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        Paint paint = new Paint();
        this.a = paint;
        Paint paint2 = new Paint();
        this.b = paint2;
        Paint paint3 = new Paint();
        this.c = paint3;
        this.d = new Path();
        this.e = new RectF(0.0f, 0.0f, 0.0f, 0.0f);
        this.f = C938603ev.LIZ(6);
        this.g = C938603ev.LIZ(6);
        this.h = C938603ev.LIZ(8);
        this.l = CornerType.DEFAULT_CORNER;
        this.f9389m = ScreenUtils.getScreenWidth(context);
        paint.setAntiAlias(true);
        paint2.setAntiAlias(true);
        paint3.setAntiAlias(true);
    }

    public final Path LIZ(int i, int i2) {
        float f = 2;
        float f2 = this.f9389m * f;
        this.d.reset();
        float f3 = i2;
        this.d.moveTo(-f2, this.n + f3);
        this.d.lineTo(0.0f, this.n + f3);
        this.d.lineTo(0.0f, this.f);
        RectF rectF = this.e;
        rectF.left = 0.0f;
        rectF.top = 0.0f;
        float f4 = this.f;
        rectF.right = f4 * f;
        rectF.bottom = f4 * f;
        this.d.arcTo(rectF, -180.0f, 90.0f);
        float f5 = i;
        this.d.lineTo(f5 - this.f, 0.0f);
        RectF rectF2 = this.e;
        float f6 = this.f;
        rectF2.left = f5 - (f6 * f);
        rectF2.right = f5;
        rectF2.top = 0.0f;
        rectF2.bottom = f6 * f;
        this.d.arcTo(rectF2, -90.0f, 90.0f);
        this.d.lineTo(f5, this.n + f3);
        this.d.lineTo(f2, f3 + this.n);
        return this.d;
    }

    public static void LIZIZ(FilterCornerBg filterCornerBg, int i, int i2) {
        Paint.Style style = Paint.Style.STROKE;
        Intrinsics.checkNotNullParameter(style, "style");
        filterCornerBg.c.setColor(i);
        filterCornerBg.c.setStyle(style);
        filterCornerBg.c.setStrokeWidth(1.0f);
        filterCornerBg.a.setColor(i2);
        filterCornerBg.a.setStyle(Paint.Style.FILL);
        filterCornerBg.invalidate();
    }
}
