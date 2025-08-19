package com.ss.android.ugc.aweme.playable.feed.module;

import X.AbstractC1544250qBA;
import X.AbstractC21558819Ip;
import X.AbstractC21559819Iz;
import X.C1007470cDO;
import X.C1542540q8P;
import X.C1545690qDU;
import X.C1553180qPZ;
import X.C1553190qPa;
import X.C1553200qPb;
import X.C1556760qVL;
import X.C1558480qY7;
import X.C1558490qY8;
import X.C1558500qY9;
import X.C1654020t2D;
import X.C1804620wx7;
import X.C19I4;
import X.C19I8;
import X.C19IA;
import X.C19IZ;
import X.C19JL;
import X.C19JO;
import X.C19JY;
import X.C21401018iL;
import X.C21407418jN;
import X.C21408718ja;
import X.C21411418k1;
import X.C21419218lH;
import X.C21558619In;
import X.C21558719Io;
import X.C21558919Iq;
import X.C835860Wjt;
import X.C930390aD4;
import X.C951690alQ;
import X.InterfaceC21406918jI;
import X.InterfaceC21407118jK;
import X.InterfaceC21407218jL;
import X.InterfaceC21538919Ay;
import X.InterfaceC21559619Ix;
import Y.ACListenerS68S0101000_44;
import Y.AObjectS181S0100000_44;
import android.content.Context;
import android.content.res.Resources;
import android.media.MediaPlayer;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AlphaAnimation;
import android.view.animation.AnimationSet;
import android.view.animation.ScaleAnimation;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelProvider;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.ies.android.rifle.Rifle;
import com.bytedance.ies.android.rifle.container.ContainerViewStrategy;
import com.bytedance.ies.android.rifle.initializer.depend.business.BaseUriLoadDelegate;
import com.bytedance.ies.android.rifle.initializer.depend.business.IBridgeMethodProvider;
import com.bytedance.ies.android.rifle.initializer.depend.business.IRifleUrlInterceptor;
import com.bytedance.ies.android.rifle.initializer.depend.business.IStatefulBridgeMethodProvider;
import com.bytedance.ies.android.rifle.initializer.depend.business.OnContainerCloseCallback;
import com.bytedance.ies.android.rifle.initializer.depend.business.kit.BaseLynxClientDelegate;
import com.bytedance.ies.android.rifle.initializer.depend.global.IResourceLoadStrategy;
import com.bytedance.ies.android.rifle.loader.BuiltPackageBundleType;
import com.bytedance.ies.android.rifle.loader.IRifleContainerHandler;
import com.bytedance.ies.android.rifle.loader.IRifleContainerViewHandler;
import com.bytedance.ies.android.rifle.loader.RifleLoaderBuilder;
import com.bytedance.ies.android.rifle.resourceloaderx.GeckoXResourceLoadStrategy;
import com.bytedance.ies.bullet.core.container.IBulletContainer;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.kit.web.SSWebView;
import com.bytedance.ies.bullet.kit.web.export.BulletWebViewClient;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod;
import com.bytedance.ies.bullet.service.base.lynx.ILynxKitService;
import com.bytedance.ies.bullet.service.base.lynx.ILynxKitViewService;
import com.bytedance.ies.bullet.service.base.lynx.LynxError;
import com.bytedance.ies.bullet.service.base.web.IWebKitViewService;
import com.bytedance.ies.bullet.service.base.web.IWebResourceRequest;
import com.bytedance.ies.dmt.ui.dialog.DmtDialog;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.openadsdk.playable.PlayablePlugin;
import com.bytedance.services.apm.api.EnsureManager;
import com.lynx.canvas.KryptonVideoPlayerService;
import com.lynx.tasm.LynxView;
import com.lynx.tasm.behavior.ui.krypton.LynxKryptonHelper;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.hybrid.api.AdHybridServiceProvider;
import com.ss.android.ugc.aweme.ad.hybrid.api.IAdHybridService;
import com.ss.android.ugc.aweme.ad.preload.AdLandPagePreloadServiceImpl;
import com.ss.android.ugc.aweme.ad.preload.IAdLandPagePreloadService;
import com.ss.android.ugc.aweme.commercialize.log.AdLogService;
import com.ss.android.ugc.aweme.commercialize.log.IAdLogService;
import com.ss.android.ugc.aweme.commercialize.service.AdPreviewServiceImpl;
import com.ss.android.ugc.aweme.commercialize.service.ISendTrackService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.PkgInfos;
import com.ss.android.ugc.aweme.feed.model.playable.FeedPlayableModel;
import com.ss.android.ugc.aweme.feed.model.playable.LightTask;
import com.ss.android.ugc.aweme.feed.model.playable.MaskModel;
import com.ss.android.ugc.aweme.feed.model.playable.PlayableLoadingModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.live.alphaplayer.model.DataSource;
import com.ss.android.ugc.aweme.playable.feed.PlayableRenderStage;
import com.ss.android.ugc.aweme.playable.feed.module.FeedPlayablePresenter;
import com.ss.android.ugc.aweme.playable.feed.view.LogView;
import com.ss.android.ugc.aweme.playable.feed.view.PlayableLoadingMaskView;
import com.ss.android.ugc.aweme.target.adapt.TargetSdkAdaptKt;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS155S0110000_44;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.ALambdaS875S0100000_44;
import kotlin.jvm.internal.ALambdaS928S0100000_44;
import kotlin.jvm.internal.ALambdaS948S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public final class FeedPlayablePresenter extends QPresenter {
    public final Lazy A;
    public final Lazy B;
    public final Lazy C;
    public final Lazy D;
    public final Lazy E;
    public final Lazy F;
    public final Lazy G;
    public final Lazy H;
    public final Function1<AbstractC21558819Ip, Unit> H0;
    public final Lazy I;

    /* renamed from: J, reason: collision with root package name */
    public final Lazy f11587J;
    public LogView K;
    public long L;
    public final AObjectS181S0100000_44 L0;
    public long M;
    public int N;

    /* renamed from: O, reason: collision with root package name */
    public int f11588O;
    public CoroutineScope P;
    public final AObjectS181S0100000_44 P0;
    public C21558719Io Q;
    public C21411418k1 R;
    public final C1558480qY7 S;
    public final C1558490qY8 T;
    public final C1553200qPb U;
    public final C1545690qDU V;
    public final AObjectS181S0100000_44 V0;
    public final C1558500qY9 W;

    /* renamed from: X, reason: collision with root package name */
    public final FeedPlayablePresenter$uriLoadDelegate$1 f11589X;

    /* renamed from: Y, reason: collision with root package name */
    public final C1553190qPa f11590Y;
    public final C1553180qPZ Z;
    public C21558619In a;
    public C1654020t2D b;
    public final AObjectS181S0100000_44 b1;
    public C21401018iL c;
    public boolean d;
    public boolean e;
    public boolean f;
    public int g;
    public final AObjectS181S0100000_44 g1;
    public boolean h;
    public boolean i;
    public boolean j;
    public boolean k;
    public int l;
    public JSONObject n;
    public C19IZ o;
    public long p;
    public Integer p1;
    public long q;
    public long r;

    /* renamed from: t, reason: collision with root package name */
    public IRifleContainerViewHandler f11592t;
    public C19JY u;
    public final AObjectS181S0100000_44 u1;
    public C1556760qVL v;
    public final C21558919Iq v1;
    public C21408718ja w;
    public InterfaceC21407218jL x;
    public final Lazy z;

    /* renamed from: m, reason: collision with root package name */
    public String f11591m = "";
    public AbstractC21559819Iz s = C19JL.LIZ;
    public String y = "";

    public static boolean W(FragmentActivity fragmentActivity, String str) {
        if (HeliosOptimize.shouldSkip(102609, fragmentActivity)) {
            return fragmentActivity.shouldShowRequestPermissionRationale(str);
        }
        Object[] objArr = {str};
        if (HeliosOptimize.shouldSkip(102609, fragmentActivity, objArr)) {
            return fragmentActivity.shouldShowRequestPermissionRationale(str);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)Z");
        extraInfo.proxyCallerToken = "auto_cert_".concat(String.valueOf(-336026988));
        extraInfo.setHashTokenValue(-336026988);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(102609, "androidx/fragment/app/FragmentActivity", "shouldShowRequestPermissionRationale", fragmentActivity, objArr, "boolean", extraInfo);
        return resultPreInvoke.isIntercept() ? ((Boolean) resultPreInvoke.getReturnValue()).booleanValue() : fragmentActivity.shouldShowRequestPermissionRationale(str);
    }

    public final ViewGroup X() {
        Object value = this.A.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ViewGroup) value;
    }

    public final ViewGroup Y() {
        Object value = this.F.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ViewGroup) value;
    }

    public final ViewGroup Z() {
        Object value = this.C.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ViewGroup) value;
    }

    public final ViewGroup a0() {
        Object value = this.z.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ViewGroup) value;
    }

    public final ViewGroup b0() {
        Object value = this.E.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ViewGroup) value;
    }

    public final ViewGroup c0() {
        Object value = this.B.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ViewGroup) value;
    }

    public final ViewGroup d0() {
        Object value = this.H.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ViewGroup) value;
    }

    public final void m0() {
        CoroutineScope coroutineScope = this.P;
        if (coroutineScope == null) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new FeedPlayablePresenter$loadPlayable$1(this, null), 3, null);
    }

    public final void i0() {
        AwemeRawAd awemeRawAd;
        FeedPlayableModel feedPlayable;
        PlayableLoadingModel loading;
        CoroutineScope coroutineScope;
        C21558619In c21558619In = this.a;
        if (c21558619In == null || (awemeRawAd = c21558619In.e) == null || (feedPlayable = awemeRawAd.getFeedPlayable()) == null || (loading = feedPlayable.getLoading()) == null || (coroutineScope = this.P) == null) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new FeedPlayablePresenter$initLoadingMaskView$1(this, loading, null), 3, null);
    }

    public final void o0() {
        InterfaceC21407218jL interfaceC21407218jL = this.x;
        if (interfaceC21407218jL != null) {
            interfaceC21407218jL.LIZJ(d0());
        }
        InterfaceC21407218jL interfaceC21407218jL2 = this.x;
        if (interfaceC21407218jL2 != null) {
            interfaceC21407218jL2.release();
        }
        this.x = null;
        C21408718ja c21408718ja = this.w;
        if (c21408718ja != null) {
            C21407418jN c21407418jN = c21408718ja.LJ;
            if (c21407418jN != null) {
                c21407418jN.release();
            }
            c21408718ja.LJ = null;
        }
        this.w = null;
    }

    public final void p0() {
        this.d = false;
        this.e = false;
        this.f = false;
        this.g = 0;
        this.h = false;
        this.i = false;
        this.l = 0;
        this.f11591m = "";
        this.n = null;
        this.o = null;
        this.p = 0L;
        this.q = 0L;
        this.r = 0L;
        this.s = C19JL.LIZ;
        this.M = 0L;
        this.L = 0L;
        this.N = 0;
        this.f11588O = 0;
    }

    public final void q0() {
        Function2<? super String, ? super JSONObject, Unit> function2;
        AwemeRawAd awemeRawAd;
        C21558619In c21558619In = this.a;
        if (c21558619In != null && (awemeRawAd = c21558619In.e) != null) {
            ISendTrackService.LIZ.getClass();
            C930390aD4.LIZ().LIZ("play", awemeRawAd.getPlayTrackUrlList(), awemeRawAd.getCreativeId(), awemeRawAd.getLogExtra());
        }
        C21558619In c21558619In2 = this.a;
        if (c21558619In2 != null && (function2 = c21558619In2.l) != null) {
            function2.invoke("play", C19I4.LIZ(c21558619In2.d));
        }
    }

    public final boolean e0() {
        String str;
        String str2;
        String value;
        String str3;
        String value2;
        QLiveData<String> qLiveData;
        QLiveData<String> qLiveData2;
        C21558619In c21558619In = this.a;
        String str4 = null;
        if (c21558619In != null) {
            str = c21558619In.c;
        } else {
            str = null;
        }
        if (str == null) {
            return false;
        }
        if (c21558619In != null) {
            str2 = c21558619In.c;
        } else {
            str2 = null;
        }
        if (Intrinsics.areEqual(str2, "0")) {
            return false;
        }
        C1654020t2D c1654020t2D = this.b;
        if (c1654020t2D != null && (qLiveData2 = c1654020t2D.a) != null) {
            value = qLiveData2.getValue();
        } else {
            value = null;
        }
        C21558619In c21558619In2 = this.a;
        if (c21558619In2 != null) {
            str3 = c21558619In2.c;
        } else {
            str3 = null;
        }
        if (!Intrinsics.areEqual(value, str3)) {
            C1654020t2D c1654020t2D2 = this.b;
            if (c1654020t2D2 != null && (qLiveData = c1654020t2D2.a) != null) {
                value2 = qLiveData.getValue();
            } else {
                value2 = null;
            }
            C21558619In c21558619In3 = this.a;
            if (c21558619In3 != null) {
                str4 = c21558619In3.b;
            }
            if (!Intrinsics.areEqual(value2, str4)) {
                return false;
            }
        }
        return true;
    }

    public final void k0() {
        Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("playable_log_switch", 0);
        Intrinsics.checkNotNullExpressionValue(kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo, "getRepo(...)");
        if (!kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.getBoolean("switch_status", false)) {
            return;
        }
        Context context = getView().getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        this.K = new LogView(context);
        Object value = this.f11587J.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        ((ViewGroup) value).addView(this.K);
        Object value2 = this.f11587J.getValue();
        Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
        ((View) value2).setVisibility(0);
        LogView logView = this.K;
        if (logView != null) {
            logView.setHasReachedThreshold(false);
        }
    }

    /* JADX WARN: Type inference failed for: r0v23, types: [X.0qY7] */
    /* JADX WARN: Type inference failed for: r0v24, types: [X.0qY8] */
    /* JADX WARN: Type inference failed for: r0v25, types: [X.0qPb] */
    /* JADX WARN: Type inference failed for: r0v26, types: [X.0qDU] */
    /* JADX WARN: Type inference failed for: r0v27, types: [X.0qY9] */
    /* JADX WARN: Type inference failed for: r0v28, types: [com.ss.android.ugc.aweme.playable.feed.module.FeedPlayablePresenter$uriLoadDelegate$1] */
    /* JADX WARN: Type inference failed for: r0v29, types: [X.0qPa] */
    /* JADX WARN: Type inference failed for: r0v30, types: [X.0qPZ] */
    /* JADX WARN: Type inference failed for: r0v38, types: [X.19Iq] */
    public FeedPlayablePresenter() {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.z = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS851S0100000_20(this, 572));
        this.A = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS851S0100000_20(this, 566));
        this.B = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS851S0100000_20(this, 574));
        this.C = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS851S0100000_20(this, 569));
        this.D = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS851S0100000_20(this, 565));
        this.E = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS851S0100000_20(this, 573));
        this.F = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS851S0100000_20(this, 567));
        this.G = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS851S0100000_20(this, 571));
        this.H = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS851S0100000_20(this, 575));
        this.I = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS851S0100000_20(this, 570));
        this.f11587J = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS851S0100000_20(this, 568));
        this.S = new IBridgeMethodProvider() { // from class: X.0qY7
            @Override // com.bytedance.ies.android.rifle.initializer.depend.business.IBridgeMethodProvider
            public final List<IBridgeMethod> createBridges(ContextProviderFactory providerFactory) {
                PlayablePlugin playablePlugin;
                Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
                ArrayList arrayList = new ArrayList();
                C19JY c19jy = this.LIZ.u;
                if (c19jy != null && (playablePlugin = c19jy.LIZJ) != null) {
                    arrayList.add(new C1515460pQj(playablePlugin));
                }
                return C835860Wjt.LIZ(providerFactory, arrayList);
            }
        };
        this.T = new IStatefulBridgeMethodProvider() { // from class: X.0qY8
            @Override // com.bytedance.ies.android.rifle.initializer.depend.business.IStatefulBridgeMethodProvider, com.bytedance.ies.android.rifle.initializer.depend.business.IBridgeMethodProvider
            public final List<IBridgeMethod> createBridges(ContextProviderFactory providerFactory) {
                PlayablePlugin playablePlugin;
                Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
                ArrayList arrayList = new ArrayList();
                C19JY c19jy = this.LIZ.u;
                if (c19jy != null && (playablePlugin = c19jy.LIZJ) != null) {
                    arrayList.add(new C1515460pQj(playablePlugin));
                }
                return C835860Wjt.LIZ(providerFactory, arrayList);
            }
        };
        this.U = new IRifleUrlInterceptor() { // from class: X.0qPb
            @Override // com.bytedance.ies.android.rifle.initializer.depend.business.IRifleUrlInterceptor
            public final WebResourceResponse intercept(String url) {
                AwemeRawAd awemeRawAd;
                String channelName;
                C1531620pqn c1531620pqnLJFF;
                WebResourceResponse webResourceResponseIntercept;
                PlayablePlugin playablePlugin;
                PlayablePlugin playablePlugin2;
                Intrinsics.checkNotNullParameter(url, "url");
                try {
                    C21558619In c21558619In = this.LIZ.a;
                    if (c21558619In == null || (awemeRawAd = c21558619In.e) == null || (channelName = awemeRawAd.getChannelName()) == null) {
                        return null;
                    }
                    InterfaceC1545710qDW interfaceC1545710qDWLIZIZ = C1033090csi.LIZ.LIZIZ();
                    if (interfaceC1545710qDWLIZIZ != null) {
                        c1531620pqnLJFF = interfaceC1545710qDWLIZIZ.LJFF(channelName);
                    } else {
                        c1531620pqnLJFF = null;
                    }
                    if (c1531620pqnLJFF == null) {
                        webResourceResponseIntercept = null;
                    } else {
                        webResourceResponseIntercept = c1531620pqnLJFF.intercept(url);
                    }
                    C19JY c19jy = this.LIZ.u;
                    if (c19jy != null && (playablePlugin2 = c19jy.LIZJ) != null) {
                        playablePlugin2.reportResRequest(url);
                    }
                    FeedPlayablePresenter feedPlayablePresenter = this.LIZ;
                    feedPlayablePresenter.N++;
                    if (webResourceResponseIntercept != null) {
                        C19JY c19jy2 = feedPlayablePresenter.u;
                        if (c19jy2 != null && (playablePlugin = c19jy2.LIZJ) != null) {
                            playablePlugin.reportResRequestHitLocal(url);
                        }
                        this.LIZ.f11588O++;
                    }
                    return webResourceResponseIntercept;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pla5.f.mod.FeedPlayablePresenter$urlInterceptor$1", "int", "java/lang/Exception", ProfileManager.VERSION);
                    EnsureManager.ensureNotReachHere("Gecko resources match error");
                    return null;
                }
            }
        };
        this.V = new AbstractC1544250qBA() { // from class: X.0qDU
            @Override // X.AbstractC1544250qBA, com.bytedance.ies.android.rifle.initializer.depend.business.IResourceLoadDepend
            public final String getOfflineRootDir() {
                return "offlineX";
            }

            @Override // com.bytedance.ies.android.rifle.initializer.depend.business.IResourceLoadDepend
            public final IResourceLoadStrategy getResourceLoadStrategy() {
                return new GeckoXResourceLoadStrategy();
            }

            @Override // X.AbstractC1544250qBA, com.bytedance.ies.android.rifle.initializer.depend.business.IResourceLoadDepend
            public final String getGeckoAccessKey() {
                String strLJIILJJIL;
                String strLJIILJJIL2;
                if (this.LIZIZ.j) {
                    IAdLandPagePreloadService iAdLandPagePreloadServiceLJIILL = AdLandPagePreloadServiceImpl.LJIILL();
                    if (iAdLandPagePreloadServiceLJIILL != null && (strLJIILJJIL2 = iAdLandPagePreloadServiceLJIILL.LJIILJJIL("playable")) != null) {
                        return strLJIILJJIL2;
                    }
                } else {
                    IAdLandPagePreloadService iAdLandPagePreloadServiceLJIILL2 = AdLandPagePreloadServiceImpl.LJIILL();
                    if (iAdLandPagePreloadServiceLJIILL2 != null && (strLJIILJJIL = iAdLandPagePreloadServiceLJIILL2.LJIILJJIL("feed")) != null) {
                        return strLJIILJJIL;
                    }
                }
                return "";
            }
        };
        this.W = new ContainerViewStrategy() { // from class: X.0qY9
            @Override // com.bytedance.ies.android.rifle.container.ContainerViewStrategy
            public final boolean needAutoReleaseWhenDetached() {
                return false;
            }

            @Override // com.bytedance.ies.android.rifle.container.ContainerViewStrategy
            public final ViewGroup getContainerView() {
                return this.LIZ.a0();
            }

            @Override // com.bytedance.ies.android.rifle.container.ContainerViewStrategy
            public final ViewGroup.LayoutParams getLayoutParams() {
                return new ViewGroup.LayoutParams(-1, -1);
            }
        };
        this.f11589X = new BaseUriLoadDelegate() { // from class: com.ss.android.ugc.aweme.playable.feed.module.FeedPlayablePresenter$uriLoadDelegate$1
            @Override // com.bytedance.ies.android.rifle.initializer.depend.business.BaseUriLoadDelegate, com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
            public final void onLoadFail(Uri uri, Throwable e) throws JSONException, Resources.NotFoundException {
                Intrinsics.checkNotNullParameter(uri, "uri");
                Intrinsics.checkNotNullParameter(e, "e");
                FeedPlayablePresenter feedPlayablePresenter = this.a;
                int i = feedPlayablePresenter.l;
                feedPlayablePresenter.s = new AbstractC21559819Iz() { // from class: X.19JM
                };
                C19JY c19jy = feedPlayablePresenter.u;
                if (c19jy != null) {
                    c19jy.LIZ();
                    c19jy.LIZJ.setRetryCount(i + 1);
                }
                LogView logView = this.a.K;
                if (logView != null) {
                    logView.LIZ("LoadFail");
                }
                this.a.i = false;
                boolean z = C19IA.LIZ;
                PlayableRenderStage playableRenderStage = PlayableRenderStage.HTML_LOAD_ERROR;
                Intrinsics.checkNotNullParameter(playableRenderStage, "<set-?>");
                C19IA.LJJ = playableRenderStage;
            }

            @Override // com.bytedance.ies.android.rifle.initializer.depend.business.BaseUriLoadDelegate, com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
            public final void onLoadStart(Uri uri, IBulletContainer iBulletContainer) throws Resources.NotFoundException {
                PlayablePlugin playablePlugin;
                Intrinsics.checkNotNullParameter(uri, "uri");
                FeedPlayablePresenter feedPlayablePresenter = this.a;
                if (feedPlayablePresenter.i) {
                    return;
                }
                feedPlayablePresenter.i = true;
                feedPlayablePresenter.s = new AbstractC21559819Iz() { // from class: X.19JN
                };
                C19JY c19jy = feedPlayablePresenter.u;
                if (c19jy != null && (playablePlugin = c19jy.LIZJ) != null) {
                    playablePlugin.reportUrlLoadStart(uri.toString());
                }
                this.a.M = System.currentTimeMillis();
                LogView logView = this.a.K;
                if (logView != null) {
                    logView.LIZ("LoadStart");
                }
                boolean z = C19IA.LIZ;
                C19IA.LJJI = System.currentTimeMillis();
                PlayableRenderStage playableRenderStage = PlayableRenderStage.HTML_LOAD_START;
                Intrinsics.checkNotNullParameter(playableRenderStage, "<set-?>");
                C19IA.LJJ = playableRenderStage;
            }

            @Override // com.bytedance.ies.android.rifle.initializer.depend.business.BaseUriLoadDelegate, com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
            public final void onLoadUriSuccess(Uri uri, IKitViewService iKitViewService) throws JSONException, Resources.NotFoundException {
                PlayablePlugin playablePlugin;
                Intrinsics.checkNotNullParameter(uri, "uri");
                C19JY c19jy = this.a.u;
                if (c19jy != null) {
                    c19jy.LIZ();
                }
                C19JY c19jy2 = this.a.u;
                if (c19jy2 != null && (playablePlugin = c19jy2.LIZJ) != null) {
                    playablePlugin.reportUrlLoadFinish(uri.toString());
                }
                FeedPlayablePresenter feedPlayablePresenter = this.a;
                long jCurrentTimeMillis = System.currentTimeMillis();
                FeedPlayablePresenter feedPlayablePresenter2 = this.a;
                feedPlayablePresenter.M = jCurrentTimeMillis - feedPlayablePresenter2.M;
                feedPlayablePresenter2.L = System.currentTimeMillis();
                LogView logView = this.a.K;
                if (logView != null) {
                    logView.LIZ("LoadUriSuccess");
                }
                this.a.i = false;
                boolean z = C19IA.LIZ;
                PlayableRenderStage playableRenderStage = PlayableRenderStage.HTML_LOAD_FINISH;
                Intrinsics.checkNotNullParameter(playableRenderStage, "<set-?>");
                C19IA.LJJ = playableRenderStage;
                C19IA.LJJIFFI = System.currentTimeMillis();
            }

            @Override // com.bytedance.ies.android.rifle.initializer.depend.business.BaseUriLoadDelegate, com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
            public final void onKitViewCreate(Uri uri, IKitViewService iKitViewService) {
                SSWebView sSWebView;
                LynxView lynxView;
                AwemeRawAd awemeRawAd;
                FeedPlayableModel feedPlayable;
                View viewRealView;
                WebView webView;
                Intrinsics.checkNotNullParameter(uri, "uri");
                super.onKitViewCreate(uri, iKitViewService);
                C19JY c19jy = this.a.u;
                Map<String, String> videoModelMap = null;
                if (c19jy != null) {
                    c19jy.LIZLLL = iKitViewService;
                    if (iKitViewService instanceof IWebKitViewService) {
                        View viewRealView2 = iKitViewService.realView();
                        if ((viewRealView2 instanceof SSWebView) && (webView = (WebView) viewRealView2) != null) {
                            c19jy.LIZJ.setWebView(webView);
                        }
                    } else if ((iKitViewService instanceof ILynxKitService) && (viewRealView = iKitViewService.realView()) != null) {
                        c19jy.LIZJ.setLynxView(viewRealView);
                    }
                }
                if (iKitViewService instanceof ILynxKitViewService) {
                    View viewRealView3 = iKitViewService.realView();
                    if ((viewRealView3 instanceof LynxView) && (lynxView = (LynxView) viewRealView3) != null) {
                        FeedPlayablePresenter feedPlayablePresenter = this.a;
                        LynxKryptonHelper lynxKryptonHelperLIZ = C1804620wx7.LIZ(lynxView);
                        if (lynxKryptonHelperLIZ != null) {
                            Context context = lynxView.getContext();
                            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                            C21558619In c21558619In = feedPlayablePresenter.a;
                            if (c21558619In != null && (awemeRawAd = c21558619In.e) != null && (feedPlayable = awemeRawAd.getFeedPlayable()) != null) {
                                videoModelMap = feedPlayable.getVideoModelMap();
                            }
                            lynxKryptonHelperLIZ.registerService(KryptonVideoPlayerService.class, new C21419218lH(context, videoModelMap, feedPlayablePresenter.v1));
                        }
                    }
                }
                if (iKitViewService instanceof IWebKitViewService) {
                    View viewRealView4 = iKitViewService.realView();
                    if ((viewRealView4 instanceof SSWebView) && (sSWebView = (SSWebView) viewRealView4) != null) {
                        FeedPlayablePresenter feedPlayablePresenter2 = this.a;
                        Context context2 = feedPlayablePresenter2.getView().getContext();
                        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                        C1556760qVL c1556760qVL = new C1556760qVL(sSWebView, context2, feedPlayablePresenter2.a, feedPlayablePresenter2.P, new ALambdaS948S0100000_11(feedPlayablePresenter2, 492), new ALambdaS875S0100000_44(feedPlayablePresenter2, 444));
                        sSWebView.setWebViewEventDelegate(c1556760qVL);
                        feedPlayablePresenter2.v = c1556760qVL;
                        sSWebView.setHapticFeedbackEnabled(false);
                    }
                }
            }
        };
        this.f11590Y = new BulletWebViewClient() { // from class: X.0qPa
            @Override // com.bytedance.ies.bullet.service.base.web.WebViewClientDelegate
            public final void onReceivedHttpError(WebView webView, IWebResourceRequest iWebResourceRequest, WebResourceResponse webResourceResponse) {
                PlayablePlugin playablePlugin;
                boolean zIsForMainFrame;
                String string;
                int statusCode;
                Uri currentUri;
                C19JY c19jy = this.b.u;
                if (c19jy != null && (playablePlugin = c19jy.LIZJ) != null) {
                    if (iWebResourceRequest != null) {
                        zIsForMainFrame = iWebResourceRequest.isForMainFrame();
                    } else {
                        zIsForMainFrame = false;
                    }
                    IWebKitViewService iWebKitViewService = this.a;
                    if (iWebKitViewService == null || (currentUri = iWebKitViewService.getCurrentUri()) == null || (string = currentUri.toString()) == null) {
                        string = "";
                    }
                    if (webResourceResponse != null) {
                        statusCode = webResourceResponse.getStatusCode();
                    } else {
                        statusCode = -1;
                    }
                    playablePlugin.onWebReceivedHttpError(zIsForMainFrame, string, statusCode);
                }
            }

            @Override // android.webkit.WebViewClient
            public final void onReceivedError(WebView webView, int i, String str, String str2) {
                PlayablePlugin playablePlugin;
                C19JY c19jy = this.b.u;
                if (c19jy != null && (playablePlugin = c19jy.LIZJ) != null) {
                    playablePlugin.onWebReceivedError(i, str, str2);
                }
            }
        };
        this.Z = new BaseLynxClientDelegate() { // from class: X.0qPZ
            @Override // com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate.Base, com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate
            public final void onReceivedError(IKitViewService iKitViewService, LynxError lynxError) {
                C19JY c19jy;
                PlayablePlugin playablePlugin;
                if (lynxError != null && (c19jy = this.a.u) != null && (playablePlugin = c19jy.LIZJ) != null) {
                    playablePlugin.onLynxReceivedError(lynxError.getCode(), lynxError.getMsg(), lynxError.getTemplateLoadFrom());
                }
            }
        };
        this.H0 = new ALambdaS928S0100000_44(this, 170);
        this.L0 = new AObjectS181S0100000_44(this, 217);
        this.P0 = new AObjectS181S0100000_44(this, 218);
        this.V0 = new AObjectS181S0100000_44(this, 220);
        this.b1 = new AObjectS181S0100000_44(this, 219);
        this.g1 = new AObjectS181S0100000_44(this, 216);
        this.u1 = new AObjectS181S0100000_44(this, 215);
        this.v1 = new InterfaceC21538919Ay() { // from class: X.19Iq
            @Override // X.InterfaceC21538919Ay
            public final void sendEvent(String eventName, Map map) {
                AwemeRawAd awemeRawAd;
                Intrinsics.checkNotNullParameter(eventName, "eventName");
                IAdLogService iAdLogServiceLJI = AdLogService.LJI();
                C21558619In c21558619In = this.LIZ.a;
                if (c21558619In != null) {
                    awemeRawAd = c21558619In.e;
                } else {
                    awemeRawAd = null;
                }
                C19818112Zc c19818112ZcLJ = iAdLogServiceLJI.LJ("draw_ad", awemeRawAd, eventName, null);
                c19818112ZcLJ.LIZLLL("lynx_resource", "refer");
                c19818112ZcLJ.LIZ(map);
                c19818112ZcLJ.LJIIIZ();
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() throws JSONException {
        Object objCreateFailure;
        PlayablePlugin playablePlugin;
        CoroutineScope coroutineScope = this.P;
        if (coroutineScope != null) {
            CoroutineScopeKt.cancel$default(coroutineScope, null, 1, null);
        }
        this.a = null;
        C1654020t2D c1654020t2D = this.b;
        if (c1654020t2D != null) {
            c1654020t2D.f.setValue(Boolean.FALSE);
            c1654020t2D.a.setValue("0");
            c1654020t2D.a.removeObserver(this.L0);
            c1654020t2D.b.removeObserver(this.P0);
            c1654020t2D.c.removeObserver(this.V0);
            c1654020t2D.d.removeObserver(this.g1);
            c1654020t2D.e.removeObserver(this.u1);
        }
        C21401018iL c21401018iL = this.c;
        if (c21401018iL != null) {
            c21401018iL.c.removeObserver(this.b1);
        }
        this.b = null;
        IRifleContainerViewHandler iRifleContainerViewHandler = this.f11592t;
        if (iRifleContainerViewHandler != null) {
            iRifleContainerViewHandler.release();
        }
        this.f11592t = null;
        C19JY c19jy = this.u;
        if (c19jy != null && (playablePlugin = c19jy.LIZJ) != null) {
            playablePlugin.onDestroy();
        }
        this.u = null;
        C1556760qVL c1556760qVL = this.v;
        if (c1556760qVL != null) {
            Job job = c1556760qVL.LJIIJ;
            if (job != null) {
                Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
            }
            c1556760qVL.LJIIJ = null;
        }
        C19IZ c19iz = this.o;
        if (c19iz != null) {
            c19iz.LIZ();
        }
        C835860Wjt.LIZLLL(getView());
        p0();
        C19IA.LIZJ = 0L;
        C19IA.LIZLLL = "";
        C19IA.LJ = 0;
        C19IA.LJFF = 0L;
        C19IA.LJI = "";
        C19IA.LJIIJJI = 0;
        C19IA.LJIIL = 0;
        C19IA.LJIILIIL = "";
        C19IA.LJIILJJIL = "";
        C19IA.LJIILL = "";
        C19IA.LJIILLIIL = 0;
        C19IA.LJIIZILJ = 0;
        C19IA.LIZ = false;
        C19IA.LJIIJ = 0L;
        C19IA.LJIJ = false;
        C19IA.LJIJI = 0L;
        C19IA.LJIJJ = 0L;
        C19IA.LJIJJLI = "";
        C19IA.LJIL = "";
        C19IA.LJJ = PlayableRenderStage.EMPTY;
        C19IA.LJJI = 0L;
        C19IA.LJJIFFI = 0L;
        C19IA.LJJII = 0L;
        C19IA.LJJIII = "";
        C19IA.LJJIIJ = null;
        C19IA.LJJIIJZLJL = null;
        C19IA.LJIIIZ = null;
        C19IA.LJIIIIZZ = null;
        C19IA.LJII = null;
        C19IA.LJJIIZ = 0;
        C19IA.LJJIIZI = 0;
        C19IA.LJJIJ = "";
        C21411418k1 c21411418k1 = this.R;
        if (c21411418k1 != null) {
            try {
                MediaPlayer mediaPlayer = c21411418k1.LIZIZ;
                if (mediaPlayer != null) {
                    mediaPlayer.release();
                }
                c21411418k1.LIZIZ = null;
                objCreateFailure = Unit.INSTANCE;
                kotlin.Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pla5.f.ut.fee90", "rel", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                kotlin.Result.m1866constructorimpl(objCreateFailure);
            }
            kotlin.Result.m1869exceptionOrNullimpl(objCreateFailure);
        }
        Object value = this.G.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        ((View) value).setVisibility(8);
        AdPreviewServiceImpl.LIZJ().LIZ(a0());
        o0();
        C21558719Io c21558719Io = this.Q;
        if (c21558719Io != null) {
            IRifleContainerViewHandler iRifleContainerViewHandler2 = c21558719Io.LJFF;
            if (iRifleContainerViewHandler2 != null) {
                iRifleContainerViewHandler2.release();
            }
            c21558719Io.LJFF = null;
            EventCenter.unregisterJsEventSubscriber("playable_show_share_panel", c21558719Io.LJII);
            EventCenter.unregisterJsEventSubscriber("playable_ugc_send_event", c21558719Io.LJIIIIZZ);
            EventCenter.unregisterJsEventSubscriber("playable_ugc_replay", c21558719Io.LJIIIZ);
            c21558719Io.LIZLLL = false;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v1, types: [X.0cDO] */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r11v4, types: [com.ss.android.ugc.aweme.feed.model.AwemeRawAd] */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v2, types: [com.ss.android.ugc.aweme.feed.model.AwemeRawAd] */
    /* JADX WARN: Type inference failed for: r13v3, types: [com.ss.android.ugc.aweme.feed.model.AwemeRawAd] */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v4, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r7v5 */
    public final void s0() throws JSONException {
        C1654020t2D c1654020t2D;
        QLiveData<Boolean> qLiveData;
        long watchedDuration;
        JSONObject jSONObjectLIZJ;
        ?? r13;
        C21558619In c21558619In;
        AwemeRawAd awemeRawAd;
        FeedPlayableModel feedPlayable;
        LightTask lightTask;
        String popupUrl;
        String taskId;
        C1542540q8P c1542540q8P;
        IRifleContainerViewHandler iRifleContainerViewHandler;
        boolean z;
        boolean z2;
        String title;
        FeedPlayableModel feedPlayable2;
        MaskModel maskModel;
        FeedPlayableModel feedPlayable3;
        Integer prerender;
        AwemeRawAd awemeRawAd2;
        InterfaceC21559619Ix interfaceC21559619Ix;
        InterfaceC21559619Ix interfaceC21559619Ix2;
        QLiveData<Boolean> qLiveData2;
        AwemeRawAd awemeRawAd3;
        CoroutineScope coroutineScope;
        PlayablePlugin playablePlugin;
        AwemeRawAd awemeRawAd4;
        FeedPlayableModel feedPlayable4;
        PlayableLoadingMaskView playableLoadingMaskView;
        AwemeRawAd awemeRawAd5;
        PkgInfos pkgInfos;
        CoroutineScope coroutineScope2;
        if (!this.d && (c1654020t2D = this.b) != null && (qLiveData = c1654020t2D.d) != null && Intrinsics.areEqual(qLiveData.getValue(), Boolean.TRUE)) {
            if (this.f && !this.h && !this.e) {
                return;
            }
            if ((!e0() && !this.e) || !Intrinsics.areEqual(this.s, C19JO.LIZ)) {
                return;
            }
            C21411418k1 c21411418k1 = this.R;
            if (c21411418k1 != null) {
                c21411418k1.LIZ();
            }
            if (this.j) {
                C835860Wjt.LJ(0, a0());
            } else {
                a0().setVisibility(0);
            }
            ViewGroup viewGroupA0 = a0();
            AnimationSet animationSet = new AnimationSet(true);
            AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
            alphaAnimation.setDuration(300L);
            ScaleAnimation scaleAnimation = new ScaleAnimation(1.1f, 1.0f, 1.1f, 1.0f, 1, 0.5f, 1, 0.5f);
            scaleAnimation.setDuration(1000L);
            animationSet.addAnimation(alphaAnimation);
            animationSet.addAnimation(scaleAnimation);
            viewGroupA0.startAnimation(animationSet);
            Object value = this.D.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            ((View) value).setVisibility(0);
            r0(300L);
            C21558619In c21558619In2 = this.a;
            if (c21558619In2 != null && (awemeRawAd5 = c21558619In2.e) != null && (pkgInfos = awemeRawAd5.getPkgInfos()) != null && (coroutineScope2 = this.P) != null) {
                BuildersKt__Builders_commonKt.launch$default(coroutineScope2, null, null, new FeedPlayablePresenter$showPlayableComplianceView$1(300L, this, pkgInfos, null), 3, null);
            }
            C21558619In c21558619In3 = this.a;
            JSONObject jSONObject = null;
            jSONObject = null;
            jSONObject = null;
            jSONObject = null;
            if (c21558619In3 != null && (awemeRawAd4 = c21558619In3.e) != null && (feedPlayable4 = awemeRawAd4.getFeedPlayable()) != null && feedPlayable4.getLoading() != null && Y().getVisibility() == 0 && Y().getChildCount() > 0) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(Y(), 0);
                if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof PlayableLoadingMaskView) && (playableLoadingMaskView = (PlayableLoadingMaskView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt) != null) {
                    playableLoadingMaskView.V1(this.P);
                }
            }
            if (this.f) {
                C19JY c19jy = this.u;
                if (c19jy != null && (playablePlugin = c19jy.LIZJ) != null) {
                    playablePlugin.changeReplyCount(this.g + 1);
                }
                this.g = 0;
                this.f = false;
                C21558619In c21558619In4 = this.a;
                if (c21558619In4 != null && (awemeRawAd3 = c21558619In4.e) != null && (coroutineScope = this.P) != null) {
                    jSONObject = null;
                    BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new FeedPlayablePresenter$showPlayableTransformBarView$1(this, awemeRawAd3, null), 3, null);
                }
            }
            C1654020t2D c1654020t2D2 = this.b;
            if (c1654020t2D2 != null && (qLiveData2 = c1654020t2D2.f) != null) {
                qLiveData2.setValue(Boolean.TRUE);
            }
            this.d = true;
            this.h = false;
            C21558619In c21558619In5 = this.a;
            if (c21558619In5 != null && (interfaceC21559619Ix2 = c21558619In5.g) != null) {
                interfaceC21559619Ix2.LJIIIZ();
            }
            C19JY c19jy2 = this.u;
            if (c19jy2 != null) {
                c19jy2.LIZJ(0, true);
            }
            C21558619In c21558619In6 = this.a;
            if (c21558619In6 != null && (interfaceC21559619Ix = c21558619In6.g) != null) {
                watchedDuration = interfaceC21559619Ix.getWatchedDuration();
            } else {
                watchedDuration = 0;
            }
            C19I4 c19i4 = C19I4.LIZ;
            try {
                jSONObjectLIZJ = C19IA.LIZJ("playable_inner_video_end");
                jSONObjectLIZJ.put("play_duration", watchedDuration);
                jSONObjectLIZJ.put("loading_video_replay_count", C19IA.LJIIZILJ);
                String strValueOf = String.valueOf(C19IA.LIZJ);
                String str = C19IA.LIZLLL;
                c19i4.getClass();
                C19I4.LIZLLL("embeded_ad", "playable_track", strValueOf, str, "playable", jSONObjectLIZJ);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pla5.f.ut.fee15", "senfepla3vigone", "java/lang/Exception", ProfileManager.VERSION);
                jSONObjectLIZJ = jSONObject;
            }
            JSONObject jSONObjectLJIIIZ = C19I4.LIZ.LJIIIZ(0, watchedDuration);
            LogView logView = this.K;
            if (logView != null) {
                C21558619In c21558619In7 = this.a;
                if (c21558619In7 != null) {
                    awemeRawAd2 = c21558619In7.e;
                } else {
                    awemeRawAd2 = jSONObject;
                }
                logView.LIZIZ(awemeRawAd2, this.N, this.f11588O, this.L, this.M, watchedDuration);
            }
            C21558619In c21558619In8 = this.a;
            if (c21558619In8 != null) {
                r13 = c21558619In8.e;
            } else {
                r13 = jSONObject;
            }
            int i = this.N;
            int i2 = this.f11588O;
            long j = this.L;
            long j2 = this.M;
            Object channelName = jSONObject;
            if (c21558619In8 != null) {
                AwemeRawAd awemeRawAd6 = c21558619In8.e;
                channelName = jSONObject;
                if (awemeRawAd6 != null) {
                    channelName = awemeRawAd6.getChannelName();
                }
            }
            String str2 = C19IA.LJIILJJIL;
            if (LogView.f11593m) {
                ?? c1007470cDO = new C1007470cDO();
                if (r13 != null && (feedPlayable3 = r13.getFeedPlayable()) != null && (prerender = feedPlayable3.getPrerender()) != null && prerender.intValue() == 1) {
                    z = true;
                } else {
                    z = false;
                }
                c1007470cDO.LIZJ(Boolean.valueOf(z), "is_prerender");
                if (r13 != null && r13.getPreloadWeb() == 4) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                c1007470cDO.LIZJ(Boolean.valueOf(z2), "is_preload");
                c1007470cDO.LIZ(i, "preload_request_time");
                c1007470cDO.LIZ(i2, "preload_hit_time");
                c1007470cDO.LIZIZ(j, "playable_load_time");
                c1007470cDO.LIZIZ(j2, "url_load_time");
                c1007470cDO.LIZIZ(watchedDuration, "video_play_duration_time");
                String str3 = "";
                if (r13 == null || (feedPlayable2 = r13.getFeedPlayable()) == null || (maskModel = feedPlayable2.getMaskModel()) == null || (title = maskModel.getTitle()) == null) {
                    title = "";
                }
                c1007470cDO.LJFF("app_name", title);
                ?? r7 = channelName;
                if (channelName == null) {
                    r7 = "";
                }
                c1007470cDO.LJFF("playable_channel_name", r7);
                if (str2 != null) {
                    str3 = str2;
                }
                c1007470cDO.LJFF("playable_full_url", str3);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("playable_performance_log", c1007470cDO.LIZ, "com.ss.android.ugc.aweme.playable.feed.view.LogView", "com.ss.android.ugc.aweme.playable.feed.view.LogView$Companion", "mobPerformanceEvent", "(Lcom/ss/android/ugc/aweme/feed/model/AwemeRawAd;IIJJJLjava/lang/String;Ljava/lang/String;)V", "0");
                LogView.f11593m = false;
            }
            final C21558719Io c21558719Io = this.Q;
            if (c21558719Io != null && c21558719Io.LJFF == null && (c21558619In = c21558719Io.LIZIZ) != null && (awemeRawAd = c21558619In.e) != null && (feedPlayable = awemeRawAd.getFeedPlayable()) != null && (lightTask = feedPlayable.getLightTask()) != null && (popupUrl = lightTask.getPopupUrl()) != null && popupUrl.length() != 0 && (taskId = lightTask.getTaskId()) != null && taskId.length() != 0) {
                String popupUrl2 = lightTask.getPopupUrl();
                String taskId2 = lightTask.getTaskId();
                c21558719Io.LJ = String.valueOf(System.currentTimeMillis());
                String string = Uri.parse(popupUrl2).buildUpon().appendQueryParameter("task_id", taskId2).appendQueryParameter("playable_event_id", c21558719Io.LJ).build().toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                RifleLoaderBuilder rifleLoaderBuilderWith = Rifle.Companion.with(string, new ContainerViewStrategy() { // from class: X.19Iw
                    @Override // com.bytedance.ies.android.rifle.container.ContainerViewStrategy
                    public final boolean needAutoReleaseWhenDetached() {
                        return false;
                    }

                    @Override // com.bytedance.ies.android.rifle.container.ContainerViewStrategy
                    public final ViewGroup getContainerView() {
                        return c21558719Io.LIZJ;
                    }

                    @Override // com.bytedance.ies.android.rifle.container.ContainerViewStrategy
                    public final ViewGroup.LayoutParams getLayoutParams() {
                        return new ViewGroup.LayoutParams(-1, -1);
                    }
                });
                rifleLoaderBuilderWith.dependBuiltPackageBundle(BuiltPackageBundleType.AD);
                IAdHybridService iAdHybridServiceLIZ = AdHybridServiceProvider.LIZ();
                if (iAdHybridServiceLIZ != null && iAdHybridServiceLIZ.getDepend() != null) {
                    c1542540q8P = new C1542540q8P();
                } else {
                    c1542540q8P = null;
                }
                rifleLoaderBuilderWith.resourceLoaderDepend(c1542540q8P);
                rifleLoaderBuilderWith.uriLoadDelegate(new BaseUriLoadDelegate() { // from class: X.19Iu
                    @Override // com.bytedance.ies.android.rifle.initializer.depend.business.BaseUriLoadDelegate, com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
                    public final void onLoadFail(Uri uri, Throwable e2) {
                        Intrinsics.checkNotNullParameter(uri, "uri");
                        Intrinsics.checkNotNullParameter(e2, "e");
                        c21558719Io.LJI = false;
                    }

                    @Override // com.bytedance.ies.android.rifle.initializer.depend.business.BaseUriLoadDelegate, com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
                    public final void onLoadStart(Uri uri, IBulletContainer iBulletContainer) {
                        Intrinsics.checkNotNullParameter(uri, "uri");
                        c21558719Io.LJI = false;
                    }

                    @Override // com.bytedance.ies.android.rifle.initializer.depend.business.BaseUriLoadDelegate, com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
                    public final void onLoadUriSuccess(Uri uri, IKitViewService iKitViewService) {
                        Intrinsics.checkNotNullParameter(uri, "uri");
                        c21558719Io.LJI = true;
                    }
                });
                rifleLoaderBuilderWith.LJIILL = new OnContainerCloseCallback() { // from class: X.19Iy
                    @Override // com.bytedance.ies.android.rifle.initializer.depend.business.OnContainerCloseCallback
                    public final void onClosed() {
                        c21558719Io.LIZJ.setVisibility(8);
                    }
                };
                rifleLoaderBuilderWith.LJJIJL = false;
                IRifleContainerHandler iRifleContainerHandlerLoad = rifleLoaderBuilderWith.load();
                if (iRifleContainerHandlerLoad instanceof IRifleContainerViewHandler) {
                    iRifleContainerViewHandler = (IRifleContainerViewHandler) iRifleContainerHandlerLoad;
                } else {
                    iRifleContainerViewHandler = null;
                }
                c21558719Io.LJFF = iRifleContainerViewHandler;
            }
            n0(jSONObjectLIZJ);
            n0(jSONObjectLJIIIZ);
        }
    }

    public final void n0(JSONObject jSONObject) {
        if (!this.k || jSONObject == null) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(C835860Wjt.LIZIZ(), null, null, new FeedPlayablePresenter$openTestReport$1(this, jSONObject, null), 3, null);
    }

    public final void r0(long j) {
        CoroutineScope coroutineScope = this.P;
        if (coroutineScope == null) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new FeedPlayablePresenter$showPlayableSlideUpView$1(j, this, null), 3, null);
    }

    public final void V(int i) {
        Context context;
        Fragment fragment;
        int i2 = R.string.__res_0x7f116750;
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    i2 = R.string.__res_0x7f116751;
                }
            } else {
                i2 = R.string.__res_0x7f11674f;
            }
        }
        C21558619In c21558619In = this.a;
        if (c21558619In != null && (fragment = c21558619In.a) != null) {
            context = fragment.getContext();
        } else {
            context = null;
        }
        Intrinsics.checkNotNull(context);
        DmtDialog.Builder builder = new DmtDialog.Builder(context);
        builder.setMessage(i2);
        builder.setCancelable(false);
        builder.setNegativeButton(R.string.__res_0x7f11674e, new ACListenerS68S0101000_44(this, i, 0));
        builder.setPositiveButton(R.string.__res_0x7f11674d, new ACListenerS68S0101000_44(this, i, 1));
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(builder.create().showDmtDialog());
    }

    public final void f0(AwemeRawAd awemeRawAd) {
        FeedPlayableModel feedPlayable;
        Fragment fragment;
        if (awemeRawAd != null && (feedPlayable = awemeRawAd.getFeedPlayable()) != null && feedPlayable.getAlphaVideoModel() != null) {
            C21407418jN c21407418jN = null;
            if (this.w == null) {
                Context context = getView().getContext();
                C21558619In c21558619In = this.a;
                if (c21558619In != null) {
                    fragment = c21558619In.a;
                } else {
                    fragment = null;
                }
                this.w = new C21408718ja(context, fragment, d0());
            }
            if (this.x == null) {
                C21408718ja c21408718ja = this.w;
                if (c21408718ja != null) {
                    if (c21408718ja.LJ == null) {
                        c21408718ja.LIZ();
                    }
                    c21407418jN = c21408718ja.LJ;
                }
                this.x = c21407418jN;
                InterfaceC21407118jK interfaceC21407118jK = new InterfaceC21407118jK() { // from class: X.19Is
                    @Override // X.InterfaceC21407118jK
                    public final void LIZIZ(int i, int i2, DataSource.ScaleType scaleType) {
                    }

                    @Override // X.InterfaceC21407118jK
                    public final void LIZ() {
                        this.LIZ.d0().setAlpha(0.0f);
                    }

                    @Override // X.InterfaceC21407118jK
                    public final void LIZLLL() throws JSONException {
                        this.LIZ.n0(C19I4.LIZ.LJFF(1, this.LIZ.y));
                    }
                };
                InterfaceC21406918jI interfaceC21406918jI = new InterfaceC21406918jI() { // from class: X.19It
                    @Override // X.InterfaceC21406918jI
                    public final void LIZIZ(Exception exc, String str) {
                    }

                    @Override // X.InterfaceC21406918jI
                    public final /* synthetic */ void LIZJ(Map map) {
                    }

                    @Override // X.InterfaceC21406918jI
                    public final void LIZ(int i, int i2, String str, String str2, boolean z) throws JSONException {
                        if (!z) {
                            this.LIZ.n0(C19I4.LIZ.LJFF(0, this.LIZ.y));
                        }
                    }
                };
                if (c21407418jN != null) {
                    c21407418jN.e = interfaceC21407118jK;
                    c21407418jN.LIZIZ(interfaceC21406918jI);
                }
            }
            d0().setVisibility(0);
        }
    }

    public final void observeVM(Fragment fragment) {
        C1654020t2D c1654020t2D;
        C21401018iL c21401018iL;
        if (fragment == null) {
            return;
        }
        LifecycleOwner lifecycleOwner = getQContext().lifecycleOwner();
        AwemeRawAd awemeRawAd = null;
        ViewModelProvider viewModelProviderLIZ = C951690alQ.LIZ(fragment, null, true);
        if (viewModelProviderLIZ != null) {
            c1654020t2D = (C1654020t2D) viewModelProviderLIZ.get(C1654020t2D.class);
        } else {
            c1654020t2D = null;
        }
        this.b = c1654020t2D;
        ViewModelProvider viewModelProviderLIZ2 = C951690alQ.LIZ(fragment, null, true);
        if (viewModelProviderLIZ2 != null) {
            c21401018iL = (C21401018iL) viewModelProviderLIZ2.get(C21401018iL.class);
        } else {
            c21401018iL = null;
        }
        this.c = c21401018iL;
        C1654020t2D c1654020t2D2 = this.b;
        if (c1654020t2D2 != null) {
            c1654020t2D2.a.observe(lifecycleOwner, this.L0);
            c1654020t2D2.b.observe(lifecycleOwner, this.P0);
            c1654020t2D2.c.observe(lifecycleOwner, this.V0);
            c1654020t2D2.d.observe(lifecycleOwner, this.g1);
            c1654020t2D2.e.observe(lifecycleOwner, this.u1);
            c1654020t2D2.f.setValue(Boolean.FALSE);
        }
        C21401018iL c21401018iL2 = this.c;
        if (c21401018iL2 != null) {
            c21401018iL2.c.observe(lifecycleOwner, this.b1);
        }
        C21558619In c21558619In = this.a;
        if (c21558619In != null) {
            awemeRawAd = c21558619In.e;
        }
        f0(awemeRawAd);
    }

    public final void U(boolean z) {
        AwemeRawAd awemeRawAd;
        AwemeRawAd awemeRawAd2;
        CoroutineScope coroutineScope;
        C21558619In c21558619In = this.a;
        if (c21558619In != null) {
            awemeRawAd = c21558619In.e;
        } else {
            awemeRawAd = null;
        }
        if (C19I8.LIZ(awemeRawAd)) {
            C21558719Io c21558719Io = this.Q;
            if (c21558719Io != null) {
                ALambdaS155S0110000_44 aLambdaS155S0110000_44 = new ALambdaS155S0110000_44(this, z, 4);
                if (c21558719Io.LJI && c21558719Io.LIZJ.getVisibility() != 0) {
                    IRifleContainerViewHandler iRifleContainerViewHandler = c21558719Io.LJFF;
                    if (iRifleContainerViewHandler != null) {
                        iRifleContainerViewHandler.onEvent("onLightTaskPopUpShow", new JSONObject());
                    }
                    c21558719Io.LIZJ.setVisibility(0);
                    boolean z2 = C19IA.LIZ;
                    C19IA.LJFF = System.currentTimeMillis();
                    C19IA.LJIJ = true;
                    C19JY c19jy = c21558719Io.LIZ;
                    if (c19jy != null) {
                        c19jy.LIZIZ(Boolean.valueOf(z));
                    }
                    C19I4.LJIIJ("draw_ad", "othershow", "dialog", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("ugc_event", "popup_ugc")));
                    return;
                }
                if (c21558719Io.LJI) {
                    return;
                }
                C19I4.LJIIJ("draw_ad", "othershow_fail", "dialog", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("ugc_event", "popup_ugc")));
                aLambdaS155S0110000_44.invoke();
                return;
            }
            return;
        }
        C21558619In c21558619In2 = this.a;
        if (c21558619In2 == null || (awemeRawAd2 = c21558619In2.e) == null || (coroutineScope = this.P) == null) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new FeedPlayablePresenter$showPlayableMaskView$1(this, z, awemeRawAd2, null), 3, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x01d9  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x01ed  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x01f5  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x022b  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0278  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0280  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x02d9  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x02db  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x02de  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x02e1  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x02e4  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0301  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0305  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0308  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0317  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x031a  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0337  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x033d  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x0343  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0349  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x034f  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x0357  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x0359  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x035b  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x035d  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x035f  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0175  */
    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onBind(com.ss.android.ugc.aweme.kiwi.model.QModel r26) {
        /*
            Method dump skipped, instructions count: 868
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.playable.feed.module.FeedPlayablePresenter.onBind(com.ss.android.ugc.aweme.kiwi.model.QModel):void");
    }

    public final void T(int i, boolean z, boolean z2) throws JSONException {
        Fragment fragment;
        Fragment fragment2;
        FragmentActivity activity;
        Fragment fragment3;
        Fragment fragment4;
        Fragment fragment5;
        PlayablePlugin playablePlugin;
        C19JY c19jy = this.u;
        if (c19jy != null && (playablePlugin = c19jy.LIZJ) != null) {
            playablePlugin.applyPermissionCallback(i, z);
        }
        if (!z && z2) {
            FragmentActivity activity2 = null;
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        if (TargetSdkAdaptKt.needAdaptToTarget33()) {
                            C21558619In c21558619In = this.a;
                            if (c21558619In != null && (fragment5 = c21558619In.a) != null) {
                                activity2 = fragment5.getActivity();
                            }
                            Intrinsics.checkNotNull(activity2);
                            if (!W(activity2, "android.permission.READ_MEDIA_IMAGES")) {
                                V(3);
                                return;
                            }
                            return;
                        }
                        C21558619In c21558619In2 = this.a;
                        if (c21558619In2 != null && (fragment4 = c21558619In2.a) != null) {
                            activity = fragment4.getActivity();
                        } else {
                            activity = null;
                        }
                        Intrinsics.checkNotNull(activity);
                        if (W(activity, "android.permission.WRITE_EXTERNAL_STORAGE")) {
                            return;
                        }
                        C21558619In c21558619In3 = this.a;
                        if (c21558619In3 != null && (fragment3 = c21558619In3.a) != null) {
                            activity2 = fragment3.getActivity();
                        }
                        Intrinsics.checkNotNull(activity2);
                        if (W(activity2, "android.permission.READ_EXTERNAL_STORAGE")) {
                            return;
                        }
                        V(3);
                        return;
                    }
                    return;
                }
                C21558619In c21558619In4 = this.a;
                if (c21558619In4 != null && (fragment2 = c21558619In4.a) != null) {
                    activity2 = fragment2.getActivity();
                }
                Intrinsics.checkNotNull(activity2);
                if (W(activity2, "android.permission.CAMERA")) {
                    return;
                }
                V(2);
                return;
            }
            C21558619In c21558619In5 = this.a;
            if (c21558619In5 != null && (fragment = c21558619In5.a) != null) {
                activity2 = fragment.getActivity();
            }
            Intrinsics.checkNotNull(activity2);
            if (W(activity2, "android.permission.RECORD_AUDIO")) {
                return;
            }
            V(1);
        }
    }
}
