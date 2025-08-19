package com.ss.android.ugc.aweme.shortvideo.widget;

import X.AbstractC2384691IGq;
import X.C1758600vkt;
import X.C2301661EwL;
import X.C701330RWe;
import X.InterfaceC2384731IGu;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.os.Build;
import android.os.SystemClock;
import android.os.VibrationEffect;
import android.os.Vibrator;
import android.util.AttributeSet;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.property.StudioCreateCameraSpecificationsRecord;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.flowcontrol.shootsource.CameraShootSource;
import com.ss.android.ugc.aweme.shortvideo.widget.live.AnimState$ChildProperty;
import com.ss.android.ugc.aweme.shortvideo.widget.live.LiveAnimation;
import com.ss.android.ugc.aweme.sticker.slideslip.config.SlideSlipBottomStickerExperiment;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS882S0100000_51;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes49.dex */
public final class NewQuickShootRecordLayout extends AbstractC2384691IGq {
    public boolean A4;
    public final NewQuickShootRecordLayout$startRecordRunnable$1 B4;
    public final Lazy C4;
    public final String D4;
    public final String E4;
    public final Paint F4;
    public final Paint G4;
    public final Paint H4;
    public final Paint I4;
    public final int J4;
    public boolean K4;
    public boolean L4;
    public boolean M4;
    public final Lazy N4;
    public final Lazy O4;
    public final Lazy P4;
    public long z4;

    @Override // X.AbstractViewOnTouchListenerC2384681IGp, X.C0R00
    public final void LJFF() {
        super.LJFF();
    }

    public final boolean getDisablePhotoActionCancel() {
        return this.M4;
    }

    @Override // X.C0R00
    public final int LJIIJJI() {
        int i = this.I;
        return i + (this.H - i);
    }

    private final int getCachedCenterMaxRadius() {
        return ((Number) this.N4.getValue()).intValue();
    }

    private final float getMultiPauseSizeRatio() {
        if (SlideSlipBottomStickerExperiment.LIZ()) {
            return 0.7f;
        }
        return 0.8333333f;
    }

    private final Bitmap getShadowBitmap() {
        return (Bitmap) this.O4.getValue();
    }

    private final Rect getShadowPosition() {
        return (Rect) this.P4.getValue();
    }

    private final Vibrator getVibrator() {
        return (Vibrator) this.C4.getValue();
    }

    @Override // X.AbstractViewOnTouchListenerC2384681IGp, X.C0R00
    public final boolean LJII() {
        int i = this.u;
        if (i != 1000 && i != 1001) {
            return false;
        }
        return true;
    }

    @Override // X.AbstractViewOnTouchListenerC2384681IGp
    public final void LJJJJJ() {
        FrameLayout frameLayout;
        if (LJII() && (frameLayout = this.T1) != null) {
            frameLayout.setBackgroundColor(0);
        }
    }

    public final void LJJLI() {
        if (this.A4) {
            TimonTransmit.android_view_View_removeCallbacks(this, this.B4);
            this.A4 = false;
        }
    }

    private final float getTakePhotoRadius() {
        float f;
        if (!LJJJJI()) {
            f = this.L;
        } else {
            f = this.p2;
        }
        return f * 0.815f;
    }

    @Override // X.AbstractViewOnTouchListenerC2384681IGp, X.C0R00
    public final boolean LJIJJ() {
        if (this.u == 1000 && this.v1 && !C701330RWe.LJJJJIZL(this.N.getEditReportModel().getShootWay())) {
            return true;
        }
        return false;
    }

    @Override // X.AbstractViewOnTouchListenerC2384681IGp
    public final void LJJJI() {
        if (!LJII() && !LJI()) {
            super.LJJJI();
            return;
        }
        ImageView imageView = this.P1;
        if (imageView == null) {
            return;
        }
        imageView.setVisibility(8);
    }

    @Override // X.AbstractViewOnTouchListenerC2384681IGp
    public final void LJJJJJL() {
        ImageView imageView;
        ImageView imageView2 = this.P1;
        if (imageView2 != null) {
            imageView2.setVisibility(8);
        }
        if ((LJII() || LJI()) && (imageView = this.P1) != null) {
            imageView.setImageResource(this.J4);
        }
    }

    @Override // X.AbstractViewOnTouchListenerC2384681IGp, X.C0R00
    public final void LJIIZILJ() {
        super.LJIIZILJ();
        Paint paint = this.F4;
        if (paint != null) {
            paint.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.white));
        }
        Paint paint2 = this.H4;
        if (paint2 != null) {
            paint2.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.white));
        }
    }

    @Override // X.AbstractViewOnTouchListenerC2384681IGp, X.C0R00
    public final void LJIJ() {
        if (this.v2 || !this.n || !LJI()) {
            return;
        }
        if (!LJII() && !LJI()) {
            super.LJIJ();
            return;
        }
        ImageView imageView = this.P1;
        if (imageView != null) {
            imageView.setVisibility(0);
        }
    }

    @Override // X.AbstractViewOnTouchListenerC2384681IGp
    public final void LJJJJZ() {
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
        super.LJJJJZ();
        LJJJJI();
        Paint paint = this.F4;
        if (paint != null) {
            paint.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f061692));
        }
        Paint paint2 = this.H4;
        if (paint2 != null) {
            if (this.K4) {
                iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f061692);
            } else {
                iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f0601c5);
            }
            paint2.setColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
        }
    }

    @Override // X.AbstractViewOnTouchListenerC2384681IGp, X.C0R00
    public final boolean LJI() {
        Integer numValueOf;
        int i = this.u;
        if ((i != 3 && i != 1) || !getShowQuickShootIconInCombineMode()) {
            int i2 = this.u;
            if (i2 == 3 || i2 == 1) {
                Integer[] numArr = {10, 11, 14, 8};
                ShortVideoContext shortVideoContext = this.N;
                if (shortVideoContext != null) {
                    numValueOf = Integer.valueOf(shortVideoContext.x2);
                } else {
                    numValueOf = null;
                }
                if (!ArraysKt___ArraysKt.contains(numArr, numValueOf)) {
                    return false;
                }
            } else {
                return false;
            }
        }
        return true;
    }

    public final void LJJLIIIIJ() {
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        ViewPropertyAnimator viewPropertyAnimatorScaleX;
        ViewPropertyAnimator viewPropertyAnimatorScaleY;
        ViewPropertyAnimator duration;
        ViewPropertyAnimator viewPropertyAnimatorWithEndAction;
        if (!LJJJJI()) {
            animate().scaleX(1.2f).scaleY(1.2f).setDuration(100L).withEndAction(new Runnable() { // from class: X.07xo
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.animate().scaleX(1.0f).scaleY(1.0f).setDuration(100L).start();
                }
            }).start();
            ImageView imageView = this.P1;
            if (imageView != null && (viewPropertyAnimatorAnimate = imageView.animate()) != null && (viewPropertyAnimatorScaleX = viewPropertyAnimatorAnimate.scaleX(1.2f)) != null && (viewPropertyAnimatorScaleY = viewPropertyAnimatorScaleX.scaleY(1.2f)) != null && (duration = viewPropertyAnimatorScaleY.setDuration(100L)) != null && (viewPropertyAnimatorWithEndAction = duration.withEndAction(new Runnable() { // from class: X.1H0l
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.P1.animate().scaleX(1.0f).scaleY(1.0f).setDuration(100L).start();
                }
            })) != null) {
                viewPropertyAnimatorWithEndAction.start();
                return;
            }
            return;
        }
        LJJJLIIL();
    }

    public final void LJJLIIIJ() {
        if (getCurrentVolumeKeyAction() == 0) {
            TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.1IGz
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LJJLIIIIJ();
                }
            });
        } else if (LJJJJI()) {
            TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.1IH0
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LJJLIIIIJ();
                }
            });
        }
        CameraShootSource cameraShootSource = this.t4;
        if (cameraShootSource == null || !cameraShootSource.LJI()) {
            if (StudioCreateCameraSpecificationsRecord.LIZ()) {
                try {
                    if (Build.VERSION.SDK_INT >= 26) {
                        getVibrator().vibrate(VibrationEffect.createOneShot(35L, -1));
                    } else {
                        getVibrator().vibrate(35L);
                    }
                    Result.m1866constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sho.w.NewQuickShootRecordLayout", "takph", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
            }
            InterfaceC2384731IGu interfaceC2384731IGu = this.s4;
            if (interfaceC2384731IGu != null) {
                interfaceC2384731IGu.shotScreen();
            }
        }
        LJJLI();
        int i = this.f5035t;
        if (i != 13 && i != 14) {
            LJJIIZ(4);
        }
        this.u2 = true;
        this.s4.LJ();
    }

    public final void setDisablePhotoActionCancel(boolean z) {
        this.M4 = z;
    }

    @Override // X.C0R00
    public void setIsEcommerceIMRecord(boolean z) {
        this.L4 = z;
    }

    @Override // X.AbstractViewOnTouchListenerC2384681IGp
    public final void LJJIZ(Canvas canvas) {
        if (canvas == null) {
            return;
        }
        LJJL(canvas, false);
    }

    @Override // X.AbstractViewOnTouchListenerC2384681IGp
    public final void LJJJ(Canvas canvas) {
        if (canvas == null) {
            return;
        }
        LJJL(canvas, true);
    }

    @Override // X.C0R00
    public final void LIZIZ(boolean z) {
        Context context;
        int i;
        this.K4 = z;
        Paint paint = this.H4;
        if (paint != null) {
            if (z) {
                context = getContext();
                i = R.color.__res_0x7f061692;
            } else {
                context = getContext();
                i = R.color.__res_0x7f0601c5;
            }
            paint.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, i));
        }
    }

    @Override // X.AbstractViewOnTouchListenerC2384681IGp, X.C0R00
    public final void LJIIL(int i) {
        if (LJII()) {
            LJJIIJZLJL(0);
            this.L0 = true;
        } else {
            super.LJIIL(i);
        }
    }

    @Override // X.AbstractViewOnTouchListenerC2384681IGp
    public final void LJJIJIIJI(Canvas canvas) {
        if (!this.n && this.u1) {
            Paint paint = this.y;
            if (paint != null) {
                paint.setStyle(Paint.Style.STROKE);
                return;
            }
            return;
        }
        this.L0 = true;
        LJJIJIIJIL(0, canvas);
    }

    @Override // X.AbstractC2384691IGq, X.AbstractViewOnTouchListenerC2384681IGp, X.C0R00
    public void setQuickRecordIconRes(int i) {
        ImageView imageView;
        if ((LJII() || LJI()) && (imageView = this.P1) != null) {
            imageView.setImageResource(this.J4);
        }
        LJIJ();
    }

    @Override // X.AbstractViewOnTouchListenerC2384681IGp
    public final void LJJIL(Canvas canvas) {
        if (this.z != null && canvas != null) {
            float measuredWidth = getMeasuredWidth() / 2.0f;
            float measuredHeight = getMeasuredHeight() / 2.0f;
            LiveAnimation liveAnimation = this.C2;
            AnimState$ChildProperty animState$ChildProperty = liveAnimation.LJIIIIZZ;
            AnimState$ChildProperty animState$ChildProperty2 = liveAnimation.LJIIIZ;
            this.C2.LJ(canvas, measuredWidth, measuredHeight, animState$ChildProperty.getFilledCircleProperty().LIZJ, this.C2.LJIIIZ.getFilledCircleProperty().LIZIZ, animState$ChildProperty2.getFilledCircleProperty().LIZ);
            Paint mTransparentPaint = this.z;
            Intrinsics.checkNotNullExpressionValue(mTransparentPaint, "mTransparentPaint");
            LJJJZ(canvas, measuredWidth, measuredHeight, animState$ChildProperty2, animState$ChildProperty, mTransparentPaint);
        }
    }

    @Override // X.AbstractViewOnTouchListenerC2384681IGp, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        float f = this.g2;
        this.f5033J = (int) f;
        this.I = (int) f;
        this.H = (int) this.b2;
        canvas.drawBitmap(getShadowBitmap(), (Rect) null, getShadowPosition(), (Paint) null);
        if (!LJII()) {
            super.dispatchDraw(canvas);
            return;
        }
        int i = this.f5035t;
        if (i == 6 || i == 7 || i == 8) {
            LJJIIZ(1);
        }
        LJJIJIL(canvas);
        int i2 = this.f5035t;
        if (i2 == 2) {
            if (!this.x2) {
                this.s4.LIZIZ();
                this.x2 = true;
                return;
            }
            return;
        }
        if (i2 != 1) {
            return;
        }
        this.x2 = false;
    }

    /* JADX WARN: Removed duplicated region for block: B:199:0x02ff  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0141  */
    @Override // X.AbstractC2384691IGq, X.AbstractViewOnTouchListenerC2384681IGp, X.AbstractC706800RhD, X.C0R00, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouchEvent(android.view.MotionEvent r13) {
        /*
            Method dump skipped, instructions count: 812
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.widget.NewQuickShootRecordLayout.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // X.AbstractViewOnTouchListenerC2384681IGp
    public final int LJJII(int i, long j) {
        float f;
        float f2;
        float fUptimeMillis = (SystemClock.uptimeMillis() - j) / 300.0f;
        if (this.u2) {
            return (int) (this.M * 0.815f);
        }
        int i2 = this.f5035t;
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    if (i2 != 4) {
                        switch (i2) {
                            case 9:
                            case 10:
                            case 11:
                                break;
                            case 12:
                                break;
                            default:
                                return 0;
                        }
                    }
                    int i3 = this.f5033J;
                    float f3 = (i3 * 0.1f) + (i3 * 0.7f * fUptimeMillis);
                    int i4 = this.M;
                    f2 = f3 + ((((i4 * 0.1f) + ((i4 * 0.7f) * fUptimeMillis)) - f3) * fUptimeMillis);
                }
                f = this.f5033J * 0.1f;
            } else {
                int i5 = this.f5033J;
                float f4 = 1;
                float f5 = f4 - (1.0f * fUptimeMillis);
                float f6 = (i5 * 0.1f) + (i5 * 0.7f * f5);
                int i6 = this.M;
                f2 = f6 + ((((i6 * 0.1f) + ((i6 * 0.7f) * f5)) - f6) * (f4 - fUptimeMillis));
            }
            return (int) f2;
        }
        f = this.M * 0.815f;
        return (int) f;
    }

    public final void LJJL(Canvas canvas, boolean z) {
        float measuredWidth = getMeasuredWidth() / 2.0f;
        float measuredHeight = getMeasuredHeight() / 2.0f;
        C1758600vkt filledCircleProperty = this.C2.LJIIJ().getFilledCircleProperty();
        int i = filledCircleProperty.LIZ;
        this.C2.LJ(canvas, measuredWidth, measuredHeight, filledCircleProperty.LIZJ, filledCircleProperty.LIZIZ, i);
        if (z) {
            LiveAnimation liveAnimation = this.C2;
            float f = liveAnimation.LJIIJJI.LJ * 360.0f;
            C1758600vkt circlePointsProperty = liveAnimation.LJIIJ().getCirclePointsProperty();
            int i2 = circlePointsProperty.LIZ;
            this.C2.LIZLLL(measuredWidth, measuredHeight, f, circlePointsProperty.LIZJ, circlePointsProperty.LIZIZ, i2, canvas);
        }
        LiveAnimation liveAnimation2 = this.C2;
        float f2 = liveAnimation2.LJIIJJI.LIZLLL * 360.0f;
        C1758600vkt innerProgressRing = liveAnimation2.LJIIJ().getInnerProgressRing();
        int i3 = innerProgressRing.LIZ;
        this.C2.LJI(measuredWidth, measuredHeight, f2, innerProgressRing.LIZJ, innerProgressRing.LIZIZ, i3, canvas);
        C1758600vkt innerProgressBgRing = this.C2.LJIIJ().getInnerProgressBgRing();
        int i4 = innerProgressBgRing.LIZ;
        this.C2.LJFF(canvas, measuredWidth, measuredHeight, innerProgressBgRing.LIZJ, innerProgressBgRing.LIZIZ, i4);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NewQuickShootRecordLayout(Context context, AttributeSet attributeSet) {
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.B4 = new NewQuickShootRecordLayout$startRecordRunnable$1(this, context);
        this.C4 = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(context, 724));
        this.D4 = "im_camera_audio_permision";
        this.E4 = "is_req_audio_per";
        Paint paint = new Paint();
        this.F4 = paint;
        Paint paint2 = new Paint();
        this.G4 = paint2;
        Paint paint3 = new Paint();
        this.H4 = paint3;
        Paint paint4 = new Paint();
        this.I4 = paint4;
        this.J4 = R.drawable.__res_0x7f0806f5;
        this.K4 = true;
        paint.setStyle(Paint.Style.FILL);
        paint.setAntiAlias(true);
        paint4.setStyle(Paint.Style.FILL);
        paint4.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.ConstTextInverse));
        paint4.setAntiAlias(true);
        paint3.setStyle(Paint.Style.FILL);
        LJJJJI();
        paint.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f061692));
        if (this.K4) {
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f061692);
        } else {
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f0601c5);
        }
        paint3.setColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
        paint3.setAntiAlias(true);
        paint2.setAntiAlias(true);
        this.N4 = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(context, 409));
        this.O4 = LazyKt__LazyJVMKt.lazy(new ALambdaS882S0100000_51(this, 325));
        this.P4 = LazyKt__LazyJVMKt.lazy(new ALambdaS882S0100000_51(this, 326));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0228  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x02ae  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x02e7  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x011a A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01cd  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x01cf  */
    @Override // X.AbstractViewOnTouchListenerC2384681IGp
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIJIIJIL(int r19, android.graphics.Canvas r20) {
        /*
            Method dump skipped, instructions count: 1110
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.widget.NewQuickShootRecordLayout.LJJIJIIJIL(int, android.graphics.Canvas):void");
    }

    @Override // X.AbstractViewOnTouchListenerC2384681IGp
    public final void LJJJJLI(int i, boolean z, boolean z2) {
        super.LJJJJLI(i, z, z2);
        this.u2 = false;
        int i2 = this.u;
        if (i2 == 1000) {
            Function0<Boolean> function0 = this.i;
            if (function0 != null && function0.invoke().booleanValue()) {
                this.z4 = 350L;
            } else {
                this.z4 = 150L;
            }
        } else if (i2 == 1001) {
            this.z4 = 0L;
        }
        this.L0 = false;
        if (LJII() && !LJIJJ()) {
            LJJJJZ();
            LJJJJZI(false);
            LJJIIZ(7);
            invalidate();
        } else if (LJIJJ()) {
            LJIIZILJ();
            LJJJJZI(false);
            LJJIIZ(6);
            invalidate();
        }
        if ((!LJII() || LJIJJ()) && !LJI()) {
            LJJJI();
        } else {
            LJIJ();
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        getShadowPosition().set(0, 0, i, i2);
    }

    @Override // X.AbstractViewOnTouchListenerC2384681IGp
    public final void LJJIJL(Canvas canvas, float f, float f2, Paint borderPaint) {
        Intrinsics.checkNotNullParameter(borderPaint, "borderPaint");
        LiveAnimation liveAnimation = this.C2;
        LJJJZ(canvas, f, f2, liveAnimation.LJIIIIZZ, liveAnimation.LJIIIZ, borderPaint);
    }

    public final void LJJJZ(Canvas canvas, float f, float f2, AnimState$ChildProperty animState$ChildProperty, AnimState$ChildProperty animState$ChildProperty2, Paint borderPaint) {
        C2301661EwL c2301661EwL = this.C2.LJIIJ;
        float f3 = c2301661EwL.LIZ;
        float f4 = c2301661EwL.LIZIZ;
        float f5 = c2301661EwL.LIZJ;
        float f6 = animState$ChildProperty2.getBorderProperty().LIZJ + ((animState$ChildProperty.getBorderProperty().LIZJ - animState$ChildProperty2.getBorderProperty().LIZJ) * f3);
        LiveAnimation liveAnimation = this.C2;
        float f7 = animState$ChildProperty2.getBorderProperty().LIZLLL;
        liveAnimation.getClass();
        Intrinsics.checkNotNullParameter(borderPaint, "borderPaint");
        borderPaint.setStrokeWidth(f7);
        if (canvas != null) {
            canvas.drawCircle(f, f2, f6, borderPaint);
        }
        float f8 = (animState$ChildProperty.getCirclePointsProperty().LIZJ - animState$ChildProperty2.getCirclePointsProperty().LIZJ) * f4;
        float f9 = (animState$ChildProperty.getCirclePointsProperty().LIZIZ - animState$ChildProperty2.getCirclePointsProperty().LIZIZ) * f4;
        float f10 = f5 * 360.0f;
        if (animState$ChildProperty != this.C2.LJIIIZ) {
            f10 = 0.0f;
        }
        C1758600vkt circlePointsProperty = animState$ChildProperty2.getCirclePointsProperty();
        int i = circlePointsProperty.LIZ;
        float f11 = circlePointsProperty.LIZIZ;
        this.C2.LIZLLL(f, f2, f10, circlePointsProperty.LIZJ + f8, f11 + f9, i, canvas);
    }
}
