package com.ss.android.ugc.aweme.im.format.rips.audio;

import X.C0XNL;
import X.C1740710vI2;
import X.C1E5X;
import X.C559490LqC;
import Y.AUListenerS231S0100000_49;
import android.animation.Animator;
import android.animation.ArgbEvaluator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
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
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.ies.ugc.aha.util.hardware.Hardware;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.feature.audio.ui.AudioRecordBarNew;
import com.ss.android.ugc.aweme.im.business.chat.feature.audio.ui.AudioRecordIconNew;
import com.ss.android.ugc.aweme.im.format.rips.audio.FormatAudioRecordAnimView;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.xiaomi.camera.sdk.BuildConfig;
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
import kotlin.jvm.internal.AFLambdaS347S0000000_49;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import t.TimonTransmit;

/* loaded from: classes46.dex */
public final class FormatAudioRecordAnimView extends View {
    public static final int C3;
    public static final int G3;
    public static final Context H2;
    public static final float H3;
    public static final float P2;
    public static final float P3;
    public static final float T2;
    public static final int V2;
    public static final int o3;
    public int A;
    public int B;
    public int C;
    public final float C1;
    public final float C2;
    public int D;
    public String E;
    public String F;
    public float G;
    public final Lazy G2;
    public float H;
    public float H0;
    public final float H1;
    public float I;

    /* renamed from: J, reason: collision with root package name */
    public float f10597J;
    public float K;
    public float L;
    public float L0;
    public final int L1;
    public float M;
    public float N;

    /* renamed from: O, reason: collision with root package name */
    public float f10598O;
    public float P;
    public float P0;
    public boolean P1;
    public float Q;
    public float R;
    public float S;
    public float T;
    public View T1;
    public float U;
    public float V;
    public float V0;
    public C1E5X V1;
    public float W;
    public boolean a;
    public boolean b;
    public float b1;
    public int b2;
    public boolean c;
    public boolean d;
    public float e;
    public LinearGradient f;
    public LinearGradient g;
    public float g1;
    public final List<Runnable> g2;
    public LinearGradient h;
    public LinearGradient i;
    public final Lazy j;
    public final Lazy k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f10599m;
    public final Lazy n;
    public final Lazy o;
    public final Lazy p;
    public float p1;
    public float p2;
    public final Lazy q;
    public final Lazy r;
    public final Lazy s;

    /* renamed from: t, reason: collision with root package name */
    public int f10600t;
    public int u;
    public int u1;
    public final Lazy u2;
    public final Lazy v;
    public float v1;
    public final Lazy v2;
    public final List<Float> w;
    public final List<Float> x;
    public float x1;
    public final float x2;
    public final Lazy y;
    public float y1;
    public float y2;
    public int z;

    public final float getAudioBarHeight() {
        return this.y1;
    }

    public final float getBottomBarBottom() {
        return this.M;
    }

    public final float getBottomBarTop() {
        return this.K;
    }

    public final float getCircleASRConfirmRy() {
        return this.V;
    }

    public final float getCircleASRRx() {
        return this.Q;
    }

    public final float getCircleASRSendRx() {
        return this.T;
    }

    public final float getCircleCancelRx() {
        return this.R;
    }

    public final float getCircleRadiusGray() {
        return this.W;
    }

    public final float getCircleRadiusRed() {
        return this.H0;
    }

    public final float getCircleRy() {
        return this.U;
    }

    public final float getCircleVoiceSendRx() {
        return this.S;
    }

    public final boolean getHasOpenKeyboard() {
        return this.P1;
    }

    public final C1E5X getListener() {
        return this.V1;
    }

    public final float getPanelHeight() {
        return this.e;
    }

    public final float getUsableScreenHeight() {
        return this.b1;
    }

    private final Paint getConfirmASRIconPaint() {
        return (Paint) this.r.getValue();
    }

    private final boolean getEnableASRViewMemoryOpt() {
        return ((Boolean) this.G2.getValue()).booleanValue();
    }

    private final Paint getFillColorPaint() {
        return (Paint) this.j.getValue();
    }

    private final PorterDuffXfermode getMXfermode() {
        return (PorterDuffXfermode) this.s.getValue();
    }

    private final Paint getStrokeRoundPaint() {
        return (Paint) this.l.getValue();
    }

    private final Paint getTextCancelPaint() {
        return (Paint) this.q.getValue();
    }

    private final Paint getTextGrayASRPaint() {
        return (Paint) this.n.getValue();
    }

    private final Paint getTextGrayPaint() {
        return (Paint) this.f10599m.getValue();
    }

    private final Paint getTextRedPaint() {
        return (Paint) this.o.getValue();
    }

    private final Paint getTextWhitePaint() {
        return (Paint) this.p.getValue();
    }

    private final List<Pair<Float, Integer>> getWhiteBarHeightList() {
        return (List) this.v.getValue();
    }

    private final Paint getWhiteBarPaint() {
        return (Paint) this.k.getValue();
    }

    public final float getASRCircleBottomMargin() {
        return (this.b1 - this.U) - this.P0;
    }

    public final ArgbEvaluator getArgbEvaluator() {
        return (ArgbEvaluator) this.y.getValue();
    }

    public final LinearInterpolator getLinearInterpolator() {
        return (LinearInterpolator) this.v2.getValue();
    }

    public final Matrix getRotateCircleMatrix() {
        return (Matrix) this.u2.getValue();
    }

    private final String getVoiceTimeStr() {
        Long lLIZ;
        C1E5X c1e5x = this.V1;
        if (c1e5x != null && (lLIZ = c1e5x.LIZ()) != null) {
            long jLongValue = lLIZ.longValue() / 1000;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(jLongValue);
            sb.append('\"');
            return StringBuilderCache.release(sb);
        }
        return null;
    }

    static {
        Context contextLIZJ = C1740710vI2.LIZJ();
        H2 = contextLIZJ;
        contextLIZJ.getResources();
        P2 = UIUtils.dip2Px(contextLIZJ, 4.0f);
        T2 = UIUtils.dip2Px(contextLIZJ, 1.0f);
        V2 = 4;
        o3 = 3;
        C3 = 21;
        G3 = 52;
        H3 = UIUtils.dip2Px(contextLIZJ, 72.0f);
        UIUtils.dip2Px(contextLIZJ, 94.0f);
        UIUtils.dip2Px(contextLIZJ, 70.0f);
        UIUtils.dip2Px(contextLIZJ, 75.0f);
        P3 = UIUtils.dip2Px(contextLIZJ, 50.0f);
    }

    public final void LIZJ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.f10597J);
        sb.append(", ");
        sb.append(this.L);
        sb.append(", ");
        sb.append(this.K);
        sb.append(", ");
        sb.append(this.L);
        sb.append(", ");
        sb.append(this.d);
        IMLog.i(StringBuilderCache.release(sb));
        Runnable runnable = new Runnable() { // from class: X.1E5S
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                FormatAudioRecordAnimView formatAudioRecordAnimView = this.a;
                final int i = formatAudioRecordAnimView.z;
                final int i2 = formatAudioRecordAnimView.A;
                final int i3 = formatAudioRecordAnimView.B;
                final int i4 = formatAudioRecordAnimView.C;
                final int i5 = formatAudioRecordAnimView.D;
                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                final FormatAudioRecordAnimView formatAudioRecordAnimView2 = this.a;
                valueAnimatorOfFloat.setDuration(240L);
                valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: X.1E5R
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator it) {
                        Intrinsics.checkNotNullParameter(it, "it");
                        Object animatedValue = it.getAnimatedValue();
                        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                        float fFloatValue = ((Float) animatedValue).floatValue();
                        FormatAudioRecordAnimView formatAudioRecordAnimView3 = formatAudioRecordAnimView2;
                        Object objEvaluate = formatAudioRecordAnimView3.getArgbEvaluator().evaluate(fFloatValue, Integer.valueOf(i), Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(formatAudioRecordAnimView2.getContext(), R.color.__res_0x7f060ebf)));
                        Intrinsics.checkNotNull(objEvaluate, "null cannot be cast to non-null type kotlin.Int");
                        formatAudioRecordAnimView3.z = ((Integer) objEvaluate).intValue();
                        FormatAudioRecordAnimView formatAudioRecordAnimView4 = formatAudioRecordAnimView2;
                        ArgbEvaluator argbEvaluator = formatAudioRecordAnimView4.getArgbEvaluator();
                        Integer numValueOf = Integer.valueOf(i2);
                        Context context = formatAudioRecordAnimView2.getContext();
                        formatAudioRecordAnimView2.getClass();
                        Object objEvaluate2 = argbEvaluator.evaluate(fFloatValue, numValueOf, Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060ebf)));
                        Intrinsics.checkNotNull(objEvaluate2, "null cannot be cast to non-null type kotlin.Int");
                        formatAudioRecordAnimView4.A = ((Integer) objEvaluate2).intValue();
                        FormatAudioRecordAnimView formatAudioRecordAnimView5 = formatAudioRecordAnimView2;
                        ArgbEvaluator argbEvaluator2 = formatAudioRecordAnimView5.getArgbEvaluator();
                        Integer numValueOf2 = Integer.valueOf(i3);
                        Context context2 = formatAudioRecordAnimView2.getContext();
                        formatAudioRecordAnimView2.getClass();
                        Object objEvaluate3 = argbEvaluator2.evaluate(fFloatValue, numValueOf2, Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context2, R.color.__res_0x7f060ebf)));
                        Intrinsics.checkNotNull(objEvaluate3, "null cannot be cast to non-null type kotlin.Int");
                        formatAudioRecordAnimView5.B = ((Integer) objEvaluate3).intValue();
                        FormatAudioRecordAnimView formatAudioRecordAnimView6 = formatAudioRecordAnimView2;
                        ArgbEvaluator argbEvaluator3 = formatAudioRecordAnimView6.getArgbEvaluator();
                        Integer numValueOf3 = Integer.valueOf(i4);
                        Context context3 = formatAudioRecordAnimView2.getContext();
                        formatAudioRecordAnimView2.getClass();
                        Object objEvaluate4 = argbEvaluator3.evaluate(fFloatValue, numValueOf3, Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context3, R.color.__res_0x7f060ebf)));
                        Intrinsics.checkNotNull(objEvaluate4, "null cannot be cast to non-null type kotlin.Int");
                        formatAudioRecordAnimView6.C = ((Integer) objEvaluate4).intValue();
                        FormatAudioRecordAnimView formatAudioRecordAnimView7 = formatAudioRecordAnimView2;
                        Object objEvaluate5 = formatAudioRecordAnimView7.getArgbEvaluator().evaluate(fFloatValue, Integer.valueOf(i5), Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(formatAudioRecordAnimView2.getContext(), R.color.__res_0x7f060ebf)));
                        Intrinsics.checkNotNull(objEvaluate5, "null cannot be cast to non-null type kotlin.Int");
                        formatAudioRecordAnimView7.D = ((Integer) objEvaluate5).intValue();
                        FormatAudioRecordAnimView formatAudioRecordAnimView8 = formatAudioRecordAnimView2;
                        formatAudioRecordAnimView8.x1 = 1.0f - fFloatValue;
                        formatAudioRecordAnimView8.invalidate();
                    }
                });
                Intrinsics.checkNotNull(valueAnimatorOfFloat);
                TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new Animator.AnimatorListener() { // from class: X.1E5U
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
                        formatAudioRecordAnimView2.setCurRunningAnim(2);
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animator) {
                        Intrinsics.checkNotNullParameter(animator, "animator");
                        formatAudioRecordAnimView2.setVisibility(8);
                        formatAudioRecordAnimView2.setCurRunningAnim(0);
                    }
                });
                valueAnimatorOfFloat.start();
            }
        };
        if (this.b2 == 0) {
            runnable.run();
        } else {
            ((ArrayList) this.g2).add(runnable);
        }
    }

    public final void LIZLLL() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.d);
        sb.append(", ");
        sb.append(this.f10597J);
        sb.append(", ");
        sb.append(this.L);
        sb.append(", ");
        sb.append(this.K);
        sb.append(", ");
        sb.append(this.M);
        IMLog.i(StringBuilderCache.release(sb));
        if (!this.a) {
            return;
        }
        C1E5X c1e5x = this.V1;
        if (c1e5x != null) {
            c1e5x.stopRecord();
        }
        this.a = false;
    }

    public final void setAudioBarHeight(float f) {
        this.y1 = f;
    }

    public final void setBottomBarBottom(float f) {
        this.M = f;
    }

    public final void setBottomBarTop(float f) {
        this.K = f;
    }

    public final void setCircleASRConfirmRy(float f) {
        this.V = f;
    }

    public final void setCircleASRRx(float f) {
        this.Q = f;
    }

    public final void setCircleASRSendRx(float f) {
        this.T = f;
    }

    public final void setCircleCancelRx(float f) {
        this.R = f;
    }

    public final void setCircleRadiusGray(float f) {
        this.W = f;
    }

    public final void setCircleRadiusRed(float f) {
        this.H0 = f;
    }

    public final void setCircleRy(float f) {
        this.U = f;
    }

    public final void setCircleVoiceSendRx(float f) {
        this.S = f;
    }

    public final void setHasOpenKeyboard(boolean z) {
        this.P1 = z;
    }

    public final void setListener(C1E5X c1e5x) {
        this.V1 = c1e5x;
    }

    public final void setPanelHeight(float f) {
        this.e = f;
    }

    public final void setUsableScreenHeight(float f) {
        this.b1 = f;
    }

    @Override // android.view.View
    public final void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        IMLog.i(String.valueOf(z));
    }

    public final void setCurRunningAnim(int i) {
        this.b2 = i;
        if (i == 0 && (!this.g2.isEmpty())) {
            ((Runnable) ((ArrayList) this.g2).remove(0)).run();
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.for.ri.au.FormatAudioRecordAnimView", "com_ss_android_ugc_aweme_im_format_rips_audio_FormatAudioRecordAnimView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setCountDownFrom10s(long j) {
        IMLog.i(String.valueOf(j));
        if (this.a) {
            double d = j / 1000.0d;
            String string = C1740710vI2.LIZJ().getResources().getString(R.string.__res_0x7f113b5a, Integer.valueOf((int) Math.ceil(d)));
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            this.E = string;
            if (this.c) {
                String string2 = C1740710vI2.LIZJ().getResources().getString(R.string.__res_0x7f113b52, Integer.valueOf((int) Math.ceil(d)));
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                this.F = string2;
            } else {
                String string3 = C1740710vI2.LIZJ().getResources().getString(R.string.__res_0x7f113b5a, Integer.valueOf((int) Math.ceil(d)));
                Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                this.F = string3;
            }
            invalidate();
        }
    }

    public static void LIZ(FormatAudioRecordAnimView formatAudioRecordAnimView) {
        formatAudioRecordAnimView.getClass();
        Context context = H2;
        formatAudioRecordAnimView.g1 = UIUtils.getScreenWidth(context);
        formatAudioRecordAnimView.p1 = UIUtils.getStatusBarHeight(context);
        float fDip2Px = UIUtils.dip2Px(context, 34.0f);
        float fDip2Px2 = UIUtils.dip2Px(context, 8.0f);
        formatAudioRecordAnimView.H = fDip2Px2;
        float f = formatAudioRecordAnimView.g1;
        formatAudioRecordAnimView.I = f - fDip2Px2;
        float f2 = formatAudioRecordAnimView.b1;
        float f3 = f2 - formatAudioRecordAnimView.y1;
        float f4 = formatAudioRecordAnimView.e;
        formatAudioRecordAnimView.K = (f3 - f4) - fDip2Px;
        formatAudioRecordAnimView.M = ((f2 - formatAudioRecordAnimView.C1) - f4) - fDip2Px;
        formatAudioRecordAnimView.G = ((f2 - formatAudioRecordAnimView.H1) - f4) - fDip2Px;
        formatAudioRecordAnimView.N = (f * 0.75f) - UIUtils.dip2Px(context, 24.0f);
        formatAudioRecordAnimView.f10598O = (formatAudioRecordAnimView.g1 * 0.75f) + UIUtils.dip2Px(context, 24.0f);
        float f5 = formatAudioRecordAnimView.I - formatAudioRecordAnimView.H;
        int i = o3 + V2;
        int iDip2Px = (int) (f5 / UIUtils.dip2Px(context, i));
        int i2 = C3;
        int i3 = (iDip2Px - ((G3 + i2) / i)) - 1;
        formatAudioRecordAnimView.f10600t = i3;
        formatAudioRecordAnimView.u = i3 + (i2 / i);
        formatAudioRecordAnimView.p2 = formatAudioRecordAnimView.I - UIUtils.dip2Px(context, 38.0f);
        float f6 = formatAudioRecordAnimView.g1;
        float f7 = 0.5f * f6;
        formatAudioRecordAnimView.P = f7;
        formatAudioRecordAnimView.Q = f6 * 0.75f;
        formatAudioRecordAnimView.S = f7;
        formatAudioRecordAnimView.U = formatAudioRecordAnimView.K - H3;
        formatAudioRecordAnimView.W = UIUtils.dip2Px(context, 24.0f);
        formatAudioRecordAnimView.H0 = UIUtils.dip2Px(context, 30.0f);
        formatAudioRecordAnimView.V0 = formatAudioRecordAnimView.U - P3;
        formatAudioRecordAnimView.D = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(formatAudioRecordAnimView.getContext(), R.color.__res_0x7f060ebf);
    }

    public final void setVolumeLevel(float f) {
        float f2;
        IMLog.i(String.valueOf(f));
        if (this.b && this.a) {
            float f3 = this.v1 + f;
            this.v1 = f3;
            int i = this.u1 + 1;
            this.u1 = i;
            int i2 = 0;
            if (i == 7) {
                float f4 = f3 / 10.0f;
                if (f4 >= 0.0f && f4 < 0.2f) {
                    f4 = 0.0f;
                } else if (f4 >= 0.85f) {
                    f4 = 1.0f;
                }
                float fDip2Px = (UIUtils.dip2Px(H2, 20.0f) * f4) + P2;
                this.u1 = 0;
                this.v1 = 0.0f;
                if (getWhiteBarHeightList().size() >= this.u && getWhiteBarHeightList().size() > 0) {
                    getWhiteBarHeightList().remove(0);
                    ((ArrayList) this.w).remove(0);
                    ((ArrayList) this.x).remove(0);
                }
                List<Pair<Float, Integer>> whiteBarHeightList = getWhiteBarHeightList();
                float f5 = T2;
                whiteBarHeightList.add(new Pair<>(Float.valueOf(f5), Integer.valueOf((int) ((f5 / fDip2Px) * 255))));
                ((ArrayList) this.w).add(Float.valueOf(fDip2Px));
                ((ArrayList) this.x).add(Float.valueOf(0.0f));
                int size = getWhiteBarHeightList().size() - 1;
                if (size == 0) {
                    ((ArrayList) this.x).set(0, Float.valueOf(29.0f));
                } else {
                    List<Float> list = this.x;
                    ((ArrayList) list).set(size, Float.valueOf(((Number) ((ArrayList) list).get(size - 1)).floatValue() + V2 + o3));
                }
            }
            int size2 = getWhiteBarHeightList().size();
            if (size2 > this.f10600t) {
                Iterator<Integer> it = CollectionsKt__CollectionsKt.getIndices(this.x).iterator();
                while (it.hasNext()) {
                    int iNextInt = ((IntIterator) it).nextInt();
                    List<Float> list2 = this.x;
                    ((ArrayList) list2).set(iNextInt, Float.valueOf(((Number) ((ArrayList) list2).get(iNextInt)).floatValue() - ((o3 + V2) / 7)));
                }
            }
            int i3 = size2 - 1;
            int i4 = i3 - 6;
            if (i4 >= 0) {
                i2 = i4;
            }
            Iterator<Integer> it2 = new IntRange(i2, i3).iterator();
            while (it2.hasNext()) {
                int iNextInt2 = ((IntIterator) it2).nextInt();
                float fFloatValue = ((Number) ((ArrayList) this.w).get(iNextInt2)).floatValue();
                float f6 = (((i3 - iNextInt2) * 20 * 7) + (this.u1 * 20)) * 2;
                if (f6 > 1000.0f) {
                    f2 = 1.0f;
                } else {
                    f2 = f6 / 1000;
                }
                double d = f2 - 1.0d;
                float f7 = T2;
                float f8 = ((fFloatValue - f7) * ((((float) (d * d)) * ((float) (((r11 + 2.0f) * d) + 2.0f))) + 1)) + f7;
                int i5 = (int) ((f8 / fFloatValue) * 255);
                if (i5 > 255) {
                    i5 = 255;
                }
                getWhiteBarHeightList().set(iNextInt2, new Pair<>(Float.valueOf(f8), Integer.valueOf(i5)));
            }
            invalidate();
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        String voiceTimeStr;
        LinearGradient linearGradient;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        float f = this.b1;
        float f2 = this.e;
        float f3 = (f * 0.5f) - f2;
        float f4 = (f * 1.0f) - f2;
        float f5 = this.g1;
        Paint paint = new Paint();
        paint.setAlpha((int) (this.x1 * 255));
        paint.setStyle(Paint.Style.FILL);
        paint.setAntiAlias(true);
        paint.setShader(new LinearGradient(0.0f, f3, 0.0f, f4, new int[]{GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f060ebf), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.BGPrimary), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.BGPrimary)}, new float[]{0.0f, 0.45f, 1.0f}, Shader.TileMode.CLAMP));
        canvas.drawRect(0.0f, f3, f5, f4, paint);
        int iSaveLayer = canvas.saveLayer(0.0f, 0.0f, this.g1 * 1.0f, this.b1 * 1.0f, null);
        RectF rectF = new RectF(this.f10597J, this.K, this.L, this.M);
        Context context = H2;
        float fDip2Px = UIUtils.dip2Px(context, 24.0f);
        float fDip2Px2 = UIUtils.dip2Px(context, 24.0f);
        Paint fillColorPaint = getFillColorPaint();
        fillColorPaint.setColor(this.z);
        canvas.drawRoundRect(rectF, fDip2Px, fDip2Px2, fillColorPaint);
        int size = getWhiteBarHeightList().size() - this.f10600t;
        Iterator<Integer> it = CollectionsKt__CollectionsKt.getIndices(getWhiteBarHeightList()).iterator();
        while (it.hasNext()) {
            int iNextInt = ((IntIterator) it).nextInt();
            float fDip2Px3 = UIUtils.dip2Px(H2, ((Number) ((ArrayList) this.x).get(iNextInt)).floatValue() + (V2 / 2));
            float f6 = 2;
            float fFloatValue = this.G - (getWhiteBarHeightList().get(iNextInt).getFirst().floatValue() / f6);
            float fFloatValue2 = this.G + (getWhiteBarHeightList().get(iNextInt).getFirst().floatValue() / f6);
            Paint whiteBarPaint = getWhiteBarPaint();
            whiteBarPaint.setAlpha(getWhiteBarHeightList().get(iNextInt).getSecond().intValue());
            int i = size - iNextInt;
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            linearGradient = null;
                        } else {
                            linearGradient = this.f;
                        }
                    } else {
                        linearGradient = this.g;
                    }
                } else {
                    linearGradient = this.h;
                }
            } else {
                linearGradient = this.i;
            }
            whiteBarPaint.setShader(linearGradient);
            canvas.drawLine(fDip2Px3, fFloatValue, fDip2Px3, fFloatValue2, whiteBarPaint);
        }
        if (this.a && this.L >= this.p2 && (voiceTimeStr = getVoiceTimeStr()) != null) {
            float f7 = 2;
            canvas.drawText(voiceTimeStr, this.p2, ((this.K + this.M) / f7) + (Math.abs(getTextWhitePaint().ascent() + getTextWhitePaint().descent()) / f7), getTextWhitePaint());
        }
        canvas.restoreToCount(iSaveLayer);
        float f8 = this.P;
        float f9 = this.U;
        float f10 = this.L0;
        Paint fillColorPaint2 = getFillColorPaint();
        fillColorPaint2.setColor(this.A);
        canvas.drawCircle(f8, f9, f10, fillColorPaint2);
        float f11 = this.P;
        float f12 = this.x2;
        float f13 = this.U;
        Paint strokeRoundPaint = getStrokeRoundPaint();
        strokeRoundPaint.setColor(this.B);
        canvas.drawLine(f11 - f12, f13 - f12, f11 + f12, f13 + f12, strokeRoundPaint);
        float f14 = this.P;
        float f15 = this.x2;
        float f16 = this.U;
        Paint strokeRoundPaint2 = getStrokeRoundPaint();
        strokeRoundPaint2.setColor(this.B);
        canvas.drawLine(f14 - f15, f16 + f15, f14 + f15, f16 - f15, strokeRoundPaint2);
        String str = this.E;
        float f17 = this.g1 * 0.5f;
        float f18 = this.V0;
        Paint textGrayPaint = getTextGrayPaint();
        textGrayPaint.setColor(this.C);
        canvas.drawText(str, f17, f18, textGrayPaint);
        String str2 = this.F;
        float f19 = this.g1 * 0.5f;
        float f20 = this.V0;
        Paint textRedPaint = getTextRedPaint();
        textRedPaint.setColor(this.D);
        canvas.drawText(str2, f19, f20, textRedPaint);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FormatAudioRecordAnimView(Context context, AttributeSet attributeSet) throws Resources.NotFoundException {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.j = LazyKt__LazyJVMKt.lazy(AFLambdaS347S0000000_49.get$arr$(BuildConfig.VERSION_CODE));
        this.k = LazyKt__LazyJVMKt.lazy(AFLambdaS347S0000000_49.get$arr$(130));
        this.l = LazyKt__LazyJVMKt.lazy(AFLambdaS347S0000000_49.get$arr$(124));
        this.f10599m = LazyKt__LazyJVMKt.lazy(AFLambdaS347S0000000_49.get$arr$(NitaOptAB.OPEN_ALL));
        this.n = LazyKt__LazyJVMKt.lazy(AFLambdaS347S0000000_49.get$arr$(126));
        this.o = LazyKt__LazyJVMKt.lazy(AFLambdaS347S0000000_49.get$arr$(128));
        this.p = LazyKt__LazyJVMKt.lazy(AFLambdaS347S0000000_49.get$arr$(129));
        this.q = LazyKt__LazyJVMKt.lazy(AFLambdaS347S0000000_49.get$arr$(125));
        this.r = LazyKt__LazyJVMKt.lazy(AFLambdaS347S0000000_49.get$arr$(120));
        this.s = LazyKt__LazyJVMKt.lazy(AFLambdaS333S0000000_35.get$arr$(164));
        this.v = LazyKt__LazyJVMKt.lazy((FormatAudioRecordAnimView$whiteBarHeightList$2) new Function0<List<Pair<? extends Float, ? extends Integer>>>() { // from class: com.ss.android.ugc.aweme.im.format.rips.audio.FormatAudioRecordAnimView$whiteBarHeightList$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ List<Pair<? extends Float, ? extends Integer>> invoke() {
                return new ArrayList();
            }
        });
        this.w = new ArrayList();
        this.x = new ArrayList();
        this.y = LazyKt__LazyJVMKt.lazy(AFLambdaS347S0000000_49.get$arr$(119));
        String string = C1740710vI2.LIZJ().getResources().getString(R.string.__res_0x7f113b5b);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        this.E = string;
        String string2 = C1740710vI2.LIZJ().getResources().getString(R.string.__res_0x7f113b5d);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        this.F = string2;
        Intrinsics.checkNotNullExpressionValue(C1740710vI2.LIZJ().getResources().getString(R.string.__res_0x7f113b5e), "getString(...)");
        Intrinsics.checkNotNullExpressionValue(C1740710vI2.LIZJ().getResources().getString(R.string.__res_0x7f113b4b), "getString(...)");
        Intrinsics.checkNotNullExpressionValue(C1740710vI2.LIZJ().getResources().getString(R.string.__res_0x7f113b69), "getString(...)");
        Intrinsics.checkNotNullExpressionValue(C1740710vI2.LIZJ().getResources().getString(R.string.__res_0x7f113b66), "getString(...)");
        Context context2 = H2;
        this.y1 = UIUtils.dip2Px(context2, 56.0f);
        this.C1 = UIUtils.dip2Px(context2, 8.0f);
        this.H1 = UIUtils.dip2Px(context2, 32.0f);
        UIUtils.dip2Px(context2, 32.0f);
        UIUtils.dip2Px(context2, 76.0f);
        UIUtils.dip2Px(context2, 44.0f);
        this.L1 = R.color.__res_0x7f060ec1;
        this.g2 = new ArrayList();
        this.u2 = LazyKt__LazyJVMKt.lazy(AFLambdaS347S0000000_49.get$arr$(123));
        this.v2 = LazyKt__LazyJVMKt.lazy(AFLambdaS347S0000000_49.get$arr$(122));
        this.x2 = UIUtils.dip2Px(context2, 6.0f);
        UIUtils.dip2Px(context2, 12.0f);
        UIUtils.dip2Px(context2, 13.3f);
        this.y2 = UIUtils.sp2px(context2, 18.0f);
        this.C2 = UIUtils.sp2px(context2, 18.0f);
        UIUtils.sp2px(context2, 20.0f);
        this.G2 = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(411));
        Paint fillColorPaint = getFillColorPaint();
        fillColorPaint.setAntiAlias(true);
        fillColorPaint.setStyle(Paint.Style.FILL);
        Paint whiteBarPaint = getWhiteBarPaint();
        whiteBarPaint.setAntiAlias(true);
        whiteBarPaint.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.ConstTextInverse));
        whiteBarPaint.setStyle(Paint.Style.STROKE);
        whiteBarPaint.setStrokeWidth(UIUtils.dip2Px(context2, V2));
        whiteBarPaint.setStrokeCap(Paint.Cap.ROUND);
        whiteBarPaint.setXfermode(getMXfermode());
        Paint strokeRoundPaint = getStrokeRoundPaint();
        strokeRoundPaint.setAntiAlias(true);
        strokeRoundPaint.setStyle(Paint.Style.STROKE);
        strokeRoundPaint.setStrokeWidth(UIUtils.dip2Px(context2, 2.0f));
        strokeRoundPaint.setStrokeCap(Paint.Cap.ROUND);
        Paint textGrayPaint = getTextGrayPaint();
        textGrayPaint.setAntiAlias(true);
        textGrayPaint.setStyle(Paint.Style.FILL);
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
        LIZ(this);
        this.f = new LinearGradient(0.0f, 0.0f, UIUtils.dip2Px(context2, this.g1 / 12.0f), 0.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f06008e), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f06008e), Shader.TileMode.CLAMP);
        float f = 2;
        this.g = new LinearGradient(UIUtils.dip2Px(context2, this.g1 / 12.0f), 0.0f, UIUtils.dip2Px(context2, (this.g1 / 12.0f) * f), 0.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f060098), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f060097), Shader.TileMode.CLAMP);
        float f2 = 3;
        this.h = new LinearGradient(UIUtils.dip2Px(context2, (this.g1 / 12.0f) * f), 0.0f, UIUtils.dip2Px(context2, (this.g1 / 12.0f) * f2), 0.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f060096), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f060095), Shader.TileMode.CLAMP);
        this.i = new LinearGradient(UIUtils.dip2Px(context2, (this.g1 / 12.0f) * f2), 0.0f, UIUtils.dip2Px(context2, (this.g1 / 12.0f) * 4), 0.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f060095), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.ConstTextInverse), Shader.TileMode.CLAMP);
    }

    public final void LIZIZ(View view, MotionEvent ev, float f, float f2, float f3, int i) {
        String str;
        boolean z;
        final ValueAnimator valueAnimatorOfFloat;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(ev, "ev");
        IMLog.i(String.valueOf(this.e));
        final boolean z2 = false;
        if (this.e != f3 || i != this.b1) {
            this.e = f3;
            this.b1 = i;
            LIZ(this);
        }
        float x = ev.getX() + f;
        float y = (ev.getY() + f2) - this.p1;
        int action = ev.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action != 2) {
                    if (action == 3) {
                        this.T1 = null;
                        IMLog.i("action cancel");
                        if (this.a) {
                            LIZLLL();
                            LIZJ();
                            return;
                        }
                        return;
                    }
                    return;
                }
                if (!this.a) {
                    return;
                }
                float f4 = this.U + (this.W / 2);
                if (y <= f4) {
                    z = true;
                } else {
                    z = false;
                }
                this.d = z;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(x);
                sb.append(", ");
                sb.append(y);
                sb.append(", ");
                sb.append(this.f10597J);
                sb.append(", ");
                sb.append(this.L);
                sb.append(", ");
                sb.append(this.K);
                sb.append(", ");
                sb.append(this.M);
                sb.append(", panelHeight: ");
                sb.append(this.e);
                sb.append(" isSlideOutRelease: ");
                sb.append(this.d);
                sb.append(", isSlideOutConfirmASR: ");
                sb.append(false);
                sb.append(", pointY: ");
                sb.append(f4);
                IMLog.i(StringBuilderCache.release(sb));
                if (y < f4 && !this.c) {
                    final int i2 = this.z;
                    final float f5 = this.y2;
                    valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    valueAnimatorOfFloat.setDuration(120L);
                    valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: X.1E5Q
                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                        public final void onAnimationUpdate(ValueAnimator it) {
                            int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
                            Intrinsics.checkNotNullParameter(it, "it");
                            Object animatedValue = it.getAnimatedValue();
                            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                            float fFloatValue = ((Float) animatedValue).floatValue();
                            FormatAudioRecordAnimView formatAudioRecordAnimView = this.a;
                            ArgbEvaluator argbEvaluator = formatAudioRecordAnimView.getArgbEvaluator();
                            if (z2) {
                                iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = i2;
                            } else {
                                iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.a.getContext(), this.a.L1);
                            }
                            Object objEvaluate = argbEvaluator.evaluate(fFloatValue, Integer.valueOf(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2), Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.a.getContext(), R.color.__res_0x7f060ebc)));
                            Intrinsics.checkNotNull(objEvaluate, "null cannot be cast to non-null type kotlin.Int");
                            formatAudioRecordAnimView.z = ((Integer) objEvaluate).intValue();
                            FormatAudioRecordAnimView formatAudioRecordAnimView2 = this.a;
                            ArgbEvaluator argbEvaluator2 = formatAudioRecordAnimView2.getArgbEvaluator();
                            Context context = this.a.getContext();
                            this.a.getClass();
                            Object objEvaluate2 = argbEvaluator2.evaluate(fFloatValue, Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.BGInput)), Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.a.getContext(), R.color.__res_0x7f060ebc)));
                            Intrinsics.checkNotNull(objEvaluate2, "null cannot be cast to non-null type kotlin.Int");
                            formatAudioRecordAnimView2.A = ((Integer) objEvaluate2).intValue();
                            FormatAudioRecordAnimView formatAudioRecordAnimView3 = this.a;
                            ArgbEvaluator argbEvaluator3 = formatAudioRecordAnimView3.getArgbEvaluator();
                            Context context2 = this.a.getContext();
                            this.a.getClass();
                            Object objEvaluate3 = argbEvaluator3.evaluate(fFloatValue, Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context2, R.color.TextPrimary)), Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.a.getContext(), R.color.ConstTextInverse)));
                            Intrinsics.checkNotNull(objEvaluate3, "null cannot be cast to non-null type kotlin.Int");
                            formatAudioRecordAnimView3.B = ((Integer) objEvaluate3).intValue();
                            if (!z2) {
                                FormatAudioRecordAnimView formatAudioRecordAnimView4 = this.a;
                                ArgbEvaluator argbEvaluator4 = formatAudioRecordAnimView4.getArgbEvaluator();
                                Context context3 = this.a.getContext();
                                this.a.getClass();
                                Object objEvaluate4 = argbEvaluator4.evaluate(fFloatValue, Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context3, R.color.__res_0x7f060198)), Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.a.getContext(), R.color.__res_0x7f060ebf)));
                                Intrinsics.checkNotNull(objEvaluate4, "null cannot be cast to non-null type kotlin.Int");
                                formatAudioRecordAnimView4.C = ((Integer) objEvaluate4).intValue();
                            }
                            FormatAudioRecordAnimView formatAudioRecordAnimView5 = this.a;
                            Object objEvaluate5 = formatAudioRecordAnimView5.getArgbEvaluator().evaluate(fFloatValue, Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.a.getContext(), R.color.__res_0x7f060ebf)), Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.a.getContext(), R.color.__res_0x7f060ebc)));
                            Intrinsics.checkNotNull(objEvaluate5, "null cannot be cast to non-null type kotlin.Int");
                            formatAudioRecordAnimView5.D = ((Integer) objEvaluate5).intValue();
                            FormatAudioRecordAnimView formatAudioRecordAnimView6 = this.a;
                            formatAudioRecordAnimView6.L0 = ((formatAudioRecordAnimView6.getCircleRadiusRed() - this.a.getCircleRadiusGray()) * fFloatValue) + this.a.getCircleRadiusGray();
                            if (z2) {
                                FormatAudioRecordAnimView formatAudioRecordAnimView7 = this.a;
                                float f6 = f5;
                                Object objEvaluate6 = formatAudioRecordAnimView7.getArgbEvaluator().evaluate(fFloatValue, Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(formatAudioRecordAnimView7.getContext(), R.color.__res_0x7f06002e)), Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(formatAudioRecordAnimView7.getContext(), R.color.BGInput)));
                                Intrinsics.checkNotNull(objEvaluate6, "null cannot be cast to non-null type kotlin.Int");
                                ((Integer) objEvaluate6).intValue();
                                formatAudioRecordAnimView7.getClass();
                                Object objEvaluate7 = formatAudioRecordAnimView7.getArgbEvaluator().evaluate(fFloatValue, Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(formatAudioRecordAnimView7.getContext(), R.color.TextPrimary)), Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(formatAudioRecordAnimView7.getContext(), R.color.ConstTextInverse)));
                                Intrinsics.checkNotNull(objEvaluate7, "null cannot be cast to non-null type kotlin.Int");
                                ((Integer) objEvaluate7).intValue();
                                Object objEvaluate8 = formatAudioRecordAnimView7.getArgbEvaluator().evaluate(fFloatValue, Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(formatAudioRecordAnimView7.getContext(), R.color.TextPrimary)), Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(formatAudioRecordAnimView7.getContext(), R.color.ConstTextInverse)));
                                Intrinsics.checkNotNull(objEvaluate8, "null cannot be cast to non-null type kotlin.Int");
                                ((Integer) objEvaluate8).intValue();
                                formatAudioRecordAnimView7.getClass();
                                Object objEvaluate9 = formatAudioRecordAnimView7.getArgbEvaluator().evaluate(fFloatValue, Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(formatAudioRecordAnimView7.getContext(), R.color.TextPrimary)), Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(formatAudioRecordAnimView7.getContext(), R.color.__res_0x7f06008e)));
                                Intrinsics.checkNotNull(objEvaluate9, "null cannot be cast to non-null type kotlin.Int");
                                ((Integer) objEvaluate9).intValue();
                                formatAudioRecordAnimView7.getClass();
                                Object objEvaluate10 = formatAudioRecordAnimView7.getArgbEvaluator().evaluate(fFloatValue, Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(formatAudioRecordAnimView7.getContext(), R.color.TextPrimary)), Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(formatAudioRecordAnimView7.getContext(), R.color.__res_0x7f060097)));
                                Intrinsics.checkNotNull(objEvaluate10, "null cannot be cast to non-null type kotlin.Int");
                                ((Integer) objEvaluate10).intValue();
                                formatAudioRecordAnimView7.getClass();
                                Object objEvaluate11 = formatAudioRecordAnimView7.getArgbEvaluator().evaluate(fFloatValue, Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(formatAudioRecordAnimView7.getContext(), R.color.TextPrimary)), Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(formatAudioRecordAnimView7.getContext(), R.color.__res_0x7f060096)));
                                Intrinsics.checkNotNull(objEvaluate11, "null cannot be cast to non-null type kotlin.Int");
                                ((Integer) objEvaluate11).intValue();
                                formatAudioRecordAnimView7.getClass();
                                Object objEvaluate12 = formatAudioRecordAnimView7.getArgbEvaluator().evaluate(fFloatValue, Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(formatAudioRecordAnimView7.getContext(), R.color.TextPrimary)), Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(formatAudioRecordAnimView7.getContext(), R.color.ConstTextInverse)));
                                Intrinsics.checkNotNull(objEvaluate12, "null cannot be cast to non-null type kotlin.Int");
                                ((Integer) objEvaluate12).intValue();
                                formatAudioRecordAnimView7.getClass();
                                Object objEvaluate13 = formatAudioRecordAnimView7.getArgbEvaluator().evaluate(fFloatValue, Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(formatAudioRecordAnimView7.getContext(), R.color.__res_0x7f060198)), Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(formatAudioRecordAnimView7.getContext(), R.color.__res_0x7f060ebf)));
                                Intrinsics.checkNotNull(objEvaluate13, "null cannot be cast to non-null type kotlin.Int");
                                ((Integer) objEvaluate13).intValue();
                                formatAudioRecordAnimView7.getClass();
                                float f7 = formatAudioRecordAnimView7.W;
                                float f8 = formatAudioRecordAnimView7.H0;
                                formatAudioRecordAnimView7.P0 = ((f7 - f8) * fFloatValue) + f8;
                                formatAudioRecordAnimView7.y2 = ((formatAudioRecordAnimView7.C2 - f6) * fFloatValue) + f6;
                            }
                            this.a.invalidate();
                        }
                    });
                    Intrinsics.checkNotNull(valueAnimatorOfFloat);
                    TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new Animator.AnimatorListener() { // from class: X.1E5V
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
                            this.a.setCurRunningAnim(0);
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationStart(Animator animator) {
                            Intrinsics.checkNotNullParameter(animator, "animator");
                            this.a.setCurRunningAnim(3);
                        }
                    });
                    this.c = true;
                } else {
                    if (y < f4 || !this.c) {
                        return;
                    }
                    valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    valueAnimatorOfFloat.setDuration(120L);
                    valueAnimatorOfFloat.addUpdateListener(new AUListenerS231S0100000_49(this, 15));
                    Intrinsics.checkNotNull(valueAnimatorOfFloat);
                    TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new Animator.AnimatorListener() { // from class: X.1E5W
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
                            this.a.setCurRunningAnim(0);
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationStart(Animator animator) {
                            Intrinsics.checkNotNullParameter(animator, "animator");
                            this.a.setCurRunningAnim(4);
                        }
                    });
                    this.c = false;
                }
                if (this.b2 == 0) {
                    valueAnimatorOfFloat.start();
                    return;
                }
                ((ArrayList) this.g2).add(new Runnable() { // from class: X.0lHf
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        valueAnimatorOfFloat.start();
                    }
                });
                return;
            }
            this.T1 = null;
            IMLog.i("action up");
            if (!this.a) {
                return;
            }
            LIZLLL();
            LIZJ();
            return;
        }
        this.T1 = view;
        if (this.a) {
            return;
        }
        this.d = false;
        this.c = false;
        getWhiteBarHeightList().clear();
        ((ArrayList) this.x).clear();
        ((ArrayList) this.w).clear();
        String string = C1740710vI2.LIZJ().getResources().getString(R.string.__res_0x7f113b5b);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        this.E = string;
        String string2 = C1740710vI2.LIZJ().getResources().getString(R.string.__res_0x7f113b5d);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        this.F = string2;
        this.u1 = 0;
        this.v1 = 0.0f;
        this.x1 = 0.0f;
        AhaUtil.Companion.getClass();
        Hardware.LIZ.vibrate().getClass();
        C559490LqC.LIZIZ(20L);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(this.f10597J);
        sb2.append(", ");
        sb2.append(this.L);
        sb2.append(", ");
        sb2.append(this.K);
        sb2.append(", ");
        sb2.append(this.L);
        sb2.append(", ");
        sb2.append(this.d);
        sb2.append(", ");
        sb2.append(false);
        IMLog.i(StringBuilderCache.release(sb2));
        final ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat2.setDuration(240L);
        valueAnimatorOfFloat2.addUpdateListener(new AUListenerS231S0100000_49(this, 16));
        Intrinsics.checkNotNull(valueAnimatorOfFloat2);
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat2, new Animator.AnimatorListener() { // from class: X.1E5T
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
                FormatAudioRecordAnimView formatAudioRecordAnimView = this.a;
                formatAudioRecordAnimView.b = true;
                formatAudioRecordAnimView.setCurRunningAnim(0);
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
                this.a.setVisibility(0);
                this.a.setCurRunningAnim(1);
            }
        });
        if (this.b2 == 0) {
            valueAnimatorOfFloat2.start();
        } else {
            ((ArrayList) this.g2).add(new Runnable() { // from class: X.0lJM
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    valueAnimatorOfFloat2.start();
                }
            });
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(this.d);
        sb3.append(", ");
        sb3.append(this.f10597J);
        sb3.append(", ");
        sb3.append(this.L);
        sb3.append(", ");
        sb3.append(this.K);
        sb3.append(", ");
        sb3.append(this.M);
        IMLog.i(StringBuilderCache.release(sb3));
        if (this.a) {
            return;
        }
        this.a = true;
        C1E5X c1e5x = this.V1;
        if (c1e5x == null) {
            return;
        }
        View view2 = this.T1;
        if (view2 instanceof AudioRecordIconNew) {
            str = "bpea-im_audio_icon_new_start";
        } else if (view2 instanceof AudioRecordBarNew) {
            str = "bpea-im_audio_bar_new_start";
        } else {
            str = "";
        }
        c1e5x.LIZIZ(str);
    }
}
