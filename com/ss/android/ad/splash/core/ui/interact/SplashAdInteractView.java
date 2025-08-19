package com.ss.android.ad.splash.core.ui.interact;

import X.C0IOE;
import X.C0IOF;
import X.C0X7D;
import X.C0XNL;
import X.C10949049w;
import X.C1893680zGl;
import X.C18WZ;
import X.C18ZC;
import X.C18ZO;
import X.C18ZP;
import X.C18ZT;
import X.C18ZV;
import X.C21342318Xi;
import X.C21346118Yu;
import X.C2198208cb;
import X.RunnableC21347718Zk;
import X.ViewOnLayoutChangeListenerC19837412cj;
import Y.ACListenerS81S0100000_44;
import Y.AObjectS135S0000000_44;
import android.content.Context;
import android.graphics.Point;
import android.graphics.drawable.GradientDrawable;
import android.os.Message;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ForegroundColorSpan;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.Space;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ad.splash.utils.SplashAdLogger;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadTimer;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import defpackage.v2;
import java.util.Arrays;
import java.util.LinkedHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS403S0000000_44;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.ALambdaS981S0100000_44;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes40.dex */
public final class SplashAdInteractView extends RelativeLayout implements C0IOF {
    public final C18ZP a;
    public final C18ZV b;
    public PthreadTimer c;
    public final C0IOE d;
    public int e;
    public long f;
    public String g;
    public String h;
    public boolean i;
    public boolean j;
    public final LinearLayout k;
    public final ImageView l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f8332m;
    public final LinearLayout n;
    public final TextView o;
    public final Lazy p;
    public final Lazy q;

    private final TextView getMAdLabelTv() {
        return (TextView) this.p.getValue();
    }

    private final C10949049w getMCountDownView() {
        return (C10949049w) this.q.getValue();
    }

    private final TextView getMWiFiPreloadHintTv() {
        return (TextView) this.f8332m.getValue();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        PthreadTimer pthreadTimer = this.c;
        if (pthreadTimer != null) {
            SplashAdLogger.SHOW.d("InteractView", "splash_count_down. detach: timer canceled");
            pthreadTimer.cancel();
        }
        this.c = null;
    }

    public final void LIZ() {
        int iIntValue;
        if (C18WZ.LJIIIIZZ != null) {
            int i = this.a.LJ;
            if (i == 4) {
                this.l.setVisibility(4);
            } else {
                if (i != 4) {
                    iIntValue = ((Integer) AwemePaasTargetUtilsKt.call(new AObjectS135S0000000_44(0))).intValue();
                } else {
                    iIntValue = R.drawable.__res_0x7f080d8a;
                }
                C21346118Yu.LIZJ(iIntValue, this.l, new ALambdaS981S0100000_44(this, 7));
                if (this.a.LJFF) {
                    this.l.setVisibility(4);
                } else {
                    this.l.setVisibility(0);
                }
            }
        }
        if (C18WZ.LJIIIIZZ != null && ScreenUtils.getStatusBarHeight() != 0) {
            ViewGroup.LayoutParams layoutParams = this.k.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
            ((RelativeLayout.LayoutParams) layoutParams).topMargin = ScreenUtils.getStatusBarHeight();
        } else {
            LinearLayout linearLayout = this.k;
            ImageView imageView = this.l;
            if (imageView != null) {
                imageView.addOnLayoutChangeListener(new ViewOnLayoutChangeListenerC19837412cj(linearLayout, imageView));
            }
        }
        C18ZC c18zc = this.a.LIZ;
        if (c18zc != null) {
            this.e = (int) (this.f / 1000);
            getMCountDownView().setText(String.valueOf(this.e));
            getMCountDownView().setDuration(this.f);
            if (!TextUtils.isEmpty(c18zc.LJII)) {
                this.n.setVisibility(0);
                String str = c18zc.LJII;
                Intrinsics.checkNotNullExpressionValue(str, "skipInfo.text");
                this.g = str;
                this.i = c18zc.LJIIIIZZ;
                this.h = c18zc.LIZ;
                this.o.setText(LIZJ(this.e));
                if (!TextUtils.isEmpty(c18zc.LJFF)) {
                    this.o.setTextColor(C21342318Xi.LJIILIIL(c18zc.LJFF, "#ffffff"));
                    getMCountDownView().setTextColor(C21342318Xi.LJIILIIL(c18zc.LJFF, "#ffffff"));
                }
                if (!TextUtils.isEmpty(c18zc.LJI)) {
                    GradientDrawable gradientDrawable = new GradientDrawable();
                    gradientDrawable.setShape(1);
                    GradientDrawable gradientDrawableLIZJ = C2198208cb.LIZJ(12, getContext());
                    int iLJIILIIL = C21342318Xi.LJIILIIL(c18zc.LJI, "#32222222");
                    gradientDrawableLIZJ.setColor(iLJIILIIL);
                    gradientDrawable.setColor(iLJIILIIL);
                    this.o.setBackground(gradientDrawableLIZJ);
                    getMCountDownView().setBackground(gradientDrawable);
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.n, new ACListenerS81S0100000_44(this, 2));
            } else {
                this.n.setVisibility(8);
                RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
                layoutParams2.addRule(10, -1);
                int iLIZIZ = (int) C2198208cb.LIZIZ(getContext(), 16.0f);
                layoutParams2.setMargins(0, (int) C2198208cb.LIZIZ(getContext(), 16.0f), iLIZIZ, 0);
                layoutParams2.addRule(21, -1);
                layoutParams2.setMarginStart(0);
                layoutParams2.setMarginEnd(iLIZIZ);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(getMWiFiPreloadHintTv(), layoutParams2);
            }
            C0X7D.LIZ(this.n, this.o.getText());
            if (C18WZ.LJIIIIZZ != null) {
                getContext();
            }
        }
        String str2 = this.a.LIZLLL;
        if (str2 != null) {
            getMWiFiPreloadHintTv().setVisibility(0);
            getMWiFiPreloadHintTv().setText(str2);
        }
        C18ZO c18zo = this.a.LIZIZ;
        if (c18zo != null) {
            if (!TextUtils.isEmpty(c18zo.LIZLLL)) {
                getMAdLabelTv().setText(c18zo.LIZLLL);
            }
            if (!TextUtils.isEmpty(c18zo.LIZJ)) {
                getMAdLabelTv().setTextColor(C21342318Xi.LJIILIIL(c18zo.LIZJ, "#ffffff"));
            }
            if (!TextUtils.isEmpty(c18zo.LIZ)) {
                GradientDrawable gradientDrawableLIZJ2 = C2198208cb.LIZJ(2, getContext());
                gradientDrawableLIZJ2.setColor(C21342318Xi.LJIILIIL(c18zo.LIZ, "#32222222"));
                getMAdLabelTv().setBackground(gradientDrawableLIZJ2);
            }
        }
        C18ZO c18zo2 = this.a.LIZIZ;
        if (c18zo2 != null) {
            SplashAdLogger splashAdLogger = SplashAdLogger.SHOW;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("开屏新样式，position:");
            sb.append(c18zo2.LIZIZ);
            splashAdLogger.aLogI("InteractView", StringBuilderCache.release(sb), 0L);
            C2198208cb.LJ(getMWiFiPreloadHintTv());
            C2198208cb.LJ(getMAdLabelTv());
            C2198208cb.LJ(this.n);
            int i2 = c18zo2.LIZIZ;
            if (i2 != 1) {
                if (i2 != 3) {
                    C2198208cb.LIZ(getMWiFiPreloadHintTv(), this.k);
                    C2198208cb.LIZ(this.n, this.k);
                    if (c18zo2.LIZIZ != 0) {
                        getMAdLabelTv().setVisibility(8);
                    }
                } else {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("西瓜 TV 样式，是否可点击: ");
                    sb2.append(this.a.LJI);
                    sb2.append(", 是否可跳过: ");
                    sb2.append(this.a.LJII);
                    splashAdLogger.aLogI("InteractView", StringBuilderCache.release(sb2), 0L);
                    C18ZP c18zp = this.a;
                    if (!c18zp.LJI && !c18zp.LJII) {
                        getMCountDownView().setVisibility(0);
                        C2198208cb.LIZ(getMCountDownView(), this.k);
                    } else {
                        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, (int) C2198208cb.LIZIZ(getContext(), 40.0f));
                        int iLIZIZ2 = (int) C2198208cb.LIZIZ(getContext(), 44.0f);
                        layoutParams3.setMargins(0, (int) C2198208cb.LIZIZ(getContext(), 30.0f), iLIZIZ2, 0);
                        layoutParams3.setMarginStart(0);
                        layoutParams3.setMarginEnd(iLIZIZ2);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.n, layoutParams3);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.o, new LinearLayout.LayoutParams(-2, -1));
                        GradientDrawable gradientDrawableLIZJ3 = C2198208cb.LIZJ(20, getContext());
                        C18ZC c18zc2 = this.a.LIZ;
                        if (c18zc2 != null && !TextUtils.isEmpty(c18zc2.LJI)) {
                            gradientDrawableLIZJ3.setColor(C21342318Xi.LJIILIIL(c18zc2.LJI, "#32222222"));
                        } else {
                            gradientDrawableLIZJ3.setAlpha(153);
                            gradientDrawableLIZJ3.setColor(ViewCompat.MEASURED_STATE_MASK);
                        }
                        this.o.setPaddingRelative((int) C2198208cb.LIZIZ(getContext(), 14.0f), (int) C2198208cb.LIZIZ(getContext(), 8.0f), (int) C2198208cb.LIZIZ(getContext(), 14.0f), (int) C2198208cb.LIZIZ(getContext(), 7.0f));
                        this.o.setBackground(gradientDrawableLIZJ3);
                        this.o.setTextSize(1, 18.0f);
                        C2198208cb.LIZ(this.n, this.k);
                    }
                    if (!TextUtils.isEmpty(c18zo2.LIZLLL)) {
                        C18ZP c18zp2 = this.a;
                        if (c18zp2.LJI || !c18zp2.LJII) {
                            getMAdLabelTv().setVisibility(0);
                            RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams((int) C2198208cb.LIZIZ(getContext(), 40.0f), (int) C2198208cb.LIZIZ(getContext(), 22.0f));
                            layoutParams4.addRule(9);
                            layoutParams4.addRule(12);
                            int iLIZIZ3 = (int) C2198208cb.LIZIZ(getContext(), 8.0f);
                            layoutParams4.setMargins(iLIZIZ3, 0, 0, (int) C2198208cb.LIZIZ(getContext(), 8.0f));
                            layoutParams4.setMarginStart(iLIZIZ3);
                            layoutParams4.setMarginEnd(0);
                            getMAdLabelTv().setGravity(17);
                            GradientDrawable gradientDrawableLIZJ4 = C2198208cb.LIZJ(4, getContext());
                            if (!TextUtils.isEmpty(c18zo2.LIZ)) {
                                gradientDrawableLIZJ4.setColor(C21342318Xi.LJIILIIL(c18zo2.LIZ, "#32222222"));
                            } else {
                                gradientDrawableLIZJ4.setColor(ViewCompat.MEASURED_STATE_MASK);
                                gradientDrawableLIZJ4.setAlpha(153);
                            }
                            getMAdLabelTv().setBackground(gradientDrawableLIZJ4);
                            if (!TextUtils.isEmpty(c18zo2.LIZJ)) {
                                getMAdLabelTv().setTextColor(C21342318Xi.LJIILIIL(c18zo2.LIZJ, "#ffffff"));
                            } else {
                                getMAdLabelTv().setTextColor(-1);
                            }
                            getMAdLabelTv().setTextSize(1, 12.0f);
                            getMAdLabelTv().setText(c18zo2.LIZLLL);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(getMAdLabelTv(), layoutParams4);
                            C2198208cb.LIZ(getMAdLabelTv(), this);
                        }
                    }
                }
            } else {
                RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams(-1, -2);
                layoutParams5.setMargins(0, (int) C2198208cb.LIZIZ(getContext(), 14.0f), 0, 0);
                layoutParams5.setMarginStart(0);
                layoutParams5.setMarginEnd(0);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.k, layoutParams5);
                C2198208cb.LIZ(getMWiFiPreloadHintTv(), this.k);
                C2198208cb.LIZ(this.n, this.k);
                if (this.l.getVisibility() == 0) {
                    LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(-2, -2);
                    int iLIZIZ4 = (int) C2198208cb.LIZIZ(getContext(), 15.0f);
                    layoutParams6.setMargins(iLIZIZ4, (int) C2198208cb.LIZIZ(getContext(), 6.0f), 0, 0);
                    layoutParams6.setMarginStart(iLIZIZ4);
                    layoutParams6.setMarginEnd(0);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.l, layoutParams6);
                }
                if (getMWiFiPreloadHintTv().getVisibility() == 0) {
                    LinearLayout.LayoutParams layoutParams7 = new LinearLayout.LayoutParams(-2, -2);
                    getMWiFiPreloadHintTv().setTextSize(1, 13.0f);
                    getMWiFiPreloadHintTv().setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#e6ffffff"));
                    int iLIZIZ5 = (int) C2198208cb.LIZIZ(getContext(), 9.0f);
                    layoutParams7.setMargins(0, (int) C2198208cb.LIZIZ(getContext(), 8.5f), iLIZIZ5, 0);
                    layoutParams7.setMarginStart(0);
                    layoutParams7.setMarginEnd(iLIZIZ5);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(getMWiFiPreloadHintTv(), layoutParams7);
                    getMWiFiPreloadHintTv().setPaddingRelative(3, 3, 3, 3);
                    getMWiFiPreloadHintTv().setShadowLayer(2.0f, 0.0f, 0.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#a6000000"));
                }
                if (this.n.getVisibility() == 0) {
                    LinearLayout.LayoutParams layoutParams8 = new LinearLayout.LayoutParams(-2, (int) C2198208cb.LIZIZ(getContext(), 36.0f));
                    int iLIZIZ6 = (int) C2198208cb.LIZIZ(getContext(), 15.0f);
                    layoutParams8.setMargins(0, 0, iLIZIZ6, 0);
                    layoutParams8.setMarginStart(0);
                    layoutParams8.setMarginEnd(iLIZIZ6);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.n, layoutParams8);
                    this.o.setTextSize(1, 13.0f);
                }
            }
        }
        C18ZC c18zc3 = this.a.LIZ;
        if (c18zc3 != null && this.n.getVisibility() == 0 && this.n.getParent() != null) {
            LinearLayout linearLayout2 = this.n;
            int i3 = c18zc3.LIZIZ;
            int i4 = c18zc3.LIZJ;
            AFLambdaS403S0000000_44 aFLambdaS403S0000000_44 = AFLambdaS403S0000000_44.get$arr$(26);
            if (linearLayout2 != null) {
                View view = (View) linearLayout2.getParent();
                TimonTransmit.android_view_View_post(view, new RunnableC21347718Zk(view, linearLayout2, i3, i3, i4, i4, aFLambdaS403S0000000_44));
            }
            this.k.setPaddingRelative(0, 0, 0, c18zc3.LIZIZ);
        }
    }

    public final void LIZLLL(C18ZT c18zt) {
        int[] iArr = new int[2];
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(this.n, iArr);
        c18zt.LIZJ = new Point(iArr[0] + (this.n.getWidth() / 2), iArr[1] + (this.n.getHeight() / 2));
        QmiHandler.removeMessages2(this.d, 1);
        this.b.LIZIZ(c18zt);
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
                CatcherTrace.reportThrowable(e, "c.s.a.ad.spl.co.ui.int3.SplashAdInteractView", "com_ss_android_ad_splash_core_ui_interact_SplashAdInteractView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.C0IOF
    public final void handleMsg(Message msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        int i = msg.what;
        if (i == 1) {
            if (!this.j) {
                this.b.LIZ();
                return;
            }
            return;
        }
        if (i != 2) {
            return;
        }
        int i2 = this.e - 1;
        this.e = i2;
        SplashAdLogger splashAdLogger = SplashAdLogger.SHOW;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("splash count down. display seconds left: ");
        sb.append(this.e);
        splashAdLogger.d("InteractView", StringBuilderCache.release(sb));
        if (i2 == 0) {
            PthreadTimer pthreadTimer = this.c;
            if (pthreadTimer != null) {
                pthreadTimer.cancel();
            }
            this.c = null;
            return;
        }
        if (this.o.getVisibility() == 0 && this.i) {
            this.o.setText(LIZJ(i2));
        }
        if (getMCountDownView().getVisibility() != 0) {
            return;
        }
        C10949049w mCountDownView = getMCountDownView();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("");
        sb2.append(i2);
        mCountDownView.setText(StringBuilderCache.release(sb2));
    }

    public final CharSequence LIZJ(int i) {
        int i2;
        int i3 = i;
        if (i3 < 0) {
            i3 = 0;
        }
        C18ZP c18zp = this.a;
        C18ZO c18zo = c18zp.LIZIZ;
        if (c18zo != null) {
            if (c18zo.LIZIZ == 3) {
                if (c18zp.LJI) {
                    String str = String.format("%02d%s", Arrays.copyOf(new Object[]{Integer.valueOf(i3), this.h}, 2));
                    Intrinsics.checkNotNullExpressionValue(str, "format(format, *args)");
                    return LIZIZ(14, 18, this.g, "#4DFFFFFF", str);
                }
                if (c18zp.LJII) {
                    C18ZC c18zc = c18zp.LIZ;
                    if (c18zc != null) {
                        i2 = c18zc.LJIIIZ;
                    } else {
                        i2 = 0;
                    }
                    if (i3 > ((int) (this.f / 1000)) - i2) {
                        String str2 = String.format("%02d%s", Arrays.copyOf(new Object[]{Integer.valueOf(i3), this.h}, 2));
                        Intrinsics.checkNotNullExpressionValue(str2, "format(format, *args)");
                        return LIZIZ(14, 18, "广告", "#4DFFFFFF", str2);
                    }
                    String str3 = String.format("%02d%s", Arrays.copyOf(new Object[]{Integer.valueOf(i3), this.h}, 2));
                    Intrinsics.checkNotNullExpressionValue(str3, "format(format, *args)");
                    return LIZIZ(14, 18, this.g, "#4DFFFFFF", str3);
                }
                return this.g;
            }
            if (c18zo.LIZIZ == 2) {
                if (this.i) {
                    String str4 = String.format("%d%s", Arrays.copyOf(new Object[]{Integer.valueOf(i3), this.h}, 2));
                    Intrinsics.checkNotNullExpressionValue(str4, "format(format, *args)");
                    if (this.a.LJFF) {
                        return LIZIZ(13, 16, str4, "#66222222", this.g);
                    }
                    return LIZIZ(13, 16, str4, "#66F8F8F8", this.g);
                }
                return this.g;
            }
        }
        if (this.i) {
            String str5 = String.format("%d%s %s", Arrays.copyOf(new Object[]{Integer.valueOf(i3), this.h, this.g}, 3));
            Intrinsics.checkNotNullExpressionValue(str5, "format(format, *args)");
            return str5;
        }
        return this.g;
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        int i2;
        C18ZT c18zt;
        if (i == 4) {
            C18ZP c18zp = this.a;
            C18ZC c18zc = c18zp.LIZ;
            if (c18zc != null) {
                i2 = c18zc.LJIIIZ;
            } else {
                i2 = 0;
            }
            if (c18zp.LJII && this.e * 1000 <= this.f - (i2 * 1000)) {
                if (c18zc == null) {
                    c18zt = new C18ZT(0, false);
                } else {
                    c18zt = new C18ZT(c18zc.LJIIJ, false);
                }
                LIZLLL(c18zt);
            }
        }
        return super.onKeyDown(i, keyEvent);
    }

    public SplashAdInteractView(Context context, C18ZP interactInfo, C18ZV listener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(interactInfo, "interactInfo");
        Intrinsics.checkNotNullParameter(listener, "listener");
        new LinkedHashMap();
        super(context);
        this.a = interactInfo;
        this.b = listener;
        C0IOE c0ioe = new C0IOE(this);
        QmiHandler.setName2(c0ioe, "SplashAdInteractView_<init>_mHandler");
        this.d = c0ioe;
        this.g = "";
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, new RelativeLayout.LayoutParams(-1, -2));
        this.k = linearLayout;
        ImageView imageView = new ImageView(context);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        int iLIZIZ = (int) C2198208cb.LIZIZ(context, 14.0f);
        layoutParams.setMargins(iLIZIZ, iLIZIZ, 0, 0);
        layoutParams.setMarginStart(iLIZIZ);
        imageView.setVisibility(4);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, layoutParams);
        this.l = imageView;
        this.f8332m = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(context, 247));
        LinearLayout linearLayout2 = new LinearLayout(context);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, (int) C2198208cb.LIZIZ(context, 36.0f));
        int iLIZIZ2 = (int) C2198208cb.LIZIZ(context, 10.0f);
        layoutParams2.setMargins(0, (int) C2198208cb.LIZIZ(context, 8.0f), iLIZIZ2, 0);
        layoutParams2.setMarginStart(0);
        layoutParams2.setMarginEnd(iLIZIZ2);
        linearLayout2.setOrientation(0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout2, layoutParams2);
        linearLayout2.setVisibility(8);
        linearLayout2.setId(R.id.ytk);
        SceneContextHookUtil.setViewInvokePoint(linearLayout2, "com.ss.android.ad.splash.core.ui.interact.SplashAdInteractView.<init>()");
        this.n = linearLayout2;
        TextView textView = new TextView(context);
        try {
            textView.setBackgroundResource(R.drawable.__res_0x7f085c78);
        } catch (RuntimeException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.ad.spl.co.ui.int3.SplashAdInteractView", "<i", "java/lang/RuntimeException", ProfileManager.VERSION);
            SplashAdLogger.SHOW.e("InteractView", "error", e);
        }
        textView.setPaddingRelative((int) C2198208cb.LIZIZ(context, 10.0f), 0, (int) C2198208cb.LIZIZ(context, 10.0f), 0);
        textView.setGravity(17);
        textView.setTextSize(1, 12.0f);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, (int) C2198208cb.LIZIZ(context, 24.0f));
        layoutParams3.gravity = 17;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, layoutParams3);
        this.o = textView;
        this.p = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(context, 246));
        this.q = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(context, 85));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, new RelativeLayout.LayoutParams(-1, -1));
        this.k.addView(this.l);
        Space space = new Space(context);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(0, 1);
        layoutParams4.weight = 1.0f;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(space, layoutParams4);
        this.k.addView(space);
        getMWiFiPreloadHintTv().setText(R.string.__res_0x7f118503);
        textView.setText(R.string.__res_0x7f118501);
        String str = C18WZ.LIZ;
        this.n.addView(textView);
        addView(this.k);
    }

    public final SpannableString LIZIZ(int i, int i2, String str, String str2, String str3) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append("丨");
        sb.append(str3);
        SpannableString spannableString = new SpannableString(StringBuilderCache.release(sb));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new AbsoluteSizeSpan(18, true), 0, str.length(), 33);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new AbsoluteSizeSpan(i, true), str.length(), str.length() + 1, 33);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new ForegroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str2)), str.length(), str.length() + 1, 33);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new AbsoluteSizeSpan(i2, true), str.length() + 1, spannableString.length(), 33);
        int iMax = Math.max(18, Math.max(i, i2));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new C1893680zGl((int) C2198208cb.LIZIZ(getContext(), (-Math.abs(iMax - 18)) / 2)), 0, str.length(), 33);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new C1893680zGl((int) C2198208cb.LIZIZ(getContext(), (-Math.abs(iMax - i)) / 2)), str.length(), str.length() + 1, 33);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new C1893680zGl((int) C2198208cb.LIZIZ(getContext(), (-Math.abs(iMax - i2)) / 2)), str.length() + 1, spannableString.length(), 33);
        return spannableString;
    }
}
