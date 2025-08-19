package com.ss.android.ugc.aweme.comment.audiocomment.keyboard;

import X.C0XNL;
import X.C559490LqC;
import X.InterfaceC1390840mBj;
import X.RunnableC1069700dpl;
import Y.AUListenerS213S0100000_29;
import android.animation.Animator;
import android.animation.ArgbEvaluator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.ies.ugc.aha.util.hardware.Hardware;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.audiocomment.keyboard.AudioRecordAnimView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import t.TimonTransmit;

/* loaded from: classes24.dex */
public final class AudioRecordAnimView extends View {
    public final float A;
    public int B;
    public final RectF C;
    public int C1;
    public final float D;
    public final float E;
    public final float F;
    public final float G;
    public final float H;
    public float H0;
    public float H1;
    public int I;

    /* renamed from: J, reason: collision with root package name */
    public int f8962J;
    public final float K;
    public final List<Float> L;
    public int L0;
    public float L1;
    public final List<Float> M;
    public final Lazy N;

    /* renamed from: O, reason: collision with root package name */
    public LinearGradient f8963O;
    public LinearGradient P;
    public int P0;
    public final int P1;
    public LinearGradient Q;
    public LinearGradient R;
    public final float S;
    public final float T;
    public View T1;
    public final float U;
    public float V;
    public final float V0;
    public InterfaceC1390840mBj V1;
    public float W;
    public boolean a;
    public boolean b;
    public String b1;
    public int b2;
    public boolean c;
    public boolean d;
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;
    public String g1;
    public final List<Runnable> g2;
    public final Lazy h;
    public final Lazy i;
    public final Lazy j;
    public final Lazy k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f8964m;
    public final float n;
    public final float o;
    public float p;
    public float p1;
    public final float q;
    public final float r;
    public final float s;

    /* renamed from: t, reason: collision with root package name */
    public float f8965t;
    public float u;
    public int u1;
    public float v;
    public int v1;
    public float w;
    public float x;
    public float x1;
    public float y;
    public final float y1;
    public final float z;

    public final InterfaceC1390840mBj getListener() {
        return this.V1;
    }

    private final ArgbEvaluator getArgbEvaluator() {
        return (ArgbEvaluator) this.f8964m.getValue();
    }

    private final Paint getBgPaint() {
        return (Paint) this.e.getValue();
    }

    private final Paint getFillColorPaint() {
        return (Paint) this.f.getValue();
    }

    private final PorterDuffXfermode getMXfermode() {
        return (PorterDuffXfermode) this.l.getValue();
    }

    private final Paint getStrokeRoundPaint() {
        return (Paint) this.h.getValue();
    }

    private final Paint getTextGrayPaint() {
        return (Paint) this.i.getValue();
    }

    private final Paint getTextRedPaint() {
        return (Paint) this.j.getValue();
    }

    private final Paint getTextWhitePaint() {
        return (Paint) this.k.getValue();
    }

    private final List<Pair<Float, Integer>> getVoiceWaveOnScreenHeightList() {
        return (List) this.N.getValue();
    }

    private final Paint getWhiteBarPaint() {
        return (Paint) this.g.getValue();
    }

    public final void LIZJ() {
        if (!this.a) {
            return;
        }
        InterfaceC1390840mBj interfaceC1390840mBj = this.V1;
        if (interfaceC1390840mBj != null) {
            interfaceC1390840mBj.LIZJ(this.d);
        }
        this.a = false;
    }

    private final String getVoiceTimeStr() {
        Long lLIZ;
        InterfaceC1390840mBj interfaceC1390840mBj = this.V1;
        if (interfaceC1390840mBj != null && (lLIZ = interfaceC1390840mBj.LIZ()) != null) {
            long jLongValue = lLIZ.longValue() / 1000;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(jLongValue);
            sb.append('\"');
            return StringBuilderCache.release(sb);
        }
        return null;
    }

    public final void LIZ() {
        float f = this.n;
        float f2 = this.s;
        float f3 = f - f2;
        this.f8965t = f3;
        float f4 = this.p;
        float f5 = this.q;
        float f6 = (f4 - f5) - this.r;
        this.v = f6;
        this.x = f6 + f5;
        this.y = (f5 / 2) + f6;
        float f7 = f3 - f2;
        float f8 = this.G;
        float f9 = (f7 - f8) - this.H;
        float f10 = this.K;
        int i = ((int) (f9 / f10)) - 1;
        this.I = i;
        this.f8962J = i + ((int) (f8 / f10));
        this.x1 = f3 - this.y1;
        this.V = f * 0.5f;
        float f11 = f6 - this.S;
        this.W = f11;
        this.p1 = f11 - this.V0;
        this.v1 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f0603ed);
        getBgPaint().setShader(new LinearGradient(0.0f, 0.0f, 0.0f, this.p * 1.0f, new int[]{GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f0603ed), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.BGReverse), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.BGReverse)}, new float[]{0.0f, 0.7f, 1.0f}, Shader.TileMode.CLAMP));
    }

    public final void setListener(InterfaceC1390840mBj interfaceC1390840mBj) {
        this.V1 = interfaceC1390840mBj;
    }

    @Override // android.view.View
    public final void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        if (!z && this.a) {
            this.c = true;
            this.d = true;
            LIZJ();
            clearAnimation();
            setVisibility(8);
            invalidate();
        }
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com4.aud5.ke.AudioRecordAnimView", "com_ss_android_ugc_aweme_comment_audiocomment_keyboard_AudioRecordAnimView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setCountDownFrom10s(long j) {
        if (this.a) {
            String str = String.format("即将完成 %ds", Arrays.copyOf(new Object[]{Integer.valueOf((int) Math.ceil(j / 1000.0d))}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            this.b1 = str;
            this.g1 = str;
            invalidate();
        }
    }

    public final void setBgColorWhenExit(float f) {
        Object objEvaluate = getArgbEvaluator().evaluate(f, Integer.valueOf(this.B), Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f0603ed)));
        Intrinsics.checkNotNull(objEvaluate, "null cannot be cast to non-null type kotlin.Int");
        this.B = ((Integer) objEvaluate).intValue();
        Object objEvaluate2 = getArgbEvaluator().evaluate(f, Integer.valueOf(this.L0), Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f0603ed)));
        Intrinsics.checkNotNull(objEvaluate2, "null cannot be cast to non-null type kotlin.Int");
        this.L0 = ((Integer) objEvaluate2).intValue();
        Object objEvaluate3 = getArgbEvaluator().evaluate(f, Integer.valueOf(this.P0), Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f0603ed)));
        Intrinsics.checkNotNull(objEvaluate3, "null cannot be cast to non-null type kotlin.Int");
        this.P0 = ((Integer) objEvaluate3).intValue();
        Object objEvaluate4 = getArgbEvaluator().evaluate(f, Integer.valueOf(this.u1), Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f0603ed)));
        Intrinsics.checkNotNull(objEvaluate4, "null cannot be cast to non-null type kotlin.Int");
        this.u1 = ((Integer) objEvaluate4).intValue();
        Object objEvaluate5 = getArgbEvaluator().evaluate(f, Integer.valueOf(this.v1), Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f0603ed)));
        Intrinsics.checkNotNull(objEvaluate5, "null cannot be cast to non-null type kotlin.Int");
        this.v1 = ((Integer) objEvaluate5).intValue();
        this.L1 = 1.0f - f;
    }

    public final void setBgColorWhenNotRelease(float f) {
        Object objEvaluate = getArgbEvaluator().evaluate(f, Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), this.P1)), Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f0601e7)));
        Intrinsics.checkNotNull(objEvaluate, "null cannot be cast to non-null type kotlin.Int");
        this.B = ((Integer) objEvaluate).intValue();
        Object objEvaluate2 = getArgbEvaluator().evaluate(f, Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.BGInputReverse)), Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f0601e7)));
        Intrinsics.checkNotNull(objEvaluate2, "null cannot be cast to non-null type kotlin.Int");
        this.L0 = ((Integer) objEvaluate2).intValue();
        Object objEvaluate3 = getArgbEvaluator().evaluate(f, Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.TextPrimary)), Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.ConstTextInverse)));
        Intrinsics.checkNotNull(objEvaluate3, "null cannot be cast to non-null type kotlin.Int");
        this.P0 = ((Integer) objEvaluate3).intValue();
        Object objEvaluate4 = getArgbEvaluator().evaluate(f, Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f060198)), Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f0603ed)));
        Intrinsics.checkNotNull(objEvaluate4, "null cannot be cast to non-null type kotlin.Int");
        this.u1 = ((Integer) objEvaluate4).intValue();
        Object objEvaluate5 = getArgbEvaluator().evaluate(f, Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f0603ed)), Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f0601e7)));
        Intrinsics.checkNotNull(objEvaluate5, "null cannot be cast to non-null type kotlin.Int");
        this.v1 = ((Integer) objEvaluate5).intValue();
        float f2 = this.U;
        float f3 = this.T;
        this.H0 = ((f2 - f3) * f) + f3;
    }

    public final void setBgColorWhenRelease(float f) {
        Object objEvaluate = getArgbEvaluator().evaluate(f, Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f0601e7)), Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), this.P1)));
        Intrinsics.checkNotNull(objEvaluate, "null cannot be cast to non-null type kotlin.Int");
        this.B = ((Integer) objEvaluate).intValue();
        Object objEvaluate2 = getArgbEvaluator().evaluate(f, Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f0601e7)), Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.BGInputReverse)));
        Intrinsics.checkNotNull(objEvaluate2, "null cannot be cast to non-null type kotlin.Int");
        this.L0 = ((Integer) objEvaluate2).intValue();
        Object objEvaluate3 = getArgbEvaluator().evaluate(f, Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.ConstTextInverse)), Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.TextReverse)));
        Intrinsics.checkNotNull(objEvaluate3, "null cannot be cast to non-null type kotlin.Int");
        this.P0 = ((Integer) objEvaluate3).intValue();
        Object objEvaluate4 = getArgbEvaluator().evaluate(f, Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f0603ed)), Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.TextReverse3)));
        Intrinsics.checkNotNull(objEvaluate4, "null cannot be cast to non-null type kotlin.Int");
        this.u1 = ((Integer) objEvaluate4).intValue();
        Object objEvaluate5 = getArgbEvaluator().evaluate(f, Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f0601e7)), Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f0603ed)));
        Intrinsics.checkNotNull(objEvaluate5, "null cannot be cast to non-null type kotlin.Int");
        this.v1 = ((Integer) objEvaluate5).intValue();
        float f2 = this.T;
        float f3 = this.U;
        this.H0 = ((f2 - f3) * f) + f3;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        String voiceTimeStr;
        LinearGradient linearGradient;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        float f = this.n;
        float f2 = 1.0f * this.p;
        Paint bgPaint = getBgPaint();
        bgPaint.setAlpha((int) (this.L1 * 255));
        canvas.drawRect(0.0f, 0.0f, f, f2, bgPaint);
        int iSaveLayer = canvas.saveLayer(0.0f, 0.0f, this.n, this.p, null);
        RectF rectF = this.C;
        rectF.left = this.u;
        rectF.top = this.v;
        rectF.right = this.w;
        rectF.bottom = this.x;
        float f3 = 2;
        float f4 = this.q / f3;
        Paint fillColorPaint = getFillColorPaint();
        fillColorPaint.setColor(this.B);
        canvas.drawRoundRect(rectF, f4, f4, fillColorPaint);
        int size = getVoiceWaveOnScreenHeightList().size() - this.I;
        Iterator<Integer> it = CollectionsKt__CollectionsKt.getIndices(getVoiceWaveOnScreenHeightList()).iterator();
        while (it.hasNext()) {
            int iNextInt = ((IntIterator) it).nextInt();
            float fFloatValue = ((Number) ((ArrayList) this.M).get(iNextInt)).floatValue() + (this.D / f3);
            float fFloatValue2 = this.y - (getVoiceWaveOnScreenHeightList().get(iNextInt).getFirst().floatValue() / f3);
            float fFloatValue3 = (getVoiceWaveOnScreenHeightList().get(iNextInt).getFirst().floatValue() / f3) + this.y;
            Paint whiteBarPaint = getWhiteBarPaint();
            int i = size - iNextInt;
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            linearGradient = null;
                        } else {
                            linearGradient = this.f8963O;
                        }
                    } else {
                        linearGradient = this.P;
                    }
                } else {
                    linearGradient = this.Q;
                }
            } else {
                linearGradient = this.R;
            }
            whiteBarPaint.setShader(linearGradient);
            whiteBarPaint.setAlpha(getVoiceWaveOnScreenHeightList().get(iNextInt).getSecond().intValue());
            canvas.drawLine(fFloatValue, fFloatValue2, fFloatValue, fFloatValue3, whiteBarPaint);
        }
        if (this.a && this.w >= this.x1 && (voiceTimeStr = getVoiceTimeStr()) != null) {
            canvas.drawText(voiceTimeStr, this.x1, ((this.v + this.x) / f3) + (Math.abs(getTextWhitePaint().ascent() + getTextWhitePaint().descent()) / f3), getTextWhitePaint());
        }
        canvas.restoreToCount(iSaveLayer);
        float f5 = this.V;
        float f6 = this.W;
        float f7 = this.H0;
        Paint fillColorPaint2 = getFillColorPaint();
        fillColorPaint2.setColor(this.L0);
        canvas.drawCircle(f5, f6, f7, fillColorPaint2);
        float f8 = 8;
        float fApplyDimension = this.V - TypedValue.applyDimension(1, f8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
        float fApplyDimension2 = this.W - TypedValue.applyDimension(1, f8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
        float fApplyDimension3 = TypedValue.applyDimension(1, f8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()) + this.V;
        float fApplyDimension4 = TypedValue.applyDimension(1, f8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()) + this.W;
        Paint strokeRoundPaint = getStrokeRoundPaint();
        strokeRoundPaint.setColor(this.P0);
        canvas.drawLine(fApplyDimension, fApplyDimension2, fApplyDimension3, fApplyDimension4, strokeRoundPaint);
        float fApplyDimension5 = this.V - TypedValue.applyDimension(1, f8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
        float fApplyDimension6 = TypedValue.applyDimension(1, f8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()) + this.W;
        float fApplyDimension7 = TypedValue.applyDimension(1, f8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()) + this.V;
        float fApplyDimension8 = this.W - TypedValue.applyDimension(1, f8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
        Paint strokeRoundPaint2 = getStrokeRoundPaint();
        strokeRoundPaint2.setColor(this.P0);
        canvas.drawLine(fApplyDimension5, fApplyDimension6, fApplyDimension7, fApplyDimension8, strokeRoundPaint2);
        String str = this.b1;
        float f9 = this.n * 0.5f;
        float f10 = this.p1;
        Paint textGrayPaint = getTextGrayPaint();
        textGrayPaint.setColor(this.u1);
        canvas.drawText(str, f9, f10, textGrayPaint);
        String str2 = this.g1;
        float f11 = this.n * 0.5f;
        float f12 = this.p1;
        Paint textRedPaint = getTextRedPaint();
        textRedPaint.setColor(this.v1);
        canvas.drawText(str2, f11, f12, textRedPaint);
    }

    public final void setBgColorWhenStart(float f) {
        Object objEvaluate = getArgbEvaluator().evaluate(f, Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f0603ed)), Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), this.P1)));
        Intrinsics.checkNotNull(objEvaluate, "null cannot be cast to non-null type kotlin.Int");
        this.B = ((Integer) objEvaluate).intValue();
        Object objEvaluate2 = getArgbEvaluator().evaluate(f, Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f0603ed)), Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.BGInputReverse)));
        Intrinsics.checkNotNull(objEvaluate2, "null cannot be cast to non-null type kotlin.Int");
        this.L0 = ((Integer) objEvaluate2).intValue();
        Object objEvaluate3 = getArgbEvaluator().evaluate(f, Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f0603ed)), Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.TextReverse)));
        Intrinsics.checkNotNull(objEvaluate3, "null cannot be cast to non-null type kotlin.Int");
        this.P0 = ((Integer) objEvaluate3).intValue();
        Object objEvaluate4 = getArgbEvaluator().evaluate(f, Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f0603ed)), Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.TextReverse3)));
        Intrinsics.checkNotNull(objEvaluate4, "null cannot be cast to non-null type kotlin.Int");
        this.u1 = ((Integer) objEvaluate4).intValue();
        Object objEvaluate5 = getArgbEvaluator().evaluate(f, Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f0603ed)), Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f0603ed)));
        Intrinsics.checkNotNull(objEvaluate5, "null cannot be cast to non-null type kotlin.Int");
        this.v1 = ((Integer) objEvaluate5).intValue();
        this.L1 = f;
        float f2 = this.s;
        float f3 = this.z;
        this.u = ((f2 - f3) * f) + f3;
        float f4 = this.f8965t;
        float f5 = this.A;
        this.w = ((f4 - f5) * f) + f5;
        float f6 = this.T;
        this.H0 = (f6 * 0.5f * f) + (f6 * 0.5f);
    }

    public final void setVolumeLevel(float f) {
        float f2;
        if (this.b && this.a) {
            float f3 = this.H1 + f;
            this.H1 = f3;
            int i = this.C1 + 1;
            this.C1 = i;
            if (i == 7) {
                float f4 = f3 / 10.0f;
                if (f4 >= 0.0f && f4 < 0.2f) {
                    f4 = 0.0f;
                } else if (f4 >= 0.85f) {
                    f4 = 1.0f;
                }
                float fApplyDimension = (TypedValue.applyDimension(1, 20, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()) * f4) + this.E;
                this.C1 = 0;
                this.H1 = 0.0f;
                if (getVoiceWaveOnScreenHeightList().size() >= this.f8962J && getVoiceWaveOnScreenHeightList().size() > 0) {
                    getVoiceWaveOnScreenHeightList().remove(0);
                    ((ArrayList) this.L).remove(0);
                    ((ArrayList) this.M).remove(0);
                }
                getVoiceWaveOnScreenHeightList().add(new Pair<>(Float.valueOf(this.F), Integer.valueOf((int) ((this.F / fApplyDimension) * 255))));
                ((ArrayList) this.L).add(Float.valueOf(fApplyDimension));
                ((ArrayList) this.M).add(Float.valueOf(0.0f));
                int size = getVoiceWaveOnScreenHeightList().size() - 1;
                if (size == 0) {
                    ((ArrayList) this.M).set(0, Float.valueOf(this.s + this.G));
                } else {
                    List<Float> list = this.M;
                    ((ArrayList) list).set(size, Float.valueOf(((Number) ((ArrayList) list).get(size - 1)).floatValue() + this.K));
                }
            }
            int size2 = getVoiceWaveOnScreenHeightList().size();
            if (size2 > this.I) {
                Iterator<Integer> it = CollectionsKt__CollectionsKt.getIndices(this.M).iterator();
                while (it.hasNext()) {
                    int iNextInt = ((IntIterator) it).nextInt();
                    ArrayList arrayList = (ArrayList) this.M;
                    arrayList.set(iNextInt, Float.valueOf(((Number) arrayList.get(iNextInt)).floatValue() - (this.K / 7)));
                }
            }
            int i2 = size2 - 1;
            Iterator<Integer> it2 = new IntRange(Math.max(i2 - 6, 0), i2).iterator();
            while (it2.hasNext()) {
                int iNextInt2 = ((IntIterator) it2).nextInt();
                float fFloatValue = ((Number) ((ArrayList) this.L).get(iNextInt2)).floatValue();
                float f5 = (((i2 - iNextInt2) * 20 * 7) + (this.C1 * 20)) * 2;
                if (f5 > 1000.0f) {
                    f2 = 1.0f;
                } else {
                    f2 = f5 / 1000;
                }
                double d = f2 - 1.0d;
                float f6 = this.F;
                float f7 = ((fFloatValue - f6) * ((((float) (d * d)) * ((float) (((r11 + 2.0f) * d) + 2.0f))) + 1)) + f6;
                int i3 = (int) ((f7 / fFloatValue) * 255);
                if (i3 > 255) {
                    i3 = 255;
                }
                getVoiceWaveOnScreenHeightList().set(iNextInt2, new Pair<>(Float.valueOf(f7), Integer.valueOf(i3)));
            }
            invalidate();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AudioRecordAnimView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.e = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(222));
        this.f = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(223));
        this.g = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(229));
        this.h = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(225));
        this.i = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(226));
        this.j = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(227));
        this.k = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(228));
        this.l = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(224));
        this.f8964m = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(221));
        float screenWidth = UIUtils.getScreenWidth(context);
        this.n = screenWidth;
        this.o = UIUtils.getStatusBarHeight(context);
        float f = 40;
        this.q = TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
        this.r = TypedValue.applyDimension(1, 2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
        float fApplyDimension = TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
        this.s = fApplyDimension;
        this.f8965t = fApplyDimension;
        this.u = fApplyDimension;
        float f2 = 0.75f * screenWidth;
        float f3 = 24;
        this.z = f2 - TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
        this.A = f2 + TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
        this.C = new RectF();
        float f4 = 4;
        float fApplyDimension2 = TypedValue.applyDimension(1, f4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
        this.D = fApplyDimension2;
        this.E = TypedValue.applyDimension(1, f4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
        this.F = TypedValue.applyDimension(1, 1, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
        float fApplyDimension3 = TypedValue.applyDimension(1, 3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
        this.G = TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
        this.H = TypedValue.applyDimension(1, 52, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
        this.K = fApplyDimension3 + fApplyDimension2;
        this.L = new ArrayList();
        this.M = new ArrayList();
        this.N = LazyKt__LazyJVMKt.lazy((AudioRecordAnimView$voiceWaveOnScreenHeightList$2) new Function0<List<Pair<? extends Float, ? extends Integer>>>() { // from class: com.ss.android.ugc.aweme.comment.audiocomment.keyboard.AudioRecordAnimView$voiceWaveOnScreenHeightList$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ List<Pair<? extends Float, ? extends Integer>> invoke() {
                return new ArrayList();
            }
        });
        this.S = TypedValue.applyDimension(1, 45, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
        this.T = TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
        this.U = TypedValue.applyDimension(1, 30, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
        this.V0 = TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
        this.b1 = "松手完成，上划取消";
        this.g1 = "松手取消";
        this.y1 = TypedValue.applyDimension(1, 38, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
        this.P1 = R.color.__res_0x7f0603ee;
        this.g2 = new ArrayList();
        Paint bgPaint = getBgPaint();
        bgPaint.setStyle(Paint.Style.FILL);
        bgPaint.setAntiAlias(true);
        Paint fillColorPaint = getFillColorPaint();
        fillColorPaint.setAntiAlias(true);
        fillColorPaint.setStyle(Paint.Style.FILL);
        Paint whiteBarPaint = getWhiteBarPaint();
        whiteBarPaint.setAntiAlias(true);
        whiteBarPaint.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.ConstTextInverse));
        whiteBarPaint.setStyle(Paint.Style.STROKE);
        whiteBarPaint.setStrokeWidth(fApplyDimension2);
        whiteBarPaint.setStrokeCap(Paint.Cap.ROUND);
        whiteBarPaint.setXfermode(getMXfermode());
        Paint strokeRoundPaint = getStrokeRoundPaint();
        strokeRoundPaint.setAntiAlias(true);
        strokeRoundPaint.setStyle(Paint.Style.STROKE);
        strokeRoundPaint.setStrokeWidth(TypedValue.applyDimension(1, (float) 2.5d, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        strokeRoundPaint.setStrokeCap(Paint.Cap.ROUND);
        Paint textGrayPaint = getTextGrayPaint();
        textGrayPaint.setAntiAlias(true);
        textGrayPaint.setStyle(Paint.Style.FILL);
        float f5 = 14;
        textGrayPaint.setTextSize(TypedValue.applyDimension(1, f5, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        float f6 = (float) 0.5d;
        textGrayPaint.setStrokeWidth(TypedValue.applyDimension(1, f6, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        textGrayPaint.setTextAlign(Paint.Align.CENTER);
        textGrayPaint.setTypeface(Typeface.DEFAULT_BOLD);
        Paint textRedPaint = getTextRedPaint();
        textRedPaint.setAntiAlias(true);
        textRedPaint.setStyle(Paint.Style.FILL);
        textRedPaint.setTextSize(TypedValue.applyDimension(1, f5, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        textRedPaint.setStrokeWidth(TypedValue.applyDimension(1, f6, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        textRedPaint.setTextAlign(Paint.Align.CENTER);
        textRedPaint.setTypeface(Typeface.DEFAULT_BOLD);
        Paint textWhitePaint = getTextWhitePaint();
        textWhitePaint.setAntiAlias(true);
        textWhitePaint.setStyle(Paint.Style.FILL);
        textWhitePaint.setTextSize(TypedValue.applyDimension(1, f5, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        textWhitePaint.setStrokeWidth(TypedValue.applyDimension(1, f6, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        textWhitePaint.setTextAlign(Paint.Align.LEFT);
        textWhitePaint.setTypeface(Typeface.DEFAULT_BOLD);
        textWhitePaint.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.ConstTextInverse));
        LIZ();
        float f7 = screenWidth / 12.0f;
        this.f8963O = new LinearGradient(0.0f, 0.0f, f7, 0.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f06008e), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f06008e), Shader.TileMode.CLAMP);
        float f8 = screenWidth / 6.0f;
        this.P = new LinearGradient(f7, 0.0f, f8, 0.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f060098), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f060097), Shader.TileMode.CLAMP);
        float f9 = screenWidth / 4.0f;
        this.Q = new LinearGradient(f8, 0.0f, f9, 0.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f060096), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f060095), Shader.TileMode.CLAMP);
        this.R = new LinearGradient(f9, 0.0f, screenWidth / 3.0f, 0.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f060095), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.ConstTextInverse), Shader.TileMode.CLAMP);
    }

    public final void LIZIZ(float f, float f2, MotionEvent ev, View view) {
        boolean z;
        final ValueAnimator valueAnimatorOfFloat;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(ev, "ev");
        float x = ev.getX() + f;
        float y = (ev.getY() + f2) - this.o;
        int action = ev.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action != 2) {
                    if (action == 3 && this.a) {
                        this.c = true;
                        this.d = true;
                        LIZJ();
                        clearAnimation();
                        setVisibility(8);
                        invalidate();
                        return;
                    }
                    return;
                }
                if (!this.a) {
                    return;
                }
                float f3 = this.W + (this.T / 2);
                if (x > this.s && x < this.f8965t && y > f3 && y < this.x) {
                    z = false;
                } else {
                    z = true;
                }
                this.d = z;
                if (y < f3 && !this.c) {
                    valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    valueAnimatorOfFloat.setDuration(120L);
                    valueAnimatorOfFloat.addUpdateListener(new AUListenerS213S0100000_29(this, 45));
                    Intrinsics.checkNotNull(valueAnimatorOfFloat);
                    TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new Animator.AnimatorListener() { // from class: X.0mBh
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
                    if (y < f3 || !this.c) {
                        return;
                    }
                    valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    valueAnimatorOfFloat.setDuration(120L);
                    valueAnimatorOfFloat.addUpdateListener(new AUListenerS213S0100000_29(this, 46));
                    Intrinsics.checkNotNull(valueAnimatorOfFloat);
                    TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new Animator.AnimatorListener() { // from class: X.0mBi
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
                ((ArrayList) this.g2).add(new Runnable() { // from class: X.0lHY
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        valueAnimatorOfFloat.start();
                    }
                });
                return;
            }
            if (!this.a) {
                return;
            }
            LIZJ();
            RunnableC1069700dpl runnableC1069700dpl = new RunnableC1069700dpl(this);
            if (this.b2 == 0) {
                runnableC1069700dpl.run();
                return;
            } else {
                ((ArrayList) this.g2).add(runnableC1069700dpl);
                return;
            }
        }
        this.T1 = view;
        if (this.a) {
            return;
        }
        this.d = false;
        this.c = false;
        getVoiceWaveOnScreenHeightList().clear();
        ((ArrayList) this.M).clear();
        ((ArrayList) this.L).clear();
        this.b1 = "松手完成，上划取消";
        this.g1 = "松手取消";
        this.C1 = 0;
        this.H1 = 0.0f;
        this.L1 = 0.0f;
        AhaUtil.Companion.getClass();
        Hardware.LIZ.vibrate().getClass();
        C559490LqC.LIZIZ(20L);
        final ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat2.setDuration(240L);
        valueAnimatorOfFloat2.addUpdateListener(new AUListenerS213S0100000_29(this, 47));
        Intrinsics.checkNotNull(valueAnimatorOfFloat2);
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat2, new Animator.AnimatorListener() { // from class: X.0mBg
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
                AudioRecordAnimView audioRecordAnimView = this.a;
                audioRecordAnimView.b = true;
                audioRecordAnimView.setCurRunningAnim(0);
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
            ((ArrayList) this.g2).add(new Runnable() { // from class: X.0lJH
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    valueAnimatorOfFloat2.start();
                }
            });
        }
        if (this.a) {
            return;
        }
        this.a = true;
        InterfaceC1390840mBj interfaceC1390840mBj = this.V1;
        if (interfaceC1390840mBj == null) {
            return;
        }
        interfaceC1390840mBj.LIZIZ("");
    }
}
