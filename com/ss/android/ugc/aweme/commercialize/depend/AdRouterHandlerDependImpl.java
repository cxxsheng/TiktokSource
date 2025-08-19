package com.ss.android.ugc.aweme.commercialize.depend;

import X.AbstractC1566370qkq;
import X.C116Q;
import X.C1271920j5v;
import X.C1550160qKh;
import X.C1552910qP8;
import X.C1554320qRP;
import X.C1554360qRT;
import X.C1554520qRj;
import X.C1555280qSx;
import X.C1556020qU9;
import X.C1556130qUK;
import X.C1556630qV8;
import X.C1558850qYi;
import X.C1564600qhz;
import X.C1565190qiw;
import X.C1565220qiz;
import X.C1565710qjm;
import X.C1672030tVG;
import X.C215288197b;
import X.C2249061Cth;
import X.C237100p4;
import X.C959360axn;
import X.InterfaceC1565110qio;
import X.InterfaceC19773912Ic;
import X.InterfaceC537170KvI;
import X.RunnableC1555840qTr;
import Y.AObjectS66S1200000_31;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import androidx.core.app.ComponentActivity;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.android.rifle.Rifle;
import com.bytedance.ies.android.rifle.container.ContainerPopUpStrategy;
import com.bytedance.ies.android.rifle.initializer.depend.business.OnContainerCloseCallback;
import com.bytedance.ies.android.rifle.loader.IRifleContainerHandler;
import com.bytedance.ies.android.rifle.loader.IRifleContainerPopUpHandler;
import com.bytedance.ies.android.rifle.loader.RifleLoaderBuilder;
import com.bytedance.ies.bullet.container.popup.ui.draggable.BottomSheetBehavior;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.api.IBulletUIComponent;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.aweme.commercialize.splash.service.SplashAdServices;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.download.api.model.DeepLink;
import com.ss.android.downloadad.api.download.AdDownloadEventConfig;
import com.ss.android.downloadad.api.download.AdDownloadModel;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.ad.base.log.AdALogHelper;
import com.ss.android.ugc.aweme.ad.container.api.AdContainerServiceProvider;
import com.ss.android.ugc.aweme.ad.container.api.IAdContainerService;
import com.ss.android.ugc.aweme.ad.download.AppDownloadServiceDelegate;
import com.ss.android.ugc.aweme.ad.hybrid.api.AdHybridServiceProvider;
import com.ss.android.ugc.aweme.ad.hybrid.api.IAdHybridService;
import com.ss.android.ugc.aweme.ad.search.experiment.SearchAdConsultExperiment;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.awemeservice.api.IAwemeService;
import com.ss.android.ugc.aweme.base.ui.anchor.AnchorsServiceImpl;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.bottomsheet.dialogfragment.AbsBottomSheetDialogFragment;
import com.ss.android.ugc.aweme.bullet.business.PreRenderWebViewBusiness;
import com.ss.android.ugc.aweme.commercialize.bottomsheet.BottomSheetWebPageServiceImpl;
import com.ss.android.ugc.aweme.commercialize.log.AdLogService;
import com.ss.android.ugc.aweme.commercialize.log.IAdLogService;
import com.ss.android.ugc.aweme.commercialize.model.AdEventData;
import com.ss.android.ugc.aweme.commercialize.search.service.SearchAdDataService;
import com.ss.android.ugc.aweme.commercialize.service.CommercializeFeedServiceImpl;
import com.ss.android.ugc.aweme.commercialize.settings.DisableSplashLiveAdParamSettings;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.commercialize.utils.SmartPhoneSDKHelper;
import com.ss.android.ugc.aweme.commercialize.utils.adrouter.AdRouterHandlerDepend;
import com.ss.android.ugc.aweme.commercialize.utils.adrouter.AdRouterHandlerServiceImpl;
import com.ss.android.ugc.aweme.commercialize.utils.adrouter.IAdRouterHandlerDepend;
import com.ss.android.ugc.aweme.commercialize.utils.adrouter.handler.AbsAdRouterHandler;
import com.ss.android.ugc.aweme.commercialize.utils.adrouter.handler.DefaultWebUrlHandler;
import com.ss.android.ugc.aweme.commercialize.utils.adrouter.handler.LynxOpenHandler;
import com.ss.android.ugc.aweme.commercialize.utils.adrouter.handler.WebUrlHandler;
import com.ss.android.ugc.aweme.commercialize.utils.router.AdClueFormHandler;
import com.ss.android.ugc.aweme.commercialize.utils.router.FeedFakeUserLandPageHandler;
import com.ss.android.ugc.aweme.enterprise.service.EnterpriseServiceImpl;
import com.ss.android.ugc.aweme.enterprise.service.IEnterpriseService;
import com.ss.android.ugc.aweme.feed.model.AdQpons;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeAdData;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.CardStruct;
import com.ss.android.ugc.aweme.feed.model.ImageProductData;
import com.ss.android.ugc.aweme.landpage.IAdLandPageService;
import com.ss.android.ugc.aweme.main.base.IScrollSwitchAbility;
import com.ss.android.ugc.aweme.miniapp_api.BdpApiUtils;
import com.ss.android.ugc.aweme.transfer.RouterSyncSecuidLancet;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.NetworkUtils;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS504S0200000_31;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class AdRouterHandlerDependImpl implements IAdRouterHandlerDepend {
    public static volatile AdRouterHandlerDependImpl LIZ;

    public static AdRouterHandlerDependImpl LJJJIL() {
        if (LIZ == null) {
            synchronized (AdRouterHandlerDependImpl.class) {
                if (LIZ == null) {
                    LIZ = new AdRouterHandlerDependImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.utils.adrouter.IAdRouterHandlerDepend
    public final AbsAdRouterHandler LJFF() {
        return new AbsAdRouterHandler() { // from class: X.0qhw
            @Override // X.InterfaceC1557670qWo
            public final boolean canHandle() {
                return true;
            }

            @Override // com.ss.android.ugc.aweme.commercialize.utils.adrouter.handler.AbsAdRouterHandler
            public final String LJI() {
                return AbsAdRouterHandler.LJJJI;
            }

            @Override // X.InterfaceC1557670qWo
            public final boolean LIZ() {
                C21615119bm c21615119bmLIZJ;
                AwemeRawAd awemeRawAdLIZIZ;
                boolean z;
                AwemeRawAd awemeRawAdLIZIZ2;
                Aweme awemeLIZLLL = LIZLLL();
                if (awemeLIZLLL == null || (c21615119bmLIZJ = LIZJ()) == null) {
                    return false;
                }
                Context contextLJFF = LJFF();
                int iLJ = LJ();
                if (!awemeLIZLLL.isAd() || (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(awemeLIZLLL)) == null) {
                    return false;
                }
                c21615119bmLIZJ.LIZ(iLJ);
                if (!TextUtils.isEmpty(awemeRawAdLIZIZ.getPrivateLetterUrl())) {
                    Lazy lazy = SearchAdConsultExperiment.LIZ;
                    if (SearchAdConsultExperiment.LIZ(awemeLIZLLL, Integer.valueOf(iLJ))) {
                        return C116Q.LIZIZ(iLJ, contextLJFF, awemeLIZLLL, true, false);
                    }
                }
                IAdContainerService iAdContainerServiceLIZ = AdContainerServiceProvider.LIZ();
                C1554290qRM c1554290qRM = new C1554290qRM();
                c1554290qRM.LIZ = contextLJFF;
                c1554290qRM.LJIIIIZZ = awemeLIZLLL;
                if (awemeLIZLLL.isAd() && (awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(awemeLIZLLL)) != null && awemeRawAdLIZIZ2.getUseOrdinaryWeb()) {
                    z = true;
                } else {
                    z = false;
                }
                c1554290qRM.LJ = z;
                c1554290qRM.LJIIIZ = awemeRawAdLIZIZ.getConsultUrl();
                c1554290qRM.LIZIZ = awemeRawAdLIZIZ.getWebTitle();
                if (!iAdContainerServiceLIZ.LJIILIIL(c1554290qRM.LIZ())) {
                    return false;
                }
                return true;
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.commercialize.utils.adrouter.IAdRouterHandlerDepend
    public final AbsAdRouterHandler LJII() {
        return new AbsAdRouterHandler() { // from class: X.0qVJ
            @Override // X.InterfaceC1557670qWo
            public final boolean canHandle() {
                return true;
            }

            @Override // com.ss.android.ugc.aweme.commercialize.utils.adrouter.handler.AbsAdRouterHandler
            public final String LJI() {
                return AbsAdRouterHandler.LJJJJZ;
            }

            /* JADX WARN: Type inference failed for: r5v0 */
            /* JADX WARN: Type inference failed for: r5v1, types: [T, com.bytedance.ies.android.rifle.loader.IRifleContainerPopUpHandler] */
            /* JADX WARN: Type inference failed for: r5v4 */
            @Override // X.InterfaceC1557670qWo
            public final boolean LIZ() {
                AwemeRawAd awemeRawAdLIZIZ;
                String openUrl;
                Bundle bundleLIZIZ;
                C1554480qRf c1554480qRf;
                IRifleContainerHandler iRifleContainerHandlerLJIJJLI;
                C1553870qQg c1553870qQgLIZIZ;
                final Context context = LJFF();
                Aweme awemeLIZLLL = LIZLLL();
                final int iLJ = LJ();
                Intrinsics.checkNotNullParameter(context, "context");
                if (awemeLIZLLL != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(awemeLIZLLL)) != null && (openUrl = awemeRawAdLIZIZ.getOpenUrl()) != null) {
                    ?? r5 = 0;
                    if (StringsKt__StringsJVMKt.startsWith$default(openUrl, "aweme://lynxview_popup", false, 2, null) || StringsKt__StringsJVMKt.startsWith$default(openUrl, "aweme://webview_popup", false, 2, null)) {
                        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                        IAdHybridService iAdHybridServiceLIZ = AdHybridServiceProvider.LIZ();
                        if (iAdHybridServiceLIZ != null && (c1553870qQgLIZIZ = iAdHybridServiceLIZ.LIZIZ(awemeLIZLLL)) != null) {
                            bundleLIZIZ = c1553870qQgLIZIZ.LIZIZ();
                        } else {
                            bundleLIZIZ = null;
                        }
                        if (StringsKt__StringsJVMKt.startsWith$default(openUrl, "aweme://lynxview_popup", false, 2, null)) {
                            c1554480qRf = new C1554480qRf(new C1554000qQt(null, null, openUrl), (String) null, (String) null);
                        } else {
                            c1554480qRf = null;
                        }
                        RifleLoaderBuilder rifleLoaderBuilderWith = Rifle.Companion.with(openUrl, new ContainerPopUpStrategy() { // from class: X.0qVK
                            @Override // com.bytedance.ies.android.rifle.container.ILoadContainerStrategy
                            public final Context getContext() {
                                return context;
                            }
                        });
                        rifleLoaderBuilderWith.params(bundleLIZIZ);
                        rifleLoaderBuilderWith.LJIILL = new OnContainerCloseCallback() { // from class: X.19KK
                            @Override // com.bytedance.ies.android.rifle.initializer.depend.business.OnContainerCloseCallback
                            public final void onClosed() {
                                IRifleContainerPopUpHandler iRifleContainerPopUpHandler = objectRef.element;
                                if (iRifleContainerPopUpHandler != null) {
                                    iRifleContainerPopUpHandler.dismiss();
                                }
                                AnchorsServiceImpl.LIZ().tryResumeVideo("homepage_hot", false);
                            }
                        };
                        rifleLoaderBuilderWith.LJJIIJZLJL = "open_popup_scene";
                        C1550650qLU c1550650qLU = new C1550650qLU(context);
                        c1550650qLU.LJIIJ = rifleLoaderBuilderWith;
                        c1550650qLU.LIZJ = bundleLIZIZ;
                        c1550650qLU.LIZIZ = openUrl;
                        c1550650qLU.LJ = c1554480qRf;
                        IAdContainerService iAdContainerServiceLIZIZ = AdContainerServiceProvider.LIZIZ();
                        if (iAdContainerServiceLIZIZ != null) {
                            iRifleContainerHandlerLJIJJLI = iAdContainerServiceLIZIZ.LJIJJLI(c1550650qLU);
                        } else {
                            iRifleContainerHandlerLJIJJLI = null;
                        }
                        if (iRifleContainerHandlerLJIJJLI instanceof IRifleContainerPopUpHandler) {
                            r5 = (IRifleContainerPopUpHandler) iRifleContainerHandlerLJIJJLI;
                        }
                        objectRef.element = r5;
                        if (r5 != 0 && r5.show(new AbstractC1080320e6t() { // from class: X.19KG
                            @Override // X.AbstractC1080320e6t
                            public final BottomSheetBehavior.BottomSheetCallback LIZ() {
                                return new BottomSheetBehavior.BottomSheetCallback() { // from class: X.19K2
                                    @Override // com.bytedance.ies.bullet.container.popup.ui.draggable.BottomSheetBehavior.BottomSheetCallback
                                    public final void onSlide(View bottomSheet, float f) {
                                        Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                                    }

                                    @Override // com.bytedance.ies.bullet.container.popup.ui.draggable.BottomSheetBehavior.BottomSheetCallback
                                    public final void onStateChanged(View bottomSheet, int i) {
                                        Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                                    }
                                };
                            }

                            @Override // X.C543870LEo, com.bytedance.ies.bullet.service.base.api.IBulletUILifecycleListener
                            public final void onClose(IBulletUIComponent component) {
                                boolean z;
                                Intrinsics.checkNotNullParameter(component, "component");
                                if (iLJ == 3) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                AnchorsServiceImpl.LIZ().tryResumeVideo("homepage_hot", z);
                            }

                            @Override // X.C543870LEo, com.bytedance.ies.bullet.service.base.api.IBulletUILifecycleListener
                            public final void onOpen(IBulletUIComponent component) {
                                Intrinsics.checkNotNullParameter(component, "component");
                                AnchorsServiceImpl.LIZ().setOtherAnchorIsPlaying();
                                AnchorsServiceImpl.LIZ().tryPauseVideo("homepage_hot");
                            }
                        })) {
                            return true;
                        }
                    }
                }
                return false;
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.commercialize.utils.adrouter.IAdRouterHandlerDepend
    public final AbsAdRouterHandler LJIIL() {
        return new AbsAdRouterHandler() { // from class: X.0qhx
            @Override // X.InterfaceC1557670qWo
            public final boolean canHandle() {
                return true;
            }

            @Override // com.ss.android.ugc.aweme.commercialize.utils.adrouter.handler.AbsAdRouterHandler
            public final String LJI() {
                return AbsAdRouterHandler.LJJJLZIJ;
            }

            @Override // X.InterfaceC1557670qWo
            public final boolean LIZ() {
                String redOpenUrl;
                String redMpUrl;
                String redUrl;
                C21615119bm c21615119bm = this.LIZIZ.LIZ.LJII;
                if (c21615119bm != null) {
                    c21615119bm.LIZ(LJ());
                }
                C1554600qRr c1554600qRr = this.LIZIZ.LIZJ;
                AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(LIZLLL());
                String str = "";
                if (awemeRawAdLIZIZ == null || (redOpenUrl = awemeRawAdLIZIZ.getRedOpenUrl()) == null) {
                    redOpenUrl = "";
                }
                c1554600qRr.getClass();
                c1554600qRr.LIZ = redOpenUrl;
                C1554530qRk c1554530qRk = this.LIZIZ.LIZLLL;
                AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(LIZLLL());
                if (awemeRawAdLIZIZ2 == null || (redMpUrl = awemeRawAdLIZIZ2.getRedMpUrl()) == null) {
                    redMpUrl = "";
                }
                c1554530qRk.getClass();
                c1554530qRk.LIZ = redMpUrl;
                C1554320qRP c1554320qRP = this.LIZIZ.LIZIZ;
                AwemeRawAd awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(LIZLLL());
                if (awemeRawAdLIZIZ3 != null && (redUrl = awemeRawAdLIZIZ3.getRedUrl()) != null) {
                    str = redUrl;
                }
                c1554320qRP.getClass();
                c1554320qRP.LIZ = str;
                return false;
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.commercialize.utils.adrouter.IAdRouterHandlerDepend
    public final AbsAdRouterHandler LJIILIIL() {
        return new AbsAdRouterHandler() { // from class: X.0qVH
            @Override // com.ss.android.ugc.aweme.commercialize.utils.adrouter.handler.AbsAdRouterHandler
            public final String LJI() {
                return AbsAdRouterHandler.LJJIL;
            }

            @Override // X.InterfaceC1557670qWo
            public final boolean LIZ() {
                Context contextLJFF = LJFF();
                LIZLLL();
                Map<Integer, String> map = PreRenderWebViewBusiness.LIZLLL;
                return AbstractC1566370qkq.LJIJ(contextLJFF, C1549140qJ3.LIZIZ(LJ()));
            }

            @Override // X.InterfaceC1557670qWo
            public final boolean canHandle() {
                AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(LIZLLL());
                if (awemeRawAdLIZIZ != null && awemeRawAdLIZIZ.getAdQpons() != null) {
                    List<AdQpons> adQpons = awemeRawAdLIZIZ.getAdQpons();
                    Intrinsics.checkNotNull(adQpons);
                    if (!adQpons.isEmpty() && !TextUtils.isEmpty(awemeRawAdLIZIZ.getQponLightUrl())) {
                        int iLJ = LJ();
                        if (iLJ == 62 || iLJ == 2 || iLJ == 70) {
                            return true;
                        }
                        return false;
                    }
                    return false;
                }
                return false;
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.commercialize.utils.adrouter.IAdRouterHandlerDepend
    public final AbsAdRouterHandler LJIILLIIL() {
        return new C1565220qiz();
    }

    @Override // com.ss.android.ugc.aweme.commercialize.utils.adrouter.IAdRouterHandlerDepend
    public final AbsAdRouterHandler LJIIZILJ() {
        return new AbsAdRouterHandler() { // from class: X.0qi7
            @Override // com.ss.android.ugc.aweme.commercialize.utils.adrouter.handler.AbsAdRouterHandler
            public final String LJI() {
                return AbsAdRouterHandler.LJJJJ;
            }

            @Override // X.InterfaceC1557670qWo
            public final boolean canHandle() {
                Aweme awemeLIZLLL = LIZLLL();
                if (awemeLIZLLL == null || awemeLIZLLL.getFollowStatus() == 1 || awemeLIZLLL.getFollowStatus() == 2) {
                    return false;
                }
                return true;
            }

            @Override // X.InterfaceC1557670qWo
            public final boolean LIZ() {
                C21615119bm c21615119bmLIZJ;
                final Aweme awemeLIZLLL = LIZLLL();
                if (awemeLIZLLL == null || (c21615119bmLIZJ = LIZJ()) == null) {
                    return false;
                }
                final Context contextLJFF = LJFF();
                int iLJ = LJ();
                if (awemeLIZLLL.getFollowStatus() != 1 && awemeLIZLLL.getFollowStatus() != 2) {
                    C19818112Zc c19818112ZcLJ = AdLogService.LJI().LJ("draw_ad", AwemeRawAdExtensions.LIZIZ(awemeLIZLLL), "follow", null);
                    c19818112ZcLJ.LIZLLL("button", "refer");
                    c19818112ZcLJ.LJIIIZ();
                    if (!AccountProxyService.userService().isLogin()) {
                        AccountProxyService.showLogin(contextLJFF, "ad_bottom_button", "", null, new AccountProxyService.OnLoginCallback() { // from class: X.0qiC
                            @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                            public final /* synthetic */ void onResultCancelled(Bundle bundle) {
                                AccountProxyService.OnLoginCallback.CC.$default$onResultCancelled(this, bundle);
                            }

                            @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                            public final void onResultOK() {
                                C1569200qpP.LJJIJIL(contextLJFF, awemeLIZLLL, "button");
                            }
                        });
                    } else {
                        c21615119bmLIZJ.LIZ(iLJ);
                        C1569200qpP.LJJIJIL(contextLJFF, awemeLIZLLL, "button");
                        return false;
                    }
                }
                return false;
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.commercialize.utils.adrouter.IAdRouterHandlerDepend
    public final AbsAdRouterHandler LJIJ() {
        return new AbsAdRouterHandler() { // from class: X.0qib
            @Override // com.ss.android.ugc.aweme.commercialize.utils.adrouter.handler.AbsAdRouterHandler
            public final boolean LJII() {
                return true;
            }

            @Override // com.ss.android.ugc.aweme.commercialize.utils.adrouter.handler.AbsAdRouterHandler
            public final String LJI() {
                return AbsAdRouterHandler.LJJL;
            }

            @Override // X.InterfaceC1557670qWo
            public final boolean canHandle() {
                if (CommonAdDataBaseUtils.LJJLJ(LIZLLL())) {
                    return true;
                }
                InterfaceC1564960qiZ interfaceC1564960qiZ = this.LIZIZ.LIZ.LJIILIIL;
                if (interfaceC1564960qiZ != null) {
                    interfaceC1564960qiZ.LIZIZ();
                    return false;
                }
                return false;
            }

            @Override // X.InterfaceC1557670qWo
            public final boolean LIZ() {
                Aweme awemeLIZLLL = LIZLLL();
                if (awemeLIZLLL == null) {
                    return false;
                }
                return SplashAdServices.LJI().getRouter().LIZ(LJFF(), awemeLIZLLL, LIZJ(), LJ(), new InterfaceC934420aJZ() { // from class: X.0qia
                    @Override // X.InterfaceC934420aJZ
                    public final void LIZ() {
                    }

                    @Override // X.InterfaceC934420aJZ
                    public final void LIZJ() {
                        InterfaceC1564960qiZ interfaceC1564960qiZ = this.LIZ.LIZIZ.LIZ.LJIILIIL;
                        if (interfaceC1564960qiZ != null) {
                            interfaceC1564960qiZ.LIZIZ();
                        }
                    }

                    @Override // X.InterfaceC934420aJZ
                    public final void LIZIZ() {
                        C1564980qib c1564980qib = this.LIZ;
                        Function1<? super AbsAdRouterHandler, Unit> function1 = c1564980qib.LIZJ;
                        if (function1 != null) {
                            function1.invoke(c1564980qib);
                        }
                        InterfaceC1564960qiZ interfaceC1564960qiZ = this.LIZ.LIZIZ.LIZ.LJIILIIL;
                        if (interfaceC1564960qiZ != null) {
                            interfaceC1564960qiZ.LIZIZ();
                        }
                    }
                });
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.commercialize.utils.adrouter.IAdRouterHandlerDepend
    public final AbsAdRouterHandler LJIJJ() {
        return new AbsAdRouterHandler() { // from class: X.0qhy
            @Override // com.ss.android.ugc.aweme.commercialize.utils.adrouter.handler.AbsAdRouterHandler
            public final String LJI() {
                return AbsAdRouterHandler.LJJJLL;
            }

            @Override // X.InterfaceC1557670qWo
            public final boolean LIZ() {
                AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(LIZLLL());
                Intrinsics.checkNotNull(awemeRawAdLIZIZ);
                return AbstractC1566370qkq.LJIJJLI(LJFF(), BdpApiUtils.appendToAdParams(awemeRawAdLIZIZ.getMicroAppUrl(), LIZLLL(), this.LIZIZ.LJ.LIZ), false);
            }

            @Override // X.InterfaceC1557670qWo
            public final boolean canHandle() {
                int iLJ = LJ();
                if (iLJ == 7 || iLJ == 8) {
                    IAdLandPageService.Companion.getClass();
                    if (C1550160qKh.LIZ().canShowOnProfile(AwemeRawAdExtensions.LIZIZ(LIZLLL()))) {
                        return true;
                    }
                    return false;
                }
                return false;
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.commercialize.utils.adrouter.IAdRouterHandlerDepend
    public final AbsAdRouterHandler LJJI() {
        return new AbsAdRouterHandler() { // from class: X.0qkl
            @Override // X.InterfaceC1557670qWo
            public final boolean canHandle() {
                return true;
            }

            @Override // com.ss.android.ugc.aweme.commercialize.utils.adrouter.handler.AbsAdRouterHandler
            public final String LJI() {
                return AbsAdRouterHandler.LJIILL;
            }

            @Override // X.InterfaceC1557670qWo
            public final boolean LIZ() {
                ComponentActivity componentActivity;
                InterfaceC1296730jjw interfaceC1296730jjwEs0;
                Aweme awemeLIZLLL = LIZLLL();
                C1558850qYi c1558850qYi = this.LIZIZ.LIZ;
                String str = c1558850qYi.LJIIIZ;
                Function0<Boolean> function0 = c1558850qYi.LJIIZILJ;
                if (function0 != null) {
                    function0.invoke().booleanValue();
                    return true;
                }
                Context contextLJFF = LJFF();
                if (!(contextLJFF instanceof FragmentActivity) || (componentActivity = (ComponentActivity) contextLJFF) == null) {
                    return true;
                }
                C788130Up6.LIZ.getClass();
                IScrollSwitchAbility iScrollSwitchAbility = (IScrollSwitchAbility) C788130Up6.LJFF(IScrollSwitchAbility.class, componentActivity);
                if (iScrollSwitchAbility == null || (interfaceC1296730jjwEs0 = iScrollSwitchAbility.Es0()) == null) {
                    return true;
                }
                interfaceC1296730jjwEs0.c(awemeLIZLLL, str, this.LIZIZ.LIZ.LJIIL);
                return true;
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.commercialize.utils.adrouter.IAdRouterHandlerDepend
    public final AbsAdRouterHandler LJJIFFI() {
        return new WebUrlHandler() { // from class: X.0qWr
            @Override // com.ss.android.ugc.aweme.commercialize.utils.adrouter.handler.AbsAdRouterHandler
            public final void LJIIJ(boolean z, C1554520qRj params) {
                C0YG3 c0yg3LLLLLZL;
                Map<String, Object> adExtraData;
                Intrinsics.checkNotNullParameter(params, "params");
                if (z && params.LIZ.LIZIZ > 0) {
                    IAdLogService iAdLogServiceLJI = AdLogService.LJI();
                    String str = params.LJ.LIZ;
                    String strValueOf = String.valueOf(params.LIZ.LIZIZ);
                    C1558850qYi c1558850qYi = params.LIZ;
                    C19818112Zc c19818112ZcLIZ = iAdLogServiceLJI.LIZ(str, "open_url_h5", strValueOf, c1558850qYi.LIZJ, String.valueOf(c1558850qYi.LIZLLL), null);
                    if (params.LIZ.LJIILJJIL == 3 && (c0yg3LLLLLZL = C1IUN.LIZJ.LLLLLZL()) != null && (adExtraData = c0yg3LLLLLZL.getAdExtraData(String.valueOf(params.LIZ.LIZIZ))) != null) {
                        c19818112ZcLIZ.LIZ(adExtraData);
                    }
                    c19818112ZcLIZ.LIZLLL(params.LJ.LIZIZ, "refer");
                    c19818112ZcLIZ.LJIIIZ();
                }
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.commercialize.utils.adrouter.IAdRouterHandlerDepend
    public final AbsAdRouterHandler LJJII() {
        return new FeedFakeUserLandPageHandler();
    }

    @Override // com.ss.android.ugc.aweme.commercialize.utils.adrouter.IAdRouterHandlerDepend
    public final AbsAdRouterHandler LJJIIZ() {
        return new LynxOpenHandler() { // from class: X.0qWq
            @Override // com.ss.android.ugc.aweme.commercialize.utils.adrouter.handler.AbsAdRouterHandler
            public final void LJIIJ(boolean z, C1554520qRj params) {
                C0YG3 c0yg3LLLLLZL;
                Map<String, Object> adExtraData;
                Intrinsics.checkNotNullParameter(params, "params");
                if (z && params.LIZ.LIZIZ > 0) {
                    IAdLogService iAdLogServiceLJI = AdLogService.LJI();
                    String str = params.LJ.LIZ;
                    String strValueOf = String.valueOf(params.LIZ.LIZIZ);
                    C1558850qYi c1558850qYi = params.LIZ;
                    C19818112Zc c19818112ZcLIZ = iAdLogServiceLJI.LIZ(str, "open_url_h5", strValueOf, c1558850qYi.LIZJ, String.valueOf(c1558850qYi.LIZLLL), null);
                    if (params.LIZ.LJIILJJIL == 3 && (c0yg3LLLLLZL = C1IUN.LIZJ.LLLLLZL()) != null && (adExtraData = c0yg3LLLLLZL.getAdExtraData(String.valueOf(params.LIZ.LIZIZ))) != null) {
                        c19818112ZcLIZ.LIZ(adExtraData);
                    }
                    c19818112ZcLIZ.LIZLLL(params.LJ.LIZIZ, "refer");
                    c19818112ZcLIZ.LJIIIZ();
                }
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.commercialize.utils.adrouter.IAdRouterHandlerDepend
    public final AbsAdRouterHandler LJJIIZI() {
        return new AbsAdRouterHandler() { // from class: X.0qi9
            @Override // com.ss.android.ugc.aweme.commercialize.utils.adrouter.handler.AbsAdRouterHandler
            public final String LJI() {
                return AbsAdRouterHandler.LJJJJZI;
            }

            @Override // X.InterfaceC1557670qWo
            public final boolean LIZ() {
                DmtToast.makeNeutralToast(LJFF(), R.string.__res_0x7f11027b).show();
                return true;
            }

            @Override // X.InterfaceC1557670qWo
            public final boolean canHandle() {
                C21615119bm c21615119bmLIZJ = LIZJ();
                if (c21615119bmLIZJ == null || !c21615119bmLIZJ.isAd() || c21615119bmLIZJ.hasLandPage() || c21615119bmLIZJ.isRealAuthor()) {
                    return false;
                }
                return true;
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.commercialize.utils.adrouter.IAdRouterHandlerDepend
    public final AbsAdRouterHandler LJJIJL() {
        return new AbsAdRouterHandler() { // from class: X.0qjH
            @Override // X.InterfaceC1557670qWo
            public final boolean canHandle() {
                return true;
            }

            @Override // com.ss.android.ugc.aweme.commercialize.utils.adrouter.handler.AbsAdRouterHandler
            public final String LJI() {
                return AbsAdRouterHandler.LJJIZ;
            }

            @Override // X.InterfaceC1557670qWo
            public final boolean LIZ() {
                return CommercializeFeedServiceImpl.LJJJJZI().LJJIJL(LJFF(), LIZLLL(), LJ());
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.commercialize.utils.adrouter.IAdRouterHandlerDepend
    public final AbsAdRouterHandler LJJIZ() {
        return new AbsAdRouterHandler() { // from class: X.0qjA
            @Override // com.ss.android.ugc.aweme.commercialize.utils.adrouter.handler.AbsAdRouterHandler
            public final String LJI() {
                return AbsAdRouterHandler.LJJJZ;
            }

            @Override // X.InterfaceC1557670qWo
            public final boolean LIZ() throws Resources.NotFoundException {
                Bundle bundleLJIILL;
                Aweme awemeLIZLLL = LIZLLL();
                Context contextLJFF = LJFF();
                AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(awemeLIZLLL);
                String webUrl = awemeRawAdLIZIZ.getWebUrl();
                if (!TextUtils.isEmpty(webUrl) && contextLJFF != null) {
                    C196Y c196y = C196Y.LIZIZ;
                    if (c196y.LJIILL(contextLJFF, awemeLIZLLL) == null) {
                        bundleLJIILL = new Bundle();
                    } else {
                        bundleLJIILL = c196y.LJIILL(contextLJFF, awemeLIZLLL);
                    }
                    Resources resources = contextLJFF.getResources();
                    int dimensionPixelSize = resources.getDimensionPixelSize(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(resources, "status_bar_height", "dimen", "android"));
                    if (dimensionPixelSize == 0) {
                        dimensionPixelSize = (int) (ScreenUtils.getScreenHeight(contextLJFF) * 0.030000000000000027d);
                    }
                    FragmentActivity fragmentActivity = (FragmentActivity) contextLJFF;
                    AbsBottomSheetDialogFragment absBottomSheetDialogFragmentLIZ = BottomSheetWebPageServiceImpl.LIZLLL().LIZ(dimensionPixelSize, webUrl, bundleLJIILL, fragmentActivity);
                    if (absBottomSheetDialogFragmentLIZ != null) {
                        absBottomSheetDialogFragmentLIZ.show(fragmentActivity.getSupportFragmentManager(), "");
                        AdLogService.LJI().LJ("homepage_ad", awemeRawAdLIZIZ, "open_url_h5", null).LJIIIZ();
                        return true;
                    }
                    return true;
                }
                return true;
            }

            @Override // X.InterfaceC1557670qWo
            public final boolean canHandle() {
                Aweme awemeLIZLLL;
                AwemeRawAd awemeRawAdLIZIZ;
                if (LIZLLL() == null || AwemeRawAdExtensions.LIZIZ(LIZLLL()) == null || !C19512111Fk.LIZIZ.isFromGeneralSearchOutflow(LJFF()) || ((LJ() != 7 && LJ() != 8) || (awemeLIZLLL = LIZLLL()) == null || (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(awemeLIZLLL)) == null || awemeRawAdLIZIZ.getProfileWithWebview() != 2)) {
                    return false;
                }
                return true;
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.commercialize.utils.adrouter.IAdRouterHandlerDepend
    public final AbsAdRouterHandler LIZIZ() {
        return AdRouterHandlerServiceImpl.LJFF().LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.commercialize.utils.adrouter.IAdRouterHandlerDepend
    public final AbsAdRouterHandler LIZJ() {
        return AdRouterHandlerServiceImpl.LJFF().LIZJ();
    }

    @Override // com.ss.android.ugc.aweme.commercialize.utils.adrouter.IAdRouterHandlerDepend
    public final AbsAdRouterHandler LIZLLL() {
        return AdRouterHandlerServiceImpl.LJFF().LIZLLL();
    }

    public static IAdRouterHandlerDepend LJJJI() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IAdRouterHandlerDepend.class, false);
        if (serviceFromMap != null) {
            return (IAdRouterHandlerDepend) serviceFromMap;
        }
        return LJJJIL();
    }

    @Override // com.ss.android.ugc.aweme.commercialize.utils.adrouter.IAdRouterHandlerDepend
    public final List<AbsAdRouterHandler> LJIIJJI() {
        return CollectionsKt__CollectionsKt.mutableListOf(new AbsAdRouterHandler() { // from class: X.0qi3
            @Override // com.ss.android.ugc.aweme.commercialize.utils.adrouter.handler.AbsAdRouterHandler
            public final String LJI() {
                return AbsAdRouterHandler.LJIIJ;
            }

            @Override // X.InterfaceC1557670qWo
            public final boolean LIZ() {
                if (C1564560qhv.LJIILJJIL(CommonAdDataBaseUtils.LJIIZILJ(LIZLLL()))) {
                    EventBusWrapper.post(new C1565510qjS(LIZLLL(), LJ()));
                    return true;
                }
                return true;
            }

            @Override // X.InterfaceC1557670qWo
            public final boolean canHandle() {
                if (LJ() != 2 && LJ() != 6 && LJ() != 3 && LJ() != 8 && LJ() != 45 && LJ() != 44 && LJ() != 67 && LJ() != 69 && LJ() != 68) {
                    return false;
                }
                return true;
            }
        }, new AbsAdRouterHandler() { // from class: X.0qi8
            @Override // com.ss.android.ugc.aweme.commercialize.utils.adrouter.handler.AbsAdRouterHandler
            public final String LJI() {
                return AbsAdRouterHandler.LJJJIL;
            }

            @Override // X.InterfaceC1557670qWo
            public final boolean LIZ() {
                C1672030tVG.LIZIZ(LJFF(), null, true);
                return true;
            }

            @Override // X.InterfaceC1557670qWo
            public final boolean canHandle() {
                C21615119bm c21615119bmLIZJ;
                if (LJ() == 70 || !AdRouterHandlerDepend.INSTANCE.LIZ(this.LIZIZ.LIZ.LIZ) || ((c21615119bmLIZJ = LIZJ()) != null && c21615119bmLIZJ.hasOpenUrl())) {
                    return false;
                }
                LIZLLL();
                return true;
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.commercialize.utils.adrouter.IAdRouterHandlerDepend
    public final String LJIL() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("snssdk");
        sb.append(C1271920j5v.LIZ);
        return StringBuilderCache.release(sb);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.utils.adrouter.IAdRouterHandlerDepend
    public final List<AbsAdRouterHandler> LJIJJLI() {
        return CollectionsKt__CollectionsKt.mutableListOf(new AbsAdRouterHandler() { // from class: X.0qi4
            public CardStruct LJJLIIIJJI;

            @Override // com.ss.android.ugc.aweme.commercialize.utils.adrouter.handler.AbsAdRouterHandler
            public final String LJI() {
                return AbsAdRouterHandler.LJJJLIIL;
            }

            @Override // X.InterfaceC1557670qWo
            public final boolean canHandle() {
                CardStruct cardStructLJIJ = CommonAdDataBaseUtils.LJIJ(LIZLLL());
                this.LJJLIIIJJI = cardStructLJIJ;
                return C1564560qhv.LJIILIIL(cardStructLJIJ);
            }

            @Override // X.InterfaceC1557670qWo
            public final boolean LIZ() {
                if (C1564560qhv.LJIILIIL(this.LJJLIIIJJI)) {
                    EventBusWrapper.post(new C1564750qiE(LIZLLL(), LJ()));
                    return true;
                }
                return false;
            }
        }, AdRouterHandlerServiceImpl.LJFF().LJ(), new AbsAdRouterHandler() { // from class: X.0qks
            @Override // com.ss.android.ugc.aweme.commercialize.utils.adrouter.handler.AbsAdRouterHandler
            public final String LJI() {
                return AbsAdRouterHandler.LJJJ;
            }

            @Override // X.InterfaceC1557670qWo
            public final boolean canHandle() {
                Aweme awemeLIZLLL = LIZLLL();
                if (awemeLIZLLL == null || !awemeLIZLLL.isAd()) {
                    return false;
                }
                return true;
            }

            @Override // X.InterfaceC1557670qWo
            public final boolean LIZ() {
                String phoneKey = null;
                if (CommonAdDataBaseUtils.LJJJJLL(LIZLLL())) {
                    IEnterpriseService iEnterpriseServiceLJJJJLL = EnterpriseServiceImpl.LJJJJLL();
                    Context contextLJFF = LJFF();
                    Intrinsics.checkNotNull(contextLJFF, "null cannot be cast to non-null type android.app.Activity");
                    iEnterpriseServiceLJJJJLL.LJJJJI((Activity) contextLJFF, AbstractC1566370qkq.LJI(LIZLLL()), AnonymousClass1980.LJIIJ(LJ()), null);
                    return true;
                }
                AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(LIZLLL());
                if (awemeRawAdLIZIZ != null) {
                    phoneKey = awemeRawAdLIZIZ.getPhoneKey();
                }
                if (!TextUtils.isEmpty(phoneKey) && (LJFF() instanceof Activity)) {
                    String strLJIIJ = AnonymousClass1980.LJIIJ(LJ());
                    String str = SmartPhoneSDKHelper.LIZ;
                    SmartPhoneSDKHelper smartPhoneSDKHelper = AnonymousClass1199.LIZ;
                    Context contextLJFF2 = LJFF();
                    Intrinsics.checkNotNull(contextLJFF2, "null cannot be cast to non-null type android.app.Activity");
                    Aweme awemeLIZLLL = LIZLLL();
                    smartPhoneSDKHelper.getClass();
                    SmartPhoneSDKHelper.LIZ((Activity) contextLJFF2, awemeLIZLLL, strLJIIJ);
                    return true;
                }
                AbstractC1566370qkq.LJIILIIL(LJFF(), LIZLLL());
                return true;
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.commercialize.utils.adrouter.IAdRouterHandlerDepend
    public final List<AbsAdRouterHandler> LJJIII() {
        return CollectionsKt__CollectionsKt.mutableListOf(new C1565220qiz(), new AbsAdRouterHandler() { // from class: X.0qi5
            public CardStruct LJJLIIIJJI;

            @Override // com.ss.android.ugc.aweme.commercialize.utils.adrouter.handler.AbsAdRouterHandler
            public final String LJI() {
                return AbsAdRouterHandler.LJJJLIIL;
            }

            @Override // X.InterfaceC1557670qWo
            public final boolean LIZ() {
                if (C1564560qhv.LJIILIIL(this.LJJLIIIJJI)) {
                    EventBusWrapper.post(new C1564750qiE(LIZLLL(), 79));
                    return true;
                }
                return false;
            }

            @Override // X.InterfaceC1557670qWo
            public final boolean canHandle() {
                C1558850qYi c1558850qYi = this.LIZIZ.LIZ;
                if (!c1558850qYi.LJIJ && Intrinsics.areEqual(c1558850qYi.LJ, "dial")) {
                    String str = this.LIZIZ.LJ.LIZIZ;
                    int iHashCode = str.hashCode();
                    if (iHashCode != -1377687758) {
                        if (iHashCode == -948124725) {
                        }
                    } else if (!str.equals("button")) {
                        return false;
                    }
                    CardStruct cardStructLJIJ = CommonAdDataBaseUtils.LJIJ(LIZLLL());
                    this.LJJLIIIJJI = cardStructLJIJ;
                    return C1564560qhv.LJIILIIL(cardStructLJIJ);
                }
                return false;
            }
        }, AdRouterHandlerServiceImpl.LJFF().LIZ(), new AbsAdRouterHandler() { // from class: X.0qi6
            @Override // com.ss.android.ugc.aweme.commercialize.utils.adrouter.handler.AbsAdRouterHandler
            public final String LJI() {
                return AbsAdRouterHandler.LJIIJJI;
            }

            @Override // X.InterfaceC1557670qWo
            public final boolean LIZ() {
                AwemeRawAd awemeRawAdLIZIZ;
                AwemeRawAd awemeRawAdLIZIZ2;
                Aweme awemeLIZLLL = LIZLLL();
                if (awemeLIZLLL == null || (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(awemeLIZLLL)) == null) {
                    return false;
                }
                awemeRawAdLIZIZ.setUseOrdinaryWeb(true);
                if (!awemeLIZLLL.isAd()) {
                    return false;
                }
                if (Intrinsics.areEqual(this.LIZIZ.LIZ.LJ, "counsel")) {
                    String privateLetterUrl = awemeRawAdLIZIZ.getPrivateLetterUrl();
                    if (privateLetterUrl != null && privateLetterUrl.length() != 0 && C116Q.LIZIZ(0, LJFF(), awemeLIZLLL, true, false)) {
                        return true;
                    }
                    IAdContainerService iAdContainerServiceLIZ = AdContainerServiceProvider.LIZ();
                    C1554290qRM c1554290qRM = new C1554290qRM();
                    c1554290qRM.LIZ = LJFF();
                    c1554290qRM.LJIIIIZZ = awemeLIZLLL;
                    if (awemeLIZLLL.isAd() && (awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(awemeLIZLLL)) != null) {
                        awemeRawAdLIZIZ2.getUseOrdinaryWeb();
                    }
                    c1554290qRM.LJ = true;
                    c1554290qRM.LJI = false;
                    c1554290qRM.LJIIIZ = awemeRawAdLIZIZ.getConsultUrl();
                    c1554290qRM.LIZIZ = awemeRawAdLIZIZ.getWebTitle();
                    if (!iAdContainerServiceLIZ.LJIILIIL(c1554290qRM.LIZ())) {
                        return false;
                    }
                    return true;
                }
                AbstractC1566370qkq.LIZJ(LJFF(), awemeLIZLLL, LJ());
                IAdLogService iAdLogServiceLJI = AdLogService.LJI();
                C1554520qRj c1554520qRj = this.LIZIZ;
                String str = c1554520qRj.LJ.LIZ;
                String strValueOf = String.valueOf(c1554520qRj.LIZ.LIZIZ);
                C1558850qYi c1558850qYi = this.LIZIZ.LIZ;
                C19818112Zc c19818112ZcLIZ = iAdLogServiceLJI.LIZ(str, "click_call", strValueOf, c1558850qYi.LIZJ, String.valueOf(c1558850qYi.LIZLLL), null);
                c19818112ZcLIZ.LIZLLL(this.LIZIZ.LJ.LIZIZ, "refer");
                c19818112ZcLIZ.LJIIIZ();
                return true;
            }

            /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
            @Override // X.InterfaceC1557670qWo
            public final boolean canHandle() {
                if (Intrinsics.areEqual(this.LIZIZ.LIZ.LJ, "dial")) {
                    String str = this.LIZIZ.LJ.LIZIZ;
                    int iHashCode = str.hashCode();
                    if (iHashCode != -1377687758) {
                        if (iHashCode != -948124725) {
                            if (iHashCode == -345662878 && str.equals("bg_more_button")) {
                                return true;
                            }
                        } else if (str.equals("bt_structure_button")) {
                            return true;
                        }
                    } else if (str.equals("button")) {
                        return true;
                    }
                }
                if (Intrinsics.areEqual(this.LIZIZ.LIZ.LJ, "counsel")) {
                    String str2 = this.LIZIZ.LJ.LIZIZ;
                    switch (str2.hashCode()) {
                        case -1377687758:
                            if (str2.equals("button")) {
                                return true;
                            }
                            break;
                        case -948124725:
                            if (str2.equals("bt_structure_button")) {
                                return true;
                            }
                            break;
                        case -899521331:
                            if (str2.equals("other_structure_button")) {
                                return true;
                            }
                            break;
                        case -345662878:
                            if (str2.equals("bg_more_button")) {
                                return true;
                            }
                            break;
                        case 957829685:
                            if (str2.equals("counsel")) {
                                return true;
                            }
                            break;
                    }
                }
                Lazy lazy = SearchAdConsultExperiment.LIZ;
                if (SearchAdConsultExperiment.LIZ(LIZLLL(), this.LIZIZ.LJ.LIZIZ)) {
                    return true;
                }
                return false;
            }
        }, new AbsAdRouterHandler() { // from class: X.0qku
            @Override // com.ss.android.ugc.aweme.commercialize.utils.adrouter.handler.AbsAdRouterHandler
            public final String LJI() {
                return AbsAdRouterHandler.LJJLIIIJILLIZJL;
            }

            @Override // X.InterfaceC1557670qWo
            public final boolean LIZ() {
                Aweme awemeLIZLLL = LIZLLL();
                if (awemeLIZLLL != null) {
                    SearchAdDataService.LJI().LIZ(awemeLIZLLL);
                    return true;
                }
                return true;
            }

            @Override // X.InterfaceC1557670qWo
            public final boolean canHandle() {
                Aweme awemeLIZLLL;
                AwemeRawAd awemeRawAdLIZIZ;
                AdEventData adEventData;
                if (C193I.LJIIJJI(this.LIZIZ.LIZ.LJIIJ) && (awemeLIZLLL = LIZLLL()) != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(awemeLIZLLL)) != null && (adEventData = awemeRawAdLIZIZ.getAdEventData()) != null && adEventData.getQponInfo() != null) {
                    return true;
                }
                return false;
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.commercialize.utils.adrouter.IAdRouterHandlerDepend
    public final List<AbsAdRouterHandler> LJJ() {
        return CollectionsKt__CollectionsKt.mutableListOf(new AbsAdRouterHandler() { // from class: X.0qi0
            public ImageProductData LJJLIIIJJI;

            @Override // com.ss.android.ugc.aweme.commercialize.utils.adrouter.handler.AbsAdRouterHandler
            public final String LJI() {
                return AbsAdRouterHandler.LJJJJJ;
            }

            @Override // X.InterfaceC1557670qWo
            public final boolean LIZ() {
                String strLIZJ;
                ImageProductData imageProductData = this.LJJLIIIJJI;
                if (imageProductData != null && (strLIZJ = imageProductData.LIZJ()) != null && StringUtilsKt.isNonNullOrEmpty(strLIZJ)) {
                    C1554600qRr c1554600qRr = this.LIZIZ.LIZJ;
                    c1554600qRr.getClass();
                    c1554600qRr.LIZ = strLIZJ;
                    return false;
                }
                return false;
            }

            @Override // X.InterfaceC1557670qWo
            public final boolean canHandle() {
                ImageProductData imageProductDataLJJ = CommonAdDataBaseUtils.LJJ(C1672940tWj.LIZ, LIZLLL());
                this.LJJLIIIJJI = imageProductDataLJJ;
                if (imageProductDataLJJ != null) {
                    return true;
                }
                return false;
            }
        }, new AbsAdRouterHandler() { // from class: X.0qi1
            @Override // X.InterfaceC1557670qWo
            public final boolean canHandle() {
                return true;
            }

            @Override // com.ss.android.ugc.aweme.commercialize.utils.adrouter.handler.AbsAdRouterHandler
            public final String LJI() {
                return AbsAdRouterHandler.LJJJJIZL;
            }

            @Override // X.InterfaceC1557670qWo
            public final boolean LIZ() {
                if (AwemeRawAdExtensions.LIZIZ(LIZLLL()) == null) {
                    return false;
                }
                int iLJ = LJ();
                Lazy lazy = SearchAdConsultExperiment.LIZ;
                boolean zLIZ = SearchAdConsultExperiment.LIZ(LIZLLL(), Integer.valueOf(iLJ));
                return C116Q.LIZ(iLJ, LJFF(), LIZLLL(), zLIZ, false);
            }
        }, new AbsAdRouterHandler() { // from class: X.0qWH
            @Override // com.ss.android.ugc.aweme.commercialize.utils.adrouter.handler.AbsAdRouterHandler
            public final String LJI() {
                return AbsAdRouterHandler.LJJJJI;
            }

            @Override // X.InterfaceC1557670qWo
            public final boolean canHandle() {
                int iLJ = LJ();
                if (7 != iLJ && 8 != iLJ) {
                    return false;
                }
                return true;
            }

            @Override // X.InterfaceC1557670qWo
            public final boolean LIZ() {
                Object objCreateFailure;
                try {
                    objCreateFailure = Uri.parse(this.LIZIZ.LIZJ.LIZ).getQueryParameter("source_btm_token");
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com1.ut.ro.goo46", "doh", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                Context contextLJFF = LJFF();
                Aweme awemeLIZLLL = LIZLLL();
                if (Result.m1872isFailureimpl(objCreateFailure)) {
                    objCreateFailure = null;
                }
                return AbstractC1566370qkq.LJJ(contextLJFF, awemeLIZLLL, false, (String) objCreateFailure);
            }
        }, new AbsAdRouterHandler() { // from class: X.0qiM
            @Override // com.ss.android.ugc.aweme.commercialize.utils.adrouter.handler.AbsAdRouterHandler
            public final String LJI() {
                return AbsAdRouterHandler.LJJJJJL;
            }

            @Override // X.InterfaceC1557670qWo
            public final boolean canHandle() {
                Aweme awemeLIZLLL = LIZLLL();
                if (awemeLIZLLL == null || !awemeLIZLLL.isAd()) {
                    return false;
                }
                return true;
            }

            @Override // X.InterfaceC1557670qWo
            public final boolean LIZ() throws NumberFormatException {
                long j;
                String strLJIIIIZZ = LJIIIIZZ();
                Aweme awemeLIZLLL = LIZLLL();
                Uri uriLJIIIZ = LJIIIZ();
                if (C928880aAd.LIZ.LIZIZ() != null && AwemeRawAdExtensions.LIZIZ(awemeLIZLLL) != null) {
                    String liveActionExtra = AwemeRawAdExtensions.LIZIZ(awemeLIZLLL).getLiveActionExtra();
                    if (awemeLIZLLL.getAuthor() != null && awemeLIZLLL.getAuthor().isLive()) {
                        j = awemeLIZLLL.getAuthor().roomId;
                    } else if (!TextUtils.isEmpty(strLJIIIIZZ) && AbstractC1566370qkq.LJIIJJI(strLJIIIIZZ) && uriLJIIIZ.getQueryParameter("room_id") != null && !TextUtils.isEmpty(uriLJIIIZ.getQueryParameter("room_id"))) {
                        try {
                            j = Long.parseLong(uriLJIIIZ.getQueryParameter("room_id"));
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.ut.ado", "hlivadopur", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    } else {
                        j = 0;
                    }
                    if (!TextUtils.isEmpty(liveActionExtra)) {
                        AwemeRawAdExtensions.LIZIZ(awemeLIZLLL).setAcitonExtra(liveActionExtra);
                    }
                    if (j != 0) {
                        C928880aAd.LIZ.LIZIZ().putFeedRawAdStr(j, GsonProtectorUtils.toJson(C19779812Kj.LIZ.LIZ().getGson(), AwemeRawAdExtensions.LIZIZ(awemeLIZLLL)));
                        return false;
                    }
                    return false;
                }
                return false;
            }
        }, new AbsAdRouterHandler() { // from class: X.0qi2
            @Override // com.ss.android.ugc.aweme.commercialize.utils.adrouter.handler.AbsAdRouterHandler
            public final String LJI() {
                return AbsAdRouterHandler.LJJJJLI;
            }

            @Override // X.InterfaceC1557670qWo
            public final boolean LIZ() {
                AwemeAdData awemeAdData;
                String imOpenUrl;
                AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(LIZLLL());
                if (awemeRawAdLIZIZ != null && (awemeAdData = awemeRawAdLIZIZ.adData) != null && (imOpenUrl = awemeAdData.getImOpenUrl()) != null && !C1020003s3.LIZIZ(imOpenUrl)) {
                    if (AdRouterHandlerDepend.INSTANCE.LJJIL(LJ(), LJFF(), LIZLLL())) {
                        return true;
                    }
                    return false;
                }
                return false;
            }

            @Override // X.InterfaceC1557670qWo
            public final boolean canHandle() {
                AwemeAdData awemeAdData;
                String imOpenUrl;
                AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(LIZLLL());
                if (awemeRawAdLIZIZ == null || (awemeAdData = awemeRawAdLIZIZ.adData) == null || (imOpenUrl = awemeAdData.getImOpenUrl()) == null || C1020003s3.LIZIZ(imOpenUrl)) {
                    return false;
                }
                if (LJ() != 2 && LJ() != 38 && LJ() != 45) {
                    return false;
                }
                return true;
            }
        }, new AdClueFormHandler(), new AbsAdRouterHandler() { // from class: X.0qiL
            @Override // com.ss.android.ugc.aweme.commercialize.utils.adrouter.handler.AbsAdRouterHandler
            public final String LJI() {
                return AbsAdRouterHandler.LJJJJL;
            }

            @Override // X.InterfaceC1557670qWo
            public final boolean canHandle() {
                return AbstractC1566370qkq.LJIIJJI(LJIIIIZZ());
            }

            @Override // X.InterfaceC1557670qWo
            public final boolean LIZ() throws JSONException {
                AwemeAdData awemeAdData;
                Aweme awemeLIZLLL = LIZLLL();
                String strLJIIIIZZ = LJIIIIZZ();
                if (awemeLIZLLL == null) {
                    strLJIIIIZZ = LJIIIIZZ();
                    C1558850qYi c1558850qYi = this.LIZIZ.LIZ;
                    long j = c1558850qYi.LIZIZ;
                    String str = c1558850qYi.LIZJ;
                    if (!((Boolean) DisableSplashLiveAdParamSettings.LIZ.getValue()).booleanValue() && AbstractC1566370qkq.LJIIJJI(strLJIIIIZZ) && j != 0 && str != null && !str.isEmpty()) {
                        try {
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("creative_id", j);
                            jSONObject.put("ad_id", 0);
                            jSONObject.put("log_extra", new JSONObject(str));
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put("ad_log_extra_map", jSONObject);
                            strLJIIIIZZ = Uri.parse(strLJIIIIZZ).buildUpon().appendQueryParameter("live_ads_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2)).build().toString();
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.ut.ado", "hspadlivur", "java/lang/Exception", ProfileManager.VERSION);
                            EnsureManager.ensureNotReachHere(e);
                        }
                    }
                    Intrinsics.checkNotNullExpressionValue(strLJIIIIZZ, "handleSplashAdLiveUrl(...)");
                } else if (AwemeRawAdExtensions.LIZIZ(awemeLIZLLL) != null) {
                    Uri uriLJIIIZ = LJIIIZ();
                    Intrinsics.checkNotNullExpressionValue(uriLJIIIZ, "<get-uri>(...)");
                    Uri uriLJ = C928910aAg.LJ(uriLJIIIZ, awemeLIZLLL, LJ());
                    AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(awemeLIZLLL);
                    if (awemeRawAdLIZIZ != null && (awemeAdData = awemeRawAdLIZIZ.adData) != null && Intrinsics.areEqual(awemeAdData.getEnableClue303AutoOpen(), Boolean.TRUE) && (LJ() == 2 || LJ() == 45)) {
                        JSONObject jSONObject3 = new JSONObject();
                        jSONObject3.put("auto_open_windmill_page", true);
                        uriLJ = uriLJ.buildUpon().appendQueryParameter("live_ads_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject3)).build();
                        Intrinsics.checkNotNullExpressionValue(uriLJ, "build(...)");
                    }
                    strLJIIIIZZ = uriLJ.toString();
                    if (AbstractC1566370qkq.LJIIJJI(strLJIIIIZZ) && !TextUtils.isEmpty(strLJIIIIZZ)) {
                        try {
                            Uri uriBuild = Uri.parse(strLJIIIIZZ);
                            String queryParameter = uriBuild.getQueryParameter("event_type");
                            String queryParameter2 = uriBuild.getQueryParameter("enter_from_merge");
                            if (!TextUtils.isEmpty(queryParameter)) {
                                uriBuild = AbstractC1566370qkq.LJJIIJZLJL(uriBuild, "enter_from_merge", queryParameter);
                            }
                            if (uriBuild.getQueryParameter("enter_from_ad_type") == null && !TextUtils.isEmpty(queryParameter)) {
                                uriBuild = uriBuild.buildUpon().appendQueryParameter("enter_from_ad_type", queryParameter2).build();
                            }
                            strLJIIIIZZ = uriBuild.toString();
                        } catch (Exception e2) {
                            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.com1.ut.ado", "repenfmerifnee", "java/lang/Exception", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                        }
                    }
                    Intrinsics.checkNotNullExpressionValue(strLJIIIIZZ, "replaceEnterFromMergeIfNeed(...)");
                }
                return C215288197b.LIZIZ.startAdsAppActivity(LJFF(), strLJIIIIZZ);
            }
        }, new C1565190qiw());
    }

    @Override // com.ss.android.ugc.aweme.commercialize.utils.adrouter.IAdRouterHandlerDepend
    public final boolean LIZ(Aweme aweme) {
        return C1565710qjm.LIZ(aweme);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.utils.adrouter.IAdRouterHandlerDepend
    public final AbsAdRouterHandler LJ(final Function1<? super Boolean, Unit> function1) {
        return new C1556630qV8() { // from class: X.0qVA
            @Override // com.ss.android.ugc.aweme.commercialize.utils.adrouter.handler.AbsAdRouterHandler
            public final void LJIIJ(boolean z, C1554520qRj params) {
                Intrinsics.checkNotNullParameter(params, "params");
                Function1<Boolean, Unit> function12 = function1;
                if (function12 != null) {
                    function12.invoke(Boolean.valueOf(z));
                }
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.commercialize.utils.adrouter.IAdRouterHandlerDepend
    public final AbsAdRouterHandler LJIIIZ(final Function1<? super Boolean, Unit> function1) {
        return new WebUrlHandler() { // from class: X.0qWm
            @Override // com.ss.android.ugc.aweme.commercialize.utils.adrouter.handler.AbsAdRouterHandler
            public final void LJIIJ(boolean z, C1554520qRj params) {
                Intrinsics.checkNotNullParameter(params, "params");
                Function1<Boolean, Unit> function12 = function1;
                if (function12 != null) {
                    function12.invoke(Boolean.valueOf(z));
                }
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.commercialize.utils.adrouter.IAdRouterHandlerDepend
    public final AbsAdRouterHandler LJIILL(final Function1<? super Boolean, Unit> function1) {
        return new DefaultWebUrlHandler() { // from class: X.0qWp
            @Override // com.ss.android.ugc.aweme.commercialize.utils.adrouter.handler.AbsAdRouterHandler
            public final void LJIIJ(boolean z, C1554520qRj params) {
                Intrinsics.checkNotNullParameter(params, "params");
                Function1<Boolean, Unit> function12 = function1;
                if (function12 != null) {
                    function12.invoke(Boolean.valueOf(z));
                }
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.commercialize.utils.adrouter.IAdRouterHandlerDepend
    public final void LJJIIJ(String openUrl) {
        Intrinsics.checkNotNullParameter(openUrl, "openUrl");
        C1672030tVG.LIZJ(openUrl);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.utils.adrouter.IAdRouterHandlerDepend
    public final boolean LJJIJIL(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        if (!AbstractC1566370qkq.LJIIJ(Uri.parse(str).getScheme().toLowerCase(Locale.getDefault()))) {
            String lowerCase = str.toLowerCase(Locale.getDefault());
            if (TextUtils.isEmpty(lowerCase) || !lowerCase.startsWith("aweme://")) {
                return false;
            }
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.utils.adrouter.IAdRouterHandlerDepend
    public final void LJIIJ(Aweme aweme) {
        String string;
        String queryParameter;
        if (aweme.isAd() && !TextUtils.isEmpty(AwemeRawAdExtensions.LIZIZ(aweme).getOpenUrl())) {
            try {
                Uri uriLJJIIJ = AbstractC1566370qkq.LJJIIJ(Uri.parse(AwemeRawAdExtensions.LIZIZ(aweme).getOpenUrl()), "event_type");
                try {
                    queryParameter = uriLJJIIJ.getQueryParameter("need_manual_clear_ec_params");
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.ut.ado", "isneeman1cleecp", "java/lang/Exception", ProfileManager.VERSION);
                }
                if (!TextUtils.isEmpty(queryParameter)) {
                    if (TextUtils.equals(ProfileManager.VERSION, queryParameter)) {
                        uriLJJIIJ = AbstractC1566370qkq.LJJIIJ(AbstractC1566370qkq.LJJIIJ(uriLJJIIJ, "ecom_live_params"), "pop_type");
                    }
                    if (uriLJJIIJ == null) {
                        string = "";
                    }
                    AwemeRawAdExtensions.LIZIZ(aweme).setOpenUrl(string);
                }
                string = uriLJJIIJ.toString();
                AwemeRawAdExtensions.LIZIZ(aweme).setOpenUrl(string);
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.com1.ut.ado", "remecpandlivslabl", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.commercialize.utils.adrouter.IAdRouterHandlerDepend
    public final void LJIILJJIL(Aweme aweme) {
        if (aweme.isAd() && !TextUtils.isEmpty(AwemeRawAdExtensions.LIZIZ(aweme).getOpenUrl())) {
            try {
                AwemeRawAdExtensions.LIZIZ(aweme).setOpenUrl(AbstractC1566370qkq.LJJIIJ(Uri.parse(AwemeRawAdExtensions.LIZIZ(aweme).getOpenUrl()), "live_ad_national_task_schema").toString());
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.ut.ado", "remnat2opscwhexiro", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:107:0x01e2  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x01e4  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x01ea  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0211  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0292  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x031f A[Catch: Exception -> 0x04bf, TryCatch #8 {Exception -> 0x04bf, blocks: (B:189:0x0324, B:188:0x031f, B:185:0x0316, B:181:0x0302, B:183:0x030a, B:179:0x02fc), top: B:270:0x02e7, inners: #6, #14 }] */
    /* JADX WARN: Removed duplicated region for block: B:237:0x04de  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x04e9  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x0504  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x0528  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x052e  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x01bf A[EDGE_INSN: B:98:0x01bf->B:74:0x0145 BREAK  A[LOOP:1: B:93:0x01aa->B:96:0x01b4]] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01c1  */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v10 */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Type inference failed for: r13v5 */
    /* JADX WARN: Type inference failed for: r13v6, types: [org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r13v7, types: [org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r13v8, types: [org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r13v9 */
    @Override // com.ss.android.ugc.aweme.commercialize.utils.adrouter.IAdRouterHandlerDepend
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String LJJIJLIJ(X.C1558860qYj r33) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1333
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commercialize.depend.AdRouterHandlerDependImpl.LJJIJLIJ(X.0qYj):java.lang.String");
    }

    @Override // com.ss.android.ugc.aweme.commercialize.utils.adrouter.IAdRouterHandlerDepend
    public final String LJJIJIIJIL(Aweme aweme, String str) {
        return AbstractC1566370qkq.LJII(aweme, str);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.utils.adrouter.IAdRouterHandlerDepend
    public final boolean startAdsAppActivity(Context context, String str) {
        return C215288197b.LIZIZ.startAdsAppActivity(context, str);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.utils.adrouter.IAdRouterHandlerDepend
    public final String LJI(Aweme aweme, String str) {
        if (aweme != null && !TextUtils.isEmpty(aweme.getAid())) {
            Uri uriBuild = Uri.parse(str);
            String aid = aweme.getAid();
            if (aid != null && uriBuild.getQueryParameter("source_aid") == null) {
                uriBuild = uriBuild.buildUpon().appendQueryParameter("source_aid", aid).build();
            }
            return uriBuild.toString();
        }
        return str;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.utils.adrouter.IAdRouterHandlerDepend
    public final String LJIIIIZZ(String str, String str2) {
        if (NetworkUtils.LIZJ(str) && str2 != null && !str2.isEmpty() && !C237100p4.LIZ() && str != null && !str.isEmpty() && str.contains("/mix_page/")) {
            return Uri.parse(str).buildUpon().appendQueryParameter("from_ad_cid", str2).build().toString();
        }
        return str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.commercialize.utils.adrouter.IAdRouterHandlerDepend
    public final boolean LJIJI(C1554520qRj params, Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(params, "params");
        IAdLandPageService.Companion.getClass();
        IAdLandPageService iAdLandPageServiceLIZ = C1550160qKh.LIZ();
        C1556130qUK c1556130qUK = new C1556130qUK();
        c1556130qUK.LIZ(new ALambdaS504S0200000_31(params, activity, 64));
        iAdLandPageServiceLIZ.initAdLightWebPageView(activity, (C1556020qU9) c1556130qUK.LIZ);
        return C1550160qKh.LIZ().showAdLightWebPageView(activity, null, null);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.utils.adrouter.IAdRouterHandlerDepend
    public final boolean open(Context context, String openUrl) {
        Activity activity;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(openUrl, "openUrl");
        if ((context instanceof Activity) && (activity = (Activity) context) != null) {
            C2249061Cth.LIZLLL();
            return C2249061Cth.LJFF.LJI(activity, openUrl);
        }
        C2249061Cth.LIZLLL();
        return C2249061Cth.LJFF.LJIIJJI(null, openUrl);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.utils.adrouter.IAdRouterHandlerDepend
    public final boolean LJJIIJZLJL(C1554520qRj params, Context context) {
        AwemeRawAd awemeRawAdLIZIZ;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        Aweme aweme = params.LIZ.LIZ;
        String aid = null;
        if (aweme != null) {
            awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
        } else {
            awemeRawAdLIZIZ = null;
        }
        C1552910qP8 c1552910qP8 = new C1552910qP8();
        c1552910qP8.LIZ = context;
        c1552910qP8.LIZIZ = awemeRawAdLIZIZ;
        C1558850qYi c1558850qYi = params.LIZ;
        c1552910qP8.LIZLLL = c1558850qYi.LJI;
        Aweme aweme2 = c1558850qYi.LIZ;
        if (aweme2 != null) {
            aid = aweme2.getAid();
        }
        c1552910qP8.LJII = aid;
        C1554320qRP c1554320qRP = params.LIZIZ;
        c1552910qP8.LJ = c1554320qRP.LIZ;
        c1552910qP8.LJFF = c1554320qRP.LIZIZ;
        c1552910qP8.LJIIIZ = params.LJIIJ;
        if (c1552910qP8.LIZ != null && c1552910qP8.LIZIZ != null) {
            IAwemeService iAwemeServiceLJIJI = AwemeService.LJIJI();
            iAwemeServiceLJIJI.LJI(aid);
            iAwemeServiceLJIJI.getAwemeById(aid);
            int i = c1552910qP8.LIZLLL;
            if ((i != 7 && i != 8) || !AbstractC1566370qkq.LJIL(c1552910qP8)) {
                Context context2 = c1552910qP8.LIZ;
                if (context2 != null && c1552910qP8.LIZIZ != null) {
                    c1552910qP8.LJI = true;
                    if ((context2 instanceof Activity) && IAdLandPageService.CC.get().canShowOnFeed(c1552910qP8.LIZIZ, c1552910qP8.LJ) && IAdLandPageService.CC.get().showAdPopUpWeb(c1552910qP8.LIZ())) {
                        EventBusWrapper.post(new C959360axn());
                    }
                }
            }
            C1564600qhz c1564600qhz = params.LJIIJ;
            if (c1564600qhz != null && c1564600qhz.LIZLLL == 0) {
                c1564600qhz.LIZLLL = 1;
                c1564600qhz.LIZJ.postDelayed(new RunnableC1555840qTr(c1564600qhz.LJ), c1564600qhz.LIZIZ);
            }
            return true;
        }
        C1558850qYi c1558850qYi2 = params.LIZ;
        if (!AbstractC1566370qkq.LJIIZILJ(context, c1558850qYi2.LIZ, c1558850qYi2.LJI)) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.utils.adrouter.IAdRouterHandlerDepend
    public final boolean LJJIL(int i, Context context, Aweme aweme) {
        return C116Q.LIZIZ(i, context, aweme, false, true);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.utils.adrouter.IAdRouterHandlerDepend
    public final String handleQianchuanGoodsDetailOpenUrl(String str, String str2, String str3) {
        return AbstractC1566370qkq.LJIIIIZZ(str, str2, str3);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.utils.adrouter.IAdRouterHandlerDepend
    public final void LJJIJ(Context context, JSONObject params, final InterfaceC1565110qio iReturn) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        ContextProviderFactory contextProviderFactory = new ContextProviderFactory();
        contextProviderFactory.registerHolder(Context.class, context);
        new C1555280qSx(contextProviderFactory).handle(params, new InterfaceC537170KvI() { // from class: X.0qiA
            @Override // X.InterfaceC537170KvI
            public final void onRawSuccess(JSONObject jSONObject) {
                iReturn.onRawSuccess(jSONObject);
            }

            @Override // X.InterfaceC537170KvI
            public final void onSuccess(Object obj) {
                iReturn.onSuccess(obj);
            }

            @Override // X.InterfaceC537170KvI
            public final void onFailed(int i, String str) {
                iReturn.onFailed(i, str);
            }

            @Override // X.InterfaceC537170KvI
            public final void onFailed(int i, String str, Object obj) {
                iReturn.onFailed(i, str, obj);
            }

            @Override // X.InterfaceC537170KvI
            public final void onSuccess(Object obj, int i, String str) {
                iReturn.onSuccess(obj, i, str);
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.commercialize.utils.adrouter.IAdRouterHandlerDepend
    public final boolean LJJJ(Context context, Bundle bundle, String openUrl) {
        Activity activity;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(openUrl, "openUrl");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        if ((context instanceof Activity) && (activity = (Activity) context) != null) {
            C2249061Cth.LIZLLL();
            C2249061Cth c2249061Cth = C2249061Cth.LJFF;
            c2249061Cth.getClass();
            RouterSyncSecuidLancet.LIZIZ().LIZ(openUrl);
            return c2249061Cth.LJII(activity, openUrl, new AObjectS66S1200000_31(activity, bundle, openUrl, 2));
        }
        C2249061Cth.LIZLLL();
        return C2249061Cth.LJFF.LJIIJJI(null, openUrl);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.utils.adrouter.IAdRouterHandlerDepend
    public final boolean LJJIJIIJI(Context context, String str, Uri uri, C1554520qRj c1554520qRj) {
        Intrinsics.checkNotNullParameter(context, "context");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("【filterUrl】 = ");
        sb.append(str);
        sb.append(" 【market】 special handle");
        AdALogHelper.LIZIZ("commerce_jump", StringBuilderCache.release(sb));
        if (str != null && c1554520qRj != null) {
            if (c1554520qRj.LIZ.LIZIZ <= 0) {
                IAdLandPageService.Companion.getClass();
                C1550160qKh.LIZ().mobJumpMarketCreativeIdError(str);
                return false;
            }
            InterfaceC19773912Ic downloadDepend = AppDownloadServiceDelegate.LJIIL().getDownloadDepend();
            String strValueOf = String.valueOf(c1554520qRj.LIZ.LIZIZ);
            String strValueOf2 = String.valueOf(c1554520qRj.LIZ.LIZLLL);
            String str2 = c1554520qRj.LIZ.LIZJ;
            C1554360qRT c1554360qRT = c1554520qRj.LJFF;
            AdDownloadModel adDownloadModelLIZJ = downloadDepend.LIZJ(strValueOf, strValueOf2, str2, c1554360qRT.LIZ, c1554360qRT.LIZIZ, c1554360qRT.LJFF, c1554360qRT.LJIIL, c1554360qRT.LIZJ, c1554520qRj.LJ.LIZJ);
            if (adDownloadModelLIZJ != null) {
                C1554360qRT c1554360qRT2 = c1554520qRj.LJFF;
                adDownloadModelLIZJ.setDeepLink(new DeepLink(c1554360qRT2.LJIIL, c1554360qRT2.LJIIJ, c1554360qRT2.LJIIJJI));
            }
            AdDownloadEventConfig adDownloadEventConfigLJIIIZ = AppDownloadServiceDelegate.LJIIL().getDownloadDepend().LJIIIZ();
            AppDownloadServiceDelegate.LJIIL().getDownloadDepend().LJIIL(adDownloadEventConfigLJIIIZ, "AdJumpUtils_jumpMarket");
            return AppDownloadServiceDelegate.LJIIL().LJIIJ().getAdWebViewDownloadManager().tryOpenMarket(context, uri, adDownloadModelLIZJ, adDownloadEventConfigLJIIIZ, null);
        }
        return false;
    }
}
