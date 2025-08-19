package com.ss.android.ugc.aweme.homepage.tab.ui;

import X.C0L56;
import X.C1106104Ee;
import X.C11HD;
import X.C1214150hak;
import X.C1758680vl1;
import X.C19911112oc;
import X.C1BNM;
import X.C1BTG;
import X.C1BVU;
import X.C1BWX;
import X.C1BXE;
import X.C1CS3;
import X.C1FJ4;
import X.C1FJL;
import X.C1FJM;
import X.C20305914Qs;
import X.C2146908Mm;
import X.C2209671BTm;
import X.C2307651FEi;
import X.C2307681FEl;
import X.C2307691FEm;
import X.C2307701FEn;
import X.C2307971FFo;
import X.C2308041FFv;
import X.C2308821FIv;
import X.InterfaceC2308021FFt;
import X.InterfaceC2308771FIq;
import X.InterpolatorC836940Wld;
import Y.AUListenerS189S0100000_1;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.SystemClock;
import android.util.Property;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.ViewTreeObserver;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.view.animation.PathInterpolator;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieComposition;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.badge.DuxBadgeView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.keva.Keva;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.drawable.ScalingUtils;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.AutoPlayLottieView;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.homepage.experiment.HomeActivityLottieEffectControlExp;
import com.ss.android.ugc.aweme.homepage.experiment.HomepageOptimizeBubbleBadgeAnimationExp;
import com.ss.android.ugc.aweme.homepage.experiment.HpBugFixSwitchAvatarInBackground;
import com.ss.android.ugc.aweme.homepage.log.PLog;
import com.ss.android.ugc.aweme.homepage.tab.ab.HpBadgeAdapterBackgroundExp;
import com.ss.android.ugc.aweme.homepage.tab.ab.TopTabTitleOptExp;
import com.ss.android.ugc.aweme.homepage.tab.ab.TopTabTitleOverlappingRenderOpt;
import com.ss.android.ugc.aweme.homepage.tab.defaultimpl.HomePageDiffAbilityDefaultImpl;
import com.ss.android.ugc.aweme.homepage.tab.lottie.HomeTabLottieHambOptExp;
import com.ss.android.ugc.aweme.homepage.tab.lottie.HomeTabLottiePreloadExp;
import com.ss.android.ugc.aweme.homepage.tab.slomonitor.HomeTabLottieMobHelper;
import com.ss.android.ugc.aweme.homepage.tab.ui.HomeTopTabItemViewDelegate;
import com.ss.android.ugc.aweme.homepage.tab.util.ViewExtKt;
import com.ss.android.ugc.aweme.lancet.ImageStopLossLanect;
import com.ss.android.ugc.aweme.log.ab.HpHomeLogPerformanceOptExp;
import com.ss.android.ugc.aweme.main.experiment.ScreenInBurnStrategyV6Experiment;
import com.ss.android.ugc.aweme.message.model.SimpleUser;
import com.ss.android.ugc.aweme.service.MainTopbarIconService;
import com.ss.android.ugc.aweme.service.MainTopbarIconServiceImpl;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import defpackage.v2;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.ALambdaS160S0110000_50;
import kotlin.jvm.internal.ALambdaS881S0100000_50;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* loaded from: classes47.dex */
public final class HomeTopTabItemViewDelegate implements C1BVU, View.OnTouchListener, C1BXE {
    public static final Lazy<Integer> Q = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(495));
    public final C2308041FFv A;
    public C2307651FEi B;
    public C2307971FFo C;
    public C2307701FEn D;
    public int E;
    public int F;
    public Boolean G;
    public final Map<String, Boolean> H;
    public final Map<String, Boolean> I;

    /* renamed from: J, reason: collision with root package name */
    public boolean f10382J;
    public boolean K;
    public SimpleUser L;
    public C1BNM M;
    public boolean N;

    /* renamed from: O, reason: collision with root package name */
    public Runnable f10383O;
    public Integer P;
    public float a;
    public float b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int g;
    public final ViewGroup h;
    public final DuxTextView i;
    public View j;
    public AutoPlayLottieView k;
    public AutoPlayLottieView l;

    /* renamed from: m, reason: collision with root package name */
    public DuxBadgeView f10384m;
    public C1106104Ee n;
    public CustomRelativeLayout o;
    public RemoteImageView p;
    public DuxBadgeView q;
    public String r;
    public String s;

    /* renamed from: t, reason: collision with root package name */
    public String f10385t;
    public String u;
    public String v;
    public Integer w;
    public Integer x;
    public final C1FJL y;
    public C1FJM z;

    @Override // X.C1BVU
    public final C2307701FEn LJIIIZ() {
        return this.D;
    }

    @Override // X.C1BWL
    public final SmartImageView LJIIL() {
        return this.n;
    }

    @Override // X.C1BVU
    public final SimpleUser getCurrentUser() {
        return this.L;
    }

    @Override // X.C1BVU
    public final int getStyle() {
        return this.E;
    }

    @Override // X.C1BVU
    public final DuxTextView getTitleView() {
        return this.i;
    }

    @Override // X.C1BVU
    public final ViewGroup getView() {
        return this.h;
    }

    @Override // X.C1BWL
    public final int getWidth() {
        return this.h.getWidth();
    }

    public static boolean LJIJI() {
        ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
        if (topTabAbility == null) {
            return true;
        }
        return topTabAbility.isCurrentDarkMode(true);
    }

    public static boolean LJJ() {
        ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
        if (topTabAbility != null) {
            return topTabAbility.isTabScrolling();
        }
        return true;
    }

    @Override // X.C1BVU
    public final void F4() {
        ViewCompat.setAccessibilityDelegate(this.h, new AccessibilityDelegateCompat() { // from class: X.1Deu
            @Override // androidx.core.view.AccessibilityDelegateCompat
            public final void sendAccessibilityEvent(View host, int i) {
                Intrinsics.checkNotNullParameter(host, "host");
                if (i == 1) {
                    return;
                }
                if (!this.a.LJIJJ()) {
                    super.sendAccessibilityEvent(host, i);
                    return;
                }
                C1FJM c1fjm = this.a.z;
                if (c1fjm != null) {
                    CharSequence charSequenceLJJIJIIJIL = c1fjm.LJJIJIIJIL(-1, null);
                    if (charSequenceLJJIJIIJIL == null) {
                        charSequenceLJJIJIIJIL = host.getContentDescription();
                    }
                    host.setContentDescription(charSequenceLJJIJIIJIL);
                }
                super.sendAccessibilityEvent(host, i);
            }

            @Override // androidx.core.view.AccessibilityDelegateCompat
            public final void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfoCompat info) {
                HomeTopTabItemViewDelegate homeTopTabItemViewDelegate;
                C1FJM c1fjm;
                String strLJJIJIIJIL;
                String strRelease;
                String string;
                Intrinsics.checkNotNullParameter(host, "host");
                Intrinsics.checkNotNullParameter(info, "info");
                super.onInitializeAccessibilityNodeInfo(host, info);
                info.setClassName(TextView.class.getName());
                if (this.a.getBadgeStyle() != 0 && (c1fjm = (homeTopTabItemViewDelegate = this.a).z) != null && (strLJJIJIIJIL = c1fjm.LJJIJIIJIL(homeTopTabItemViewDelegate.getBadgeStyle(), this.a.getBadgeText())) != null) {
                    CharSequence contentDescription = info.getContentDescription();
                    if (contentDescription != null && (string = contentDescription.toString()) != null) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(string);
                        sb.append(strLJJIJIIJIL);
                        strRelease = StringBuilderCache.release(sb);
                    } else {
                        strRelease = null;
                    }
                    info.setContentDescription(strRelease);
                }
            }
        });
    }

    @Override // X.C1BVU
    public final void LIZ() throws Resources.NotFoundException, NumberFormatException {
        if (LJIL()) {
            LJJIJLIJ(0, true);
        }
    }

    @Override // X.C1BVU
    public final boolean LJFF() {
        C2307971FFo c2307971FFo = this.C;
        if (c2307971FFo != null && c2307971FFo.LIZLLL) {
            return true;
        }
        return false;
    }

    @Override // X.C1BVU
    public final boolean LJIIJJI() {
        C2307971FFo c2307971FFo = this.C;
        if (c2307971FFo != null && c2307971FFo.LJ) {
            return true;
        }
        return false;
    }

    public final boolean LJIL() {
        int i;
        if (!this.f10382J && (i = this.E) != 3 && i != 2) {
            return false;
        }
        return true;
    }

    @Override // X.C1BVU
    public final String getText() {
        return this.i.getText().toString();
    }

    @Override // X.C1BVU
    public final boolean j4() {
        C1FJM c1fjm = this.z;
        if (c1fjm != null) {
            c1fjm.j4();
            return false;
        }
        return false;
    }

    @Override // X.C1BVU
    public final C1106104Ee s4() {
        LJIILJJIL();
        C1106104Ee c1106104Ee = this.n;
        Intrinsics.checkNotNull(c1106104Ee);
        return c1106104Ee;
    }

    @Override // X.C1BVU
    public final Integer LIZIZ() {
        if (LJIL()) {
            C1FJM c1fjm = this.z;
            if (c1fjm != null && !c1fjm.isDarkMode()) {
                return this.x;
            }
            return this.w;
        }
        return null;
    }

    public final View LJIILL() {
        int i = this.E;
        if (i != 2 && i != 3) {
            return this.i;
        }
        View view = this.j;
        if (view != null) {
            return view;
        }
        return this.i;
    }

    public final boolean LJIJJ() {
        String strCurrentSelectTab;
        String str = this.r;
        ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
        if (topTabAbility != null) {
            strCurrentSelectTab = topTabAbility.currentSelectTab(false);
        } else {
            strCurrentSelectTab = null;
        }
        return Intrinsics.areEqual(str, strCurrentSelectTab);
    }

    public final boolean LJIJJLI() {
        ITopTabAbility topTabAbility;
        String str = this.r;
        if (str == null || (topTabAbility = EzHomePage.getTopTabAbility()) == null || !topTabAbility.isShowOnLast(str)) {
            return false;
        }
        return true;
    }

    @Override // X.C1BWL
    public final View getContentView() {
        int i = this.E;
        if (i != 2 && i != 3) {
            return this.i;
        }
        AutoPlayLottieView autoPlayLottieView = this.k;
        Intrinsics.checkNotNull(autoPlayLottieView);
        return autoPlayLottieView;
    }

    @Override // X.C1BWL
    public final int getExpectTabWidth() {
        View contentView = getContentView();
        int iLJIILLIIL = LJIILLIIL(false);
        if (iLJIILLIIL <= 0) {
            return -1;
        }
        return iLJIILLIIL + C1214150hak.LIZIZ(contentView) + C1214150hak.LIZJ(contentView);
    }

    @Override // X.C1BVU
    public final Integer t4() {
        DuxBadgeView duxBadgeView;
        if (this.E != 1 || (duxBadgeView = this.q) == null) {
            duxBadgeView = this.f10384m;
        }
        if (duxBadgeView == null || !ViewExtensionsKt.isVisibile(duxBadgeView)) {
            return null;
        }
        return Integer.valueOf(duxBadgeView.getBadgeStyle());
    }

    public final void LJJIIZ() {
        int expectTabWidth = (getExpectTabWidth() - UnitUtils.dp2px(C1FJ4.LIZ.I3())) / 2;
        RemoteImageView remoteImageView = this.p;
        if (remoteImageView != null) {
            C1214150hak.LJI(remoteImageView, expectTabWidth);
        }
        RemoteImageView remoteImageView2 = this.p;
        if (remoteImageView2 != null) {
            C1214150hak.LJII(remoteImageView2, expectTabWidth);
        }
    }

    public final void LJJIIZI() {
        DuxTextView duxTextView = this.i;
        Intrinsics.checkNotNull(duxTextView);
        LJJIJ(this, duxTextView, false, 6);
        AutoPlayLottieView autoPlayLottieView = this.k;
        if (autoPlayLottieView != null) {
            LJJIJ(this, autoPlayLottieView, true, 4);
        }
        AutoPlayLottieView autoPlayLottieView2 = this.l;
        if (autoPlayLottieView2 != null) {
            LJJIJ(this, autoPlayLottieView2, true, 4);
        }
        LJJIIZ();
        if (LJIJJLI()) {
            LJJII(LJIILL());
            LJJIFFI();
        }
    }

    public final void LJJIL() {
        int expectTabWidth = getExpectTabWidth();
        int width = this.h.getWidth();
        if (expectTabWidth > 0) {
            if (expectTabWidth != this.h.getLayoutParams().width || (width > 0 && expectTabWidth != width)) {
                this.h.getLayoutParams().width = expectTabWidth;
                this.h.requestLayout();
            }
        }
    }

    @Override // X.C1BVU
    public final int getBadgeStyle() {
        DuxBadgeView duxBadgeView;
        Integer numValueOf;
        if (this.E != 1 || (duxBadgeView = this.q) == null) {
            duxBadgeView = this.f10384m;
            if (duxBadgeView == null) {
                return 0;
            }
        }
        if (duxBadgeView.getVisibility() == 0 && (numValueOf = Integer.valueOf(duxBadgeView.getMode())) != null) {
            if (numValueOf.intValue() == 1) {
                return 1;
            }
            if (numValueOf.intValue() == 2) {
                return 2;
            }
            if (numValueOf.intValue() == 3) {
                return 3;
            }
            return 0;
        }
        return 0;
    }

    @Override // X.C1BVU
    public final String getBadgeText() {
        DuxBadgeView duxBadgeView = this.f10384m;
        boolean z = false;
        if (duxBadgeView != null && duxBadgeView.getVisibility() == 0) {
            z = true;
        }
        if (z) {
            DuxBadgeView duxBadgeView2 = this.f10384m;
            Intrinsics.checkNotNull(duxBadgeView2);
            int mode = duxBadgeView2.getMode();
            if (mode == 2 || mode == 3) {
                DuxBadgeView duxBadgeView3 = this.f10384m;
                Intrinsics.checkNotNull(duxBadgeView3);
                return duxBadgeView3.getText().toString();
            }
        }
        return "";
    }

    @Override // X.C1BWL
    public final int getRightAreaWidth() {
        int iLIZIZ;
        C1106104Ee c1106104Ee = this.n;
        int width = 0;
        if (c1106104Ee != null) {
            iLIZIZ = ViewExtKt.LIZIZ(c1106104Ee);
        } else {
            iLIZIZ = 0;
        }
        C1106104Ee c1106104Ee2 = this.n;
        if (c1106104Ee2 != null) {
            Intrinsics.checkNotNull(c1106104Ee2);
            if (c1106104Ee2.getWidth() == 0) {
                C1106104Ee c1106104Ee3 = this.n;
                Intrinsics.checkNotNull(c1106104Ee3);
                ViewGroup.LayoutParams layoutParams = c1106104Ee3.getLayoutParams();
                if (layoutParams != null) {
                    width = layoutParams.width;
                }
            } else {
                C1106104Ee c1106104Ee4 = this.n;
                Intrinsics.checkNotNull(c1106104Ee4);
                width = c1106104Ee4.getWidth();
            }
        }
        return iLIZIZ + width;
    }

    @Override // X.C1BVU
    public final void i4() {
        C2307971FFo c2307971FFo;
        DuxBadgeView duxBadgeView = this.f10384m;
        if (duxBadgeView != null) {
            duxBadgeView.setVisibility(8);
        }
        DuxBadgeView duxBadgeView2 = this.q;
        if (duxBadgeView2 != null) {
            duxBadgeView2.setVisibility(8);
        }
        if (LJIIJJI() && this.N && (c2307971FFo = this.C) != null && !c2307971FFo.LJIIIIZZ) {
            c2307971FFo.LIZ(false);
        }
    }

    @Override // X.C1BXE
    public final void unbind() {
        this.E = 0;
        this.K = true;
        AutoPlayLottieView autoPlayLottieView = this.k;
        if (autoPlayLottieView != null) {
            LJJIIJ(autoPlayLottieView);
        }
        AutoPlayLottieView autoPlayLottieView2 = this.l;
        if (autoPlayLottieView2 != null) {
            LJJIIJ(autoPlayLottieView2);
        }
        ((LinkedHashMap) this.H).clear();
        ((LinkedHashMap) this.I).clear();
    }

    public final void LJ() {
        if (this.j == null) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            this.j = ((ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.h, R.id._4sg_res_0x7f0ac791)).inflate();
            this.l = (AutoPlayLottieView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.h, R.id.lm8);
            AutoPlayLottieView autoPlayLottieView = (AutoPlayLottieView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.h, R.id.lm9);
            this.k = autoPlayLottieView;
            Intrinsics.checkNotNull(autoPlayLottieView);
            LJJIJIIJI(autoPlayLottieView);
            AutoPlayLottieView autoPlayLottieView2 = this.l;
            Intrinsics.checkNotNull(autoPlayLottieView2);
            LJJIJIIJI(autoPlayLottieView2);
            LJJIIZI();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("doEnsureAnimView ");
            sb.append(this.r);
            sb.append(" consume: ");
            sb.append(SystemClock.elapsedRealtime() - jElapsedRealtime);
            sb.append("ms");
            StringBuilderCache.release(sb);
        }
    }

    public final int LJIIZILJ() {
        ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
        if (topTabAbility != null) {
            String str = this.r;
            if (str == null) {
                str = "";
            }
            if (topTabAbility.isShowOnLast(str)) {
                return MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, C1FJ4.LIZ.M3(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            }
        }
        return MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, C1FJ4.LIZ.G4(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    }

    /* JADX WARN: Type inference failed for: r0v22, types: [T, kotlin.Unit] */
    public final void LJIILIIL() {
        ITopTabAbility topTabAbility;
        C2209671BTm viewModel;
        MutableLiveData<Integer> mutableLiveData;
        Integer value;
        if (this.f10384m == null) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            DuxBadgeView duxBadgeView = (DuxBadgeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.h, R.id._4sj_res_0x7f0ac794)).inflate(), R.id.zt5);
            this.f10384m = duxBadgeView;
            C1FJ4 c1fj4 = C1FJ4.LIZ;
            c1fj4.C3(duxBadgeView);
            DuxBadgeView duxBadgeView2 = this.f10384m;
            if (duxBadgeView2 != null) {
                duxBadgeView2.setUseDefaultDraw(c1fj4.y4());
            }
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope.getHasMatched()) {
                callScope.getCallResult().value = Unit.INSTANCE;
            }
            callScope.getCallResult();
            if (HpBadgeAdapterBackgroundExp.LIZIZ() && (topTabAbility = EzHomePage.getTopTabAbility()) != null && (viewModel = topTabAbility.getViewModel()) != null && (mutableLiveData = viewModel.k) != null && (value = mutableLiveData.getValue()) != null) {
                int iIntValue = value.intValue();
                DuxBadgeView duxBadgeView3 = this.f10384m;
                if (duxBadgeView3 != null) {
                    duxBadgeView3.setBadgeStyle(iIntValue);
                }
                DuxBadgeView duxBadgeView4 = this.q;
                if (duxBadgeView4 != null) {
                    duxBadgeView4.setBadgeStyle(iIntValue);
                }
            }
            DuxBadgeView duxBadgeView5 = this.f10384m;
            Intrinsics.checkNotNull(duxBadgeView5);
            duxBadgeView5.bringToFront();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ensureBadgeView ");
            sb.append(this.r);
            sb.append(" consume: ");
            sb.append(SystemClock.elapsedRealtime() - jElapsedRealtime);
            sb.append("ms");
            StringBuilderCache.release(sb);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [X.04Ee, com.bytedance.lighten.loader.SmartImageView, java.lang.Object] */
    public final void LJIILJJIL() {
        boolean zIsCurrentDarkMode;
        int i;
        if (this.n == null) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            final Context context = this.h.getContext();
            ?? r2 = new SmartImageView(context) { // from class: X.04Ee
                @Override // com.facebook.drawee.view.DraweeView, android.widget.ImageView, android.view.View
                public final void onDetachedFromWindow() {
                    super.onDetachedFromWindow();
                    ImageStopLossLanect.clearImage(this);
                }

                @Override // android.widget.ImageView
                public void setAlpha(int i2) {
                    super.setAlpha(i2);
                }

                @Override // android.view.View
                public final boolean onSetAlpha(int i2) {
                    return super.onSetAlpha(i2);
                }

                @Override // com.bytedance.lighten.loader.SmartImageView, com.facebook.drawee.view.SimpleDraweeView, com.facebook.drawee.view.GenericDraweeView, com.facebook.drawee.view.DraweeView, android.view.View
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
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ho.tab.ui.HomeTopTabItemViewDelegate$doEnsureRightIcon$1", "com_ss_android_ugc_aweme_homepage_tab_ui_HomeTopTabItemViewDelegate$doEnsureRightIcon$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                        }
                        return zBooleanValue;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                }
            };
            this.n = r2;
            C1FJL c1fjl = this.y;
            Intrinsics.checkNotNull(r2);
            C1CS3 c1cs3LJIILIIL = c1fjl.LJIILIIL(r2, LJIILL().getId());
            C1106104Ee c1106104Ee = this.n;
            Intrinsics.checkNotNull(c1106104Ee);
            c1106104Ee.setAlpha(0.0f);
            C1106104Ee c1106104Ee2 = this.n;
            Intrinsics.checkNotNull(c1106104Ee2);
            c1106104Ee2.getHierarchy().setActualImageScaleType(ScalingUtils.ScaleType.CENTER_CROP);
            if (Intrinsics.areEqual(ThreadMethodProxy.currentThread(), ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()))) {
                ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
                if (topTabAbility != null) {
                    zIsCurrentDarkMode = topTabAbility.isCurrentDarkMode(false);
                } else {
                    zIsCurrentDarkMode = true;
                }
                C1106104Ee c1106104Ee3 = this.n;
                Intrinsics.checkNotNull(c1106104Ee3);
                if (zIsCurrentDarkMode) {
                    i = R.drawable.__res_0x7f0824ce;
                } else {
                    i = R.drawable.__res_0x7f0824cf;
                }
                c1106104Ee3.setImageResource(i);
                MainTopbarIconService mainTopbarIconServiceLJFF = MainTopbarIconServiceImpl.LJFF();
                C1106104Ee c1106104Ee4 = this.n;
                Intrinsics.checkNotNull(c1106104Ee4);
                mainTopbarIconServiceLJFF.LIZLLL(c1106104Ee4, R.drawable.__res_0x7f0824ce, R.drawable.__res_0x7f0824cf, false, false);
            }
            this.h.addView(this.n, c1cs3LJIILIIL);
            DuxBadgeView duxBadgeView = this.f10384m;
            if (duxBadgeView != null) {
                duxBadgeView.bringToFront();
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("doEnsureRightIcon ");
            sb.append(this.r);
            sb.append(" consume: ");
            sb.append(SystemClock.elapsedRealtime() - jElapsedRealtime);
            sb.append("ms");
            StringBuilderCache.release(sb);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:77:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0177  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIJ() throws java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 383
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.homepage.tab.ui.HomeTopTabItemViewDelegate.LJIIJ():void");
    }

    public final void LJJIFFI() {
        Pair<Integer, Integer> pairT4;
        Pair<Integer, Integer> pairT42;
        C1CS3 c1cs3;
        DuxBadgeView duxBadgeView = this.q;
        if (duxBadgeView == null) {
            return;
        }
        C1FJ4 c1fj4 = C1FJ4.LIZ;
        if (C1FJ4.LIZ()) {
            ViewGroup.LayoutParams layoutParams = duxBadgeView.getLayoutParams();
            if ((layoutParams instanceof C1CS3) && (c1cs3 = (C1CS3) layoutParams) != null) {
                c1cs3.LIZ(6, this.h.getId());
            }
            if (duxBadgeView.getMode() != 1) {
                if (LJIJJLI()) {
                    pairT42 = c1fj4.S3(this.F, duxBadgeView);
                } else {
                    pairT42 = c1fj4.p4(duxBadgeView);
                }
            } else if (LJIJJLI()) {
                pairT42 = c1fj4.r4(this.F);
            } else {
                pairT42 = c1fj4.t4();
            }
            Pair pair = new Pair(Float.valueOf(pairT42.getFirst().intValue()), Float.valueOf(pairT42.getSecond().intValue()));
            float fFloatValue = ((Number) pair.getFirst()).floatValue();
            float fFloatValue2 = ((Number) pair.getSecond()).floatValue();
            if (duxBadgeView.getTranslationX() == fFloatValue && duxBadgeView.getTranslationY() == fFloatValue2) {
                return;
            }
            duxBadgeView.setTranslationX(fFloatValue);
            duxBadgeView.setTranslationY(fFloatValue2);
            return;
        }
        if (duxBadgeView.getMode() != 1) {
            if (LJIJJLI()) {
                pairT4 = c1fj4.S3(this.F, duxBadgeView);
            } else {
                pairT4 = c1fj4.p4(duxBadgeView);
            }
        } else if (LJIJJLI()) {
            pairT4 = c1fj4.r4(this.F);
        } else {
            pairT4 = c1fj4.t4();
        }
        Pair pair2 = new Pair(Float.valueOf(-pairT4.getFirst().intValue()), Float.valueOf(-pairT4.getSecond().intValue()));
        float fFloatValue3 = ((Number) pair2.getFirst()).floatValue();
        float fFloatValue4 = ((Number) pair2.getSecond()).floatValue();
        if (duxBadgeView.getTranslationX() == fFloatValue3 && duxBadgeView.getTranslationY() == fFloatValue4) {
            return;
        }
        duxBadgeView.setTranslationX(fFloatValue3);
        duxBadgeView.setTranslationY(fFloatValue4);
    }

    @Override // X.C1BVU
    public final void LIZJ(Integer num) {
        this.P = num;
    }

    @Override // X.C1BVU
    public final void w4(C1BNM c1bnm) {
        this.M = c1bnm;
    }

    @Override // X.C1BVU
    public final void C4(String tabId) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        this.r = tabId;
    }

    @Override // X.C1BVU
    public final void l4(C1FJM operator) {
        Intrinsics.checkNotNullParameter(operator, "operator");
        this.z = operator;
    }

    @Override // X.C1BVU
    public final void updateStyle(int i) throws Resources.NotFoundException, NumberFormatException {
        LJJIJLIJ(i, true);
    }

    public static void LJJIIJ(AutoPlayLottieView autoPlayLottieView) {
        autoPlayLottieView.cancelAnimation();
        autoPlayLottieView.removeAllLottieOnCompositionLoadedListener();
        autoPlayLottieView.removeAllAnimatorListeners();
        autoPlayLottieView.removeAllUpdateListeners();
        autoPlayLottieView.resetFailureListener();
    }

    public final void LJIJ(int i) {
        ITopTabAbility topTabAbility;
        String str = this.r;
        if (str != null && (topTabAbility = EzHomePage.getTopTabAbility()) != null) {
            topTabAbility.hideLottieTask(str, i);
        }
    }

    @Override // X.C1BVU
    public final void u4(float f) {
        LJIILJJIL();
        C1106104Ee c1106104Ee = this.n;
        Intrinsics.checkNotNull(c1106104Ee);
        c1106104Ee.setAlpha(f);
    }

    public final void LJJIIJZLJL(HomeTabLottieMobHelper.LottieError lottieError) {
        C2307701FEn c2307701FEn;
        String str;
        if (HomeTabLottieHambOptExp.LIZ() || (c2307701FEn = this.D) == null || (str = this.r) == null) {
            return;
        }
        HomeTabLottieMobHelper.LIZ(c2307701FEn.LIZ, c2307701FEn.LIZIZ, str, "top_tab", lottieError);
    }

    @Override // X.C1BVU
    public final void m4(int i) {
        if (i != ((int) this.i.getTextSize())) {
            this.i.setTextSize(0, i);
        }
    }

    @Override // X.C1BVU
    public final void n4(Boolean bool) throws Resources.NotFoundException, NumberFormatException {
        if (LJIL()) {
            LJ();
            AutoPlayLottieView autoPlayLottieView = this.l;
            Intrinsics.checkNotNull(autoPlayLottieView);
            LJJI(this, autoPlayLottieView, LJIJJ(), bool, null, 24);
        }
    }

    @Override // X.C1BVU
    public final void x4(boolean z) throws Resources.NotFoundException {
        InterfaceC2308771FIq interfaceC2308771FIq = C2308821FIv.LIZ;
        this.i.setTextColor(C2308821FIv.LIZ.LJIIIIZZ(z, LJIJJ(), 0));
        E4(z);
    }

    @Override // X.C1BVU
    public final void y4(boolean z) throws Resources.NotFoundException, NumberFormatException {
        if (LJIL()) {
            LJ();
            AutoPlayLottieView autoPlayLottieView = this.l;
            Intrinsics.checkNotNull(autoPlayLottieView);
            LJJI(this, autoPlayLottieView, z, null, null, 28);
        }
    }

    @Override // X.C1BVU
    public final void B4(boolean z) throws Resources.NotFoundException, NumberFormatException {
        View viewLJIILL = LJIILL();
        LJJIII(viewLJIILL);
        LJJII(viewLJIILL);
        LJJIFFI();
        this.G = null;
        this.K = true;
        if (z) {
            AutoPlayLottieView autoPlayLottieView = this.k;
            if (autoPlayLottieView != null) {
                LJJIIJ(autoPlayLottieView);
            }
            AutoPlayLottieView autoPlayLottieView2 = this.l;
            if (autoPlayLottieView2 != null) {
                LJJIIJ(autoPlayLottieView2);
            }
            LJJIJLIJ(0, true);
        }
    }

    public final int LJIILLIIL(boolean z) {
        ViewGroup.LayoutParams layoutParams;
        View contentView = getContentView();
        int width = contentView.getWidth();
        if (width <= 0 && ((layoutParams = contentView.getLayoutParams()) == null || (width = layoutParams.width) <= 0)) {
            int i = this.E;
            if (i == 0 || i == 1) {
                width = contentView.getMeasuredWidth();
                if (width <= 0) {
                    if (z) {
                        contentView.measure(0, 0);
                        width = contentView.getMeasuredWidth();
                        if (width <= 0) {
                            return -1;
                        }
                    } else {
                        return -1;
                    }
                }
            } else {
                return -1;
            }
        }
        return width;
    }

    @Override // X.C1BVU
    public final void r4(int i) {
        Integer numLIZ;
        if (!HpBadgeAdapterBackgroundExp.LIZIZ() || ((numLIZ = HpBadgeAdapterBackgroundExp.LIZ()) != null && numLIZ.intValue() == 0)) {
            ALog.d("MFTopTabBadgeStyleComponent", "updateBadgeBackgroundStyle fail, experiment is disable");
            return;
        }
        DuxBadgeView duxBadgeView = this.f10384m;
        if (duxBadgeView != null) {
            duxBadgeView.setBadgeStyle(i);
        }
        DuxBadgeView duxBadgeView2 = this.q;
        if (duxBadgeView2 != null) {
            duxBadgeView2.setBadgeStyle(i);
        }
    }

    @Override // X.C1BVU
    public final void E4(boolean z) throws Resources.NotFoundException {
        int iIntValue;
        float f;
        boolean z2 = false;
        if (z) {
            Integer value = this.P;
            if (value == null && (value = Q.getValue()) == null) {
                iIntValue = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.h.getContext().getResources(), R.color.__res_0x7f06000c);
            } else {
                iIntValue = value.intValue();
            }
            if (((Number) TopTabTitleOptExp.LIZ.getValue()).intValue() != 0) {
                z2 = true;
            }
            if (z2) {
                f = 6.0f;
            } else {
                f = 2.0f;
            }
            this.i.setShadowLayer(2.0f, 0.0f, f, iIntValue);
            return;
        }
        this.i.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
    }

    @Override // X.C1BWL
    public final int LJIIIIZZ(boolean z) {
        int iLJIILLIIL = LJIILLIIL(z);
        if (iLJIILLIIL <= 0) {
            return 0;
        }
        int i = this.E;
        if (i != 3 && i != 2) {
            return iLJIILLIIL;
        }
        float f = this.b;
        Pair pair = TuplesKt.to(Integer.valueOf((int) (this.d * f)), Integer.valueOf((int) (this.e * f)));
        int iIntValue = (iLJIILLIIL - ((Number) pair.getFirst()).intValue()) - ((Number) pair.getSecond()).intValue();
        if (iIntValue <= 0) {
            return 0;
        }
        return iIntValue;
    }

    public final void LJJIII(View view) {
        if (this.n == null) {
            return;
        }
        int id = view.getId();
        C1FJL c1fjl = this.y;
        C1106104Ee c1106104Ee = this.n;
        Intrinsics.checkNotNull(c1106104Ee);
        C1CS3 c1cs3LJIILIIL = c1fjl.LJIILIIL(c1106104Ee, id);
        if (id == R.id.i8w) {
            C1106104Ee c1106104Ee2 = this.n;
            Intrinsics.checkNotNull(c1106104Ee2);
            c1106104Ee2.setTranslationX((-(this.b * this.e)) - C1214150hak.LIZJ(getContentView()));
        } else {
            C1106104Ee c1106104Ee3 = this.n;
            Intrinsics.checkNotNull(c1106104Ee3);
            c1106104Ee3.setTranslationX(0.0f);
        }
        C1106104Ee c1106104Ee4 = this.n;
        Intrinsics.checkNotNull(c1106104Ee4);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c1106104Ee4, c1cs3LJIILIIL);
    }

    public final void LJJIJIIJI(AutoPlayLottieView autoPlayLottieView) {
        ImageView.ScaleType scaleType;
        float f = this.a;
        Intrinsics.checkNotNull(autoPlayLottieView);
        ViewGroup.LayoutParams layoutParams = autoPlayLottieView.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        float fRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 44, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) * f;
        C1FJ4 c1fj4 = C1FJ4.LIZ;
        if (C1FJ4.LIZ()) {
            float fS3 = c1fj4.s3();
            fRoundToInt *= fS3;
            if (fS3 < 1.0f) {
                scaleType = ImageView.ScaleType.FIT_CENTER;
            } else {
                scaleType = ImageView.ScaleType.CENTER_CROP;
            }
            autoPlayLottieView.setScaleType(scaleType);
        }
        int i = (int) fRoundToInt;
        if (marginLayoutParams.width != i) {
            marginLayoutParams.width = i;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(autoPlayLottieView, marginLayoutParams);
        }
    }

    public final void LJJIJL(boolean z) {
        if (z && this.h.getLayoutParams() != null && this.h.getLayoutParams().width == -2) {
            if (this.E == 0) {
                try {
                    getContentView().measure(0, 0);
                    Result.m1866constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ho.tab.ui.hom3", "trutabwid1", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
            }
            LJJIL();
        }
        final WeakReference weakReference = new WeakReference(getContentView());
        if (this.h.getViewTreeObserver().isAlive()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(this.h.getViewTreeObserver(), new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.1Cl7
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public final void onGlobalLayout() {
                    View view;
                    if (this.a.h.getViewTreeObserver().isAlive()) {
                        WeakReference<View> weakReference2 = weakReference;
                        if (weakReference2 != null && (view = weakReference2.get()) != null && this.a.h.getParent() != null) {
                            if (view.isLayoutRequested() && !ViewExtensionsKt.LJI(view)) {
                                return;
                            }
                            this.a.LJJIL();
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(this.a.h.getViewTreeObserver(), this);
                            return;
                        }
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(this.a.h.getViewTreeObserver(), this);
                    }
                }
            });
        }
    }

    @Override // X.C1BVU
    public final void k4(boolean z) {
        C1106104Ee c1106104Ee = this.n;
        if (c1106104Ee != null && c1106104Ee.getVisibility() != 0) {
            if (z) {
                AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
                alphaAnimation.setDuration(200L);
                alphaAnimation.setInterpolator(new InterpolatorC836940Wld(0.46f, 0.0f, 0.16f, 1.0f));
                alphaAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: X.1FJK
                    @Override // android.view.animation.Animation.AnimationListener
                    public final void onAnimationEnd(Animation animation) {
                    }

                    @Override // android.view.animation.Animation.AnimationListener
                    public final void onAnimationRepeat(Animation animation) {
                    }

                    @Override // android.view.animation.Animation.AnimationListener
                    public final void onAnimationStart(Animation animation) {
                        C1106104Ee c1106104Ee2 = this.a.n;
                        if (c1106104Ee2 != null) {
                            c1106104Ee2.setVisibility(0);
                        }
                        this.a.LJJIIZI();
                        this.a.LJJIL();
                    }
                });
                C1106104Ee c1106104Ee2 = this.n;
                Intrinsics.checkNotNull(c1106104Ee2, "null cannot be cast to non-null type android.view.View");
                c1106104Ee2.startAnimation(alphaAnimation);
                return;
            }
            C1106104Ee c1106104Ee3 = this.n;
            if (c1106104Ee3 != null) {
                c1106104Ee3.setVisibility(0);
            }
            LJJIIZI();
            LJJIL();
        }
    }

    @Override // X.C1BVU
    public final void o4(int i) throws NumberFormatException {
        C1BTG c1btg = C1BTG.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("preInflate ");
        sb.append(i);
        sb.append(", ");
        sb.append(this.r);
        String strRelease = StringBuilderCache.release(sb);
        if (!HpHomeLogPerformanceOptExp.LIZ()) {
            c1btg.getClass();
            PLog.LJFF("HomeTopTabItemView", strRelease);
        }
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        LJIILJJIL();
                        return;
                    }
                    return;
                }
                LJIILIIL();
                return;
            }
            LJIIJ();
            return;
        }
        LJ();
    }

    @Override // X.C1BVU
    public final void z4(boolean z) {
        C1106104Ee c1106104Ee = this.n;
        if (c1106104Ee != null && c1106104Ee.getVisibility() == 0) {
            if (z) {
                AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.0f);
                alphaAnimation.setDuration(200L);
                alphaAnimation.setInterpolator(new InterpolatorC836940Wld(0.46f, 0.0f, 0.16f, 1.0f));
                alphaAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: X.1FJJ
                    @Override // android.view.animation.Animation.AnimationListener
                    public final void onAnimationRepeat(Animation animation) {
                    }

                    @Override // android.view.animation.Animation.AnimationListener
                    public final void onAnimationStart(Animation animation) {
                    }

                    @Override // android.view.animation.Animation.AnimationListener
                    public final void onAnimationEnd(Animation animation) {
                        C1106104Ee c1106104Ee2 = this.a.n;
                        if (c1106104Ee2 != null) {
                            c1106104Ee2.setVisibility(8);
                        }
                        this.a.LJJIIZI();
                        this.a.LJJIL();
                    }
                });
                C1106104Ee c1106104Ee2 = this.n;
                Intrinsics.checkNotNull(c1106104Ee2, "null cannot be cast to non-null type android.view.View");
                c1106104Ee2.startAnimation(alphaAnimation);
                return;
            }
            C1106104Ee c1106104Ee3 = this.n;
            if (c1106104Ee3 != null) {
                c1106104Ee3.setVisibility(8);
            }
            LJJIIZI();
            LJJIL();
        }
    }

    @Override // X.C1BVU
    public final void LJI(boolean z) throws Resources.NotFoundException, NumberFormatException {
        CustomRelativeLayout customRelativeLayout;
        RemoteImageView remoteImageView;
        DuxBadgeView duxBadgeView;
        final DuxTextView duxTextView;
        boolean zLJIJI;
        boolean zLJIJJ;
        RemoteImageView remoteImageView2;
        DuxBadgeView duxBadgeView2;
        DuxTextView duxTextView2;
        boolean zLJIJJ2;
        final C2307971FFo c2307971FFo = this.C;
        if (c2307971FFo != null) {
            if (HpBugFixSwitchAvatarInBackground.LIZ()) {
                c2307971FFo.LJIIIZ = null;
            }
            c2307971FFo.LJI = "";
            c2307971FFo.LJII = null;
            if (c2307971FFo.LIZLLL) {
                c2307971FFo.LJFF.cancel();
                HomeTopTabItemViewDelegate homeTopTabItemViewDelegate = c2307971FFo.LIZ;
                if (homeTopTabItemViewDelegate != null) {
                    homeTopTabItemViewDelegate.LJJIJLIJ(0, true);
                }
                c2307971FFo.LIZLLL = false;
                c2307971FFo.LJIIIIZZ = false;
                return;
            }
            if (!c2307971FFo.LJ) {
                return;
            }
            if (!z) {
                HomeTopTabItemViewDelegate homeTopTabItemViewDelegate2 = c2307971FFo.LIZ;
                if (homeTopTabItemViewDelegate2 == null || homeTopTabItemViewDelegate2.o == null || (remoteImageView2 = homeTopTabItemViewDelegate2.p) == null || (duxBadgeView2 = homeTopTabItemViewDelegate2.q) == null || (duxTextView2 = homeTopTabItemViewDelegate2.i) == null) {
                    return;
                }
                DuxBadgeView duxBadgeView3 = homeTopTabItemViewDelegate2.f10384m;
                InterfaceC2308771FIq interfaceC2308771FIq = C2308821FIv.LIZ;
                boolean zLJIJI2 = LJIJI();
                HomeTopTabItemViewDelegate homeTopTabItemViewDelegate3 = c2307971FFo.LIZ;
                if (homeTopTabItemViewDelegate3 != null) {
                    zLJIJJ2 = homeTopTabItemViewDelegate3.LJIJJ();
                } else {
                    zLJIJJ2 = false;
                }
                float fLIZIZ = C2308821FIv.LIZIZ(zLJIJI2, zLJIJJ2);
                c2307971FFo.LJ = false;
                if (duxBadgeView3 != null && duxBadgeView3.getVisibility() == 0) {
                    duxBadgeView3.setAlpha(1.0f);
                }
                remoteImageView2.setAlpha(0.0f);
                duxBadgeView2.setAlpha(0.0f);
                duxTextView2.setVisibility(0);
                duxTextView2.setAlpha(fLIZIZ);
                HomeTopTabItemViewDelegate homeTopTabItemViewDelegate4 = c2307971FFo.LIZ;
                if (homeTopTabItemViewDelegate4 != null) {
                    homeTopTabItemViewDelegate4.LJJIJLIJ(0, true);
                }
                c2307971FFo.LJ = false;
                c2307971FFo.LIZLLL = false;
                c2307971FFo.LJIIIIZZ = false;
                return;
            }
            HomeTopTabItemViewDelegate homeTopTabItemViewDelegate5 = c2307971FFo.LIZ;
            if (homeTopTabItemViewDelegate5 == null || (customRelativeLayout = homeTopTabItemViewDelegate5.o) == null || (remoteImageView = homeTopTabItemViewDelegate5.p) == null || (duxBadgeView = homeTopTabItemViewDelegate5.q) == null || (duxTextView = homeTopTabItemViewDelegate5.i) == null) {
                return;
            }
            final DuxBadgeView duxBadgeView4 = homeTopTabItemViewDelegate5.f10384m;
            float alpha = customRelativeLayout.getAlpha();
            InterfaceC2308771FIq interfaceC2308771FIq2 = C2308821FIv.LIZ;
            if (c2307971FFo.LIZ != null) {
                zLJIJI = LJIJI();
            } else {
                zLJIJI = true;
            }
            HomeTopTabItemViewDelegate homeTopTabItemViewDelegate6 = c2307971FFo.LIZ;
            if (homeTopTabItemViewDelegate6 != null) {
                zLJIJJ = homeTopTabItemViewDelegate6.LJIJJ();
            } else {
                zLJIJJ = false;
            }
            final float fLIZIZ2 = C2308821FIv.LIZIZ(zLJIJI, zLJIJJ);
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(remoteImageView, "alpha", alpha, 0.0f);
            long j = 250;
            objectAnimatorOfFloat.setDuration(j);
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(duxBadgeView, "alpha", alpha, 0.0f);
            objectAnimatorOfFloat2.setDuration(j);
            ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(duxTextView, "alpha", 0.0f, fLIZIZ2);
            long j2 = CameraPositionSearchWaitTime.DEFAULT;
            objectAnimatorOfFloat3.setDuration(j2);
            objectAnimatorOfFloat3.setStartDelay(j2);
            objectAnimatorOfFloat3.addUpdateListener(new AUListenerS189S0100000_1((Object) duxBadgeView4, 166));
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.play(objectAnimatorOfFloat).with(objectAnimatorOfFloat2).with(objectAnimatorOfFloat3);
            TimonTransmit.android_animation_Animator_addListener(animatorSet, new AnimatorListenerAdapter() { // from class: X.1FFq
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    c2307971FFo.LJIIIIZZ = false;
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) throws Resources.NotFoundException, NumberFormatException {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    c2307971FFo.LJ = false;
                    duxTextView.setAlpha(fLIZIZ2);
                    HomeTopTabItemViewDelegate homeTopTabItemViewDelegate7 = c2307971FFo.LIZ;
                    if (homeTopTabItemViewDelegate7 != null) {
                        homeTopTabItemViewDelegate7.LJJIJLIJ(0, true);
                    }
                    c2307971FFo.LJIIIIZZ = false;
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    duxTextView.setVisibility(0);
                    duxTextView.setAlpha(0.0f);
                    DuxBadgeView duxBadgeView5 = duxBadgeView4;
                    if (duxBadgeView5 != null) {
                        duxBadgeView5.setAlpha(0.0f);
                    }
                    c2307971FFo.LJIIIIZZ = true;
                }
            });
            animatorSet.start();
        }
    }

    public final void LJJII(View view) {
        Pair<Integer, Integer> pairA4;
        Pair<Integer, Integer> pairA42;
        if (this.f10384m == null) {
            return;
        }
        C1FJ4 c1fj4 = C1FJ4.LIZ;
        if (C1FJ4.LIZ()) {
            C1FJL c1fjl = this.y;
            DuxBadgeView duxBadgeView = this.f10384m;
            Intrinsics.checkNotNull(duxBadgeView);
            C1CS3 c1cs3LJIIJ = c1fjl.LJIIJ(duxBadgeView, view.getId(), this.h.getId());
            DuxBadgeView duxBadgeView2 = this.f10384m;
            Intrinsics.checkNotNull(duxBadgeView2);
            if (duxBadgeView2.getMode() != 1) {
                if (LJIJJLI()) {
                    DuxBadgeView duxBadgeView3 = this.f10384m;
                    Intrinsics.checkNotNull(duxBadgeView3);
                    pairA42 = c1fj4.B4(this.F, duxBadgeView3);
                } else {
                    DuxBadgeView duxBadgeView4 = this.f10384m;
                    Intrinsics.checkNotNull(duxBadgeView4);
                    pairA42 = c1fj4.E4(duxBadgeView4);
                }
            } else if (LJIJJLI()) {
                pairA42 = c1fj4.y3(this.F);
            } else {
                pairA42 = c1fj4.a4();
            }
            Pair pair = new Pair(Float.valueOf(pairA42.getFirst().intValue()), Float.valueOf(pairA42.getSecond().intValue()));
            float fFloatValue = ((Number) pair.getFirst()).floatValue();
            float fFloatValue2 = ((Number) pair.getSecond()).floatValue();
            if (view.getId() == R.id.i8w) {
                fFloatValue += (-(this.b * this.e)) - C1214150hak.LIZJ(getContentView());
            }
            DuxBadgeView duxBadgeView5 = this.f10384m;
            Intrinsics.checkNotNull(duxBadgeView5);
            duxBadgeView5.setTranslationX(fFloatValue);
            DuxBadgeView duxBadgeView6 = this.f10384m;
            Intrinsics.checkNotNull(duxBadgeView6);
            duxBadgeView6.setTranslationY(fFloatValue2);
            DuxBadgeView duxBadgeView7 = this.f10384m;
            Intrinsics.checkNotNull(duxBadgeView7);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxBadgeView7, c1cs3LJIIJ);
            return;
        }
        C1FJL c1fjl2 = this.y;
        DuxBadgeView duxBadgeView8 = this.f10384m;
        Intrinsics.checkNotNull(duxBadgeView8);
        C1CS3 c1cs3LJ = c1fjl2.LJ(view.getId(), duxBadgeView8);
        DuxBadgeView duxBadgeView9 = this.f10384m;
        Intrinsics.checkNotNull(duxBadgeView9);
        if (duxBadgeView9.getMode() != 1) {
            if (LJIJJLI()) {
                DuxBadgeView duxBadgeView10 = this.f10384m;
                Intrinsics.checkNotNull(duxBadgeView10);
                pairA4 = c1fj4.B4(this.F, duxBadgeView10);
            } else {
                DuxBadgeView duxBadgeView11 = this.f10384m;
                Intrinsics.checkNotNull(duxBadgeView11);
                pairA4 = c1fj4.E4(duxBadgeView11);
            }
        } else if (LJIJJLI()) {
            pairA4 = c1fj4.y3(this.F);
        } else {
            pairA4 = c1fj4.a4();
        }
        Pair pair2 = new Pair(Float.valueOf(-pairA4.getFirst().intValue()), Float.valueOf(-pairA4.getSecond().intValue()));
        float fFloatValue3 = ((Number) pair2.getFirst()).floatValue();
        float fFloatValue4 = ((Number) pair2.getSecond()).floatValue();
        if (view.getId() == R.id.i8w) {
            fFloatValue3 += (-(this.b * this.e)) - C1214150hak.LIZJ(getContentView());
            fFloatValue4 += this.b * this.c;
        }
        DuxBadgeView duxBadgeView12 = this.f10384m;
        Intrinsics.checkNotNull(duxBadgeView12);
        duxBadgeView12.setTranslationX(fFloatValue3);
        DuxBadgeView duxBadgeView13 = this.f10384m;
        Intrinsics.checkNotNull(duxBadgeView13);
        duxBadgeView13.setTranslationY(fFloatValue4);
        DuxBadgeView duxBadgeView14 = this.f10384m;
        Intrinsics.checkNotNull(duxBadgeView14);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxBadgeView14, c1cs3LJ);
    }

    @Override // X.C1BVU
    public final void q4(int i, boolean z) {
        if (z || i != this.F) {
            this.F = i;
            LJJIIZI();
            if (z) {
                LJJIL();
            }
        }
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        if (motionEvent == null) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action == 3 && view != null) {
                view.setTag(R.id.ztl, null);
            }
        } else if (view != null) {
            view.setTag(R.id.ztl, MotionEvent.obtain(motionEvent));
            return false;
        }
        return false;
    }

    public static void LJJIJIIJIL(int i, DuxBadgeView duxBadgeView) {
        if (duxBadgeView != null) {
            C1FJ4 c1fj4 = C1FJ4.LIZ;
            if (C1FJ4.LIZ()) {
                if (i != 2) {
                    if (i == 3) {
                        duxBadgeView.setHorizontalPadding(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, c1fj4.b4(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                        return;
                    }
                    return;
                }
                duxBadgeView.setHorizontalPadding(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, c1fj4.Z3(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            }
        }
    }

    public static void LJJIJIL(DuxBadgeView duxBadgeView, C1758680vl1 c1758680vl1) {
        if (((Boolean) HomepageOptimizeBubbleBadgeAnimationExp.LIZ.getValue()).booleanValue() && duxBadgeView != null && duxBadgeView.getAlpha() != 0.0f && c1758680vl1 != null && c1758680vl1.LIZ) {
            duxBadgeView.setAlpha(0.0f);
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(duxBadgeView, (Property<DuxBadgeView, Float>) View.ALPHA, 0.0f, 1.0f);
            objectAnimatorOfFloat.setStartDelay(100L);
            objectAnimatorOfFloat.setDuration(300L);
            objectAnimatorOfFloat.setInterpolator(new PathInterpolator(0.4f, 0.0f, 0.2f, 1.0f));
            objectAnimatorOfFloat.start();
        }
    }

    @Override // X.C1BVU
    public final void E1(String str, boolean z) throws Resources.NotFoundException, NumberFormatException {
        Integer num;
        if (!z) {
            LJJIJLIJ(0, true);
        }
        C1BNM c1bnm = this.M;
        if (c1bnm != null && (num = c1bnm.LJIIIZ) != null && num.intValue() == 1) {
            if (!Intrinsics.areEqual(this.i.getText(), c1bnm.LJFF)) {
                this.i.setText(c1bnm.LJFF);
                LJJIJL(false);
                return;
            }
            return;
        }
        if (str != null && !Intrinsics.areEqual(str, this.i.getText())) {
            this.i.setText(str);
            LJJIJL(false);
        }
    }

    @Override // X.C1BVU
    public final void p4(Integer num, C1758680vl1 c1758680vl1) {
        int mode;
        C2307971FFo c2307971FFo;
        LJIILIIL();
        if (num != null && num.intValue() > 0) {
            C1FJ4 c1fj4 = C1FJ4.LIZ;
            c1fj4.s4(this.f10384m);
            c1fj4.s4(this.q);
            DuxBadgeView duxBadgeView = this.f10384m;
            Intrinsics.checkNotNull(duxBadgeView);
            duxBadgeView.setMode(2);
            LJJIJIIJIL(2, this.f10384m);
            DuxBadgeView duxBadgeView2 = this.f10384m;
            Intrinsics.checkNotNull(duxBadgeView2);
            duxBadgeView2.setCount(num.intValue());
            DuxBadgeView duxBadgeView3 = this.f10384m;
            Intrinsics.checkNotNull(duxBadgeView3);
            duxBadgeView3.measure(0, 1073741824);
            DuxBadgeView duxBadgeView4 = this.q;
            if (duxBadgeView4 != null) {
                duxBadgeView4.setMode(2);
            }
            LJJIJIIJIL(2, this.q);
            DuxBadgeView duxBadgeView5 = this.q;
            if (duxBadgeView5 != null) {
                duxBadgeView5.setCount(num.intValue());
            }
            DuxBadgeView duxBadgeView6 = this.q;
            if (duxBadgeView6 != null) {
                duxBadgeView6.measure(0, 1073741824);
            }
        } else {
            DuxBadgeView duxBadgeView7 = this.f10384m;
            Intrinsics.checkNotNull(duxBadgeView7);
            duxBadgeView7.setMode(1);
            DuxBadgeView duxBadgeView8 = this.q;
            if (duxBadgeView8 != null) {
                duxBadgeView8.setMode(1);
            }
            C1FJ4 c1fj42 = C1FJ4.LIZ;
            c1fj42.C3(this.f10384m);
            c1fj42.C3(this.q);
        }
        LJJII(LJIILL());
        LJJIFFI();
        LJJIJL(true);
        DuxBadgeView duxBadgeView9 = this.f10384m;
        if (duxBadgeView9 != null) {
            duxBadgeView9.setVisibility(0);
        }
        LJJIJIL(duxBadgeView9, c1758680vl1);
        if (duxBadgeView9 != null) {
            mode = duxBadgeView9.getMode();
        } else {
            mode = 1;
        }
        if (ScreenInBurnStrategyV6Experiment.LIZ() && duxBadgeView9 != null) {
            TimonTransmit.android_view_View_post(duxBadgeView9, new C1BWX(mode, duxBadgeView9));
        }
        DuxBadgeView duxBadgeView10 = this.q;
        if (duxBadgeView10 != null) {
            duxBadgeView10.setVisibility(0);
            if (LJIIJJI() && this.N && duxBadgeView10.getMode() == 1) {
                C2307971FFo c2307971FFo2 = this.C;
                if (c2307971FFo2 != null) {
                    c2307971FFo2.LIZ(true);
                }
            } else if (LJIIJJI() && this.N && (c2307971FFo = this.C) != null) {
                c2307971FFo.LIZ(false);
            }
            LJJIJIL(duxBadgeView10, c1758680vl1);
        }
    }

    /* JADX WARN: Type inference failed for: r0v43, types: [X.1FFv] */
    public HomeTopTabItemViewDelegate(ViewGroup hostView, C1FJL tabLayout) {
        Intrinsics.checkNotNullParameter(hostView, "hostView");
        Intrinsics.checkNotNullParameter(tabLayout, "tabLayout");
        this.a = 52.0f / 44;
        this.b = 1.0f;
        this.c = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 10, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        float f = 9;
        this.d = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        this.e = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        C1FJ4 c1fj4 = C1FJ4.LIZ;
        this.f = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, c1fj4.m4(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        this.g = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, c1fj4.x4(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        this.B = new C2307651FEi(0, 45, -1);
        this.H = new LinkedHashMap();
        this.I = new LinkedHashMap();
        this.K = true;
        this.h = hostView;
        this.y = tabLayout;
        hostView.setClipChildren(false);
        hostView.setClipToPadding(false);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(hostView, this);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(hostView, R.id._3g2_res_0x7f0abf72);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        DuxTextView duxTextView = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.i = duxTextView;
        if (((Boolean) TopTabTitleOverlappingRenderOpt.LIZ.getValue()).booleanValue()) {
            duxTextView.e = false;
            duxTextView.f = true;
        }
        duxTextView.setLines(1);
        HomePageDiffAbilityDefaultImpl.LJJIJIIJIL().LJIILLIIL();
        int iIntValue = ((Number) TopTabTitleOptExp.LIZ.getValue()).intValue();
        if (iIntValue != 1) {
            if (iIntValue != 2) {
                duxTextView.getPaint().setFakeBoldText(true);
            }
        } else {
            duxTextView.setTypeface(Typeface.DEFAULT_BOLD);
        }
        duxTextView.setMarqueeRepeatLimit(-1);
        duxTextView.setHorizontallyScrolling(true);
        LJJIJL(false);
        this.A = new Object(this) { // from class: X.1FFv
            {
                Intrinsics.checkNotNullParameter(this, "homeTopTabItemViewDelegate");
            }
        };
    }

    @Override // X.C1BVU
    public final void LIZLLL(C2307681FEl params, Function0<Unit> callBack) throws Resources.NotFoundException, NumberFormatException {
        Object objCreateFailure;
        Object objCreateFailure2;
        String str;
        String str2;
        float fS3;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        String str3 = params.LIZJ;
        String str4 = params.LJIIIIZZ;
        if (str4 == null) {
            str4 = "";
        }
        this.D = new C2307701FEn(str3, str4, params.LJIIJ);
        C19911112oc c19911112oc = params.LJ;
        if (c19911112oc != null) {
            int i = c19911112oc.LIZ;
            int i2 = c19911112oc.LIZIZ;
            if (i > 0 && i2 > 0) {
                float f = i2;
                this.a = i / f;
                C1FJ4 c1fj4 = C1FJ4.LIZ;
                if (C1FJ4.LIZ()) {
                    fS3 = c1fj4.s3();
                } else {
                    fS3 = 1.0f;
                }
                this.b = (44 * fS3) / f;
            }
        }
        C20305914Qs c20305914Qs = params.LJFF;
        if (c20305914Qs != null) {
            int i3 = c20305914Qs.LIZ;
            int i4 = c20305914Qs.LIZIZ;
            int i5 = c20305914Qs.LIZJ;
            this.c = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, i4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            this.d = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, i3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            this.e = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, i5, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            if (this.j != null) {
                LJJIIZI();
            }
        }
        this.B = params.LJI;
        C2307691FEm c2307691FEm = params.LIZLLL;
        this.s = c2307691FEm.LIZ;
        this.f10385t = c2307691FEm.LIZIZ;
        this.u = c2307691FEm.LIZJ;
        this.v = c2307691FEm.LIZLLL;
        Object obj = null;
        try {
            C11HD c11hd = params.LJII;
            if (c11hd != null && (str2 = c11hd.LIZ) != null) {
                objCreateFailure = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str2));
            } else {
                objCreateFailure = null;
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ho.tab.ui.hom3", "sani", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        this.w = (Integer) objCreateFailure;
        try {
            C11HD c11hd2 = params.LJII;
            if (c11hd2 != null && (str = c11hd2.LIZIZ) != null) {
                objCreateFailure2 = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str));
            } else {
                objCreateFailure2 = null;
            }
            Result.m1866constructorimpl(objCreateFailure2);
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.ho.tab.ui.hom3", "sani", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure2 = ResultKt.createFailure(th2);
            Result.m1866constructorimpl(objCreateFailure2);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure2)) {
            obj = objCreateFailure2;
        }
        this.x = (Integer) obj;
        if (HomeTabLottiePreloadExp.LIZ()) {
            List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{this.s, this.f10385t, this.u, this.v});
            Keva keva = C0L56.LIZ;
            C0L56.LJFF(this.r, listListOf);
        }
        LJ();
        AutoPlayLottieView autoPlayLottieView = this.l;
        Intrinsics.checkNotNull(autoPlayLottieView);
        LJJI(this, autoPlayLottieView, LJIJJ(), null, callBack, 12);
    }

    @Override // X.C1BVU
    public final int LJII(String str, C1758680vl1 c1758680vl1) {
        int mode;
        int iRoundToInt;
        if (str == null) {
            return 2;
        }
        LJIILIIL();
        C1FJ4 c1fj4 = C1FJ4.LIZ;
        c1fj4.o4(this.f10384m);
        DuxBadgeView duxBadgeView = this.f10384m;
        Intrinsics.checkNotNull(duxBadgeView);
        duxBadgeView.setMode(3);
        LJJIJIIJIL(3, this.f10384m);
        DuxBadgeView duxBadgeView2 = this.f10384m;
        Intrinsics.checkNotNull(duxBadgeView2);
        duxBadgeView2.setText(str);
        DuxBadgeView duxBadgeView3 = this.f10384m;
        Intrinsics.checkNotNull(duxBadgeView3);
        duxBadgeView3.measure(0, 1073741824);
        DuxBadgeView duxBadgeView4 = this.q;
        if (duxBadgeView4 != null) {
            c1fj4.o4(duxBadgeView4);
            duxBadgeView4.setMode(3);
            LJJIJIIJIL(3, duxBadgeView4);
            duxBadgeView4.setText(str);
            duxBadgeView4.measure(0, 1073741824);
        }
        LJJII(LJIILL());
        LJJIFFI();
        LJJIJL(true);
        DuxBadgeView duxBadgeView5 = this.f10384m;
        if (duxBadgeView5 != null) {
            duxBadgeView5.setVisibility(0);
        }
        LJJIJIL(duxBadgeView5, c1758680vl1);
        if (duxBadgeView5 != null) {
            mode = duxBadgeView5.getMode();
        } else {
            mode = 1;
        }
        if (ScreenInBurnStrategyV6Experiment.LIZ() && duxBadgeView5 != null) {
            TimonTransmit.android_view_View_post(duxBadgeView5, new C1BWX(mode, duxBadgeView5));
        }
        DuxBadgeView duxBadgeView6 = this.q;
        if (duxBadgeView6 != null) {
            duxBadgeView6.setVisibility(0);
            LJJIJIL(duxBadgeView6, c1758680vl1);
        }
        if (c1fj4.W3()) {
            iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, c1fj4.B3(LJIJJLI()) - c1fj4.z3(LJIJJLI()), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        } else {
            iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 44, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        }
        DuxBadgeView duxBadgeView7 = this.f10384m;
        Intrinsics.checkNotNull(duxBadgeView7);
        if (duxBadgeView7.getMeasuredWidth() >= iRoundToInt) {
            StringBuilder sb = new StringBuilder("showBadgeText ");
            sb.append(str);
            sb.append(", width=");
            DuxBadgeView duxBadgeView8 = this.f10384m;
            Intrinsics.checkNotNull(duxBadgeView8);
            sb.append(duxBadgeView8.getMeasuredWidth());
            sb.append(", is large than ");
            sb.append(iRoundToInt);
            ALog.i("HomeTopTabItemView", sb.toString());
            DuxBadgeView duxBadgeView9 = this.f10384m;
            if (duxBadgeView9 != null) {
                duxBadgeView9.setVisibility(8);
            }
            DuxBadgeView duxBadgeView10 = this.q;
            if (duxBadgeView10 != null) {
                duxBadgeView10.setVisibility(8);
            }
        }
        DuxBadgeView duxBadgeView11 = this.f10384m;
        Intrinsics.checkNotNull(duxBadgeView11);
        if (duxBadgeView11.getVisibility() != 0) {
            return 2;
        }
        return 0;
    }

    public final void LJJIJLIJ(int i, boolean z) throws Resources.NotFoundException, NumberFormatException {
        ConcurrentHashMap<String, LottieComposition> concurrentHashMap;
        boolean zIsCurrentDarkMode;
        ITopTabAbility topTabAbility;
        int i2;
        if (i != 0) {
            if (i != 1) {
                if (i != 2 && i != 3) {
                    DuxBadgeView duxBadgeView = this.f10384m;
                    if (duxBadgeView != null) {
                        duxBadgeView.setAlpha(1.0f);
                    }
                } else {
                    LJ();
                    AutoPlayLottieView autoPlayLottieView = this.k;
                    if (((autoPlayLottieView != null && autoPlayLottieView.isAnimating()) || !z) && this.A != null) {
                        new ALambdaS160S0110000_50(this, z, 1).invoke();
                    }
                    CustomRelativeLayout customRelativeLayout = this.o;
                    if (customRelativeLayout != null) {
                        customRelativeLayout.setVisibility(8);
                    }
                    View view = this.j;
                    if (view != null) {
                        view.setVisibility(0);
                    }
                    AutoPlayLottieView autoPlayLottieView2 = this.k;
                    if (autoPlayLottieView2 != null) {
                        autoPlayLottieView2.setVisibility(0);
                    }
                    AutoPlayLottieView autoPlayLottieView3 = this.l;
                    if (autoPlayLottieView3 != null) {
                        if (z) {
                            i2 = 0;
                        } else {
                            i2 = 8;
                        }
                        autoPlayLottieView3.setVisibility(i2);
                    }
                    DuxBadgeView duxBadgeView2 = this.f10384m;
                    if (duxBadgeView2 != null) {
                        duxBadgeView2.setAlpha(1.0f);
                    }
                }
            } else {
                LJIIJ();
                DuxTextView duxTextView = this.i;
                if (duxTextView != null) {
                    duxTextView.setVisibility(4);
                }
                View view2 = this.j;
                if (view2 != null) {
                    view2.setVisibility(8);
                }
                AutoPlayLottieView autoPlayLottieView4 = this.k;
                if (autoPlayLottieView4 != null) {
                    autoPlayLottieView4.setVisibility(8);
                }
                AutoPlayLottieView autoPlayLottieView5 = this.l;
                if (autoPlayLottieView5 != null) {
                    autoPlayLottieView5.setVisibility(8);
                }
                CustomRelativeLayout customRelativeLayout2 = this.o;
                if (customRelativeLayout2 != null) {
                    customRelativeLayout2.setVisibility(0);
                }
                DuxBadgeView duxBadgeView3 = this.f10384m;
                if (duxBadgeView3 != null) {
                    duxBadgeView3.setAlpha(0.0f);
                }
                LJJIIZ();
            }
        } else {
            DuxTextView duxTextView2 = this.i;
            if (duxTextView2 != null) {
                duxTextView2.setVisibility(0);
            }
            if (this.A != null) {
                new ALambdaS881S0100000_50(this, 212).invoke();
            }
            DuxBadgeView duxBadgeView4 = this.f10384m;
            if (duxBadgeView4 != null) {
                duxBadgeView4.setAlpha(1.0f);
            }
        }
        AutoPlayLottieView autoPlayLottieView6 = this.k;
        if (autoPlayLottieView6 != null) {
            if (autoPlayLottieView6.getVisibility() == 0) {
                if (this.B.LJII()) {
                    DuxTextView duxTextView3 = this.i;
                    if (duxTextView3 != null) {
                        duxTextView3.setVisibility(4);
                    }
                    CustomRelativeLayout customRelativeLayout3 = this.o;
                    if (customRelativeLayout3 != null) {
                        customRelativeLayout3.setVisibility(8);
                    }
                    autoPlayLottieView6.cancelAnimation();
                    if (HomeActivityLottieEffectControlExp.LIZ().LIZIZ()) {
                        autoPlayLottieView6.setProgress(0.0f);
                    }
                } else {
                    autoPlayLottieView6.playAnimation();
                }
            } else {
                autoPlayLottieView6.cancelAnimation();
                if (HomeActivityLottieEffectControlExp.LIZ().LIZIZ()) {
                    autoPlayLottieView6.setProgress(0.0f);
                }
            }
        }
        AutoPlayLottieView autoPlayLottieView7 = this.l;
        if (autoPlayLottieView7 != null) {
            if (autoPlayLottieView7.getVisibility() == 0) {
                if (this.B.LJII()) {
                    DuxTextView duxTextView4 = this.i;
                    if (duxTextView4 != null) {
                        duxTextView4.setVisibility(4);
                    }
                    CustomRelativeLayout customRelativeLayout4 = this.o;
                    if (customRelativeLayout4 != null) {
                        customRelativeLayout4.setVisibility(8);
                    }
                    autoPlayLottieView7.cancelAnimation();
                    if (HomeActivityLottieEffectControlExp.LIZ().LIZIZ()) {
                        autoPlayLottieView7.setProgress(0.0f);
                    }
                } else {
                    autoPlayLottieView7.playAnimation();
                }
            } else {
                autoPlayLottieView7.cancelAnimation();
                if (HomeActivityLottieEffectControlExp.LIZ().LIZIZ()) {
                    autoPlayLottieView7.setProgress(0.0f);
                }
            }
        }
        int i3 = this.E;
        if (i3 != i) {
            this.E = i;
            ITopTabAbility topTabAbility2 = EzHomePage.getTopTabAbility();
            if (topTabAbility2 != null) {
                zIsCurrentDarkMode = topTabAbility2.isCurrentDarkMode(false);
            } else {
                zIsCurrentDarkMode = true;
            }
            if (LJIJJ() && (topTabAbility = EzHomePage.getTopTabAbility()) != null) {
                Integer numLIZIZ = LIZIZ();
                if (numLIZIZ == null) {
                    C1FJM c1fjm = this.z;
                    if (c1fjm != null) {
                        numLIZIZ = c1fjm.LIZIZ();
                    } else {
                        numLIZIZ = null;
                    }
                }
                topTabAbility.updateIndicator(numLIZIZ);
            }
            if (this.E == 0) {
                x4(zIsCurrentDarkMode);
            }
            LJJIJL(true);
            View viewLJIILL = LJIILL();
            LJJIII(viewLJIILL);
            LJJII(viewLJIILL);
            LJJIFFI();
            LJJIIZI();
        } else if (i3 != 0) {
            LJJIL();
        }
        int i4 = this.E;
        if (i4 != 2 && i4 != 3) {
            if (this.D != null) {
                AutoPlayLottieView autoPlayLottieView8 = this.k;
                if (autoPlayLottieView8 != null) {
                    autoPlayLottieView8.setAnimationUrl(null);
                }
                AutoPlayLottieView autoPlayLottieView9 = this.l;
                if (autoPlayLottieView9 != null) {
                    autoPlayLottieView9.setAnimationUrl(null);
                }
                Keva keva = C0L56.LIZ;
                String str = this.r;
                if (str != null && (concurrentHashMap = C0L56.LIZIZ.get(str)) != null) {
                    concurrentHashMap.clear();
                }
                this.D = null;
            }
            Runnable runnable = this.f10383O;
            if (runnable != null) {
                ThreadUtils.LIZ(runnable);
                this.f10383O = null;
            }
            this.G = null;
            LJIJ(4);
        }
        this.f10382J = false;
    }

    @Override // X.C1BVU
    public final void v4(int i, int i2, int i3) {
        boolean zIsCurrentDarkMode;
        int i4;
        LJIILJJIL();
        ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
        if (topTabAbility != null) {
            zIsCurrentDarkMode = topTabAbility.isCurrentDarkMode(false);
        } else {
            zIsCurrentDarkMode = true;
        }
        C1106104Ee c1106104Ee = this.n;
        Intrinsics.checkNotNull(c1106104Ee);
        if (zIsCurrentDarkMode) {
            i4 = i;
        } else {
            i4 = i2;
        }
        c1106104Ee.setImageResource(i4);
        C1106104Ee c1106104Ee2 = this.n;
        Intrinsics.checkNotNull(c1106104Ee2);
        c1106104Ee2.setAlpha(1.0f);
        C1106104Ee c1106104Ee3 = this.n;
        Intrinsics.checkNotNull(c1106104Ee3);
        c1106104Ee3.setVisibility(i3);
        MainTopbarIconService mainTopbarIconServiceLJFF = MainTopbarIconServiceImpl.LJFF();
        C1106104Ee c1106104Ee4 = this.n;
        Intrinsics.checkNotNull(c1106104Ee4);
        mainTopbarIconServiceLJFF.LIZ(c1106104Ee4, i, i2);
    }

    @Override // X.C1BVU
    public final void D4(int i, int i2, int i3) {
        LJIILJJIL();
        C1106104Ee c1106104Ee = this.n;
        Intrinsics.checkNotNull(c1106104Ee);
        float f = i;
        c1106104Ee.getLayoutParams().width = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        C1106104Ee c1106104Ee2 = this.n;
        Intrinsics.checkNotNull(c1106104Ee2);
        c1106104Ee2.getLayoutParams().height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, i2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        C1106104Ee c1106104Ee3 = this.n;
        Intrinsics.checkNotNull(c1106104Ee3);
        float f2 = i3;
        ViewExtKt.setMarginStart(c1106104Ee3, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        this.f = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        this.g = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    }

    public static void LJJIJ(HomeTopTabItemViewDelegate homeTopTabItemViewDelegate, View view, boolean z, int i) {
        ITopTabAbility topTabAbility;
        int rightAreaWidth;
        ViewGroup viewGroupLIZ;
        C1106104Ee c1106104Ee;
        if ((i & 2) != 0) {
            z = false;
        }
        float f = homeTopTabItemViewDelegate.b;
        Pair pair = TuplesKt.to(Integer.valueOf((int) (homeTopTabItemViewDelegate.d * f)), Integer.valueOf((int) (homeTopTabItemViewDelegate.e * f)));
        int iIntValue = ((Number) pair.getFirst()).intValue();
        int iIntValue2 = ((Number) pair.getSecond()).intValue();
        int i2 = homeTopTabItemViewDelegate.F / 2;
        if (!z) {
            iIntValue = 0;
        }
        C1214150hak.LJI(view, i2 - iIntValue);
        C1FJ4 c1fj4 = C1FJ4.LIZ;
        if (c1fj4.W3() && (c1106104Ee = homeTopTabItemViewDelegate.n) != null && c1106104Ee.getVisibility() == 0) {
            C1214150hak.LJII(view, homeTopTabItemViewDelegate.f + homeTopTabItemViewDelegate.g + homeTopTabItemViewDelegate.LJIIZILJ());
        } else {
            int i3 = homeTopTabItemViewDelegate.F / 2;
            if (!z) {
                iIntValue2 = 0;
            }
            C1214150hak.LJII(view, i3 - iIntValue2);
        }
        if (!c1fj4.W3() && homeTopTabItemViewDelegate.n != null && (topTabAbility = EzHomePage.getTopTabAbility()) != null) {
            String str = homeTopTabItemViewDelegate.r;
            if (str == null) {
                str = "";
            }
            if (topTabAbility.isShowOnLast(str) && C1214150hak.LIZJ(view) < (rightAreaWidth = homeTopTabItemViewDelegate.getRightAreaWidth()) && (viewGroupLIZ = C2146908Mm.LIZ(homeTopTabItemViewDelegate.h)) != null) {
                viewGroupLIZ.setPadding(0, 0, rightAreaWidth - ViewExtKt.LIZ(homeTopTabItemViewDelegate.getContentView()), 0);
            }
        }
    }

    @Override // X.C1BVU
    public final void A4(SimpleUser simpleUser, String componentId, InterfaceC2308021FFt interfaceC2308021FFt, boolean z, Function0<Unit> callBack) throws NumberFormatException {
        UrlModel avatarThumb;
        boolean z2;
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        this.L = simpleUser;
        if (simpleUser != null && (avatarThumb = simpleUser.getAvatarThumb()) != null) {
            LJIIJ();
            C2307971FFo c2307971FFo = this.C;
            if (c2307971FFo != null) {
                if (this.N && getBadgeStyle() == 1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                c2307971FFo.LIZJ(avatarThumb, componentId, interfaceC2308021FFt, z, z2, callBack);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01a2 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x01ae  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJJI(final com.ss.android.ugc.aweme.homepage.tab.ui.HomeTopTabItemViewDelegate r30, final com.ss.android.ugc.aweme.base.ui.AutoPlayLottieView r31, final boolean r32, java.lang.Boolean r33, kotlin.jvm.functions.Function0 r34, int r35) throws android.content.res.Resources.NotFoundException, java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 917
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.homepage.tab.ui.HomeTopTabItemViewDelegate.LJJI(com.ss.android.ugc.aweme.homepage.tab.ui.HomeTopTabItemViewDelegate, com.ss.android.ugc.aweme.base.ui.AutoPlayLottieView, boolean, java.lang.Boolean, kotlin.jvm.functions.Function0, int):void");
    }
}
