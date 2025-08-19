package com.bytedance.bdturing.livedetect.view;

import X.C0QF1;
import X.C0XNL;
import Y.AUListenerS200S0100000_15;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.SweepGradient;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.core.view.animation.PathInterpolatorCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.ArrayList;

/* loaded from: classes8.dex */
public class LiveDetectMaskView extends View {
    public int a;
    public int b;
    public Paint c;
    public Rect d;
    public float e;
    public float f;
    public float g;
    public ArrayList<Float> h;
    public Paint i;
    public ValueAnimator j;
    public int[] k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public final int f7455m;
    public final int n;
    public SweepGradient o;
    public RectF p;
    public Matrix q;
    public int r;
    public Paint s;

    /* renamed from: t, reason: collision with root package name */
    public int f7456t;
    public C0QF1 u;
    public Rect v;
    public Paint w;
    public boolean x;

    public ArrayList<Float> getBoxRectInfo() {
        return this.h;
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ValueAnimator valueAnimator = this.j;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
    }

    private int getScreenWidth() {
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        return Math.min(displayMetrics.widthPixels, displayMetrics.heightPixels);
    }

    public final void LIZ() {
        this.r = 2;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.j = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(1600L);
        this.j.setRepeatCount(-1);
        this.j.setRepeatMode(1);
        this.j.setInterpolator(PathInterpolatorCompat.create(0.55f, 0.15f, 0.45f, 0.85f));
        this.j.addUpdateListener(new AUListenerS200S0100000_15(this, 17));
        this.j.start();
    }

    public void setBoxStateListener(C0QF1 c0qf1) {
        this.u = c0qf1;
    }

    public void setDebugMode(boolean z) {
        String str;
        this.x = z;
        if (z) {
            str = "#59ffffff";
        } else {
            str = "#ffffff";
        }
        this.l = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str);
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
                CatcherTrace.reportThrowable(e, "c.b.bdt.liv283.v.LiveDetectMaskView", "com_bytedance_bdturing_livedetect_view_LiveDetectMaskView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.drawColor(this.l);
        canvas.drawCircle(this.d.centerX(), this.d.centerY(), (this.d.width() * 1.0f) / 2.0f, this.c);
        if (this.r == 3) {
            this.s.setShader(null);
            this.s.setColor(this.f7456t);
            canvas.drawArc(this.p, 0.0f, 360.0f, false, this.s);
        }
        if (this.j != null && this.r != 3) {
            if (this.o == null) {
                this.o = new SweepGradient(this.d.centerX(), this.d.centerY(), this.k, (float[]) null);
                this.q = new Matrix();
                this.i.setShader(this.o);
            }
            this.o.setLocalMatrix(this.q);
            canvas.drawArc(this.p, 0.0f, 360.0f, false, this.i);
        }
        if (this.x) {
            canvas.drawRect(this.h.get(0).floatValue() * this.a, this.h.get(1).floatValue() * this.b, this.h.get(2).floatValue() * this.a, this.h.get(3).floatValue() * this.b, this.w);
        }
    }

    public LiveDetectMaskView(Context context, AttributeSet attributeSet) {
        String str;
        super(context, attributeSet, 0);
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#CCFFFFFF");
        this.f7455m = iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
        this.n = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#4DFFFFFF");
        this.r = 1;
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f0402d0, R.attr.__res_0x7f0402d1, R.attr.__res_0x7f0402d2});
        float f = typedArrayObtainStyledAttributes.getFloat(2, 0.6f);
        this.e = f;
        this.e = f > 0.0f ? f : 0.6f;
        float f2 = typedArrayObtainStyledAttributes.getFloat(1, 1.0f);
        this.f = f2;
        this.f = f2 > 0.0f ? f2 : 1.0f;
        this.g = typedArrayObtainStyledAttributes.getFloat(0, 0.15f);
        typedArrayObtainStyledAttributes.recycle();
        Paint paint = new Paint();
        this.c = paint;
        paint.setAntiAlias(true);
        this.c.setStyle(Paint.Style.FILL);
        this.c.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        this.c.setColor(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
        setLayerType(1, null);
        Paint paint2 = new Paint();
        this.i = paint2;
        paint2.setAntiAlias(true);
        this.i.setStyle(Paint.Style.STROKE);
        this.i.setStrokeWidth(10.0f);
        this.i.setStrokeCap(Paint.Cap.ROUND);
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#001664FF");
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#ff1664FF");
        if (this.x) {
            str = "#59ffffff";
        } else {
            str = "#ffffff";
        }
        this.l = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str);
        this.k = new int[]{iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor2, iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor3};
        Paint paint3 = new Paint();
        this.s = paint3;
        paint3.setAntiAlias(true);
        this.s.setStyle(Paint.Style.STROKE);
        this.s.setStrokeWidth(10.0f);
        this.s.setStrokeCap(Paint.Cap.ROUND);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#99000000");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#00000000");
        this.f7456t = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#309256");
        Paint paint4 = new Paint();
        this.w = paint4;
        paint4.setAntiAlias(true);
        this.w.setStyle(Paint.Style.STROKE);
        this.w.setStrokeWidth(3.0f);
        this.w.setColor(-65536);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        C0QF1 c0qf1;
        Object parent;
        super.onSizeChanged(i, i2, i3, i4);
        if (i > 0 && i2 > 0) {
            if (this.a != i || this.b != i2) {
                this.a = i;
                this.b = i2;
                int iMax = (int) (this.a * Math.max(Math.min(0.9f, this.e / ((i * 1.0f) / getScreenWidth())), this.e));
                int i5 = (int) (iMax / this.f);
                Rect rect = new Rect();
                this.d = rect;
                int i6 = this.a;
                int i7 = (i6 - iMax) / 2;
                rect.left = i7;
                int i8 = (int) (i6 * this.g);
                rect.top = i8;
                rect.right = i7 + iMax;
                rect.bottom = i8 + i5;
                int iWidth = (int) (((rect.width() * 1.0f) / 2.0f) * 0.2f);
                ArrayList<Float> arrayList = new ArrayList<>(4);
                this.h = arrayList;
                arrayList.add(Float.valueOf(((this.d.left + iWidth) * 1.0f) / this.a));
                this.h.add(Float.valueOf((this.d.top * 1.0f) / this.b));
                this.h.add(Float.valueOf(((this.d.right - iWidth) * 1.0f) / this.a));
                this.h.add(Float.valueOf((this.d.bottom * 1.0f) / this.b));
                Rect rect2 = this.d;
                this.p = new RectF(rect2.left - 10.0f, rect2.top - 10.0f, rect2.right + 10.0f, rect2.bottom + 10.0f);
                this.v = new Rect();
                ViewParent parent2 = getParent();
                if (parent2 != null && (parent = parent2.getParent()) != null && (parent instanceof LiveDetectView)) {
                    marginLayoutParams = (ViewGroup.MarginLayoutParams) ((View) parent).getLayoutParams();
                } else {
                    marginLayoutParams = (ViewGroup.MarginLayoutParams) getLayoutParams();
                }
                Rect rect3 = this.v;
                int i9 = marginLayoutParams.topMargin;
                Rect rect4 = this.d;
                int i10 = i9 + rect4.top;
                rect3.top = i10;
                rect3.left = rect4.left;
                rect3.right = rect4.right;
                rect3.bottom = i10 + rect4.height();
                Rect rect5 = this.v;
                if (rect5 != null && (c0qf1 = this.u) != null) {
                    c0qf1.LIZ(rect5);
                }
            }
        }
    }
}
