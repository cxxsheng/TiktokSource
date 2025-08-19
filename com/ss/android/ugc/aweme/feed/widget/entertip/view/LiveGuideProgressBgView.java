package com.ss.android.ugc.aweme.feed.widget.entertip.view;

import X.C0ODN;
import X.C0ODP;
import X.C0ODQ;
import X.C0ODR;
import X.C0ODS;
import X.C0XNL;
import X.C1EWD;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class LiveGuideProgressBgView extends View {
    public final int a;
    public final float b;
    public final int c;
    public final int d;
    public int e;
    public float f;
    public int g;
    public int h;
    public C0ODN i;
    public C0ODN j;
    public Paint k;
    public List<? extends C0ODP> l;

    /* renamed from: m, reason: collision with root package name */
    public float f10185m;
    public final Path n;

    public final int getStrokeColor() {
        return this.g;
    }

    public final float getStrokeWidth() {
        return this.f;
    }

    public final void LIZJ() {
        this.n.reset();
        this.e = this.a;
        this.f = this.b;
        this.g = this.c;
        this.h = this.d;
        LIZ(getWidth(), getHeight());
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.w.ent84.v.LiveGuideProgressBgView", "com_ss_android_ugc_aweme_feed_widget_entertip_view_LiveGuideProgressBgView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        C0ODN c0odn = this.i;
        Paint paint = null;
        if (c0odn == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentPaintInfo");
            c0odn = null;
        }
        RectF rectF = c0odn.LIZIZ;
        C0ODN c0odn2 = this.i;
        if (c0odn2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentPaintInfo");
            c0odn2 = null;
        }
        float f = c0odn2.LIZJ;
        C0ODN c0odn3 = this.i;
        if (c0odn3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentPaintInfo");
            c0odn3 = null;
        }
        float f2 = c0odn3.LIZJ;
        C0ODN c0odn4 = this.i;
        if (c0odn4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentPaintInfo");
            c0odn4 = null;
        }
        canvas.drawRoundRect(rectF, f, f2, c0odn4.LIZ);
        C0ODN c0odn5 = this.j;
        if (c0odn5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("strokePaintInfo");
            c0odn5 = null;
        }
        RectF rectF2 = c0odn5.LIZIZ;
        C0ODN c0odn6 = this.j;
        if (c0odn6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("strokePaintInfo");
            c0odn6 = null;
        }
        float f3 = c0odn6.LIZJ;
        C0ODN c0odn7 = this.j;
        if (c0odn7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("strokePaintInfo");
            c0odn7 = null;
        }
        float f4 = c0odn7.LIZJ;
        C0ODN c0odn8 = this.j;
        if (c0odn8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("strokePaintInfo");
            c0odn8 = null;
        }
        canvas.drawRoundRect(rectF2, f3, f4, c0odn8.LIZ);
        Path path = this.n;
        Paint paint2 = this.k;
        if (paint2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("progressPaint");
        } else {
            paint = paint2;
        }
        canvas.drawPath(path, paint);
    }

    public final void LJ(float f) {
        float f2 = f * this.f10185m;
        List<? extends C0ODP> list = this.l;
        List<? extends C0ODP> list2 = null;
        if (list == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stepList");
            list = null;
        }
        for (C0ODP c0odp : list) {
            float f3 = 0.0f;
            if (f2 > 0.0f) {
                f3 = c0odp.LIZ;
                if (f2 < f3) {
                    f3 = f2;
                }
            }
            c0odp.LIZIZ = f3;
            f2 -= f3;
        }
        this.n.reset();
        List<? extends C0ODP> list3 = this.l;
        if (list3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stepList");
        } else {
            list2 = list3;
        }
        for (C0ODP c0odp2 : list2) {
            if (!c0odp2.LIZ()) {
                break;
            }
            if (c0odp2 instanceof C0ODR) {
                Path path = this.n;
                C0ODR c0odr = (C0ODR) c0odp2;
                float f4 = c0odr.LIZJ;
                float f5 = c0odr.LJ;
                float f6 = c0odr.LIZIZ;
                path.lineTo(f4 + (f5 * f6), c0odr.LIZLLL + (c0odr.LJFF * f6));
            } else if (c0odp2 instanceof C0ODS) {
                C0ODS c0ods = (C0ODS) c0odp2;
                this.n.moveTo(c0ods.LIZJ, c0ods.LIZLLL);
            } else if (c0odp2 instanceof C0ODQ) {
                C0ODQ c0odq = (C0ODQ) c0odp2;
                this.n.arcTo(c0odq.LIZJ, c0odq.LIZLLL, (c0odq.LJ * c0odq.LIZIZ) / c0odq.LIZ, true);
            } else {
                throw new NoWhenBranchMatchedException();
            }
        }
        invalidate();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiveGuideProgressBgView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.n = new Path();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f040879, R.attr.__res_0x7f04087c, R.attr.__res_0x7f040886, R.attr.__res_0x7f040887});
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        float dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(3, 0);
        this.b = dimensionPixelSize;
        int color = typedArrayObtainStyledAttributes.getColor(1, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#00000000"));
        this.a = color;
        int color2 = typedArrayObtainStyledAttributes.getColor(2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#00000000"));
        this.c = color2;
        int color3 = typedArrayObtainStyledAttributes.getColor(0, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#00000000"));
        this.d = color3;
        typedArrayObtainStyledAttributes.recycle();
        this.e = color;
        this.f = dimensionPixelSize;
        this.g = color2;
        this.h = color3;
    }

    public final void LIZ(float f, float f2) {
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setColor(this.h);
        paint.setStyle(Paint.Style.FILL);
        float f3 = this.f;
        this.i = new C0ODN(paint, new RectF(f3, f3, f - f3, f2 - f3), (f2 / 2.0f) - this.f);
        Paint paint2 = new Paint();
        paint2.setAntiAlias(true);
        paint2.setColor(this.g);
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeWidth(this.f);
        float f4 = this.f;
        float f5 = 2;
        this.j = new C0ODN(paint2, new RectF(f4 / f5, f4 / f5, f - (f4 / f5), f2 - (f4 / f5)), (f2 - this.f) / 2.0f);
        Paint paint3 = new Paint();
        paint3.setAntiAlias(true);
        paint3.setColor(this.e);
        paint3.setStyle(Paint.Style.STROKE);
        paint3.setStrokeWidth(this.f);
        this.k = paint3;
    }

    public final void LIZIZ(float f, float f2) {
        float f3 = 2;
        float f4 = this.f / f3;
        float f5 = f2 - f4;
        RectF rectF = new RectF(f4, f4, f5, f5);
        float f6 = f - f2;
        float f7 = this.f / f3;
        RectF rectF2 = new RectF(f7 + f6, f7, f - f7, f2 - f7);
        ArrayList arrayList = new ArrayList();
        float f8 = f / f3;
        arrayList.add(new C0ODS(f8, this.f / f3));
        float f9 = f2 / f3;
        float f10 = f8 - f9;
        arrayList.add(new C0ODR(f8, this.f / f3, 1.0f, f10));
        float f11 = (float) ((f2 * 3.141592653589793d) / 2);
        arrayList.add(new C0ODQ(-90.0f, f11, rectF2));
        arrayList.add(new C0ODR(f - f9, f2 - (this.f / f3), -1.0f, f6));
        arrayList.add(new C0ODQ(90.0f, f11, rectF));
        arrayList.add(new C0ODR(f9, this.f / f3, 1.0f, f10));
        this.l = arrayList;
        this.f10185m = 0.0f;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            this.f10185m += ((C0ODP) it.next()).LIZ;
        }
    }

    public static void LIZLLL(LiveGuideProgressBgView liveGuideProgressBgView, Integer num, Float f) {
        boolean z;
        liveGuideProgressBgView.getClass();
        if (num != null && num.intValue() != liveGuideProgressBgView.g) {
            liveGuideProgressBgView.g = num.intValue();
            z = true;
        } else {
            z = false;
        }
        if (f != null && f.floatValue() != liveGuideProgressBgView.f) {
            liveGuideProgressBgView.f = f.floatValue();
        } else if (!z) {
            return;
        }
        liveGuideProgressBgView.LIZ(liveGuideProgressBgView.getWidth(), liveGuideProgressBgView.getHeight());
        liveGuideProgressBgView.LIZIZ(liveGuideProgressBgView.getWidth(), liveGuideProgressBgView.getHeight());
        liveGuideProgressBgView.invalidate();
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        float f = i;
        float f2 = i2;
        LIZ(f, f2);
        LIZIZ(f, f2);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onSizeChanged: new(");
        sb.append(i);
        sb.append(',');
        sb.append(i2);
        sb.append("),old(");
        sb.append(i3);
        sb.append(',');
        sb.append(i4);
        sb.append(')');
        C1EWD.LIZJ(4, "LivePreviewGuideBgView", StringBuilderCache.release(sb));
    }
}
