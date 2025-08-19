package com.ss.android.ugc.cut_ui_impl.process.clip.view;

import X.C0WQY;
import X.C0XNL;
import Y.AUListenerS205S0100000_20;
import android.animation.AnimatorSet;
import android.animation.ArgbEvaluator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class CenterMaskView extends View {

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ int f13793m = 0;
    public final Path a;
    public final Path b;
    public int c;
    public int d;
    public int e;
    public int f;
    public final Paint g;
    public final Paint h;
    public int i;
    public float j;
    public int k;
    public boolean l;

    public final void LIZIZ() {
        LIZ(getMMaskColorLight(), this.i);
    }

    private final int getMMaskColorLight() {
        return (((int) ((r0 >>> 24) * 0.6d)) << 24) | (16777215 & this.k);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.cut_ui_impl.pro3.cli22.v.CenterMaskView", "com_ss_android_ugc_cut_ui_impl_process_clip_view_CenterMaskView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (!this.l) {
            if (canvas != null) {
                this.c = canvas.getWidth();
                this.d = canvas.getHeight();
            }
            float f = 2;
            int iLIZ = this.e + C0WQY.LIZ(this.j / f);
            int iLIZ2 = this.f + C0WQY.LIZ(this.j / f);
            Path path = this.a;
            path.reset();
            path.moveTo(0.0f, 0.0f);
            path.lineTo(0.0f, this.d);
            path.lineTo(this.c, this.d);
            path.lineTo(this.c, 0.0f);
            float f2 = (this.c - iLIZ) >> 1;
            float f3 = iLIZ;
            float f4 = f2 + f3;
            float f5 = (this.d - iLIZ2) >> 1;
            float f6 = iLIZ2;
            float f7 = f5 + f6;
            path.setFillType(Path.FillType.EVEN_ODD);
            path.moveTo(f2, f5);
            path.lineTo(f4, f5);
            path.lineTo(f4, f7);
            path.lineTo(f2, f7);
            path.close();
            Path path2 = this.b;
            path2.reset();
            float f8 = 3;
            float f9 = ((this.c - iLIZ) >> 1) + f8;
            float f10 = 6;
            float f11 = (f3 + f9) - f10;
            float f12 = ((this.d - iLIZ2) >> 1) + f8;
            float f13 = (f6 + f12) - f10;
            path2.setFillType(Path.FillType.EVEN_ODD);
            path2.moveTo(f9, f12);
            path2.lineTo(f11, f12);
            path2.lineTo(f11, f13);
            path2.lineTo(f9, f13);
            path2.close();
            this.l = true;
        }
        if (this.l && canvas != null) {
            canvas.drawPath(this.a, this.g);
            canvas.drawPath(this.b, this.h);
        }
    }

    public final void LIZ(int i, int i2) {
        ValueAnimator valueAnimatorOfObject = ValueAnimator.ofObject(new ArgbEvaluator(), Integer.valueOf(this.g.getColor()), Integer.valueOf(i));
        valueAnimatorOfObject.addUpdateListener(new AUListenerS205S0100000_20(this, 107));
        ValueAnimator valueAnimatorOfObject2 = ValueAnimator.ofObject(new ArgbEvaluator(), Integer.valueOf(this.h.getColor()), Integer.valueOf(i2));
        valueAnimatorOfObject2.addUpdateListener(new AUListenerS205S0100000_20(this, 108));
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setDuration(300L);
        animatorSet.playTogether(valueAnimatorOfObject, valueAnimatorOfObject2);
        animatorSet.start();
    }

    public CenterMaskView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.a = new Path();
        this.b = new Path();
        Paint paint = new Paint(1);
        this.g = paint;
        Paint paint2 = new Paint(1);
        this.h = paint2;
        this.i = -16711681;
        this.j = 1.0f;
        this.k = 1157627904;
        this.l = true;
        new LinkedHashMap();
        Intrinsics.checkNotNull(context);
        Intrinsics.checkNotNull(attributeSet);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f040370, R.attr.__res_0x7f040371, R.attr.__res_0x7f040372, R.attr.__res_0x7f040373});
        this.i = typedArrayObtainStyledAttributes.getColor(0, -16711681);
        this.j = typedArrayObtainStyledAttributes.getDimension(1, (1 / GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics().density) + 0.5f);
        this.k = typedArrayObtainStyledAttributes.getColor(3, 1157627904);
        typedArrayObtainStyledAttributes.recycle();
        paint.setColor(getMMaskColorLight());
        paint.setStyle(Paint.Style.FILL);
        paint2.setColor(this.i);
        paint2.setStrokeWidth(this.j);
        paint2.setStyle(Paint.Style.STROKE);
    }
}
