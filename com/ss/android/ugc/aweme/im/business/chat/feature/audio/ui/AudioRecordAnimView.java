package com.ss.android.ugc.aweme.im.business.chat.feature.audio.ui;

import X.C0XNL;
import X.C1245740iPh;
import X.C1740710vI2;
import X.C1848800y6N;
import X.C1866710yZG;
import X.C1E5D;
import Y.AUListenerS231S0100000_49;
import Y.AUListenerS8S0102000_49;
import android.animation.Animator;
import android.animation.ArgbEvaluator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.LinearInterpolator;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.feature.audio.ui.AudioRecordAnimView;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.zoom.ZoomUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.AFLambdaS333S0000000_35;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;
import kotlin.jvm.internal.AFLambdaS347S0000000_49;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import t.TimonTransmit;

/* loaded from: classes46.dex */
public final class AudioRecordAnimView extends View {
    public static final Context P4;
    public static final float Q4;
    public static final float R4;
    public static final int S4;
    public static final int T4;
    public static final int U4;
    public static final int V4;
    public static final float W4;
    public static final float X4;
    public static final float Y4;
    public int A;
    public ValueAnimator A4;
    public int B;
    public ValueAnimator B4;
    public int C;
    public float C1;
    public float C2;
    public final float C3;
    public boolean C4;
    public int D;
    public boolean D4;
    public int E;
    public boolean E4;
    public int F;
    public boolean F4;
    public int G;
    public int G2;
    public final float G3;
    public float G4;
    public int H;
    public float H0;
    public float H1;
    public float H2;
    public final float H3;
    public final float H4;
    public int I;
    public final float I4;

    /* renamed from: J, reason: collision with root package name */
    public int f10444J;
    public float J4;
    public int K;
    public final float K4;
    public int L;
    public float L0;
    public float L1;
    public final float L4;
    public int M;
    public final Lazy M4;
    public int N;
    public final Lazy N4;

    /* renamed from: O, reason: collision with root package name */
    public int f10445O;
    public boolean O4;
    public int P;
    public float P0;
    public float P1;
    public float P2;
    public final float P3;
    public String Q;
    public String R;
    public String S;
    public String T;
    public float T1;
    public float T2;
    public final String U;
    public final String V;
    public float V0;
    public float V1;
    public float V2;
    public final float V3;
    public float W;
    public final Lazy a;
    public boolean b;
    public float b1;
    public float b2;
    public final int b4;
    public boolean c;
    public boolean d;
    public boolean e;
    public boolean f;
    public boolean g;
    public float g1;
    public float g2;
    public float h;
    public final Lazy i;
    public final Lazy j;
    public final Lazy k;
    public boolean k4;
    public final Lazy l;
    public View l4;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f10446m;
    public C1E5D m4;
    public final Lazy n;
    public int n4;
    public final Lazy o;
    public float o3;
    public final List<Runnable> o4;
    public final Lazy p;
    public float p1;
    public float p2;
    public float p4;
    public final Lazy q;
    public Bitmap q4;
    public final Lazy r;
    public Bitmap r4;
    public int s;
    public Bitmap s4;

    /* renamed from: t, reason: collision with root package name */
    public int f10447t;
    public float t4;
    public final Lazy u;
    public float u1;
    public float u2;
    public float u4;
    public final List<Float> v;
    public float v1;
    public float v2;
    public Integer v4;
    public final List<Float> w;
    public boolean w4;
    public final Lazy x;
    public float x1;
    public float x2;
    public boolean x4;
    public int y;
    public float y1;
    public float y2;
    public final Lazy y4;
    public int z;
    public final Lazy z4;

    public final float getAudioBarHeight() {
        return this.o3;
    }

    public final float getBottomBarBottom() {
        return this.g1;
    }

    public final float getBottomBarTop() {
        return this.V0;
    }

    public final float getCircleASRConfirmRy() {
        return this.P1;
    }

    public final float getCircleASRRx() {
        return this.x1;
    }

    public final float getCircleASRSendRx() {
        return this.H1;
    }

    public final float getCircleCancelRx() {
        return this.y1;
    }

    public final float getCircleRadiusGray() {
        return this.T1;
    }

    public final float getCircleRadiusRed() {
        return this.V1;
    }

    public final float getCircleRy() {
        return this.L1;
    }

    public final float getCircleVoiceSendRx() {
        return this.C1;
    }

    public final boolean getHasOpenKeyboard() {
        return this.k4;
    }

    public final C1E5D getListener() {
        return this.m4;
    }

    public final float getPanelHeight() {
        return this.h;
    }

    public final float getUsableScreenHeight() {
        return this.x2;
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        LJIIIZ();
    }

    private final Paint getConfirmASRIconPaint() {
        return (Paint) this.q.getValue();
    }

    private final boolean getDisableAsr() {
        return ((Boolean) this.a.getValue()).booleanValue();
    }

    private final boolean getEnableASRViewMemoryOpt() {
        return ((Boolean) this.M4.getValue()).booleanValue();
    }

    private final Paint getFillColorPaint() {
        return (Paint) this.i.getValue();
    }

    private final PorterDuffXfermode getMXfermode() {
        return (PorterDuffXfermode) this.r.getValue();
    }

    private final Paint getStrokeRoundPaint() {
        return (Paint) this.k.getValue();
    }

    private final Paint getTextCancelPaint() {
        return (Paint) this.p.getValue();
    }

    private final Paint getTextGrayASRPaint() {
        return (Paint) this.f10446m.getValue();
    }

    private final Paint getTextGrayPaint() {
        return (Paint) this.l.getValue();
    }

    private final Paint getTextRedPaint() {
        return (Paint) this.n.getValue();
    }

    private final Paint getTextWhitePaint() {
        return (Paint) this.o.getValue();
    }

    private final List<Pair<Float, Integer>> getWhiteBarHeightList() {
        return (List) this.u.getValue();
    }

    private final Paint getWhiteBarPaint() {
        return (Paint) this.j.getValue();
    }

    public final int LJIILJJIL() {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f060ebf);
    }

    public final float getASRCircleBottomMargin() {
        return (this.x2 - this.L1) - this.g2;
    }

    public final ArgbEvaluator getArgbEvaluator() {
        return (ArgbEvaluator) this.x.getValue();
    }

    public final boolean getEnableContinuousRecordFix() {
        return ((Boolean) this.N4.getValue()).booleanValue();
    }

    public final LinearInterpolator getLinearInterpolator() {
        return (LinearInterpolator) this.z4.getValue();
    }

    public final Matrix getRotateCircleMatrix() {
        return (Matrix) this.y4.getValue();
    }

    public final void LJI() {
        if (this.C4) {
            IMLog.i("asr finish, not play asr loading");
            return;
        }
        Runnable runnable = new Runnable() { // from class: X.1E5F
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                AudioRecordAnimView audioRecordAnimView = this.a;
                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 360.0f);
                final AudioRecordAnimView audioRecordAnimView2 = this.a;
                valueAnimatorOfFloat.setDuration(700L);
                valueAnimatorOfFloat.addUpdateListener(new AUListenerS231S0100000_49(audioRecordAnimView2, 12));
                valueAnimatorOfFloat.setRepeatCount(-1);
                valueAnimatorOfFloat.setInterpolator(audioRecordAnimView2.getLinearInterpolator());
                Intrinsics.checkNotNull(valueAnimatorOfFloat);
                TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new Animator.AnimatorListener() { // from class: X.1E5E
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationCancel(Animator animator) {
                        Intrinsics.checkNotNullParameter(animator, "animator");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationRepeat(Animator animator) {
                        Intrinsics.checkNotNullParameter(animator, "animator");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animator) {
                        Intrinsics.checkNotNullParameter(animator, "animator");
                        audioRecordAnimView2.setCurRunningAnim(0);
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationStart(Animator animator) {
                        Intrinsics.checkNotNullParameter(animator, "animator");
                        audioRecordAnimView2.setCurRunningAnim(7);
                    }
                });
                valueAnimatorOfFloat.start();
                audioRecordAnimView.A4 = valueAnimatorOfFloat;
            }
        };
        if (this.n4 == 0) {
            runnable.run();
        } else {
            ((ArrayList) this.o4).add(runnable);
        }
    }

    public final void LJII() {
        String str = C1848800y6N.LIZ;
        C1866710yZG.onEventV3("audio_to_text_hover");
        Runnable runnable = new Runnable() { // from class: X.1E5O
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                AudioRecordAnimView audioRecordAnimView = this.a;
                final int i = audioRecordAnimView.L;
                final int i2 = audioRecordAnimView.C;
                final int i3 = audioRecordAnimView.P;
                final int i4 = audioRecordAnimView.B;
                final int i5 = audioRecordAnimView.y;
                final int i6 = audioRecordAnimView.E;
                final int i7 = audioRecordAnimView.F;
                final int i8 = audioRecordAnimView.G;
                final int i9 = audioRecordAnimView.H;
                final int i10 = audioRecordAnimView.I;
                final int i11 = audioRecordAnimView.f10445O;
                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                final AudioRecordAnimView audioRecordAnimView2 = this.a;
                valueAnimatorOfFloat.setDuration(240L);
                valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: X.1E5N
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator it) {
                        Intrinsics.checkNotNullParameter(it, "it");
                        Object animatedValue = it.getAnimatedValue();
                        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                        float fFloatValue = ((Float) animatedValue).floatValue();
                        AudioRecordAnimView audioRecordAnimView3 = audioRecordAnimView2;
                        audioRecordAnimView3.T2 = fFloatValue;
                        if (!audioRecordAnimView3.C4) {
                            audioRecordAnimView3.V2 = fFloatValue;
                            ArgbEvaluator argbEvaluator = audioRecordAnimView3.getArgbEvaluator();
                            Integer numValueOf = Integer.valueOf(i);
                            Context context = audioRecordAnimView2.getContext();
                            audioRecordAnimView2.getClass();
                            Object objEvaluate = argbEvaluator.evaluate(fFloatValue, numValueOf, Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060ebf)));
                            Intrinsics.checkNotNull(objEvaluate, "null cannot be cast to non-null type kotlin.Int");
                            audioRecordAnimView3.L = ((Integer) objEvaluate).intValue();
                            AudioRecordAnimView audioRecordAnimView4 = audioRecordAnimView2;
                            ArgbEvaluator argbEvaluator2 = audioRecordAnimView4.getArgbEvaluator();
                            Integer numValueOf2 = Integer.valueOf(i2);
                            Context context2 = audioRecordAnimView2.getContext();
                            audioRecordAnimView2.getClass();
                            Object objEvaluate2 = argbEvaluator2.evaluate(fFloatValue, numValueOf2, Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context2, R.color.BGInput)));
                            Intrinsics.checkNotNull(objEvaluate2, "null cannot be cast to non-null type kotlin.Int");
                            audioRecordAnimView4.C = ((Integer) objEvaluate2).intValue();
                        }
                        AudioRecordAnimView audioRecordAnimView5 = audioRecordAnimView2;
                        ArgbEvaluator argbEvaluator3 = audioRecordAnimView5.getArgbEvaluator();
                        Integer numValueOf3 = Integer.valueOf(i4);
                        Context context3 = audioRecordAnimView2.getContext();
                        audioRecordAnimView2.getClass();
                        Object objEvaluate3 = argbEvaluator3.evaluate(fFloatValue, numValueOf3, Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context3, R.color.BGInput)));
                        Intrinsics.checkNotNull(objEvaluate3, "null cannot be cast to non-null type kotlin.Int");
                        audioRecordAnimView5.B = ((Integer) objEvaluate3).intValue();
                        AudioRecordAnimView audioRecordAnimView6 = audioRecordAnimView2;
                        Object objEvaluate4 = audioRecordAnimView6.getArgbEvaluator().evaluate(fFloatValue, Integer.valueOf(i5), Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(audioRecordAnimView2.getContext(), R.color.__res_0x7f060ebf)));
                        Intrinsics.checkNotNull(objEvaluate4, "null cannot be cast to non-null type kotlin.Int");
                        audioRecordAnimView6.y = ((Integer) objEvaluate4).intValue();
                        AudioRecordAnimView audioRecordAnimView7 = audioRecordAnimView2;
                        Object objEvaluate5 = audioRecordAnimView7.getArgbEvaluator().evaluate(fFloatValue, Integer.valueOf(i6), Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(audioRecordAnimView2.getContext(), R.color.__res_0x7f060ebf)));
                        Intrinsics.checkNotNull(objEvaluate5, "null cannot be cast to non-null type kotlin.Int");
                        audioRecordAnimView7.E = ((Integer) objEvaluate5).intValue();
                        AudioRecordAnimView audioRecordAnimView8 = audioRecordAnimView2;
                        Object objEvaluate6 = audioRecordAnimView8.getArgbEvaluator().evaluate(fFloatValue, Integer.valueOf(i7), Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(audioRecordAnimView2.getContext(), R.color.__res_0x7f060ebf)));
                        Intrinsics.checkNotNull(objEvaluate6, "null cannot be cast to non-null type kotlin.Int");
                        audioRecordAnimView8.F = ((Integer) objEvaluate6).intValue();
                        AudioRecordAnimView audioRecordAnimView9 = audioRecordAnimView2;
                        Object objEvaluate7 = audioRecordAnimView9.getArgbEvaluator().evaluate(fFloatValue, Integer.valueOf(i8), Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(audioRecordAnimView2.getContext(), R.color.__res_0x7f060ebf)));
                        Intrinsics.checkNotNull(objEvaluate7, "null cannot be cast to non-null type kotlin.Int");
                        audioRecordAnimView9.G = ((Integer) objEvaluate7).intValue();
                        AudioRecordAnimView audioRecordAnimView10 = audioRecordAnimView2;
                        Object objEvaluate8 = audioRecordAnimView10.getArgbEvaluator().evaluate(fFloatValue, Integer.valueOf(i9), Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(audioRecordAnimView2.getContext(), R.color.__res_0x7f060ebf)));
                        Intrinsics.checkNotNull(objEvaluate8, "null cannot be cast to non-null type kotlin.Int");
                        audioRecordAnimView10.H = ((Integer) objEvaluate8).intValue();
                        AudioRecordAnimView audioRecordAnimView11 = audioRecordAnimView2;
                        Object objEvaluate9 = audioRecordAnimView11.getArgbEvaluator().evaluate(fFloatValue, Integer.valueOf(i10), Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(audioRecordAnimView2.getContext(), R.color.__res_0x7f060ebf)));
                        Intrinsics.checkNotNull(objEvaluate9, "null cannot be cast to non-null type kotlin.Int");
                        audioRecordAnimView11.I = ((Integer) objEvaluate9).intValue();
                        AudioRecordAnimView audioRecordAnimView12 = audioRecordAnimView2;
                        ArgbEvaluator argbEvaluator4 = audioRecordAnimView12.getArgbEvaluator();
                        Integer numValueOf4 = Integer.valueOf(i3);
                        Context context4 = audioRecordAnimView2.getContext();
                        audioRecordAnimView2.getClass();
                        Object objEvaluate10 = argbEvaluator4.evaluate(fFloatValue, numValueOf4, Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context4, R.color.__res_0x7f060198)));
                        Intrinsics.checkNotNull(objEvaluate10, "null cannot be cast to non-null type kotlin.Int");
                        audioRecordAnimView12.P = ((Integer) objEvaluate10).intValue();
                        AudioRecordAnimView audioRecordAnimView13 = audioRecordAnimView2;
                        Object objEvaluate11 = audioRecordAnimView13.getArgbEvaluator().evaluate(fFloatValue, Integer.valueOf(i11), Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(audioRecordAnimView2.getContext(), R.color.__res_0x7f060ebf)));
                        Intrinsics.checkNotNull(objEvaluate11, "null cannot be cast to non-null type kotlin.Int");
                        audioRecordAnimView13.f10445O = ((Integer) objEvaluate11).intValue();
                        audioRecordAnimView2.invalidate();
                    }
                });
                Intrinsics.checkNotNull(valueAnimatorOfFloat);
                TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new Animator.AnimatorListener() { // from class: X.1E5C
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationCancel(Animator animator) {
                        Intrinsics.checkNotNullParameter(animator, "animator");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationRepeat(Animator animator) {
                        Intrinsics.checkNotNullParameter(animator, "animator");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animator) {
                        Intrinsics.checkNotNullParameter(animator, "animator");
                        audioRecordAnimView2.setCurRunningAnim(0);
                        C1E5D listener = audioRecordAnimView2.getListener();
                        if (listener != null) {
                            listener.LJI();
                        }
                        audioRecordAnimView2.O4 = true;
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationStart(Animator animator) {
                        Intrinsics.checkNotNullParameter(animator, "animator");
                        final AudioRecordAnimView audioRecordAnimView3 = audioRecordAnimView2;
                        TimonTransmit.android_view_View_postDelayed(audioRecordAnimView3, new Runnable() { // from class: X.1E5A
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                C1E5D listener;
                                AudioRecordAnimView audioRecordAnimView4 = audioRecordAnimView3;
                                if (!audioRecordAnimView4.D4 && (listener = audioRecordAnimView4.getListener()) != null) {
                                    listener.LJFF();
                                }
                            }
                        }, 10L);
                        audioRecordAnimView2.setCurRunningAnim(6);
                        int iLJIILJJIL = audioRecordAnimView2.LJIILJJIL();
                        AudioRecordAnimView audioRecordAnimView4 = audioRecordAnimView2;
                        audioRecordAnimView4.z = iLJIILJJIL;
                        audioRecordAnimView4.f10444J = iLJIILJJIL;
                        audioRecordAnimView4.A = iLJIILJJIL;
                        audioRecordAnimView4.K = iLJIILJJIL;
                    }
                });
                valueAnimatorOfFloat.start();
                audioRecordAnimView.B4 = valueAnimatorOfFloat;
            }
        };
        if (this.n4 == 0) {
            runnable.run();
        } else {
            ((ArrayList) this.o4).add(runnable);
        }
    }

    private final float getOffset() {
        int size = getWhiteBarHeightList().size();
        int i = this.s + 1;
        if (size <= this.f10447t && i <= size) {
            return this.H0 + UIUtils.dip2Px(P4, ((r4 + 4) - size) * 4.0f);
        }
        return this.H0 + UIUtils.dip2Px(P4, 16.0f);
    }

    private final String getVoiceTimeStr() {
        Long lLIZ;
        C1E5D c1e5d = this.m4;
        if (c1e5d != null && (lLIZ = c1e5d.LIZ()) != null) {
            long jLongValue = lLIZ.longValue() / 1000;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(jLongValue);
            sb.append('\"');
            return StringBuilderCache.release(sb);
        }
        return null;
    }

    public final void LJIIIZ() {
        Bitmap bitmap = this.q4;
        if (bitmap != null) {
            bitmap.recycle();
        }
        this.q4 = null;
        Bitmap bitmap2 = this.r4;
        if (bitmap2 != null) {
            bitmap2.recycle();
        }
        this.r4 = null;
        Bitmap bitmap3 = this.s4;
        if (bitmap3 != null) {
            bitmap3.recycle();
        }
        this.s4 = null;
        ValueAnimator valueAnimator = this.A4;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
    }

    public final void LJIIJ() {
        if (getDisableAsr()) {
            return;
        }
        this.C4 = false;
        Runnable runnable = new Runnable() { // from class: X.1E58
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                AudioRecordAnimView audioRecordAnimView = this.a;
                int i = audioRecordAnimView.C;
                int i2 = audioRecordAnimView.L;
                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                final AudioRecordAnimView audioRecordAnimView2 = this.a;
                valueAnimatorOfFloat.setDuration(240L);
                valueAnimatorOfFloat.addUpdateListener(new AUListenerS8S0102000_49(audioRecordAnimView2, i, i2, 0));
                Intrinsics.checkNotNull(valueAnimatorOfFloat);
                TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new Animator.AnimatorListener() { // from class: X.1E59
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationCancel(Animator animator) {
                        Intrinsics.checkNotNullParameter(animator, "animator");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationRepeat(Animator animator) {
                        Intrinsics.checkNotNullParameter(animator, "animator");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animator) {
                        Intrinsics.checkNotNullParameter(animator, "animator");
                        audioRecordAnimView2.setCurRunningAnim(0);
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationStart(Animator animator) {
                        Intrinsics.checkNotNullParameter(animator, "animator");
                        audioRecordAnimView2.setCurRunningAnim(8);
                    }
                });
                valueAnimatorOfFloat.start();
            }
        };
        if (this.n4 == 0) {
            runnable.run();
        } else {
            ((ArrayList) this.o4).add(runnable);
        }
        LJI();
    }

    static {
        Context contextLIZJ = C1740710vI2.LIZJ();
        P4 = contextLIZJ;
        contextLIZJ.getResources();
        Q4 = UIUtils.dip2Px(contextLIZJ, 4.0f);
        R4 = UIUtils.dip2Px(contextLIZJ, 1.0f);
        S4 = 4;
        T4 = 3;
        U4 = 21;
        V4 = 52;
        UIUtils.dip2Px(contextLIZJ, 72.0f);
        W4 = UIUtils.dip2Px(contextLIZJ, 94.0f);
        X4 = UIUtils.dip2Px(contextLIZJ, 70.0f);
        Y4 = UIUtils.dip2Px(contextLIZJ, 75.0f);
        UIUtils.dip2Px(contextLIZJ, 50.0f);
    }

    public final void LIZ() throws Resources.NotFoundException {
        String strLJIIIZ;
        if (getDisableAsr()) {
            return;
        }
        boolean z = true;
        this.C4 = true;
        ValueAnimator valueAnimator = this.A4;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ((ArrayList) this.o4).clear();
        String string = C1740710vI2.LIZJ().getResources().getString(R.string.__res_0x7f113b4d);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        this.T = string;
        C1E5D c1e5d = this.m4;
        if (c1e5d == null || (strLJIIIZ = c1e5d.LJIIIZ()) == null || !IMExtensionsKt.isNonNullOrEmpty(strLJIIIZ)) {
            z = false;
        }
        this.x4 = z;
        this.V2 = 0.0f;
        Runnable runnable = new Runnable() { // from class: X.1E56
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                AudioRecordAnimView audioRecordAnimView = this.a;
                final int i = audioRecordAnimView.L;
                final int i2 = audioRecordAnimView.C;
                final int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(audioRecordAnimView.getContext(), R.color.__res_0x7f060ec1);
                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                final AudioRecordAnimView audioRecordAnimView2 = this.a;
                valueAnimatorOfFloat.setDuration(100L);
                valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: X.1E57
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator it) {
                        int i3;
                        C1E5D listener;
                        Intrinsics.checkNotNullParameter(it, "it");
                        Object animatedValue = it.getAnimatedValue();
                        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                        float fFloatValue = ((Float) animatedValue).floatValue();
                        AudioRecordAnimView audioRecordAnimView3 = audioRecordAnimView2;
                        Object objEvaluate = audioRecordAnimView3.getArgbEvaluator().evaluate(fFloatValue, Integer.valueOf(i), Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(audioRecordAnimView2.getContext(), R.color.white)));
                        Intrinsics.checkNotNull(objEvaluate, "null cannot be cast to non-null type kotlin.Int");
                        audioRecordAnimView3.L = ((Integer) objEvaluate).intValue();
                        AudioRecordAnimView audioRecordAnimView4 = audioRecordAnimView2;
                        if (audioRecordAnimView4.x4) {
                            i3 = R.color.__res_0x7f060156;
                        } else {
                            i3 = R.color.__res_0x7f06001f;
                        }
                        Object objEvaluate2 = audioRecordAnimView4.getArgbEvaluator().evaluate(fFloatValue, Integer.valueOf(i2), Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(audioRecordAnimView2.getContext(), i3)));
                        Intrinsics.checkNotNull(objEvaluate2, "null cannot be cast to non-null type kotlin.Int");
                        audioRecordAnimView4.C = ((Integer) objEvaluate2).intValue();
                        AudioRecordAnimView audioRecordAnimView5 = audioRecordAnimView2;
                        if (!audioRecordAnimView5.x4 && (listener = audioRecordAnimView5.getListener()) != null) {
                            Object objEvaluate3 = audioRecordAnimView2.getArgbEvaluator().evaluate(fFloatValue, Integer.valueOf(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2), Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(audioRecordAnimView2.getContext(), R.color.__res_0x7f0601e7)));
                            Intrinsics.checkNotNull(objEvaluate3, "null cannot be cast to non-null type kotlin.Int");
                            listener.LJIIIIZZ(((Integer) objEvaluate3).intValue());
                        }
                        audioRecordAnimView2.invalidate();
                    }
                });
                Intrinsics.checkNotNull(valueAnimatorOfFloat);
                TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new Animator.AnimatorListener() { // from class: X.1E55
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationCancel(Animator animator) {
                        Intrinsics.checkNotNullParameter(animator, "animator");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationRepeat(Animator animator) {
                        Intrinsics.checkNotNullParameter(animator, "animator");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animator) {
                        Intrinsics.checkNotNullParameter(animator, "animator");
                        audioRecordAnimView2.setCurRunningAnim(0);
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationStart(Animator animator) {
                        Intrinsics.checkNotNullParameter(animator, "animator");
                        audioRecordAnimView2.setCurRunningAnim(6);
                    }
                });
                valueAnimatorOfFloat.start();
            }
        };
        if (this.n4 == 0) {
            runnable.run();
        } else {
            ((ArrayList) this.o4).add(runnable);
        }
    }

    public final void LIZIZ() {
        if (this.g) {
            return;
        }
        this.E = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.ConstTextInverse);
        this.F = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f06008e);
        this.G = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f060097);
        this.H = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f060096);
        this.I = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.ConstTextInverse);
    }

    public final void LJIIIIZZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.P0);
        sb.append(", ");
        sb.append(this.b1);
        sb.append(", ");
        sb.append(this.V0);
        sb.append(", ");
        sb.append(this.b1);
        sb.append(", ");
        sb.append(this.f);
        IMLog.i(StringBuilderCache.release(sb));
        Runnable runnable = new Runnable() { // from class: X.1E5M
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                AudioRecordAnimView audioRecordAnimView = this.a;
                final int i = audioRecordAnimView.y;
                final int i2 = audioRecordAnimView.z;
                final int i3 = audioRecordAnimView.f10444J;
                final int i4 = audioRecordAnimView.M;
                final int i5 = audioRecordAnimView.N;
                final int i6 = audioRecordAnimView.A;
                final int i7 = audioRecordAnimView.K;
                final int i8 = audioRecordAnimView.f10445O;
                final int i9 = audioRecordAnimView.E;
                final int i10 = audioRecordAnimView.F;
                final int i11 = audioRecordAnimView.G;
                final int i12 = audioRecordAnimView.H;
                final int i13 = audioRecordAnimView.I;
                final int i14 = audioRecordAnimView.B;
                final float f = audioRecordAnimView.T2;
                final float f2 = audioRecordAnimView.V2;
                final int i15 = audioRecordAnimView.P;
                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                final AudioRecordAnimView audioRecordAnimView2 = this.a;
                valueAnimatorOfFloat.setDuration(240L);
                valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: X.1E5L
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator it) {
                        Intrinsics.checkNotNullParameter(it, "it");
                        Object animatedValue = it.getAnimatedValue();
                        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                        float fFloatValue = ((Float) animatedValue).floatValue();
                        AudioRecordAnimView audioRecordAnimView3 = audioRecordAnimView2;
                        Object objEvaluate = audioRecordAnimView3.getArgbEvaluator().evaluate(fFloatValue, Integer.valueOf(i), Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(audioRecordAnimView2.getContext(), R.color.__res_0x7f060ebf)));
                        Intrinsics.checkNotNull(objEvaluate, "null cannot be cast to non-null type kotlin.Int");
                        audioRecordAnimView3.y = ((Integer) objEvaluate).intValue();
                        AudioRecordAnimView audioRecordAnimView4 = audioRecordAnimView2;
                        ArgbEvaluator argbEvaluator = audioRecordAnimView4.getArgbEvaluator();
                        Integer numValueOf = Integer.valueOf(i2);
                        Context context = audioRecordAnimView2.getContext();
                        audioRecordAnimView2.getClass();
                        Object objEvaluate2 = argbEvaluator.evaluate(fFloatValue, numValueOf, Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060ebf)));
                        Intrinsics.checkNotNull(objEvaluate2, "null cannot be cast to non-null type kotlin.Int");
                        audioRecordAnimView4.z = ((Integer) objEvaluate2).intValue();
                        AudioRecordAnimView audioRecordAnimView5 = audioRecordAnimView2;
                        ArgbEvaluator argbEvaluator2 = audioRecordAnimView5.getArgbEvaluator();
                        Integer numValueOf2 = Integer.valueOf(i3);
                        Context context2 = audioRecordAnimView2.getContext();
                        audioRecordAnimView2.getClass();
                        Object objEvaluate3 = argbEvaluator2.evaluate(fFloatValue, numValueOf2, Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context2, R.color.__res_0x7f060ebf)));
                        Intrinsics.checkNotNull(objEvaluate3, "null cannot be cast to non-null type kotlin.Int");
                        audioRecordAnimView5.f10444J = ((Integer) objEvaluate3).intValue();
                        AudioRecordAnimView audioRecordAnimView6 = audioRecordAnimView2;
                        ArgbEvaluator argbEvaluator3 = audioRecordAnimView6.getArgbEvaluator();
                        Integer numValueOf3 = Integer.valueOf(i4);
                        Context context3 = audioRecordAnimView2.getContext();
                        audioRecordAnimView2.getClass();
                        Object objEvaluate4 = argbEvaluator3.evaluate(fFloatValue, numValueOf3, Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context3, R.color.__res_0x7f060ebf)));
                        Intrinsics.checkNotNull(objEvaluate4, "null cannot be cast to non-null type kotlin.Int");
                        audioRecordAnimView6.M = ((Integer) objEvaluate4).intValue();
                        AudioRecordAnimView audioRecordAnimView7 = audioRecordAnimView2;
                        Object objEvaluate5 = audioRecordAnimView7.getArgbEvaluator().evaluate(fFloatValue, Integer.valueOf(i5), Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(audioRecordAnimView2.getContext(), R.color.__res_0x7f060ebf)));
                        Intrinsics.checkNotNull(objEvaluate5, "null cannot be cast to non-null type kotlin.Int");
                        audioRecordAnimView7.N = ((Integer) objEvaluate5).intValue();
                        AudioRecordAnimView audioRecordAnimView8 = audioRecordAnimView2;
                        audioRecordAnimView8.P2 = 1.0f - fFloatValue;
                        ArgbEvaluator argbEvaluator4 = audioRecordAnimView8.getArgbEvaluator();
                        Integer numValueOf4 = Integer.valueOf(i6);
                        Context context4 = audioRecordAnimView2.getContext();
                        audioRecordAnimView2.getClass();
                        Object objEvaluate6 = argbEvaluator4.evaluate(fFloatValue, numValueOf4, Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context4, R.color.__res_0x7f060ebf)));
                        Intrinsics.checkNotNull(objEvaluate6, "null cannot be cast to non-null type kotlin.Int");
                        audioRecordAnimView8.A = ((Integer) objEvaluate6).intValue();
                        AudioRecordAnimView audioRecordAnimView9 = audioRecordAnimView2;
                        ArgbEvaluator argbEvaluator5 = audioRecordAnimView9.getArgbEvaluator();
                        Integer numValueOf5 = Integer.valueOf(i7);
                        Context context5 = audioRecordAnimView2.getContext();
                        audioRecordAnimView2.getClass();
                        Object objEvaluate7 = argbEvaluator5.evaluate(fFloatValue, numValueOf5, Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context5, R.color.__res_0x7f060ebf)));
                        Intrinsics.checkNotNull(objEvaluate7, "null cannot be cast to non-null type kotlin.Int");
                        audioRecordAnimView9.K = ((Integer) objEvaluate7).intValue();
                        AudioRecordAnimView audioRecordAnimView10 = audioRecordAnimView2;
                        Object objEvaluate8 = audioRecordAnimView10.getArgbEvaluator().evaluate(fFloatValue, Integer.valueOf(i8), Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(audioRecordAnimView2.getContext(), R.color.__res_0x7f060ebf)));
                        Intrinsics.checkNotNull(objEvaluate8, "null cannot be cast to non-null type kotlin.Int");
                        audioRecordAnimView10.f10445O = ((Integer) objEvaluate8).intValue();
                        AudioRecordAnimView audioRecordAnimView11 = audioRecordAnimView2;
                        Object objEvaluate9 = audioRecordAnimView11.getArgbEvaluator().evaluate(fFloatValue, Integer.valueOf(i9), Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(audioRecordAnimView2.getContext(), R.color.__res_0x7f060ebf)));
                        Intrinsics.checkNotNull(objEvaluate9, "null cannot be cast to non-null type kotlin.Int");
                        audioRecordAnimView11.E = ((Integer) objEvaluate9).intValue();
                        AudioRecordAnimView audioRecordAnimView12 = audioRecordAnimView2;
                        Object objEvaluate10 = audioRecordAnimView12.getArgbEvaluator().evaluate(fFloatValue, Integer.valueOf(i10), Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(audioRecordAnimView2.getContext(), R.color.__res_0x7f060ebf)));
                        Intrinsics.checkNotNull(objEvaluate10, "null cannot be cast to non-null type kotlin.Int");
                        audioRecordAnimView12.F = ((Integer) objEvaluate10).intValue();
                        AudioRecordAnimView audioRecordAnimView13 = audioRecordAnimView2;
                        Object objEvaluate11 = audioRecordAnimView13.getArgbEvaluator().evaluate(fFloatValue, Integer.valueOf(i11), Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(audioRecordAnimView2.getContext(), R.color.__res_0x7f060ebf)));
                        Intrinsics.checkNotNull(objEvaluate11, "null cannot be cast to non-null type kotlin.Int");
                        audioRecordAnimView13.G = ((Integer) objEvaluate11).intValue();
                        AudioRecordAnimView audioRecordAnimView14 = audioRecordAnimView2;
                        Object objEvaluate12 = audioRecordAnimView14.getArgbEvaluator().evaluate(fFloatValue, Integer.valueOf(i12), Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(audioRecordAnimView2.getContext(), R.color.__res_0x7f060ebf)));
                        Intrinsics.checkNotNull(objEvaluate12, "null cannot be cast to non-null type kotlin.Int");
                        audioRecordAnimView14.H = ((Integer) objEvaluate12).intValue();
                        AudioRecordAnimView audioRecordAnimView15 = audioRecordAnimView2;
                        Object objEvaluate13 = audioRecordAnimView15.getArgbEvaluator().evaluate(fFloatValue, Integer.valueOf(i13), Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(audioRecordAnimView2.getContext(), R.color.__res_0x7f060ebf)));
                        Intrinsics.checkNotNull(objEvaluate13, "null cannot be cast to non-null type kotlin.Int");
                        audioRecordAnimView15.I = ((Integer) objEvaluate13).intValue();
                        AudioRecordAnimView audioRecordAnimView16 = audioRecordAnimView2;
                        if (audioRecordAnimView16.D4) {
                            Object objEvaluate14 = audioRecordAnimView16.getArgbEvaluator().evaluate(fFloatValue, Integer.valueOf(i14), Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(audioRecordAnimView2.getContext(), R.color.__res_0x7f060ebf)));
                            Intrinsics.checkNotNull(objEvaluate14, "null cannot be cast to non-null type kotlin.Int");
                            audioRecordAnimView16.B = ((Integer) objEvaluate14).intValue();
                            AudioRecordAnimView audioRecordAnimView17 = audioRecordAnimView2;
                            float f3 = 1 - fFloatValue;
                            audioRecordAnimView17.T2 = f * f3;
                            audioRecordAnimView17.T2 = f2 * f3;
                            Object objEvaluate15 = audioRecordAnimView17.getArgbEvaluator().evaluate(fFloatValue, Integer.valueOf(i15), Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(audioRecordAnimView2.getContext(), R.color.__res_0x7f060ebf)));
                            Intrinsics.checkNotNull(objEvaluate15, "null cannot be cast to non-null type kotlin.Int");
                            audioRecordAnimView17.P = ((Integer) objEvaluate15).intValue();
                        }
                        audioRecordAnimView2.invalidate();
                    }
                });
                Intrinsics.checkNotNull(valueAnimatorOfFloat);
                TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new Animator.AnimatorListener() { // from class: X.1E5B
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationCancel(Animator animator) {
                        Intrinsics.checkNotNullParameter(animator, "animator");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationRepeat(Animator animator) {
                        Intrinsics.checkNotNullParameter(animator, "animator");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationStart(Animator animator) {
                        Intrinsics.checkNotNullParameter(animator, "animator");
                        audioRecordAnimView2.setCurRunningAnim(2);
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animator) {
                        Intrinsics.checkNotNullParameter(animator, "animator");
                        if (audioRecordAnimView2.getEnableContinuousRecordFix()) {
                            AudioRecordAnimView audioRecordAnimView3 = audioRecordAnimView2;
                            if (!audioRecordAnimView3.b) {
                                audioRecordAnimView3.setVisibility(8);
                                C1E5D listener = audioRecordAnimView2.getListener();
                                if (listener != null) {
                                    listener.LJII();
                                }
                                AudioRecordAnimView audioRecordAnimView4 = audioRecordAnimView2;
                                audioRecordAnimView4.O4 = true;
                                audioRecordAnimView4.setCurRunningAnim(0);
                                return;
                            }
                            return;
                        }
                        audioRecordAnimView2.setVisibility(8);
                        audioRecordAnimView2.setCurRunningAnim(0);
                        C1E5D listener2 = audioRecordAnimView2.getListener();
                        if (listener2 == null) {
                            return;
                        }
                        listener2.LJII();
                    }
                });
                valueAnimatorOfFloat.start();
            }
        };
        if (this.n4 == 0) {
            runnable.run();
        } else {
            ((ArrayList) this.o4).add(runnable);
        }
    }

    public final void LJIILIIL() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.f);
        sb.append(", ");
        sb.append(this.P0);
        sb.append(", ");
        sb.append(this.b1);
        sb.append(", ");
        sb.append(this.V0);
        sb.append(", ");
        sb.append(this.g1);
        IMLog.i(StringBuilderCache.release(sb));
        if (!this.b) {
            return;
        }
        C1E5D c1e5d = this.m4;
        if (c1e5d != null) {
            c1e5d.stopRecord();
        }
        C1245740iPh.LIZ().LJII("aweme_im_record_audio", "stop record audio", false);
        this.b = false;
    }

    public final void setAudioBarHeight(float f) {
        this.o3 = f;
    }

    public final void setBottomBarBottom(float f) {
        this.g1 = f;
    }

    public final void setBottomBarTop(float f) {
        this.V0 = f;
    }

    public final void setCircleASRConfirmRy(float f) {
        this.P1 = f;
    }

    public final void setCircleASRRx(float f) {
        this.x1 = f;
    }

    public final void setCircleASRSendRx(float f) {
        this.H1 = f;
    }

    public final void setCircleCancelRx(float f) {
        this.y1 = f;
    }

    public final void setCircleRadiusGray(float f) {
        this.T1 = f;
    }

    public final void setCircleRadiusRed(float f) {
        this.V1 = f;
    }

    public final void setCircleRy(float f) {
        this.L1 = f;
    }

    public final void setCircleVoiceSendRx(float f) {
        this.C1 = f;
    }

    public final void setHasOpenKeyboard(boolean z) {
        this.k4 = z;
    }

    public final void setListener(C1E5D c1e5d) {
        this.m4 = c1e5d;
    }

    public final void setPanelHeight(float f) {
        this.h = f;
    }

    public final void setUsableScreenHeight(float f) {
        this.x2 = f;
    }

    @Override // android.view.View
    public final void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        IMLog.i(String.valueOf(z));
    }

    public final boolean LIZLLL(float f) {
        if (!getDisableAsr() && f > this.y2 * 0.5f) {
            return true;
        }
        return false;
    }

    public final void setCurRunningAnim(int i) {
        this.n4 = i;
        if (i == 0 && (!this.o4.isEmpty())) {
            ((Runnable) ((ArrayList) this.o4).remove(0)).run();
        }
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.fea.au.ui.AudioRecordAnimView", "com_ss_android_ugc_aweme_im_business_chat_feature_audio_ui_AudioRecordAnimView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LJIIL(float f) {
        Object objEvaluate = getArgbEvaluator().evaluate(f, Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f060ebc)), Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.BGInput)));
        Intrinsics.checkNotNull(objEvaluate, "null cannot be cast to non-null type kotlin.Int");
        this.z = ((Integer) objEvaluate).intValue();
        Object objEvaluate2 = getArgbEvaluator().evaluate(f, Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.ConstTextInverse)), Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.TextPrimary)));
        Intrinsics.checkNotNull(objEvaluate2, "null cannot be cast to non-null type kotlin.Int");
        this.f10444J = ((Integer) objEvaluate2).intValue();
        Object objEvaluate3 = getArgbEvaluator().evaluate(f, Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f060ebc)), Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f060ebf)));
        Intrinsics.checkNotNull(objEvaluate3, "null cannot be cast to non-null type kotlin.Int");
        this.N = ((Integer) objEvaluate3).intValue();
        float f2 = this.T1;
        float f3 = this.V1;
        this.b2 = ((f2 - f3) * f) + f3;
    }

    public final void setCountDownFrom10s(long j) throws Resources.NotFoundException {
        if (getDisableAsr()) {
            return;
        }
        IMLog.i(String.valueOf(j));
        if (this.e) {
            String string = C1740710vI2.LIZJ().getResources().getString(R.string.__res_0x7f113d61, Integer.valueOf((int) Math.ceil(j / 1000.0d)));
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            this.S = string;
            invalidate();
            return;
        }
        if (!this.b) {
            return;
        }
        double d = j / 1000.0d;
        String string2 = C1740710vI2.LIZJ().getResources().getString(R.string.__res_0x7f113b5a, Integer.valueOf((int) Math.ceil(d)));
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        this.Q = string2;
        if (this.d) {
            String string3 = C1740710vI2.LIZJ().getResources().getString(R.string.__res_0x7f113b52, Integer.valueOf((int) Math.ceil(d)));
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            this.R = string3;
        } else {
            String string4 = C1740710vI2.LIZJ().getResources().getString(R.string.__res_0x7f113b5a, Integer.valueOf((int) Math.ceil(d)));
            Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
            this.R = string4;
        }
        invalidate();
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0126  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJ(android.view.MotionEvent r8) {
        /*
            Method dump skipped, instructions count: 306
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.feature.audio.ui.AudioRecordAnimView.LJ(android.view.MotionEvent):void");
    }

    public final void setVolumeLevel(float f) {
        float f2;
        IMLog.i(String.valueOf(f));
        if (this.c && this.b) {
            float f3 = this.H2 + f;
            this.H2 = f3;
            int i = 1;
            int i2 = this.G2 + 1;
            this.G2 = i2;
            int i3 = 0;
            if (i2 == 7) {
                float f4 = f3 / 10.0f;
                if (f4 >= 0.0f && f4 < 0.2f) {
                    f4 = 0.0f;
                } else if (f4 >= 0.85f) {
                    f4 = 1.0f;
                }
                Intrinsics.checkNotNullExpressionValue(getContext(), "getContext(...)");
                float fLJI = (ZoomUtils.LJI(r1, 20) * f4) + Q4;
                this.G2 = 0;
                this.H2 = 0.0f;
                if (getWhiteBarHeightList().size() >= this.f10447t && getWhiteBarHeightList().size() > 0) {
                    getWhiteBarHeightList().remove(0);
                    ((ArrayList) this.v).remove(0);
                    ((ArrayList) this.w).remove(0);
                }
                List<Pair<Float, Integer>> whiteBarHeightList = getWhiteBarHeightList();
                float f5 = R4;
                whiteBarHeightList.add(new Pair<>(Float.valueOf(f5), Integer.valueOf((int) ((f5 / fLJI) * 255))));
                ((ArrayList) this.v).add(Float.valueOf(fLJI));
                ((ArrayList) this.w).add(Float.valueOf(0.0f));
                int size = getWhiteBarHeightList().size() - 1;
                if (size == 0) {
                    ((ArrayList) this.w).set(0, Float.valueOf(29.0f));
                } else {
                    List<Float> list = this.w;
                    ((ArrayList) list).set(size, Float.valueOf(((Number) ((ArrayList) list).get(size - 1)).floatValue() + S4 + T4));
                }
            }
            int size2 = getWhiteBarHeightList().size();
            if (size2 > this.s) {
                Iterator<Integer> it = CollectionsKt__CollectionsKt.getIndices(this.w).iterator();
                while (it.hasNext()) {
                    int iNextInt = ((IntIterator) it).nextInt();
                    List<Float> list2 = this.w;
                    ((ArrayList) list2).set(iNextInt, Float.valueOf(((Number) ((ArrayList) list2).get(iNextInt)).floatValue() - ((T4 + S4) / 7)));
                }
            }
            int i4 = size2 - 1;
            int i5 = i4 - 6;
            if (i5 >= 0) {
                i3 = i5;
            }
            Iterator<Integer> it2 = new IntRange(i3, i4).iterator();
            while (it2.hasNext()) {
                int iNextInt2 = ((IntIterator) it2).nextInt();
                float fFloatValue = ((Number) ((ArrayList) this.v).get(iNextInt2)).floatValue();
                float f6 = (((i4 - iNextInt2) * 20 * 7) + (this.G2 * 20)) * 2;
                if (f6 > 1000.0f) {
                    f2 = 1.0f;
                } else {
                    f2 = f6 / 1000;
                }
                double d = f2 - 1.0d;
                float f7 = R4;
                float f8 = ((fFloatValue - f7) * ((((float) (d * d)) * ((float) (((r10 + 2.0f) * d) + 2.0f))) + i)) + f7;
                int i6 = (int) ((f8 / fFloatValue) * 255);
                if (i6 > 255) {
                    i6 = 255;
                }
                getWhiteBarHeightList().set(iNextInt2, new Pair<>(Float.valueOf(f8), Integer.valueOf(i6)));
                i = 1;
            }
            invalidate();
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f;
        LinearGradient linearGradient;
        float f2;
        String voiceTimeStr;
        int i;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        float f3 = this.x2 * 1.0f;
        float[] fArr = new float[3];
        fArr[0] = 0.0f;
        if (getDisableAsr()) {
            f = 0.65f;
        } else {
            f = 0.35f;
        }
        fArr[1] = f;
        fArr[2] = 1.0f;
        float f4 = this.y2;
        Paint paint = new Paint();
        float f5 = 255;
        paint.setAlpha((int) (this.P2 * f5));
        paint.setStyle(Paint.Style.FILL);
        paint.setAntiAlias(true);
        if (this.k4) {
            linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.BGPrimary), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.BGPrimary), Shader.TileMode.CLAMP);
        } else {
            linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, f3, new int[]{GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f060ebf), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.BGPrimary), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.BGPrimary)}, fArr, Shader.TileMode.CLAMP);
        }
        paint.setShader(linearGradient);
        canvas.drawRect(0.0f, 0.0f, f4, f3, paint);
        int iSaveLayer = canvas.saveLayer(0.0f, 0.0f, this.y2 * 1.0f, this.x2 * 1.0f, null);
        RectF rectF = new RectF(this.P0, this.V0, this.b1, this.g1);
        Context context = P4;
        float fDip2Px = UIUtils.dip2Px(context, 24.0f);
        float fDip2Px2 = UIUtils.dip2Px(context, 24.0f);
        Paint fillColorPaint = getFillColorPaint();
        fillColorPaint.setColor(this.y);
        canvas.drawRoundRect(rectF, fDip2Px, fDip2Px2, fillColorPaint);
        int size = getWhiteBarHeightList().size() - this.s;
        Iterator<Integer> it = CollectionsKt__CollectionsKt.getIndices(getWhiteBarHeightList()).iterator();
        while (it.hasNext()) {
            int iNextInt = ((IntIterator) it).nextInt();
            float fDip2Px3 = UIUtils.dip2Px(P4, ((Number) ((ArrayList) this.w).get(iNextInt)).floatValue() + (S4 / 2));
            float f6 = 2;
            float fFloatValue = this.W - (getWhiteBarHeightList().get(iNextInt).getFirst().floatValue() / f6);
            float fFloatValue2 = this.W + (getWhiteBarHeightList().get(iNextInt).getFirst().floatValue() / f6);
            Paint whiteBarPaint = getWhiteBarPaint();
            whiteBarPaint.setAlpha(getWhiteBarHeightList().get(iNextInt).getSecond().intValue());
            if (iNextInt == getWhiteBarHeightList().size() - 1) {
                i = this.F;
            } else {
                int i2 = size - iNextInt;
                if (i2 != 1) {
                    if (i2 != 2) {
                        if (i2 != 3) {
                            if (i2 != 4) {
                                i = this.E;
                            } else {
                                i = this.F;
                            }
                        } else {
                            i = this.G;
                        }
                    } else {
                        i = this.H;
                    }
                } else {
                    i = this.I;
                }
            }
            whiteBarPaint.setColor(i);
            canvas.drawLine(fDip2Px3, fFloatValue, fDip2Px3, fFloatValue2, whiteBarPaint);
        }
        if (this.b && this.b1 >= this.p4 && (voiceTimeStr = getVoiceTimeStr()) != null) {
            float f7 = 2;
            float fAbs = ((this.V0 + this.g1) / f7) + (Math.abs(getTextWhitePaint().ascent() + getTextWhitePaint().descent()) / f7);
            float f8 = this.p4;
            Paint textWhitePaint = getTextWhitePaint();
            textWhitePaint.setColor(this.D);
            canvas.drawText(voiceTimeStr, f8, fAbs, textWhitePaint);
        }
        canvas.restoreToCount(iSaveLayer);
        float f9 = this.v1;
        float f10 = this.L1;
        float f11 = this.b2;
        Paint fillColorPaint2 = getFillColorPaint();
        fillColorPaint2.setColor(this.z);
        canvas.drawCircle(f9, f10, f11, fillColorPaint2);
        float f12 = this.v1;
        float f13 = this.G4;
        float f14 = this.L1;
        Paint strokeRoundPaint = getStrokeRoundPaint();
        strokeRoundPaint.setColor(this.f10444J);
        Context context2 = P4;
        strokeRoundPaint.setStrokeWidth(UIUtils.dip2Px(context2, 3.0f));
        canvas.drawLine(f12 - f13, f14 - f13, f12 + f13, f14 + f13, strokeRoundPaint);
        float f15 = this.v1;
        float f16 = this.G4;
        float f17 = this.L1;
        Paint strokeRoundPaint2 = getStrokeRoundPaint();
        strokeRoundPaint2.setColor(this.f10444J);
        strokeRoundPaint2.setStrokeWidth(UIUtils.dip2Px(context2, 3.0f));
        canvas.drawLine(f15 - f16, f17 + f16, f15 + f16, f17 - f16, strokeRoundPaint2);
        if (!getDisableAsr()) {
            float f18 = this.x1;
            float f19 = this.L1;
            float f20 = this.g2;
            Paint fillColorPaint3 = getFillColorPaint();
            fillColorPaint3.setColor(this.A);
            canvas.drawCircle(f18, f19, f20, fillColorPaint3);
            Paint.FontMetrics fontMetrics = getTextGrayASRPaint().getFontMetrics();
            float f21 = fontMetrics.bottom;
            float f22 = ((f21 - fontMetrics.top) / 2) - f21;
            String str = this.T;
            float f23 = this.x1;
            float f24 = this.L1 + f22;
            Paint textGrayASRPaint = getTextGrayASRPaint();
            textGrayASRPaint.setColor(this.K);
            textGrayASRPaint.setTextSize(this.J4);
            canvas.drawText(str, f23, f24, textGrayASRPaint);
        }
        if (!getDisableAsr()) {
            float f25 = this.C1;
            float f26 = this.P1;
            float f27 = this.p2;
            Paint fillColorPaint4 = getFillColorPaint();
            fillColorPaint4.setColor(this.B);
            canvas.drawCircle(f25, f26, f27, fillColorPaint4);
            float f28 = this.y1;
            float f29 = this.P1;
            float f30 = this.p2;
            Paint fillColorPaint5 = getFillColorPaint();
            fillColorPaint5.setColor(this.B);
            canvas.drawCircle(f28, f29, f30, fillColorPaint5);
            float f31 = this.H1;
            float f32 = this.P1;
            float f33 = this.V1;
            Paint fillColorPaint6 = getFillColorPaint();
            fillColorPaint6.setColor(this.C);
            canvas.drawCircle(f31, f32, f33, fillColorPaint6);
            if (getEnableASRViewMemoryOpt()) {
                Bitmap bitmap = this.r4;
                if (bitmap == null || bitmap.isRecycled()) {
                    this.r4 = BitmapFactory.decodeResource(getResources(), R.drawable.__res_0x7f08320f);
                }
                Bitmap bitmap2 = this.q4;
                if (bitmap2 == null || bitmap2.isRecycled()) {
                    this.q4 = BitmapFactory.decodeResource(getResources(), R.drawable.__res_0x7f083212);
                }
                Bitmap bitmap3 = this.s4;
                if (bitmap3 == null || bitmap3.isRecycled()) {
                    this.s4 = BitmapFactory.decodeResource(getResources(), R.drawable.__res_0x7f083210);
                }
            }
            Bitmap bitmap4 = this.r4;
            if (bitmap4 != null) {
                float f34 = this.y1;
                float f35 = this.H3 / 2.0f;
                float f36 = this.P1 - f35;
                Paint confirmASRIconPaint = getConfirmASRIconPaint();
                confirmASRIconPaint.setAlpha((int) (this.T2 * f5));
                canvas.drawBitmap(bitmap4, f34 - f35, f36, confirmASRIconPaint);
            }
            Bitmap bitmap5 = this.q4;
            if (bitmap5 != null) {
                float f37 = this.C1;
                float f38 = this.H3 / 2.0f;
                float f39 = this.P1 - f38;
                Paint confirmASRIconPaint2 = getConfirmASRIconPaint();
                confirmASRIconPaint2.setAlpha((int) (this.T2 * f5));
                canvas.drawBitmap(bitmap5, f37 - f38, f39, confirmASRIconPaint2);
            }
            Bitmap bitmap6 = this.s4;
            if (bitmap6 != null) {
                Matrix rotateCircleMatrix = getRotateCircleMatrix();
                Paint confirmASRIconPaint3 = getConfirmASRIconPaint();
                confirmASRIconPaint3.setAlpha((int) (this.V2 * f5));
                canvas.drawBitmap(bitmap6, rotateCircleMatrix, confirmASRIconPaint3);
            }
            Paint.FontMetrics fontMetrics2 = getTextGrayASRPaint().getFontMetrics();
            float f40 = fontMetrics2.bottom;
            float f41 = ((f40 - fontMetrics2.top) / 2) - f40;
            String str2 = this.T;
            float f42 = this.H1;
            float f43 = this.P1 + f41;
            Paint textGrayASRPaint2 = getTextGrayASRPaint();
            textGrayASRPaint2.setColor(this.L);
            textGrayASRPaint2.setTextSize(UIUtils.sp2px(context2, 20.0f));
            canvas.drawText(str2, f42, f43, textGrayASRPaint2);
        }
        String str3 = this.Q;
        float f44 = this.y2 * 0.5f;
        float f45 = this.u2;
        Paint textGrayPaint = getTextGrayPaint();
        textGrayPaint.setColor(this.M);
        canvas.drawText(str3, f44, f45, textGrayPaint);
        String str4 = this.R;
        float f46 = this.y2;
        if (getDisableAsr()) {
            f2 = 0.5f;
        } else {
            f2 = 0.25f;
        }
        float f47 = this.u2;
        Paint textRedPaint = getTextRedPaint();
        textRedPaint.setColor(this.N);
        canvas.drawText(str4, f46 * f2, f47, textRedPaint);
        if (!getDisableAsr()) {
            String str5 = this.S;
            float f48 = this.y2 * 0.75f;
            float f49 = this.u2;
            Paint textRedPaint2 = getTextRedPaint();
            textRedPaint2.setColor(this.f10445O);
            canvas.drawText(str5, f48, f49, textRedPaint2);
            String str6 = this.V;
            float f50 = this.y1;
            float f51 = this.v2;
            Paint textCancelPaint = getTextCancelPaint();
            textCancelPaint.setColor(this.P);
            canvas.drawText(str6, f50, f51, textCancelPaint);
            String str7 = this.U;
            float f52 = this.y2 * 0.5f;
            float f53 = this.v2;
            Paint textCancelPaint2 = getTextCancelPaint();
            textCancelPaint2.setColor(this.P);
            canvas.drawText(str7, f52, f53, textCancelPaint2);
        }
    }

    public final void LJIILL(float f, boolean z) {
        if (!this.F4) {
            this.F4 = z;
        }
        this.P1 = f;
        this.v2 = f + this.V3;
        Matrix rotateCircleMatrix = getRotateCircleMatrix();
        float f2 = this.H1;
        float f3 = this.H3;
        rotateCircleMatrix.setTranslate(f2 - (f3 / 2.0f), this.P1 - (f3 / 2.0f));
        this.P = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f060198);
        invalidate();
    }

    public final void LIZJ(int i, boolean z) throws Resources.NotFoundException {
        float f;
        float f2;
        float f3;
        if (i == 0) {
            this.y2 = UIUtils.getScreenWidth(P4);
        } else {
            this.y2 = i;
        }
        Context context = P4;
        this.C2 = UIUtils.getStatusBarHeight(context);
        float fDip2Px = UIUtils.dip2Px(context, 8.0f);
        this.H0 = fDip2Px;
        float f4 = this.y2;
        this.L0 = f4 - fDip2Px;
        float f5 = this.x2;
        float f6 = f5 - this.o3;
        float f7 = this.h;
        this.V0 = f6 - f7;
        this.g1 = (f5 - this.C3) - f7;
        this.W = (f5 - this.G3) - f7;
        this.p1 = (f4 * 0.75f) - UIUtils.dip2Px(context, 24.0f);
        this.u1 = (this.y2 * 0.75f) + UIUtils.dip2Px(context, 24.0f);
        float f8 = this.L0 - this.H0;
        int i2 = T4;
        int i3 = S4;
        int iDip2Px = (int) (f8 / UIUtils.dip2Px(context, i2 + i3));
        int i4 = U4;
        int i5 = (iDip2Px - ((V4 + i4) / (i3 + i2))) - 1;
        this.s = i5;
        this.f10447t = i5 + (i4 / (i2 + i3));
        this.p4 = this.L0 - UIUtils.dip2Px(context, 38.0f);
        float f9 = this.y2;
        if (getDisableAsr()) {
            f = 0.5f;
        } else {
            f = 0.25f;
        }
        this.v1 = f9 * f;
        float f10 = this.y2;
        this.x1 = 0.75f * f10;
        this.C1 = f10 * 0.5f;
        float f11 = this.V0;
        if (this.h > 0.0f) {
            f2 = X4;
        } else {
            f2 = W4;
        }
        this.L1 = f11 - f2;
        this.T1 = UIUtils.dip2Px(context, 44.0f);
        this.V1 = UIUtils.dip2Px(context, 50.0f);
        this.u2 = this.L1 - this.P3;
        this.N = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f060ebf);
        float f12 = this.h;
        if (f12 > 0.0f) {
            f3 = (this.x2 - f12) - Y4;
        } else {
            f3 = this.L1;
        }
        this.P1 = f3;
        if (!getDisableAsr()) {
            String string = C1740710vI2.LIZJ().getResources().getString(R.string.__res_0x7f113b5c);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            this.Q = string;
        }
        if (z) {
            this.f10445O = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f060ebf);
            this.P = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f060ebf);
            this.D = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.ConstTextInverse);
        }
        LIZIZ();
        this.v2 = this.P1 + this.V3;
        this.p2 = UIUtils.dip2Px(context, 28.0f);
        Matrix rotateCircleMatrix = getRotateCircleMatrix();
        float f13 = this.H1;
        float f14 = this.H3;
        rotateCircleMatrix.setTranslate(f13 - (f14 / 2.0f), this.P1 - (f14 / 2.0f));
        this.q4 = BitmapFactory.decodeResource(getResources(), R.drawable.__res_0x7f083212);
        this.r4 = BitmapFactory.decodeResource(getResources(), R.drawable.__res_0x7f08320f);
        this.s4 = BitmapFactory.decodeResource(getResources(), R.drawable.__res_0x7f083210);
        float f15 = this.p2;
        this.y1 = Math.max(f15, ((this.C1 - f15) - UIUtils.dip2Px(context, 60.0f)) - this.p2);
        this.H1 = Math.min(this.y2 - this.V1, this.C1 + this.p2 + UIUtils.dip2Px(context, 49.0f) + this.V1);
        this.G4 = UIUtils.dip2Px(context, 12.0f);
    }

    public final void LJIIJJI(float f, float f2) {
        Object objEvaluate = getArgbEvaluator().evaluate(f, Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f06002e)), Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.BGInput)));
        Intrinsics.checkNotNull(objEvaluate, "null cannot be cast to non-null type kotlin.Int");
        this.A = ((Integer) objEvaluate).intValue();
        Object objEvaluate2 = getArgbEvaluator().evaluate(f, Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.TextPrimary)), Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.ConstTextInverse)));
        Intrinsics.checkNotNull(objEvaluate2, "null cannot be cast to non-null type kotlin.Int");
        this.D = ((Integer) objEvaluate2).intValue();
        Object objEvaluate3 = getArgbEvaluator().evaluate(f, Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.TextPrimary)), Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.ConstTextInverse)));
        Intrinsics.checkNotNull(objEvaluate3, "null cannot be cast to non-null type kotlin.Int");
        this.E = ((Integer) objEvaluate3).intValue();
        Object objEvaluate4 = getArgbEvaluator().evaluate(f, Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.TextPrimary)), Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f06008e)));
        Intrinsics.checkNotNull(objEvaluate4, "null cannot be cast to non-null type kotlin.Int");
        this.F = ((Integer) objEvaluate4).intValue();
        Object objEvaluate5 = getArgbEvaluator().evaluate(f, Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.TextPrimary)), Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f060097)));
        Intrinsics.checkNotNull(objEvaluate5, "null cannot be cast to non-null type kotlin.Int");
        this.G = ((Integer) objEvaluate5).intValue();
        Object objEvaluate6 = getArgbEvaluator().evaluate(f, Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.TextPrimary)), Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f060096)));
        Intrinsics.checkNotNull(objEvaluate6, "null cannot be cast to non-null type kotlin.Int");
        this.H = ((Integer) objEvaluate6).intValue();
        Object objEvaluate7 = getArgbEvaluator().evaluate(f, Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.TextPrimary)), Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.ConstTextInverse)));
        Intrinsics.checkNotNull(objEvaluate7, "null cannot be cast to non-null type kotlin.Int");
        this.I = ((Integer) objEvaluate7).intValue();
        Object objEvaluate8 = getArgbEvaluator().evaluate(f, Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f060198)), Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f060ebf)));
        Intrinsics.checkNotNull(objEvaluate8, "null cannot be cast to non-null type kotlin.Int");
        this.f10445O = ((Integer) objEvaluate8).intValue();
        float f3 = this.T1;
        float f4 = this.V1;
        this.g2 = ((f3 - f4) * f) + f4;
        this.J4 = ((this.K4 - f2) * f) + f2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AudioRecordAnimView(Context context, AttributeSet attributeSet) throws Resources.NotFoundException {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = LazyKt__LazyJVMKt.lazy(AFLambdaS347S0000000_49.get$arr$(108));
        this.i = LazyKt__LazyJVMKt.lazy(AFLambdaS347S0000000_49.get$arr$(109));
        this.j = LazyKt__LazyJVMKt.lazy(AFLambdaS347S0000000_49.get$arr$(118));
        this.k = LazyKt__LazyJVMKt.lazy(AFLambdaS347S0000000_49.get$arr$(112));
        this.l = LazyKt__LazyJVMKt.lazy(AFLambdaS347S0000000_49.get$arr$(115));
        this.f10446m = LazyKt__LazyJVMKt.lazy(AFLambdaS347S0000000_49.get$arr$(114));
        this.n = LazyKt__LazyJVMKt.lazy(AFLambdaS347S0000000_49.get$arr$(116));
        this.o = LazyKt__LazyJVMKt.lazy(AFLambdaS347S0000000_49.get$arr$(117));
        this.p = LazyKt__LazyJVMKt.lazy(AFLambdaS347S0000000_49.get$arr$(113));
        this.q = LazyKt__LazyJVMKt.lazy(AFLambdaS347S0000000_49.get$arr$(107));
        this.r = LazyKt__LazyJVMKt.lazy(AFLambdaS333S0000000_35.get$arr$(162));
        this.u = LazyKt__LazyJVMKt.lazy((AudioRecordAnimView$whiteBarHeightList$2) new Function0<List<Pair<? extends Float, ? extends Integer>>>() { // from class: com.ss.android.ugc.aweme.im.business.chat.feature.audio.ui.AudioRecordAnimView$whiteBarHeightList$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ List<Pair<? extends Float, ? extends Integer>> invoke() {
                return new ArrayList();
            }
        });
        this.v = new ArrayList();
        this.w = new ArrayList();
        this.x = LazyKt__LazyJVMKt.lazy(AFLambdaS347S0000000_49.get$arr$(106));
        String string = C1740710vI2.LIZJ().getResources().getString(R.string.__res_0x7f113b5b);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        this.Q = string;
        String string2 = C1740710vI2.LIZJ().getResources().getString(R.string.__res_0x7f113b5d);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        this.R = string2;
        String string3 = C1740710vI2.LIZJ().getResources().getString(R.string.__res_0x7f113b5e);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        this.S = string3;
        String string4 = C1740710vI2.LIZJ().getResources().getString(R.string.__res_0x7f113b4b);
        Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
        this.T = string4;
        String string5 = C1740710vI2.LIZJ().getResources().getString(R.string.__res_0x7f113b69);
        Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
        this.U = string5;
        String string6 = C1740710vI2.LIZJ().getResources().getString(R.string.__res_0x7f113b66);
        Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
        this.V = string6;
        Context context2 = P4;
        this.o3 = UIUtils.dip2Px(context2, 56.0f);
        this.C3 = UIUtils.dip2Px(context2, 8.0f);
        this.G3 = UIUtils.dip2Px(context2, 32.0f);
        this.H3 = UIUtils.dip2Px(context2, 32.0f);
        this.P3 = UIUtils.dip2Px(context2, 76.0f);
        this.V3 = UIUtils.dip2Px(context2, 44.0f);
        this.b4 = R.color.__res_0x7f060ec1;
        this.o4 = new ArrayList();
        this.y4 = LazyKt__LazyJVMKt.lazy(AFLambdaS347S0000000_49.get$arr$(111));
        this.z4 = LazyKt__LazyJVMKt.lazy(AFLambdaS347S0000000_49.get$arr$(110));
        this.G4 = UIUtils.dip2Px(context2, 6.0f);
        this.H4 = UIUtils.dip2Px(context2, 12.0f);
        this.I4 = UIUtils.dip2Px(context2, 13.3f);
        this.J4 = UIUtils.sp2px(context2, 18.0f);
        this.K4 = UIUtils.sp2px(context2, 18.0f);
        this.L4 = UIUtils.sp2px(context2, 20.0f);
        this.M4 = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(409));
        this.N4 = LazyKt__LazyJVMKt.lazy(AFLambdaS346S0000000_48.get$arr$(225));
        this.O4 = true;
        Paint fillColorPaint = getFillColorPaint();
        fillColorPaint.setAntiAlias(true);
        fillColorPaint.setStyle(Paint.Style.FILL);
        Paint whiteBarPaint = getWhiteBarPaint();
        whiteBarPaint.setAntiAlias(true);
        whiteBarPaint.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.ConstTextInverse));
        whiteBarPaint.setStyle(Paint.Style.STROKE);
        whiteBarPaint.setStrokeWidth(UIUtils.dip2Px(context2, S4));
        whiteBarPaint.setStrokeCap(Paint.Cap.ROUND);
        Paint strokeRoundPaint = getStrokeRoundPaint();
        strokeRoundPaint.setAntiAlias(true);
        strokeRoundPaint.setStyle(Paint.Style.STROKE);
        strokeRoundPaint.setStrokeWidth(UIUtils.dip2Px(context2, 2.0f));
        strokeRoundPaint.setStrokeCap(Paint.Cap.ROUND);
        Paint textGrayPaint = getTextGrayPaint();
        textGrayPaint.setAntiAlias(true);
        textGrayPaint.setStyle(Paint.Style.FILL);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("yyyyyyyyyy ui ");
        sb.append(UIUtils.sp2px(context2, 14.0f));
        sb.append(" zoom ");
        Intrinsics.checkNotNullExpressionValue(getContext(), "getContext(...)");
        sb.append(ZoomUtils.LJI(r8, 14));
        IMLog.LIZ(StringBuilderCache.release(sb));
        textGrayPaint.setTextSize(UIUtils.sp2px(context2, 14.0f));
        textGrayPaint.setStrokeWidth(UIUtils.dip2Px(context2, 0.5f));
        textGrayPaint.setTextAlign(Paint.Align.CENTER);
        textGrayPaint.setTypeface(Typeface.DEFAULT_BOLD);
        Paint textRedPaint = getTextRedPaint();
        textRedPaint.setAntiAlias(true);
        textRedPaint.setStyle(Paint.Style.FILL);
        textRedPaint.setTextSize(UIUtils.sp2px(context2, 14.0f));
        textRedPaint.setStrokeWidth(UIUtils.dip2Px(context2, 0.5f));
        textRedPaint.setTextAlign(Paint.Align.CENTER);
        textRedPaint.setTypeface(Typeface.DEFAULT_BOLD);
        Paint textWhitePaint = getTextWhitePaint();
        textWhitePaint.setAntiAlias(true);
        textWhitePaint.setStyle(Paint.Style.FILL);
        textWhitePaint.setTextSize(UIUtils.sp2px(context2, 14.0f));
        textWhitePaint.setStrokeWidth(UIUtils.dip2Px(context2, 0.5f));
        textWhitePaint.setTextAlign(Paint.Align.LEFT);
        textWhitePaint.setTypeface(Typeface.DEFAULT_BOLD);
        textWhitePaint.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.ConstTextInverse));
        getConfirmASRIconPaint().setAntiAlias(true);
        Paint textCancelPaint = getTextCancelPaint();
        textCancelPaint.setAntiAlias(true);
        textCancelPaint.setStyle(Paint.Style.FILL);
        textCancelPaint.setTextSize(UIUtils.sp2px(context2, 12.0f));
        textCancelPaint.setStrokeWidth(UIUtils.dip2Px(context2, 0.5f));
        textCancelPaint.setTextAlign(Paint.Align.CENTER);
        Paint textGrayASRPaint = getTextGrayASRPaint();
        textGrayASRPaint.setAntiAlias(true);
        textGrayASRPaint.setStyle(Paint.Style.FILL);
        textGrayASRPaint.setStrokeWidth(UIUtils.dip2Px(context2, 0.5f));
        textGrayASRPaint.setTextAlign(Paint.Align.CENTER);
        textGrayASRPaint.setTypeface(Typeface.DEFAULT_BOLD);
        LIZJ(0, true);
        new LinearGradient(0.0f, 0.0f, UIUtils.dip2Px(context2, this.y2 / 12.0f), 0.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f06008e), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f06008e), Shader.TileMode.CLAMP);
        float f = 2;
        new LinearGradient(UIUtils.dip2Px(context2, this.y2 / 12.0f), 0.0f, UIUtils.dip2Px(context2, (this.y2 / 12.0f) * f), 0.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f060098), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f060097), Shader.TileMode.CLAMP);
        float fDip2Px = UIUtils.dip2Px(context2, (this.y2 / 12.0f) * f);
        float f2 = 3;
        new LinearGradient(fDip2Px, 0.0f, UIUtils.dip2Px(context2, (this.y2 / 12.0f) * f2), 0.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f060096), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f060095), Shader.TileMode.CLAMP);
        new LinearGradient(UIUtils.dip2Px(context2, (this.y2 / 12.0f) * f2), 0.0f, UIUtils.dip2Px(context2, (this.y2 / 12.0f) * 4), 0.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f060095), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.ConstTextInverse), Shader.TileMode.CLAMP);
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x0179  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJFF(android.view.View r14, android.view.MotionEvent r15, float r16, float r17, float r18, int r19, java.lang.String r20) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 1014
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.feature.audio.ui.AudioRecordAnimView.LJFF(android.view.View, android.view.MotionEvent, float, float, float, int, java.lang.String):void");
    }
}
