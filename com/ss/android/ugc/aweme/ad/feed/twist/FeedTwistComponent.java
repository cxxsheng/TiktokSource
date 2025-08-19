package com.ss.android.ugc.aweme.ad.feed.twist;

import X.AbstractC21360818br;
import X.C03HC;
import X.C146D;
import X.C1673740tY1;
import X.C1673830tYA;
import X.C1674810tZk;
import X.C18ZH;
import X.C18ZM;
import X.C18ZN;
import X.C2002107m4;
import X.C21347418Zh;
import X.C21347618Zj;
import X.C21374918e8;
import X.C21375118eA;
import X.C788130Up6;
import X.C951810alc;
import X.InterfaceC1005800cAh;
import X.InterfaceC21375318eC;
import X.InterfaceC944310aZW;
import X.RunnableC21375018e9;
import X.RunnableC21375218eB;
import Y.AObjectS181S0100000_44;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.PointF;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.DeviceUtils;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.commercialize.splash.SplashPublicLifecycleVM;
import com.bytedance.ies.ugc.aweme.commercialize.splash.service.SplashAdServices;
import com.bytedance.ies.ugc.aweme.commercialize.splash.util.SplashAdLogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ad.splash.parallax.SplashParallaxStyleView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.ability.IMFPageAbility;
import com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent;
import com.ss.android.ugc.aweme.ad.base.lifecycle.player.AdFeedPlayerVM;
import com.ss.android.ugc.aweme.ad.base.trace.ComponentTraceHelper;
import com.ss.android.ugc.aweme.ad.feed.twist.FeedTwistComponent;
import com.ss.android.ugc.aweme.ad.feed.twist.settings.DisableTopViewTwistOptSettings;
import com.ss.android.ugc.aweme.ad.feed.twist.settings.DisableTopViewTwistUnregisterWhenNotSplashSettings;
import com.ss.android.ugc.aweme.ad.feed.twist.settings.DisableTopViewTwistUnselectOptSettings;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum;
import com.ss.android.ugc.aweme.commercialize.log.AdLogService;
import com.ss.android.ugc.aweme.commercialize.log.IAdLogService;
import com.ss.android.ugc.aweme.commercialize.service.IAdRouterTaskFactoryService;
import com.ss.android.ugc.aweme.commercialize.service.ISendTrackService;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.AwemeSplashInfo;
import com.ss.android.ugc.aweme.feed.model.TwistInfo;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes40.dex */
public final class FeedTwistComponent extends BaseAdFeedComponent {
    public static boolean U;
    public final String A;
    public View B;
    public boolean C;
    public boolean D;
    public SplashParallaxStyleView E;
    public InterfaceC21375318eC F;
    public final C21347618Zj G;
    public final C21375118eA H;
    public final RunnableC21375218eB I;

    /* renamed from: J, reason: collision with root package name */
    public final RunnableC21375018e9 f8504J;
    public boolean K;
    public boolean L;
    public boolean M;
    public boolean N;

    /* renamed from: O, reason: collision with root package name */
    public String f8505O;
    public final AObjectS181S0100000_44 P;
    public final AObjectS181S0100000_44 Q;
    public final AObjectS181S0100000_44 R;
    public final AObjectS181S0100000_44 S;
    public final C21374918e8 T;

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent
    public final InterfaceC944310aZW LJJL() {
        return AdFeedComponentEnum.FeedTwistComponent;
    }

    public final Aweme LJJLIIIJL() {
        return this.a.getAweme();
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJLI() {
        super.LJJJJLI();
        SplashAdLogger.SHOW.i(this.A, "onTwistPause onUnSelect");
        this.K = false;
        LJJLIIJ();
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, X.InterfaceC1573060qvd
    public final boolean LJFF() {
        FragmentActivity activity;
        Aweme awemeAl1;
        Fragment fragment = this.a.getFragment();
        if (fragment != null && (activity = fragment.getActivity()) != null && (awemeAl1 = C2002107m4.al1(activity)) != null && !CommonAdDataBaseUtils.LIZIZ(awemeAl1)) {
            Lazy lazy = ComponentTraceHelper.LIZ;
            ComponentTraceHelper.LJ(AdFeedComponentEnum.FeedTwistComponent, 2, awemeAl1, AwemeRawAdExtensions.LIZIZ(this.a.getAweme()));
            return false;
        }
        return true;
    }

    public final void LJJLIIIJLJLI() {
        Long adId;
        AwemeRawAd awemeRawAdLIZIZ;
        SplashAdLogger splashAdLogger = SplashAdLogger.SHOW;
        String str = this.A;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("notifyEnterBackground onTwistPause: ");
        Aweme awemeLJJLIIIJL = LJJLIIIJL();
        if (awemeLJJLIIIJL != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(awemeLJJLIIIJL)) != null) {
            adId = awemeRawAdLIZIZ.getAdId();
        } else {
            adId = null;
        }
        sb.append(adId);
        splashAdLogger.i(str, StringBuilderCache.release(sb));
        SplashParallaxStyleView splashParallaxStyleView = this.E;
        if (splashParallaxStyleView != null) {
            TimonTransmit.android_view_View_removeCallbacks(splashParallaxStyleView, this.f8504J);
        }
        InterfaceC21375318eC interfaceC21375318eC = this.F;
        if (interfaceC21375318eC != null) {
            interfaceC21375318eC.LIZJ();
        }
        LJJLJ();
    }

    public final void LJJLIIIJLLLLLLLZ() {
        Long adId;
        AwemeRawAd awemeRawAdLIZIZ;
        if (this.K && CommonAdDataBaseUtils.LIZIZ(LJJLIIIJL())) {
            SplashAdLogger splashAdLogger = SplashAdLogger.SHOW;
            String str = this.A;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("notifyEnterForeground onTwistResume: ");
            Aweme awemeLJJLIIIJL = LJJLIIIJL();
            if (awemeLJJLIIIJL != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(awemeLJJLIIIJL)) != null) {
                adId = awemeRawAdLIZIZ.getAdId();
            } else {
                adId = null;
            }
            sb.append(adId);
            splashAdLogger.i(str, StringBuilderCache.release(sb));
            InterfaceC21375318eC interfaceC21375318eC = this.F;
            if (interfaceC21375318eC != null) {
                interfaceC21375318eC.LIZIZ();
            }
        }
    }

    public final void LJJLJ() {
        SplashAdLogger.SHOW.i(this.A, "tryHideGuideView");
        this.C = false;
        SplashParallaxStyleView splashParallaxStyleView = this.E;
        if (splashParallaxStyleView != null) {
            RelativeLayout relativeLayout = splashParallaxStyleView.h;
            if (relativeLayout != null) {
                relativeLayout.setVisibility(4);
            }
            TextView textView = splashParallaxStyleView.i;
            if (textView != null) {
                textView.setVisibility(4);
            }
        }
        SplashParallaxStyleView splashParallaxStyleView2 = this.E;
        if (splashParallaxStyleView2 != null) {
            TimonTransmit.android_view_View_removeCallbacks(splashParallaxStyleView2, this.I);
        }
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJIJLIJ() {
        int i;
        View rootView = this.a.getRootView();
        if (CommonAdDataBaseUtils.LJL(LJJLIIIJL())) {
            i = R.id.yk__res_0x7f0aa090;
        } else {
            i = R.id._02a_res_0x7f0aafee;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, i);
        this.B = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
        }
        super.LJJIJLIJ();
        Context context = this.a.getContext();
        if (context == null) {
            return;
        }
        View view = this.B;
        if (view instanceof ViewGroup) {
            Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.view.ViewGroup");
            if (this.F == null) {
                C18ZH c18zhLIZLLL = SplashAdServices.LJI().LIZLLL();
                c18zhLIZLLL.LJ(context, this.G, this.H);
                this.F = c18zhLIZLLL;
            }
        }
        this.N = true;
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJL() {
        super.LJJJJL();
        SplashAdLogger splashAdLogger = SplashAdLogger.SHOW;
        String str = this.A;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onTwistPause onUnBind: ");
        sb.append(this.K);
        splashAdLogger.i(str, StringBuilderCache.release(sb));
        if (this.K && !((Boolean) DisableTopViewTwistUnselectOptSettings.LIZ.getValue()).booleanValue()) {
            Lazy lazy = ComponentTraceHelper.LIZ;
            ComponentTraceHelper.LJ(AdFeedComponentEnum.FeedTwistComponent, 4, this.a.getAweme(), AwemeRawAdExtensions.LIZIZ(this.a.getAweme()));
            this.K = false;
            LJJLIIJ();
        }
    }

    public final boolean LJJLIIIJJIZ() {
        boolean z;
        if (U && this.K && CommonAdDataBaseUtils.LIZIZ(LJJLIIIJL()) && !this.L && this.M && !this.N) {
            z = true;
        } else {
            z = false;
        }
        if (!DisableTopViewTwistOptSettings.LIZ()) {
            Fragment fragment = this.a.getFragment();
            FragmentActivity activity = null;
            if (fragment != null) {
                activity = fragment.getActivity();
            }
            if ((activity instanceof LifecycleOwner) && activity != null) {
                C788130Up6.LIZ.getClass();
                InterfaceC1005800cAh interfaceC1005800cAh = (InterfaceC1005800cAh) C788130Up6.LJFF(InterfaceC1005800cAh.class, activity);
                if (interfaceC1005800cAh == null) {
                    return z;
                }
                boolean zIsUnderRecommendFeed = interfaceC1005800cAh.isUnderRecommendFeed();
                SplashAdLogger splashAdLogger = SplashAdLogger.SHOW;
                String str = this.A;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("canResume: underRecommendFragment:");
                sb.append(zIsUnderRecommendFeed);
                splashAdLogger.i(str, StringBuilderCache.release(sb));
                if (z && zIsUnderRecommendFeed) {
                    return true;
                }
                return false;
            }
            return z;
        }
        return z;
    }

    public final void LJJLIIJ() {
        C1673830tYA<Boolean> c1673830tYA;
        C1673830tYA<C1674810tZk> c1673830tYA2;
        C1673830tYA<Boolean> c1673830tYA3;
        C1673830tYA<Boolean> c1673830tYA4;
        LJJLIIIJLJLI();
        C1673740tY1 c1673740tY1 = this.b;
        if (c1673740tY1 != null && (c1673830tYA4 = c1673740tY1.q) != null) {
            c1673830tYA4.removeObserver(this.P);
        }
        C1673740tY1 c1673740tY12 = this.b;
        if (c1673740tY12 != null && (c1673830tYA3 = c1673740tY12.p) != null) {
            c1673830tYA3.removeObserver(this.Q);
        }
        AdFeedPlayerVM adFeedPlayerVM = this.d;
        if (adFeedPlayerVM != null && (c1673830tYA2 = adFeedPlayerVM.h) != null) {
            c1673830tYA2.removeObserver(this.T);
        }
        if (!DisableTopViewTwistOptSettings.LIZ()) {
            Lazy<SplashPublicLifecycleVM> lazy = SplashPublicLifecycleVM.LJFF;
            C03HC.LIZ().LIZIZ.removeObserver(this.S);
        } else {
            C1673740tY1 c1673740tY13 = this.b;
            if (c1673740tY13 != null && (c1673830tYA = c1673740tY13.l) != null) {
                c1673830tYA.removeObserver(this.R);
            }
        }
        View view = this.B;
        if (view != null) {
            view.setVisibility(8);
        }
    }

    public final void LJJLJLI() {
        SplashAdLogger splashAdLogger = SplashAdLogger.SHOW;
        splashAdLogger.i(this.A, "tryShowGuideView");
        if (!this.C && LJFF()) {
            splashAdLogger.i(this.A, "showGuideView");
            SplashParallaxStyleView splashParallaxStyleView = this.E;
            if (splashParallaxStyleView != null) {
                TimonTransmit.android_view_View_removeCallbacks(splashParallaxStyleView, this.I);
                String str = this.f8505O;
                RelativeLayout relativeLayout = splashParallaxStyleView.h;
                if (relativeLayout != null) {
                    relativeLayout.setVisibility(0);
                }
                TextView textView = splashParallaxStyleView.i;
                if (textView != null) {
                    textView.setVisibility(0);
                    if (str != null && str.length() > 0) {
                        textView.setText(str);
                    }
                }
                ValueAnimator valueAnimator = splashParallaxStyleView.f8338m;
                if (valueAnimator != null) {
                    valueAnimator.start();
                }
                TimonTransmit.android_view_View_postDelayed(splashParallaxStyleView, this.I, 5000L);
                this.C = true;
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJJL() {
        C1673830tYA<Boolean> c1673830tYA;
        C1673830tYA<C1674810tZk> c1673830tYA2;
        C1673830tYA<Boolean> c1673830tYA3;
        C1673830tYA<Boolean> c1673830tYA4;
        super.LJJJJJL();
        this.K = true;
        Fragment fragment = this.a.getFragment();
        if (fragment != null) {
            C1673740tY1 c1673740tY1 = this.b;
            if (c1673740tY1 != null && (c1673830tYA4 = c1673740tY1.q) != null) {
                c1673830tYA4.observe(fragment, this.P, false);
            }
            C1673740tY1 c1673740tY12 = this.b;
            if (c1673740tY12 != null && (c1673830tYA3 = c1673740tY12.p) != null) {
                c1673830tYA3.observe(fragment, this.Q, false);
            }
            AdFeedPlayerVM adFeedPlayerVM = this.d;
            if (adFeedPlayerVM != null && (c1673830tYA2 = adFeedPlayerVM.h) != null) {
                c1673830tYA2.observe(fragment, this.T, false);
            }
            if (!DisableTopViewTwistOptSettings.LIZ()) {
                Lazy<SplashPublicLifecycleVM> lazy = SplashPublicLifecycleVM.LJFF;
                C03HC.LIZ().LIZIZ.observe(fragment, this.S, false);
            } else {
                C1673740tY1 c1673740tY13 = this.b;
                if (c1673740tY13 != null && (c1673830tYA = c1673740tY13.l) != null) {
                    c1673830tYA.observe(fragment, this.R, false);
                }
            }
        }
        if (CommonAdDataBaseUtils.LJLJJL(LJJLIIIJL())) {
            U = true;
            this.N = false;
        }
        if (!((Boolean) DisableTopViewTwistUnselectOptSettings.LIZ.getValue()).booleanValue() && CommonAdDataBaseUtils.LJJJI(LJJLIIIJL())) {
            U = true;
            this.N = false;
        }
        if (LJJLIIIJJIZ()) {
            SplashAdLogger.SHOW.i(this.A, "onTwistResume onSelect");
            LJJLIIIJLLLLLLLZ();
        } else {
            SplashAdLogger.SHOW.i(this.A, "onTwistPause onSelect");
            LJJLIIIJLJLI();
        }
        if (CommonAdDataBaseUtils.LJJJI(LJJLIIIJL())) {
            LJJLL(false);
        }
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJIZ(int i) {
        this.M = false;
        SplashAdLogger.SHOW.i(this.A, "onTwistPause onPause");
        LJJLIIIJLJLI();
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJI(C951810alc params) {
        Intrinsics.checkNotNullParameter(params, "params");
        super.LJJJI(params);
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJIZL(int i) {
        this.M = true;
        if (LJJLIIIJJIZ()) {
            SplashAdLogger.SHOW.i(this.A, "onTwistResume onResume");
            if (this.D) {
                LJJLL(false);
                this.D = false;
            }
            LJJLIIIJLLLLLLLZ();
            return;
        }
        SplashAdLogger.SHOW.i(this.A, "onTwistPause onResume");
        LJJLIIIJLJLI();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v13, types: [X.18Zj] */
    /* JADX WARN: Type inference failed for: r0v14, types: [X.18eA] */
    /* JADX WARN: Type inference failed for: r0v15, types: [X.18eB] */
    /* JADX WARN: Type inference failed for: r0v22, types: [X.18e8] */
    public FeedTwistComponent(final C146D provider) {
        int navigationBarHeight;
        super(provider);
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.A = "FeedTwistComponent";
        C18ZM c18zm = new C18ZM();
        c18zm.LIZ = UIUtils.getScreenWidth(this.a.getContext());
        int screenHeight = UIUtils.getScreenHeight(ApplicationHolder.getApplication());
        if (ApplicationHolder.getCurrentActivity() == null) {
            navigationBarHeight = 0;
        } else {
            navigationBarHeight = DeviceUtils.getNavigationBarHeight(ApplicationHolder.getCurrentActivity());
        }
        c18zm.LIZIZ = screenHeight - navigationBarHeight;
        c18zm.LJII = "feed";
        final C18ZN c18zn = new C18ZN(c18zm);
        this.G = new C21347418Zh(c18zn) { // from class: X.18Zj
        };
        this.H = new AbstractC21360818br() { // from class: X.18eA
            @Override // X.AbstractC21360818br
            public final void LIZIZ() {
            }

            @Override // X.AbstractC21360818br
            public final void LIZJ() {
            }

            @Override // X.AbstractC21360818br
            public final void LJFF(PointF clickPoint, HashMap<String, Object> map, HashMap<String, Object> map2) {
                Intrinsics.checkNotNullParameter(clickPoint, "clickPoint");
            }

            @Override // X.AbstractC21360818br
            public final void LJ(String label, HashMap<String, Object> map, HashMap<String, Object> map2) {
                AwemeRawAd awemeRawAdLIZIZ;
                Object obj;
                String string;
                String string2;
                String string3;
                Intrinsics.checkNotNullParameter(label, "label");
                Aweme awemeLJJLIIIJL = this.LIZ.LJJLIIIJL();
                if (awemeLJJLIIIJL != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(awemeLJJLIIIJL)) != null) {
                    if (map != null) {
                        obj = map.get("refer");
                    } else {
                        obj = null;
                    }
                    IAdLogService iAdLogServiceLJI = AdLogService.LJI();
                    Long creativeId = awemeRawAdLIZIZ.getCreativeId();
                    String str = "";
                    if (creativeId == null || (string = creativeId.toString()) == null) {
                        string = "";
                    }
                    String logExtra = awemeRawAdLIZIZ.getLogExtra();
                    Long groupId = awemeRawAdLIZIZ.getGroupId();
                    if (groupId == null || (string2 = groupId.toString()) == null) {
                        string2 = "";
                    }
                    C19818112Zc c19818112ZcLIZ = iAdLogServiceLJI.LIZ("draw_ad", label, string, logExtra, string2, null);
                    if (obj != null && (string3 = obj.toString()) != null) {
                        str = string3;
                    }
                    c19818112ZcLIZ.LIZLLL(str, "refer");
                    c19818112ZcLIZ.LJIIIZ();
                }
            }

            @Override // X.AbstractC21360818br
            public final void LJI(C18YQ c18yq, PointF clickPoint, HashMap<String, Object> map, HashMap<String, Object> map2, int i) throws JSONException {
                AwemeRawAd awemeRawAdLIZIZ;
                String string;
                Aweme awemeLJJLIIIJL;
                AwemeRawAd awemeRawAdLIZIZ2;
                AwemeSplashInfo splashInfo;
                AwemeRawAd awemeRawAdLIZIZ3;
                AwemeSplashInfo splashInfo2;
                String string2;
                Aweme awemeAl1;
                boolean z;
                FragmentActivity activity;
                Intrinsics.checkNotNullParameter(clickPoint, "clickPoint");
                String awesomeSplashId = null;
                if (!((Boolean) DisableTopViewTwistUnregisterWhenNotSplashSettings.LIZ.getValue()).booleanValue()) {
                    Fragment fragment = provider.getFragment();
                    if (fragment != null && (activity = fragment.getActivity()) != null) {
                        awemeAl1 = C2002107m4.al1(activity);
                    } else {
                        awemeAl1 = null;
                    }
                    boolean z2 = !CommonAdDataBaseUtils.LIZIZ(awemeAl1);
                    IMFPageAbility iMFPageAbility = EzHomePage.INSTANCE.getIMFPageAbility();
                    if (iMFPageAbility != null && iMFPageAbility.onFeedPage()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    boolean z3 = !z;
                    if (z2 || z3) {
                        SplashAdLogger splashAdLogger = SplashAdLogger.SHOW;
                        String str = this.LIZ.A;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("onTwistPause wrapClick: hasShowSplash:");
                        sb.append(FeedTwistComponent.U);
                        sb.append(" isSelect:");
                        sb.append(this.LIZ.K);
                        sb.append(" isMaskShow:");
                        sb.append(this.LIZ.L);
                        sb.append(" isResume:");
                        sb.append(this.LIZ.M);
                        sb.append(" isFirstBind:");
                        sb.append(this.LIZ.N);
                        sb.append(" isCurrentAwemeNotMatch:");
                        sb.append(z2);
                        sb.append(" isNotUnderFeed:");
                        sb.append(z3);
                        splashAdLogger.i(str, StringBuilderCache.release(sb));
                        this.LIZ.LJJLIIIJLJLI();
                        JSONObject jSONObject = new JSONObject();
                        FeedTwistComponent feedTwistComponent = this.LIZ;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("hasShowSplash:");
                        sb2.append(FeedTwistComponent.U);
                        sb2.append(" isSelect:");
                        sb2.append(feedTwistComponent.K);
                        sb2.append(" isMaskShow:");
                        sb2.append(feedTwistComponent.L);
                        sb2.append(" isResume:");
                        sb2.append(feedTwistComponent.M);
                        sb2.append(" isFirstBind:");
                        sb2.append(feedTwistComponent.N);
                        jSONObject.put("canResume", StringBuilderCache.release(sb2));
                        TerminalMonitor.monitorCommonLog("feed_twist_widget_not_current", jSONObject);
                        return;
                    }
                }
                Aweme awemeLJJLIIIJL2 = this.LIZ.LJJLIIIJL();
                if (awemeLJJLIIIJL2 != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(awemeLJJLIIIJL2)) != null) {
                    SplashAdLogger splashAdLogger2 = SplashAdLogger.SHOW;
                    String str2 = this.LIZ.A;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("wrapClick: ");
                    sb3.append(awemeRawAdLIZIZ.getAdId());
                    splashAdLogger2.i(str2, StringBuilderCache.release(sb3));
                    IAdLogService iAdLogServiceLJI = AdLogService.LJI();
                    Long creativeId = awemeRawAdLIZIZ.getCreativeId();
                    String str3 = "";
                    if (creativeId == null || (string = creativeId.toString()) == null) {
                        string = "";
                    }
                    String logExtra = awemeRawAdLIZIZ.getLogExtra();
                    Long groupId = awemeRawAdLIZIZ.getGroupId();
                    if (groupId != null && (string2 = groupId.toString()) != null) {
                        str3 = string2;
                    }
                    C19818112Zc c19818112ZcLIZ = iAdLogServiceLJI.LIZ("draw_ad", "click", string, logExtra, str3, null);
                    c19818112ZcLIZ.LIZ(map2);
                    c19818112ZcLIZ.LJIIIZ();
                    SplashAdServices.getSplashAdService().LJJIIZ(awemeRawAdLIZIZ, "draw_ad", "topview_splash_click", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("refer", "fancy_material")), map2);
                    ISendTrackService.LIZ.getClass();
                    C930390aD4.LIZ().LIZ("click", awemeRawAdLIZIZ.getClickTrackUrlList(), awemeRawAdLIZIZ.getCreativeId(), awemeRawAdLIZIZ.getLogExtra());
                    if (this.LIZ.LJJLIIIJL() != null) {
                        FeedTwistComponent feedTwistComponent2 = this.LIZ;
                        Aweme awemeLJJLIIIJL3 = feedTwistComponent2.LJJLIIIJL();
                        if (awemeLJJLIIIJL3 != null && (awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(awemeLJJLIIIJL3)) != null && (splashInfo2 = awemeRawAdLIZIZ3.getSplashInfo()) != null) {
                            awesomeSplashId = splashInfo2.getAwesomeSplashId();
                        }
                        if (!TextUtils.isEmpty(awesomeSplashId) && (awemeLJJLIIIJL = feedTwistComponent2.LJJLIIIJL()) != null && (awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(awemeLJJLIIIJL)) != null && (splashInfo = awemeRawAdLIZIZ2.getSplashInfo()) != null && splashInfo.getSplashFeedType() == 1) {
                            String eventType = provider.getEventType();
                            if (eventType != null) {
                                C196Y.LIZIZ.LJIIIIZZ(this.LIZ.LJJLIIIJL(), eventType);
                            }
                            C196Y.LIZIZ.LIZLLL(this.LIZ.a.getContext(), this.LIZ.LJJLIIIJL(), provider.LIZLLL(), 64, new InterfaceC1564960qiZ() { // from class: X.18eD
                                @Override // X.InterfaceC1564960qiZ
                                public final void LIZ(int i2) {
                                }

                                @Override // X.InterfaceC1564960qiZ
                                public final /* synthetic */ void LIZIZ() {
                                }
                            });
                        } else {
                            Context context = this.LIZ.a.getContext();
                            Aweme awemeLJJLIIIJL4 = this.LIZ.LJJLIIIJL();
                            if (awemeLJJLIIIJL4 != null && context != null) {
                                IAdRouterTaskFactoryService iAdRouterTaskFactoryService = C1555220qSr.LIZ;
                                C1554520qRj c1554520qRjLJIIIIZZ = iAdRouterTaskFactoryService.LJIIIIZZ(awemeLJJLIIIJL4, "draw_ad");
                                c1554520qRjLJIIIIZZ.LIZ.LJI = 77;
                                iAdRouterTaskFactoryService.LJ(c1554520qRjLJIIIIZZ, context).execute();
                            }
                        }
                    }
                    InterfaceC21375318eC interfaceC21375318eC = this.LIZ.F;
                    if (interfaceC21375318eC != null) {
                        interfaceC21375318eC.LIZLLL();
                    }
                    this.LIZ.LJJLJ();
                }
            }
        };
        this.I = new Runnable() { // from class: X.18eB
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                FeedTwistComponent feedTwistComponent = this.a;
                feedTwistComponent.C = false;
                SplashParallaxStyleView splashParallaxStyleView = feedTwistComponent.E;
                if (splashParallaxStyleView != null) {
                    RelativeLayout relativeLayout = splashParallaxStyleView.h;
                    if (relativeLayout != null) {
                        relativeLayout.setVisibility(4);
                    }
                    TextView textView = splashParallaxStyleView.i;
                    if (textView != null) {
                        textView.setVisibility(4);
                    }
                }
            }
        };
        this.f8504J = new RunnableC21375018e9(this);
        this.M = true;
        this.N = true;
        this.P = new AObjectS181S0100000_44(this, 58);
        this.Q = new AObjectS181S0100000_44(this, 57);
        this.R = new AObjectS181S0100000_44(this, 59);
        this.S = new AObjectS181S0100000_44(this, 60);
        this.T = new Observer<C1674810tZk>() { // from class: X.18e8
            public float a;
            public boolean b;

            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                String aid;
                C1674810tZk it = (C1674810tZk) obj;
                Intrinsics.checkNotNullParameter(it, "it");
                String str = it.LIZ;
                Aweme awemeLJJLIIIJL = this.c.LJJLIIIJL();
                if (awemeLJJLIIIJL != null) {
                    aid = awemeLJJLIIIJL.getAid();
                } else {
                    aid = null;
                }
                if (!Intrinsics.areEqual(str, aid)) {
                    SplashAdLogger.SHOW.i(this.c.A, "onPlayProgressChanged not same aid");
                    return;
                }
                float f = it.LIZIZ;
                if (f < this.a) {
                    this.b = true;
                }
                if (f >= 1.0f && this.b) {
                    this.b = false;
                    FeedTwistComponent feedTwistComponent = this.c;
                    feedTwistComponent.getClass();
                    SplashAdLogger.SHOW.i(feedTwistComponent.A, "onReplay");
                    if (!CommonAdDataBaseUtils.LJL(feedTwistComponent.LJJLIIIJL())) {
                        feedTwistComponent.LJJLJLI();
                    }
                }
                this.a = it.LIZIZ;
            }
        };
    }

    /* JADX WARN: Removed duplicated region for block: B:63:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:89:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJLL(boolean r11) {
        /*
            Method dump skipped, instructions count: 381
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.ad.feed.twist.FeedTwistComponent.LJJLL(boolean):void");
    }

    public final void LJJLIL(boolean z, TwistInfo twistInfo) {
        long splashShowTime;
        AwemeRawAd awemeRawAdLIZIZ;
        AwemeSplashInfo splashInfo;
        SplashParallaxStyleView splashParallaxStyleView = this.E;
        if (splashParallaxStyleView != null) {
            if (z) {
                Aweme awemeLJJLIIIJL = LJJLIIIJL();
                if (awemeLJJLIIIJL != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(awemeLJJLIIIJL)) != null && (splashInfo = awemeRawAdLIZIZ.getSplashInfo()) != null) {
                    splashShowTime = (long) splashInfo.getSplashShowTime();
                } else {
                    splashShowTime = PageSessionHandleDelay.DEFAULT;
                }
                long jCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast((twistInfo.getDisplayDelayTime() - splashShowTime) - LivePhotoEditExperiments.DEFAULT, 0L);
                if (jCoerceAtLeast == 0) {
                    this.f8504J.run();
                    return;
                } else {
                    TimonTransmit.android_view_View_postDelayed(splashParallaxStyleView, this.f8504J, jCoerceAtLeast);
                    return;
                }
            }
            this.f8504J.run();
        }
    }
}
