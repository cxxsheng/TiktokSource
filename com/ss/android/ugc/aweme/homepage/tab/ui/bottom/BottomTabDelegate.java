package com.ss.android.ugc.aweme.homepage.tab.ui.bottom;

import X.C085200Dn;
import X.C1013803r3;
import X.C1383480lzr;
import X.C1758680vl1;
import X.C1761040vop;
import X.C1918820zvJ;
import X.C1BNM;
import X.C1BVJ;
import X.C1BXP;
import X.C1FJ0;
import X.C1FJ4;
import X.C1FJN;
import X.C2207811BMi;
import X.C2208711BPu;
import X.C2210251BVs;
import X.C2234501CQz;
import X.C2307681FEl;
import X.C2307701FEn;
import X.C2307841FFb;
import X.C2307911FFi;
import X.C2308761FIp;
import X.C2308811FIu;
import X.C2308821FIv;
import X.C782350Ufm;
import X.InterfaceC2210261BVt;
import X.InterfaceC2307941FFl;
import X.InterfaceC2308021FFt;
import X.InterfaceC2308771FIq;
import X.RunnableC1339800krP;
import Y.AUListenerS211S0100000_26;
import Y.AUListenerS232S0100000_50;
import Y.AUListenerS5S0100001_26;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.Property;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.animation.Animation;
import android.view.animation.PathInterpolator;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.badge.DuxBadgeView;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.lottie.LottieAnimationView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.bottom.BottomTabStageHelper;
import com.ss.android.ugc.aweme.experiment.HpBottomTabIconTextStyleExp;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManager;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManagerOp;
import com.ss.android.ugc.aweme.homepage.antiburn.ab.AntiBurnBugfixBottomRightIconExp;
import com.ss.android.ugc.aweme.homepage.experiment.HomeGrayConfigMigrateExp;
import com.ss.android.ugc.aweme.homepage.experiment.HomepageOptimizeBubbleBadgeAnimationExp;
import com.ss.android.ugc.aweme.homepage.experiment.HpBottomTabViewLoadOptimizeExp;
import com.ss.android.ugc.aweme.homepage.log.PLog;
import com.ss.android.ugc.aweme.homepage.skin.HomepageBottomSkinManager;
import com.ss.android.ugc.aweme.homepage.tab.IHomePageTabConfigApi;
import com.ss.android.ugc.aweme.homepage.tab.ab.BottomTabDrawablePreloadOptAB;
import com.ss.android.ugc.aweme.homepage.tab.ab.BottomTabRightIconScaleAB;
import com.ss.android.ugc.aweme.homepage.tab.preload.IDrawablePreload;
import com.ss.android.ugc.aweme.homepage.tab.ui.bottom.BottomTabDelegate;
import com.ss.android.ugc.aweme.homepage.tab.ui.lottie.HomeLottieView;
import com.ss.android.ugc.aweme.legou.biz.api.LegouBizServiceDefault;
import com.ss.android.ugc.aweme.log.ab.HpHomeLogPerformanceOptExp;
import com.ss.android.ugc.aweme.main.experiment.ScreenInBurnStrategyV6Experiment;
import com.ss.android.ugc.aweme.message.model.SimpleUser;
import com.ss.android.ugc.aweme.service.MainTopbarIconService;
import com.ss.android.ugc.aweme.service.MainTopbarIconServiceImpl;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import com.ss.ugc.aweme.large_font_mode_api.scale.ViewZoomApiKt;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.AFLambdaS348S0000000_50;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.ALambdaS881S0100000_50;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import t.TimonTransmit;

/* loaded from: classes47.dex */
public final class BottomTabDelegate implements InterfaceC2210261BVt {
    public static final /* synthetic */ KProperty<Object>[] T;
    public SimpleUser A;
    public String B;
    public final C2308811FIu C;
    public final Lazy D;
    public final Lazy E;
    public C1FJ0 F;
    public final Lazy G;
    public final C2308761FIp H;
    public int I;

    /* renamed from: J, reason: collision with root package name */
    public final int f10386J;
    public final int K;
    public String L;
    public C1BNM M;
    public boolean N;

    /* renamed from: O, reason: collision with root package name */
    public final Lazy f10387O;
    public C2307841FFb P;
    public C2307701FEn Q;
    public boolean R;
    public final Lazy S;
    public final Context a;
    public final C2210251BVs b;
    public final String c;
    public final boolean d;
    public final View e;
    public final DuxTextView f;
    public DuxImageView g;
    public DuxImageView h;
    public final View i;
    public final DuxTextView j;
    public final DuxImageView k;
    public RemoteImageView l;

    /* renamed from: m, reason: collision with root package name */
    public View f10388m;
    public SmartImageView n;
    public final RelativeLayout o;
    public final RelativeLayout p;
    public HomeLottieView q;
    public final ViewGroup r;
    public View s;

    /* renamed from: t, reason: collision with root package name */
    public DuxTextView f10389t;
    public DuxBadgeView u;
    public DuxBadgeView v;
    public DuxBadgeView w;
    public LottieAnimationView x;
    public final DuxImageView y;
    public int z;

    @Override // X.InterfaceC2210261BVt
    public final void LJJIJLIJ() {
    }

    @Override // X.C1BW5
    public final C2307701FEn LJIIIZ() {
        return this.Q;
    }

    @Override // X.InterfaceC2210261BVt
    public final RelativeLayout getContentLayout() {
        return this.p;
    }

    @Override // X.InterfaceC2209031BRa
    public final String getCurrentTabId() {
        return this.c;
    }

    @Override // X.InterfaceC2210271BVu
    public final SimpleUser getCurrentUser() {
        return this.A;
    }

    @Override // X.InterfaceC2210261BVt
    public final int getNowImageRes() {
        return this.z;
    }

    @Override // X.InterfaceC2210261BVt
    public final TextView getTabCountDot() {
        return this.v;
    }

    @Override // X.InterfaceC2210261BVt
    public final String getTabDesc() {
        return this.B;
    }

    @Override // X.InterfaceC2210261BVt
    public final View getTabDot() {
        return this.h;
    }

    @Override // X.InterfaceC2210561BWx
    public final ImageView getTabDotImage() {
        return this.y;
    }

    @Override // X.InterfaceC2210261BVt
    public final void LJIILLIIL() {
        C2307841FFb c2307841FFb = this.P;
        if (c2307841FFb != null) {
            c2307841FFb.LJII = true;
        }
    }

    @Override // X.C1BW5
    public final void LIZ() {
        if (this.I == 3) {
            LJJJJJL(this.f10386J);
        }
    }

    @Override // X.InterfaceC2210271BVu
    public final boolean LJFF() {
        C2307841FFb c2307841FFb = this.P;
        if (c2307841FFb != null) {
            return c2307841FFb.LJFF;
        }
        return false;
    }

    @Override // X.InterfaceC2210271BVu
    public final boolean LJIIJJI() {
        C2307841FFb c2307841FFb = this.P;
        if (c2307841FFb != null) {
            return c2307841FFb.LJ;
        }
        return false;
    }

    @Override // X.C1BW5
    public final boolean LJIILIIL() {
        HomeLottieView homeLottieView = this.q;
        if (homeLottieView == null || homeLottieView.getVisibility() != 0) {
            return false;
        }
        return true;
    }

    @Override // X.C1BW4
    public final boolean LJIJI() {
        LottieAnimationView lottieAnimationView = this.x;
        if (lottieAnimationView == null || lottieAnimationView.getVisibility() != 0) {
            return false;
        }
        return true;
    }

    public final ViewGroup LJIJJLI() {
        Object value = this.G.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ViewGroup) value;
    }

    public final C1FJ0 LJJ() {
        return (C1FJ0) this.D.getValue();
    }

    public final View LJJIL() {
        if (this.H != null) {
            return null;
        }
        return this.o;
    }

    @Override // X.InterfaceC2210261BVt
    public final TextView getTabTitle() {
        C2308761FIp c2308761FIp = this.H;
        if (c2308761FIp != null) {
            return c2308761FIp.getTabTitle();
        }
        return this.f;
    }

    @Override // X.InterfaceC2210261BVt
    public final View getView() {
        View view = this.e;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("view");
            return null;
        }
        return view;
    }

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(BottomTabDelegate.class, "currentStage", "getCurrentStage()Lcom/ss/android/ugc/aweme/bottom/BottomTabStage;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl);
        T = new KProperty[]{mutablePropertyReference1Impl};
    }

    @Override // X.C1BW4
    public final String getBadgeText() {
        DuxBadgeView duxBadgeView;
        CharSequence text;
        String string;
        if (!ViewUtils.LJI(this.w) || (duxBadgeView = this.w) == null || (text = duxBadgeView.getText()) == null || (string = text.toString()) == null) {
            return "";
        }
        return string;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v8, types: [T, java.lang.Object] */
    public final C1FJ0 LJIIJ() {
        C2308811FIu c2308811FIu = this.C;
        KProperty<Object> property = T[0];
        c2308811FIu.getClass();
        Intrinsics.checkNotNullParameter(property, "property");
        if (c2308811FIu.LIZIZ == 0 && !c2308811FIu.LIZJ) {
            c2308811FIu.LIZJ = true;
            c2308811FIu.LIZIZ = c2308811FIu.LIZ.invoke();
        }
        T t2 = c2308811FIu.LIZIZ;
        Intrinsics.checkNotNull(t2);
        return (C1FJ0) t2;
    }

    @Override // X.InterfaceC2210261BVt
    public final void LJJIIJ() {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS232S0100000_50(this, 9));
        valueAnimatorOfFloat.setDuration(((Number) this.f10387O.getValue()).longValue());
        valueAnimatorOfFloat.start();
    }

    @Override // X.InterfaceC2210261BVt
    public final void LJJIIZ() {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.1FFg
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationStart(animation);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationCancel(animation);
                if (this.a.b.isSelected()) {
                    this.a.b.LJJJ();
                }
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationEnd(animation);
                if (this.a.b.isSelected()) {
                    this.a.b.LJJJ();
                }
            }
        });
        valueAnimatorOfFloat.setDuration(300L);
        valueAnimatorOfFloat.start();
    }

    @Override // X.InterfaceC2210261BVt
    public final void LJJIJIL() {
        InterfaceC2307941FFl operator = this.b.getOperator();
        if (operator != null && operator.LIZJ()) {
            return;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS232S0100000_50(this, 10));
        valueAnimatorOfFloat.setDuration(((Number) this.f10387O.getValue()).longValue());
        valueAnimatorOfFloat.start();
    }

    public final void LJJIZ() {
        C2307841FFb c2307841FFb;
        UrlModel urlModel;
        C1761040vop c1761040vop;
        RemoteImageView remoteImageView;
        DuxImageView duxImageView = this.h;
        if (duxImageView != null) {
            ViewExtensionsKt.makeGone(duxImageView);
        }
        DuxBadgeView duxBadgeView = this.u;
        if (duxBadgeView != null) {
            ViewExtensionsKt.makeGone(duxBadgeView);
        }
        if (this.N && LJIIJJI() && (c2307841FFb = this.P) != null && (urlModel = c2307841FFb.LIZJ) != null && (c1761040vop = c2307841FFb.LIZLLL) != null && (remoteImageView = c2307841FFb.LIZ.l) != null) {
            c2307841FFb.LJ(urlModel, remoteImageView, c1761040vop, false, true, null);
        }
    }

    public final boolean LJJJI() {
        DuxTextView duxTextView;
        CharSequence text;
        String string;
        Integer intOrNull;
        if (!ViewUtils.LJI(this.v)) {
            if (ViewUtils.LJI(this.f10389t) && (duxTextView = this.f10389t) != null && (text = duxTextView.getText()) != null && (string = text.toString()) != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(string)) != null && intOrNull.intValue() > 0) {
                return true;
            }
            return false;
        }
        return true;
    }

    public final void LJJJIL() {
        Double dLJIIIIZZ;
        C1FJ4 c1fj4 = C1FJ4.LIZ;
        Context context = this.a;
        String str = this.c;
        View view = this.s;
        DuxImageView duxImageView = this.h;
        DuxBadgeView duxBadgeView = this.v;
        DuxBadgeView duxBadgeView2 = this.w;
        DuxBadgeView duxBadgeView3 = this.u;
        DuxTextView duxTextView = this.f10389t;
        LottieAnimationView lottieAnimationView = this.x;
        HomeLottieView homeLottieView = this.q;
        InterfaceC2307941FFl operator = this.b.getOperator();
        if (operator != null) {
            dLJIIIIZZ = operator.LJIIIIZZ();
        } else {
            dLJIIIIZZ = null;
        }
        c1fj4.h4(context, str, view, duxImageView, duxBadgeView, duxBadgeView2, duxBadgeView3, duxTextView, lottieAnimationView, homeLottieView, dLJIIIIZZ);
    }

    @Override // X.C1BW4
    public final int getBadgeCount() {
        String strValueOf;
        CharSequence text;
        try {
            if (LJJJI()) {
                DuxBadgeView duxBadgeView = this.v;
                if (duxBadgeView != null) {
                    text = duxBadgeView.getText();
                } else {
                    text = null;
                }
                strValueOf = String.valueOf(text);
            } else {
                strValueOf = "";
            }
            return Integer.parseInt(strValueOf);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ho.tab.ui.bot.bot10", "gbadcou", "java/lang/Exception", ProfileManager.VERSION);
            return 0;
        }
    }

    @Override // X.C1BW4
    public final int getBadgeStyle() {
        if (LJJJI()) {
            return 2;
        }
        if (ViewUtils.LJI(this.h) || ViewUtils.LJI(this.u)) {
            return 1;
        }
        if (!ViewUtils.LJI(this.w)) {
            return 0;
        }
        return 3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v4, types: [X.1FG1] */
    public final void LIZJ() {
        KeyEvent.Callback callbackInflate;
        if (this.q == null) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            View view = this.e;
            HomeLottieView homeLottieView = null;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("view");
                view = null;
            }
            ViewStub viewStub = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._4rc_res_0x7f0ac764);
            if (viewStub != null) {
                callbackInflate = viewStub.inflate();
            } else {
                callbackInflate = null;
            }
            if (callbackInflate instanceof HomeLottieView) {
                homeLottieView = (HomeLottieView) callbackInflate;
            }
            this.q = homeLottieView;
            if (homeLottieView != null) {
                String tabId = this.c;
                C2210251BVs tabViewContext = this.b;
                ?? r1 = new C1FJN() { // from class: X.1FG1
                    @Override // X.C1FJN
                    public final void LJIIJ() {
                        this.LIZ.LJJJJJL(3);
                    }

                    @Override // X.C1FJN
                    public final void onExit() {
                        BottomTabDelegate bottomTabDelegate = this.LIZ;
                        bottomTabDelegate.getClass();
                        IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
                        if (bottomTabAbility != null) {
                            bottomTabAbility.hideLottieTask(bottomTabDelegate.c, 2);
                        }
                        BottomTabDelegate bottomTabDelegate2 = this.LIZ;
                        bottomTabDelegate2.LJJJJJL(bottomTabDelegate2.f10386J);
                    }

                    @Override // X.C1FJN
                    public final void LJIIIZ(int i, Throwable th, String str, boolean z) {
                        InterfaceC2307941FFl operator = this.LIZ.b.getOperator();
                        if (operator != null) {
                            operator.LJIIIZ(i, th, str, z);
                        }
                        if (!z) {
                            BottomTabDelegate bottomTabDelegate = this.LIZ;
                            bottomTabDelegate.getClass();
                            IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
                            if (bottomTabAbility != null) {
                                bottomTabAbility.hideLottieTask(bottomTabDelegate.c, -1);
                            }
                            BottomTabDelegate bottomTabDelegate2 = this.LIZ;
                            bottomTabDelegate2.LJJJJJL(bottomTabDelegate2.f10386J);
                        }
                    }
                };
                Intrinsics.checkNotNullParameter(tabId, "tabId");
                Intrinsics.checkNotNullParameter(tabViewContext, "tabViewContext");
                homeLottieView.a.LJJ(tabId, tabViewContext, r1);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("doEnsureAnimView ");
            sb.append(this.c);
            sb.append(" consume: ");
            sb.append(SystemClock.elapsedRealtime() - jElapsedRealtime);
            sb.append("ms");
            StringBuilderCache.release(sb);
        }
    }

    /* JADX WARN: Type inference failed for: r0v11, types: [T, kotlin.Unit] */
    public final void LJJJ() {
        DuxBadgeView duxBadgeView = this.w;
        if (duxBadgeView != null) {
            duxBadgeView.setClickable(false);
        }
        DuxBadgeView duxBadgeView2 = this.w;
        if (duxBadgeView2 != null) {
            duxBadgeView2.setLines(1);
        }
        DuxBadgeView duxBadgeView3 = this.w;
        if (duxBadgeView3 != null) {
            duxBadgeView3.setMode(3);
        }
        DuxBadgeView duxBadgeView4 = this.v;
        if (duxBadgeView4 != null) {
            duxBadgeView4.setClickable(false);
        }
        DuxBadgeView duxBadgeView5 = this.v;
        if (duxBadgeView5 != null) {
            duxBadgeView5.setLines(1);
        }
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Unit.INSTANCE;
        }
        callScope.getCallResult();
        C1FJ4 c1fj4 = C1FJ4.LIZ;
        c1fj4.N3(this.h);
        c1fj4.T3(this.u);
        c1fj4.l4(this.v);
        c1fj4.j4(this.f10389t);
        c1fj4.u3(this.f10389t);
        c1fj4.F3(this.w);
        LJJJIL();
    }

    @Override // X.InterfaceC2210261BVt
    public final View getRefreshTab() {
        KeyEvent.Callback callbackInflate;
        boolean zBooleanValue;
        View refreshTab;
        Boolean value;
        if (this.g == null) {
            View view = this.e;
            DuxImageView duxImageView = null;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("view");
                view = null;
            }
            ViewStub viewStub = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._43u_res_0x7f0ac959);
            if (viewStub != null) {
                callbackInflate = viewStub.inflate();
            } else {
                callbackInflate = null;
            }
            if (callbackInflate instanceof DuxImageView) {
                duxImageView = (DuxImageView) callbackInflate;
            }
            this.g = duxImageView;
            if (this.d && duxImageView != null) {
                duxImageView.setImageDrawable(this.a.getResources().getDrawable(R.drawable.__res_0x7f082431));
            }
            IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
            if (bottomTabAbility != null && (value = bottomTabAbility.getViewModel().a.getValue()) != null) {
                zBooleanValue = value.booleanValue();
            } else {
                zBooleanValue = true;
            }
            C1013803r3.LIZ(zBooleanValue, this.g);
            if (!ScreenInBurnStrategyV6Experiment.LIZ() && (refreshTab = getRefreshTab()) != null) {
                C1918820zvJ.LIZ.getClass();
                refreshTab.setAlpha(C1918820zvJ.LIZ("bottom", false));
            }
        }
        return this.g;
    }

    public final void LJIIIIZZ() {
        boolean z;
        View viewInflate;
        View view = this.s;
        if (view != null && this.f10388m != null) {
            z = false;
        } else {
            z = true;
        }
        View view2 = null;
        if (view == null) {
            View view3 = this.e;
            if (view3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("view");
                view3 = null;
            }
            ViewStub viewStub = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id._43v_res_0x7f0ac95a);
            if (viewStub != null) {
                viewInflate = viewStub.inflate();
            } else {
                viewInflate = null;
            }
            this.s = viewInflate;
            View view4 = this.e;
            if (view4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("view");
                view4 = null;
            }
            this.v = (DuxBadgeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.zt5);
            View view5 = this.e;
            if (view5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("view");
                view5 = null;
            }
            this.w = (DuxBadgeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view5, R.id.zt8);
            View view6 = this.e;
            if (view6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("view");
                view6 = null;
            }
            this.h = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view6, R.id.ztz);
            View view7 = this.e;
            if (view7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("view");
                view7 = null;
            }
            this.x = (LottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view7, R.id.zt7);
        }
        if (this.f10388m == null) {
            View view8 = this.e;
            if (view8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("view");
                view8 = null;
            }
            this.f10388m = ((ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view8, R.id._43s_res_0x7f0ac957)).inflate();
            View view9 = this.e;
            if (view9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("view");
                view9 = null;
            }
            RemoteImageView remoteImageView = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view9, R.id.nnt);
            this.l = remoteImageView;
            C1FJ4 c1fj4 = C1FJ4.LIZ;
            c1fj4.H4(remoteImageView);
            c1fj4.q4(this.l);
            View view10 = this.e;
            if (view10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("view");
                view10 = null;
            }
            this.u = (DuxBadgeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view10, R.id.zt0);
            View view11 = this.e;
            if (view11 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("view");
            } else {
                view2 = view11;
            }
            this.f10389t = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.zt3);
        }
        if (z) {
            LJJJ();
        }
    }

    @Override // X.InterfaceC2210261BVt
    public final void LJJIII() {
        float fFloatValue;
        IHomeBottomTabAbility bottomTabAbility;
        C782350Ufm viewModel;
        MutableLiveData<Float> mutableLiveData;
        Float value;
        this.b.setRefreshing(false);
        LJIJJLI().setVisibility(0);
        if (this.R) {
            LJIIJ().LJII();
        }
        C1FJ0 c1fj0 = this.F;
        if (c1fj0 != null) {
            LJIL(c1fj0, 1);
            this.F = null;
        }
        if (this.R) {
            this.R = false;
            return;
        }
        if (getRefreshTab() == null) {
            return;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        valueAnimatorOfFloat.setDuration(200L);
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS211S0100000_26(this, 19));
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.1FIt
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                ViewUtils.LJIILJJIL(false, this.a.getRefreshTab());
            }
        });
        if (((Boolean) AntiBurnBugfixBottomRightIconExp.LIZ.getValue()).booleanValue() && (bottomTabAbility = EzHomePage.getBottomTabAbility()) != null && (viewModel = bottomTabAbility.getViewModel()) != null && (mutableLiveData = viewModel.c) != null && (value = mutableLiveData.getValue()) != null) {
            fFloatValue = value.floatValue();
        } else {
            fFloatValue = 1.0f;
        }
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat2.setDuration(200L);
        valueAnimatorOfFloat2.addUpdateListener(new AUListenerS5S0100001_26(fFloatValue, this, 0));
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat2, new AnimatorListenerAdapter() { // from class: X.1FFh
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                View view;
                Intrinsics.checkNotNullParameter(animation, "animation");
                View view2 = this.a.s;
                if (view2 != null) {
                    view2.setAlpha(1.0f);
                }
                if (this.a.LJIIJJI()) {
                    InterfaceC2307941FFl operator = this.a.b.getOperator();
                    if (operator != null && operator.LJIIL() && (view = this.a.f10388m) != null) {
                        view.setVisibility(0);
                        return;
                    }
                    return;
                }
                this.a.o.setVisibility(0);
            }
        });
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.play(valueAnimatorOfFloat).before(valueAnimatorOfFloat2);
        animatorSet.start();
    }

    @Override // X.InterfaceC2210261BVt
    public final void LJJIIJZLJL() {
        InterfaceC2307941FFl operator;
        View view;
        this.b.setRefreshing(true);
        if (LJIIJ().LJI()) {
            this.R = true;
            return;
        }
        this.o.setVisibility(8);
        SmartImageView smartImageView = this.n;
        if (smartImageView != null) {
            smartImageView.setAlpha(0.0f);
        }
        if (LJIIJJI() && (operator = this.b.getOperator()) != null && operator.LJIIL() && (view = this.f10388m) != null) {
            view.setVisibility(4);
        }
        View view2 = this.s;
        if (view2 != null) {
            view2.setAlpha(0.0f);
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(getRefreshTab(), "scaleX", 0.0f, 1.0f);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(getRefreshTab(), "scaleY", 0.0f, 1.0f);
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(getRefreshTab(), "alpha", 0.0f, 1.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.play(objectAnimatorOfFloat).with(objectAnimatorOfFloat2).with(objectAnimatorOfFloat3);
        animatorSet.setDuration(100L);
        animatorSet.start();
        ViewUtils.LJIILJJIL(true, getRefreshTab());
        ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(getRefreshTab(), "scaleX", 1.0f, 0.8f, 1.0f);
        objectAnimatorOfFloat4.setDuration(200L);
        ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(getRefreshTab(), "scaleY", 1.0f, 0.8f, 1.0f);
        objectAnimatorOfFloat5.setDuration(200L);
        final ObjectAnimator objectAnimatorOfFloat6 = ObjectAnimator.ofFloat(getRefreshTab(), "rotation", 0.0f, -360.0f);
        objectAnimatorOfFloat6.setDuration(650L);
        objectAnimatorOfFloat6.setRepeatMode(1);
        objectAnimatorOfFloat6.setRepeatCount(1000);
        TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat6, new AnimatorListenerAdapter() { // from class: X.1FFm
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationRepeat(animation);
                if (!this.a.b.a) {
                    objectAnimatorOfFloat6.setRepeatCount(0);
                }
            }
        });
        AnimatorSet animatorSet2 = new AnimatorSet();
        animatorSet2.play(objectAnimatorOfFloat4).with(objectAnimatorOfFloat5);
        animatorSet2.start();
        TimonTransmit.android_animation_Animator_addListener(animatorSet2, new AnimatorListenerAdapter() { // from class: X.03bF
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationEnd(animation);
                objectAnimatorOfFloat6.start();
            }
        });
        LJIJJLI().setVisibility(8);
        if (!Intrinsics.areEqual(LJIIJ(), LJJ())) {
            this.F = LJIIJ();
            LJIL(LJJ(), 0);
        }
    }

    @Override // X.InterfaceC2210261BVt
    public final void setNowImageRes(int i) {
        this.z = i;
    }

    @Override // X.InterfaceC2210261BVt
    public final void setTabDesc(String str) {
        this.B = str;
    }

    @Override // X.InterfaceC2210261BVt
    public final void setTabText(String str) throws Resources.NotFoundException {
        LJIJ(str, false, false);
    }

    @Override // X.InterfaceC2210261BVt
    public final void LJIIZILJ(Animation animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        this.r.startAnimation(animation);
    }

    @Override // X.InterfaceC2210271BVu
    public final void LJI(boolean z) {
        C2307841FFb c2307841FFb;
        InterfaceC2307941FFl operator = this.b.getOperator();
        if (operator != null && operator.LJIIL() && this.f10388m != null && (c2307841FFb = this.P) != null) {
            c2307841FFb.LIZLLL(z);
        }
    }

    @Override // X.C1BWW
    public final void LJIJJ(Animation animation) {
        if (animation == null) {
            SmartImageView smartImageView = this.n;
            if (smartImageView != null) {
                smartImageView.setVisibility(8);
                return;
            }
            return;
        }
        animation.setAnimationListener(new Animation.AnimationListener() { // from class: X.0hsI
            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationRepeat(Animation animation2) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationStart(Animation animation2) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationEnd(Animation animation2) {
                if (animation2 != null) {
                    animation2.setAnimationListener(null);
                }
                SmartImageView smartImageView2 = this.a.n;
                if (smartImageView2 != null) {
                    smartImageView2.setVisibility(8);
                }
            }
        });
        SmartImageView smartImageView2 = this.n;
        if (smartImageView2 == null) {
            return;
        }
        smartImageView2.startAnimation(animation);
    }

    public final void LJJJJJ(boolean z) {
        DuxBadgeView duxBadgeView;
        if (C085200Dn.LIZ) {
            boolean z2 = false;
            if (z && (duxBadgeView = this.v) != null && duxBadgeView.getVisibility() == 8) {
                z2 = true;
            }
            ViewCompat.setAccessibilityDelegate(this.b, new C1BXP(z2));
        }
    }

    public final Drawable LJJIJIIJIL(int i) {
        Object value = this.E.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        Drawable cacheDrawable = ((IDrawablePreload) value).getCacheDrawable(i);
        if (cacheDrawable == null) {
            Resources resources = this.b.getResources();
            if (resources != null) {
                return resources.getDrawable(i);
            }
            return null;
        }
        return cacheDrawable;
    }

    @Override // X.InterfaceC2210261BVt
    public final void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        C2207811BMi c2207811BMi = C2207811BMi.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("new fontScale: ");
        sb.append(newConfig.fontScale);
        c2207811BMi.LIZLLL("onConfigurationChanged", StringBuilderCache.release(sb));
        if (newConfig.fontScale != 1.0f) {
            HomeLottieView homeLottieView = this.q;
            if ((homeLottieView != null && homeLottieView.a.isLoading()) || this.I == 3) {
                LJJJJJL(this.f10386J);
            }
        }
    }

    @Override // X.C1BW4
    public final void LJIILL(int i) {
        DuxBadgeView duxBadgeView;
        if (i <= 0) {
            LJJIZ();
            DuxBadgeView duxBadgeView2 = this.v;
            if (duxBadgeView2 != null) {
                duxBadgeView2.hide();
            }
            DuxTextView duxTextView = this.f10389t;
            if (duxTextView != null) {
                duxTextView.setVisibility(8);
            }
            DuxBadgeView duxBadgeView3 = this.w;
            if (duxBadgeView3 != null) {
                duxBadgeView3.setVisibility(8);
                return;
            }
            return;
        }
        if (i == 1) {
            LJJIZ();
            return;
        }
        if (i == 2) {
            DuxBadgeView duxBadgeView4 = this.v;
            if (duxBadgeView4 != null) {
                duxBadgeView4.hide();
            }
            LJJJJJ(true);
            DuxTextView duxTextView2 = this.f10389t;
            if (duxTextView2 == null) {
                return;
            }
            duxTextView2.setVisibility(8);
            return;
        }
        if (i != 3 || (duxBadgeView = this.w) == null) {
            return;
        }
        duxBadgeView.setVisibility(8);
    }

    @Override // X.C1BWW
    public final void LJJII(Animation animation) {
        SmartImageView smartImageView;
        SmartImageView smartImageView2 = this.n;
        if (smartImageView2 != null) {
            smartImageView2.setVisibility(0);
        }
        if (animation != null) {
            animation.setAnimationListener(new Animation.AnimationListener() { // from class: X.1FA6
                @Override // android.view.animation.Animation.AnimationListener
                public final void onAnimationRepeat(Animation animation2) {
                }

                @Override // android.view.animation.Animation.AnimationListener
                public final void onAnimationStart(Animation animation2) {
                }

                @Override // android.view.animation.Animation.AnimationListener
                public final void onAnimationEnd(Animation animation2) {
                    if (animation2 != null) {
                        animation2.setAnimationListener(null);
                    }
                }
            });
            SmartImageView smartImageView3 = this.n;
            if (smartImageView3 != null) {
                smartImageView3.startAnimation(animation);
            }
        }
        if (((Boolean) BottomTabRightIconScaleAB.LIZ.getValue()).booleanValue() && LargeFontModeService.LIZ().isLargeFontMode() && (smartImageView = this.n) != null) {
            ViewZoomApiKt.LIZJ(smartImageView, 1.15f, 0.0f, null, true, 14);
        }
    }

    @Override // X.InterfaceC2210261BVt
    public final void setTabMaxAlpha(float f) {
        SmartImageView smartImageView;
        this.f.setAlphaMax(f);
        this.f.setAlpha(f);
        LJIJJLI().setAlpha(f);
        if (((Boolean) AntiBurnBugfixBottomRightIconExp.LIZ.getValue()).booleanValue()) {
            SmartImageView smartImageView2 = this.n;
            Float fValueOf = null;
            if (smartImageView2 != null && Float.valueOf(smartImageView2.getAlpha()) != null) {
                SmartImageView smartImageView3 = this.n;
                if (smartImageView3 != null) {
                    fValueOf = Float.valueOf(smartImageView3.getAlpha());
                }
                if (!Intrinsics.areEqual(fValueOf, 0.0f) && (smartImageView = this.n) != null) {
                    smartImageView.setAlpha(f);
                    return;
                }
                return;
            }
            return;
        }
        SmartImageView smartImageView4 = this.n;
        if (smartImageView4 == null) {
            return;
        }
        smartImageView4.setAlpha(f);
    }

    public final void LJJJJJL(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            View view = this.s;
                            if (view != null) {
                                view.setAlpha(1.0f);
                            }
                        } else {
                            DuxTextView duxTextView = this.f;
                            if (duxTextView != null) {
                                duxTextView.setVisibility(8);
                            }
                            View view2 = this.i;
                            if (view2 != null) {
                                view2.setVisibility(8);
                            }
                            HomeLottieView homeLottieView = this.q;
                            if (homeLottieView != null) {
                                homeLottieView.setVisibility(8);
                            }
                            View view3 = this.s;
                            if (view3 != null) {
                                view3.setAlpha(1.0f);
                            }
                            C2308761FIp c2308761FIp = this.H;
                            if (c2308761FIp != null) {
                                c2308761FIp.updateStyle(i);
                            }
                        }
                    } else {
                        HomeLottieView homeLottieView2 = this.q;
                        if (homeLottieView2 != null) {
                            homeLottieView2.setVisibility(8);
                        }
                        View view4 = this.s;
                        if (view4 != null) {
                            view4.setAlpha(1.0f);
                        }
                        DuxImageView duxImageView = this.g;
                        if (duxImageView != null) {
                            duxImageView.setVisibility(0);
                        }
                        C2308761FIp c2308761FIp2 = this.H;
                        if (c2308761FIp2 != null) {
                            c2308761FIp2.updateStyle(i);
                        } else {
                            DuxTextView duxTextView2 = this.f;
                            if (duxTextView2 != null) {
                                duxTextView2.setVisibility(8);
                            }
                            View view5 = this.i;
                            if (view5 != null) {
                                view5.setVisibility(8);
                            }
                            DuxTextView duxTextView3 = this.j;
                            if (duxTextView3 != null) {
                                duxTextView3.setVisibility(8);
                            }
                            DuxImageView duxImageView2 = this.k;
                            if (duxImageView2 != null) {
                                duxImageView2.setVisibility(8);
                            }
                        }
                    }
                } else {
                    LIZJ();
                    HomeLottieView homeLottieView3 = this.q;
                    if (homeLottieView3 != null) {
                        homeLottieView3.setVisibility(0);
                    }
                    View view6 = this.s;
                    if (view6 != null) {
                        view6.setAlpha(1.0f);
                    }
                    View view7 = this.f10388m;
                    if (view7 != null) {
                        view7.setVisibility(8);
                    }
                    C2308761FIp c2308761FIp3 = this.H;
                    if (c2308761FIp3 != null) {
                        c2308761FIp3.updateStyle(i);
                    } else {
                        DuxTextView duxTextView4 = this.f;
                        if (duxTextView4 != null) {
                            duxTextView4.setVisibility(8);
                        }
                        View view8 = this.i;
                        if (view8 != null) {
                            view8.setVisibility(8);
                        }
                        DuxTextView duxTextView5 = this.j;
                        if (duxTextView5 != null) {
                            duxTextView5.setVisibility(8);
                        }
                        DuxImageView duxImageView3 = this.k;
                        if (duxImageView3 != null) {
                            duxImageView3.setVisibility(8);
                        }
                    }
                }
            } else {
                HomeLottieView homeLottieView4 = this.q;
                if (homeLottieView4 != null) {
                    homeLottieView4.setVisibility(8);
                }
                View view9 = this.s;
                if (view9 != null) {
                    view9.setAlpha(1.0f);
                }
                C2308761FIp c2308761FIp4 = this.H;
                if (c2308761FIp4 != null) {
                    c2308761FIp4.updateStyle(i);
                } else {
                    DuxTextView duxTextView6 = this.f;
                    if (duxTextView6 != null) {
                        duxTextView6.setVisibility(8);
                    }
                    View view10 = this.i;
                    if (view10 != null) {
                        view10.setVisibility(0);
                    }
                    DuxTextView duxTextView7 = this.j;
                    if (duxTextView7 != null) {
                        duxTextView7.setVisibility(0);
                    }
                    DuxImageView duxImageView4 = this.k;
                    if (duxImageView4 != null) {
                        duxImageView4.setVisibility(0);
                    }
                }
            }
        } else {
            HomeLottieView homeLottieView5 = this.q;
            if (homeLottieView5 != null) {
                homeLottieView5.setVisibility(8);
            }
            View view11 = this.s;
            if (view11 != null) {
                view11.setAlpha(1.0f);
            }
            C2308761FIp c2308761FIp5 = this.H;
            if (c2308761FIp5 != null) {
                c2308761FIp5.updateStyle(i);
            } else {
                DuxTextView duxTextView8 = this.f;
                if (duxTextView8 != null) {
                    duxTextView8.setVisibility(0);
                }
                View view12 = this.i;
                if (view12 != null) {
                    view12.setVisibility(8);
                }
                DuxTextView duxTextView9 = this.j;
                if (duxTextView9 != null) {
                    duxTextView9.setVisibility(8);
                }
                DuxImageView duxImageView5 = this.k;
                if (duxImageView5 != null) {
                    duxImageView5.setVisibility(8);
                }
            }
        }
        if (this.I != i) {
            this.I = i;
            LJJJIL();
        }
        if (this.I != 3) {
            this.Q = null;
            IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
            if (bottomTabAbility != null) {
                bottomTabAbility.hideLottieTask(this.c, 4);
            }
            HomeLottieView homeLottieView6 = this.q;
            if (homeLottieView6 != null) {
                homeLottieView6.a.LJIJI();
            }
        }
    }

    public final void LIZIZ(float f, C2307911FFi avatarType) {
        Intrinsics.checkNotNullParameter(avatarType, "avatarType");
        C2308761FIp c2308761FIp = this.H;
        if (c2308761FIp != null) {
            c2308761FIp.LJIIJ(f, avatarType);
            HomeLottieView homeLottieView = this.q;
            if (homeLottieView != null) {
                homeLottieView.setAlpha(f);
            }
        }
    }

    @Override // X.C1BW5
    public final void LJIILJJIL(boolean z, boolean z2) {
        HomeLottieView homeLottieView;
        HomeLottieView homeLottieView2 = this.q;
        if (((homeLottieView2 != null && homeLottieView2.a.isLoading()) || this.I == 3) && (homeLottieView = this.q) != null) {
            homeLottieView.a.LJIJJ(null, z, z2);
        }
    }

    @Override // X.C1BUV
    public final void LJJIJL(String selectedTab, boolean z) {
        Intrinsics.checkNotNullParameter(selectedTab, "selectedTab");
        DuxImageView duxImageView = this.g;
        if (duxImageView == null) {
            return;
        }
        C1013803r3.LIZ(z, duxImageView);
        LJIIJ().LIZIZ(z);
    }

    @Override // X.C1BUU
    public final void LJJIIZI(boolean z, boolean z2) {
        this.b.setUnSelectedTitleAlpha(C2308821FIv.LIZ(z, false));
        this.b.setSelectedTitleAlpha(C2308821FIv.LIZ(z, true));
        C2308761FIp c2308761FIp = this.H;
        if (c2308761FIp != null) {
            c2308761FIp.LJFF(z, z2);
            return;
        }
        this.f.setAlpha(C2308821FIv.LIZ(z, z2));
        View view = this.i;
        if (view != null) {
            view.setAlpha(C2308821FIv.LIZ(z, z2));
        }
        C2308821FIv.LIZ.LJII(this.i, z, z2);
    }

    @Override // X.InterfaceC2209031BRa
    public final void LJJIJIIJI(C1BNM c1bnm, String str) throws Resources.NotFoundException {
        this.B = str;
        this.M = c1bnm;
        boolean z = false;
        LJIJ(str, false, false);
        InterfaceC2307941FFl operator = this.b.getOperator();
        if (operator != null && operator.LJIIIIZZ() != null) {
            LJJJIL();
        }
        C1FJ4 c1fj4 = C1FJ4.LIZ;
        float fK3 = c1fj4.K3();
        if (fK3 > 0.0f && c1fj4.c4()) {
            z = true;
        }
        this.N = z;
        this.P = new C2307841FFb(this, fK3);
    }

    public final void LJJJJIZL(boolean z, C2307911FFi avatarType) {
        HomeLottieView homeLottieView;
        Intrinsics.checkNotNullParameter(avatarType, "avatarType");
        C2308761FIp c2308761FIp = this.H;
        if (c2308761FIp != null) {
            c2308761FIp.LJIIIIZZ(z, avatarType);
            if (z) {
                int i = this.I;
                if (i == 3) {
                    HomeLottieView homeLottieView2 = this.q;
                    if (homeLottieView2 != null) {
                        homeLottieView2.setVisibility(0);
                        return;
                    }
                    return;
                }
                if (i != 1 || (homeLottieView = this.q) == null) {
                    return;
                }
                homeLottieView.setVisibility(8);
                return;
            }
            HomeLottieView homeLottieView3 = this.q;
            if (homeLottieView3 == null) {
                return;
            }
            homeLottieView3.setVisibility(8);
        }
    }

    public static void LJJJJI(View view, C1758680vl1 c1758680vl1) {
        if (((Boolean) HomepageOptimizeBubbleBadgeAnimationExp.LIZ.getValue()).booleanValue() && view.getAlpha() != 0.0f && c1758680vl1 != null && c1758680vl1.LIZ) {
            view.setAlpha(0.0f);
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.ALPHA, 0.0f, 1.0f);
            objectAnimatorOfFloat.setStartDelay(100L);
            objectAnimatorOfFloat.setDuration(300L);
            objectAnimatorOfFloat.setInterpolator(new PathInterpolator(0.4f, 0.0f, 0.2f, 1.0f));
            objectAnimatorOfFloat.start();
        }
    }

    public final void LJJJJ(boolean z, boolean z2) throws Resources.NotFoundException {
        Drawable drawable;
        InterfaceC2308771FIq interfaceC2308771FIq = C2308821FIv.LIZ;
        String tabId = this.c;
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Integer numLIZJ = C2308821FIv.LIZ.LIZJ(tabId, z2, z);
        if (numLIZJ != null) {
            int iIntValue = numLIZJ.intValue();
            DuxImageView duxImageView = this.k;
            if (duxImageView != null) {
                duxImageView.setSelected(z);
            }
            if (((Boolean) BottomTabDrawablePreloadOptAB.LIZ.getValue()).booleanValue()) {
                DuxImageView duxImageView2 = this.k;
                if (duxImageView2 != null) {
                    duxImageView2.setImageDrawable(LJJIJIIJIL(iIntValue));
                    return;
                }
                return;
            }
            DuxImageView duxImageView3 = this.k;
            if (duxImageView3 == null) {
                return;
            }
            Resources resources = this.b.getResources();
            if (resources != null) {
                drawable = resources.getDrawable(iIntValue);
            } else {
                drawable = null;
            }
            duxImageView3.setImageDrawable(drawable);
        }
    }

    @Override // X.C1BW5
    public final void LIZLLL(C2307681FEl params, Function0<Unit> callBack) {
        boolean zLJII;
        String strCurrentShowTab;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        boolean zJg0 = true;
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.getClass();
            zLJII = GlobalGrayManagerOp.LJII();
        } else {
            GlobalGrayManager.INSTANCE.getClass();
            if (GlobalGrayManager.LJIIIIZZ() && (GlobalGrayManager.LJI().LIZ() || GlobalGrayManager.LJI().LIZIZ() || GlobalGrayManager.LJI().LIZJ())) {
                zLJII = true;
            } else {
                zLJII = false;
            }
        }
        if (zLJII) {
            C2207811BMi c2207811BMi = C2207811BMi.LIZIZ;
            if (!HpHomeLogPerformanceOptExp.LIZ()) {
                c2207811BMi.getClass();
                PLog.LJFF("showAnim", "isGrayEnable");
            }
        } else if (HomepageBottomSkinManager.LIZ.LJIIIIZZ(false)) {
            C2207811BMi c2207811BMi2 = C2207811BMi.LIZIZ;
            if (!HpHomeLogPerformanceOptExp.LIZ()) {
                c2207811BMi2.getClass();
                PLog.LJFF("showAnim", "isSkinEnable");
            }
        } else {
            String str = params.LIZJ;
            String str2 = params.LJIIIIZZ;
            if (str2 == null) {
                str2 = "";
            }
            this.Q = new C2307701FEn(str, str2, params.LJIIJ);
            LIZJ();
            HomeLottieView homeLottieView = this.q;
            if (homeLottieView != null) {
                homeLottieView.setAnimation(params);
            }
            HomeLottieView homeLottieView2 = this.q;
            if (homeLottieView2 != null) {
                String str3 = this.c;
                IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
                if (bottomTabAbility != null) {
                    strCurrentShowTab = bottomTabAbility.currentShowTab();
                } else {
                    strCurrentShowTab = null;
                }
                boolean zAreEqual = Intrinsics.areEqual(str3, strCurrentShowTab);
                IHomeBottomTabAbility bottomTabAbility2 = EzHomePage.getBottomTabAbility();
                if (bottomTabAbility2 != null) {
                    zJg0 = bottomTabAbility2.jg0();
                }
                homeLottieView2.a.LJIJJ(callBack, zAreEqual, zJg0);
                return;
            }
            return;
        }
        IHomeBottomTabAbility bottomTabAbility3 = EzHomePage.getBottomTabAbility();
        if (bottomTabAbility3 != null) {
            bottomTabAbility3.hideLottieTask(this.c, 6);
        }
        LJJJJJL(this.f10386J);
    }

    @Override // X.C1BW4
    public final void LJIIL(int i, C1758680vl1 c1758680vl1) {
        String strValueOf;
        DuxTextView duxTextView;
        C2307841FFb c2307841FFb;
        UrlModel urlModel;
        C1761040vop c1761040vop;
        RemoteImageView remoteImageView;
        LJIIIIZZ();
        if (i <= 0) {
            DuxBadgeView duxBadgeView = this.v;
            if (duxBadgeView != null) {
                duxBadgeView.hide();
            }
            LJJJJJ(true);
            DuxTextView duxTextView2 = this.f10389t;
            if (duxTextView2 != null) {
                duxTextView2.setVisibility(8);
            }
            DuxBadgeView duxBadgeView2 = this.w;
            if (duxBadgeView2 != null) {
                duxBadgeView2.hide();
            }
            DuxImageView duxImageView = this.h;
            if (duxImageView != null) {
                ViewExtensionsKt.LJIIIIZZ(duxImageView);
                LJJJJI(duxImageView, c1758680vl1);
            }
            DuxBadgeView duxBadgeView3 = this.u;
            if (duxBadgeView3 != null) {
                ViewExtensionsKt.LJIIIIZZ(duxBadgeView3);
                LJJJJI(duxBadgeView3, c1758680vl1);
                if (this.N && LJIIJJI() && (c2307841FFb = this.P) != null && (urlModel = c2307841FFb.LIZJ) != null && (c1761040vop = c2307841FFb.LIZLLL) != null && (remoteImageView = c2307841FFb.LIZ.l) != null) {
                    c2307841FFb.LJ(urlModel, remoteImageView, c1761040vop, true, true, null);
                }
            }
            DuxImageView duxImageView2 = this.h;
            if (duxImageView2 != null) {
                TimonTransmit.android_view_View_post(duxImageView2, new RunnableC1339800krP("RedDot", duxImageView2));
                return;
            }
            return;
        }
        LJJIZ();
        DuxBadgeView duxBadgeView4 = this.w;
        if (duxBadgeView4 != null) {
            duxBadgeView4.hide();
        }
        LJIIIIZZ();
        DuxBadgeView duxBadgeView5 = this.v;
        if (duxBadgeView5 != null) {
            duxBadgeView5.setVisibility(0);
            duxBadgeView5.setCount(i);
            LJJJJI(duxBadgeView5, c1758680vl1);
            if (i > 99) {
                strValueOf = "99+";
            } else {
                strValueOf = String.valueOf(i);
            }
            C1BVJ.LIZ(this.v, strValueOf);
            InterfaceC2307941FFl operator = this.b.getOperator();
            if (operator != null && operator.LJIJJLI() && (duxTextView = this.f10389t) != null) {
                duxTextView.setVisibility(0);
                duxTextView.setText(strValueOf);
                C1BVJ.LIZ(duxTextView, strValueOf);
                LJJJJI(duxTextView, c1758680vl1);
            }
        }
        LJJJJJ(false);
        DuxBadgeView duxBadgeView6 = this.v;
        if (duxBadgeView6 == null) {
            return;
        }
        TimonTransmit.android_view_View_post(duxBadgeView6, new RunnableC1339800krP("NumberDot", duxBadgeView6));
    }

    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [T, X.1FJ0, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v3 */
    @Override // X.C1BWW
    public final void LJIL(C1FJ0 c1fj0, final int i) {
        final ?? LJJ;
        final C1FJ0 c1fj0LJIIJ = LJIIJ();
        if (c1fj0 == null) {
            LJJ = LJJ();
        } else {
            LJJ = c1fj0;
        }
        boolean zJg0 = true;
        if (i != 1 && i != 0) {
            if (this.F != null) {
                if (Intrinsics.areEqual(c1fj0, LJJ())) {
                    c1fj0 = null;
                }
                this.F = c1fj0;
            }
            if (this.b.a && (!Intrinsics.areEqual((Object) LJJ, LJJ()) || this.R)) {
                this.F = LJJ;
                return;
            }
        }
        if (Intrinsics.areEqual((Object) LJJ, LJIIJ())) {
            return;
        }
        if (!Intrinsics.areEqual((Object) LJJ, LJJ()) && LJIJJLI().indexOfChild(LJJ.LIZIZ) == -1) {
            LJJ.LIZIZ.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: X.1FIr
                @Override // android.view.View.OnAttachStateChangeListener
                public final void onViewDetachedFromWindow(View v) {
                    Intrinsics.checkNotNullParameter(v, "v");
                }

                @Override // android.view.View.OnAttachStateChangeListener
                public final void onViewAttachedToWindow(View v) {
                    boolean zJg02;
                    View view;
                    Intrinsics.checkNotNullParameter(v, "v");
                    C1FJ0 c1fj02 = LJJ;
                    if (c1fj02 != null && (view = c1fj02.LIZIZ) != null) {
                        view.removeOnAttachStateChangeListener(this);
                    }
                    C1FJ0 c1fj03 = LJJ;
                    this.getClass();
                    IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
                    if (bottomTabAbility != null) {
                        zJg02 = bottomTabAbility.jg0();
                    } else {
                        zJg02 = true;
                    }
                    c1fj03.LIZIZ(zJg02);
                    BottomTabStageHelper.LIZ(c1fj0LJIIJ, LJJ, i);
                }
            });
            if (LJJ.LIZIZ.getParent() != null) {
                ViewExtensionsKt.LJIIIZ(LJJ.LIZIZ);
            }
            LJIJJLI().addView(LJJ.LIZIZ, -1, -1);
        } else {
            IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
            if (bottomTabAbility != null) {
                zJg0 = bottomTabAbility.jg0();
            }
            LJJ.LIZIZ(zJg0);
            BottomTabStageHelper.LIZ(c1fj0LJIIJ, LJJ, i);
        }
        C2308811FIu c2308811FIu = this.C;
        KProperty<Object> property = T[0];
        c2308811FIu.getClass();
        Intrinsics.checkNotNullParameter(property, "property");
        c2308811FIu.LIZIZ = LJJ;
    }

    @Override // X.C1BWW
    public final void LJJIJ(int i, int i2) {
        boolean zBooleanValue;
        float fFloatValue;
        C782350Ufm viewModel;
        MutableLiveData<Float> mutableLiveData;
        Float value;
        int i3;
        Boolean value2;
        KeyEvent.Callback callbackInflate;
        if (this.n == null) {
            View view = this.e;
            SmartImageView smartImageView = null;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("view");
                view = null;
            }
            ViewStub viewStub = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.zko);
            if (viewStub != null) {
                callbackInflate = viewStub.inflate();
            } else {
                callbackInflate = null;
            }
            if (callbackInflate instanceof SmartImageView) {
                smartImageView = (SmartImageView) callbackInflate;
            }
            this.n = smartImageView;
        }
        IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
        if (bottomTabAbility != null && (value2 = bottomTabAbility.getViewModel().a.getValue()) != null) {
            zBooleanValue = value2.booleanValue();
        } else {
            zBooleanValue = true;
        }
        SmartImageView smartImageView2 = this.n;
        if (smartImageView2 != null) {
            if (zBooleanValue) {
                i3 = i;
            } else {
                i3 = i2;
            }
            smartImageView2.setImageResource(i3);
        }
        MainTopbarIconService mainTopbarIconServiceLJFF = MainTopbarIconServiceImpl.LJFF();
        SmartImageView smartImageView3 = this.n;
        Intrinsics.checkNotNull(smartImageView3);
        mainTopbarIconServiceLJFF.LIZLLL(smartImageView3, i, i2, true, false);
        SmartImageView smartImageView4 = this.n;
        if (smartImageView4 != null) {
            IHomeBottomTabAbility bottomTabAbility2 = EzHomePage.getBottomTabAbility();
            if (bottomTabAbility2 != null && (viewModel = bottomTabAbility2.getViewModel()) != null && (mutableLiveData = viewModel.c) != null && (value = mutableLiveData.getValue()) != null) {
                fFloatValue = value.floatValue();
            } else {
                fFloatValue = 1.0f;
            }
            smartImageView4.setAlpha(fFloatValue);
        }
    }

    /* JADX WARN: Type inference failed for: r0v20, types: [T, kotlin.Unit] */
    @Override // X.C1BW4
    public final void LJII(String str, C1758680vl1 c1758680vl1) {
        int paddingLeft;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        LJIIIIZZ();
        DuxBadgeView duxBadgeView = this.w;
        Intrinsics.checkNotNull(duxBadgeView);
        DuxBadgeView duxBadgeView2 = this.v;
        Intrinsics.checkNotNull(duxBadgeView2);
        DuxTextView duxTextView = this.f10389t;
        Intrinsics.checkNotNull(duxTextView);
        duxBadgeView2.hide();
        duxTextView.setText(str);
        duxTextView.setVisibility(0);
        LJJJJI(duxTextView, c1758680vl1);
        DuxImageView duxImageView = this.h;
        if (duxImageView != null) {
            duxImageView.setVisibility(8);
        }
        LJJIZ();
        if (duxBadgeView != null) {
            duxBadgeView.setVisibility(0);
        }
        duxBadgeView.setText(str);
        LJJJJI(duxBadgeView, c1758680vl1);
        C1BVJ.LIZ(duxTextView, str);
        duxTextView.measure(0, 1073741824);
        ViewGroup.LayoutParams layoutParams = duxBadgeView.getLayoutParams();
        TextPaint textPaint = new TextPaint();
        textPaint.setTextSize(duxBadgeView.getTextSize());
        C1FJ4 c1fj4 = C1FJ4.LIZ;
        if (c1fj4.y4()) {
            paddingLeft = UnitUtils.dp2px(c1fj4.H3()) * 2;
        } else {
            paddingLeft = duxBadgeView.getPaddingLeft() + duxBadgeView.getPaddingRight();
        }
        layoutParams.width = Math.max(((int) (textPaint.measureText(str) + paddingLeft)) + ((int) Math.ceil(UnitUtils.dp2px(1.0d))), duxBadgeView.getMinWidth());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxBadgeView, layoutParams);
        duxBadgeView.measure(0, 1073741824);
        int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, c1fj4.t3(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            if (duxBadgeView.getMeasuredWidth() >= iRoundToInt) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("showBadgeText ");
                sb.append(str);
                sb.append(", width=");
                sb.append(duxBadgeView.getMeasuredWidth());
                sb.append(", is large than ");
                sb.append(iRoundToInt);
                ALog.i("BottomTab", StringBuilderCache.release(sb));
                duxBadgeView.setVisibility(8);
                duxTextView.setVisibility(8);
                return;
            }
            if (this.f10386J != 1) {
                int iW3 = c1fj4.w3(duxBadgeView);
                ViewGroup.LayoutParams layoutParams2 = duxBadgeView.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2;
                int i = -iW3;
                marginLayoutParams.leftMargin = i;
                marginLayoutParams.setMarginStart(i);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxBadgeView, marginLayoutParams);
            }
            TimonTransmit.android_view_View_post(duxBadgeView, new RunnableC1339800krP("BadgeText", duxBadgeView));
            callResult.value = Unit.INSTANCE;
        }
        callScope.getCallResult();
    }

    @Override // X.C1BUU
    public final void LJ(int i, boolean z, boolean z2) throws Resources.NotFoundException {
        boolean zBooleanValue;
        Boolean value;
        C2308761FIp c2308761FIp = this.H;
        if (c2308761FIp != null) {
            c2308761FIp.LJ(i, z, z2);
        } else {
            this.f.setTextColor(i);
            DuxTextView duxTextView = this.j;
            if (duxTextView != null) {
                duxTextView.setTextColor(i);
            }
            LJJJJ(z2, z);
            ((IHomePageTabConfigApi) this.S.getValue()).LJFF();
        }
        int i2 = this.K;
        if (i2 != 1) {
            if (!z2) {
                i2 = 1;
            }
            C2308761FIp c2308761FIp2 = this.H;
            if (c2308761FIp2 != null) {
                c2308761FIp2.LJII(i2);
                return;
            }
            InterfaceC2308771FIq interfaceC2308771FIq = C2308821FIv.LIZ;
            String tabId = this.c;
            String str = this.L;
            if (str == null) {
                str = "";
            }
            IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
            if (bottomTabAbility != null && (value = bottomTabAbility.getViewModel().a.getValue()) != null) {
                zBooleanValue = value.booleanValue();
            } else {
                zBooleanValue = true;
            }
            boolean zIsSelected = this.b.isSelected();
            Intrinsics.checkNotNullParameter(tabId, "tabId");
            Pair pairLJIIL = C2308821FIv.LIZ.LJIIL(i2, tabId, str, zBooleanValue, zIsSelected);
            Drawable drawable = null;
            if (pairLJIIL == null) {
                return;
            }
            String str2 = (String) pairLJIIL.getFirst();
            Integer num = (Integer) pairLJIIL.getSecond();
            if (str2 == null) {
                return;
            }
            try {
                if (str2.length() == 0 || num == null || num.intValue() <= 0) {
                    return;
                }
                View view = this.i;
                if (view != null) {
                    view.setContentDescription(this.b.getResources().getString(R.string.__res_0x7f111ee9, str2));
                }
                DuxTextView duxTextView2 = this.j;
                if (duxTextView2 != null) {
                    duxTextView2.setText(str2);
                }
                DuxImageView duxImageView = this.k;
                if (duxImageView == null) {
                    return;
                }
                Resources resources = this.b.getResources();
                if (resources != null) {
                    drawable = resources.getDrawable(num.intValue());
                }
                duxImageView.setImageDrawable(drawable);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ho.tab.ui.bot.bot10", "chatabtewiccon2", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    @Override // X.InterfaceC2210261BVt
    public final void LJIJ(final String str, boolean z, boolean z2) throws Resources.NotFoundException {
        CharSequence text;
        Boolean value;
        Integer num;
        C2308761FIp c2308761FIp = this.H;
        if (c2308761FIp != null) {
            c2308761FIp.LJIIJJI(str, z, z2);
            return;
        }
        int i = this.f10386J;
        boolean zBooleanValue = true;
        if (i == 0) {
            if (!TextUtils.isEmpty(this.f.getText()) && TextUtils.equals(this.f.getText(), str) && this.I == 0) {
                return;
            }
            if (!z2) {
                LJJJJJL(0);
            }
            C1BNM c1bnm = this.M;
            if (c1bnm != null && (num = c1bnm.LJIIIZ) != null && num.intValue() == 1) {
                if (Intrinsics.areEqual(this.f.getText(), c1bnm.LJFF)) {
                    return;
                }
                this.f.setText(c1bnm.LJFF);
                this.f.setContentDescription(this.a.getResources().getString(R.string.__res_0x7f111ee9, c1bnm.LJFF));
                return;
            }
            if (!z) {
                this.f.setText(str);
                this.f.setContentDescription(this.a.getResources().getString(R.string.__res_0x7f111ee9, str));
                return;
            } else {
                final float alpha = this.f.getAlpha();
                this.f.animate().alpha(0.1f).setDuration(400L).setInterpolator(new C1383480lzr()).withEndAction(new Runnable() { // from class: X.0hsG
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.f.setText(str);
                        BottomTabDelegate bottomTabDelegate = this.a;
                        bottomTabDelegate.f.setContentDescription(bottomTabDelegate.a.getResources().getString(R.string.__res_0x7f111ee9, str));
                        this.a.f.animate().alpha(alpha).setDuration(400L).setInterpolator(new C1383480lzr()).start();
                    }
                }).start();
                return;
            }
        }
        if (i != 1) {
            return;
        }
        DuxTextView duxTextView = this.j;
        CharSequence text2 = null;
        if (duxTextView != null) {
            text = duxTextView.getText();
        } else {
            text = null;
        }
        if (!TextUtils.isEmpty(text)) {
            DuxTextView duxTextView2 = this.j;
            if (duxTextView2 != null) {
                text2 = duxTextView2.getText();
            }
            if (TextUtils.equals(text2, str) && this.I == 1) {
                return;
            }
        }
        if (!z2) {
            LJJJJJL(this.f10386J);
        }
        this.L = str;
        View view = this.i;
        if (view != null) {
            view.setContentDescription(this.b.getResources().getString(R.string.__res_0x7f111ee9, str));
        }
        DuxTextView duxTextView3 = this.j;
        if (duxTextView3 != null) {
            duxTextView3.setText(str);
        }
        IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
        if (bottomTabAbility != null && (value = bottomTabAbility.getViewModel().a.getValue()) != null) {
            zBooleanValue = value.booleanValue();
        }
        LJJJJ(this.b.isSelected(), zBooleanValue);
    }

    /* JADX WARN: Type inference failed for: r3v2, types: [T, X.1FJ0] */
    public BottomTabDelegate(C2210251BVs bottomTab, String tabType, boolean z) {
        int i;
        int iLJIIJJI;
        View refreshTab;
        DuxImageView duxImageView;
        Intrinsics.checkNotNullParameter(bottomTab, "bottomTab");
        Intrinsics.checkNotNullParameter(tabType, "tabType");
        C2308811FIu c2308811FIu = new C2308811FIu(new ALambdaS881S0100000_50(this, 213));
        this.C = c2308811FIu;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.D = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS881S0100000_50(this, 214));
        this.E = LazyKt__LazyJVMKt.lazy(AFLambdaS348S0000000_50.get$arr$(344));
        this.G = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS879S0100000_48(this, 164));
        this.K = 1;
        this.f10387O = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(935));
        this.S = LazyKt__LazyJVMKt.lazy(AFLambdaS348S0000000_50.get$arr$(345));
        this.b = bottomTab;
        Context context = bottomTab.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        this.a = context;
        int i2 = C1BVJ.LIZ;
        if (HpBottomTabViewLoadOptimizeExp.LIZ()) {
            i = R.layout.__res_0x7f0d1553;
        } else {
            i = R.layout.__res_0x7f0d1552;
        }
        View viewLIZIZ = C2234501CQz.LIZIZ(context, i, bottomTab, true, -1);
        Intrinsics.checkNotNullExpressionValue(viewLIZIZ, "getView(...)");
        this.e = viewLIZIZ;
        String strLIZIZ = C2208711BPu.LIZIZ(tabType);
        this.c = strLIZIZ != null ? strLIZIZ : tabType;
        this.d = z;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZIZ, R.id.content_layout);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.p = (RelativeLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZIZ, R.id.u7j);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        RelativeLayout relativeLayout = (RelativeLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.o = relativeLayout;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZIZ, R.id._0we_res_0x7f0aaefe);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        DuxTextView view = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        this.f = view;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZIZ, R.id.fuk);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.r = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        LegouBizServiceDefault.LJJIJLIJ().LJJIIZI();
        if (HpBottomTabIconTextStyleExp.LIZ()) {
            int iA4 = C1FJ4.LIZ.A4();
            this.f10386J = iA4;
            this.H = new C2308761FIp(this, relativeLayout, iA4);
        } else {
            Integer tabStyle = bottomTab.getTabStyle();
            if (tabStyle != null) {
                iLJIIJJI = tabStyle.intValue();
            } else {
                iLJIIJJI = C2308821FIv.LIZ.LJIIJJI();
            }
            this.f10386J = iLJIIJJI;
            this.H = null;
        }
        Intrinsics.checkNotNullExpressionValue(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZIZ, R.id._43q_res_0x7f0ac955), "findViewById(...)");
        if (!HpBottomTabIconTextStyleExp.LIZ() && this.f10386J == 1) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZIZ, R.id._43r_res_0x7f0ac956);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
            ((ViewStub) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5).inflate();
            this.i = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZIZ, R.id.zv0);
            DuxTextView duxTextView = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZIZ, R.id.zv1);
            this.j = duxTextView;
            DuxImageView duxImageView2 = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZIZ, R.id.zvz);
            this.k = duxImageView2;
            C1FJ4 c1fj4 = C1FJ4.LIZ;
            c1fj4.e4(duxTextView);
            c1fj4.w4(duxImageView2);
            C2308821FIv.LIZ.LJIIIZ(duxTextView, duxImageView2);
        }
        if (!HpBottomTabViewLoadOptimizeExp.LIZ()) {
            this.s = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZIZ, R.id._0kx_res_0x7f0aad1d);
            this.v = (DuxBadgeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZIZ, R.id.zt5);
            this.w = (DuxBadgeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZIZ, R.id.zt8);
            this.h = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZIZ, R.id.ztz);
            this.f10389t = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZIZ, R.id.zt3);
            this.u = (DuxBadgeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZIZ, R.id.zt0);
            this.x = (LottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZIZ, R.id.zt7);
            LJJJ();
            this.f10388m = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZIZ, R.id.zt1);
            this.l = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZIZ, R.id.nnt);
            this.n = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZIZ, R.id.nf__res_0x7f0a5a76);
            this.g = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZIZ, R.id.zvk);
            this.y = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZIZ, R.id.zt6);
            C1FJ4 c1fj42 = C1FJ4.LIZ;
            c1fj42.H4(this.l);
            c1fj42.q4(this.l);
            if (z && (duxImageView = this.g) != null) {
                duxImageView.setImageDrawable(context.getResources().getDrawable(R.drawable.__res_0x7f082431));
            }
            LJIJJLI();
            LJJ();
            ?? LJJ = LJJ();
            KProperty<Object> property = T[0];
            Intrinsics.checkNotNullParameter(property, "property");
            c2308811FIu.LIZIZ = LJJ;
        }
        C1FJ4.LIZ.v3(view);
        Intrinsics.checkNotNullParameter(view, "view");
        relativeLayout.setVisibility(0);
        ViewCompat.setAccessibilityDelegate(bottomTab, new C1BXP(false));
        C1918820zvJ.LIZ.getClass();
        float fLIZ = C1918820zvJ.LIZ("bottom", false);
        C2308761FIp c2308761FIp = this.H;
        if (c2308761FIp != null) {
            c2308761FIp.LJI(fLIZ);
        } else if (view instanceof DuxTextView) {
            Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.bytedance.dux.text.DuxTextView");
            view.setAlphaMax(fLIZ);
        }
        if (!HpBottomTabViewLoadOptimizeExp.LIZ() && !ScreenInBurnStrategyV6Experiment.LIZ() && (refreshTab = getRefreshTab()) != null) {
            refreshTab.setAlpha(fLIZ);
        }
    }

    @Override // X.InterfaceC2210271BVu
    public final void LJJI(SimpleUser simpleUser, C1761040vop c1761040vop, InterfaceC2308021FFt interfaceC2308021FFt, boolean z, Function0<Unit> callBack) {
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        UrlModel avatarThumb = null;
        if (simpleUser != null && simpleUser.getAvatarThumb() != null) {
            this.A = simpleUser;
            if (simpleUser != null) {
                avatarThumb = simpleUser.getAvatarThumb();
            }
            LJJIFFI(avatarThumb, c1761040vop, interfaceC2308021FFt, z, callBack);
        }
    }

    @Override // X.InterfaceC2210271BVu
    public final void LJJIFFI(UrlModel urlModel, C1761040vop c1761040vop, InterfaceC2308021FFt interfaceC2308021FFt, boolean z, Function0<Unit> callBack) {
        Boolean boolValueOf;
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        InterfaceC2307941FFl operator = this.b.getOperator();
        if (operator != null) {
            boolValueOf = Boolean.valueOf(operator.LJIIL());
        } else {
            boolValueOf = null;
        }
        if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
            LJIIIIZZ();
            C2307841FFb c2307841FFb = this.P;
            if (c2307841FFb != null) {
                c2307841FFb.LJFF(urlModel, c1761040vop, interfaceC2308021FFt, z, this.N, callBack);
            }
        }
    }
}
