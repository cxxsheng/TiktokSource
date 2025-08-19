package com.ss.android.ugc.aweme.shortvideo.widget;

import X.C0SH0;
import X.C0SH1;
import X.C0XNL;
import X.C1780490wKC;
import X.C674970QSu;
import X.InterfaceC1780500wKD;
import Y.AObjectS325S0100000_35;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.AVMusicWaveBean;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.vesdk.VEUtils;
import defpackage.v2;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public class VolumeTapsView extends View implements GestureDetector.OnGestureListener {
    public static final /* synthetic */ int D = 0;
    public boolean A;
    public int B;
    public int C;
    public int a;
    public int b;
    public final RectF c;
    public final RectF d;
    public final Paint e;
    public Bitmap f;
    public Bitmap g;
    public Bitmap h;
    public C1780490wKC i;
    public C1780490wKC j;
    public C1780490wKC k;
    public C1780490wKC l;

    /* renamed from: m, reason: collision with root package name */
    public Bitmap f12647m;
    public boolean n;
    public boolean o;
    public GestureDetector p;
    public int q;
    public int r;
    public int s;

    /* renamed from: t, reason: collision with root package name */
    public int f12648t;
    public InterfaceC1780500wKD u;
    public long v;
    public int w;
    public int x;
    public boolean y;
    public boolean z;

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final void onLongPress(MotionEvent motionEvent) {
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final void onShowPress(MotionEvent motionEvent) {
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        return true;
    }

    public int getEnd() {
        return this.b;
    }

    public int getPadding() {
        return this.C;
    }

    public int getStart() {
        return this.a;
    }

    public int getStopPosition() {
        return this.f12648t;
    }

    public void setBanTouchUpdateProgress(boolean z) {
        this.z = z;
    }

    public void setLoop(boolean z) {
        this.y = z;
    }

    public void setOnProgressChangeListener(InterfaceC1780500wKD interfaceC1780500wKD) {
        this.u = interfaceC1780500wKD;
    }

    public void setPastPosition(int i) {
        this.q = i;
        invalidate();
    }

    public void setProgress(int i) {
        this.s = i;
        invalidate();
    }

    public void setStopPosition(int i) {
        this.f12648t = i;
        invalidate();
    }

    public void setTotalTime(long j) {
        this.v = j;
        setWavForm(this.f);
    }

    public int LIZ(float f) {
        return ((int) ((((f - this.C) * 1.0f) * (this.b - this.a)) / (getMeasuredWidth() - (this.C * 2)))) + this.a;
    }

    public float LIZIZ(MotionEvent motionEvent) {
        return Math.min(Math.max(LIZJ(this.q), motionEvent.getX()), getMeasuredWidth() - this.C);
    }

    public float LIZJ(int i) {
        float f = (i - this.a) * 1.0f;
        int measuredWidth = getMeasuredWidth();
        return ((f * (measuredWidth - (r2 * 2))) / (this.b - this.a)) + this.C;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        this.f12648t = LIZ(LIZIZ(motionEvent));
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(true);
        }
        invalidate();
        InterfaceC1780500wKD interfaceC1780500wKD = this.u;
        if (interfaceC1780500wKD != null) {
            interfaceC1780500wKD.LIZ(this.f12648t);
        }
        return true;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.o) {
            Drawable drawableLIZIZ = C674970QSu.LIZIZ(0, this.x, 0, this.B);
            drawableLIZIZ.setBounds(this.C, 0, getMeasuredWidth() - this.C, getMeasuredHeight());
            drawableLIZIZ.draw(canvas);
        }
        C1780490wKC c1780490wKC = this.k;
        c1780490wKC.getClass();
        if (C0SH1.LIZJ(c1780490wKC.LJIIIIZZ)) {
            LJ(canvas, false);
        } else {
            LJ(canvas, true);
        }
    }

    public void setWavForm(Bitmap bitmap) {
        Context context = getContext();
        Intrinsics.checkNotNullParameter(context, "context");
        this.f = LJI(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.__res_0x7f06071f), bitmap);
        this.g = LJI(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f061c03), bitmap);
        this.h = LJI(-1, bitmap);
        invalidate();
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean zOnTouchEvent = this.p.onTouchEvent(motionEvent);
        if (motionEvent.getAction() == 1) {
            int iLIZ = LIZ(LIZIZ(motionEvent));
            this.f12648t = iLIZ;
            int iMax = Math.max(this.q, iLIZ - ((int) TimeUnit.SECONDS.toMillis(3L)));
            if (!this.z) {
                this.r = iMax;
                this.s = iMax;
            }
            invalidate();
            InterfaceC1780500wKD interfaceC1780500wKD = this.u;
            if (interfaceC1780500wKD != null) {
                interfaceC1780500wKD.LIZIZ(iMax, this.f12648t);
            }
            zOnTouchEvent |= true;
        }
        Boolean boolValueOf = Boolean.valueOf(zOnTouchEvent);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.w.VolumeTapsView", "com_ss_android_ugc_aweme_shortvideo_widget_VolumeTapsView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public void LJFF(Context context) {
        this.p = new GestureDetector(context, this);
        this.f12647m = BitmapFactory.decodeResource(getResources(), R.drawable.__res_0x7f082a69);
        setWavForm(BitmapFactory.decodeResource(getResources(), R.drawable.__res_0x7f080af2));
        this.j = new C1780490wKC(context);
        this.i = new C1780490wKC(context);
        this.k = new C1780490wKC(context);
        this.l = new C1780490wKC(context);
        this.j.LIZIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#E6FE2C55"));
        this.k.LIZIZ(-1);
        this.i.LIZIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#52FFFFFF"));
        this.l.LIZIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#14FFFFFF"));
        this.w = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#22FFFFFF");
        this.x = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#22FFFFFF");
        this.e.setColor(this.w);
        this.B = (int) UIUtils.dip2Px(context, 2.0f);
        this.C = getPaddingLeft();
    }

    public void LJIIIIZZ(AVMusicWaveBean aVMusicWaveBean) {
        if (aVMusicWaveBean != null && C0SH1.LIZJ(aVMusicWaveBean.getMusicWavePointArray())) {
            int iDip2Px = (int) UIUtils.dip2Px(getContext(), 4.0f);
            if (C0SH1.LIZJ(aVMusicWaveBean.getMusicWavePointArray())) {
                int length = aVMusicWaveBean.getMusicWavePointArray().length;
                for (int i = 0; i < length; i++) {
                    if (aVMusicWaveBean.getMusicWavePointArray()[i] < 0.1f) {
                        aVMusicWaveBean.getMusicWavePointArray()[i] = 0.1f;
                    }
                }
            }
            C1780490wKC c1780490wKC = this.i;
            c1780490wKC.LJ = iDip2Px;
            this.j.LJ = iDip2Px;
            this.k.LJ = iDip2Px;
            this.l.LJ = iDip2Px;
            c1780490wKC.LIZIZ = C0SH0.LJI.LIZJ;
            this.j.LIZIZ = C0SH0.LJI.LIZJ;
            this.k.LIZIZ = C0SH0.LJI.LIZJ;
            this.l.LIZIZ = C0SH0.LJI.LIZJ;
            this.i.LIZLLL(aVMusicWaveBean.getMusicWavePointArray());
            this.j.LIZLLL(aVMusicWaveBean.getMusicWavePointArray());
            this.k.LIZLLL(aVMusicWaveBean.getMusicWavePointArray());
            this.l.LIZLLL(aVMusicWaveBean.getMusicWavePointArray());
        }
    }

    public AVMusicWaveBean LIZLLL(int i, Context context) {
        AVMusicWaveBean aVMusicWaveBean = new AVMusicWaveBean();
        int iLJ = C0SH0.LJI.LJ(context);
        float[] fArr = new float[iLJ];
        if (i > 0) {
            for (int i2 = 0; i2 < iLJ; i2++) {
                fArr[i2] = (float) Math.random();
            }
        }
        aVMusicWaveBean.setMusicWavePointArray(fArr);
        return aVMusicWaveBean;
    }

    public VolumeTapsView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.c = new RectF();
        this.d = new RectF();
        this.e = new Paint();
        this.n = true;
        this.o = true;
        this.A = true;
        LJFF(context);
    }

    public static Bitmap LJI(int i, Bitmap bitmap) {
        Paint paint = new Paint();
        paint.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN));
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
        new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap).drawBitmap(bitmap, 0.0f, 0.0f, paint);
        return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int size = View.MeasureSpec.getSize(i) - (this.C * 2);
        int size2 = View.MeasureSpec.getSize(i2);
        this.i.LIZJ(size, size2);
        this.j.LIZJ(size, size2);
        this.k.LIZJ(size, size2);
        this.l.LIZJ(size, size2);
    }

    public final void LJII(AVMusicWaveBean aVMusicWaveBean, int i) {
        this.A = true;
        if (aVMusicWaveBean != null && C0SH1.LIZJ(aVMusicWaveBean.getMusicWavePointArray())) {
            this.A = false;
            int i2 = this.a;
            int i3 = this.b - i2;
            Intrinsics.checkNotNull(aVMusicWaveBean.getMusicWavePointArray());
            float length = r0.length * 1.0f * i2;
            float f = i;
            int i4 = (int) (length / f);
            Intrinsics.checkNotNull(aVMusicWaveBean.getMusicWavePointArray());
            int length2 = (int) (((r0.length * 1.0f) * i3) / f);
            if (length2 > 0) {
                float[] fArr = new float[length2];
                float[] musicWavePointArray = aVMusicWaveBean.getMusicWavePointArray();
                Intrinsics.checkNotNull(musicWavePointArray);
                int length3 = musicWavePointArray.length;
                int i5 = length2 + i4;
                boolean z = false;
                int i6 = i4;
                while (i6 < i5 && i6 < length3) {
                    fArr[i6 - i4] = aVMusicWaveBean.getMusicWavePointArray()[i6];
                    i6++;
                    z = true;
                }
                if (C0SH1.LIZJ(fArr) && z) {
                    aVMusicWaveBean.setMusicWavePointArray(fArr);
                }
            }
            int iLJ = C0SH0.LJI.LJ(getContext());
            if (iLJ < aVMusicWaveBean.getMusicWavePointArray().length) {
                AVMusicWaveBean aVMusicWaveBeanLIZJ = C0SH0.LIZJ(VEUtils.getResampleMusicWaveData(aVMusicWaveBean.getMusicWavePointArray(), 0, iLJ));
                if (this.y && aVMusicWaveBeanLIZJ != null) {
                    float[] fArr2 = new float[iLJ];
                    float[] musicWavePointArray2 = aVMusicWaveBeanLIZJ.getMusicWavePointArray();
                    int length4 = musicWavePointArray2.length - 1;
                    while (true) {
                        if (length4 < 0) {
                            break;
                        }
                        if (musicWavePointArray2[length4] != 0.0f) {
                            int i7 = length4 + 1;
                            if (i7 != -1) {
                                for (int i8 = 0; i8 < iLJ; i8++) {
                                    fArr2[i8] = musicWavePointArray2[i8 % i7];
                                }
                                aVMusicWaveBeanLIZJ.setMusicWavePointArray(fArr2);
                            }
                        } else {
                            length4--;
                        }
                    }
                }
                LJIIIIZZ(aVMusicWaveBeanLIZJ);
            }
        } else {
            LJIIIIZZ(LIZLLL(i, getContext()));
        }
        CreativeMonitorExperiment.LJII("tool_performance_show_music_wave", new AObjectS325S0100000_35(this, 2));
    }

    public void LJ(Canvas canvas, boolean z) {
        int measuredHeight = getMeasuredHeight();
        int measuredWidth = getMeasuredWidth() - (this.C * 2);
        RectF rectF = this.c;
        float fLIZJ = LIZJ(this.q);
        LIZJ(this.r);
        float fLIZJ2 = LIZJ(this.s);
        float fLIZJ3 = LIZJ(this.f12648t);
        rectF.left = this.C;
        rectF.right = fLIZJ;
        rectF.top = 0.0f;
        float f = measuredHeight;
        rectF.bottom = f;
        canvas.drawRect(rectF, this.e);
        int i = this.a;
        float f2 = this.b - i;
        float f3 = measuredWidth;
        float f4 = ((i * (-1.0f)) / f2) * f3;
        RectF rectF2 = this.d;
        rectF2.top = 0.1f * f;
        rectF2.right = f3 * ((this.v * 1.0f) / f2);
        rectF2.bottom = 0.9f * f;
        if (z) {
            rectF.left = this.C;
        } else {
            rectF.left = fLIZJ2;
        }
        rectF.right = measuredWidth + this.C;
        canvas.save();
        canvas.clipRect(rectF);
        if (z) {
            canvas.translate(f4, 0.0f);
            canvas.drawBitmap(this.h, (Rect) null, this.d, (Paint) null);
        } else {
            C1780490wKC c1780490wKC = this.k;
            c1780490wKC.getClass();
            c1780490wKC.LIZ(0, canvas);
        }
        canvas.restore();
        rectF.top = 0.0f;
        rectF.bottom = f;
        rectF.left = this.C;
        rectF.right = fLIZJ;
        canvas.save();
        canvas.clipRect(rectF);
        if (z) {
            canvas.translate(f4, 0.0f);
            canvas.drawBitmap(this.f, (Rect) null, this.d, (Paint) null);
        } else {
            C1780490wKC c1780490wKC2 = this.i;
            c1780490wKC2.getClass();
            c1780490wKC2.LIZ(0, canvas);
        }
        canvas.restore();
        rectF.left = fLIZJ;
        rectF.right = fLIZJ2;
        canvas.save();
        canvas.clipRect(rectF);
        if (z) {
            canvas.translate(f4, 0.0f);
            if (this.A) {
                canvas.drawBitmap(this.h, (Rect) null, this.d, (Paint) null);
            } else {
                canvas.drawBitmap(this.g, (Rect) null, this.d, (Paint) null);
            }
        } else if (this.A) {
            C1780490wKC c1780490wKC3 = this.k;
            c1780490wKC3.getClass();
            c1780490wKC3.LIZ(0, canvas);
        } else {
            C1780490wKC c1780490wKC4 = this.j;
            c1780490wKC4.getClass();
            c1780490wKC4.LIZ(0, canvas);
        }
        canvas.restore();
        if (this.n) {
            canvas.drawBitmap(this.f12647m, fLIZJ3 - (r3.getWidth() / 2), (measuredHeight / 2) - (this.f12647m.getHeight() / 2), (Paint) null);
        }
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        this.f12648t = LIZ(LIZIZ(motionEvent2));
        invalidate();
        InterfaceC1780500wKD interfaceC1780500wKD = this.u;
        if (interfaceC1780500wKD != null) {
            interfaceC1780500wKD.LIZ(this.f12648t);
            return true;
        }
        return true;
    }
}
