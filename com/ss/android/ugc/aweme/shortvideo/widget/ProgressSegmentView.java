package com.ss.android.ugc.aweme.shortvideo.widget;

import X.C0RXV;
import X.C0XNL;
import X.C2268221DjV;
import X.C706770RhA;
import Y.AUListenerS213S0100000_29;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.EnableShoot3MinOptimize;
import com.ss.android.ugc.aweme.shortvideo.RetakeVideoContext;
import com.ss.android.ugc.aweme.shortvideo.ui.TimeSpeedModelExtension;
import com.ss.android.vesdk.VERecordData;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes24.dex */
public class ProgressSegmentView extends FrameLayout {
    public static final int E = (int) UIUtils.dip2Px(C2268221DjV.LIZIZ().getApplicationContext(), 3.0f);
    public final ValueAnimator A;
    public final ValueAnimator B;
    public long C;
    public List<TimeSpeedModelExtension> D;
    public List<TimeSpeedModelExtension> a;
    public TimeSpeedModelExtension b;
    public long c;
    public final Paint d;
    public final Paint e;
    public final Paint f;
    public final Paint g;
    public final Paint h;
    public final Paint i;
    public final Paint j;
    public final Paint k;
    public final Paint l;

    /* renamed from: m, reason: collision with root package name */
    public long f12642m;
    public long n;
    public long o;
    public long p;
    public long q;
    public long r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public String f12643t;
    public float u;
    public float v;
    public boolean w;
    public int x;
    public List<VERecordData.VERecordSegmentData> y;
    public int z;

    private long getLongVideoAnchorPosition() {
        return LIZLLL(this.p);
    }

    public void setAnchorDuration(long j) {
        this.p = j;
    }

    public void setNeedDrawAnchor(boolean z) {
        this.s = z;
    }

    public void setMaxDuration(long j) {
        this.q = j;
        requestLayout();
    }

    public final long LIZLLL(long j) {
        return (long) (((j * 1.0d) * this.f12642m) / this.q);
    }

    public void setAnchorString(String str) {
        this.f12643t = str;
        this.r = (long) this.l.measureText(str);
    }

    public final void LJFF(boolean z) {
        ValueAnimator valueAnimator = this.A;
        if (valueAnimator == null) {
            return;
        }
        if (z) {
            valueAnimator.start();
        } else {
            valueAnimator.end();
            this.u = 1.0f;
        }
    }

    public final void LJI(RetakeVideoContext retakeVideoContext) {
        if (retakeVideoContext.d == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        this.y = arrayList;
        arrayList.addAll(retakeVideoContext.d.getSegmentData());
        this.z = retakeVideoContext.c;
        this.x = 2;
        if (this.D != null) {
            this.D = null;
        }
        this.C = 0L;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.w.ProgressSegmentView", "com_ss_android_ugc_aweme_shortvideo_widget_ProgressSegmentView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZ(Canvas canvas) {
        if ((!EnableShoot3MinOptimize.enableOptimize() || C0RXV.LIZIZ() != 14) && this.q > 30000 && this.c < this.p) {
            canvas.drawRect(getLongVideoAnchorPosition() - 2, 0.0f, r2 + 2, this.n, this.g);
            canvas.drawText(this.f12643t, r0 - (this.r / 2), (getY() + (this.n * 2)) - C706770RhA.LJIILIIL(getContext()), this.l);
        }
    }

    public void LIZIZ(Canvas canvas) {
        long jCalculateRealTime = 0;
        if (this.b != null) {
            jCalculateRealTime = 0 + r2.getDuration();
            int iLIZLLL = (int) LIZLLL(jCalculateRealTime);
            if (iLIZLLL < this.f12642m) {
                canvas.drawRect(iLIZLLL - E, 0.0f, iLIZLLL, this.n, this.g);
            }
        }
        if (this.a != null) {
            for (int i = 0; i < this.a.size(); i++) {
                TimeSpeedModelExtension timeSpeedModelExtension = this.a.get(i);
                jCalculateRealTime += TimeSpeedModelExtension.calculateRealTime(timeSpeedModelExtension.getDuration(), timeSpeedModelExtension.getSpeed());
                int iLIZLLL2 = (int) LIZLLL(jCalculateRealTime);
                if (iLIZLLL2 < this.f12642m) {
                    canvas.drawRect(iLIZLLL2 - E, 0.0f, iLIZLLL2, this.n, this.g);
                }
            }
            LIZ(canvas);
            return;
        }
        if (this.s) {
            LIZ(canvas);
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        Canvas canvas2 = canvas;
        if (this.x == 2) {
            LIZJ(canvas2);
            return;
        }
        long jLIZLLL = LIZLLL(this.c);
        if (this.c <= this.q) {
            long j = this.o;
            canvas2.drawLine(jLIZLLL, j, this.f12642m, j, this.d);
        }
        float f = 0.0f;
        if (this.b == null) {
            if (jLIZLLL > 0) {
                canvas2.save();
                canvas2.clipRect(0.0f, 0.0f, this.o, this.n);
                float f2 = this.o;
                canvas2.drawCircle(f2, f2, f2, this.e);
                canvas2.restore();
                canvas2.drawRect(this.o, 0.0f, Math.min(jLIZLLL, this.f12642m - r3), this.n, this.e);
            }
            if (this.c > this.q) {
                canvas2.save();
                canvas2.clipRect(r1 - this.o, 0.0f, this.f12642m, this.n);
                long j2 = this.f12642m;
                float f3 = this.o;
                canvas2.drawCircle(j2 - r4, f3, f3, this.e);
                canvas2.restore();
            }
        } else {
            long jLIZLLL2 = LIZLLL(r1.getDuration());
            canvas2.save();
            canvas2.clipRect(0.0f, 0.0f, this.o, this.n);
            float f4 = this.o;
            canvas2.drawCircle(f4, f4, f4, this.h);
            canvas2.restore();
            float f5 = jLIZLLL2;
            canvas2.drawRect(this.o, 0.0f, f5, this.n, this.h);
            if (jLIZLLL > jLIZLLL2) {
                canvas2 = canvas2;
                f = 0.0f;
                canvas2.drawRect(f5, 0.0f, Math.min(jLIZLLL, this.f12642m - this.o), this.n, this.i);
            }
            if (this.c > this.q) {
                canvas2.save();
                canvas2.clipRect(r1 - this.o, f, this.f12642m, this.n);
                long j3 = this.f12642m;
                float f6 = this.o;
                canvas2.drawCircle(j3 - r4, f6, f6, this.i);
                canvas2.restore();
            }
        }
        LIZIZ(canvas2);
    }

    public void LIZJ(Canvas canvas) {
        float f;
        Iterator it = ((ArrayList) this.y).iterator();
        long j = 0;
        long j2 = 0;
        while (it.hasNext()) {
            j2 += (long) ((r7.mTrimOut - r7.mTrimIn) / ((VERecordData.VERecordSegmentData) it.next()).mVideoSpeed);
        }
        float f2 = this.f12642m / j2;
        int i = 0;
        float f3 = 0.0f;
        while (i < ((ArrayList) this.y).size()) {
            VERecordData.VERecordSegmentData vERecordSegmentData = (VERecordData.VERecordSegmentData) ((ArrayList) this.y).get(i);
            int i2 = (int) (((long) ((vERecordSegmentData.mTrimOut - vERecordSegmentData.mTrimIn) / vERecordSegmentData.mVideoSpeed)) * f2);
            Canvas canvas2 = canvas;
            if (i == this.z) {
                this.d.setStrokeCap(Paint.Cap.BUTT);
                long j3 = this.o;
                float f4 = f3 + i2;
                canvas2.drawLine(f3, j3, f4, j3, this.d);
                if (this.D != null) {
                    long j4 = this.C;
                    if (j4 >= j) {
                        float f5 = f2 * 1000.0f;
                        if (j4 > j) {
                            float f6 = (j4 * f5) + f3;
                            float fMin = Math.min(f6, f4);
                            int i3 = this.z;
                            if (i3 == 0) {
                                canvas2.save();
                                canvas2.clipRect(0.0f, 0.0f, this.o, this.n);
                                float f7 = this.o;
                                canvas2.drawCircle(f7, f7, f7, this.e);
                                canvas2.restore();
                                f = this.o + f3;
                            } else {
                                if (f6 >= f4 && i3 == ((ArrayList) this.y).size() - 1) {
                                    canvas2.save();
                                    canvas2.clipRect(f4 - this.o, 0.0f, f4, this.n);
                                    float f8 = this.o;
                                    canvas2.drawCircle(f4 - f8, f8, f8, this.e);
                                    canvas2.restore();
                                    fMin = f4 - this.o;
                                }
                                f = f3;
                            }
                            canvas2.drawRect(f, 0.0f, fMin, this.n, this.e);
                        }
                        if (this.D != null) {
                            float fCalculateRealTime = f3;
                            for (int i4 = 0; i4 < this.D.size(); i4++) {
                                TimeSpeedModelExtension timeSpeedModelExtension = this.D.get(i4);
                                fCalculateRealTime += TimeSpeedModelExtension.calculateRealTime(timeSpeedModelExtension.getDuration(), timeSpeedModelExtension.getSpeed()) * f5;
                                if (this.z != ((ArrayList) this.y).size() - 1 || fCalculateRealTime < f4) {
                                    float fMin2 = Math.min(fCalculateRealTime, f4);
                                    canvas2.drawRect(fMin2 - E, 0.0f, fMin2, this.n, this.g);
                                }
                            }
                        }
                    }
                }
                if (this.w) {
                    this.k.setAlpha((int) (this.v * 255.0f));
                    canvas2.drawRect(f3, 0.0f, f4, this.n, this.k);
                }
                f3 = f4;
            } else {
                if (i == 0) {
                    canvas2.save();
                    canvas2.clipRect(0.0f, 0.0f, this.o, this.n);
                    long j5 = this.o;
                    canvas2.drawCircle(j5, j5, j5, this.f);
                    canvas2.restore();
                    canvas2.drawRect(this.o, 0.0f, Math.min(i2, this.f12642m - r4), this.n, this.f);
                } else if (i == ((ArrayList) this.y).size() - 1) {
                    canvas2.save();
                    canvas2.clipRect(r4 - this.o, 0.0f, this.f12642m, this.n);
                    long j6 = this.f12642m;
                    long j7 = this.o;
                    canvas2.drawCircle(j6 - j7, j7, j7, this.f);
                    canvas2.restore();
                    canvas2 = canvas2;
                    f3 = f3;
                    canvas2.drawRect(f3, 0.0f, this.f12642m - this.o, this.n, this.f);
                } else {
                    canvas2 = canvas2;
                    f3 = f3;
                    canvas2.drawRect(f3, 0.0f, f3 + i2, this.n, this.f);
                }
                f3 += i2;
                if (i == this.z - 1) {
                    this.j.setAlpha((int) (this.u * 255.0f));
                    f3 = f3;
                    canvas2.drawRect(f3 - E, 0.0f, f3, this.n, this.j);
                } else if (i != ((ArrayList) this.y).size() - 1) {
                    f3 = f3;
                    canvas2.drawRect(f3 - E, 0.0f, f3, this.n, this.g);
                }
            }
            i++;
            j = 0;
        }
    }

    public ProgressSegmentView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public final void LJ(long j, List list) {
        this.a = list;
        if (this.b != null) {
            this.c = j + r0.getDuration();
        } else {
            this.c = j;
        }
        this.x = 1;
        invalidate();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.f12642m = getMeasuredWidth();
        long measuredHeight = getMeasuredHeight() / 3;
        this.n = measuredHeight;
        this.o = measuredHeight >> 1;
    }

    public ProgressSegmentView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.p = 15000L;
        this.q = 15000L;
        this.f12643t = "15s";
        this.x = 1;
        setWillNotDraw(false);
        Paint paint = new Paint(1);
        this.d = paint;
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeWidth(UIUtils.dip2Px(context, 6.0f));
        paint.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f06163e));
        Paint paint2 = new Paint(1);
        this.f = paint2;
        paint2.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f061692));
        paint2.setAlpha(86);
        Paint paint3 = new Paint(1);
        this.e = paint3;
        paint3.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f061692));
        Paint paint4 = new Paint(1);
        this.h = paint4;
        paint4.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f06175d));
        Paint paint5 = new Paint(1);
        this.i = paint5;
        paint5.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f0618b8));
        Paint paint6 = new Paint(1);
        this.g = paint6;
        paint6.setStyle(Paint.Style.FILL);
        paint6.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f06145f));
        Paint paint7 = new Paint(1);
        this.j = paint7;
        paint7.setStyle(Paint.Style.FILL);
        paint7.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f06145f));
        Paint paint8 = new Paint(1);
        this.k = paint8;
        paint8.setStyle(Paint.Style.FILL);
        paint8.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f06145f));
        Paint paint9 = new Paint(1);
        this.l = paint9;
        paint9.setStyle(Paint.Style.FILL);
        paint9.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f06145f));
        paint9.setTextSize(UIUtils.sp2px(getContext(), 12.0f));
        paint9.setShadowLayer(4.0f, 0.0f, 2.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f061773));
        this.r = (long) paint9.measureText(this.f12643t);
        ValueAnimator duration = ValueAnimator.ofFloat(1.0f, 0.0f).setDuration(350L);
        this.A = duration;
        duration.setRepeatCount(-1);
        duration.setRepeatMode(2);
        duration.addUpdateListener(new AUListenerS213S0100000_29(this, 98));
        ValueAnimator duration2 = ValueAnimator.ofFloat(0.0f, 1.0f, 0.0f).setDuration(700L);
        this.B = duration2;
        duration2.addUpdateListener(new AUListenerS213S0100000_29(this, 99));
    }
}
