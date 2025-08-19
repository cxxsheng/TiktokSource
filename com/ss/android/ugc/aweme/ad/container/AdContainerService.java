package com.ss.android.ugc.aweme.ad.container;

import X.AbstractC1548420qHt;
import X.AbstractC1550400qL5;
import X.AbstractC1553150qPW;
import X.AbstractC1554220qRF;
import X.AnonymousClass0151;
import X.C0W86;
import X.C0W87;
import X.C0W88;
import X.C1034100cuL;
import X.C1220670hlG;
import X.C1508580pFd;
import X.C1513680pNr;
import X.C1521150pZu;
import X.C1526730piu;
import X.C1543440q9r;
import X.C1544550qBe;
import X.C1545480qD9;
import X.C1545650qDQ;
import X.C1545680qDT;
import X.C1548050qHI;
import X.C1550280qKt;
import X.C1550290qKu;
import X.C1550300qKv;
import X.C1550360qL1;
import X.C1550530qLI;
import X.C1550650qLU;
import X.C1550810qLk;
import X.C1552850qP2;
import X.C1553090qPQ;
import X.C1553870qQg;
import X.C1553930qQm;
import X.C1553940qQn;
import X.C1553970qQq;
import X.C1553980qQr;
import X.C1554000qQt;
import X.C1554120qR5;
import X.C1554190qRC;
import X.C1554200qRD;
import X.C1554210qRE;
import X.C1554280qRL;
import X.C1554450qRc;
import X.C1554460qRd;
import X.C1554480qRf;
import X.C1557780qWz;
import X.C1567360qmR;
import X.C1569610qq4;
import X.C18YM;
import X.C193I;
import X.C21400218iD;
import X.C21426618mT;
import X.InterfaceC1521170pZw;
import X.InterfaceC1543840qAV;
import X.InterfaceC1543890qAa;
import X.InterfaceC1544340qBJ;
import X.InterfaceC1544350qBK;
import X.InterfaceC1553080qPP;
import X.InterfaceC1553840qQd;
import X.InterfaceC1569490qps;
import X.InterfaceC21490418wl;
import X.ViewOnTouchListenerC1550940qLx;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.WebView;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.android.base.runtime.depend.IHostContextDepend;
import com.bytedance.ies.android.rifle.Rifle;
import com.bytedance.ies.android.rifle.container.ContainerActivityStrategy;
import com.bytedance.ies.android.rifle.container.ContainerViewStrategy;
import com.bytedance.ies.android.rifle.initializer.depend.business.BaseLynxInnerViewScrollListener;
import com.bytedance.ies.android.rifle.initializer.depend.business.BaseUriLoadDelegate;
import com.bytedance.ies.android.rifle.initializer.depend.business.IBridgeMethodProvider;
import com.bytedance.ies.android.rifle.initializer.depend.business.ILoadingViewSetter;
import com.bytedance.ies.android.rifle.initializer.depend.business.IWebScrollListener;
import com.bytedance.ies.android.rifle.initializer.depend.business.OnContainerCloseCallback;
import com.bytedance.ies.android.rifle.initializer.depend.business.kit.BaseLynxClientDelegate;
import com.bytedance.ies.android.rifle.loader.IRifleContainerHandler;
import com.bytedance.ies.android.rifle.loader.IRiflePreRenderHandler;
import com.bytedance.ies.android.rifle.loader.RifleLoaderBuilder;
import com.bytedance.ies.bullet.core.IBulletLifeCycle;
import com.bytedance.ies.bullet.core.IBulletLoadLifeCycle;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.kit.lynx.api.ThreadStrategyForRendering;
import com.bytedance.ies.bullet.kit.web.export.BulletWebChromeClient;
import com.bytedance.ies.bullet.kit.web.export.BulletWebViewClient;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.service.base.lynx.LynxError;
import com.bytedance.ies.bullet.service.schema.model.BDXPageModel;
import com.bytedance.ies.bullet.ui.common.BaseBulletActivityDelegate;
import com.bytedance.ies.ugc.aweme.commercialize.splash.service.SplashAdServices;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.protocol.auth.AuthPriority;
import com.bytedance.sdk.xbridge.cn.protocol.auth.Authenticator;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.newmedia.data.AppBaseUtils;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.ISifAdSdkService;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.SifAdSdkServiceImpl;
import com.ss.android.ugc.aweme.ad.container.api.AdContainerServiceProvider;
import com.ss.android.ugc.aweme.ad.container.api.IAdContainerService;
import com.ss.android.ugc.aweme.ad.container.api.LandPageInterceptorService;
import com.ss.android.ugc.aweme.ad.container.bottomsheet.SearchXScreenLandPageDialogFragment;
import com.ss.android.ugc.aweme.ad.container.bottomsheet.XScreenLandPageDialogFragment;
import com.ss.android.ugc.aweme.ad.container.container.AdContainerDialogFragment;
import com.ss.android.ugc.aweme.ad.hybrid.api.AdHybridServiceProvider;
import com.ss.android.ugc.aweme.ad.hybrid.api.IAdHybridService;
import com.ss.android.ugc.aweme.ad.preload.AdLandPagePreloadServiceImpl;
import com.ss.android.ugc.aweme.ad.preload.IAdLandPagePreloadService;
import com.ss.android.ugc.aweme.app.SharePrefCache;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.bullet.impl.BulletService;
import com.ss.android.ugc.aweme.bullet.impl.OpenPlatformOfgJsbService;
import com.ss.android.ugc.aweme.commercialize.feed.preload.PreloadData;
import com.ss.android.ugc.aweme.commercialize.log.AdLogService;
import com.ss.android.ugc.aweme.commercialize.log.IAdLogService;
import com.ss.android.ugc.aweme.commercialize.model.NativeSiteConfig;
import com.ss.android.ugc.aweme.commercialize.utils.FeedAdLynxOptScene;
import com.ss.android.ugc.aweme.commercialize.utils.adrouter.AdRouterHandlerDepend;
import com.ss.android.ugc.aweme.commercialize.utils.router.web.LandPageInterceptorServiceImpl;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.qrcode.data.HandleSuccessEvent;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.utils.StatusBarUtil;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS389S0000000_31;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class AdContainerService implements IAdContainerService {
    public static final /* synthetic */ KProperty<Object>[] LIZJ;
    public static volatile AdContainerService LIZLLL;
    public final C1554210qRE LIZ = new AbstractC1554220qRF<InterfaceC1553080qPP>() { // from class: X.0qRE
    };
    public final LandPageInterceptorService LIZIZ = LandPageInterceptorServiceImpl.LJFF();

    public static AdContainerService LJJ() {
        if (LIZLLL == null) {
            synchronized (AdContainerService.class) {
                if (LIZLLL == null) {
                    LIZLLL = new AdContainerService();
                }
            }
        }
        return LIZLLL;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0pZu] */
    @Override // com.ss.android.ugc.aweme.ad.container.api.IAdContainerService
    public final C1521150pZu LJIIJJI() {
        return new InterfaceC1521170pZw() { // from class: X.0pZu
            @Override // X.InterfaceC1521170pZw
            public final Map<Authenticator, AuthPriority> LIZ(ContextProviderFactory contextProvider) {
                Intrinsics.checkNotNullParameter(contextProvider, "contextProvider");
                return MapsKt__MapsKt.mutableMapOf(new Pair(OpenPlatformOfgJsbService.createIOpenPlatformOfgJsbServicebyMonsterPlugin(false).provideXbridgeAuthenticator(contextProvider), AuthPriority.HIGH));
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.ad.container.api.IAdContainerService
    public final C1569610qq4 LJIJ() {
        return new C1569610qq4();
    }

    @Override // com.ss.android.ugc.aweme.ad.container.api.IAdContainerService
    public final InterfaceC1553080qPP getDepend() {
        return getValue(this, LIZJ[0]);
    }

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(AdContainerService.class, "depend", "getDepend()Lcom/ss/android/ugc/aweme/ad/container/api/IAdContainerDepend;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl);
        LIZJ = new KProperty[]{mutablePropertyReference1Impl};
    }

    public static IAdContainerService LJIL() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IAdContainerService.class, false);
        if (serviceFromMap != null) {
            return (IAdContainerService) serviceFromMap;
        }
        return LJJ();
    }

    @Override // com.ss.android.ugc.aweme.ad.container.api.IAdContainerService
    public final String LJIIJ(String str) {
        return AbstractC1548420qHt.LIZ(0, str);
    }

    @Override // com.ss.android.ugc.aweme.ad.container.api.IAdContainerService
    public final boolean LIZIZ(String adUrl) {
        Intrinsics.checkNotNullParameter(adUrl, "adUrl");
        boolean zLJFF = C21400218iD.LJFF().LJFF(Uri.parse(adUrl));
        EventBusWrapper.post(new HandleSuccessEvent(1, 0, null, 6, null));
        return zLJFF;
    }

    @Override // com.ss.android.ugc.aweme.ad.container.api.IAdContainerService
    public final InterfaceC1569490qps LIZJ(String str) {
        if (C1550530qLI.LIZ(str)) {
            return new C1550300qKv();
        }
        return new C1550290qKu();
    }

    @Override // com.ss.android.ugc.aweme.ad.container.api.IAdContainerService
    public final boolean LJIIL(C1554280qRL model) {
        Intrinsics.checkNotNullParameter(model, "model");
        return LJII(model.LIZ, model.LIZIZ, model.LIZJ, model.LIZLLL, model.LJ, model.LJFF, model.LJI, false);
    }

    @Override // com.ss.android.ugc.aweme.ad.container.api.IAdContainerService
    public final View LJFF(AbstractC1550400qL5 model) {
        C1567360qmR c1567360qmR;
        Intrinsics.checkNotNullParameter(model, "model");
        if (model instanceof C1553090qPQ) {
            return new C1557780qWz(model.LIZ);
        }
        if ((model instanceof C1554190qRC) && (c1567360qmR = ((C1554190qRC) model).LJIIJ) != null) {
            AFLambdaS389S0000000_31 block = AFLambdaS389S0000000_31.get$arr$(51);
            Intrinsics.checkNotNullParameter(block, "block");
            RifleLoaderBuilder rifleLoaderBuilder = c1567360qmR.LIZJ.getRifleLoaderBuilder();
            if (rifleLoaderBuilder != null) {
                block.invoke(rifleLoaderBuilder);
            }
            return c1567360qmR.LIZJ;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x044d  */
    /* JADX WARN: Removed duplicated region for block: B:184:? A[RETURN, SYNTHETIC] */
    @Override // com.ss.android.ugc.aweme.ad.container.api.IAdContainerService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJIILIIL(X.C1554280qRL r30) {
        /*
            Method dump skipped, instructions count: 1170
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.ad.container.AdContainerService.LJIILIIL(X.0qRL):boolean");
    }

    @Override // com.ss.android.ugc.aweme.ad.container.api.IAdContainerService
    public final IRifleContainerHandler LJIJJLI(AbstractC1550400qL5 model) {
        UrlModel clickTrackUrlList;
        List<String> urlList;
        C1553870qQg c1553870qQgLIZIZ;
        FragmentActivity fragmentActivity;
        FragmentManager supportFragmentManager;
        List arrayList;
        C1513680pNr c1513680pNr;
        C1548050qHI c1548050qHI;
        InterfaceC1544350qBK interfaceC1544350qBK;
        AbstractC1553150qPW abstractC1553150qPW;
        InterfaceC1544340qBJ interfaceC1544340qBJ;
        C1545650qDQ depend;
        BulletWebViewClient bulletWebViewClientLIZIZ;
        IRifleContainerHandler iRifleContainerHandlerShow;
        Intrinsics.checkNotNullParameter(model, "model");
        C21426618mT.LIZJ("构建落地页参数");
        Bundle bundle = null;
        InterfaceC1543840qAV interfaceC1543840qAV = null;
        bundle = null;
        if (model instanceof C1550360qL1) {
            C1550360qL1 c1550360qL1 = (C1550360qL1) model;
            final Bundle bundle2 = c1550360qL1.LIZJ;
            if (bundle2 == null) {
                bundle2 = new Bundle();
            }
            final C1550360qL1 c1550360qL1LIZ = C1550280qKt.LIZ(c1550360qL1);
            String strLIZ = C1554450qRc.LIZ(c1550360qL1LIZ.LIZ, bundle2, c1550360qL1LIZ.LJ);
            if (strLIZ == null && (strLIZ = c1550360qL1LIZ.LIZIZ) == null) {
                return null;
            }
            if (!c1550360qL1.LJIIJ && !SifAdSdkServiceImpl.LJIIJJI().LJFF()) {
                IAdHybridService iAdHybridServiceLIZ = AdHybridServiceProvider.LIZ();
                if (iAdHybridServiceLIZ != null) {
                    iAdHybridServiceLIZ.LJII();
                    IRiflePreRenderHandler iRiflePreRenderHandlerLIZ = C1545480qD9.LIZ.LIZ(strLIZ);
                    if (iRiflePreRenderHandlerLIZ != null && (iRifleContainerHandlerShow = iRiflePreRenderHandlerLIZ.show()) != null) {
                        return iRifleContainerHandlerShow;
                    }
                }
                FeedAdLynxOptScene feedAdLynxOptScene = FeedAdLynxOptScene.AD_RIFLE_LAND_PAGE;
                C1552850qP2 c1552850qP2 = new C1552850qP2(strLIZ, bundle2, feedAdLynxOptScene);
                c1552850qP2.LIZLLL();
                Bundle bundleLIZIZ = c1552850qP2.LIZIZ();
                RifleLoaderBuilder rifleLoaderBuilderWith = Rifle.Companion.with(strLIZ, new ContainerActivityStrategy() { // from class: X.0qL6
                    @Override // com.bytedance.ies.android.rifle.container.ILoadContainerStrategy
                    public final Context getContext() {
                        return c1550360qL1LIZ.LIZ;
                    }

                    @Override // com.bytedance.ies.android.rifle.container.ContainerActivityStrategy
                    public final Bundle getActivityLaunchBundle() {
                        Bundle bundle3 = bundle2;
                        if (bundle3 != null) {
                            return bundle3.getBundle("activity_turnarounds_bundle");
                        }
                        return null;
                    }

                    @Override // com.bytedance.ies.android.rifle.container.ContainerActivityStrategy
                    public final BaseBulletActivityDelegate getActivityDelegate() {
                        final C1550360qL1 c1550360qL12 = c1550360qL1LIZ;
                        return new C1549770qK4(CollectionsKt__CollectionsKt.mutableListOf(c1550360qL12.LJIIJJI, new BaseBulletActivityDelegate() { // from class: X.0qLC
                            @Override // com.bytedance.ies.bullet.ui.common.BaseBulletActivityDelegate, com.bytedance.ies.bullet.core.container.IBulletActivityDelegate
                            public final void onDestroy(Activity activity) {
                                C1545590qDK c1545590qDK;
                                Intrinsics.checkNotNullParameter(activity, "activity");
                                ContextProviderFactory contextProviderFactory = c1550360qL12.LJFF;
                                if (contextProviderFactory != null && (c1545590qDK = (C1545590qDK) contextProviderFactory.provideInstance(C1545590qDK.class)) != null) {
                                    c1545590qDK.LIZ("on_hide");
                                }
                            }
                        }));
                    }
                });
                rifleLoaderBuilderWith.bridgeMethodProvider(c1550360qL1LIZ.LJI);
                ContextProviderFactory contextProviderFactory = c1550360qL1LIZ.LJFF;
                if (contextProviderFactory == null) {
                    rifleLoaderBuilderWith.getClass();
                } else {
                    rifleLoaderBuilderWith.LJ = contextProviderFactory;
                }
                rifleLoaderBuilderWith.resourceLoaderDepend(new C1545680qDT());
                rifleLoaderBuilderWith.LJJIJLIJ = c1550360qL1LIZ.LJII;
                rifleLoaderBuilderWith.params(bundleLIZIZ);
                rifleLoaderBuilderWith.LJJIIJZLJL = c1550360qL1LIZ.LIZLLL;
                rifleLoaderBuilderWith.lynxGlobalPropsMap(c1550360qL1LIZ.LJIJI);
                OnContainerCloseCallback onContainerCloseCallback = c1550360qL1LIZ.LJIIL;
                if (onContainerCloseCallback != null) {
                    rifleLoaderBuilderWith.LJIILL = onContainerCloseCallback;
                }
                BaseUriLoadDelegate baseUriLoadDelegate = c1550360qL1LIZ.LJIILIIL;
                if (baseUriLoadDelegate != null) {
                    rifleLoaderBuilderWith.uriLoadDelegate(baseUriLoadDelegate);
                }
                C0W87 c0w87 = c1550360qL1LIZ.LJIILJJIL;
                if (c0w87 != null) {
                    rifleLoaderBuilderWith.LJFF = c0w87;
                }
                IBulletLoadLifeCycle iBulletLoadLifeCycle = c1550360qL1LIZ.LJIILL;
                if (iBulletLoadLifeCycle != null) {
                    rifleLoaderBuilderWith.LJIIIIZZ = iBulletLoadLifeCycle;
                }
                BaseLynxClientDelegate baseLynxClientDelegate = c1550360qL1LIZ.LJIIIZ;
                if (baseLynxClientDelegate != null) {
                    rifleLoaderBuilderWith.lynxClientDelegate(baseLynxClientDelegate);
                }
                BaseLynxInnerViewScrollListener baseLynxInnerViewScrollListener = c1550360qL1LIZ.LJIILLIIL;
                if (baseLynxInnerViewScrollListener != null) {
                    rifleLoaderBuilderWith.LJJIFFI = baseLynxInnerViewScrollListener;
                }
                IWebScrollListener iWebScrollListener = c1550360qL1LIZ.LJIIZILJ;
                if (iWebScrollListener != null) {
                    rifleLoaderBuilderWith.LJIILLIIL = iWebScrollListener;
                }
                BulletWebChromeClient bulletWebChromeClient = c1550360qL1LIZ.LJIJ;
                if (bulletWebChromeClient != null) {
                    rifleLoaderBuilderWith.LJI = bulletWebChromeClient;
                }
                rifleLoaderBuilderWith.loadingViewSetter(new ILoadingViewSetter() { // from class: X.0qQp
                    public AnonymousClass0496 LIZ;

                    @Override // com.bytedance.ies.android.rifle.initializer.depend.business.ILoadingViewSetter
                    public final int getGravity() {
                        return 48;
                    }

                    @Override // com.bytedance.ies.android.rifle.initializer.depend.business.ILoadingViewSetter
                    public final void onLoadStart() {
                        ILoadingViewSetter.DefaultImpls.onLoadStart(this);
                    }

                    @Override // com.bytedance.ies.android.rifle.initializer.depend.business.ILoadingViewSetter
                    public final int[] getMargin() {
                        return ILoadingViewSetter.DefaultImpls.getMargin(this);
                    }

                    @Override // com.bytedance.ies.android.rifle.initializer.depend.business.ILoadingViewSetter
                    public final FrameLayout.LayoutParams getLayoutParams() {
                        Context applicationContext;
                        IHostContextDepend iHostContextDepend = C1544500qBZ.LIZLLL;
                        if (iHostContextDepend != null) {
                            applicationContext = iHostContextDepend.getApplicationContext();
                        } else {
                            applicationContext = null;
                        }
                        return new FrameLayout.LayoutParams(-1, (int) UIUtils.dip2Px(applicationContext, 2.0f));
                    }

                    @Override // com.bytedance.ies.android.rifle.initializer.depend.business.ILoadingViewSetter
                    public final View getLoadingView(Context context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        AnonymousClass0496 anonymousClass0496 = new AnonymousClass0496(context);
                        anonymousClass0496.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(anonymousClass0496.getResources(), R.color.__res_0x7f0616e6));
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(anonymousClass0496, new FrameLayout.LayoutParams(-1, (int) UIUtils.dip2Px(context, 2.0f)));
                        this.LIZ = anonymousClass0496;
                        Intrinsics.checkNotNull(anonymousClass0496, "null cannot be cast to non-null type com.ss.android.ugc.aweme.ad.container.view.AdProgressBarView");
                        return anonymousClass0496;
                    }

                    @Override // com.bytedance.ies.android.rifle.initializer.depend.business.ILoadingViewSetter
                    public final void onWebProgressUpdate(WebView webView, int i) {
                        if (i == 100) {
                            AnonymousClass0496 anonymousClass0496 = this.LIZ;
                            if ((anonymousClass0496 instanceof View) && anonymousClass0496 != null) {
                                anonymousClass0496.setVisibility(8);
                                return;
                            }
                            return;
                        }
                        AnonymousClass0496 anonymousClass04962 = this.LIZ;
                        if ((anonymousClass04962 instanceof View) && anonymousClass04962 != null) {
                            anonymousClass04962.setVisibility(0);
                        }
                        AnonymousClass0496 anonymousClass04963 = this.LIZ;
                        if (anonymousClass04963 == null) {
                            return;
                        }
                        anonymousClass04963.setProgress(i);
                    }
                });
                rifleLoaderBuilderWith.LJJIJIIJIL = new C1220670hlG();
                rifleLoaderBuilderWith.LJJIZ = C1550810qLk.LIZ(strLIZ, feedAdLynxOptScene);
                IAdHybridService iAdHybridServiceLIZ2 = AdHybridServiceProvider.LIZ();
                if (iAdHybridServiceLIZ2 == null) {
                    return null;
                }
                iAdHybridServiceLIZ2.LJI(rifleLoaderBuilderWith);
                return rifleLoaderBuilderWith.load();
            }
            ISifAdSdkService iSifAdSdkServiceLJIIJJI = SifAdSdkServiceImpl.LJIIJJI();
            C0W87 c0w872 = c1550360qL1LIZ.LJIILJJIL;
            if (c0w872 == null || (arrayList = CollectionsKt__CollectionsKt.mutableListOf(c0w872)) == null) {
                arrayList = new ArrayList();
            }
            IAdHybridService iAdHybridServiceLIZ3 = AdHybridServiceProvider.LIZ();
            if (iAdHybridServiceLIZ3 != null && (depend = iAdHybridServiceLIZ3.getDepend()) != null && (bulletWebViewClientLIZIZ = depend.LIZIZ()) != null) {
                arrayList.add(bulletWebViewClientLIZIZ);
            }
            C1543440q9r c1543440q9r = new C1543440q9r(c1550360qL1LIZ.LIZ);
            c1543440q9r.LIZIZ = strLIZ;
            IAdHybridService iAdHybridServiceLIZ4 = AdHybridServiceProvider.LIZ();
            if (iAdHybridServiceLIZ4 != null) {
                iAdHybridServiceLIZ4.LJ(bundle2);
            } else {
                bundle2 = null;
            }
            c1543440q9r.LIZJ = bundle2;
            c1543440q9r.LJ = c1550360qL1LIZ.LJFF;
            IBridgeMethodProvider iBridgeMethodProvider = c1550360qL1LIZ.LJI;
            if (iBridgeMethodProvider == null) {
                c1513680pNr = null;
            } else {
                c1513680pNr = new C1513680pNr(iBridgeMethodProvider);
            }
            c1543440q9r.LJFF = c1513680pNr;
            c1543440q9r.LJI = "2240075df776751327a0f078f51a39e6";
            final BaseLynxClientDelegate baseLynxClientDelegate2 = c1550360qL1LIZ.LJIIIZ;
            if (baseLynxClientDelegate2 == null) {
                c1548050qHI = null;
            } else {
                c1548050qHI = new C1548050qHI() { // from class: X.0qHF
                    @Override // X.C1548050qHI, com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate.Base, com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate
                    public final void onFirstScreen(IKitViewService iKitViewService) {
                        baseLynxClientDelegate2.onFirstScreen(iKitViewService);
                    }

                    @Override // com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate.Base, com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate
                    public final void onLoadSuccess(IKitViewService iKitViewService) {
                        baseLynxClientDelegate2.onLoadSuccess(iKitViewService);
                    }

                    @Override // X.C1548050qHI, com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate.Base, com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate
                    public final void onPageUpdate(IKitViewService iKitViewService) {
                        baseLynxClientDelegate2.onPageUpdate(iKitViewService);
                    }

                    @Override // com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate.Base, com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate
                    public final void onRuntimeReady(IKitViewService iKitViewService) {
                        baseLynxClientDelegate2.onRuntimeReady(iKitViewService);
                    }

                    @Override // X.C1548050qHI, com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate.Base, com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate
                    public final void onFirstLoadPerfReady(IKitViewService iKitViewService, JSONObject jSONObject) {
                        baseLynxClientDelegate2.onFirstLoadPerfReady(iKitViewService, jSONObject);
                    }

                    @Override // X.C1548050qHI, com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate.Base, com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate
                    public final void onLoadFailed(IKitViewService iKitViewService, String str) {
                        baseLynxClientDelegate2.onLoadFailed(iKitViewService, str);
                    }

                    @Override // X.C1548050qHI, com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate.Base, com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate
                    public final void onPageStart(IKitViewService iKitViewService, String str) {
                        baseLynxClientDelegate2.onPageStart(iKitViewService, str);
                    }

                    @Override // X.C1548050qHI, com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate.Base, com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate
                    public final void onReceivedError(IKitViewService iKitViewService, String str) {
                        baseLynxClientDelegate2.onReceivedError(iKitViewService, str);
                    }

                    @Override // X.C1548050qHI, com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate.Base, com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate
                    public final void onUpdatePerfReady(IKitViewService iKitViewService, JSONObject jSONObject) {
                        baseLynxClientDelegate2.onUpdatePerfReady(iKitViewService, jSONObject);
                    }

                    @Override // com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate.Base, com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate
                    public final void onReceivedError(IKitViewService iKitViewService, LynxError lynxError) {
                        baseLynxClientDelegate2.onReceivedError(iKitViewService, lynxError);
                    }
                };
            }
            c1543440q9r.LJII = c1548050qHI;
            c1543440q9r.LJIIIIZZ = c1550360qL1LIZ.LJIIJJI;
            final OnContainerCloseCallback onContainerCloseCallback2 = c1550360qL1LIZ.LJIIL;
            if (onContainerCloseCallback2 == null) {
                interfaceC1544350qBK = null;
            } else {
                interfaceC1544350qBK = new InterfaceC1544350qBK() { // from class: X.0qAs
                    @Override // X.InterfaceC1544350qBK
                    public final void onClosed() {
                        onContainerCloseCallback2.onClosed();
                    }
                };
            }
            c1543440q9r.LJIIIZ = interfaceC1544350qBK;
            c1543440q9r.LJIIJ = c1550360qL1LIZ.LJIILIIL;
            c1543440q9r.LJIIJJI = new C0W88(new C0W86(arrayList));
            c1543440q9r.LJIIL = c1550360qL1LIZ.LJIILL;
            c1543440q9r.LJIILIIL = new C1544550qBe(new C1220670hlG());
            final BaseLynxInnerViewScrollListener baseLynxInnerViewScrollListener2 = c1550360qL1LIZ.LJIILLIIL;
            if (baseLynxInnerViewScrollListener2 == null) {
                abstractC1553150qPW = null;
            } else {
                abstractC1553150qPW = new AbstractC1553150qPW() { // from class: X.0qRA
                    @Override // X.AbstractC1553150qPW
                    public final String LIZ() {
                        return baseLynxInnerViewScrollListener2.getInnerViewName();
                    }

                    @Override // X.AbstractC1553150qPW
                    public final void LIZJ() {
                        baseLynxInnerViewScrollListener2.onScrollStart();
                    }

                    @Override // X.AbstractC1553150qPW
                    public final void LJ() {
                        baseLynxInnerViewScrollListener2.onScrollStop();
                    }

                    @Override // X.AbstractC1553150qPW
                    public final void LIZLLL(int i) {
                        baseLynxInnerViewScrollListener2.onScrollStateChanged(i);
                    }

                    @Override // X.AbstractC1553150qPW
                    public final void LIZIZ(int i, int i2, int i3, int i4, float f, float f2) {
                        baseLynxInnerViewScrollListener2.onScrollChanged(i, i2, i3, i4, f, f2);
                    }
                };
            }
            c1543440q9r.LJIILJJIL = abstractC1553150qPW;
            final IWebScrollListener iWebScrollListener2 = c1550360qL1LIZ.LJIIZILJ;
            if (iWebScrollListener2 == null) {
                interfaceC1544340qBJ = null;
            } else {
                interfaceC1544340qBJ = new InterfaceC1544340qBJ() { // from class: X.0qBO
                    @Override // X.InterfaceC1544340qBJ
                    public final void onScrollChanged(int i, int i2, int i3, int i4, int i5, int i6) {
                        iWebScrollListener2.onScrollChanged(i, i2, i3, i4, i5, i6);
                    }
                };
            }
            c1543440q9r.LJIILL = interfaceC1544340qBJ;
            final InterfaceC1543890qAa interfaceC1543890qAa = c1550360qL1LIZ.LJII;
            if (interfaceC1543890qAa != null) {
                interfaceC1543840qAV = new InterfaceC1543840qAV() { // from class: X.0qAb
                    @Override // X.InterfaceC1543840qAV
                    public final void LIZIZ(C2142708Kw titleBar, BDXPageModel params) {
                        Intrinsics.checkNotNullParameter(titleBar, "titleBar");
                        Intrinsics.checkNotNullParameter(params, "params");
                        interfaceC1543890qAa.LIZIZ();
                    }

                    @Override // X.InterfaceC1543840qAV
                    public final boolean LIZ(FrameLayout parent, BDXPageModel params) {
                        Intrinsics.checkNotNullParameter(parent, "parent");
                        Intrinsics.checkNotNullParameter(params, "params");
                        interfaceC1543890qAa.LIZ(parent, params);
                        return true;
                    }
                };
            }
            c1543440q9r.LJIIZILJ = interfaceC1543840qAV;
            Map<String, ? extends Object> map = c1550360qL1LIZ.LJIJI;
            Intrinsics.checkNotNullParameter(map, "<set-?>");
            c1543440q9r.LJIJI = map;
            C1550280qKt.LIZLLL = iSifAdSdkServiceLJIIJJI.LJIIIZ(c1543440q9r);
            return new IRifleContainerHandler() { // from class: X.0qRG
                @Override // com.bytedance.ies.android.rifle.loader.IRifleContainerHandler
                public final String getContainerId() {
                    return "";
                }

                @Override // com.bytedance.ies.android.rifle.loader.IRifleContainerHandler
                public void onEvent(String name, Object obj) {
                    Intrinsics.checkNotNullParameter(name, "name");
                }

                @Override // com.bytedance.ies.android.rifle.loader.IRifleContainerHandler
                public final void reload() {
                }
            };
        }
        if (model instanceof C1554190qRC) {
            Context context = model.LIZ;
            if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null && (supportFragmentManager = fragmentActivity.getSupportFragmentManager()) != null && !supportFragmentManager.isDestroyed()) {
                AdContainerDialogFragment adContainerDialogFragment = new AdContainerDialogFragment();
                adContainerDialogFragment.params((C1554190qRC) model);
                adContainerDialogFragment.show(supportFragmentManager, "rifle_landpage_container");
            }
            return null;
        }
        if (model instanceof C1550650qLU) {
            C1550650qLU model2 = (C1550650qLU) model;
            Intrinsics.checkNotNullParameter(model2, "model");
            Context context2 = model2.LIZ;
            Bundle bundle3 = model2.LIZJ;
            if (bundle3 == null) {
                bundle3 = new Bundle();
            }
            RifleLoaderBuilder rifleLoaderBuilder = model2.LJIIJ;
            if (rifleLoaderBuilder == null) {
                return null;
            }
            String strLIZ2 = C1554450qRc.LIZ(context2, bundle3, model2.LJ);
            FeedAdLynxOptScene feedAdLynxOptScene2 = FeedAdLynxOptScene.AD_RIFLE_LAND_PAGE;
            C1552850qP2 c1552850qP22 = new C1552850qP2(strLIZ2, bundle3, feedAdLynxOptScene2);
            c1552850qP22.LIZLLL();
            rifleLoaderBuilder.params(c1552850qP22.LIZIZ());
            if (strLIZ2 != null) {
                RifleLoaderBuilder rifleLoaderBuilderWith2 = Rifle.Companion.with(strLIZ2, rifleLoaderBuilder.LJJJI);
                rifleLoaderBuilderWith2.params(rifleLoaderBuilder.LIZ);
                IBulletLifeCycle iBulletLifeCycle = rifleLoaderBuilder.LIZLLL;
                if (!(iBulletLifeCycle instanceof BaseUriLoadDelegate)) {
                    iBulletLifeCycle = null;
                }
                rifleLoaderBuilderWith2.uriLoadDelegate(iBulletLifeCycle);
                rifleLoaderBuilderWith2.bridgeMethodProvider(rifleLoaderBuilder.LJIIJJI);
                rifleLoaderBuilderWith2.lynxClientDelegate(rifleLoaderBuilder.LJII);
                rifleLoaderBuilderWith2.LJJIIZI = rifleLoaderBuilder.LJJIIZI;
                ContextProviderFactory contextProviderFactory2 = rifleLoaderBuilder.LJ;
                if (contextProviderFactory2 != null) {
                    rifleLoaderBuilderWith2.LJ = contextProviderFactory2;
                }
                rifleLoaderBuilderWith2.resourceLoaderDepend(new C1545680qDT());
                rifleLoaderBuilderWith2.LJIILL = rifleLoaderBuilder.LJIILL;
                rifleLoaderBuilderWith2.LJIILLIIL = rifleLoaderBuilder.LJIILLIIL;
                rifleLoaderBuilderWith2.LJJIJLIJ = rifleLoaderBuilder.LJJIJLIJ;
                rifleLoaderBuilderWith2.LJFF = rifleLoaderBuilder.LJFF;
                rifleLoaderBuilderWith2.LJIIIIZZ = rifleLoaderBuilder.LJIIIIZZ;
                rifleLoaderBuilderWith2.LJJIFFI = rifleLoaderBuilder.LJJIFFI;
                rifleLoaderBuilderWith2.LJIJJLI = rifleLoaderBuilder.LJIJJLI;
                rifleLoaderBuilderWith2.LJJIIJZLJL = rifleLoaderBuilder.LJJIIJZLJL;
                Map<String, ? extends Object> linkedHashMap = rifleLoaderBuilder.LJJII;
                if (linkedHashMap == null) {
                    linkedHashMap = new LinkedHashMap<>();
                }
                rifleLoaderBuilderWith2.lynxGlobalPropsMap(linkedHashMap);
                rifleLoaderBuilderWith2.LJIL = rifleLoaderBuilder.LJIL;
                rifleLoaderBuilderWith2.LJJIZ = C1550810qLk.LIZ(strLIZ2, feedAdLynxOptScene2);
                rifleLoaderBuilder = rifleLoaderBuilderWith2;
            }
            rifleLoaderBuilder.loadingViewSetter(new ILoadingViewSetter() { // from class: X.0qQp
                public AnonymousClass0496 LIZ;

                @Override // com.bytedance.ies.android.rifle.initializer.depend.business.ILoadingViewSetter
                public final int getGravity() {
                    return 48;
                }

                @Override // com.bytedance.ies.android.rifle.initializer.depend.business.ILoadingViewSetter
                public final void onLoadStart() {
                    ILoadingViewSetter.DefaultImpls.onLoadStart(this);
                }

                @Override // com.bytedance.ies.android.rifle.initializer.depend.business.ILoadingViewSetter
                public final int[] getMargin() {
                    return ILoadingViewSetter.DefaultImpls.getMargin(this);
                }

                @Override // com.bytedance.ies.android.rifle.initializer.depend.business.ILoadingViewSetter
                public final FrameLayout.LayoutParams getLayoutParams() {
                    Context applicationContext;
                    IHostContextDepend iHostContextDepend = C1544500qBZ.LIZLLL;
                    if (iHostContextDepend != null) {
                        applicationContext = iHostContextDepend.getApplicationContext();
                    } else {
                        applicationContext = null;
                    }
                    return new FrameLayout.LayoutParams(-1, (int) UIUtils.dip2Px(applicationContext, 2.0f));
                }

                @Override // com.bytedance.ies.android.rifle.initializer.depend.business.ILoadingViewSetter
                public final View getLoadingView(Context context3) {
                    Intrinsics.checkNotNullParameter(context3, "context");
                    AnonymousClass0496 anonymousClass0496 = new AnonymousClass0496(context3);
                    anonymousClass0496.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(anonymousClass0496.getResources(), R.color.__res_0x7f0616e6));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(anonymousClass0496, new FrameLayout.LayoutParams(-1, (int) UIUtils.dip2Px(context3, 2.0f)));
                    this.LIZ = anonymousClass0496;
                    Intrinsics.checkNotNull(anonymousClass0496, "null cannot be cast to non-null type com.ss.android.ugc.aweme.ad.container.view.AdProgressBarView");
                    return anonymousClass0496;
                }

                @Override // com.bytedance.ies.android.rifle.initializer.depend.business.ILoadingViewSetter
                public final void onWebProgressUpdate(WebView webView, int i) {
                    if (i == 100) {
                        AnonymousClass0496 anonymousClass0496 = this.LIZ;
                        if ((anonymousClass0496 instanceof View) && anonymousClass0496 != null) {
                            anonymousClass0496.setVisibility(8);
                            return;
                        }
                        return;
                    }
                    AnonymousClass0496 anonymousClass04962 = this.LIZ;
                    if ((anonymousClass04962 instanceof View) && anonymousClass04962 != null) {
                        anonymousClass04962.setVisibility(0);
                    }
                    AnonymousClass0496 anonymousClass04963 = this.LIZ;
                    if (anonymousClass04963 == null) {
                        return;
                    }
                    anonymousClass04963.setProgress(i);
                }
            });
            rifleLoaderBuilder.LJJIJIIJIL = new C1220670hlG();
            IAdHybridService iAdHybridServiceLIZ5 = AdHybridServiceProvider.LIZ();
            if (iAdHybridServiceLIZ5 == null) {
                return null;
            }
            iAdHybridServiceLIZ5.LJI(rifleLoaderBuilder);
            return rifleLoaderBuilder.load();
        }
        String str = "";
        if (model instanceof C1553980qQr) {
            final C1553980qQr adParams = (C1553980qQr) model;
            Intrinsics.checkNotNullParameter(adParams, "adParams");
            if (adParams.LJIIJJI) {
                ViewGroup viewGroup = adParams.LJIIJ;
                final ViewGroup frameLayout = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.yp);
                if (frameLayout == null) {
                    frameLayout = new FrameLayout(adParams.LIZ);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, new FrameLayout.LayoutParams(-1, -1));
                    frameLayout.setId(R.id.yp);
                    SceneContextHookUtil.setViewInvokePoint(frameLayout, "com.ss.android.ugc.aweme.ad.container.container.AdFloatViewHelper.initView()");
                    viewGroup.addView(frameLayout);
                }
                frameLayout.setVisibility(0);
                Rifle.Companion companion = Rifle.Companion;
                String str2 = adParams.LIZIZ;
                if (str2 != null) {
                    str = str2;
                }
                RifleLoaderBuilder rifleLoaderBuilderWith3 = companion.with(str, new ContainerViewStrategy() { // from class: X.0qQu
                    @Override // com.bytedance.ies.android.rifle.container.ContainerViewStrategy
                    public final ViewGroup getContainerView() {
                        return frameLayout;
                    }

                    @Override // com.bytedance.ies.android.rifle.container.ContainerViewStrategy, com.bytedance.ies.android.rifle.container.ILoadContainerStrategy
                    public final Context getContext() {
                        return adParams.LIZ;
                    }

                    @Override // com.bytedance.ies.android.rifle.container.ContainerViewStrategy
                    public final ViewGroup.LayoutParams getLayoutParams() {
                        return new ViewGroup.LayoutParams(-1, -1);
                    }
                });
                String str3 = adParams.LIZIZ;
                Bundle bundle4 = adParams.LIZJ;
                FeedAdLynxOptScene feedAdLynxOptScene3 = FeedAdLynxOptScene.AD_RIFLE_LAND_PAGE;
                C1552850qP2 c1552850qP23 = new C1552850qP2(str3, bundle4, feedAdLynxOptScene3);
                c1552850qP23.LIZLLL();
                rifleLoaderBuilderWith3.params(c1552850qP23.LIZIZ());
                rifleLoaderBuilderWith3.LJI = new BulletWebChromeClient() { // from class: X.0qGj
                    @Override // android.webkit.WebChromeClient
                    public final void onProgressChanged(WebView webView, int i) {
                        super.onProgressChanged(webView, i);
                    }
                };
                rifleLoaderBuilderWith3.uriLoadDelegate(new BaseUriLoadDelegate() { // from class: X.0kaf
                    @Override // com.bytedance.ies.android.rifle.initializer.depend.business.BaseUriLoadDelegate, com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
                    public final void onLoadFail(Uri uri, Throwable e) {
                        Intrinsics.checkNotNullParameter(uri, "uri");
                        Intrinsics.checkNotNullParameter(e, "e");
                        super.onLoadFail(uri, e);
                        ViewParent parent = frameLayout.getParent();
                        Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.ViewGroup");
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) parent, frameLayout);
                    }
                });
                rifleLoaderBuilderWith3.resourceLoaderDepend(new C1545680qDT());
                rifleLoaderBuilderWith3.LJJIIJZLJL = adParams.LIZLLL;
                rifleLoaderBuilderWith3.LJJIZ = C1550810qLk.LIZ(adParams.LIZIZ, feedAdLynxOptScene3);
                Map<String, ? extends Object> map2 = adParams.LJIIL;
                if (map2 != null) {
                    rifleLoaderBuilderWith3.lynxGlobalPropsMap(map2);
                }
                IAdHybridService iAdHybridServiceLIZ6 = AdHybridServiceProvider.LIZ();
                if (iAdHybridServiceLIZ6 == null) {
                    return null;
                }
                iAdHybridServiceLIZ6.LJI(rifleLoaderBuilderWith3);
                return rifleLoaderBuilderWith3.load();
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(adParams.LJIIJ, R.id.yp);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
                return null;
            }
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
            return null;
        }
        if (model instanceof C1553970qQq) {
            final C1554200qRD c1554200qRD = new C1554200qRD();
            final C1553970qQq adParams2 = (C1553970qQq) model;
            Intrinsics.checkNotNullParameter(adParams2, "adParams");
            if (adParams2.LJIIJJI) {
                ViewGroup viewGroup2 = adParams2.LJIIJ;
                final ViewGroup frameLayout2 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id.yp);
                if (frameLayout2 == null) {
                    frameLayout2 = new FrameLayout(adParams2.LIZ);
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
                    layoutParams.gravity = 80;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout2, layoutParams);
                    frameLayout2.setId(R.id.yp);
                    SceneContextHookUtil.setViewInvokePoint(frameLayout2, "com.ss.android.ugc.aweme.ad.container.container.AdMixCardViewHelper.initView()");
                    viewGroup2.addView(frameLayout2);
                }
                frameLayout2.setVisibility(0);
                if (frameLayout2.getChildCount() == 0 || frameLayout2.getHeight() == 0) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(frameLayout2);
                    Rifle.Companion companion2 = Rifle.Companion;
                    String str4 = adParams2.LIZIZ;
                    if (str4 != null) {
                        str = str4;
                    }
                    RifleLoaderBuilder rifleLoaderBuilderWith4 = companion2.with(str, new ContainerViewStrategy() { // from class: X.0qR8
                        @Override // com.bytedance.ies.android.rifle.container.ContainerViewStrategy
                        public final boolean needAutoReleaseWhenDetached() {
                            return true;
                        }

                        @Override // com.bytedance.ies.android.rifle.container.ContainerViewStrategy
                        public final ViewGroup getContainerView() {
                            return frameLayout2;
                        }

                        @Override // com.bytedance.ies.android.rifle.container.ContainerViewStrategy
                        public final ViewGroup.LayoutParams getLayoutParams() {
                            return new ViewGroup.LayoutParams(-1, -1);
                        }
                    });
                    String str5 = adParams2.LIZIZ;
                    Aweme aweme = adParams2.LJIIL;
                    if (aweme == null) {
                        bundle = new Bundle();
                    } else {
                        IAdHybridService iAdHybridServiceLIZ7 = AdHybridServiceProvider.LIZ();
                        if (iAdHybridServiceLIZ7 != null && (c1553870qQgLIZIZ = iAdHybridServiceLIZ7.LIZIZ(aweme)) != null) {
                            c1553870qQgLIZIZ.LIZ(1);
                            bundle = c1553870qQgLIZIZ.LIZIZ();
                        }
                        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
                        if (awemeRawAdLIZIZ != null && (clickTrackUrlList = awemeRawAdLIZIZ.getClickTrackUrlList()) != null && (urlList = clickTrackUrlList.getUrlList()) != null) {
                            JSONArray jSONArray = new JSONArray();
                            Iterator<T> it = urlList.iterator();
                            while (it.hasNext()) {
                                jSONArray.put(it.next());
                            }
                            if (bundle != null) {
                                bundle.putString("track_url_list", jSONArray.toString());
                                bundle.putInt("lynx_preset_height_spec", View.MeasureSpec.makeMeasureSpec(1073741823, Integer.MIN_VALUE));
                            }
                            bundle = new Bundle();
                        } else if (bundle != null) {
                            bundle.putInt("lynx_preset_height_spec", View.MeasureSpec.makeMeasureSpec(1073741823, Integer.MIN_VALUE));
                        } else {
                            bundle = new Bundle();
                        }
                    }
                    FeedAdLynxOptScene feedAdLynxOptScene4 = FeedAdLynxOptScene.AD_RIFLE_LAND_PAGE;
                    C1552850qP2 c1552850qP24 = new C1552850qP2(str5, bundle, feedAdLynxOptScene4);
                    c1552850qP24.LIZLLL();
                    rifleLoaderBuilderWith4.params(c1552850qP24.LIZIZ());
                    rifleLoaderBuilderWith4.uriLoadDelegate(new BaseUriLoadDelegate() { // from class: X.0qQo
                        @Override // com.bytedance.ies.android.rifle.initializer.depend.business.BaseUriLoadDelegate, com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
                        public final void onKitViewCreate(Uri uri, IKitViewService iKitViewService) {
                            Intrinsics.checkNotNullParameter(uri, "uri");
                            super.onKitViewCreate(uri, iKitViewService);
                            c1554200qRD.LIZ = iKitViewService;
                        }

                        @Override // com.bytedance.ies.android.rifle.initializer.depend.business.BaseUriLoadDelegate, com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
                        public final void onLoadFail(Uri uri, Throwable e) {
                            Object obj;
                            ViewParent parent;
                            ViewGroup viewGroup3;
                            Intrinsics.checkNotNullParameter(uri, "uri");
                            Intrinsics.checkNotNullParameter(e, "e");
                            super.onLoadFail(uri, e);
                            ViewGroup viewGroup4 = frameLayout2;
                            try {
                                parent = viewGroup4.getParent();
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ad.con.con.AdMixCardViewHelper$createUriLoadDelegate$1", "olofa", "java/lang/Throwable", ProfileManager.VERSION);
                                Result.m1866constructorimpl(ResultKt.createFailure(th));
                            }
                            if ((parent instanceof ViewGroup) && (viewGroup3 = (ViewGroup) parent) != null) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup3, viewGroup4);
                                Result.m1866constructorimpl(Unit.INSTANCE);
                                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                                linkedHashMap2.put(MiPushCommandMessage.KEY_REASON, 0);
                                Map<String, ? extends Object> map3 = adParams2.LJIILIIL;
                                if (map3 == null || (obj = map3.get("ai_card_scene")) == null) {
                                    obj = 0;
                                }
                                linkedHashMap2.put("enter_from", obj);
                                linkedHashMap2.put("event", "interactive_assistant_card");
                                AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(adParams2.LJIIL);
                                if (awemeRawAdLIZIZ2 == null) {
                                    return;
                                }
                                IAdLogService iAdLogServiceLJI = AdLogService.LJI();
                                String creativeIdStr = awemeRawAdLIZIZ2.getCreativeIdStr();
                                if (creativeIdStr == null) {
                                    creativeIdStr = "";
                                }
                                C19818112Zc c19818112ZcLIZ = iAdLogServiceLJI.LIZ("landing_ad", "othershow_fail", creativeIdStr, awemeRawAdLIZIZ2.getLogExtra(), String.valueOf(awemeRawAdLIZIZ2.getGroupId()), null);
                                c19818112ZcLIZ.LIZLLL("interactive_assistant_card", "refer");
                                c19818112ZcLIZ.LIZ(linkedHashMap2);
                                c19818112ZcLIZ.LJIIIZ();
                            }
                        }
                    });
                    Map<String, ? extends Object> linkedHashMap2 = adParams2.LJIILIIL;
                    if (linkedHashMap2 == null) {
                        linkedHashMap2 = new LinkedHashMap<>();
                    }
                    rifleLoaderBuilderWith4.lynxGlobalPropsMap(linkedHashMap2);
                    rifleLoaderBuilderWith4.LJJIIJZLJL = "cp_mix_card";
                    rifleLoaderBuilderWith4.LJJIZ = C1550810qLk.LIZ(adParams2.LIZIZ, feedAdLynxOptScene4);
                    return rifleLoaderBuilderWith4.load();
                }
            } else {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(adParams2.LJIIJ, R.id.yp);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(8);
                    return null;
                }
            }
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.ad.container.api.IAdContainerService
    public final void LJ(Context context, String schema) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(schema, "schema");
        C1553930qQm.LJI(context, schema, null, null);
    }

    @Override // com.ss.android.ugc.aweme.ad.container.api.IAdContainerService
    public final SearchXScreenLandPageDialogFragment LJIJI(Bundle bundle, Aweme aweme) {
        SearchXScreenLandPageDialogFragment searchXScreenLandPageDialogFragment = new SearchXScreenLandPageDialogFragment();
        searchXScreenLandPageDialogFragment.setAweme(aweme);
        searchXScreenLandPageDialogFragment.setEventType(null);
        searchXScreenLandPageDialogFragment.setEnterMethod(null);
        searchXScreenLandPageDialogFragment.setBundle(bundle);
        return searchXScreenLandPageDialogFragment;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x02bd  */
    @Override // com.ss.android.ugc.aweme.ad.container.api.IAdContainerService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJIILJJIL(X.C1554520qRj r22, android.content.Context r23) {
        /*
            Method dump skipped, instructions count: 758
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.ad.container.AdContainerService.LJIILJJIL(X.0qRj, android.content.Context):boolean");
    }

    @Override // com.ss.android.ugc.aweme.ad.container.api.IAdContainerService
    public final boolean LIZ(Context context, Bundle bundle, AwemeRawAd awemeRawAd) {
        Intrinsics.checkNotNullParameter(context, "context");
        return C1553940qQn.LIZ(context, awemeRawAd, bundle, null);
    }

    @Override // com.ss.android.ugc.aweme.ad.container.api.IAdContainerService
    public final String LJIIIZ(Context context, Bundle bundle, C1554480qRf c1554480qRf) {
        if (context != null) {
            return C1554450qRc.LIZ(context, bundle, c1554480qRf);
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.ad.container.api.IAdContainerService
    public final XScreenLandPageDialogFragment LJIILL(Aweme aweme, String str, String str2) {
        XScreenLandPageDialogFragment xScreenLandPageDialogFragment = new XScreenLandPageDialogFragment();
        xScreenLandPageDialogFragment.setAweme(aweme);
        xScreenLandPageDialogFragment.setEventType(str);
        xScreenLandPageDialogFragment.setEnterMethod(str2);
        return xScreenLandPageDialogFragment;
    }

    @Override // com.ss.android.ugc.aweme.ad.container.api.IAdContainerService
    public final boolean LIZLLL(Context context, String str, AwemeRawAd awemeRawAd) {
        if (TextUtils.isEmpty(str) || awemeRawAd == null || context == null) {
            return false;
        }
        if (str == null) {
            str = "";
        }
        Bundle bundle = new Bundle();
        if (!bundle.keySet().contains("hide_nav_bar")) {
            bundle.putBoolean("hide_nav_bar", false);
        }
        if (!bundle.keySet().contains("hide_status_bar")) {
            bundle.putBoolean("hide_status_bar", false);
        }
        bundle.putBoolean("bundle_nav_bar_status_padding", true);
        C1553930qQm.LJFF(context, bundle, str);
        C1553930qQm.LJI(context, C1553930qQm.LIZIZ(awemeRawAd, str), "ad_commerce", bundle);
        return true;
    }

    @Override // com.ss.android.ugc.aweme.ad.container.api.IAdContainerService
    public final Bundle LJIIIIZZ(Context context, Aweme aweme, String str) {
        boolean useOrdinaryWeb;
        int i;
        String queryParameter;
        boolean z;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        String siteId;
        boolean z2;
        Long creativeId;
        String channelName;
        PreloadData preloadData;
        String appName;
        LandPageInterceptorService landPageInterceptorServiceLJFF = LandPageInterceptorServiceImpl.LJFF();
        if (context != null && aweme != null && aweme.isAd()) {
            AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
            if (awemeRawAdLIZIZ != null) {
                useOrdinaryWeb = awemeRawAdLIZIZ.getUseOrdinaryWeb();
            } else {
                useOrdinaryWeb = false;
            }
            AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme);
            if (str == null) {
                Intrinsics.checkNotNull(awemeRawAdLIZIZ2);
                str = awemeRawAdLIZIZ2.getWebUrl();
                i = 1;
                if (str == null) {
                    return new Bundle();
                }
            } else {
                i = 0;
            }
            Uri.parse(str);
            Intrinsics.checkNotNull(awemeRawAdLIZIZ2);
            String webTitle = awemeRawAdLIZIZ2.getWebTitle();
            Long creativeId2 = awemeRawAdLIZIZ2.getCreativeId();
            Long groupId = awemeRawAdLIZIZ2.getGroupId();
            String logExtra = awemeRawAdLIZIZ2.getLogExtra();
            String downloadUrl = awemeRawAdLIZIZ2.getDownloadUrl();
            JSONObject jSONObjectLIZ = landPageInterceptorServiceLJFF.LIZ(context, aweme);
            String packageName = awemeRawAdLIZIZ2.getPackageName();
            String quickAppUrl = awemeRawAdLIZIZ2.getQuickAppUrl();
            Intent intent = new Intent();
            intent.setData(Uri.parse(str));
            Uri data = intent.getData();
            if (data == null || (queryParameter = data.getQueryParameter("forbidden_show_open_hint")) == null) {
                queryParameter = "false";
            }
            if (!Intrinsics.areEqual(queryParameter, "true") && !Intrinsics.areEqual(queryParameter, ProfileManager.VERSION)) {
                z = true;
            } else {
                z = true;
                intent.putExtra("forbidden_show_open_hint", true);
            }
            if (!TextUtils.isEmpty(webTitle)) {
                intent.putExtra(MiPushMessage.KEY_TITLE, webTitle);
            } else {
                intent.putExtra(MiPushMessage.KEY_TITLE, " ");
                intent.putExtra("use_webview_title", z);
            }
            intent.putExtra("show_report", awemeRawAdLIZIZ2.isReportEnable());
            if (!TextUtils.isEmpty(logExtra)) {
                intent.putExtra("bundle_download_app_log_extra", logExtra);
            }
            intent.putExtra("bundle_app_ad_from", 1);
            if (creativeId2 == null || creativeId2.longValue() != 0) {
                intent.putExtra("ad_id", creativeId2);
                intent.putExtra("ad_type", awemeRawAdLIZIZ2.getType());
                intent.putExtra("ad_system_origin", awemeRawAdLIZIZ2.getSystemOrigin());
                intent.putExtra("bundle_download_app_extra", String.valueOf(creativeId2));
            }
            String cache = SharePrefCache.inst().getJsActlogUrl().getCache();
            if (!TextUtils.isEmpty(cache)) {
                intent.putExtra("ad_js_url", cache);
            }
            intent.putExtra("bundle_disable_download_dialog", awemeRawAdLIZIZ2.isDisableDownloadDialog());
            intent.putExtra("hide_web_button", awemeRawAdLIZIZ2.isHideWebButton());
            if (!TextUtils.isEmpty(downloadUrl)) {
                intent.putExtra("bundle_is_from_app_ad", true);
                intent.putExtra("bundle_download_url", downloadUrl);
                intent.putExtra("aweme_package_name", packageName);
                intent.putExtra("bundle_ad_quick_app_url", quickAppUrl);
                boolean zIsEmpty = TextUtils.isEmpty(awemeRawAdLIZIZ2.getAppName());
                if (zIsEmpty) {
                    appName = awemeRawAdLIZIZ2.getWebTitle();
                } else if (!zIsEmpty) {
                    appName = awemeRawAdLIZIZ2.getAppName();
                } else {
                    throw new NoWhenBranchMatchedException();
                }
                intent.putExtra("bundle_download_app_name", appName);
                intent.putExtra("bundle_download_app_icon", awemeRawAdLIZIZ2.getAppIcon());
                intent.putExtra("bundle_download_mode", awemeRawAdLIZIZ2.getDownloadMode());
                intent.putExtra("bundle_link_mode", awemeRawAdLIZIZ2.getLinkMode());
                intent.putExtra("bundle_support_multiple_download", awemeRawAdLIZIZ2.isSupportMultiple());
                intent.putExtra("bundle_web_url", awemeRawAdLIZIZ2.getWebUrl());
                intent.putExtra("bundle_web_title", awemeRawAdLIZIZ2.getWebTitle());
                String openUrl = awemeRawAdLIZIZ2.getOpenUrl();
                if (C193I.LJ(openUrl)) {
                    Uri.Builder builderBuildUpon = Uri.parse(InterfaceC1553840qQd.LIZ).buildUpon();
                    if (openUrl != null) {
                        String string = builderBuildUpon.toString();
                        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                        openUrl = StringsKt__StringsJVMKt.replace$default(openUrl, "__back_url__", string, false, 4, (Object) null);
                    } else {
                        openUrl = null;
                    }
                }
                intent.putExtra("bundle_open_url", openUrl);
            }
            String str2 = "";
            if (jSONObjectLIZ == null || (strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLIZ)) == null) {
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "";
            }
            intent.putExtra("aweme_json_extra", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            if (groupId != null && groupId.longValue() != 0) {
                intent.putExtra("aweme_group_id", groupId.toString());
            }
            if (creativeId2 == null || creativeId2.longValue() != 0) {
                intent.putExtra("aweme_creative_id", String.valueOf(creativeId2));
            }
            if (!TextUtils.isEmpty(packageName)) {
                intent.putExtra("aweme_package_name", packageName);
            }
            if (awemeRawAdLIZIZ2.isUseDefaultColor()) {
                intent.putExtra("bundle_webview_background", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.BGPrimary));
            } else {
                intent.putExtra("bundle_webview_background", -1);
            }
            intent.putExtra("aweme_id", aweme.getAid());
            intent.putExtra("owner_id", aweme.getAuthorUid());
            intent.putExtra("bundle_forbidden_jump", true);
            intent.putExtra("use_ordinary_web", useOrdinaryWeb);
            intent.addFlags(268435456);
            AwemeRawAd awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(aweme);
            if (awemeRawAdLIZIZ3 == null || (preloadData = awemeRawAdLIZIZ3.getPreloadData()) == null || (siteId = preloadData.getSiteId()) == null) {
                siteId = "";
            }
            IAdLandPagePreloadService iAdLandPagePreloadServiceLJIILL = AdLandPagePreloadServiceImpl.LJIILL();
            if (iAdLandPagePreloadServiceLJIILL != null) {
                AwemeRawAd awemeRawAdLIZIZ4 = AwemeRawAdExtensions.LIZIZ(aweme);
                if (awemeRawAdLIZIZ4 != null) {
                    creativeId = awemeRawAdLIZIZ4.getCreativeId();
                } else {
                    creativeId = null;
                }
                AwemeRawAd awemeRawAdLIZIZ5 = AwemeRawAdExtensions.LIZIZ(aweme);
                if (awemeRawAdLIZIZ5 != null) {
                    channelName = awemeRawAdLIZIZ5.getChannelName();
                } else {
                    channelName = null;
                }
                String strLJI = iAdLandPagePreloadServiceLJIILL.LJI(creativeId, siteId, "feed", channelName);
                if (strLJI != null) {
                    str2 = strLJI;
                }
            }
            intent.putExtra("preload_channel_name", str2);
            intent.putExtra("preload_web_status", awemeRawAdLIZIZ2.getPreloadWeb());
            intent.putExtra("preload_is_web_url", i);
            intent.putExtra("web_type", awemeRawAdLIZIZ2.getWebType());
            intent.putExtra("enable_web_report", awemeRawAdLIZIZ2.isEnableWebReport());
            if (awemeRawAdLIZIZ2.getWebviewProgressBar() == 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            intent.putExtra("webview_progress_bar", z2);
            intent.putExtra("preload_site_id", siteId);
            intent.putExtra("commerce_enter_from", "feedad");
            if (AnonymousClass0151.LIZ(1)) {
                intent.putExtra("bundle_auto_play_audio", true);
            }
            intent.putExtras(C1553930qQm.LIZJ(awemeRawAdLIZIZ2));
            if (StringUtilsKt.isNonNullOrEmpty(awemeRawAdLIZIZ2.getWebInspector())) {
                intent.putExtra("web_inspector", awemeRawAdLIZIZ2.getWebInspector());
            }
            Bundle extras = intent.getExtras();
            if (extras != null) {
                return extras;
            }
            return new Bundle();
        }
        return new Bundle();
    }

    /* JADX WARN: Removed duplicated region for block: B:181:0x0467  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x0564 A[PHI: r3
      0x0564: PHI (r3v3 boolean) = (r3v2 boolean), (r3v6 boolean) binds: [B:205:0x04bc, B:209:0x04c4] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.ss.android.ugc.aweme.ad.container.api.IAdContainerService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJI(android.content.Context r17, java.lang.String r18, X.C1554520qRj r19) {
        /*
            Method dump skipped, instructions count: 1385
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.ad.container.AdContainerService.LJI(android.content.Context, java.lang.String, X.0qRj):boolean");
    }

    @Override // com.ss.android.ugc.aweme.ad.container.api.IAdContainerService
    public final ViewOnTouchListenerC1550940qLx LJIIZILJ(Context context, Bundle params, boolean z, C1508580pFd bridgeMethodProvider) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(bridgeMethodProvider, "bridgeMethodProvider");
        return new ViewOnTouchListenerC1550940qLx(context, params, z, bridgeMethodProvider);
    }

    @Override // com.ss.android.ugc.aweme.ad.container.api.IAdContainerService
    public final boolean LJIILLIIL(Context context, AwemeRawAd awemeRawAd, Bundle bundle, Bundle bundle2) {
        String lynxScheme;
        NativeSiteConfig nativeSiteConfig;
        List<String> geckoChannel;
        NativeSiteConfig nativeSiteConfig2;
        Bundle bundle3 = bundle;
        Intrinsics.checkNotNullParameter(context, "context");
        C1554460qRd c1554460qRd = C1554460qRd.LIZ;
        if (!c1554460qRd.LIZIZ(awemeRawAd)) {
            return false;
        }
        String str = "";
        if (awemeRawAd == null || (nativeSiteConfig2 = awemeRawAd.getNativeSiteConfig()) == null || (lynxScheme = nativeSiteConfig2.getLynxScheme()) == null) {
            lynxScheme = "";
        }
        if (bundle3 == null) {
            bundle3 = new Bundle();
        }
        bundle3.putBoolean("is_lynx_landing_page", true);
        bundle3.putBoolean("hide_nav_bar", true);
        bundle3.putBoolean("hide_status_bar", false);
        bundle3.putBoolean("bundle_nav_bar_status_padding", true);
        if (awemeRawAd != null && (nativeSiteConfig = awemeRawAd.getNativeSiteConfig()) != null && (geckoChannel = nativeSiteConfig.getGeckoChannel()) != null && !geckoChannel.isEmpty()) {
            str = geckoChannel.get(0);
        }
        bundle3.putString("lynx_channel_name", str);
        Uri uri = Uri.parse(lynxScheme);
        if (uri.isHierarchical()) {
            bundle3.putString("bundle_origin_url", uri.getQueryParameter("fallback_url"));
            if (TextUtils.equals(uri.getQueryParameter("async_layout"), ProfileManager.VERSION)) {
                bundle3.putInt("lynx_preset_width_spec", View.MeasureSpec.makeMeasureSpec(UIUtils.getScreenWidth(context), 1073741824));
                bundle3.putInt("lynx_preset_height_spec", View.MeasureSpec.makeMeasureSpec(UIUtils.getScreenHeight(context) - StatusBarUtil.getStatusBarHeight(), 1073741824));
                bundle3.putBoolean("preset_safe_point", true);
                bundle3.putInt("thread_strategy", ThreadStrategyForRendering.PART_ON_LAYOUT.id());
            }
        }
        Uri.Builder builderBuildUpon = uri.buildUpon();
        Intrinsics.checkNotNull(builderBuildUpon);
        C1554120qR5 c1554120qR5 = new C1554120qR5();
        c1554120qR5.LIZ(awemeRawAd);
        c1554460qRd.LIZLLL(builderBuildUpon, c1554120qR5);
        String string = builderBuildUpon.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        BulletService.createIBulletServicebyMonsterPlugin(false).open(context, string, "ad_commerce", bundle3, bundle2, new C1526730piu(context));
        return true;
    }

    @Override // com.ss.android.ugc.aweme.ad.container.api.IAdContainerService
    public final boolean LJIJJ(Context context, String url, C18YM adInfo, long j, String logExtra, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(adInfo, "adInfo");
        Intrinsics.checkNotNullParameter(logExtra, "logExtra");
        String str = adInfo.LJFF;
        Intrinsics.checkNotNullExpressionValue(str, "getWebTitle(...)");
        SplashAdServices.LJ().LIZ();
        Aweme aweme = new Aweme();
        AwemeRawAd awemeRawAd = new AwemeRawAd();
        awemeRawAd.setCreativeId(Long.valueOf(adInfo.LIZ));
        awemeRawAd.setLogExtra(adInfo.LJ);
        AwemeRawAdExtensions.LJIJI(aweme, awemeRawAd);
        C1034100cuL.LIZ = aweme;
        String strLJIIIIZZ = AdRouterHandlerDepend.INSTANCE.LJIIIIZZ(url, String.valueOf(j));
        String type = "";
        if (strLJIIIIZZ == null) {
            strLJIIIIZZ = "";
        }
        Intent intentLJ = SplashAdServices.LJ().LJ(context);
        intentLJ.setData(Uri.parse(strLJIIIIZZ));
        InterfaceC21490418wl interfaceC21490418wl = adInfo.LJIIIIZZ;
        if (interfaceC21490418wl != null) {
            type = interfaceC21490418wl.getType();
            Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
        }
        intentLJ.setFlags(268435456);
        if (!TextUtils.isEmpty(str)) {
            intentLJ.putExtra(MiPushMessage.KEY_TITLE, str);
        }
        intentLJ.putExtra("bundle_forbidden_jump", true);
        intentLJ.putExtra("ad_id", j);
        intentLJ.putExtra("aweme_creative_id", String.valueOf(j));
        intentLJ.putExtra("bundle_download_app_log_extra", logExtra);
        if (!TextUtils.isEmpty(type)) {
            intentLJ.putExtra("ad_type", type);
        }
        intentLJ.putExtra("bundle_webview_background", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.ConstTextInverse));
        intentLJ.putExtra("commerce_enter_from", "splash");
        intentLJ.putExtra("enter_from", "splash");
        intentLJ.putExtra("key_bundle_slide_anim_type", i);
        IAdLandPagePreloadService iAdLandPagePreloadServiceLJIILL = AdLandPagePreloadServiceImpl.LJIILL();
        if (iAdLandPagePreloadServiceLJIILL != null) {
            String strLJIIJ = iAdLandPagePreloadServiceLJIILL.LJIIJ(Long.valueOf(j));
            if (!TextUtils.isEmpty(strLJIIJ)) {
                intentLJ.putExtra("preload_channel_name", strLJIIJ);
                intentLJ.putExtra("preload_web_status", 4);
                intentLJ.putExtra("preload_is_web_url", 1);
            }
        }
        Bundle extras = intentLJ.getExtras();
        try {
            String str2 = adInfo.LJIIL;
            if (str2 != null) {
                C1554000qQt c1554000qQt = (C1554000qQt) GsonUtil.fromJson(str2, C1554000qQt.class);
                if (c1554000qQt != null && c1554000qQt.LIZIZ() != null) {
                    String strLIZIZ = c1554000qQt.LIZIZ();
                    Intrinsics.checkNotNull(strLIZIZ);
                    if (strLIZIZ.length() != 0) {
                        C1554480qRf c1554480qRf = new C1554480qRf(c1554000qQt, adInfo.LJIILIIL, adInfo.LJIILJJIL);
                        IAdContainerService iAdContainerServiceLIZIZ = AdContainerServiceProvider.LIZIZ();
                        if (iAdContainerServiceLIZIZ != null && iAdContainerServiceLIZIZ.getDepend() != null) {
                            C1550360qL1 c1550360qL1 = new C1550360qL1(context);
                            c1550360qL1.LIZIZ = c1554000qQt.LIZIZ();
                            c1550360qL1.LIZJ = extras;
                            c1550360qL1.LJ = c1554480qRf;
                            c1550360qL1.LIZLLL = "splash";
                            if (iAdContainerServiceLIZIZ.LJIJJLI(c1550360qL1) != null) {
                                return true;
                            }
                        }
                    }
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad.con.lan6.spl33", "tropsplypag", "java/lang/Exception", ProfileManager.VERSION);
        }
        Bundle extras2 = intentLJ.getExtras();
        IAdContainerService iAdContainerServiceLIZIZ2 = AdContainerServiceProvider.LIZIZ();
        if (iAdContainerServiceLIZIZ2 != null && iAdContainerServiceLIZIZ2.getDepend() != null) {
            C1550360qL1 c1550360qL12 = new C1550360qL1(context);
            c1550360qL12.LIZIZ = strLJIIIIZZ;
            c1550360qL12.LIZJ = extras2;
            c1550360qL12.LIZLLL = "splash";
            if (iAdContainerServiceLIZIZ2.LJIJJLI(c1550360qL12) != null) {
                return true;
            }
        }
        try {
            AppBaseUtils.LIZJ(context, intentLJ);
            return true;
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.ad.con.lan6.spl33", "opspadweur", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("openSplashScheme: url = ");
            sb.append(strLJIIIIZZ);
            sb.append(" e = ");
            sb.append(e2);
            CrashlyticsWrapper.log(StringBuilderCache.release(sb));
            CrashlyticsWrapper.logException(e2);
            return false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0291  */
    @Override // com.ss.android.ugc.aweme.ad.container.api.IAdContainerService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJII(android.content.Context r21, java.lang.String r22, java.lang.String r23, boolean r24, java.util.Map<java.lang.String, java.lang.String> r25, boolean r26, X.C1554370qRU r27, boolean r28) {
        /*
            Method dump skipped, instructions count: 710
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.ad.container.AdContainerService.LJII(android.content.Context, java.lang.String, java.lang.String, boolean, java.util.Map, boolean, X.0qRU, boolean):boolean");
    }
}
