package com.ss.android.ugc.aweme.shortvideo.widget;

import X.AbstractC706800RhD;
import X.C0E4J;
import X.C0R0K;
import X.C0R1G;
import X.C0XNL;
import X.C1254720ieB;
import X.C1261570ipE;
import X.C1339120kqJ;
import X.C1473905j4;
import X.C1758600vkt;
import X.C1DSH;
import X.C1FYZ;
import X.C1G59;
import X.C1IH2;
import X.C1IH3;
import X.C2301661EwL;
import X.C687240Qql;
import X.C694900R7l;
import X.C701330RWe;
import X.C739390Ssg;
import X.InterfaceC2384731IGu;
import X.InterfaceC2384761IGx;
import X.InterfaceC688550Qss;
import X.RunnableC2384741IGv;
import X.ViewOnClickListenerC303160Bnj;
import X.ViewOnClickListenerC823720WCx;
import Y.AUListenerS208S0100000_23;
import android.animation.Animator;
import android.animation.ArgbEvaluator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.SweepGradient;
import android.os.Build;
import android.os.SystemClock;
import android.os.VibrationEffect;
import android.os.Vibrator;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewPropertyAnimator;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.douyin.IUITrackerService;
import com.bytedance.timon.douyin.service.UITrackerServiceImpl;
import com.bytedance.timon.douyin.uitracker.model.OnClickListenerDelegate;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.lancet.AdViewOnClickDelegate;
import com.ss.android.ugc.aweme.lancet.ViewClickLancet;
import com.ss.android.ugc.aweme.local_test.LocalTest;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.property.RecordLivePhotoShootButtonStyleA;
import com.ss.android.ugc.aweme.property.RecordLivePhotoShootButtonStyleB;
import com.ss.android.ugc.aweme.property.StudioCreateCameraSpecificationsRecord;
import com.ss.android.ugc.aweme.property.StudioCreateCameraSpecificationsRecordBigText;
import com.ss.android.ugc.aweme.setting.TakePhotoAnimationConfigExperiment;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.flowcontrol.shootsource.CameraShootSource;
import com.ss.android.ugc.aweme.shortvideo.permission.CreativePermissionManager;
import com.ss.android.ugc.aweme.shortvideo.widget.AllInOneRecordLayout;
import com.ss.android.ugc.aweme.shortvideo.widget.live.AnimState$ChildProperty;
import com.ss.android.ugc.aweme.shortvideo.widget.live.LiveAnimation;
import com.ss.android.ugc.aweme.sticker.slideslip.config.SlideSlipBottomStickerExperiment;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS350S0000000_52;
import kotlin.jvm.internal.ALambdaS875S0100000_44;
import kotlin.jvm.internal.ALambdaS883S0100000_52;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes49.dex */
public final class AllInOneRecordLayout extends AbstractC706800RhD implements View.OnTouchListener {
    public int A;
    public final Lazy A4;
    public int B;
    public final AllInOneRecordLayout$modeOnClickListener$1 B4;
    public final ArgbEvaluator C;
    public long C1;
    public long C2;
    public float C3;
    public DashPathEffect D;
    public ImageView E;
    public FrameLayout F;
    public float G;
    public boolean G2;
    public final int G3;
    public final float H;
    public ShortVideoContext H0;
    public final int[] H1;
    public long H2;
    public final float H3;
    public final float I;

    /* renamed from: J, reason: collision with root package name */
    public float f12636J;
    public boolean K;
    public boolean L;
    public float L0;
    public boolean L1;
    public boolean M;
    public final int[] N;

    /* renamed from: O, reason: collision with root package name */
    public final LiveAnimation f12637O;
    public int P;
    public long P0;
    public Activity P1;
    public float P2;
    public List<? extends C1IH2> P3;
    public int Q;
    public InterfaceC2384731IGu R;
    public long S;
    public boolean T;
    public InterfaceC688550Qss T1;
    public float T2;
    public int U;
    public int V;
    public long V0;
    public boolean V1;
    public boolean V2;
    public boolean V3;
    public int W;
    public int b1;
    public CameraShootSource b2;
    public RunnableC2384741IGv b4;
    public final int g1;
    public final Paint g2;
    public ScaleGestureDetector k4;
    public C1FYZ l4;
    public InterfaceC2384761IGx m4;
    public float n;
    public C1IH3 n4;
    public float o;
    public float o3;
    public long o4;
    public float p;
    public final RectF p1;
    public final Paint p2;
    public boolean p4;
    public int q;
    public final Lazy q4;
    public int r;
    public final Lazy r4;
    public int s;
    public int s4;

    /* renamed from: t, reason: collision with root package name */
    public int f12638t;
    public int t4;
    public Paint u;
    public boolean u1;
    public final Paint u2;
    public int u4;
    public Paint v;
    public long v1;
    public final Paint v2;
    public int v4;
    public Paint w;
    public long w4;
    public SweepGradient x;
    public boolean x1;
    public final int x2;
    public boolean x4;
    public Matrix y;
    public boolean y1;
    public boolean y2;
    public boolean y4;
    public int z;
    public final AllInOneRecordLayout$startRecordRunnable$1 z4;

    @Override // X.C0R00
    public void setPhotoModeStopRecordInterceptor(C0R0K c0r0k) {
    }

    @Override // X.C0R00
    public final boolean LJIIIZ() {
        return this.p4;
    }

    @Override // X.C0R00
    public int getLastMode() {
        return this.s;
    }

    @Override // X.C0R00
    public int getMode() {
        return this.r;
    }

    @Override // X.C0R00
    public final void LJFF() {
        LJJIJIIJIL();
        this.L = true;
    }

    @Override // X.C0R00
    public final int LJIIJJI() {
        int i = this.A;
        return i + (this.z - i);
    }

    public final void LJJIL() {
        this.G2 = false;
        this.V2 = false;
    }

    private final float getMultiPauseSizeRatio() {
        if (SlideSlipBottomStickerExperiment.LIZ()) {
            return 0.7f;
        }
        return 0.8333333f;
    }

    private final Bitmap getShadowBitmap() {
        return (Bitmap) this.q4.getValue();
    }

    private final Rect getShadowPosition() {
        return (Rect) this.r4.getValue();
    }

    private final Vibrator getVibrator() {
        return (Vibrator) this.A4.getValue();
    }

    @Override // X.C0R00
    public final void LIZ() {
        ((ValueAnimator) this.f12637O.LJIIZILJ.getValue()).cancel();
    }

    @Override // X.C0R00
    public final void LIZJ() {
        if (this.f12638t == 1) {
            LJJII(0);
            this.y1 = true;
        }
    }

    @Override // X.C0R00
    public final void LJ() {
        LJJIII(8);
        invalidate();
    }

    @Override // X.C0R00
    public final boolean LJII() {
        int i = this.r;
        if (i != 1000 && i != 1001) {
            return false;
        }
        return true;
    }

    @Override // X.C0R00
    public final void LJIIJ() {
        if (this.r != 5) {
            return;
        }
        LJJJ(this.s, this.L1, this.y4);
    }

    public final boolean LJJIJL() {
        if (!LJII() && !this.x4) {
            return false;
        }
        return true;
    }

    public final void LJJIZ() {
        if (this.T) {
            TimonTransmit.android_view_View_removeCallbacks(this, this.z4);
            this.T = false;
        }
    }

    private final DashPathEffect getDashPathEffect() {
        if (this.D == null) {
            this.D = new DashPathEffect(new float[]{5.0f, 5.0f}, 0.0f);
        }
        return this.D;
    }

    private final float getTakePhotoRadius() {
        float f;
        if (!LJJIJL()) {
            f = this.V;
        } else {
            f = this.f12636J;
        }
        return f * 0.815f;
    }

    @Override // X.C0R00
    public final void LJIILL() {
        int i = this.q;
        if (i == 8 || i == 7) {
            LJJIII(10);
            invalidate();
        }
    }

    public final boolean LJJIJIL() {
        if (System.currentTimeMillis() - this.v1 < 300) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C0R00
    public long getActionDownTime() {
        MutableLiveData mutableLiveDataJW0;
        Long l;
        InterfaceC688550Qss interfaceC688550Qss = this.T1;
        if (interfaceC688550Qss != null && (mutableLiveDataJW0 = interfaceC688550Qss.JW0()) != null && (l = (Long) mutableLiveDataJW0.getValue()) != null) {
            return l.longValue();
        }
        return this.C1;
    }

    @Override // X.C0R00
    public final void LJIILIIL() {
        int i = this.b1;
        if (i != -1) {
            this.r = i;
            LJJJJJ();
            this.b1 = -1;
            invalidate();
        }
        int i2 = this.q;
        if (i2 == 3 || i2 == 2 || i2 == 9) {
            if (this.o4 > 0) {
                LJJIII(7);
            } else {
                LJJIII(4);
            }
            this.p4 = false;
        }
        LJJII(0);
    }

    @Override // X.C0R00
    public final void LJIIZILJ() {
        Paint paint = this.u;
        if (paint != null) {
            paint.setColor(this.s4);
        }
        Paint paint2 = this.v;
        if (paint2 != null) {
            paint2.setColor(this.t4);
        }
        this.g2.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.white));
        this.u2.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.white));
    }

    @Override // X.C0R00
    public final void LJIJ() {
        if (this.L || !getNeedDrawCircle() || !LJI()) {
            return;
        }
        if (!LJII() && !LJI()) {
            ImageView imageView = this.E;
            if (imageView != null && LJI()) {
                imageView.setVisibility(0);
                return;
            }
            return;
        }
        ImageView imageView2 = this.E;
        if (imageView2 != null) {
            imageView2.setVisibility(0);
        }
    }

    @Override // X.C0R00
    public final void LJIJI() {
        int i = this.q;
        if (i == 1 || i == 4 || i == 10 || (RecordLivePhotoShootButtonStyleB.LIZ() && this.q == 5)) {
            LJJIII(2);
            invalidate();
            return;
        }
        int i2 = this.q;
        if (i2 != 8 && i2 != 7) {
            if (i2 == 3 || i2 == 2) {
                LJJIII(4);
                return;
            }
            return;
        }
        LJJIII(9);
        invalidate();
    }

    @Override // X.C0R00
    public final boolean LJIJJ() {
        ShortVideoContext shortVideoContext;
        EditReportModel editReportModel;
        String shootWay;
        if (this.r != 1000 || !this.l || ((shortVideoContext = this.H0) != null && (editReportModel = shortVideoContext.getEditReportModel()) != null && (shootWay = editReportModel.getShootWay()) != null && C701330RWe.LJJJJIZL(shootWay))) {
            return false;
        }
        return true;
    }

    public final void LJJIJIIJIL() {
        if (!LJII() && !LJI()) {
            ImageView imageView = this.E;
            if (imageView != null && LJI()) {
                imageView.setVisibility(8);
                return;
            }
            return;
        }
        ImageView imageView2 = this.E;
        if (imageView2 == null) {
            return;
        }
        imageView2.setVisibility(8);
    }

    public final void LJJJI() {
        Paint paint = this.u;
        if (paint != null) {
            paint.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f061692));
        }
        Paint paint2 = this.v;
        if (paint2 != null) {
            paint2.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f061183));
        }
    }

    public final void LJJJIL() {
        Context context;
        Paint paint = this.u;
        if (paint != null) {
            paint.setColor(this.u4);
        }
        Paint paint2 = this.v;
        if (paint2 != null) {
            paint2.setColor(this.v4);
        }
        Paint paint3 = this.g2;
        Context context2 = getContext();
        int i = R.color.__res_0x7f061692;
        paint3.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context2, R.color.__res_0x7f061692));
        Paint paint4 = this.u2;
        if (this.y2) {
            context = getContext();
        } else {
            context = getContext();
            i = R.color.__res_0x7f0601c5;
        }
        paint4.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, i));
    }

    @Override // X.C0R00
    public final boolean LJI() {
        Integer numValueOf;
        int i = this.r;
        if ((i != 3 && i != 1) || !getShowQuickShootIconInCombineMode()) {
            int i2 = this.r;
            if (i2 == 3 || i2 == 1) {
                Integer[] numArr = {10, 11, 14, 8};
                ShortVideoContext shortVideoContext = this.H0;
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

    @Override // X.C0R00
    public final void LJIILJJIL() {
        InterfaceC2384731IGu interfaceC2384731IGu;
        int i = this.b1;
        if (i != -1) {
            this.r = i;
            LJJJJJ();
            this.b1 = -1;
            invalidate();
        }
        setHasBeenMoveScaled(false);
        InterfaceC2384731IGu interfaceC2384731IGu2 = this.R;
        if (interfaceC2384731IGu2 != null) {
            interfaceC2384731IGu2.LIZLLL();
        }
        int i2 = this.q;
        if (i2 == 3 || i2 == 2 || i2 == 9) {
            if (this.o4 > 0) {
                LJJIII(7);
            } else {
                LJJIII(4);
            }
        }
        CameraShootSource cameraShootSource = this.b2;
        if ((cameraShootSource == null || !cameraShootSource.LJFF()) && (interfaceC2384731IGu = this.R) != null) {
            interfaceC2384731IGu.LJI(true);
        }
        this.w4 = System.currentTimeMillis();
        invalidate();
    }

    public final void LJJIJLIJ() {
        if (getCurrentVolumeKeyAction() == 0 || LJJIJL()) {
            TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.07xn
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ViewPropertyAnimator viewPropertyAnimatorAnimate;
                    ViewPropertyAnimator viewPropertyAnimatorScaleX;
                    ViewPropertyAnimator viewPropertyAnimatorScaleY;
                    ViewPropertyAnimator duration;
                    ViewPropertyAnimator viewPropertyAnimatorWithEndAction;
                    final AllInOneRecordLayout allInOneRecordLayout = this.a;
                    if (!allInOneRecordLayout.LJJIJL()) {
                        allInOneRecordLayout.animate().scaleX(1.2f).scaleY(1.2f).setDuration(100L).withEndAction(new Runnable() { // from class: X.07xl
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                allInOneRecordLayout.animate().scaleX(1.0f).scaleY(1.0f).setDuration(100L).start();
                            }
                        }).start();
                        ImageView imageView = allInOneRecordLayout.E;
                        if (imageView != null && (viewPropertyAnimatorAnimate = imageView.animate()) != null && (viewPropertyAnimatorScaleX = viewPropertyAnimatorAnimate.scaleX(1.2f)) != null && (viewPropertyAnimatorScaleY = viewPropertyAnimatorScaleX.scaleY(1.2f)) != null && (duration = viewPropertyAnimatorScaleY.setDuration(100L)) != null && (viewPropertyAnimatorWithEndAction = duration.withEndAction(new Runnable() { // from class: X.07xm
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                ImageView imageView2 = allInOneRecordLayout.E;
                                Intrinsics.checkNotNull(imageView2);
                                imageView2.animate().scaleX(1.0f).scaleY(1.0f).setDuration(100L).start();
                            }
                        })) != null) {
                            viewPropertyAnimatorWithEndAction.start();
                            return;
                        }
                        return;
                    }
                    allInOneRecordLayout.LJJJJI();
                }
            });
        }
        CameraShootSource cameraShootSource = this.b2;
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
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sho.w.AllInOneRecordLayout", "newModeSingleTap", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
            }
            InterfaceC2384731IGu interfaceC2384731IGu = this.R;
            if (interfaceC2384731IGu != null) {
                interfaceC2384731IGu.shotScreen();
            }
        }
        LJJIZ();
        int i = this.q;
        if (i != 11 && i != 12) {
            LJJIII(4);
        }
        this.K = true;
    }

    public final void LJJJJI() {
        TakePhotoAnimationConfigExperiment takePhotoAnimationConfigExperiment = TakePhotoAnimationConfigExperiment.INSTANCE;
        long animationDuring = takePhotoAnimationConfigExperiment.getConfig().getAnimationDuring();
        if (animationDuring <= 0) {
            return;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, takePhotoAnimationConfigExperiment.getConfig().getAnimationScale());
        valueAnimatorOfFloat.setDuration(animationDuring);
        valueAnimatorOfFloat.setInterpolator(new LinearInterpolator());
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS208S0100000_23(this, 12));
        valueAnimatorOfFloat.start();
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new Animator.AnimatorListener() { // from class: X.0cSz
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                TakePhotoAnimationConfigExperiment takePhotoAnimationConfigExperiment2 = TakePhotoAnimationConfigExperiment.INSTANCE;
                long animationDuring2 = takePhotoAnimationConfigExperiment2.getConfig().getAnimationDuring();
                if (animationDuring2 <= 0) {
                    return;
                }
                ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(takePhotoAnimationConfigExperiment2.getConfig().getAnimationScale(), 1.0f);
                valueAnimatorOfFloat2.setDuration(animationDuring2);
                valueAnimatorOfFloat2.setInterpolator(new LinearInterpolator());
                valueAnimatorOfFloat2.addUpdateListener(new AUListenerS208S0100000_23(this.a, 13));
                valueAnimatorOfFloat2.start();
            }
        });
    }

    public final void LJJJJJ() {
        if (LJII()) {
            this.Q = ((Number) QuickShootClickRecordTimeLimit1S.LIZ.getValue()).intValue();
            return;
        }
        ShortVideoContext shortVideoContext = this.H0;
        if (shortVideoContext != null && (8 == shortVideoContext.x2 || 10 == shortVideoContext.x2 || 11 == shortVideoContext.x2 || 14 == shortVideoContext.x2)) {
            this.Q = ((Number) SplitShootClickRecordTimeExperiment.LIZ.getValue()).intValue();
            C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("duration_time=");
            sb.append(this.Q);
            C1G59.LIZLLL(c1339120kqJ, "split_shoot_click_record_time", StringBuilderCache.release(sb));
            return;
        }
        this.Q = 350;
    }

    @Override // X.C0R00
    public void setCameraShootSource(CameraShootSource cameraShootSource) {
        this.b2 = cameraShootSource;
    }

    @Override // X.C0R00
    public void setIsEcommerceIMRecord(boolean z) {
        this.V1 = z;
    }

    @Override // X.C0R00
    @Deprecated(message = "废弃，请使用RecordControlApi#isRecording")
    public void setIsRecording(boolean z) {
        this.p4 = z;
    }

    @Override // X.C0R00
    public void setLiveRecordingDuration(int i) {
        this.P = i;
    }

    @Override // X.C0R00
    public void setOnGestureListener(C1FYZ c1fyz) {
        this.l4 = c1fyz;
    }

    @Override // X.C0R00
    public void setPressRecordGestureListener(InterfaceC2384761IGx interfaceC2384761IGx) {
        this.m4 = interfaceC2384761IGx;
    }

    @Override // X.C0R00
    public void setRecordEffectLoadingListener(C1IH3 c1ih3) {
        this.n4 = c1ih3;
    }

    @Override // X.C0R00
    public void setRecordListener(InterfaceC2384731IGu interfaceC2384731IGu) {
        this.R = interfaceC2384731IGu;
    }

    @Override // X.C0R00
    public void setRecordLogicCallbackApi(InterfaceC688550Qss interfaceC688550Qss) {
        this.T1 = interfaceC688550Qss;
    }

    @Override // X.C0R00
    public void setRecordingTime(long j) {
        this.o4 = j;
    }

    @Override // X.C0R00
    public void setScaleGestureDetector(ScaleGestureDetector scaleGestureDetector) {
        this.k4 = scaleGestureDetector;
    }

    @Override // X.C0R00
    public void setShortVideoContext(ShortVideoContext shortVideoContext) {
        this.H0 = shortVideoContext;
    }

    @Override // X.C0R00
    public final void LIZLLL(int i) {
        InterfaceC2384731IGu interfaceC2384731IGu = this.R;
        if (interfaceC2384731IGu != null) {
            interfaceC2384731IGu.LJIIIIZZ(i);
        }
    }

    @Override // X.C0R00
    public void setActivity(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.P1 = activity;
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        throw new UnsupportedOperationException();
    }

    @Override // android.view.View
    public void setOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        throw new UnsupportedOperationException();
    }

    @Override // X.C0R00
    public void setOnLongPressedClickListenerList(List<? extends C1IH2> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        this.P3 = list;
    }

    @Override // X.C0R00
    public void setColorSchemeIconRes(int i) {
        ImageView imageView = this.E;
        if (imageView == null) {
            return;
        }
        Intrinsics.checkNotNull(imageView);
        imageView.setImageResource(i);
    }

    @Override // X.C0R00
    public void setHasBeenMoveScaled(boolean z) {
        this.u1 = z;
        this.v1 = System.currentTimeMillis();
    }

    @Override // X.C0R00
    public final void LIZIZ(boolean z) {
        Context context;
        int i;
        this.y2 = z;
        Paint paint = this.u2;
        if (z) {
            context = getContext();
            i = R.color.__res_0x7f061692;
        } else {
            context = getContext();
            i = R.color.__res_0x7f0601c5;
        }
        paint.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, i));
    }

    @Override // X.C0R00
    public final void LJIIL(int i) {
        if (LJII()) {
            LJJII(0);
            this.y1 = true;
        } else {
            LJIL(this, this.B4);
            this.b1 = this.r;
            this.r = i;
            LJJJJJ();
        }
    }

    public final void LJJJJ(boolean z) {
        if (!RecordLivePhotoShootButtonStyleB.LIZ()) {
            return;
        }
        if (!z && !C694900R7l.LIZ()) {
            return;
        }
        LiveAnimation.LJIILIIL(this.f12637O, new ALambdaS883S0100000_52(this, 189));
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
        if (i == 4 && this.q == 11) {
            LJJIII(1);
            this.r = 1;
        }
    }

    @Override // X.C0R00
    public void setColorSchemeBackground(FrameLayout background) {
        FrameLayout frameLayout;
        Intrinsics.checkNotNullParameter(background, "background");
        this.F = background;
        if (LJII() && (frameLayout = this.F) != null) {
            frameLayout.setBackgroundColor(0);
        }
    }

    @Override // X.C0R00
    public void setQuickRecordIconRes(int i) {
        ImageView imageView;
        if ((LJII() || LJI()) && (imageView = this.E) != null) {
            imageView.setImageResource(this.x2);
        }
        LJIJ();
    }

    public final void LJJII(int i) {
        C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("changeStatusInCombinedMode ");
        sb.append(this.f12638t);
        sb.append("-->");
        sb.append(i);
        C1G59.LIZLLL(c1339120kqJ, "syz", StringBuilderCache.release(sb));
        this.f12638t = i;
        this.V0 = SystemClock.uptimeMillis();
    }

    @Override // X.C0R00
    public void setColorSchemeIcon(ImageView icon) {
        ImageView imageView;
        Intrinsics.checkNotNullParameter(icon, "icon");
        this.E = icon;
        icon.setVisibility(8);
        if ((LJII() || LJI()) && (imageView = this.E) != null) {
            imageView.setImageResource(this.x2);
        }
        LJIJ();
    }

    public final int LJJ(long j) {
        int i;
        int i2;
        if (this.x4) {
            if (this.L1) {
                i = this.s4;
                i2 = i;
            } else {
                i = this.u4;
                i2 = this.s4;
            }
        } else if (this.L1) {
            i = this.s4;
            i2 = this.u4;
        } else {
            i = this.u4;
            i2 = i;
        }
        if (SystemClock.uptimeMillis() - this.P0 > 300) {
            return i2;
        }
        Object objEvaluate = this.C.evaluate(((r4 - j) * 1.0f) / 300, Integer.valueOf(i), Integer.valueOf(i2));
        Intrinsics.checkNotNull(objEvaluate, "null cannot be cast to non-null type kotlin.Int");
        return ((Integer) objEvaluate).intValue();
    }

    public final int LJJI(long j) {
        float f;
        float f2;
        float fUptimeMillis = (SystemClock.uptimeMillis() - j) / 300.0f;
        if (this.K) {
            return (int) (this.W * 0.815f);
        }
        switch (this.q) {
            case 1:
                f2 = this.W * 0.815f;
                return (int) f2;
            case 2:
                int i = this.B;
                float f3 = 1;
                float f4 = f3 - (1.0f * fUptimeMillis);
                float f5 = (i * 0.1f) + (i * 0.7f * f4);
                int i2 = this.W;
                f = f5 + ((((i2 * 0.1f) + ((i2 * 0.7f) * f4)) - f5) * (f3 - fUptimeMillis));
                return (int) f;
            case 3:
            case 7:
            case 8:
            case 9:
                f2 = this.B * 0.1f;
                return (int) f2;
            case 4:
            case 10:
                int i3 = this.B;
                float f6 = (i3 * 0.1f) + (i3 * 0.7f * fUptimeMillis);
                int i4 = this.W;
                f = f6 + ((((i4 * 0.1f) + ((i4 * 0.7f) * fUptimeMillis)) - f6) * fUptimeMillis);
                return (int) f;
            case 5:
            case 6:
            default:
                return 0;
        }
    }

    public final int LJJIFFI(long j) {
        int i;
        int i2;
        if (this.x4) {
            if (this.L1) {
                i = this.t4;
                i2 = i;
            } else {
                i = this.v4;
                i2 = this.t4;
            }
        } else if (this.L1) {
            i = this.t4;
            i2 = this.v4;
        } else {
            i = this.v4;
            i2 = i;
        }
        long jUptimeMillis = SystemClock.uptimeMillis() - j;
        if (jUptimeMillis > 300) {
            return i2;
        }
        Object objEvaluate = this.C.evaluate((jUptimeMillis * 1.0f) / 300, Integer.valueOf(i), Integer.valueOf(i2));
        Intrinsics.checkNotNull(objEvaluate, "null cannot be cast to non-null type kotlin.Int");
        return ((Integer) objEvaluate).intValue();
    }

    public final void LJJIII(int i) {
        C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("changeStatusTo ");
        sb.append(this.q);
        sb.append("-->");
        sb.append(i);
        C1G59.LIZLLL(c1339120kqJ, "syz", StringBuilderCache.release(sb));
        this.q = i;
        this.P0 = SystemClock.uptimeMillis();
        if (i != 1) {
            if (i != 3) {
                if (i != 8) {
                    return;
                }
            } else {
                setContentDescription(C739390Ssg.LIZJ(R.string.__res_0x7f11011d));
                setImportantForAccessibility(1);
                performAccessibilityAction(64, null);
                sendAccessibilityEvent(32768);
                return;
            }
        }
        setContentDescription(C739390Ssg.LIZJ(R.string.__res_0x7f110127));
    }

    public final void LJJIJ(Canvas canvas) {
        if (this.v != null && canvas != null) {
            float measuredWidth = getMeasuredWidth() / 2.0f;
            float measuredHeight = getMeasuredHeight() / 2.0f;
            LiveAnimation liveAnimation = this.f12637O;
            AnimState$ChildProperty animState$ChildProperty = liveAnimation.LJIIIIZZ;
            AnimState$ChildProperty animState$ChildProperty2 = liveAnimation.LJIIIZ;
            this.f12637O.LJ(canvas, measuredWidth, measuredHeight, animState$ChildProperty.getFilledCircleProperty().LIZJ, this.f12637O.LJIIIZ.getFilledCircleProperty().LIZIZ, animState$ChildProperty2.getFilledCircleProperty().LIZ);
            Paint paint = this.v;
            Intrinsics.checkNotNull(paint);
            LJJIIZ(canvas, measuredWidth, measuredHeight, animState$ChildProperty2, animState$ChildProperty, paint);
        }
    }

    public final void LJJIIJZLJL(Canvas canvas) {
        canvas.save();
        long jUptimeMillis = SystemClock.uptimeMillis();
        if (this.q == 2) {
            LJJIJIIJIL();
            LJJJI();
        }
        if (this.q == 2 && jUptimeMillis - this.P0 > 300) {
            LJJIII(3);
            LJJII(0);
        }
        if (this.q == 7 && jUptimeMillis - this.P0 > 300) {
            LJJIII(8);
            LJJII(0);
            this.y1 = false;
            invalidate();
        }
        if (this.q == 9) {
            LJJIJIIJIL();
            if (jUptimeMillis - this.P0 > 300) {
                LJJIII(3);
                LJJII(0);
                invalidate();
            }
        }
        int i = this.q;
        if (i == 4 || i == 10) {
            long j = jUptimeMillis - this.P0;
            if (j > 300) {
                if (!LJIJJ()) {
                    LJIJ();
                    LJJJIL();
                }
                LJJIII(1);
                LJJII(0);
                this.y1 = false;
                this.L0 = 0.0f;
                invalidate();
            } else {
                this.L0 *= 1 - ((j * 1.0f) / 300);
            }
        }
        if (this.q == 3) {
            int i2 = this.f12638t;
            if (i2 == 0) {
                if (jUptimeMillis - this.C1 > this.Q && !this.y1) {
                    LJJII(2);
                }
            } else if (i2 == 2 && jUptimeMillis - this.V0 > 200) {
                LJJII(1);
                InterfaceC2384731IGu interfaceC2384731IGu = this.R;
                if (interfaceC2384731IGu != null) {
                    interfaceC2384731IGu.LIZ(2);
                }
            }
        }
        LJJIIJ(canvas);
        canvas.restore();
        if (jUptimeMillis - this.C1 > this.Q && this.f12638t != 2 && (getCurrentVolumeKeyAction() & 4) <= 0 && this.q != 3) {
            int i3 = this.q;
            if (i3 != 1 && i3 != 8) {
                invalidate();
                return;
            }
            return;
        }
        if (this.q == 1) {
            return;
        }
        invalidate();
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [X.1IGv, java.lang.Runnable] */
    public final void LJJJJIZL(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 0 && actionMasked != 1 && actionMasked != 3) {
            int pointerCount = motionEvent.getPointerCount();
            long jUptimeMillis = SystemClock.uptimeMillis();
            int actionIndex = motionEvent.getActionIndex();
            if (actionMasked == 6) {
                if (pointerCount == 2) {
                    if (this.V2) {
                        LJJIL();
                        return;
                    }
                    float x = motionEvent.getX(actionIndex) - this.o3;
                    float y = motionEvent.getY(actionIndex) - this.C3;
                    if ((x * x) + (y * y) > this.H3) {
                        LJJIL();
                        return;
                    }
                    if (jUptimeMillis - this.C2 < 200) {
                        float x2 = motionEvent.getX(actionIndex) - this.P2;
                        float y2 = motionEvent.getY(actionIndex) - this.T2;
                        if (this.G2 && jUptimeMillis - this.H2 < this.G3 && (x2 * x2) + (y2 * y2) < this.H3) {
                            LJJIL();
                            if (this.V3) {
                                TimonTransmit.android_view_View_removeCallbacks(this, this.b4);
                                this.V3 = false;
                            }
                            C1FYZ c1fyz = this.l4;
                            if (c1fyz == null) {
                                return;
                            }
                            Intrinsics.checkNotNull(c1fyz);
                            c1fyz.onDoubleClick(motionEvent);
                            return;
                        }
                        this.G2 = true;
                        this.H2 = jUptimeMillis;
                        this.P2 = motionEvent.getX(actionIndex);
                        this.T2 = motionEvent.getY(actionIndex);
                        int actionIndex2 = motionEvent.getActionIndex();
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(this, new int[2]);
                        float x3 = r1[0] + motionEvent.getX(actionIndex2);
                        float y3 = r1[1] + motionEvent.getY(actionIndex2);
                        Iterator<? extends C1IH2> it = this.P3.iterator();
                        while (it.hasNext()) {
                            if (it.next().LIZJ(x3, y3)) {
                                LJJIL();
                                return;
                            }
                        }
                        final MotionEvent motionEventObtain = MotionEvent.obtain(System.currentTimeMillis(), System.currentTimeMillis(), 1, x3, y3, 0);
                        Intrinsics.checkNotNull(motionEventObtain);
                        ?? r2 = new Runnable(this, motionEventObtain) { // from class: X.1IGv
                            public CallbackRunnable _d_p;
                            public final MotionEvent a;
                            public final /* synthetic */ AllInOneRecordLayout b;

                            @Override // java.lang.Runnable
                            public final void run() {
                                AllInOneRecordLayout allInOneRecordLayout = this.b;
                                allInOneRecordLayout.V3 = false;
                                C1FYZ c1fyz2 = allInOneRecordLayout.l4;
                                if (c1fyz2 != null && c1fyz2.onSingleTapConfirmed(this.a)) {
                                    this.b.LJJIL();
                                }
                            }

                            {
                                Intrinsics.checkNotNullParameter(motionEventObtain, "event");
                                this.b = this;
                                this.a = motionEventObtain;
                            }
                        };
                        this.b4 = r2;
                        TimonTransmit.android_view_View_postDelayed(this, r2, this.G3);
                        this.V3 = true;
                        return;
                    }
                    LJJIL();
                    return;
                }
                return;
            }
            if (actionMasked != 5) {
                return;
            }
            if (pointerCount > 2) {
                this.V2 = true;
                return;
            }
            this.o3 = motionEvent.getX(actionIndex);
            this.C3 = motionEvent.getY(actionIndex);
            this.C2 = jUptimeMillis;
            return;
        }
        LJJIL();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        int i = (int) this.I;
        this.B = i;
        this.A = i;
        this.z = (int) this.H;
        canvas.drawBitmap(getShadowBitmap(), (Rect) null, getShadowPosition(), (Paint) null);
        if (!LJII()) {
            int i2 = this.q;
            if (i2 == 11) {
                if (RecordLivePhotoShootButtonStyleB.LIZ()) {
                    LJJIJIIJI(canvas, true);
                    return;
                }
                if (RecordLivePhotoShootButtonStyleA.LIZ()) {
                    LJJIJIIJI(canvas, false);
                    return;
                }
                if (this.v == null || this.u == null) {
                    return;
                }
                long jUptimeMillis = SystemClock.uptimeMillis();
                float f = this.V;
                float f2 = 2;
                float f3 = ((int) (0.98f * f)) - ((int) (this.G / f2));
                float f4 = (int) (f * 0.8f);
                float f5 = ((int) (0.6f * f4)) / 2.0f;
                float measuredWidth = getMeasuredWidth() / 2.0f;
                float measuredHeight = getMeasuredHeight() / 2.0f;
                float f6 = this.G;
                if (this.x4 && LJJIJL()) {
                    f4 = this.f12636J * 0.8f;
                }
                if (this.w == null || this.x == null || this.y == null) {
                    Paint paint = new Paint();
                    paint.setAntiAlias(true);
                    paint.setDither(true);
                    paint.setStyle(Paint.Style.STROKE);
                    paint.setStrokeCap(Paint.Cap.ROUND);
                    paint.setStrokeWidth(this.G);
                    this.w = paint;
                    this.x = new SweepGradient(measuredWidth, measuredHeight, this.N, (float[]) null);
                    this.y = new Matrix();
                }
                float f7 = ((jUptimeMillis - this.P0) % 1000) / 1000.0f;
                Matrix matrix = this.y;
                Intrinsics.checkNotNull(matrix);
                float f8 = 360;
                float f9 = f7 * f8;
                matrix.setRotate(f9, measuredWidth, measuredHeight);
                SweepGradient sweepGradient = this.x;
                Intrinsics.checkNotNull(sweepGradient);
                sweepGradient.setLocalMatrix(this.y);
                Paint paint2 = this.w;
                Intrinsics.checkNotNull(paint2);
                paint2.setShader(this.x);
                Paint paint3 = this.v;
                Intrinsics.checkNotNull(paint3);
                paint3.setStrokeWidth(f6);
                Paint paint4 = this.v;
                Intrinsics.checkNotNull(paint4);
                paint4.setPathEffect(null);
                Paint paint5 = this.v;
                Intrinsics.checkNotNull(paint5);
                canvas.drawCircle(measuredWidth, measuredHeight, f3, paint5);
                Paint paint6 = this.u;
                Intrinsics.checkNotNull(paint6);
                paint6.setStrokeWidth(f4);
                Paint paint7 = this.u;
                Intrinsics.checkNotNull(paint7);
                canvas.drawCircle(measuredWidth, measuredHeight, f4 / f2, paint7);
                Paint paint8 = this.w;
                Intrinsics.checkNotNull(paint8);
                canvas.drawArc(measuredWidth - f5, measuredHeight - f5, measuredWidth + f5, measuredHeight + f5, (f9 + 15) % f8, 330.0f, false, paint8);
                if (1 != this.r) {
                    this.r = 1;
                }
                invalidate();
                return;
            }
            if (i2 == 5) {
                if (!RecordLivePhotoShootButtonStyleB.LIZ()) {
                    Paint paint9 = this.u;
                    Intrinsics.checkNotNull(paint9);
                    paint9.setColor(LJJ(this.P0));
                    Paint paint10 = this.v;
                    Intrinsics.checkNotNull(paint10);
                    paint10.setColor(LJJIFFI(this.P0));
                }
                LJJIIZI(canvas, 1);
                return;
            }
            if (i2 == 12) {
                Paint paint11 = this.u;
                Intrinsics.checkNotNull(paint11);
                paint11.setColor(LJJ(this.P0));
                Paint paint12 = this.v;
                Intrinsics.checkNotNull(paint12);
                paint12.setColor(LJJIFFI(this.P0));
                LJJIJ(canvas);
                return;
            }
            if (i2 == 6) {
                Paint paint13 = this.u;
                Intrinsics.checkNotNull(paint13);
                paint13.setColor(LJJ(this.P0));
                Paint paint14 = this.v;
                Intrinsics.checkNotNull(paint14);
                paint14.setColor(LJJIFFI(this.P0));
                LJJIIZI(canvas, 3);
                return;
            }
            int i3 = this.r;
            if (i3 != 1) {
                if (i3 != 3) {
                    if (i3 != 5) {
                        long jUptimeMillis2 = SystemClock.uptimeMillis();
                        int i4 = this.A;
                        int i5 = (i4 + ((int) (i4 * 0.85f))) / 2;
                        Paint paint15 = this.v;
                        Intrinsics.checkNotNull(paint15);
                        paint15.setStrokeWidth(i4 - r0);
                        Paint paint16 = this.v;
                        Intrinsics.checkNotNull(paint16);
                        paint16.setPathEffect(getDashPathEffect());
                        Paint paint17 = this.v;
                        Intrinsics.checkNotNull(paint17);
                        canvas.drawCircle(getMeasuredWidth() / 2, getMeasuredHeight() / 2, i5, paint17);
                        int iLJJI = LJJI(this.P0);
                        int measuredWidth2 = getMeasuredWidth() / 2;
                        int measuredHeight2 = getMeasuredHeight() / 2;
                        SystemClock.uptimeMillis();
                        int i6 = (int) (this.B * 0.8f);
                        Paint paint18 = this.u;
                        Intrinsics.checkNotNull(paint18);
                        paint18.setStyle(Paint.Style.FILL);
                        RectF rectF = this.p1;
                        rectF.left = measuredWidth2 - i6;
                        rectF.top = measuredHeight2 - i6;
                        rectF.right = measuredWidth2 + i6;
                        rectF.bottom = measuredHeight2 + i6;
                        float f10 = iLJJI;
                        Paint paint19 = this.u;
                        Intrinsics.checkNotNull(paint19);
                        canvas.drawRoundRect(rectF, f10, f10, paint19);
                        Paint paint20 = this.u;
                        Intrinsics.checkNotNull(paint20);
                        paint20.setStyle(Paint.Style.STROKE);
                        Paint paint21 = this.v;
                        Intrinsics.checkNotNull(paint21);
                        paint21.setColor(this.s4);
                        if (this.q == 3) {
                            int i7 = this.A;
                            int i8 = (i7 + ((int) (i7 * 0.85f))) / 2;
                            float measuredWidth3 = (getMeasuredWidth() / 2) - i8;
                            float measuredHeight3 = (getMeasuredHeight() / 2) - i8;
                            float measuredWidth4 = (getMeasuredWidth() / 2) + i8;
                            float measuredHeight4 = (getMeasuredHeight() / 2) + i8;
                            float f11 = ((jUptimeMillis2 - this.P0) * 360) / 1000;
                            Paint paint22 = this.v;
                            Intrinsics.checkNotNull(paint22);
                            canvas.drawArc(measuredWidth3, measuredHeight3, measuredWidth4, measuredHeight4, -90.0f, f11, false, paint22);
                        }
                        Paint paint23 = this.v;
                        Intrinsics.checkNotNull(paint23);
                        paint23.setColor(this.v4);
                        Paint paint24 = this.v;
                        Intrinsics.checkNotNull(paint24);
                        paint24.setPathEffect(getDashPathEffect());
                        if (this.q == 1) {
                            return;
                        }
                        if (jUptimeMillis2 - this.P0 > 1000) {
                            LJJIII(1);
                            invalidate();
                        }
                        if (this.q == 1) {
                            return;
                        }
                        invalidate();
                        return;
                    }
                    LJJIJ(canvas);
                    return;
                }
                LJJIIJZLJL(canvas);
                return;
            }
            long jUptimeMillis3 = SystemClock.uptimeMillis();
            int i9 = this.q;
            if (i9 == 2 || i9 == 9) {
                LJJIJIIJIL();
                LJJJI();
            }
            if (this.q == 2 && jUptimeMillis3 - this.P0 > 300) {
                LJJIII(3);
            }
            if (this.q == 7 && jUptimeMillis3 - this.P0 > 300) {
                LJJIII(8);
                invalidate();
            }
            if (this.q == 9 && jUptimeMillis3 - this.P0 > 300) {
                LJJIII(3);
                invalidate();
            }
            int i10 = this.q;
            if ((i10 == 4 || i10 == 10) && jUptimeMillis3 - this.P0 > 300) {
                LJIJ();
                LJJJIL();
                LJJIII(1);
                invalidate();
            }
            if (!getNeedDrawCircle() && this.x4) {
                Paint paint25 = this.u;
                if (paint25 != null) {
                    paint25.setStyle(Paint.Style.STROKE);
                }
            } else {
                this.y1 = true;
                LJJIIJ(canvas);
            }
            if (this.q == 1) {
                return;
            }
            invalidate();
            return;
        }
        int i11 = this.q;
        if (i11 == 5 || i11 == 6) {
            LJJIII(1);
        }
        LJJIIJZLJL(canvas);
        int i12 = this.q;
        if (i12 == 2) {
            if (!this.M) {
                InterfaceC2384731IGu interfaceC2384731IGu = this.R;
                if (interfaceC2384731IGu != null) {
                    interfaceC2384731IGu.LIZIZ();
                }
                this.M = true;
                return;
            }
            return;
        }
        if (i12 != 1) {
            return;
        }
        this.M = false;
    }

    /* JADX WARN: Removed duplicated region for block: B:114:0x02a7  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x02e0  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0118 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0198  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01ce  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01d3  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0224  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIIJ(android.graphics.Canvas r26) {
        /*
            Method dump skipped, instructions count: 1122
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.widget.AllInOneRecordLayout.LJJIIJ(android.graphics.Canvas):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x01d3  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0278  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x0352  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x041c  */
    /* JADX WARN: Removed duplicated region for block: B:281:0x0447  */
    /* JADX WARN: Removed duplicated region for block: B:285:0x0454  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0150  */
    @Override // X.AbstractC706800RhD, X.C0R00, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouchEvent(android.view.MotionEvent r13) {
        /*
            Method dump skipped, instructions count: 1589
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.widget.AllInOneRecordLayout.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // X.C0R00
    public final void LJIILLIIL(int i, boolean z) {
        LJJJ(i, z, true);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        if (mode != 1073741824) {
            size = this.g1;
        }
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, 1073741824);
        int mode2 = View.MeasureSpec.getMode(i2);
        int size2 = View.MeasureSpec.getSize(i2);
        if (mode2 != 1073741824) {
            size2 = this.g1;
        }
        super.onMeasure(iMakeMeasureSpec, View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v12, types: [com.bytedance.timon.douyin.uitracker.model.OnClickListenerDelegate] */
    /* JADX WARN: Type inference failed for: r0v15, types: [X.0E4J] */
    public static void LJIL(AbstractC706800RhD abstractC706800RhD, AllInOneRecordLayout$modeOnClickListener$1 allInOneRecordLayout$modeOnClickListener$1) {
        if (!PreinstallUtils.LIZIZ(ApplicationHolder.getApplication()) && C1261570ipE.LIZIZ()) {
            allInOneRecordLayout$modeOnClickListener$1 = new C0E4J(abstractC706800RhD, allInOneRecordLayout$modeOnClickListener$1);
        }
        IUITrackerService iUITrackerServiceLIZ = UITrackerServiceImpl.LIZ();
        if (!PreinstallUtils.LIZIZ(ApplicationHolder.getApplication()) && (iUITrackerServiceLIZ.enableClickHook() || ViewClickLancet.isUserMonkeyFunc(iUITrackerServiceLIZ))) {
            allInOneRecordLayout$modeOnClickListener$1 = new OnClickListenerDelegate(abstractC706800RhD, allInOneRecordLayout$modeOnClickListener$1);
        }
        View.OnClickListener viewOnClickListenerC823720WCx = new ViewOnClickListenerC823720WCx(allInOneRecordLayout$modeOnClickListener$1);
        if (!PreinstallUtils.LIZIZ(ApplicationHolder.getApplication()) && LocalTest.get().isAdSnapShotInited()) {
            viewOnClickListenerC823720WCx = new AdViewOnClickDelegate(viewOnClickListenerC823720WCx);
        }
        if (C1254720ieB.LIZIZ) {
            viewOnClickListenerC823720WCx = new ViewOnClickListenerC303160Bnj(viewOnClickListenerC823720WCx);
        }
        super.setOnClickListener(viewOnClickListenerC823720WCx);
    }

    public final void LJJIJIIJI(Canvas canvas, boolean z) {
        float measuredWidth = getMeasuredWidth() / 2.0f;
        float measuredHeight = getMeasuredHeight() / 2.0f;
        C1758600vkt filledCircleProperty = this.f12637O.LJIIJ().getFilledCircleProperty();
        int i = filledCircleProperty.LIZ;
        this.f12637O.LJ(canvas, measuredWidth, measuredHeight, filledCircleProperty.LIZJ, filledCircleProperty.LIZIZ, i);
        if (z) {
            LiveAnimation liveAnimation = this.f12637O;
            float f = liveAnimation.LJIIJJI.LJ * 360.0f;
            C1758600vkt circlePointsProperty = liveAnimation.LJIIJ().getCirclePointsProperty();
            int i2 = circlePointsProperty.LIZ;
            this.f12637O.LIZLLL(measuredWidth, measuredHeight, f, circlePointsProperty.LIZJ, circlePointsProperty.LIZIZ, i2, canvas);
        }
        LiveAnimation liveAnimation2 = this.f12637O;
        float f2 = liveAnimation2.LJIIJJI.LIZLLL * 360.0f;
        C1758600vkt innerProgressRing = liveAnimation2.LJIIJ().getInnerProgressRing();
        int i3 = innerProgressRing.LIZ;
        this.f12637O.LJI(measuredWidth, measuredHeight, f2, innerProgressRing.LIZJ, innerProgressRing.LIZIZ, i3, canvas);
        C1758600vkt innerProgressBgRing = this.f12637O.LJIIJ().getInnerProgressBgRing();
        int i4 = innerProgressBgRing.LIZ;
        this.f12637O.LJFF(canvas, measuredWidth, measuredHeight, innerProgressBgRing.LIZJ, innerProgressBgRing.LIZIZ, i4);
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (this.l4 == null || event.getPointerCount() < 2) {
            return false;
        }
        int action = event.getAction() & 255;
        if (action != 2) {
            if (action != 5) {
                if (action == 6) {
                    C1FYZ c1fyz = this.l4;
                    Intrinsics.checkNotNull(c1fyz);
                    c1fyz.onMultiPointerUp(event, this.H1);
                }
                return false;
            }
            C1FYZ c1fyz2 = this.l4;
            Intrinsics.checkNotNull(c1fyz2);
            c1fyz2.onMultiPointerDown(event, this.H1);
            C1FYZ c1fyz3 = this.l4;
            Intrinsics.checkNotNull(c1fyz3);
            c1fyz3.onMultiPointerSingleTapDown(event, this.H1);
            return false;
        }
        C1FYZ c1fyz4 = this.l4;
        Intrinsics.checkNotNull(c1fyz4);
        c1fyz4.onMultiPointerMove(event, this.H1);
        return false;
    }

    public final void LJJIIZI(Canvas canvas, int i) {
        if (this.v != null && this.u != null) {
            long jUptimeMillis = SystemClock.uptimeMillis();
            float measuredWidth = getMeasuredWidth() / 2.0f;
            float measuredHeight = getMeasuredHeight() / 2.0f;
            float f = this.V;
            float f2 = this.G;
            float f3 = 2;
            float f4 = ((int) (0.98f * f)) - ((int) (f2 / f3));
            float f5 = (int) (f * 0.8f);
            if (this.x4 && LJJIJL()) {
                f5 = this.f12636J * 0.8f;
            }
            Paint paint = this.v;
            Intrinsics.checkNotNull(paint);
            paint.setStrokeWidth(f2);
            Paint paint2 = this.v;
            Intrinsics.checkNotNull(paint2);
            paint2.setPathEffect(null);
            if (this.s == 5) {
                Paint paint3 = this.v;
                Intrinsics.checkNotNull(paint3);
                LiveAnimation liveAnimation = this.f12637O;
                LJJIIZ(canvas, measuredWidth, measuredHeight, liveAnimation.LJIIIIZZ, liveAnimation.LJIIIZ, paint3);
            } else {
                Paint paint4 = this.v;
                Intrinsics.checkNotNull(paint4);
                canvas.drawCircle(measuredWidth, measuredHeight, f4, paint4);
            }
            Paint paint5 = this.u;
            Intrinsics.checkNotNull(paint5);
            paint5.setStrokeWidth(f5);
            Paint paint6 = this.u;
            Intrinsics.checkNotNull(paint6);
            canvas.drawCircle(measuredWidth, measuredHeight, f5 / f3, paint6);
            if (jUptimeMillis - this.P0 > 300) {
                int i2 = 1;
                LJJIII(1);
                if (i == 3) {
                    i2 = 3;
                }
                this.r = i2;
            }
            invalidate();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v42, types: [com.ss.android.ugc.aweme.shortvideo.widget.AllInOneRecordLayout$modeOnClickListener$1] */
    public AllInOneRecordLayout(Context context, AttributeSet attributeSet) {
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.r = 3;
        this.s = -1;
        this.C = new ArgbEvaluator();
        this.G = UIUtils.dip2Px(getContext(), 4.0f);
        this.H = UIUtils.dip2Px(getContext(), 60.0f);
        float fDip2Px = UIUtils.dip2Px(getContext(), 40.0f);
        this.I = fDip2Px;
        this.f12636J = fDip2Px;
        this.N = new int[]{6118749, -10658467};
        this.f12637O = new LiveAnimation();
        this.Q = 350;
        this.b1 = -1;
        this.g1 = (int) UIUtils.dip2Px(getContext(), 100.0f);
        this.p1 = new RectF();
        this.H1 = new int[]{0, 0};
        Paint paint = new Paint();
        this.g2 = paint;
        Paint paint2 = new Paint();
        this.p2 = paint2;
        Paint paint3 = new Paint();
        this.u2 = paint3;
        Paint paint4 = new Paint();
        this.v2 = paint4;
        this.x2 = R.drawable.__res_0x7f0806f5;
        this.y2 = true;
        this.G3 = ViewConfiguration.getDoubleTapTimeout();
        float scaledDoubleTapSlop = ViewConfiguration.get(getContext()).getScaledDoubleTapSlop();
        this.H3 = scaledDoubleTapSlop * scaledDoubleTapSlop;
        this.P3 = new ArrayList();
        this.q4 = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 544));
        this.r4 = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 545));
        this.y4 = true;
        paint.setStyle(Paint.Style.FILL);
        paint.setAntiAlias(true);
        paint4.setStyle(Paint.Style.FILL);
        paint4.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.ConstTextInverse));
        paint4.setAntiAlias(true);
        paint3.setStyle(Paint.Style.FILL);
        paint.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f061692));
        if (this.y2) {
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f061692);
        } else {
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f0601c5);
        }
        paint3.setColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
        paint3.setAntiAlias(true);
        paint2.setAntiAlias(true);
        this.z4 = new AllInOneRecordLayout$startRecordRunnable$1(this);
        this.A4 = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 546));
        this.B4 = new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.shortvideo.widget.AllInOneRecordLayout$modeOnClickListener$1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, AllInOneRecordLayout$modeOnClickListener$1.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(AllInOneRecordLayout$modeOnClickListener$1 allInOneRecordLayout$modeOnClickListener$1, View view) {
                InterfaceC2384731IGu interfaceC2384731IGu;
                InterfaceC2384731IGu interfaceC2384731IGu2;
                InterfaceC2384731IGu interfaceC2384731IGu3;
                String simpleName;
                InterfaceC2384731IGu interfaceC2384731IGu4;
                AllInOneRecordLayout allInOneRecordLayout = allInOneRecordLayout$modeOnClickListener$1.a;
                int i = allInOneRecordLayout.q;
                if (i != 1 && i != 8 && i != 12) {
                    if ((i == 3 || i == 2 || i == 9) && allInOneRecordLayout.y4) {
                        allInOneRecordLayout.LJJIII(7);
                        CameraShootSource cameraShootSource = allInOneRecordLayout$modeOnClickListener$1.a.b2;
                        if ((cameraShootSource == null || !cameraShootSource.LJI()) && (interfaceC2384731IGu4 = allInOneRecordLayout$modeOnClickListener$1.a.R) != null) {
                            interfaceC2384731IGu4.LJ();
                        }
                        AllInOneRecordLayout allInOneRecordLayout2 = allInOneRecordLayout$modeOnClickListener$1.a;
                        Activity activity = allInOneRecordLayout2.P1;
                        if (activity != null) {
                            Intrinsics.checkNotNull(activity);
                            C1473905j4.LIZ(allInOneRecordLayout2, activity.getString(R.string.__res_0x7f11011d));
                        }
                    }
                } else {
                    CameraShootSource cameraShootSource2 = allInOneRecordLayout.b2;
                    if ((cameraShootSource2 == null || !cameraShootSource2.LIZIZ() || !((C0R1G) cameraShootSource2.LIZJ.getValue()).LJII(0)) && ((interfaceC2384731IGu = allInOneRecordLayout$modeOnClickListener$1.a.R) == null || !interfaceC2384731IGu.LJII(0))) {
                        AllInOneRecordLayout allInOneRecordLayout3 = allInOneRecordLayout$modeOnClickListener$1.a;
                        if (allInOneRecordLayout3.x4) {
                            if (!CreativePermissionManager.LJ(31, allInOneRecordLayout3.getContext())) {
                                Activity activity2 = allInOneRecordLayout$modeOnClickListener$1.a.P1;
                                Intrinsics.checkNotNull(activity2);
                                C1DSH.LIZ(activity2, AFLambdaS350S0000000_52.get$arr$(395), AFLambdaS350S0000000_52.get$arr$(396));
                            } else {
                                CameraShootSource cameraShootSource3 = allInOneRecordLayout$modeOnClickListener$1.a.b2;
                                if ((cameraShootSource3 == null || !cameraShootSource3.LJI()) && (interfaceC2384731IGu3 = allInOneRecordLayout$modeOnClickListener$1.a.R) != null) {
                                    interfaceC2384731IGu3.shotScreen();
                                }
                                AllInOneRecordLayout allInOneRecordLayout4 = allInOneRecordLayout$modeOnClickListener$1.a;
                                allInOneRecordLayout4.K = true;
                                if (!allInOneRecordLayout4.k) {
                                    if (!allInOneRecordLayout4.LJJIJL()) {
                                        ViewPropertyAnimator duration = allInOneRecordLayout$modeOnClickListener$1.a.animate().scaleX(1.2f).scaleY(1.2f).setDuration(100L);
                                        final AllInOneRecordLayout allInOneRecordLayout5 = allInOneRecordLayout$modeOnClickListener$1.a;
                                        duration.withEndAction(new Runnable() { // from class: X.07xk
                                            public CallbackRunnable _d_p;

                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                allInOneRecordLayout5.animate().scaleX(1.0f).scaleY(1.0f).setDuration(100L).start();
                                            }
                                        }).start();
                                    } else {
                                        allInOneRecordLayout$modeOnClickListener$1.a.LJJJJI();
                                    }
                                }
                            }
                        } else if (!CreativePermissionManager.LJIILIIL(31, allInOneRecordLayout3.getContext())) {
                            Activity activity3 = allInOneRecordLayout$modeOnClickListener$1.a.P1;
                            Intrinsics.checkNotNull(activity3);
                            C1DSH.LIZ(activity3, AFLambdaS350S0000000_52.get$arr$(397), AFLambdaS350S0000000_52.get$arr$(398));
                        } else {
                            CameraShootSource cameraShootSource4 = allInOneRecordLayout$modeOnClickListener$1.a.b2;
                            if ((cameraShootSource4 == null || !cameraShootSource4.LJI()) && (interfaceC2384731IGu2 = allInOneRecordLayout$modeOnClickListener$1.a.R) != null) {
                                interfaceC2384731IGu2.onRecordStart();
                            }
                            AllInOneRecordLayout allInOneRecordLayout6 = allInOneRecordLayout$modeOnClickListener$1.a;
                            if (!allInOneRecordLayout6.k) {
                                int i2 = allInOneRecordLayout6.q;
                                if (i2 == 1) {
                                    allInOneRecordLayout6.y1 = true;
                                    allInOneRecordLayout6.LJJIII(2);
                                } else if (i2 == 8) {
                                    allInOneRecordLayout6.y1 = true;
                                    allInOneRecordLayout6.LJJIII(9);
                                }
                                allInOneRecordLayout$modeOnClickListener$1.a.invalidate();
                            }
                            AllInOneRecordLayout allInOneRecordLayout7 = allInOneRecordLayout$modeOnClickListener$1.a;
                            Activity activity4 = allInOneRecordLayout7.P1;
                            if (activity4 != null) {
                                Intrinsics.checkNotNull(activity4);
                                C1473905j4.LIZ(allInOneRecordLayout7, activity4.getString(R.string.__res_0x7f11012e));
                            }
                        }
                    }
                }
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(allInOneRecordLayout$modeOnClickListener$1.toString());
                        sb.append(',');
                        if (view == null) {
                            simpleName = null;
                        } else {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.w.AllInOneRecordLayout$modeOnClickListener$1", "com_ss_android_ugc_aweme_shortvideo_widget_AllInOneRecordLayout$modeOnClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        };
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f040318, R.attr.__res_0x7f040319, R.attr.__res_0x7f040d14});
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, -2);
        int dimensionPixelSize2 = typedArrayObtainStyledAttributes.getDimensionPixelSize(1, -2);
        int dimensionPixelSize3 = typedArrayObtainStyledAttributes.getDimensionPixelSize(2, -2);
        typedArrayObtainStyledAttributes.recycle();
        if (dimensionPixelSize2 > 0 && dimensionPixelSize3 > 0) {
            this.I = dimensionPixelSize2 * 1.0f;
            this.H = dimensionPixelSize * 1.0f;
            this.G = dimensionPixelSize3 * 1.0f;
        }
        this.z = (int) UIUtils.dip2Px(context, 55.0f);
        this.A = (int) UIUtils.dip2Px(context, 40.0f);
        this.B = (int) UIUtils.dip2Px(context, 40.0f);
        if (C687240Qql.LIZ() && StudioCreateCameraSpecificationsRecordBigText.LIZ()) {
            this.U = (int) UIUtils.dip2Px(context, 63.25f);
            int iDip2Px = (int) UIUtils.dip2Px(context, 46.0f);
            this.V = iDip2Px;
            this.f12636J = iDip2Px;
            this.W = (int) UIUtils.dip2Px(context, 46.0f);
            this.G = (int) UIUtils.dip2Px(context, 4.6f);
        } else {
            this.U = (int) UIUtils.dip2Px(context, 55.0f);
            this.V = (int) UIUtils.dip2Px(context, 40.0f);
            this.W = (int) UIUtils.dip2Px(context, 40.0f);
        }
        this.q = 1;
        Paint paint5 = new Paint();
        this.u = paint5;
        Intrinsics.checkNotNull(paint5);
        paint5.setStyle(Paint.Style.STROKE);
        Paint paint6 = this.u;
        Intrinsics.checkNotNull(paint6);
        paint6.setAntiAlias(true);
        Paint paint7 = new Paint();
        this.v = paint7;
        Intrinsics.checkNotNull(paint7);
        paint7.setStyle(Paint.Style.STROKE);
        Paint paint8 = this.v;
        Intrinsics.checkNotNull(paint8);
        paint8.setAntiAlias(true);
        this.u4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f061692);
        this.v4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.white);
        this.s4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.white);
        this.t4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.white);
        LJJJIL();
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(this, this);
        setEnabled(false);
    }

    public final void LJJJ(int i, boolean z, boolean z2) {
        ImageView imageView;
        FrameLayout frameLayout;
        long j;
        C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setMode ");
        sb.append(this.r);
        sb.append("-->");
        sb.append(i);
        C1G59.LIZLLL(c1339120kqJ, "syz", StringBuilderCache.release(sb));
        this.L1 = this.x4;
        this.s = this.r;
        this.r = i;
        LJJJJJ();
        this.x4 = z;
        this.y4 = z2;
        if (!this.x1) {
            LJIL(this, this.B4);
            this.x1 = !this.x1;
            if (i == 1) {
                LJIIZILJ();
            } else if (i == 3) {
                LJJJIL();
            } else if (LJIJJ()) {
                LJIIZILJ();
            }
            invalidate();
        } else if (this.r != this.s) {
            ImageView imageView2 = this.E;
            if (imageView2 != null) {
                imageView2.setVisibility(8);
            }
            if ((LJII() || LJI()) && (imageView = this.E) != null) {
                imageView.setImageResource(this.x2);
            }
            LJIJ();
            if (LJII() && (frameLayout = this.F) != null) {
                frameLayout.setBackgroundColor(0);
            }
            if (i == 1) {
                LJIIZILJ();
                LJIL(this, this.B4);
                LJJJJ(false);
                LJJIII(5);
            } else if (i == 5) {
                LJIIZILJ();
                LJIL(this, this.B4);
                if (this.s != 4) {
                    LJJJJ(true);
                }
                LJJIII(12);
            } else if (i == 3) {
                LJJJIL();
                LJIL(this, this.B4);
                LJJJJ(false);
                LJJIII(6);
            } else if (i == 4) {
                LJIIZILJ();
                LJIL(this, this.B4);
                if (RecordLivePhotoShootButtonStyleB.LIZ() || RecordLivePhotoShootButtonStyleA.LIZ()) {
                    this.f12637O.LJIIJJI(new ALambdaS883S0100000_52(this, 187), this.P, AFLambdaS350S0000000_52.get$arr$(403));
                }
                LJJIII(11);
            } else if (LJIJJ()) {
                LJIIZILJ();
                LJIL(this, this.B4);
                LJJIII(5);
            }
            invalidate();
        }
        this.K = false;
        int i2 = this.r;
        if (i2 == 1000) {
            Function0<Boolean> function0 = this.i;
            if (function0 != null && function0.invoke().booleanValue()) {
                j = 350;
            } else {
                j = 150;
            }
            this.S = j;
        } else if (i2 == 1001) {
            this.S = 0L;
        }
        this.y1 = false;
        if (LJII() && !LJIJJ()) {
            LJJJIL();
            LJJJJ(false);
            LJJIII(6);
            invalidate();
        } else if (LJIJJ()) {
            LJIIZILJ();
            LJJJJ(false);
            LJJIII(5);
            invalidate();
        }
        if ((!LJII() || LJIJJ()) && !LJI()) {
            LJJIJIIJIL();
        } else {
            LJIJ();
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        getShadowPosition().set(0, 0, i, i2);
    }

    public final void LJJIIZ(Canvas canvas, float f, float f2, AnimState$ChildProperty animState$ChildProperty, AnimState$ChildProperty animState$ChildProperty2, Paint borderPaint) {
        C2301661EwL c2301661EwL = this.f12637O.LJIIJ;
        float f3 = c2301661EwL.LIZ;
        float f4 = c2301661EwL.LIZIZ;
        float f5 = c2301661EwL.LIZJ;
        float f6 = animState$ChildProperty2.getBorderProperty().LIZJ + ((animState$ChildProperty.getBorderProperty().LIZJ - animState$ChildProperty2.getBorderProperty().LIZJ) * f3);
        LiveAnimation liveAnimation = this.f12637O;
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
        if (animState$ChildProperty != this.f12637O.LJIIIZ) {
            f10 = 0.0f;
        }
        C1758600vkt circlePointsProperty = animState$ChildProperty2.getCirclePointsProperty();
        int i = circlePointsProperty.LIZ;
        float f11 = circlePointsProperty.LIZIZ;
        this.f12637O.LIZLLL(f, f2, f10, circlePointsProperty.LIZJ + f8, f11 + f9, i, canvas);
    }
}
