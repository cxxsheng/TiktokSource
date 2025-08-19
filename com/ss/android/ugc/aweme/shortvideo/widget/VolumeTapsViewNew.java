package com.ss.android.ugc.aweme.shortvideo.widget;

import X.C0SH0;
import X.C0XNL;
import X.C1780490wKC;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.AVMusicWaveBean;
import defpackage.v2;

/* loaded from: classes30.dex */
public class VolumeTapsViewNew extends VolumeTapsView {
    public int E;
    public int F;
    public Drawable G;
    public Drawable H;
    public int I;

    /* renamed from: J, reason: collision with root package name */
    public int f12649J;
    public int K;
    public float L;
    public int M;

    @Override // com.ss.android.ugc.aweme.shortvideo.widget.VolumeTapsView
    public final int LIZ(float f) {
        float f2 = (f - this.L) * 1.0f;
        int i = this.b;
        return ((int) ((f2 * (i - r1)) / this.f12649J)) + this.a;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.widget.VolumeTapsView
    public final float LIZIZ(MotionEvent motionEvent) {
        return Math.min(Math.max(Math.max(LIZJ(this.q), this.L), motionEvent.getX()), this.f12649J + this.L);
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.widget.VolumeTapsView
    public final float LIZJ(int i) {
        int i2 = this.a;
        return ((((i - i2) * 1.0f) * this.f12649J) / (this.b - i2)) + this.L;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.widget.VolumeTapsView
    public final void LJIIIIZZ(AVMusicWaveBean aVMusicWaveBean) {
        super.LJIIIIZZ(aVMusicWaveBean);
        C1780490wKC c1780490wKC = this.i;
        int i = this.M;
        c1780490wKC.LJ = i;
        this.j.LJ = i;
        this.k.LJ = i;
        this.l.LJ = i;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.widget.VolumeTapsView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.w.VolumeTapsViewNew", "com_ss_android_ugc_aweme_shortvideo_widget_VolumeTapsViewNew_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.widget.VolumeTapsView
    public final void LJFF(Context context) {
        super.LJFF(context);
        this.p.setIsLongpressEnabled(false);
        this.j.LIZIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#E6FE2C55"));
        this.k.LIZIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#80FFFFFF"));
        this.i.LIZIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#80FFFFFF"));
        this.l.LIZIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#14FFFFFF"));
        this.x = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#00000000");
        this.n = false;
        this.o = false;
        this.E = -1;
        this.F = (int) UIUtils.dip2Px(context, 3.0f);
        int iDip2Px = (int) UIUtils.dip2Px(context, 8.0f);
        int i = this.E;
        int i2 = this.F;
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setStroke(i2, i);
        gradientDrawable.setCornerRadius(iDip2Px);
        this.G = gradientDrawable;
        this.H = context.getDrawable(R.drawable.__res_0x7f085727);
        this.I = (int) UIUtils.dip2Px(context, 13.0f);
        this.L = UIUtils.dip2Px(context, 5.0f) + this.F;
        int iDip2Px2 = (int) UIUtils.dip2Px(getContext(), 9.0f);
        this.M = iDip2Px2;
        C1780490wKC c1780490wKC = this.i;
        c1780490wKC.LJ = iDip2Px2;
        C1780490wKC c1780490wKC2 = this.j;
        c1780490wKC2.LJ = iDip2Px2;
        C1780490wKC c1780490wKC3 = this.k;
        c1780490wKC3.LJ = iDip2Px2;
        C1780490wKC c1780490wKC4 = this.l;
        c1780490wKC4.LJ = iDip2Px2;
        c1780490wKC.LJIIJJI = false;
        c1780490wKC2.LJIIJJI = false;
        c1780490wKC3.LJIIJJI = false;
        c1780490wKC4.LJIIJJI = false;
    }

    public VolumeTapsViewNew(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.widget.VolumeTapsView
    public final AVMusicWaveBean LIZLLL(int i, Context context) {
        AVMusicWaveBean aVMusicWaveBean = new AVMusicWaveBean();
        int iLJ = C0SH0.LJI.LJ(context);
        float[] fArr = {0.15f, 0.3f, 0.55f, 0.35f, 0.2f, 0.1f};
        float[] fArr2 = new float[iLJ];
        if (iLJ > 0) {
            int i2 = 0;
            do {
                fArr2[i2] = fArr[i2 % 6];
                i2++;
            } while (i2 < iLJ);
        }
        aVMusicWaveBean.setMusicWavePointArray(fArr2);
        return aVMusicWaveBean;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.widget.VolumeTapsView, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.f12649J = (View.MeasureSpec.getSize(i) - ((int) this.L)) - this.I;
        this.K = View.MeasureSpec.getSize(i2);
        C0SH0 c0sh0 = C0SH0.LJI;
        int i3 = this.f12649J;
        c0sh0.LJFF = i3;
        this.i.LIZJ(i3, this.K);
        this.j.LIZJ(this.f12649J, this.K);
        this.k.LIZJ(this.f12649J, this.K);
        this.l.LIZJ(this.f12649J, this.K);
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.widget.VolumeTapsView
    public final void LJ(Canvas canvas, boolean z) {
        RectF rectF = this.c;
        float fLIZJ = LIZJ(this.q);
        float fLIZJ2 = LIZJ(this.s);
        float fLIZJ3 = LIZJ(this.f12648t);
        if (fLIZJ2 < fLIZJ) {
            fLIZJ2 = fLIZJ;
        }
        int i = this.F;
        rectF.left = i;
        rectF.right = fLIZJ;
        rectF.top = i;
        rectF.bottom = this.K - i;
        if (fLIZJ > this.L) {
            canvas.drawRect(rectF, this.e);
        }
        float f = ((this.a * (-1.0f)) / (this.b - r1)) * this.f12649J;
        float f2 = this.L;
        float f3 = f + f2;
        rectF.left = f2;
        rectF.right = fLIZJ;
        canvas.save();
        canvas.clipRect(rectF);
        if (z) {
            canvas.translate(f3, 0.0f);
            canvas.drawBitmap(this.f, (Rect) null, rectF, (Paint) null);
        } else {
            this.i.LIZ((int) this.L, canvas);
        }
        canvas.restore();
        if (fLIZJ2 > this.L) {
            fLIZJ2 += 3.0f;
        }
        rectF.left = fLIZJ;
        rectF.right = Math.min(fLIZJ2, fLIZJ3);
        canvas.save();
        canvas.clipRect(rectF);
        if (z) {
            canvas.translate(f3, 0.0f);
            canvas.drawBitmap(this.g, (Rect) null, rectF, (Paint) null);
        } else {
            this.j.LIZ((int) this.L, canvas);
        }
        canvas.restore();
        rectF.left = Math.min(fLIZJ2, fLIZJ3);
        rectF.right = fLIZJ3;
        canvas.save();
        canvas.clipRect(rectF);
        if (z) {
            canvas.translate(f3, 0.0f);
            canvas.drawBitmap(this.h, (Rect) null, rectF, (Paint) null);
        } else {
            this.k.LIZ((int) this.L, canvas);
        }
        canvas.restore();
        rectF.left = fLIZJ3;
        rectF.right = this.f12649J + this.L;
        canvas.save();
        canvas.clipRect(rectF);
        if (z) {
            canvas.translate(f3, 0.0f);
            canvas.drawBitmap(this.h, (Rect) null, rectF, (Paint) null);
        } else {
            this.l.LIZ((int) this.L, canvas);
        }
        canvas.restore();
        rectF.left = fLIZJ3;
        float f4 = this.I + fLIZJ3;
        rectF.right = f4;
        rectF.top = 0.0f;
        float f5 = this.K;
        rectF.bottom = f5;
        this.H.setBounds((int) fLIZJ3, 0, (int) f4, (int) f5);
        this.H.draw(canvas);
        rectF.left = 0.0f;
        this.G.setBounds(0, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
        this.G.draw(canvas);
    }
}
