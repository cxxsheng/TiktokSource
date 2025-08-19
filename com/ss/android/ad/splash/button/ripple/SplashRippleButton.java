package com.ss.android.ad.splash.button.ripple;

import X.C08GJ;
import X.C08M2;
import X.C08M9;
import X.C0X7D;
import X.C0XNL;
import X.C21364518cS;
import Y.ARunnableS343S0100000_4;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.BlurMaskFilter;
import android.graphics.Typeface;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Looper;
import android.os.Message;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* loaded from: classes45.dex */
public final class SplashRippleButton extends FrameLayout implements Animatable {
    public final float a;
    public float b;
    public float c;
    public int d;
    public int e;
    public final int f;
    public final int g;
    public final int h;
    public final C08GJ i;
    public final C08GJ j;
    public final C08GJ k;
    public final ArrayList<C08M2> l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f8330m;
    public long n;
    public C08M9 o;
    public RippleView p;
    public LinearLayout q;
    public LinearLayout r;
    public boolean s;

    public final View getTextContainerView() {
        return this.q;
    }

    private final ValueAnimator getMPathAnimator() {
        return (ValueAnimator) this.f8330m.getValue();
    }

    @Override // android.graphics.drawable.Animatable
    public final boolean isRunning() {
        return getMPathAnimator().isRunning();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        stop();
        C08M9 c08m9 = this.o;
        if (c08m9 != null) {
            QmiHandler.removeMessages2(c08m9, 1);
        }
    }

    private final Drawable getTimeViewBackground() {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#4D000000"));
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadius(C0X7D.LIZIZ(3.0f, this));
        return gradientDrawable;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.n != 0) {
            LJI();
        }
        start();
    }

    @Override // android.graphics.drawable.Animatable
    public final void start() {
        if (!getMPathAnimator().isStarted()) {
            getMPathAnimator().start();
        }
    }

    @Override // android.graphics.drawable.Animatable
    public final void stop() {
        if (getMPathAnimator().isStarted()) {
            getMPathAnimator().cancel();
        }
    }

    private final Drawable getBackgroundDrawable() {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColors(new int[]{0, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#99000000")});
        gradientDrawable.setOrientation(GradientDrawable.Orientation.TOP_BOTTOM);
        gradientDrawable.setShape(0);
        gradientDrawable.setGradientType(0);
        return gradientDrawable;
    }

    public final void LJI() {
        if (this.o == null) {
            final Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
            TransmitHandler transmitHandler = new TransmitHandler(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper) { // from class: X.08M9
                @Override // android.os.Handler
                public final void handleMessage(Message msg) {
                    try {
                        StackCarrier.replay(msg);
                        Intrinsics.checkNotNullParameter(msg, "msg");
                        super.handleMessage(msg);
                        this.r.LJII();
                        sendEmptyMessageDelayed(1, 1000L);
                    } finally {
                        StackCarrier.restore();
                    }
                }
            };
            QmiHandler.setName2(transmitHandler, "SplashRippleButton_startTimer");
            this.o = (C08M9) transmitHandler;
        }
        C08M9 c08m9 = this.o;
        if (c08m9 != null) {
            if (QmiHandler.hasMessages2(c08m9, 1)) {
                QmiHandler.removeMessages2(c08m9, 1);
            }
            c08m9.sendEmptyMessageDelayed(1, 1000L);
        }
        LJII();
    }

    public final C08M2 getTransitionRingView() {
        C08M2 c08m2 = this.l.get(0);
        Intrinsics.checkNotNullExpressionValue(c08m2, "mRingViewList[0]");
        C08M2 c08m22 = c08m2;
        Iterator<C08M2> it = this.l.iterator();
        while (it.hasNext()) {
            C08M2 next = it.next();
            if (Intrinsics.areEqual(next.getPathProgressTag(), "c_a")) {
                next.setRingColor("#FFFFFF");
                c08m22 = next;
            } else {
                next.setVisibility(8);
            }
        }
        int iRoundToInt = MathKt__MathJVMKt.roundToInt(this.a + c08m22.getStrokeWidth());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c08m22, new FrameLayout.LayoutParams(iRoundToInt, iRoundToInt));
        return c08m22;
    }

    public final void LJII() {
        String strValueOf;
        String strValueOf2;
        String strValueOf3;
        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        long j = this.n;
        String strValueOf4 = "0";
        if (j <= jCurrentTimeMillis) {
            strValueOf = "0";
            strValueOf2 = "0";
            strValueOf3 = "0";
        } else {
            long j2 = j - jCurrentTimeMillis;
            if (this.s) {
                strValueOf = String.valueOf(j2 / 3600);
            } else {
                long j3 = 86400;
                strValueOf4 = String.valueOf(j2 / j3);
                j2 %= j3;
                strValueOf = String.valueOf(j2 / 3600);
            }
            long j4 = j2 % 3600;
            long j5 = 60;
            strValueOf2 = String.valueOf(j4 / j5);
            strValueOf3 = String.valueOf(j4 % j5);
        }
        LinearLayout linearLayout = this.r;
        if (linearLayout == null) {
            return;
        }
        int childCount = linearLayout.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(linearLayout, i);
            Object tag = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getTag();
            if (Intrinsics.areEqual(tag, "day")) {
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, "null cannot be cast to non-null type android.widget.TextView");
                ((TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt).setText(strValueOf4);
            } else if (Intrinsics.areEqual(tag, "hour")) {
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, "null cannot be cast to non-null type android.widget.TextView");
                ((TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt).setText(strValueOf);
            } else if (Intrinsics.areEqual(tag, "minus")) {
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, "null cannot be cast to non-null type android.widget.TextView");
                ((TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt).setText(strValueOf2);
            } else if (Intrinsics.areEqual(tag, "second")) {
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, "null cannot be cast to non-null type android.widget.TextView");
                ((TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt).setText(strValueOf3);
            }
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
                CatcherTrace.reportThrowable(e, "c.s.a.ad.spl.but.ripple.SplashRippleButton", "com_ss_android_ad_splash_button_ripple_SplashRippleButton_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public SplashRippleButton(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        new LinkedHashMap();
        super(context);
        this.a = C0X7D.LIZIZ(143.0f, this);
        this.f = C0X7D.LIZLLL(57, this);
        this.g = C0X7D.LIZLLL(4, this);
        this.h = C0X7D.LIZLLL(8, this);
        this.i = new C08GJ(0.0f, 0.0f, 0.9f);
        this.j = new C08GJ(0.0f, 0.0f, 0.5f);
        this.k = new C08GJ(0.0f, 0.0f, 0.3f);
        this.l = new ArrayList<>();
        this.f8330m = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 109));
        TimonTransmit.android_view_View_post(this, new ARunnableS343S0100000_4(this, 2));
    }

    public final TextView LIZLLL(String str) {
        TextView textView = new TextView(getContext());
        textView.setText(str);
        textView.setTextSize(0, C0X7D.LIZIZ(18.0f, this));
        textView.setTextColor(-1);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 1;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, layoutParams);
        textView.setShadowLayer(C0X7D.LIZIZ(1.0f, this), 0.0f, C0X7D.LIZIZ(1.0f, this), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#F2000000"));
        textView.getPaint().setMaskFilter(new BlurMaskFilter(C0X7D.LIZIZ(2.0f, this), BlurMaskFilter.Blur.SOLID));
        return textView;
    }

    public final void LIZ(C21364518cS rippleArea) {
        String strSubstring;
        String str;
        Intrinsics.checkNotNullParameter(rippleArea, "rippleArea");
        setBackground(getBackgroundDrawable());
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "context");
        C08M2 c08m2 = new C08M2(context, this.a, "a_b");
        c08m2.setVisibility(4);
        c08m2.setTag("round_view_tag_1");
        C08GJ c08gj = this.i;
        c08m2.LIZ(c08gj.LIZ, c08gj.LIZIZ, c08gj.LIZJ);
        this.l.add(c08m2);
        addView(c08m2);
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "context");
        C08M2 c08m22 = new C08M2(context2, this.a, "b_c");
        c08m22.setVisibility(4);
        c08m22.setTag("round_view_tag_2");
        C08GJ c08gj2 = this.j;
        c08m22.LIZ(c08gj2.LIZ, c08gj2.LIZIZ, c08gj2.LIZJ);
        this.l.add(c08m22);
        addView(c08m22);
        Context context3 = getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "context");
        C08M2 c08m23 = new C08M2(context3, this.a, "c_a");
        c08m23.setVisibility(4);
        c08m23.setTag("round_view_tag_3");
        C08GJ c08gj3 = this.k;
        c08m23.LIZ(c08gj3.LIZ, c08gj3.LIZIZ, c08gj3.LIZJ);
        this.l.add(c08m23);
        addView(c08m23);
        if (rippleArea.LJII.length() > 0 && rippleArea.LJIIIIZZ.length() > 0 && rippleArea.LJIIIZ.length() > 0) {
            c08m2.setRingColor(rippleArea.LJII);
            c08m22.setRingColor(rippleArea.LJIIIIZZ);
            c08m23.setRingColor(rippleArea.LJIIIZ);
        }
        Context context4 = getContext();
        Intrinsics.checkNotNullExpressionValue(context4, "context");
        RippleView rippleView = new RippleView(context4);
        this.p = rippleView;
        addView(rippleView);
        this.s = rippleArea.LJFF;
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 81;
        layoutParams.bottomMargin = C0X7D.LIZLLL(56, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, layoutParams);
        addView(linearLayout);
        this.q = linearLayout;
        long j = rippleArea.LIZLLL;
        this.n = j;
        if (rippleArea.LIZ != 0 && j > 0) {
            linearLayout.addView(LIZLLL(rippleArea.LIZIZ));
            if (rippleArea.LJ.length() == 0) {
                str = "距离活动开始还有";
            } else {
                str = rippleArea.LJ;
            }
            TextView textViewLJ = LJ(C0X7D.LIZLLL(5, this), str);
            ViewGroup.LayoutParams layoutParams2 = textViewLJ.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
            textViewLJ.setShadowLayer(C0X7D.LIZIZ(1.0f, this), C0X7D.LIZIZ(0.5f, this), C0X7D.LIZIZ(0.5f, this), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#A6000000"));
            ((LinearLayout.LayoutParams) layoutParams2).gravity = 1;
            linearLayout.addView(textViewLJ);
            LinearLayout linearLayout2 = new LinearLayout(getContext());
            LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
            layoutParams3.gravity = 1;
            layoutParams3.topMargin = C0X7D.LIZLLL(5, linearLayout2);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout2, layoutParams3);
            linearLayout.addView(linearLayout2);
            this.r = linearLayout2;
            if (!this.s) {
                linearLayout2.addView(LJFF(0, "day"));
                linearLayout2.addView(LJ(0, " 天"));
            }
            linearLayout2.addView(LJFF(C0X7D.LIZLLL(4, this), "hour"));
            linearLayout2.addView(LJ(0, " 时"));
            linearLayout2.addView(LJFF(C0X7D.LIZLLL(4, this), "minus"));
            linearLayout2.addView(LJ(0, " 分"));
            linearLayout2.addView(LJFF(C0X7D.LIZLLL(4, this), "second"));
            linearLayout2.addView(LJ(0, " 秒"));
            LJI();
            return;
        }
        String strSubstring2 = rippleArea.LIZIZ;
        int i = rippleArea.LIZJ;
        if (i > 0 && i < strSubstring2.length()) {
            strSubstring2 = rippleArea.LIZIZ.substring(0, rippleArea.LIZJ);
            Intrinsics.checkNotNullExpressionValue(strSubstring2, "this as java.lang.String…ing(startIndex, endIndex)");
            String str2 = rippleArea.LIZIZ;
            strSubstring = str2.substring(rippleArea.LIZJ, str2.length());
            Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        } else {
            strSubstring = null;
        }
        linearLayout.addView(LIZLLL(strSubstring2));
        if (strSubstring == null) {
            return;
        }
        TextView textViewLIZLLL = LIZLLL(strSubstring);
        ViewGroup.LayoutParams layoutParams4 = textViewLIZLLL.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams4, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
        ((LinearLayout.LayoutParams) layoutParams4).topMargin = C0X7D.LIZLLL(2, this);
        linearLayout.addView(textViewLIZLLL);
    }

    public final boolean LIZJ(float f, float f2) {
        float f3 = this.d + this.b;
        float f4 = this.e + this.c;
        if (Math.sqrt(Math.pow(Math.abs(f - f3), 2.0d) + Math.pow(Math.abs(f2 - f4), 2.0d)) <= this.a) {
            return true;
        }
        return false;
    }

    public final TextView LJ(int i, String str) {
        TextView textView = new TextView(getContext());
        textView.setText(str);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.topMargin = i;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, layoutParams);
        textView.setShadowLayer(C0X7D.LIZIZ(1.0f, this), C0X7D.LIZIZ(0.5f, this), C0X7D.LIZIZ(0.5f, this), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#A6000000"));
        textView.setTextSize(0, C0X7D.LIZIZ(10.0f, this));
        textView.setTextColor(-1);
        return textView;
    }

    public final TextView LJFF(int i, String str) {
        TextView textView = new TextView(getContext());
        textView.setText("0");
        textView.setTag(str);
        textView.setTextSize(0, C0X7D.LIZIZ(11.0f, this));
        textView.setTextColor(-1);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.leftMargin = i;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, layoutParams);
        textView.setTypeface(Typeface.DEFAULT_BOLD);
        textView.setBackground(getTimeViewBackground());
        textView.setGravity(17);
        int iLIZLLL = C0X7D.LIZLLL(3, this);
        int iLIZLLL2 = C0X7D.LIZLLL(2, this);
        textView.setPadding(iLIZLLL, iLIZLLL2, iLIZLLL, iLIZLLL2);
        return textView;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.b = getMeasuredWidth() / 2;
        float measuredHeight = (getMeasuredHeight() / 2) + this.f;
        this.c = measuredHeight;
        C08GJ c08gj = this.i;
        float f = this.b;
        c08gj.LIZ = f;
        c08gj.LIZIZ = measuredHeight;
        C08GJ c08gj2 = this.j;
        int i3 = this.g;
        int i4 = this.h;
        c08gj2.LIZ = i3 + f;
        c08gj2.LIZIZ = i4 + measuredHeight;
        C08GJ c08gj3 = this.k;
        c08gj3.LIZ = f - i3;
        c08gj3.LIZIZ = i4 + measuredHeight;
        RippleView rippleView = this.p;
        if (rippleView != null) {
            rippleView.f = f;
            rippleView.g = measuredHeight;
            rippleView.invalidate();
        }
    }

    public static C08GJ LIZIZ(C08GJ c08gj, C08GJ c08gj2, float f) {
        float f2 = c08gj.LIZ;
        float f3 = c08gj.LIZIZ;
        float f4 = c08gj.LIZJ;
        return new C08GJ(f2 + ((c08gj2.LIZ - f2) * f), f3 + ((c08gj2.LIZIZ - f3) * f), f4 + ((c08gj2.LIZJ - f4) * f));
    }
}
