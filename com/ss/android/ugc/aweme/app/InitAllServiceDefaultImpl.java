package com.ss.android.ugc.aweme.app;

import X.AbstractC1270880j4F;
import X.AbstractC1544250qBA;
import X.C1268980j1B;
import X.C1271920j5v;
import X.C1277120jEJ;
import X.C1277150jEM;
import X.C1514930pPs;
import X.C1515010pQ0;
import X.C1515090pQ8;
import X.C1540900q5l;
import X.C1544170qB2;
import X.C1544190qB4;
import X.C1544430qBS;
import X.C1550100qKb;
import X.C1555190qSo;
import X.C1570310qrC;
import X.C19579011c9;
import X.C20685915qI;
import X.C21400218iD;
import X.C2249181Ctt;
import X.C2405641Izf;
import X.C442250HFs;
import X.C537230KvO;
import X.C996703oI;
import X.InterfaceC1513470pNW;
import X.InterfaceC1515020pQ1;
import X.InterfaceC1536120py3;
import X.InterfaceC1541070q62;
import X.InterfaceC1541090q64;
import X.InterfaceC1541270q6M;
import X.InterfaceC1541350q6U;
import X.InterfaceC1544480qBX;
import X.InterfaceC2249141Ctp;
import Y.AObjectS121S0000000_28;
import Y.AObjectS138S0000000_48;
import Y.AObjectS301S0100000_10;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.webkit.WebSettings;
import android.webkit.WebView;
import androidx.fragment.app.FragmentActivity;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.ad.rifle.perf.RifleAdPerfMonitor;
import com.bytedance.business.base.BusinessToolsConfig;
import com.bytedance.business.base.jira.Config;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ConfigurationCallbacks;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.android.rifle.Rifle;
import com.bytedance.ies.android.rifle.initializer.RifleBuilder;
import com.bytedance.ies.android.rifle.initializer.ad.RifleAdBridgeService;
import com.bytedance.ies.android.rifle.initializer.bridge.EventType;
import com.bytedance.ies.android.rifle.initializer.depend.business.ILynxBehaviorProvider;
import com.bytedance.ies.android.rifle.initializer.depend.business.IResourceLoadDepend;
import com.bytedance.ies.android.rifle.initializer.depend.global.GeckoOverseaHostType;
import com.bytedance.ies.android.rifle.initializer.depend.global.IGlobalOfflineDepend;
import com.bytedance.ies.android.rifle.initializer.depend.global.IResourceLoadStrategy;
import com.bytedance.ies.android.rifle.resourceloaderx.GeckoXResourceLoadStrategy;
import com.bytedance.ies.android.rifle.settings.RifleAdSettingManager;
import com.bytedance.ies.bullet.core.kit.service.IBridgeService;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.kit.lynx.service.BaseLynxGlobalConfigService;
import com.bytedance.ies.bullet.kit.lynx.service.ILynxGlobalConfigService;
import com.bytedance.ies.bullet.kit.web.export.BaseWebJsBridgeConfig;
import com.bytedance.ies.bullet.kit.web.export.BulletWebViewClient;
import com.bytedance.ies.bullet.kit.web.jsbridge.IWebJsBridgeConfig;
import com.bytedance.ies.bullet.kit.web.service.BaseWebGlobalConfigService;
import com.bytedance.ies.bullet.kit.web.service.IWebGlobalConfigService;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.service.base.impl.ServiceMap;
import com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate;
import com.bytedance.ies.bullet.service.schema.ISchemaModel;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.aweme.plugin.service.IPluginService;
import com.bytedance.ies.ugc.aweme.smartanchor_declaration.RouterAnchorPoint;
import com.bytedance.ies.uikit.base.AppHooks;
import com.bytedance.ies.xbridge.XBridge;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.RoutesConfig;
import com.bytedance.router.SmartRouter;
import com.bytedance.router.plugin.Plugin;
import com.bytedance.router.plugin.SupportPluginCallback;
import com.bytedance.sdk.xbridge.cn.protocol.auth.AuthPriority;
import com.bytedance.sdk.xbridge.cn.protocol.auth.Authenticator;
import com.ss.android.common.applog.AppLog;
import com.ss.android.common.util.ToolUtils;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.ad.container.AdContainerService;
import com.ss.android.ugc.aweme.ad.container.api.AdContainerServiceProvider;
import com.ss.android.ugc.aweme.ad.container.api.IAdCommonUtil;
import com.ss.android.ugc.aweme.ad.container.resource.WebFileChooseDependImpl;
import com.ss.android.ugc.aweme.app.SharePrefCache;
import com.ss.android.ugc.aweme.app.application.callback.DefaultActivityLifecycleCallbacks;
import com.ss.android.ugc.aweme.app.router.RouterOpenService;
import com.ss.android.ugc.aweme.app.router.RouterOpenServiceDefaultImpl;
import com.ss.android.ugc.aweme.bullet.LynxInitializer;
import com.ss.android.ugc.aweme.bullet.ui.BulletContainerActivity;
import com.ss.android.ugc.aweme.commercialize.coupon.views.CouponDetailActivity;
import com.ss.android.ugc.aweme.commercialize.coupon.views.CouponListActivity;
import com.ss.android.ugc.aweme.commercialize.depend.CommerceChallengeDependImpl;
import com.ss.android.ugc.aweme.commercialize.model.ICommercializeGlueService;
import com.ss.android.ugc.aweme.commercialize.power.FeedAdLowPowerServiceImpl;
import com.ss.android.ugc.aweme.commercialize.power.IFeedAdLowPowerService;
import com.ss.android.ugc.aweme.commercialize.service.CommercializeGlueService;
import com.ss.android.ugc.aweme.commercialize.service.RifleAdPreloadServiceImpl;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.detail.ui.DetailActivity;
import com.ss.android.ugc.aweme.favorites.ui.UserFavoritesActivity;
import com.ss.android.ugc.aweme.growth.UgDataSdkRequest;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.legoImp.task.InitCloudMessageTask;
import com.ss.android.ugc.aweme.legoImp.task.PreloadInstanceForLegouTask;
import com.ss.android.ugc.aweme.legoImp.task.PreloadInstanceTask;
import com.ss.android.ugc.aweme.legoImp.task.RegisterLifecycleTask;
import com.ss.android.ugc.aweme.live.LiveFeedActivity;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.main.MainActivity;
import com.ss.android.ugc.aweme.miniapp.MiniAppRouter;
import com.ss.android.ugc.aweme.miniapp.MiniAppShortSchemaRouter;
import com.ss.android.ugc.aweme.music.ui.MusicDetailActivity;
import com.ss.android.ugc.aweme.plugin.OldPluginService;
import com.ss.android.ugc.aweme.plugin.v2.service.MiraPluginInternalServiceImpl;
import com.ss.android.ugc.aweme.poi.PoiCreateInstanceImpl;
import com.ss.android.ugc.aweme.qrcode.presenter.QrCodeImpl;
import com.ss.android.ugc.aweme.rifle.RifleAdSelfWebViewClientDelegate;
import com.ss.android.ugc.aweme.router.ChallengeDetailCompatRouterOpen;
import com.ss.android.ugc.aweme.search.ISearchService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.setting.ui.AboutActivity;
import com.ss.android.ugc.aweme.setting.ui.DouYinSettingNewVersionActivity;
import com.ss.android.ugc.aweme.sticker.prop.activity.StickerPropDetailActicity;
import com.ss.android.ugc.aweme.update.UpdateHelper;
import com.ss.android.ugc.aweme.wallet.ui.WalletActivity;
import com.ss.android.ugc.aweme.wallet.ui.WalletCoinActivity;
import com.ss.android.ugc.aweme.zhima.ZhiMaInterActivity;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.regex.Pattern;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt__StringsKt;
import m.l.lynx.svs.impl.LynxServiceImpl;
import org.json.JSONException;

/* loaded from: classes26.dex */
public class InitAllServiceDefaultImpl implements IInitAllService {
    public static volatile InitAllServiceDefaultImpl LIZLLL;
    public volatile boolean LIZ;
    public volatile boolean LIZIZ;
    public RifleBuilder LIZJ;

    public static InitAllServiceDefaultImpl LJJIFFI() {
        if (LIZLLL == null) {
            synchronized (InitAllServiceDefaultImpl.class) {
                if (LIZLLL == null) {
                    LIZLLL = new InitAllServiceDefaultImpl();
                }
            }
        }
        return LIZLLL;
    }

    @Override // com.ss.android.ugc.aweme.app.IInitAllService
    public final void LJII() {
    }

    @Override // com.ss.android.ugc.aweme.app.IInitAllService
    public final void LJIILL() {
    }

    @Override // com.ss.android.ugc.aweme.app.IInitAllService
    public final void LJIJI() {
        UpdateHelper.LJIIIIZZ();
    }

    @Override // com.ss.android.ugc.aweme.app.IInitAllService
    public final void LJIJJLI() {
    }

    @Override // com.ss.android.ugc.aweme.app.IInitAllService
    public final CommerceChallengeDependImpl LIZJ() {
        return new CommerceChallengeDependImpl();
    }

    @Override // com.ss.android.ugc.aweme.app.IInitAllService
    public final DefaultActivityLifecycleCallbacks LIZLLL() {
        return new DefaultActivityLifecycleCallbacks();
    }

    @Override // com.ss.android.ugc.aweme.app.IInitAllService
    public final RegisterLifecycleTask LJI() {
        return new RegisterLifecycleTask();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.1Ctt] */
    @Override // com.ss.android.ugc.aweme.app.IInitAllService
    public final C2249181Ctt LJIIIIZZ() {
        return new InterfaceC2249141Ctp() { // from class: X.1Ctt
            public static final AtomicBoolean LIZ = new AtomicBoolean(false);

            @Override // X.InterfaceC2249141Ctp
            public final void initialize() {
                if (LIZ.compareAndSet(false, true)) {
                    C2249061Cth.LJI = true;
                    C2249061Cth.LIZ(MainActivity.class, "aweme://main");
                    C2249061Cth.LIZLLL();
                    C2249061Cth c2249061Cth = C2249061Cth.LJFF;
                    InterfaceC1271760j5f interfaceC1271760j5f = new InterfaceC1271760j5f() { // from class: X.0Vlo
                        @Override // X.InterfaceC1271760j5f
                        public final boolean open(String str) {
                            AccountProxyService.showLogin(AppMonitor.INSTANCE.getCurrentActivity(), "h5", "");
                            return true;
                        }

                        @Override // X.InterfaceC1271760j5f
                        public final boolean LIZIZ(Activity activity, String str) {
                            AccountProxyService.showLogin(activity, "h5", "");
                            return true;
                        }

                        @Override // X.InterfaceC1271760j5f
                        public final boolean LIZ(Activity activity, View view, String str) {
                            AccountProxyService.showLogin(activity, "h5", "");
                            return true;
                        }
                    };
                    c2249061Cth.getClass();
                    C2249061Cth.LIZIZ(interfaceC1271760j5f, "aweme://login");
                    C2249061Cth.LIZ(DouYinSettingNewVersionActivity.class, "aweme://setting");
                    C2249061Cth.LIZ(AboutActivity.class, "aweme://about_activity");
                    C2249061Cth.LIZ(MusicDetailActivity.class, "aweme://music/detail/?partnerMusicId&partnerName");
                    C2249061Cth.LIZ(MusicDetailActivity.class, "aweme://music/detail/:id");
                    C2249061Cth.LIZ(DetailActivity.class, "aweme://aweme/detail/:id");
                    C2249061Cth.LIZ(DetailActivity.class, "aweme://tuwen/detail/:id");
                    C2249061Cth.LIZ(DetailActivity.class, "aweme://aweme/detaillist/:id");
                    C2249061Cth.LIZ(BulletContainerActivity.class, "aweme://webview/");
                    C2249061Cth.LIZ(BulletContainerActivity.class, "aweme://ame/webview/");
                    C2249061Cth.LIZ(ZhiMaInterActivity.class, "aweme://aweme/zhima/:type");
                    C2249061Cth.LIZ(BulletContainerActivity.class, "aweme://reactnative/");
                    C2249061Cth.LIZ(CouponDetailActivity.class, "aweme://coupon/detail?coupon_id&code_id&enter_from");
                    C2249061Cth.LIZ(CouponListActivity.class, "aweme://coupon");
                    C2249061Cth.LIZ(PoiCreateInstanceImpl.LJJJJIZL().LJJIFFI(), "aweme://poi/spu/rate");
                    if (QrCodeImpl.LJIIJJI().LJII() != null) {
                        C2249061Cth.LIZ(QrCodeImpl.LJIIJJI().LJII(), "aweme://aweme/scan/");
                    }
                    C2249061Cth.LIZ(UserFavoritesActivity.class, "aweme://favorite");
                    ISearchService.Companion companion = ISearchService.LIZ;
                    AObjectS138S0000000_48 aObjectS138S0000000_48 = new AObjectS138S0000000_48(5);
                    companion.getClass();
                    ISearchService.Companion.LIZLLL(aObjectS138S0000000_48);
                    C2249061Cth.LIZ(AnonymousClass1164.LIZIZ.LJIIJJI().LJIIIZ(), "aweme://privacy/setting?source=");
                    if (ComplianceServiceProvider.parentalService().provideParentalPlatformRouter() != null) {
                        C2249061Cth.LIZLLL();
                        C2249061Cth c2249061Cth2 = C2249061Cth.LJFF;
                        InterfaceC1271760j5f interfaceC1271760j5f2 = (InterfaceC1271760j5f) ComplianceServiceProvider.parentalService().provideParentalPlatformRouter();
                        c2249061Cth2.getClass();
                        C2249061Cth.LIZIZ(interfaceC1271760j5f2, "aweme://teen_protection");
                    }
                    if (ComplianceServiceProvider.parentalService().provideChatSetRouter() != null) {
                        C2249061Cth.LIZLLL();
                        C2249061Cth c2249061Cth3 = C2249061Cth.LJFF;
                        InterfaceC1271760j5f interfaceC1271760j5f3 = (InterfaceC1271760j5f) ComplianceServiceProvider.parentalService().provideChatSetRouter();
                        c2249061Cth3.getClass();
                        C2249061Cth.LIZIZ(interfaceC1271760j5f3, "aweme://privacy/setting/modify/");
                    }
                    LiveOuterService.LLLLLLIL().LLJILJIL().getClass();
                    C2249061Cth.LIZ(LiveFeedActivity.class, "aweme://hotlive/feed");
                    LiveOuterService.LLLLLLIL().LLJILJIL().getClass();
                    C2249061Cth.LIZ(LiveFeedActivity.class, "sslocal://hotlive/feed");
                    C2249061Cth.LIZLLL();
                    C2249061Cth c2249061Cth4 = C2249061Cth.LJFF;
                    InterfaceC1271760j5f interfaceC1271760j5f4 = new InterfaceC1271760j5f() { // from class: X.1Cti
                        public final InterfaceC2249151Ctq a;

                        {
                            ChallengeDetailCompatRouterOpen routerOpen = ChallengeDetailCompatRouterOpen.a;
                            Intrinsics.checkNotNullParameter(routerOpen, "routerOpen");
                            this.a = routerOpen;
                        }

                        @Override // X.InterfaceC1271760j5f
                        public final boolean open(String str) {
                            String strRedirect;
                            if (str == null) {
                                strRedirect = null;
                            } else {
                                strRedirect = this.a.redirect(str);
                            }
                            if (strRedirect == null || strRedirect.length() == 0) {
                                return false;
                            }
                            C2249061Cth.LIZLLL();
                            return C2249061Cth.LJFF.LJIIJJI(null, strRedirect);
                        }

                        @Override // X.InterfaceC1271760j5f
                        public final boolean LIZIZ(Activity activity, String str) {
                            String strRedirect;
                            if (str == null) {
                                strRedirect = null;
                            } else {
                                strRedirect = this.a.redirect(str);
                            }
                            if (strRedirect == null || strRedirect.length() == 0) {
                                return false;
                            }
                            C2249061Cth.LIZLLL();
                            return C2249061Cth.LJFF.LJI(activity, strRedirect);
                        }

                        @Override // X.InterfaceC1271760j5f
                        public final boolean LIZ(Activity activity, View view, String str) {
                            String strRedirect;
                            if (str == null) {
                                strRedirect = null;
                            } else {
                                strRedirect = this.a.redirect(str);
                            }
                            if (strRedirect == null || strRedirect.length() == 0) {
                                return false;
                            }
                            C2249061Cth.LIZLLL();
                            return C2249061Cth.LJFF.LJIIIIZZ((FragmentActivity) activity, view, strRedirect);
                        }
                    };
                    c2249061Cth4.getClass();
                    C2249061Cth.LIZIZ(interfaceC1271760j5f4, "aweme://aweme/challenge/detail/");
                    IExternalService.Companion.tryInitialize(new AObjectS121S0000000_28(4));
                    C2249061Cth.LIZ(WalletActivity.class, "aweme://wallet_index");
                    C2249061Cth.LIZ(WalletActivity.class, "aweme://wallet");
                    C2249061Cth.LIZ(WalletCoinActivity.class, "aweme://wallet_coin");
                    if (LiveOuterService.LLLLLLIL() != null) {
                        C2249061Cth.LIZ(LiveOuterService.LLLLLLIL().LJJZZI(), "aweme://live_grab_ticket");
                    }
                    C2249061Cth.LIZLLL();
                    C2249061Cth c2249061Cth5 = C2249061Cth.LJFF;
                    MiniAppRouter miniAppRouter = new MiniAppRouter();
                    c2249061Cth5.getClass();
                    C2249061Cth.LIZIZ(miniAppRouter, "sslocal://microapp");
                    C2249061Cth.LIZLLL();
                    C2249061Cth c2249061Cth6 = C2249061Cth.LJFF;
                    MiniAppShortSchemaRouter miniAppShortSchemaRouter = new MiniAppShortSchemaRouter();
                    c2249061Cth6.getClass();
                    C2249061Cth.LIZIZ(miniAppShortSchemaRouter, "sslocal://miniapp");
                    C2249061Cth.LIZ(StickerPropDetailActicity.class, "aweme://stickers/detail/:id");
                }
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.app.IInitAllService
    public final UgDataSdkRequest LJIILIIL() {
        return new UgDataSdkRequest();
    }

    @Override // com.ss.android.ugc.aweme.app.IInitAllService
    public final InitCloudMessageTask LJIJJ() {
        return new InitCloudMessageTask();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0j1B] */
    @Override // com.ss.android.ugc.aweme.app.IInitAllService
    public final C1268980j1B getSupportPluginCallback() {
        return new SupportPluginCallback() { // from class: X.0j1B
            @Override // com.bytedance.router.plugin.SupportPluginCallback
            public final List<Plugin> initPlugins() {
                ArrayList arrayList = new ArrayList();
                for (Map.Entry<String, String> entry : MiraPluginInternalServiceImpl.LJIIL().LJFF().entrySet()) {
                    arrayList.add(new Plugin(entry.getKey(), entry.getKey(), entry.getValue()));
                }
                return arrayList;
            }

            @Override // com.bytedance.router.plugin.SupportPluginCallback
            public final boolean loadPlugin(Context context, final Plugin plugin, String str) throws InterruptedException {
                if (plugin != null && !TextUtils.isEmpty(plugin.getPackageName())) {
                    IPluginService iPluginServiceCreateIPluginServicebyMonsterPlugin = OldPluginService.createIPluginServicebyMonsterPlugin(false);
                    if (iPluginServiceCreateIPluginServicebyMonsterPlugin.checkPluginLoaded(plugin.getPackageName())) {
                        return true;
                    }
                    if (iPluginServiceCreateIPluginServicebyMonsterPlugin.checkPluginInstalled(plugin.getPackageName())) {
                        OldPluginService.createIPluginServicebyMonsterPlugin(false).preload(plugin.getPackageName());
                        return true;
                    }
                    final boolean[] zArr = new boolean[1];
                    final CountDownLatch countDownLatch = new CountDownLatch(1);
                    C2219431Bn0 c2219431Bn0 = new C2219431Bn0();
                    c2219431Bn0.LIZ = context;
                    c2219431Bn0.LIZIZ = plugin.getPackageName();
                    c2219431Bn0.LJIIIIZZ = new InterfaceC789150Uqk() { // from class: X.0j1C
                        @Override // X.InterfaceC789150Uqk
                        public final /* synthetic */ void onFailed(String str2, boolean z, int i) {
                        }

                        @Override // X.InterfaceC789150Uqk
                        public final /* synthetic */ void onFailedInMainThread(String str2, boolean z, int i) {
                            C789140Uqj.LIZ(this, str2, z, i);
                        }

                        @Override // X.InterfaceC789150Uqk
                        public final /* synthetic */ void onSuccessInMainThread(String str2, boolean z) {
                            C789140Uqj.LIZIZ(this, str2, z);
                        }

                        @Override // X.InterfaceC789150Uqk
                        public final void onFailed(String str2, boolean z) {
                            zArr[0] = false;
                            countDownLatch.countDown();
                        }

                        @Override // X.InterfaceC789150Uqk
                        public final void onSuccess(String str2, boolean z) {
                            final Plugin plugin2 = plugin;
                            final boolean[] zArr2 = zArr;
                            final CountDownLatch countDownLatch2 = countDownLatch;
                            Task.callInBackground(new Callable() { // from class: X.0j1D
                                @Override // java.util.concurrent.Callable
                                public final Object call() {
                                    Plugin plugin3 = plugin2;
                                    boolean[] zArr3 = zArr2;
                                    CountDownLatch countDownLatch3 = countDownLatch2;
                                    OldPluginService.createIPluginServicebyMonsterPlugin(false).preload(plugin3.getPackageName());
                                    zArr3[0] = true;
                                    countDownLatch3.countDown();
                                    return null;
                                }
                            });
                        }
                    };
                    iPluginServiceCreateIPluginServicebyMonsterPlugin.install(new C2219421Bmz(c2219431Bn0));
                    try {
                        countDownLatch.await();
                        return zArr[0];
                    } catch (InterruptedException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.le.ta.InitRouter$1", "loplu", "java/lang/InterruptedException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                }
                return false;
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.app.IInitAllService
    public final void LJIIIZ() {
        AppHooks.setActivityHook(AbstractC1270880j4F.LIZ());
        AppHooks.setAppBackgroundHook(AbstractC1270880j4F.LIZ());
    }

    @Override // com.ss.android.ugc.aweme.app.IInitAllService
    public final LegoTask LJIIJ() {
        return (LegoTask) AwemePaasTargetUtilsKt.call(new Function1() { // from class: X.02gJ
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                CallScope callScope = (CallScope) obj;
                callScope.on(5, new Function0() { // from class: X.02gI
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return new PreloadInstanceForLegouTask();
                    }
                });
                return callScope.onDefault(new Function0() { // from class: X.02gK
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return new PreloadInstanceTask();
                    }
                });
            }
        });
    }

    public static IInitAllService LJJI() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IInitAllService.class, false);
        if (serviceFromMap != null) {
            return (IInitAllService) serviceFromMap;
        }
        return LJJIFFI();
    }

    @Override // com.ss.android.ugc.aweme.app.IInitAllService
    public final RifleBuilder LIZ() {
        RifleBuilder rifleBuilder = this.LIZJ;
        if (rifleBuilder != null) {
            return rifleBuilder;
        }
        synchronized (this) {
            RifleBuilder rifleBuilder2 = this.LIZJ;
            if (rifleBuilder2 != null) {
                return rifleBuilder2;
            }
            C2405641Izf.LIZ(AppContextManager.INSTANCE.getApplicationContext());
            RifleBuilder rifleBuilderLJJII = LJJII();
            this.LIZJ = rifleBuilderLJJII;
            return rifleBuilderLJJII;
        }
    }

    @Override // com.ss.android.ugc.aweme.app.IInitAllService
    public final RouterOpenService LIZIZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(RouterOpenService.class, false);
        if (serviceFromMap != null) {
            return (RouterOpenService) serviceFromMap;
        }
        return RouterOpenServiceDefaultImpl.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.app.IInitAllService
    public final void LJIIL() {
        if (C1277120jEJ.LIZ == null) {
            synchronized (C1277120jEJ.class) {
                if (C1277120jEJ.LIZ == null) {
                    C1277120jEJ.LIZ = new C1277120jEJ();
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.app.IInitAllService
    public final List<Pair<EventType, InterfaceC1515020pQ1<InterfaceC1513470pNW>>> LJIJ() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new Pair(EventType.BROADCAST, new InterfaceC1515020pQ1<InterfaceC1513470pNW>() { // from class: X.0qB3
            @Override // X.InterfaceC1515020pQ1
            public final void LIZ(InterfaceC1513470pNW eventMsg) {
                Intrinsics.checkNotNullParameter(eventMsg, "eventMsg");
                if ((eventMsg instanceof C1543970qAi) && !((C1543970qAi) eventMsg).LIZIZ) {
                    try {
                        C20786416Fn.LJIIIIZZ(((C1543970qAi) eventMsg).LIZ, null);
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.dep.rif.rif4", "ocal1", "org/json/JSONException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                }
            }
        }));
        return arrayList;
    }

    @Override // com.ss.android.ugc.aweme.app.IInitAllService
    public final void LJIL() {
        if (!C1544430qBS.LIZ) {
            synchronized (C1544430qBS.class) {
                if (C1544430qBS.LIZ) {
                    return;
                }
                RouterAnchorPoint.getPoint().run(new Object());
                C1544430qBS.LIZ = true;
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.app.IInitAllService
    public final RoutesConfig getRoutesConfig() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("snssdk");
        sb.append(AppContextManager.INSTANCE.getAppId());
        return (RoutesConfig) AwemePaasTargetUtilsKt.call(new AObjectS301S0100000_10(SmartRouter.configRouter(StringBuilderCache.release(sb)), 1));
    }

    /* JADX WARN: Type inference failed for: r5v1, types: [X.0qBE] */
    public static RifleBuilder LJJII() {
        WebFileChooseDependImpl webFileChooseDependImplLIZIZ;
        final GeckoXResourceLoadStrategy geckoXResourceLoadStrategy = new GeckoXResourceLoadStrategy();
        Lazy lazy = AdContainerServiceProvider.LIZIZ;
        if (lazy.getValue() != null) {
            webFileChooseDependImplLIZIZ = ((IAdCommonUtil) lazy.getValue()).LIZIZ();
        } else {
            webFileChooseDependImplLIZIZ = null;
        }
        Rifle.getInstance().registerBridgeEventObserver(EventType.PRELOAD_VIEWS, new InterfaceC1515020pQ1<InterfaceC1513470pNW>() { // from class: X.0qAJ
            @Override // X.InterfaceC1515020pQ1
            public final void LIZ(InterfaceC1513470pNW eventMsg) {
                Intrinsics.checkNotNullParameter(eventMsg, "eventMsg");
                if (eventMsg instanceof C1514650pPQ) {
                    RifleAdPreloadServiceImpl.LJ().LIZLLL(((C1514650pPQ) eventMsg).LIZ);
                }
            }
        });
        RifleBuilder initializer = Rifle.getInitializer();
        initializer.LJIIJJI = new AbstractC1544250qBA() { // from class: X.0qB9
            @Override // com.bytedance.ies.android.rifle.initializer.depend.business.IResourceLoadDepend
            public final IResourceLoadStrategy getResourceLoadStrategy() {
                return geckoXResourceLoadStrategy;
            }
        };
        initializer.LJII = LynxInitializer.INSTANCE.getDefaultLynxConfig();
        initializer.LIZ = new IGlobalOfflineDepend() { // from class: X.0qCC
            @Override // com.bytedance.ies.android.rifle.initializer.depend.global.IGlobalOfflineDepend
            public final boolean disableAllPermissionCheck() {
                return false;
            }

            @Override // com.bytedance.ies.android.rifle.initializer.depend.global.IGlobalOfflineDepend
            public final boolean geckoNeedAppLog() {
                return false;
            }

            @Override // com.bytedance.ies.android.rifle.initializer.depend.global.IGlobalOfflineDepend
            public final boolean geckoNeedServerMonitor() {
                return true;
            }

            @Override // com.bytedance.ies.android.rifle.initializer.depend.global.IGlobalOfflineDepend
            public final GeckoOverseaHostType getGeckoOverseaHostType() {
                return null;
            }

            @Override // com.bytedance.ies.android.rifle.initializer.depend.global.IGlobalOfflineDepend
            public final boolean isBulletRandomNameEnable() {
                Boolean cache = SharePrefCache.inst().getBulletResName().getCache();
                Intrinsics.checkNotNullExpressionValue(cache, "getCache(...)");
                return cache.booleanValue();
            }

            @Override // com.bytedance.ies.android.rifle.initializer.depend.global.IGlobalOfflineDepend
            public final List<String> getOfflineHostPrefix() {
                C1532150pre.LJ.getClass();
                List listLIZJ = C1532150pre.LIZJ();
                Intrinsics.checkNotNullExpressionValue(listLIZJ, "offlineHostPrefix(...)");
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZJ, 10));
                Iterator it = listLIZJ.iterator();
                while (it.hasNext()) {
                    arrayList.add(((Pattern) it.next()).pattern());
                }
                return arrayList;
            }

            @Override // com.bytedance.ies.android.rifle.initializer.depend.global.IGlobalOfflineDepend
            public final List<String> getSafeHosts(List<String> namespaces, boolean z) {
                Intrinsics.checkNotNullParameter(namespaces, "namespaces");
                return C1520340pYb.LIZ(namespaces, z);
            }
        };
        initializer.LIZIZ = new C1555190qSo();
        initializer.LIZJ = new C20685915qI();
        initializer.LJIILIIL = new InterfaceC1536120py3() { // from class: X.0qBB
        };
        initializer.LJIIJJI = new IResourceLoadDepend() { // from class: X.0q7h
            @Override // com.bytedance.ies.android.rifle.initializer.depend.business.IResourceLoadDepend
            public final String getGeckoLocalInfo() {
                return "live_gecko";
            }

            @Override // com.bytedance.ies.android.rifle.initializer.depend.business.IResourceLoadDepend
            public final String getGeckoAccessKey() {
                return C1532150pre.LJ.LIZ();
            }

            @Override // com.bytedance.ies.android.rifle.initializer.depend.business.IResourceLoadDepend
            public final String getOfflineRootDir() {
                return C1532150pre.LJ.LJFF();
            }

            @Override // com.bytedance.ies.android.rifle.initializer.depend.business.IResourceLoadDepend
            public final IResourceLoadStrategy getResourceLoadStrategy() {
                return new GeckoXResourceLoadStrategy();
            }

            @Override // com.bytedance.ies.android.rifle.initializer.depend.business.IResourceLoadDepend
            public final String getGeckoHost() {
                C1532150pre.LJ.getClass();
                String str = C1532120prb.LIZ;
                return "gecko.zijieapi.com";
            }

            @Override // com.bytedance.ies.android.rifle.initializer.depend.business.IResourceLoadDepend
            public final List<String> getOfflineHostPrefix() {
                LinkedList linkedList = new LinkedList();
                linkedList.add("ecom_prefix");
                return linkedList;
            }
        };
        initializer.LIZLLL = new InterfaceC1541270q6M() { // from class: X.01pR
            /* JADX WARN: Removed duplicated region for block: B:9:0x0025  */
            @Override // X.InterfaceC1541270q6M
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.String LIZIZ() {
                /*
                    r5 = this;
                    com.bytedance.ies.abmock.SettingsManager r3 = com.bytedance.ies.abmock.SettingsManager.getInstance()     // Catch: java.lang.Throwable -> L19
                    java.lang.String r2 = "rifle_settings_aweme"
                    java.lang.Class<com.google.gson.JsonObject> r1 = com.google.gson.JsonObject.class
                    r0 = 0
                    java.lang.Object r0 = r3.getValueSafely(r2, r1, r0)     // Catch: java.lang.Throwable -> L19
                    com.google.gson.JsonObject r0 = (com.google.gson.JsonObject) r0     // Catch: java.lang.Throwable -> L19
                    if (r0 == 0) goto L25
                    java.lang.String r1 = r0.toString()     // Catch: java.lang.Throwable -> L19
                    if (r1 == 0) goto L25
                    goto L27
                L19:
                    r4 = move-exception
                    java.lang.String r3 = "java/lang/Throwable"
                    java.lang.String r2 = "1"
                    java.lang.String r1 = "c.s.a.u.aw.com1.dep.rif.rif9"
                    java.lang.String r0 = "g"
                    com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
                L25:
                    java.lang.String r1 = ""
                L27:
                    java.lang.String r0 = X.C01SP.LIZ()
                    java.lang.String r0 = X.C494001pP.LIZ(r1, r0)
                    return r0
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C494201pR.LIZIZ():java.lang.String");
            }

            @Override // X.InterfaceC1541270q6M
            public final void LIZ(final InterfaceC494501pU callback) {
                Intrinsics.checkNotNullParameter(callback, "callback");
                SettingsManager.getInstance().registerConfigurationCallbacks(new ConfigurationCallbacks() { // from class: X.01pT
                    @Override // com.bytedance.ies.abmock.ConfigurationCallbacks
                    public final void onChanged() {
                        callback.callback();
                    }
                });
            }
        };
        initializer.LJ = new InterfaceC1541090q64() { // from class: X.0qBC
        };
        initializer.LJFF = new C537230KvO();
        final ?? r5 = new InterfaceC1544480qBX() { // from class: X.0qBE
        };
        ServiceMap.Builder builder = new ServiceMap.Builder();
        builder.register(IWebGlobalConfigService.class, new BaseWebGlobalConfigService(r5) { // from class: X.0q9g
            public final InterfaceC1544480qBX a;

            @Override // com.bytedance.ies.bullet.kit.web.service.BaseWebGlobalConfigService, com.bytedance.ies.bullet.service.base.ICommonConfigService
            public final Class<? extends ISchemaModel> getModelType() {
                return C1545410qD2.class;
            }

            @Override // com.bytedance.ies.bullet.kit.web.service.BaseWebGlobalConfigService, com.bytedance.ies.bullet.service.base.ICommonConfigService
            public final List<Class<? extends ISchemaModel>> getExtraModelType() {
                return CollectionsKt__CollectionsJVMKt.listOf(C1548480qHz.class);
            }

            {
                this.a = r5;
            }

            @Override // com.bytedance.ies.bullet.kit.web.service.BaseWebGlobalConfigService, com.bytedance.ies.bullet.kit.web.service.IWebGlobalConfigService
            public final IWebJsBridgeConfig provideWebJsBridgeConfig(final ContextProviderFactory contextProviderFactory) {
                return new BaseWebJsBridgeConfig() { // from class: X.0pZz
                    @Override // com.bytedance.ies.bullet.kit.web.export.BaseWebJsBridgeConfig, com.bytedance.ies.bullet.kit.web.jsbridge.IWebJsBridgeConfig
                    public final List<String> getPublicFunc() {
                        return CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"ad.adInfo", "ad.appInfo", "ad.sendLog"});
                    }

                    @Override // com.bytedance.ies.bullet.kit.web.export.BaseWebJsBridgeConfig, com.bytedance.ies.bullet.kit.web.jsbridge.IWebJsBridgeConfig
                    public final Map<Authenticator, AuthPriority> addCustomAuthenticator() {
                        InterfaceC1521170pZw interfaceC1521170pZw = C1256270igg.LIZJ.LIZIZ().LJI;
                        if (interfaceC1521170pZw != null) {
                            return interfaceC1521170pZw.LIZ(contextProviderFactory);
                        }
                        return null;
                    }
                };
            }

            /* JADX WARN: Removed duplicated region for block: B:13:0x0021  */
            @Override // com.bytedance.ies.bullet.kit.web.service.BaseWebGlobalConfigService, com.bytedance.ies.bullet.kit.web.service.IWebGlobalConfigService
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final com.bytedance.ies.bullet.kit.web.export.BulletWebChromeClient createWebChromeClientDelegate(com.bytedance.ies.bullet.core.model.context.ContextProviderFactory r6) {
                /*
                    r5 = this;
                    java.lang.Class<X.0q6S> r0 = X.InterfaceC1541330q6S.class
                    java.lang.Object r4 = r6.provideInstance(r0)
                    boolean r1 = r4 instanceof X.C1543260q9Z
                    r0 = 0
                    if (r1 != 0) goto Lc
                    r4 = r0
                Lc:
                    X.0q9Z r4 = (X.C1543260q9Z) r4
                    if (r4 == 0) goto L23
                    X.0qBv r3 = new X.0qBv
                    android.app.Activity r2 = r4.y
                    X.0q9h r0 = r4.G
                    if (r0 == 0) goto L21
                    boolean r1 = r0.LIZJ
                    r0 = 1
                    if (r1 != r0) goto L21
                L1d:
                    r3.<init>(r6, r2, r0)
                    return r3
                L21:
                    r0 = 0
                    goto L1d
                L23:
                    return r0
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1543330q9g.createWebChromeClientDelegate(com.bytedance.ies.bullet.core.model.context.ContextProviderFactory):com.bytedance.ies.bullet.kit.web.export.BulletWebChromeClient");
            }

            @Override // com.bytedance.ies.bullet.kit.web.service.BaseWebGlobalConfigService, com.bytedance.ies.bullet.kit.web.service.IWebGlobalConfigService
            public final BulletWebViewClient createWebViewClientDelegate(ContextProviderFactory contextProviderFactory) {
                C1544590qBi c1544590qBi;
                Object objProvideInstance = contextProviderFactory.provideInstance(InterfaceC1541330q6S.class);
                if (!(objProvideInstance instanceof C1543260q9Z)) {
                    objProvideInstance = null;
                }
                C1543260q9Z c1543260q9Z = (C1543260q9Z) objProvideInstance;
                if (c1543260q9Z == null) {
                    return null;
                }
                if (this.a != null) {
                    c1544590qBi = new RifleAdSelfWebViewClientDelegate(contextProviderFactory);
                } else {
                    c1544590qBi = new C1544590qBi(contextProviderFactory);
                }
                c1544590qBi.c = c1543260q9Z.y;
                return c1544590qBi;
            }

            @Override // com.bytedance.ies.bullet.kit.web.service.BaseWebGlobalConfigService, com.bytedance.ies.bullet.kit.web.service.IWebGlobalConfigService
            public final void applySettings(WebSettings webSettings, WebView webView, ContextProviderFactory contextProviderFactory) {
                String strRelease;
                super.applySettings(webSettings, webView, contextProviderFactory);
                String userAgent = webSettings.getUserAgentString();
                Intrinsics.checkExpressionValueIsNotNull(userAgent, "userAgent");
                if (!StringsKt__StringsKt.contains$default((CharSequence) userAgent, (CharSequence) "rifleAd", false, 2, (Object) null)) {
                    if (StringsKt__StringsKt.endsWith$default((CharSequence) userAgent, ' ', false, 2, (Object) null)) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(userAgent);
                        sb.append("rifleAd/");
                        sb.append(StringsKt__StringsKt.substringBefore$default("0.4.0-rc.12", '-', (String) null, 2, (Object) null));
                        strRelease = StringBuilderCache.release(sb);
                    } else {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(userAgent);
                        sb2.append(" rifleAd/");
                        sb2.append(StringsKt__StringsKt.substringBefore$default("0.4.0-rc.12", '-', (String) null, 2, (Object) null));
                        strRelease = StringBuilderCache.release(sb2);
                    }
                    GlobalProxyLancet.com_bytedance_ies_security_lancet_web_WebViewCSRFLancet_setUserAgentString(webSettings, strRelease);
                }
            }
        });
        builder.register(ILynxGlobalConfigService.class, new BaseLynxGlobalConfigService() { // from class: X.0q9p
            @Override // com.bytedance.ies.bullet.kit.lynx.service.BaseLynxGlobalConfigService, com.bytedance.ies.bullet.service.base.ICommonConfigService
            public final Class<? extends ISchemaModel> getModelType() {
                return C1548500qI1.class;
            }

            @Override // com.bytedance.ies.bullet.kit.lynx.service.BaseLynxGlobalConfigService, com.bytedance.ies.bullet.service.base.ICommonConfigService
            public final List<Class<? extends ISchemaModel>> getExtraModelType() {
                return CollectionsKt__CollectionsJVMKt.listOf(C1548480qHz.class);
            }

            @Override // com.bytedance.ies.bullet.kit.lynx.service.BaseLynxGlobalConfigService, com.bytedance.ies.bullet.kit.lynx.service.ILynxGlobalConfigService
            public final ILynxClientDelegate createGlobalClientDelegate(final ContextProviderFactory contextProviderFactory) {
                return new ILynxClientDelegate.Base() { // from class: X.0qHG
                    @Override // com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate.Base, com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate
                    public final void onFirstScreen(IKitViewService iKitViewService) {
                        super.onFirstScreen(iKitViewService);
                        RifleAdPerfMonitor rifleAdPerfMonitor = (RifleAdPerfMonitor) contextProviderFactory.provideInstance(RifleAdPerfMonitor.class);
                        if (rifleAdPerfMonitor != null) {
                            rifleAdPerfMonitor.LIZIZ();
                        }
                    }

                    @Override // com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate.Base, com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate
                    public final void onLoadSuccess(IKitViewService iKitViewService) {
                        super.onLoadSuccess(iKitViewService);
                        RifleAdPerfMonitor rifleAdPerfMonitor = (RifleAdPerfMonitor) contextProviderFactory.provideInstance(RifleAdPerfMonitor.class);
                        if (rifleAdPerfMonitor != null) {
                            rifleAdPerfMonitor.LJFF();
                        }
                    }

                    @Override // com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate.Base, com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate
                    public final void onRuntimeReady(IKitViewService iKitViewService) {
                        super.onRuntimeReady(iKitViewService);
                        RifleAdPerfMonitor rifleAdPerfMonitor = (RifleAdPerfMonitor) contextProviderFactory.provideInstance(RifleAdPerfMonitor.class);
                        if (rifleAdPerfMonitor != null) {
                            rifleAdPerfMonitor.LJIIIZ();
                        }
                    }

                    @Override // com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate.Base, com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate
                    public final void onLoadFailed(IKitViewService iKitViewService, String str) {
                        super.onLoadFailed(iKitViewService, str);
                        RifleAdPerfMonitor rifleAdPerfMonitor = (RifleAdPerfMonitor) contextProviderFactory.provideInstance(RifleAdPerfMonitor.class);
                        if (rifleAdPerfMonitor != null) {
                            rifleAdPerfMonitor.LIZJ(str);
                        }
                    }

                    @Override // com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate.Base, com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate
                    public final void onPageStart(IKitViewService iKitViewService, String str) {
                        super.onPageStart(iKitViewService, str);
                        RifleAdPerfMonitor rifleAdPerfMonitor = (RifleAdPerfMonitor) contextProviderFactory.provideInstance(RifleAdPerfMonitor.class);
                        if (rifleAdPerfMonitor != null) {
                            rifleAdPerfMonitor.LJIIIIZZ();
                        }
                    }
                };
            }

            @Override // com.bytedance.ies.bullet.kit.lynx.service.BaseLynxGlobalConfigService, com.bytedance.ies.bullet.service.base.ICommonConfigService
            public final Map<String, Object> getConstants(ContextProviderFactory contextProviderFactory) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("rifleAd", StringsKt__StringsKt.substringBefore$default("0.4.0-rc.12", '-', (String) null, 2, (Object) null));
                return linkedHashMap;
            }
        });
        builder.register(InterfaceC1541350q6U.class, new C1540900q5l() { // from class: X.0q5m
            @Override // X.InterfaceC1541350q6U
            public final InterfaceC1541330q6S LIZ(ContextProviderFactory contextProviderFactory) {
                return new C1543280q9b(contextProviderFactory);
            }
        });
        builder.register(IBridgeService.class, new RifleAdBridgeService());
        ServiceMap serviceMapBuild = builder.build();
        Lazy lazy2 = initializer.LJIILL;
        KProperty[] kPropertyArr = RifleBuilder.LJIILLIIL;
        ((Map) lazy2.getValue()).put("package_rifle_ad", serviceMapBuild);
        initializer.LJIIIZ = new ILynxBehaviorProvider() { // from class: X.0g6o
            /* JADX WARN: Type inference failed for: r0v2, types: [T, kotlin.Unit] */
            static {
                CallScope callScope = new CallScope();
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                if (!callScope.getHasMatched()) {
                    CallResult callResult = callScope.getCallResult();
                    LynxServiceImpl.LIZLLL().LIZJ();
                    callResult.value = Unit.INSTANCE;
                }
                callScope.getCallResult();
            }

            /* JADX WARN: Type inference failed for: r0v6, types: [T, java.util.List] */
            @Override // com.bytedance.ies.android.rifle.initializer.depend.business.ILynxBehaviorProvider
            public final List<Object> createBehaviors(ContextProviderFactory providerFactory) {
                Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
                CallScope callScope = new CallScope();
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                if (!callScope.getHasMatched()) {
                    callScope.getCallResult().value = LynxServiceImpl.LIZLLL().getBehaviors(providerFactory);
                }
                return (List) callScope.getCallResult().value;
            }
        };
        initializer.LJIILJJIL = "rifle";
        initializer.LJIIIIZZ = new InterfaceC1541070q62() { // from class: X.0qBD
        };
        initializer.LJIIL = webFileChooseDependImplLIZIZ;
        initializer.LJI = AdContainerService.LJIL().LJIIJJI();
        initializer.LJIIJ = new C996703oI();
        return initializer;
    }

    @Override // com.ss.android.ugc.aweme.app.IInitAllService
    public final void LJ(Context context) {
        C2405641Izf.LIZ(context);
    }

    @Override // com.ss.android.ugc.aweme.app.IInitAllService
    public final void LJIILJJIL(Application application) {
        if (this.LIZIZ) {
            return;
        }
        synchronized (this) {
            if (this.LIZIZ) {
                return;
            }
            LJJ(application);
            this.LIZIZ = true;
        }
    }

    @Override // com.ss.android.ugc.aweme.app.IInitAllService
    public final void LJIIZILJ(Application application) {
        try {
            C19579011c9.LIZ(application);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ap.ini17", "indowcom2ser", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LJJ(Application application) throws NoSuchFieldException, SecurityException {
        ICommercializeGlueService iCommercializeGlueServiceLJJIFFI = CommercializeGlueService.LJJIFFI();
        if (iCommercializeGlueServiceLJJIFFI != null) {
            iCommercializeGlueServiceLJJIFFI.init(application);
        }
        XBridge.INSTANCE.registerMethod(C1550100qKb.class, XBridgePlatformType.ALL, "rifle_x_bridge");
        C1570310qrC.LIZIZ.LJII(application);
        C21400218iD.LJFF().LJIIJJI().LIZ();
        IFeedAdLowPowerService iFeedAdLowPowerServiceLIZJ = FeedAdLowPowerServiceImpl.LIZJ();
        if (iFeedAdLowPowerServiceLIZJ != null) {
            iFeedAdLowPowerServiceLIZJ.init();
        }
    }

    @Override // com.ss.android.ugc.aweme.app.IInitAllService
    public final void LJIIJJI(Application application) {
        if (this.LIZ) {
            return;
        }
        C2405641Izf.LIZ(application);
        LJIILJJIL(application);
        Rifle.Companion.getInstance().init$rifle_api_release(LIZ());
        C1544190qB4 c1544190qB4 = new C1544190qB4();
        InterfaceC1541270q6M value = c1544190qB4.LIZ.getValue(c1544190qB4, C1544190qB4.LIZIZ[0]);
        if (value != null) {
            C1515010pQ0 c1515010pQ0 = RifleAdSettingManager.LIZLLL;
            c1515010pQ0.getClass();
            RifleAdSettingManager.LIZIZ.setValue(c1515010pQ0, C1515010pQ0.LIZ[0], value);
        }
        C1514930pPs c1514930pPs = C1514930pPs.LIZIZ;
        if (!C1514930pPs.LIZ) {
            synchronized (c1514930pPs) {
                if (!C1514930pPs.LIZ) {
                    C1515090pQ8.LIZ();
                    C1514930pPs.LIZ = true;
                }
            }
        }
        this.LIZ = true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [X.0jEQ] */
    @Override // com.ss.android.ugc.aweme.app.IInitAllService
    public final void LJIILLIIL(Application application) {
        if (ToolUtils.isMainProcess(application) && C1277150jEM.LIZIZ()) {
            int i = C1271920j5v.LIZ;
            AppContextManager appContextManager = AppContextManager.INSTANCE;
            appContextManager.getVersionName();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("\nDeviceId:");
            sb.append(AppLog.getServerDeviceId());
            sb.append("\nVersion Name:");
            sb.append(appContextManager.getVersionName());
            sb.append("\nVersion Code:");
            sb.append(appContextManager.getVersionCode());
            sb.append("\nUpdate version Code:");
            sb.append(appContextManager.getUpdateVersionCode());
            StringBuilderCache.release(sb);
            ?? r2 = new Object() { // from class: X.0jEQ
            };
            TextUtils.isEmpty(C442250HFs.LIZIZ(application).LIZ("JENKINS_BUILD_RESULT"));
            C1277150jEM.LIZ().initialize(application, r2);
            C1277150jEM.LIZ().setGoToFeedbackPageListener(C1277150jEM.LIZ);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [X.0qBN] */
    @Override // com.ss.android.ugc.aweme.app.IInitAllService
    public final void LJFF(Application application) {
        if (C1544170qB2.LIZIZ() && ToolUtils.isMainProcess(application) && C1544170qB2.LIZJ()) {
            AppContextManager appContextManager = AppContextManager.INSTANCE;
            String channel = appContextManager.getChannel();
            ?? r3 = new Object() { // from class: X.0qBN
            };
            int i = C1271920j5v.LIZ;
            String versionName = appContextManager.getVersionName();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("\nDeviceId:");
            sb.append(AppLog.getServerDeviceId());
            sb.append("\nVersion Name:");
            sb.append(appContextManager.getVersionName());
            sb.append("\nVersion Code:");
            sb.append(appContextManager.getVersionCode());
            new Config("", "", "", "", i, "抖音", versionName, "[Android][D]", StringBuilderCache.release(sb), channel, false, "");
            BusinessToolsConfig businessToolsConfig = BusinessToolsConfig.getInstance(appContextManager.getVersionName(), (int) appContextManager.getVersionCode(), i, false);
            businessToolsConfig.setBugReportConfig(r3);
            C1544170qB2.LIZ().initialize(application, businessToolsConfig);
            C1544170qB2.LIZ().setOnGetMoreParamsListener(C1544170qB2.LIZIZ);
            C1544170qB2.LIZ().setGoToFeedbackListener(C1544170qB2.LIZJ);
            AppMonitor.INSTANCE.getAppEnterBackgroundOb().subscribe(new Observer<Boolean>() { // from class: X.0qB5
                @Override // io.reactivex.Observer
                public final void onComplete() {
                }

                @Override // io.reactivex.Observer
                public final void onError(Throwable th) {
                }

                @Override // io.reactivex.Observer
                public final void onSubscribe(Disposable disposable) {
                }

                @Override // io.reactivex.Observer
                public final void onNext(Boolean bool) {
                    if (bool.booleanValue()) {
                        if (C1544170qB2.LIZJ() && C1544170qB2.LIZJ()) {
                            C1544170qB2.LIZ().stopScreenshotObserver();
                            return;
                        }
                        return;
                    }
                    if (!C1544170qB2.LIZJ() || !C1544170qB2.LIZJ()) {
                        return;
                    }
                    C1544170qB2.LIZ().startScreenshotObserver();
                }
            });
        }
    }
}
