package com.ss.android.ugc.aweme.fund.redpacket.spring.widget;

import X.C0XNL;
import X.C23435090c;
import X.InterfaceC2268008nr;
import Y.AUListenerS192S0100000_4;
import android.animation.Animator;
import android.animation.ArgbEvaluator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.fund.redpacket.spring.widget.RedPacketAudioAnimView;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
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
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import t.TimonTransmit;

/* loaded from: classes45.dex */
public final class RedPacketAudioAnimView extends View {
    public static final float F;
    public static final float G;
    public InterfaceC2268008nr A;
    public int B;
    public final float C;
    public final float D;
    public final float E;
    public final Lazy a;
    public final Lazy b;
    public final Lazy c;
    public final Lazy d;
    public LinearGradient e;
    public LinearGradient f;
    public LinearGradient g;
    public LinearGradient h;
    public final Lazy i;
    public int j;
    public int k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final List<Float> f10294m;
    public final List<Float> n;
    public final Lazy o;
    public float p;
    public int q;
    public float r;
    public float s;

    /* renamed from: t, reason: collision with root package name */
    public float f10295t;
    public float u;
    public int v;
    public boolean w;
    public boolean x;
    public boolean y;
    public final List<Runnable> z;

    public final InterfaceC2268008nr getListener() {
        return this.A;
    }

    private final Paint getFillColorPaint() {
        return (Paint) this.a.getValue();
    }

    private final PorterDuffXfermode getMXfermode() {
        return (PorterDuffXfermode) this.i.getValue();
    }

    private final Paint getStrokeRoundPaint() {
        return (Paint) this.c.getValue();
    }

    private final Paint getTextWhitePaint() {
        return (Paint) this.d.getValue();
    }

    private final List<Pair<Float, Integer>> getWhiteBarHeightList() {
        return (List) this.l.getValue();
    }

    private final Paint getWhiteBarPaint() {
        return (Paint) this.b.getValue();
    }

    public final ArgbEvaluator getArgbEvaluator() {
        return (ArgbEvaluator) this.o.getValue();
    }

    static {
        Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
        F = UIUtils.dip2Px(applicationContext, 4.0f);
        G = UIUtils.dip2Px(applicationContext, 1.0f);
    }

    private final String getVoiceTimeStr() {
        Long lLIZ;
        InterfaceC2268008nr interfaceC2268008nr = this.A;
        if (interfaceC2268008nr != null && (lLIZ = interfaceC2268008nr.LIZ()) != null) {
            long jLongValue = lLIZ.longValue() / 1000;
            StringBuilder sb = StringBuilderCache.get();
            sb.append((int) jLongValue);
            sb.append('\"');
            return StringBuilderCache.release(sb);
        }
        return null;
    }

    public final void LIZ() {
        if (this.x) {
            return;
        }
        this.x = true;
        this.w = false;
        getWhiteBarHeightList().clear();
        ((ArrayList) this.f10294m).clear();
        ((ArrayList) this.n).clear();
        this.u = 0.0f;
        this.v = 0;
        this.x = true;
        final ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(240L);
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS192S0100000_4(this, 101));
        Intrinsics.checkNotNull(valueAnimatorOfFloat);
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new Animator.AnimatorListener() { // from class: X.08JU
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
                RedPacketAudioAnimView redPacketAudioAnimView = this.a;
                redPacketAudioAnimView.y = true;
                redPacketAudioAnimView.setCurRunningAnim(0);
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
                this.a.setVisibility(0);
                this.a.setCurRunningAnim(1);
            }
        });
        if (this.B == 0) {
            valueAnimatorOfFloat.start();
            return;
        }
        ((ArrayList) this.z).add(new Runnable() { // from class: X.08nq
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                valueAnimatorOfFloat.start();
            }
        });
    }

    public final void setListener(InterfaceC2268008nr interfaceC2268008nr) {
        this.A = interfaceC2268008nr;
    }

    public final void setCurRunningAnim(int i) {
        this.B = i;
        if (i == 0 && (!this.z.isEmpty())) {
            ((Runnable) ((ArrayList) this.z).remove(0)).run();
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fun.red.spr.w.RedPacketAudioAnimView", "com_ss_android_ugc_aweme_fund_redpacket_spring_widget_RedPacketAudioAnimView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        String voiceTimeStr;
        LinearGradient linearGradient;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        int iSaveLayer = canvas.saveLayer(0.0f, 0.0f, this.C * 1.0f, this.D * 1.0f, null);
        RectF rectF = new RectF(this.r, 0.0f, this.s, this.f10295t);
        float fDip2Px = UIUtils.dip2Px(getContext(), 24.0f);
        float fDip2Px2 = UIUtils.dip2Px(getContext(), 24.0f);
        Paint fillColorPaint = getFillColorPaint();
        fillColorPaint.setColor(this.q);
        canvas.drawRoundRect(rectF, fDip2Px, fDip2Px2, fillColorPaint);
        int size = getWhiteBarHeightList().size() - this.j;
        Iterator<Integer> it = CollectionsKt__CollectionsKt.getIndices(getWhiteBarHeightList()).iterator();
        while (it.hasNext()) {
            int iNextInt = ((IntIterator) it).nextInt();
            float fDip2Px3 = UIUtils.dip2Px(getContext(), ((Number) ((ArrayList) this.n).get(iNextInt)).floatValue() + 1);
            float f = 2;
            float fFloatValue = this.E - (getWhiteBarHeightList().get(iNextInt).getFirst().floatValue() / f);
            float fFloatValue2 = this.E + (getWhiteBarHeightList().get(iNextInt).getFirst().floatValue() / f);
            Paint whiteBarPaint = getWhiteBarPaint();
            int i = size - iNextInt;
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            linearGradient = null;
                        } else {
                            linearGradient = this.e;
                        }
                    } else {
                        linearGradient = this.f;
                    }
                } else {
                    linearGradient = this.g;
                }
            } else {
                linearGradient = this.h;
            }
            whiteBarPaint.setShader(linearGradient);
            whiteBarPaint.setAlpha(getWhiteBarHeightList().get(iNextInt).getSecond().intValue());
            canvas.drawLine(fDip2Px3, fFloatValue, fDip2Px3, fFloatValue2, whiteBarPaint);
        }
        if (this.x && this.s >= this.p && (voiceTimeStr = getVoiceTimeStr()) != null) {
            float f2 = 2;
            canvas.drawText(voiceTimeStr, this.p, ((this.f10295t + 0.0f) / f2) + (Math.abs(getTextWhitePaint().ascent() + getTextWhitePaint().descent()) / f2), getTextWhitePaint());
        }
        canvas.restoreToCount(iSaveLayer);
    }

    public final void setVolumeLevel(float f) {
        float f2;
        IMLog.i(String.valueOf(f));
        if (this.y && this.x) {
            float f3 = this.u + f;
            this.u = f3;
            int i = 1;
            int i2 = this.v + 1;
            this.v = i2;
            int i3 = 0;
            if (i2 == 7) {
                float f4 = f3 / 10.0f;
                if (f4 >= 0.0f && f4 < 0.2f) {
                    f4 = 0.0f;
                } else if (f4 >= 0.85f) {
                    f4 = 1.0f;
                }
                float fDip2Px = (UIUtils.dip2Px(getContext(), 20.0f) * f4) + F;
                this.v = 0;
                this.u = 0.0f;
                if (getWhiteBarHeightList().size() >= this.k && getWhiteBarHeightList().size() > 0) {
                    getWhiteBarHeightList().remove(0);
                    ((ArrayList) this.f10294m).remove(0);
                    ((ArrayList) this.n).remove(0);
                }
                List<Pair<Float, Integer>> whiteBarHeightList = getWhiteBarHeightList();
                float f5 = G;
                whiteBarHeightList.add(new Pair<>(Float.valueOf(f5), Integer.valueOf((int) ((f5 / fDip2Px) * 255))));
                ((ArrayList) this.f10294m).add(Float.valueOf(fDip2Px));
                ((ArrayList) this.n).add(Float.valueOf(0.0f));
                int size = getWhiteBarHeightList().size() - 1;
                if (size == 0) {
                    ((ArrayList) this.n).set(0, Float.valueOf(20.0f));
                } else {
                    List<Float> list = this.n;
                    ((ArrayList) list).set(size, Float.valueOf(((Number) ((ArrayList) list).get(size - 1)).floatValue() + 2 + 2.5f));
                }
            }
            int size2 = getWhiteBarHeightList().size();
            if (size2 > this.j) {
                Iterator<Integer> it = CollectionsKt__CollectionsKt.getIndices(this.n).iterator();
                while (it.hasNext()) {
                    int iNextInt = ((IntIterator) it).nextInt();
                    List<Float> list2 = this.n;
                    ((ArrayList) list2).set(iNextInt, Float.valueOf(((Number) ((ArrayList) list2).get(iNextInt)).floatValue() - 0.64285713f));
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
                float fFloatValue = ((Number) ((ArrayList) this.f10294m).get(iNextInt2)).floatValue();
                float f6 = (((i4 - iNextInt2) * 20 * 7) + (this.v * 20)) * 2;
                if (f6 > 1000.0f) {
                    f2 = 1.0f;
                } else {
                    f2 = f6 / 1000;
                }
                double d = f2 - 1.0d;
                float f7 = G;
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RedPacketAudioAnimView(Context context, AttributeSet attributeSet) throws Resources.NotFoundException {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(438));
        this.b = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(442));
        this.c = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(440));
        this.d = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(441));
        this.i = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(439));
        C23435090c.LIZJ(R.string.__res_0x7f113b5b);
        C23435090c.LIZJ(R.string.__res_0x7f113b5d);
        this.l = LazyKt__LazyJVMKt.lazy((RedPacketAudioAnimView$whiteBarHeightList$2) new Function0<List<Pair<? extends Float, ? extends Integer>>>() { // from class: com.ss.android.ugc.aweme.fund.redpacket.spring.widget.RedPacketAudioAnimView$whiteBarHeightList$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ List<Pair<? extends Float, ? extends Integer>> invoke() {
                return new ArrayList();
            }
        });
        this.f10294m = new ArrayList();
        this.n = new ArrayList();
        this.o = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(437));
        this.z = new ArrayList();
        float dimension = context.getResources().getDimension(R.dimen.__res_0x7f0706a8);
        this.C = dimension;
        float dimension2 = context.getResources().getDimension(R.dimen.__res_0x7f0706a7);
        this.D = dimension2;
        float f = 2;
        this.E = dimension2 / f;
        Paint fillColorPaint = getFillColorPaint();
        fillColorPaint.setAntiAlias(true);
        fillColorPaint.setStyle(Paint.Style.FILL);
        Paint whiteBarPaint = getWhiteBarPaint();
        whiteBarPaint.setAntiAlias(true);
        whiteBarPaint.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.ConstTextInverse));
        whiteBarPaint.setStyle(Paint.Style.STROKE);
        whiteBarPaint.setStrokeWidth(UIUtils.dip2Px(getContext(), 2.0f));
        whiteBarPaint.setStrokeCap(Paint.Cap.ROUND);
        whiteBarPaint.setXfermode(getMXfermode());
        Paint strokeRoundPaint = getStrokeRoundPaint();
        strokeRoundPaint.setAntiAlias(true);
        strokeRoundPaint.setStyle(Paint.Style.STROKE);
        strokeRoundPaint.setStrokeWidth(UIUtils.dip2Px(getContext(), 2.0f));
        strokeRoundPaint.setStrokeCap(Paint.Cap.ROUND);
        Paint textWhitePaint = getTextWhitePaint();
        textWhitePaint.setAntiAlias(true);
        textWhitePaint.setStyle(Paint.Style.FILL);
        textWhitePaint.setTextSize(UIUtils.sp2px(getContext(), 14.0f));
        textWhitePaint.setStrokeWidth(UIUtils.dip2Px(getContext(), 0.5f));
        textWhitePaint.setTextAlign(Paint.Align.LEFT);
        textWhitePaint.setTypeface(Typeface.DEFAULT_BOLD);
        textWhitePaint.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.ConstTextInverse));
        UIUtils.getScreenHeight(getContext());
        UIUtils.dip2Px(getContext(), 8.0f);
        this.f10295t = dimension2;
        int iDip2Px = (int) (((int) (dimension / UIUtils.dip2Px(getContext(), 4.5f))) - 10.666667f);
        this.j = iDip2Px;
        this.k = iDip2Px + 4;
        this.p = dimension - UIUtils.dip2Px(getContext(), 32.0f);
        float f2 = dimension / 12.0f;
        this.e = new LinearGradient(0.0f, 0.0f, UIUtils.dip2Px(getContext(), f2), 0.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f06008e), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f06008e), Shader.TileMode.CLAMP);
        float f3 = f * f2;
        this.f = new LinearGradient(UIUtils.dip2Px(getContext(), f2), 0.0f, UIUtils.dip2Px(getContext(), f3), 0.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f060098), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f060097), Shader.TileMode.CLAMP);
        float f4 = 3 * f2;
        this.g = new LinearGradient(UIUtils.dip2Px(getContext(), f3), 0.0f, UIUtils.dip2Px(getContext(), f4), 0.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f060096), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f060095), Shader.TileMode.CLAMP);
        this.h = new LinearGradient(UIUtils.dip2Px(getContext(), f4), 0.0f, UIUtils.dip2Px(getContext(), f2 * 4), 0.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f060095), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.ConstTextInverse), Shader.TileMode.CLAMP);
    }
}
