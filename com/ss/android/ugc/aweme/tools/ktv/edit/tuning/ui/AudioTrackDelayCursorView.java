package com.ss.android.ugc.aweme.tools.ktv.edit.tuning.ui;

import X.C0XNL;
import X.InterfaceC618630O8c;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.tools.utils.UIUtils;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes7.dex */
public final class AudioTrackDelayCursorView extends View {
    public final Paint a;
    public final Paint b;
    public final Paint c;
    public float d;
    public float e;
    public float f;
    public float g;
    public float h;
    public float i;
    public float j;
    public float k;
    public float l;

    /* renamed from: m, reason: collision with root package name */
    public int f13608m;
    public InterfaceC618630O8c n;

    public final InterfaceC618630O8c getCallback() {
        return this.n;
    }

    public final void setCallback(InterfaceC618630O8c interfaceC618630O8c) {
        this.n = interfaceC618630O8c;
    }

    public final int LIZ(float f) {
        float f2 = f - this.l;
        float f3 = this.j;
        float f4 = f2 - ((f2 / f3) * f3);
        int iRint = (int) Math.rint((f - r2) / f3);
        if (f4 >= this.j * 0.5f) {
            iRint++;
        }
        int i = (iRint * 10) - 300;
        InterfaceC618630O8c interfaceC618630O8c = this.n;
        if (interfaceC618630O8c != null) {
            interfaceC618630O8c.LIZIZ(i);
        }
        return -i;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        float f = this.l;
        for (int i = 0; i < 61; i++) {
            if (i % 5 == 0) {
                if (i == 30) {
                    float f2 = 2;
                    RectF rectF = new RectF(f - this.f, (getHeight() / 2.0f) - (this.h / f2), this.f + f, (getHeight() / 2.0f) + (this.h / f2));
                    float f3 = this.f;
                    canvas.drawRoundRect(rectF, f3, f3, this.a);
                } else {
                    float f4 = 2;
                    RectF rectF2 = new RectF(f - this.f, (getHeight() / 2.0f) - (this.g / f4), this.f + f, (getHeight() / 2.0f) + (this.g / f4));
                    float f5 = this.f;
                    canvas.drawRoundRect(rectF2, f5, f5, this.a);
                }
            } else {
                canvas.drawCircle(f, getHeight() / 2.0f, this.f, this.a);
            }
            f += this.j;
        }
        float f6 = this.k;
        float f7 = 2;
        RectF rectF3 = new RectF(f6 - this.e, (getHeight() / 2.0f) - (this.i / f7), this.e + f6, (getHeight() / 2.0f) + (this.i / f7));
        float f8 = this.e;
        canvas.drawRoundRect(rectF3, f8, f8, this.b);
        canvas.drawCircle(f6, (getHeight() / 2.0f) - (this.i / f7), this.d, this.c);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent event) {
        float fCoerceAtMost;
        Intrinsics.checkNotNullParameter(event, "event");
        int actionMasked = event.getActionMasked();
        if (actionMasked != 1) {
            if (actionMasked == 2) {
                this.k = RangesKt___RangesKt.coerceAtMost(RangesKt___RangesKt.coerceAtLeast(this.l, event.getX()), getWidth() - this.l);
                invalidate();
                LIZ(this.k);
            }
        } else {
            float x = event.getX();
            float f = this.l;
            float f2 = this.j;
            float f3 = (x - f) % f2;
            if (f3 >= 0.5f * f2) {
                fCoerceAtMost = RangesKt___RangesKt.coerceAtMost(RangesKt___RangesKt.coerceAtLeast((x + f2) - f3, f), getWidth() - this.l);
            } else {
                fCoerceAtMost = RangesKt___RangesKt.coerceAtMost(RangesKt___RangesKt.coerceAtLeast(x - f3, f), getWidth() - this.l);
            }
            this.k = fCoerceAtMost;
            int iRoundToInt = (MathKt__MathJVMKt.roundToInt((fCoerceAtMost - this.l) / this.j) * 10) - 300;
            InterfaceC618630O8c interfaceC618630O8c = this.n;
            if (interfaceC618630O8c != null) {
                interfaceC618630O8c.LIZ(-iRoundToInt);
            }
            InterfaceC618630O8c interfaceC618630O8c2 = this.n;
            if (interfaceC618630O8c2 != null) {
                interfaceC618630O8c2.LIZIZ(iRoundToInt);
            }
            invalidate();
        }
        if (Boolean.TRUE != null) {
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    Intrinsics.checkNotNullExpressionValue(this, "This.get()");
                    v2.LIZJ(true, event, this);
                    return true;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.kt.edi.tuning.ui.AudioTrackDelayCursorView", "com_ss_android_ugc_aweme_tools_ktv_edit_tuning_ui_AudioTrackDelayCursorView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return true;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AudioTrackDelayCursorView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f061bed));
        this.a = paint;
        Paint paint2 = new Paint(1);
        paint2.setStyle(Paint.Style.FILL);
        paint2.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f061c03));
        this.b = paint2;
        Paint paint3 = new Paint(1);
        paint3.setStyle(Paint.Style.FILL);
        paint3.setColor(-1);
        this.c = paint3;
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        this.f = UIUtils.dip2Px(context, 0.75f);
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        this.d = UIUtils.dip2Px(context2, 3.5f);
        Context context3 = getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
        this.e = UIUtils.dip2Px(context3, 1.5f);
        Context context4 = getContext();
        Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
        this.g = UIUtils.dip2Px(context4, 5.5f);
        Context context5 = getContext();
        Intrinsics.checkNotNullExpressionValue(context5, "getContext(...)");
        this.h = UIUtils.dip2Px(context5, 7.5f);
        Context context6 = getContext();
        Intrinsics.checkNotNullExpressionValue(context6, "getContext(...)");
        this.i = UIUtils.dip2Px(context6, 18.0f);
        float f = 2;
        float f2 = this.d * f;
        this.l = f2;
        float f3 = (i - (f * f2)) / 60.0f;
        this.j = f3;
        this.k = f2 + ((((-this.f13608m) / 10) + 30) * f3);
    }
}
