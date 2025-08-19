package com.ss.android.ad.splash.creative;

import X.AbstractC21360818br;
import X.C0X7D;
import X.C0XNL;
import X.C18WR;
import X.C18YK;
import X.C18ZN;
import X.C21342218Xh;
import X.C21342318Xi;
import X.C21353318ae;
import X.C21359518be;
import X.C21366018ch;
import X.C21368618d7;
import X.C21380918f6;
import X.InterfaceC1095180eUr;
import X.InterfaceC21376018eJ;
import X.InterfaceC21381318fA;
import Y.ACListenerS81S0100000_44;
import android.content.Context;
import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.PointF;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.tasm.LynxView;
import com.ss.android.ad.splash.core.event.SplashMonitorEventManager;
import com.ss.android.ad.splash.creative.CreativeWaveDrawable;
import com.ss.android.ad.splash.creative.SplashCreativeContainerView;
import com.ss.android.ad.splash.utils.SplashAdLogger;
import defpackage.v2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS545S0200000_20;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class SplashCreativeContainerView extends C21366018ch {
    public final C21359518be d;
    public C21380918f6 e;
    public long f;
    public final Lazy g;

    private final LinearLayout getMBottomContainerView() {
        return (LinearLayout) this.g.getValue();
    }

    public final GradientDrawable getBackgroundLayer() {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColors(new int[]{GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#00000000"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#57000000")});
        gradientDrawable.setOrientation(GradientDrawable.Orientation.TOP_BOTTOM);
        gradientDrawable.setShape(0);
        gradientDrawable.setGradientType(0);
        return gradientDrawable;
    }

    @Override // X.C21366018ch, X.C18ZR
    public final void LJFF(int i) {
        super.LJFF(i);
        C21380918f6 c21380918f6 = this.e;
        if (c21380918f6 != null) {
            c21380918f6.LIZJ = null;
        }
    }

    public final void LJIIL(C18YK c18yk) {
        String str;
        HashMap<String, Object> map = new HashMap<>();
        map.put("refer", "ad_balloon");
        HashMap<String, Object> map2 = new HashMap<>();
        if (c18yk.LJII == 1) {
            str = "rise";
        } else {
            str = "fall";
        }
        map2.put("interact_type", str);
        AbstractC21360818br mEventCallBack = getMEventCallBack();
        if (mEventCallBack != null) {
            mEventCallBack.LJ("othershow", map, map2);
        }
    }

    @Override // X.C21366018ch, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.ad.spl.creative.SplashCreativeContainerView", "com_ss_android_ad_splash_creative_SplashCreativeContainerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v0, types: [X.0X6P, android.view.View] */
    public final void LJIIJ(C21368618d7 creativeArea) {
        String str;
        int i;
        C21342218Xh c21342218Xh;
        float f;
        float f2;
        Intrinsics.checkNotNullParameter(creativeArea, "creativeArea");
        this.f = System.currentTimeMillis();
        final C18YK c18yk = creativeArea.LIZLLL;
        if (c18yk != null) {
            C21342218Xh c21342218Xh2 = c18yk.LJ;
            if (c18yk.LIZ == 1) {
                SplashAdLogger.aLogI$default(SplashAdLogger.SHOW, "SplashCreative", "current render type is lynx", 0L, 4, null);
                C18ZN mStyleConfig = getMStyleConfig();
                if (mStyleConfig != null) {
                    f2 = mStyleConfig.LIZ;
                    f = mStyleConfig.LIZIZ;
                } else {
                    f = 0.0f;
                    f2 = 0.0f;
                }
                RectF rectF = new RectF(0.0f, 0.0f, f2, f);
                C21353318ae c21353318ae = new C21353318ae(c18yk.LIZIZ, c18yk.LIZLLL, c18yk.LIZJ);
                ArrayList arrayList = new ArrayList();
                C21342218Xh c21342218Xh3 = c18yk.LJ;
                if (c21342218Xh3 != null) {
                    arrayList.add(c21342218Xh3);
                }
                C21342218Xh c21342218Xh4 = c18yk.LJFF;
                if (c21342218Xh4 != null) {
                    arrayList.add(c21342218Xh4);
                }
                c21353318ae.LIZLLL = arrayList;
                C21380918f6 c21380918f6 = new C21380918f6(c21353318ae);
                Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "context");
                boolean zLIZ = c21380918f6.LIZ(context, rectF, new InterfaceC21381318fA() { // from class: X.18cq
                    @Override // X.InterfaceC21381318fA
                    public final void onFirstScreen() {
                    }

                    @Override // X.InterfaceC21381318fA
                    public final void onLoadSuccess() {
                        Lazy<SplashMonitorEventManager> lazy = SplashMonitorEventManager.LJ;
                        SplashMonitorEventManager splashMonitorEventManagerLIZ = C21331618Tf.LIZ();
                        SplashCreativeContainerView splashCreativeContainerView = this.LIZ;
                        long j = splashCreativeContainerView.f;
                        int i2 = splashCreativeContainerView.d.LIZ;
                        splashMonitorEventManagerLIZ.getClass();
                        SplashMonitorEventManager.LJII(0, j, i2, null, true);
                    }

                    @Override // X.InterfaceC21381318fA
                    public final void LIZIZ(LynxView rootViewModel) {
                        Intrinsics.checkNotNullParameter(rootViewModel, "rootViewModel");
                        SplashAdLogger.aLogI$default(SplashAdLogger.SHOW, "SplashCreative", "lynx view load success", 0L, 4, null);
                        this.LIZ.LJIIL(c18yk);
                        this.LIZ.addView(rootViewModel, 0);
                    }

                    @Override // X.InterfaceC21381318fA
                    public final void onFail(String str2) {
                        SplashAdLogger splashAdLogger = SplashAdLogger.SHOW;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("lynx view load fail, ");
                        sb.append(str2);
                        SplashAdLogger.aLogI$default(splashAdLogger, "SplashCreative", StringBuilderCache.release(sb), 0L, 4, null);
                        this.LIZ.LJIILIIL(c18yk, "data_load_fail");
                        Lazy<SplashMonitorEventManager> lazy = SplashMonitorEventManager.LJ;
                        SplashMonitorEventManager splashMonitorEventManagerLIZ = C21331618Tf.LIZ();
                        SplashCreativeContainerView splashCreativeContainerView = this.LIZ;
                        long j = splashCreativeContainerView.f;
                        int i2 = splashCreativeContainerView.d.LIZ;
                        splashMonitorEventManagerLIZ.getClass();
                        SplashMonitorEventManager.LJII(0, j, i2, null, false);
                        C21380918f6 c21380918f62 = this.LIZ.e;
                        if (c21380918f62 != null) {
                            c21380918f62.LIZJ = null;
                        }
                    }

                    @Override // X.InterfaceC21381318fA
                    public final void LIZ(int i2, int i3) {
                        String str2;
                        SplashAdLogger.aLogI$default(SplashAdLogger.SHOW, "SplashCreative", "lynx view click", 0L, 4, null);
                        SplashCreativeContainerView splashCreativeContainerView = this.LIZ;
                        C18YK c18yk2 = c18yk;
                        splashCreativeContainerView.getClass();
                        HashMap<String, Object> map = new HashMap<>();
                        if (c18yk2.LJII == 1) {
                            str2 = "rise";
                        } else {
                            str2 = "fall";
                        }
                        map.put("interact_type", str2);
                        splashCreativeContainerView.LJIILJJIL("ad_balloon", map);
                    }

                    @Override // X.InterfaceC21381318fA
                    public final void onReceivedError(int i2, String str2) {
                        SplashAdLogger splashAdLogger = SplashAdLogger.SHOW;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("lynx view onReceivedError, errorCode = ");
                        sb.append(i2);
                        sb.append(" info = ");
                        sb.append(str2);
                        SplashAdLogger.aLogI$default(splashAdLogger, "SplashCreative", StringBuilderCache.release(sb), 0L, 4, null);
                    }
                }, new InterfaceC1095180eUr() { // from class: X.18dC
                    @Override // X.InterfaceC1095180eUr
                    public final void LIZ() {
                        AbstractC21360818br abstractC21360818br = this.LIZ.d.LIZLLL;
                        if (abstractC21360818br != null) {
                            abstractC21360818br.LJFF(new PointF(0.0f, 0.0f), null, null);
                        }
                    }

                    @Override // X.InterfaceC1095180eUr
                    public void onEvent(String event, HashMap<String, Object> map, HashMap<String, Object> map2) {
                        Intrinsics.checkNotNullParameter(event, "event");
                        AbstractC21360818br abstractC21360818br = this.LIZ.d.LIZLLL;
                        if (abstractC21360818br != null) {
                            abstractC21360818br.LJ(event, map, map2);
                        }
                    }
                });
                this.e = c21380918f6;
                if (!zLIZ) {
                    LJIILIIL(c18yk, "app_tech_problem");
                }
            } else if (c21342218Xh2 != null && C21342318Xi.LJIL(c21342218Xh2.LIZLLL, C18WR.LJII())) {
                SplashAdLogger splashAdLogger = SplashAdLogger.SHOW;
                SplashAdLogger.aLogI$default(splashAdLogger, "SplashCreative", "current render type is native", 0L, 4, null);
                int i2 = c18yk.LJIIIIZZ;
                if ((i2 != 1 && i2 != 2) || ((c21342218Xh = c18yk.LJFF) != null && C21342318Xi.LJIL(c21342218Xh.LIZLLL, C18WR.LJII()))) {
                    Context context2 = getContext();
                    Intrinsics.checkNotNullExpressionValue(context2, "context");
                    CreativeElementContainerView creativeElementContainerView = new CreativeElementContainerView(context2, c18yk, c21342218Xh2);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(creativeElementContainerView, new FrameLayout.LayoutParams(-1, -1));
                    creativeElementContainerView.setOnElementClickListener(new InterfaceC21376018eJ() { // from class: X.18d5
                        @Override // X.InterfaceC21376018eJ
                        public final void LIZIZ(PointF clickPoint) {
                            Intrinsics.checkNotNullParameter(clickPoint, "clickPoint");
                            AbstractC21360818br mEventCallBack = this.LIZ.getMEventCallBack();
                            if (mEventCallBack != null) {
                                mEventCallBack.LJFF(new PointF(clickPoint.x, clickPoint.y), null, null);
                            }
                        }

                        @Override // X.InterfaceC21376018eJ
                        public final void LIZ(PointF clickPoint) {
                            String str2;
                            Intrinsics.checkNotNullParameter(clickPoint, "clickPoint");
                            SplashCreativeContainerView splashCreativeContainerView = this.LIZ;
                            C18YK c18yk2 = c18yk;
                            splashCreativeContainerView.getClass();
                            HashMap<String, Object> map = new HashMap<>();
                            if (c18yk2.LJII == 1) {
                                str2 = "rise";
                            } else {
                                str2 = "fall";
                            }
                            map.put("interact_type", str2);
                            splashCreativeContainerView.LJIILJJIL("ad_balloon", map);
                        }
                    });
                    addView(creativeElementContainerView, 0);
                    LJIIL(c18yk);
                } else {
                    SplashAdLogger.aLogI$default(splashAdLogger, "SplashCreative", "render native type, custom image no download", 0L, 4, null);
                    LJIILIIL(c18yk, "data_load_fail");
                }
            } else {
                LJIILIIL(c18yk, "app_tech_problem");
            }
        }
        C21342218Xh c21342218Xh5 = creativeArea.LIZ;
        if (c21342218Xh5 != null) {
            str = c21342218Xh5.LIZLLL;
        } else {
            str = null;
        }
        String strLJIILJJIL = C21342318Xi.LJIILJJIL(str);
        if (strLJIILJJIL == null) {
            strLJIILJJIL = "";
        }
        Context context3 = getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "context");
        int iLJ = C0X7D.LJ(context3, 180);
        Context context4 = getContext();
        Intrinsics.checkNotNullExpressionValue(context4, "context");
        int iLJ2 = C0X7D.LJ(context4, 10);
        Context context5 = getContext();
        Intrinsics.checkNotNullExpressionValue(context5, "context");
        int iLJ3 = C0X7D.LJ(context5, 90) + iLJ2;
        C18YK c18yk2 = creativeArea.LIZLLL;
        if (c18yk2 != null) {
            i = c18yk2.LJII;
        } else {
            i = 1;
        }
        Context context6 = getContext();
        Intrinsics.checkNotNullExpressionValue(context6, "context");
        ?? r8 = new FrameLayout(context6, iLJ, iLJ3, iLJ2, i, strLJIILJJIL) { // from class: X.0X6P
            public final Lazy a;
            public boolean b;
            public final Lazy c;
            public final Lazy d;
            public View.OnClickListener e;
            public final RectF f;

            private final CreativeWaveDrawable getMFirstWaveDrawable() {
                return (CreativeWaveDrawable) this.c.getValue();
            }

            private final CreativeWaveDrawable getMSecondWaveDrawable() {
                return (CreativeWaveDrawable) this.d.getValue();
            }

            private final float getMWaveWidth() {
                return ((Number) this.a.getValue()).floatValue();
            }

            @Override // android.view.ViewGroup, android.view.View
            public final void onAttachedToWindow() {
                super.onAttachedToWindow();
                getMFirstWaveDrawable().start();
                getMSecondWaveDrawable().start();
                this.b = true;
            }

            @Override // android.view.ViewGroup, android.view.View
            public final void onDetachedFromWindow() {
                super.onDetachedFromWindow();
                getMFirstWaveDrawable().stop();
                getMSecondWaveDrawable().stop();
            }

            public final void setOnButtonClickListener(View.OnClickListener listener) {
                Intrinsics.checkNotNullParameter(listener, "listener");
                this.e = listener;
            }

            @Override // android.view.View
            public final void onDraw(Canvas canvas) {
                Intrinsics.checkNotNullParameter(canvas, "canvas");
                super.onDraw(canvas);
                if (this.b) {
                    getMFirstWaveDrawable().draw(canvas);
                    getMSecondWaveDrawable().draw(canvas);
                }
            }

            @Override // android.view.View
            public final boolean verifyDrawable(Drawable who) {
                Intrinsics.checkNotNullParameter(who, "who");
                if (!super.verifyDrawable(who) && !Intrinsics.areEqual(who, getMFirstWaveDrawable()) && !Intrinsics.areEqual(who, getMSecondWaveDrawable())) {
                    return false;
                }
                return true;
            }

            @Override // android.view.View
            public final boolean onTouchEvent(MotionEvent event) {
                boolean zLIZ2;
                Intrinsics.checkNotNullParameter(event, "event");
                int action = event.getAction();
                if (action != 0) {
                    zLIZ2 = true;
                    if (action != 1) {
                        zLIZ2 = super.onTouchEvent(event);
                    } else if (LIZ(event.getX(), event.getY())) {
                        View.OnClickListener onClickListener = this.e;
                        if (onClickListener != null) {
                            onClickListener.onClick(this);
                        }
                    } else {
                        zLIZ2 = false;
                    }
                } else {
                    zLIZ2 = LIZ(event.getX(), event.getY());
                }
                Boolean boolValueOf = Boolean.valueOf(zLIZ2);
                if (boolValueOf != null) {
                    boolean zBooleanValue = boolValueOf.booleanValue();
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            v2.LIZJ(zBooleanValue, event, this);
                            return zBooleanValue;
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.ad.spl.creative.GiftButtonContainerView", "com_ss_android_ad_splash_creative_GiftButtonContainerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    return zBooleanValue;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }

            public final boolean LIZ(float f3, float f4) {
                RectF rectF2 = this.f;
                if (rectF2 == null) {
                    return false;
                }
                if (Math.hypot(((rectF2.left + rectF2.right) / r3) - f3, ((rectF2.top + rectF2.bottom) / r3) - f4) > rectF2.width() / 2) {
                    return false;
                }
                return true;
            }

            {
                Intrinsics.checkNotNullParameter(context6, "context");
                Intrinsics.checkNotNullParameter(strLJIILJJIL, "giftImagePath");
                new LinkedHashMap();
                super(context6);
                this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(context6, 251));
                this.c = LazyKt__LazyJVMKt.lazy(new Function0<CreativeWaveDrawable>() { // from class: com.ss.android.ad.splash.creative.GiftButtonContainerView$mFirstWaveDrawable$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ CreativeWaveDrawable invoke() {
                        CreativeWaveDrawable creativeWaveDrawable = new CreativeWaveDrawable(context6, strLJIILJJIL, i);
                        creativeWaveDrawable.setCallback(this);
                        return creativeWaveDrawable;
                    }
                });
                this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS545S0200000_20(context6, this, 30));
                setWillNotDraw(false);
                float f3 = iLJ;
                float f4 = iLJ3;
                RectF rectF2 = new RectF(0.0f, 0.0f, f3, f3);
                RectF rectF3 = new RectF(getMWaveWidth(), getMWaveWidth(), f3 - getMWaveWidth(), f3 - getMWaveWidth());
                RectF rectF4 = new RectF(rectF3.left, rectF3.top, rectF3.right, rectF3.bottom);
                this.f = rectF4;
                getMFirstWaveDrawable().LIZ(rectF3, rectF2, f4, rectF4, iLJ2);
                getMSecondWaveDrawable().LIZ(rectF3, rectF2, f4, null, 0);
                CreativeWaveDrawable mFirstWaveDrawable = getMFirstWaveDrawable();
                mFirstWaveDrawable.q = 100L;
                mFirstWaveDrawable.d.setColor(1476395007);
                mFirstWaveDrawable.invalidateSelf();
                CreativeWaveDrawable mSecondWaveDrawable = getMSecondWaveDrawable();
                mSecondWaveDrawable.q = 1000 + 100;
                mSecondWaveDrawable.d.setColor(1476395007);
                mSecondWaveDrawable.invalidateSelf();
            }
        };
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(iLJ, iLJ3);
        Context context7 = r8.getContext();
        Intrinsics.checkNotNullExpressionValue(context7, "context");
        layoutParams.topMargin = C0X7D.LJ(context7, 32);
        layoutParams.gravity = 1;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(r8, layoutParams);
        r8.setOnButtonClickListener(new ACListenerS81S0100000_44(this, 3));
        getMBottomContainerView().addView(r8);
        TextView textViewLJIIJJI = LJIIJJI(22.0f, -1);
        textViewLJIIJJI.setText(creativeArea.LIZIZ);
        getMBottomContainerView().addView(textViewLJIIJJI);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textViewLJIIJJI, new ACListenerS81S0100000_44(this, 4));
        TextView textViewLJIIJJI2 = LJIIJJI(12.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#BFFFFFFF"));
        textViewLJIIJJI2.setText(creativeArea.LIZJ);
        ViewGroup.LayoutParams layoutParams2 = textViewLJIIJJI2.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
        Context context8 = textViewLJIIJJI2.getContext();
        Intrinsics.checkNotNullExpressionValue(context8, "context");
        ((LinearLayout.LayoutParams) layoutParams2).topMargin = C0X7D.LJ(context8, 12);
        getMBottomContainerView().addView(textViewLJIIJJI2);
    }

    public final void LJIILJJIL(String str, HashMap<String, Object> map) {
        HashMap<String, Object> map2 = new HashMap<>();
        map2.put("refer", str);
        AbstractC21360818br mEventCallBack = getMEventCallBack();
        if (mEventCallBack != null) {
            mEventCallBack.LJI(null, new PointF(0.0f, 0.0f), map2, map, 0);
        }
    }

    public SplashCreativeContainerView(Context context, C21359518be complianceStyleProviderWrapper) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(complianceStyleProviderWrapper, "complianceStyleProviderWrapper");
        new LinkedHashMap();
        super(context, complianceStyleProviderWrapper);
        this.d = complianceStyleProviderWrapper;
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS545S0200000_20(context, this, 31));
    }

    public final void LJIILIIL(C18YK c18yk, String str) {
        String str2;
        HashMap<String, Object> map = new HashMap<>();
        map.put("refer", "ad_balloon");
        HashMap<String, Object> map2 = new HashMap<>();
        if (c18yk.LJII == 1) {
            str2 = "rise";
        } else {
            str2 = "fall";
        }
        map2.put("interact_type", str2);
        map2.put("fail_reason", str);
        AbstractC21360818br mEventCallBack = getMEventCallBack();
        if (mEventCallBack != null) {
            mEventCallBack.LJ("othershow_fail", map, map2);
        }
    }

    public final TextView LJIIJJI(float f, int i) {
        TextView textView = new TextView(getContext());
        textView.setTextSize(f);
        textView.setTextColor(i);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 1;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, layoutParams);
        textView.setShadowLayer(C0X7D.LIZIZ(1.0f, this), 0.0f, C0X7D.LIZIZ(1.0f, this), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#F2000000"));
        textView.getPaint().setMaskFilter(new BlurMaskFilter(C0X7D.LIZIZ(2.0f, this), BlurMaskFilter.Blur.SOLID));
        return textView;
    }
}
