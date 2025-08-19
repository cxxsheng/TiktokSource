package com.ss.android.ugc.aweme.landpage;

import X.AbstractC1506330pC0;
import X.C0KTE;
import X.C0LYW;
import X.C1033090csi;
import X.C1033100csj;
import X.C116J;
import X.C1329330kaW;
import X.C1340550ksc;
import X.C146D;
import X.C1514040pOR;
import X.C1515620pQz;
import X.C1532530psG;
import X.C1534640pvf;
import X.C1545000qCN;
import X.C1549090qIy;
import X.C1549100qIz;
import X.C1549150qJ4;
import X.C1550150qKg;
import X.C1551090qMC;
import X.C1552100qNp;
import X.C1552700qOn;
import X.C1552720qOp;
import X.C1552780qOv;
import X.C1552860qP3;
import X.C1552870qP4;
import X.C1552880qP5;
import X.C1552890qP6;
import X.C1552910qP8;
import X.C1552930qPA;
import X.C1553050qPM;
import X.C1553120qPT;
import X.C1554470qRe;
import X.C1555760qTj;
import X.C1555950qU2;
import X.C1556000qU7;
import X.C1556020qU9;
import X.C1556500qUv;
import X.C197Q;
import X.C19818112Zc;
import X.C19C8;
import X.C19QO;
import X.C21576919Po;
import X.C501110JeE;
import X.C522500KUj;
import X.C531600KmJ;
import X.C531610KmK;
import X.C964250b5g;
import X.InterfaceC1547770qGq;
import X.InterfaceC1547780qGr;
import X.InterfaceC1547790qGs;
import X.InterfaceC1549190qJ8;
import X.InterfaceC1549710qJy;
import X.InterfaceC1550590qLO;
import X.InterfaceC1554110qR4;
import X.InterfaceC1555240qSt;
import X.InterfaceC1556470qUs;
import X.InterfaceC1556820qVR;
import X.InterfaceC1566460qkz;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.android.base.runtime.depend.IAppLogDepend;
import com.bytedance.ies.android.rifle.container.ContainerType;
import com.bytedance.ies.android.rifle.initializer.depend.business.AbsBottomBarContentProvider;
import com.bytedance.ies.android.rifle.initializer.depend.business.IBridgeMethodProvider;
import com.bytedance.ies.android.rifle.initializer.depend.business.ad.IOpenUrlHintConfig;
import com.bytedance.ies.bullet.core.IBulletLifeCycle;
import com.bytedance.ies.bullet.core.IBulletLoadLifeCycle;
import com.bytedance.ies.bullet.core.container.IBulletContainer;
import com.bytedance.ies.bullet.core.kit.service.IBridgeService;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.kit.lynx.api.ThreadStrategyForRendering;
import com.bytedance.ies.bullet.kit.lynx.service.BaseLynxGlobalConfigService;
import com.bytedance.ies.bullet.kit.lynx.service.ILynxGlobalConfigService;
import com.bytedance.ies.bullet.kit.web.export.BulletWebViewClient;
import com.bytedance.ies.bullet.kit.web.service.IWebGlobalConfigService;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod;
import com.bytedance.ies.bullet.service.base.impl.ServiceCenter;
import com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate;
import com.bytedance.ies.bullet.service.base.lynx.LynxError;
import com.bytedance.ies.bullet.service.base.web.IWebResourceError;
import com.bytedance.ies.bullet.service.base.web.IWebResourceRequest;
import com.bytedance.ies.bullet.service.schema.BulletGlobalSchemaConfig;
import com.bytedance.ies.bullet.service.schema.ISchemaModel;
import com.bytedance.ies.bullet.service.schema.SchemaModelUnion;
import com.bytedance.ies.bullet.service.sdk.SchemaService;
import com.bytedance.ies.bullet.service.sdk.param.BooleanParam;
import com.bytedance.ies.bullet.service.sdk.param.StringParam;
import com.bytedance.ies.ugc.aweme.commercialize.splash.service.SplashAdServices;
import com.bytedance.ies.web.jsbridge.IESJsBridge;
import com.bytedance.ies.web.jsbridge.IJavaMethod;
import com.bytedance.ies.web.jsbridge.JsMsg;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.bpea.hybrid.WebViewPageContextProvider;
import com.ss.android.common.util.ToolUtils;
import com.ss.android.sdk.webview.DMTJsBridge;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent;
import com.ss.android.ugc.aweme.ad.bullet.container.IBulletRootContainer;
import com.ss.android.ugc.aweme.ad.feed.feedback.AdHintPersonalRecommendService;
import com.ss.android.ugc.aweme.ad.hybrid.api.AdHybridServiceProvider;
import com.ss.android.ugc.aweme.ad.hybrid.api.IAdHybridService;
import com.ss.android.ugc.aweme.ad.model.AdExtraParamsBundle;
import com.ss.android.ugc.aweme.ad.model.AdLandingPageConfig;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.awemeservice.api.IAwemeService;
import com.ss.android.ugc.aweme.bullet.bridge.ad.upload_third_app_info.UploadThirdAppInfoManager;
import com.ss.android.ugc.aweme.bullet.bridge.douplus.DouplusShowResultMethod;
import com.ss.android.ugc.aweme.bullet.business.AdLynxStatBusiness;
import com.ss.android.ugc.aweme.bullet.business.BulletDownloadBusinessNew;
import com.ss.android.ugc.aweme.bullet.business.DouPlusMonitorBusiness;
import com.ss.android.ugc.aweme.bullet.experiments.HostLancetType;
import com.ss.android.ugc.aweme.bullet.helper.BulletContainerFragmentHelper;
import com.ss.android.ugc.aweme.bullet.module.ad.AdBizWebViewClientDelegate;
import com.ss.android.ugc.aweme.bullet.module.ad.AdBulletRootContainer;
import com.ss.android.ugc.aweme.bullet.module.base.CommonBizWebView;
import com.ss.android.ugc.aweme.commercialize.log.AdLogService;
import com.ss.android.ugc.aweme.commercialize.log.IAdLogService;
import com.ss.android.ugc.aweme.commercialize.widget.AdLightWebPageComponent;
import com.ss.android.ugc.aweme.commercialize.widget.AdPopUpWebPageCore;
import com.ss.android.ugc.aweme.commercialize.widget.AnchorLightWebPageComponent;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.AdLightWebPageViewOptExp;
import com.ss.android.ugc.aweme.experiment.AdVideoOptAB;
import com.ss.android.ugc.aweme.experiment.EnableBulletAdXBridgeV3AB;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.playable.BasePlayableRifle;
import com.ss.android.ugc.aweme.utils.StatusBarUtil;
import com.ss.android.ugc.aweme.zhima.IBulletBusiness;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes26.dex */
public final class AdLandPageServiceImpl implements IAdLandPageService {
    public static volatile AdLandPageServiceImpl LIZ;

    public static AdLandPageServiceImpl LIZIZ() {
        if (LIZ == null) {
            synchronized (AdLandPageServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new AdLandPageServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.landpage.IAdLandPageService
    public final int getLiveDouPlusLayoutId() {
        return R.layout.__res_0x7f0d0b8a;
    }

    @Override // com.ss.android.ugc.aweme.landpage.IAdLandPageService
    public final InterfaceC1554110qR4 getAdLynxLandPageUtils() {
        return C1554470qRe.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.landpage.IAdLandPageService
    public final C197Q getAdPopupPageWidget() {
        return new C197Q() { // from class: X.197R
            public AdPopUpWebPageCore j;

            @Override // X.C197Q, X.AbstractC1330370kcC, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // X.C197Q, X.AbstractC1330370kcC
            public final void onResume() {
                AdPopUpWebPageCore adPopUpWebPageCore = this.j;
                if (adPopUpWebPageCore != null) {
                    adPopUpWebPageCore.LJFF = System.currentTimeMillis();
                }
                super.onResume();
            }

            @Override // X.C197Q
            public final void LJIJJ() {
                super.LJIJJ();
                C1318760kJT c1318760kJT = this.d;
                if (c1318760kJT != null) {
                    c1318760kJT.al1("ad_feed_on_page_selected", this, false);
                    c1318760kJT.al1("ad_feed_on_page_unselected", this, false);
                }
            }

            @Override // X.C197Q, X.AbstractC1330370kcC
            public final void onPause() {
                AdPopUpWebPageCore adPopUpWebPageCore = this.j;
                if (adPopUpWebPageCore != null) {
                    adPopUpWebPageCore.LIZJ(System.currentTimeMillis() - adPopUpWebPageCore.LJFF);
                }
                super.onPause();
            }

            @Override // X.C197Q, androidx.lifecycle.Observer
            public final /* bridge */ /* synthetic */ void onChanged(Object obj) {
                onChanged((C09BC) obj);
            }

            @Override // X.C197Q
            public final void LJIJI(C929170aB6 params) {
                Intrinsics.checkNotNullParameter(params, "params");
                super.LJIJI(params);
                this.j = new AdPopUpWebPageCore(this.i, this.h, null);
            }

            @Override // X.C197Q
            /* renamed from: LJIJJLI */
            public final void onChanged(C09BC c09bc) {
                String str;
                AdPopUpWebPageCore adPopUpWebPageCore;
                AdPopUpWebPageCore adPopUpWebPageCore2;
                super.onChanged(c09bc);
                if (c09bc != null && (str = c09bc.LIZ) != null) {
                    int iHashCode = str.hashCode();
                    if (iHashCode != -1540531799) {
                        if (iHashCode == -1132409520 && str.equals("ad_feed_on_page_selected") && (adPopUpWebPageCore2 = this.j) != null) {
                            adPopUpWebPageCore2.LIZ();
                            return;
                        }
                        return;
                    }
                    if (!str.equals("ad_feed_on_page_unselected") || (adPopUpWebPageCore = this.j) == null) {
                        return;
                    }
                    adPopUpWebPageCore.LIZIZ();
                }
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.landpage.IAdLandPageService
    public final IBulletBusiness getBulletBusiness() {
        return new C1549090qIy();
    }

    @Override // com.ss.android.ugc.aweme.landpage.IAdLandPageService
    public final C1532530psG getDouplusRootContainerService() {
        return new C1549100qIz();
    }

    @Override // com.ss.android.ugc.aweme.landpage.IAdLandPageService
    public final AbsBottomBarContentProvider getRifleBottomBarContainer() {
        return new AbsBottomBarContentProvider() { // from class: X.0qJN
            @Override // com.bytedance.ies.android.rifle.initializer.depend.business.AbsBottomBarContentProvider
            public final void addBottomBar(Context context, ViewGroup containerView, C1544560qBf c1544560qBf, SchemaModelUnion schemaModelUnion) {
                String strLIZJ;
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(containerView, "containerView");
                if (context instanceof Activity) {
                    IAwemeService iAwemeServiceLJIJI = AwemeService.LJIJI();
                    if (c1544560qBf != null) {
                        strLIZJ = c1544560qBf.LIZJ();
                    } else {
                        strLIZJ = null;
                    }
                    Aweme awemeLJI = iAwemeServiceLJIJI.LJI(strLIZJ);
                    View viewFindViewById = ((Activity) context).findViewById(R.id.v90);
                    Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
                    C1033100csj.LIZ((ViewGroup) viewFindViewById, awemeLJI);
                }
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.landpage.IAdLandPageService
    public final BulletWebViewClient getWebViewClientDelegate() {
        return new C1549150qJ4();
    }

    @Override // com.ss.android.ugc.aweme.landpage.IAdLandPageService
    public final InterfaceC1549710qJy getBulletContainerFragmentHelper() {
        Lazy<BulletContainerFragmentHelper> lazy = BulletContainerFragmentHelper.LIZ;
        return BulletContainerFragmentHelper.LIZ.getValue();
    }

    @Override // com.ss.android.ugc.aweme.landpage.IAdLandPageService
    public final Map<String, Object> getCrossBridgeMethod() {
        return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("switchPersAds", new IJavaMethod() { // from class: X.19C7
            @Override // com.bytedance.ies.web.jsbridge.IJavaMethod
            public final void call(JsMsg msg, JSONObject jSONObject) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                JSONObject jSONObject2 = msg.params;
                boolean z = true;
                if (jSONObject2.optInt("on", -1) != 1) {
                    z = false;
                }
                C1792730wdw.LIZ.onNext(Boolean.valueOf(z));
                AdHintPersonalRecommendService.LJ().LIZJ(z);
                if (jSONObject2.optInt("on", -1) == 0) {
                    SplashAdServices.getSplashAdService().LJIJJ();
                }
            }
        }));
    }

    @Override // com.ss.android.ugc.aweme.landpage.IAdLandPageService
    public final void uploadPlayableThirdAppInfoFromLocalCache() {
        UploadThirdAppInfoManager.LIZ.getClass();
        UploadThirdAppInfoManager.LJI();
    }

    public static IAdLandPageService LIZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IAdLandPageService.class, false);
        if (serviceFromMap != null) {
            return (IAdLandPageService) serviceFromMap;
        }
        return LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.landpage.IAdLandPageService
    public final void adGlobalConfigRegisterAd() {
        C1552930qPA.LIZ.getClass();
        SchemaService companion = SchemaService.Companion.getInstance();
        String str = C1552930qPA.LIZIZ;
        companion.bindConfig(str, new BulletGlobalSchemaConfig(str));
        ServiceCenter.Companion companion2 = ServiceCenter.Companion;
        companion2.instance().bind(str, IBridgeService.class, new C1551090qMC() { // from class: X.0qMz
            @Override // com.bytedance.ies.bullet.core.kit.service.BaseBridgeService
            public final boolean useXBridge3() {
                if (((Number) EnableBulletAdXBridgeV3AB.LIZ.getValue()).intValue() == 1) {
                    return true;
                }
                return false;
            }

            @Override // X.C1551090qMC, com.bytedance.ies.bullet.core.kit.service.BaseBridgeService, com.bytedance.ies.bullet.core.kit.service.IBridgeService
            public final List<IBridgeMethod> createBridges(ContextProviderFactory providerFactory) {
                Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
                IAdHybridService iAdHybridServiceLIZ = AdHybridServiceProvider.LIZ();
                List<IBridgeMethod> listCreateBridges = super.createBridges(providerFactory);
                Intrinsics.checkNotNull(iAdHybridServiceLIZ);
                List listPlus = CollectionsKt___CollectionsKt.plus((Collection) listCreateBridges, (Iterable) CollectionsKt__CollectionsKt.listOf((Object[]) new IBridgeMethod[]{new C1514970pPw(providerFactory), new C1550820qLl(providerFactory), new C1509750pHW(providerFactory), new C1513610pNk(providerFactory), new C814060Vpp(providerFactory), new C814000Vpj(providerFactory), new C1555500qTJ(providerFactory), new C1555510qTK(providerFactory), new C1555490qTI(providerFactory), new C1550000qKR(providerFactory), new C1566530ql6(providerFactory), new C1200590hEs(providerFactory), new C526390Kdu(providerFactory), new C1573560qwR(providerFactory), new C1557580qWf(providerFactory), new C1349610l7E(providerFactory), new C1034530cv2(providerFactory), new C1219110hik(providerFactory), iAdHybridServiceLIZ.LIZJ(providerFactory)}));
                List<IBridgeMethod> arrayList = new ArrayList<>();
                C1549510qJe c1549510qJe = C1033090csi.LIZ;
                InterfaceC1549190qJ8 interfaceC1549190qJ8LIZ = c1549510qJe.LIZ();
                if (interfaceC1549190qJ8LIZ != null) {
                    arrayList = interfaceC1549190qJ8LIZ.LJIJJ(providerFactory);
                }
                arrayList.add(new C1552150qNu(providerFactory));
                List listPlus2 = CollectionsKt___CollectionsKt.plus((Collection) listPlus, (Iterable) arrayList);
                List<IBridgeMethod> arrayList2 = new ArrayList<>();
                InterfaceC1549190qJ8 interfaceC1549190qJ8LIZ2 = c1549510qJe.LIZ();
                if (interfaceC1549190qJ8LIZ2 != null) {
                    arrayList2 = interfaceC1549190qJ8LIZ2.LJJJJJL(providerFactory);
                }
                arrayList2.add(new C1154100g1t(providerFactory));
                List listPlus3 = CollectionsKt___CollectionsKt.plus((Collection) listPlus2, (Iterable) arrayList2);
                List<IBridgeMethod> arrayList3 = new ArrayList<>();
                InterfaceC1549190qJ8 interfaceC1549190qJ8LIZ3 = c1549510qJe.LIZ();
                if (interfaceC1549190qJ8LIZ3 != null) {
                    arrayList3 = interfaceC1549190qJ8LIZ3.LJIJI(providerFactory);
                }
                return CollectionsKt___CollectionsKt.plus((Collection) CollectionsKt___CollectionsKt.plus((Collection) CollectionsKt___CollectionsKt.plus((Collection) listPlus3, (Iterable) arrayList3), (Iterable) C1514040pOR.LIZ(providerFactory)), (Iterable) CollectionsKt__CollectionsKt.listOf((Object[]) new AbstractC1506330pC0[]{new C1551840qNP(providerFactory), new C1571120qsV(providerFactory)}));
            }
        });
        companion2.instance().bind(str, InterfaceC1547770qGq.class, new C1532530psG() { // from class: X.0qIx
            @Override // X.InterfaceC1547770qGq
            public final IBulletRootContainer LIZ(ContextProviderFactory context) {
                Intrinsics.checkNotNullParameter(context, "context");
                if (context instanceof ContextProviderFactory) {
                    return new AdBulletRootContainer(context, new C1549090qIy());
                }
                return null;
            }
        });
        companion2.instance().bind(str, IWebGlobalConfigService.class, new C1534640pvf() { // from class: X.0pvh
            @Override // com.bytedance.ies.bullet.kit.web.service.BaseWebGlobalConfigService, com.bytedance.ies.bullet.service.base.ICommonConfigService
            public final Class<? extends ISchemaModel> getModelType() {
                return C1549160qJ5.class;
            }

            @Override // com.bytedance.ies.bullet.kit.web.service.BaseWebGlobalConfigService, com.bytedance.ies.bullet.service.base.ICommonConfigService
            public final List<Class<? extends ISchemaModel>> getExtraModelType() {
                return CollectionsKt__CollectionsJVMKt.listOf(AdExtraParamsBundle.class);
            }

            @Override // X.C1534640pvf, com.bytedance.ies.bullet.kit.web.service.BaseWebGlobalConfigService, com.bytedance.ies.bullet.kit.web.service.IWebGlobalConfigService
            public final BulletWebViewClient createWebViewClientDelegate(ContextProviderFactory providerFactory) {
                AbstractC1549270qJG abstractC1549270qJG;
                Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
                Object objProvideInstance = providerFactory.provideInstance(IBulletRootContainer.class);
                if (!(objProvideInstance instanceof C1549300qJJ) || (abstractC1549270qJG = (AbstractC1549270qJG) objProvideInstance) == null) {
                    return null;
                }
                return new AdBizWebViewClientDelegate(providerFactory, abstractC1549270qJG.b);
            }
        });
        companion2.instance().bind(str, ILynxGlobalConfigService.class, new BaseLynxGlobalConfigService() { // from class: X.0qGv
            @Override // com.bytedance.ies.bullet.kit.lynx.service.BaseLynxGlobalConfigService, com.bytedance.ies.bullet.service.base.ICommonConfigService
            public final Class<? extends ISchemaModel> getModelType() {
                return C1548520qI3.class;
            }

            @Override // com.bytedance.ies.bullet.kit.lynx.service.BaseLynxGlobalConfigService, com.bytedance.ies.bullet.service.base.ICommonConfigService
            public final List<Class<? extends ISchemaModel>> getExtraModelType() {
                return CollectionsKt__CollectionsJVMKt.listOf(AdExtraParamsBundle.class);
            }

            @Override // com.bytedance.ies.bullet.kit.lynx.service.BaseLynxGlobalConfigService, com.bytedance.ies.bullet.kit.lynx.service.ILynxGlobalConfigService
            public final ILynxClientDelegate createGlobalClientDelegate(final ContextProviderFactory providerFactory) {
                AbstractC1549270qJG abstractC1549270qJG;
                Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
                Object objProvideInstance = providerFactory.provideInstance(IBulletRootContainer.class);
                if (!(objProvideInstance instanceof C1549300qJJ) || (abstractC1549270qJG = (AbstractC1549270qJG) objProvideInstance) == null) {
                    return null;
                }
                final IBulletBusiness iBulletBusiness = abstractC1549270qJG.b;
                return new ILynxClientDelegate.Base(providerFactory, iBulletBusiness) { // from class: X.0qGx
                    public final IBulletBusiness a;

                    @Override // com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate.Base, com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate
                    public final void onFirstScreen(IKitViewService iKitViewService) {
                    }

                    @Override // com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate.Base, com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate
                    public final void onLoadSuccess(IKitViewService iKitViewService) {
                        AdExtraParamsBundle adExtraParamsBundleLJIIIZ;
                        BooleanParam booleanParamLJIIIIZZ;
                        AdLynxStatBusiness adLynxStatBusiness = (AdLynxStatBusiness) this.a.get(AdLynxStatBusiness.class);
                        if (adLynxStatBusiness != null && (adExtraParamsBundleLJIIIZ = adLynxStatBusiness.LJIIIZ()) != null && (booleanParamLJIIIIZZ = adExtraParamsBundleLJIIIZ.LJIIIIZZ()) != null && Intrinsics.areEqual(booleanParamLJIIIIZZ.getValue(), Boolean.TRUE)) {
                            adLynxStatBusiness.LIZIZ = true;
                            adLynxStatBusiness.LJIILIIL("load_finish");
                            adLynxStatBusiness.LJIIL("load_success", null);
                        }
                    }

                    {
                        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
                        Intrinsics.checkNotNullParameter(iBulletBusiness, "bulletBusiness");
                        this.a = iBulletBusiness;
                    }

                    @Override // com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate.Base, com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate
                    public final void onFirstLoadPerfReady(IKitViewService iKitViewService, JSONObject jSONObject) {
                        AdLynxStatBusiness adLynxStatBusiness = (AdLynxStatBusiness) this.a.get(AdLynxStatBusiness.class);
                        if (adLynxStatBusiness != null) {
                            long jOptLong = -1;
                            if (jSONObject != null) {
                                jOptLong = jSONObject.optLong("first_page_layout", -1L);
                            }
                            adLynxStatBusiness.LIZLLL = jOptLong;
                        }
                    }

                    @Override // com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate.Base, com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate
                    public final void onLoadFailed(IKitViewService iKitViewService, String str2) {
                        AdExtraParamsBundle adExtraParamsBundleLJIIIZ;
                        BooleanParam booleanParamLJIIIIZZ;
                        AdLynxStatBusiness adLynxStatBusiness = (AdLynxStatBusiness) this.a.get(AdLynxStatBusiness.class);
                        if (adLynxStatBusiness != null && (adExtraParamsBundleLJIIIZ = adLynxStatBusiness.LJIIIZ()) != null && (booleanParamLJIIIIZZ = adExtraParamsBundleLJIIIZ.LJIIIIZZ()) != null && Intrinsics.areEqual(booleanParamLJIIIIZZ.getValue(), Boolean.TRUE)) {
                            adLynxStatBusiness.LIZIZ = true;
                            adLynxStatBusiness.LIZJ = true;
                            if (str2 != null) {
                                ((ArrayList) adLynxStatBusiness.LJ).add(str2);
                            }
                        }
                    }

                    @Override // com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate.Base, com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate
                    public final void onPageStart(IKitViewService iKitViewService, String str2) {
                        AdLynxStatBusiness adLynxStatBusiness = (AdLynxStatBusiness) this.a.get(AdLynxStatBusiness.class);
                        if (adLynxStatBusiness != null) {
                            adLynxStatBusiness.LIZIZ = false;
                            adLynxStatBusiness.LIZJ = false;
                            ((ArrayList) adLynxStatBusiness.LJ).clear();
                            adLynxStatBusiness.LJFF = false;
                            adLynxStatBusiness.LJI = System.currentTimeMillis();
                        }
                    }

                    @Override // com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate.Base, com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate
                    public final void onReceivedError(IKitViewService iKitViewService, LynxError lynxError) throws JSONException {
                        BooleanParam booleanParamLJIIIIZZ;
                        AdExtraParamsBundle extraParams;
                        String value;
                        StringParam stringParamLJII;
                        AdLynxStatBusiness adLynxStatBusiness = (AdLynxStatBusiness) this.a.get(AdLynxStatBusiness.class);
                        if (adLynxStatBusiness != null) {
                            AdExtraParamsBundle adExtraParamsBundleLJIIIZ = adLynxStatBusiness.LJIIIZ();
                            int iOptInt = 0;
                            if (adExtraParamsBundleLJIIIZ != null && (booleanParamLJIIIIZZ = adExtraParamsBundleLJIIIZ.LJIIIIZZ()) != null && Intrinsics.areEqual(booleanParamLJIIIIZZ.getValue(), Boolean.TRUE) && (extraParams = adLynxStatBusiness.LIZ.getExtraParams()) != null) {
                                String strLJI = extraParams.LJI();
                                JSONObject jSONObject = new JSONObject();
                                try {
                                    iOptInt = new JSONObject(strLJI).optInt("rit");
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bul.bu.adl9", "orec3er", "java/lang/Exception", ProfileManager.VERSION);
                                }
                                if (lynxError != null) {
                                    jSONObject.put("code", lynxError.getCode());
                                    jSONObject.put("message", lynxError.getMsg());
                                    jSONObject.put("params_for_special", "ad_lynx");
                                    AdExtraParamsBundle adExtraParamsBundleLJIIIZ2 = adLynxStatBusiness.LJIIIZ();
                                    if (adExtraParamsBundleLJIIIZ2 == null || (stringParamLJII = adExtraParamsBundleLJIIIZ2.LJII()) == null || (value = stringParamLJII.getValue()) == null) {
                                        value = "";
                                    }
                                    jSONObject.put("channel_name", value);
                                    jSONObject.put("cid", extraParams.LIZ());
                                    jSONObject.put("rit", iOptInt);
                                }
                                IAppLogDepend iAppLogDepend = C1544500qBZ.LIZIZ;
                                if (iAppLogDepend != null) {
                                    iAppLogDepend.onEventV3Json("ad_lynx_landing_page_exception", jSONObject);
                                }
                            }
                        }
                    }
                };
            }

            @Override // com.bytedance.ies.bullet.kit.lynx.service.BaseLynxGlobalConfigService, com.bytedance.ies.bullet.core.kit.service.IBulletGlobalConfigService
            public final IBulletLoadLifeCycle createKitViewLifecycleDelegate(ContextProviderFactory providerFactory) {
                final C1549300qJJ c1549300qJJ;
                Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
                Object objProvideInstance = providerFactory.provideInstance(IBulletRootContainer.class);
                if (objProvideInstance instanceof C1549300qJJ) {
                    c1549300qJJ = (C1549300qJJ) objProvideInstance;
                } else {
                    c1549300qJJ = null;
                }
                return new IBulletLifeCycle.Base() { // from class: X.0qGw
                    @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
                    public final void onLoadStart(Uri uri, IBulletContainer iBulletContainer) {
                        Intrinsics.checkNotNullParameter(uri, "uri");
                        super.onLoadStart(uri, iBulletContainer);
                    }

                    @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
                    public final void onFallback(Uri uri, Throwable e) {
                        IBulletBusiness iBulletBusiness;
                        AdLynxStatBusiness adLynxStatBusiness;
                        BooleanParam booleanParamLJIIIIZZ;
                        Intrinsics.checkNotNullParameter(uri, "uri");
                        Intrinsics.checkNotNullParameter(e, "e");
                        C1549300qJJ c1549300qJJ2 = c1549300qJJ;
                        if (c1549300qJJ2 != null && (iBulletBusiness = c1549300qJJ2.b) != null && (adLynxStatBusiness = (AdLynxStatBusiness) iBulletBusiness.get(AdLynxStatBusiness.class)) != null) {
                            String message = e.getMessage();
                            AdExtraParamsBundle adExtraParamsBundleLJIIIZ = adLynxStatBusiness.LJIIIZ();
                            if (adExtraParamsBundleLJIIIZ != null && (booleanParamLJIIIIZZ = adExtraParamsBundleLJIIIZ.LJIIIIZZ()) != null && Intrinsics.areEqual(booleanParamLJIIIIZZ.getValue(), Boolean.TRUE)) {
                                adLynxStatBusiness.LJIIJJI("init_fail", message);
                                adLynxStatBusiness.LJIIL("fall_back", message);
                            }
                        }
                    }
                };
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.landpage.IAdLandPageService
    public final void adGlobalConfigRegisterDouPlus() {
        C1552930qPA.LIZ.getClass();
        SchemaService companion = SchemaService.Companion.getInstance();
        String str = C1552930qPA.LIZJ;
        companion.bindConfig(str, new BulletGlobalSchemaConfig(str));
        ServiceCenter.Companion companion2 = ServiceCenter.Companion;
        companion2.instance().bind(str, IBridgeService.class, new C1551090qMC() { // from class: X.0qNO
            @Override // X.C1551090qMC, com.bytedance.ies.bullet.core.kit.service.BaseBridgeService, com.bytedance.ies.bullet.core.kit.service.IBridgeService
            public final List<IBridgeMethod> createBridges(ContextProviderFactory providerFactory) {
                Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
                return CollectionsKt__CollectionsKt.listOf((Object[]) new AbstractC1506330pC0[]{new DouplusShowResultMethod(providerFactory), new C1551820qNN(providerFactory), new C1551840qNP(providerFactory), new C1571120qsV(providerFactory)});
            }
        });
        companion2.instance().bind(str, InterfaceC1547770qGq.class, new C1549100qIz());
        companion2.instance().bind(str, IWebGlobalConfigService.class, new C1534640pvf() { // from class: X.0pvg
            @Override // com.bytedance.ies.bullet.kit.web.service.BaseWebGlobalConfigService, com.bytedance.ies.bullet.service.base.ICommonConfigService
            public final Class<? extends ISchemaModel> getModelType() {
                return C1533430pti.class;
            }

            @Override // X.C1534640pvf, com.bytedance.ies.bullet.kit.web.service.BaseWebGlobalConfigService, com.bytedance.ies.bullet.kit.web.service.IWebGlobalConfigService
            public final BulletWebViewClient createWebViewClientDelegate(ContextProviderFactory providerFactory) {
                AbstractC1549270qJG abstractC1549270qJG;
                Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
                Object objProvideInstance = providerFactory.provideInstance(IBulletRootContainer.class);
                if (!(objProvideInstance instanceof C1549300qJJ) || (abstractC1549270qJG = (AbstractC1549270qJG) objProvideInstance) == null) {
                    return null;
                }
                return new C1533400ptf(providerFactory, abstractC1549270qJG.b) { // from class: X.0pth
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(providerFactory, bulletBusiness);
                        Intrinsics.checkNotNullParameter(providerFactory, "ctx");
                        Intrinsics.checkNotNullParameter(bulletBusiness, "bulletBusiness");
                    }

                    @Override // X.C1533400ptf, android.webkit.WebViewClient
                    public final void onPageFinished(WebView webView, String str2) {
                        DouPlusMonitorBusiness douPlusMonitorBusiness = (DouPlusMonitorBusiness) this.b.get(DouPlusMonitorBusiness.class);
                        if (douPlusMonitorBusiness != null && DouPlusMonitorBusiness.LJIIJJI(douPlusMonitorBusiness.LJIIIZ(), str2)) {
                            douPlusMonitorBusiness.LIZIZ = false;
                        }
                        if (C0WN4.LIZIZ(webView, HostLancetType.WebViewClientLancet)) {
                            super.onPageFinished(webView, str2);
                        } else {
                            WebViewPageContextProvider.INSTANCE.getAndAddPageContainer(webView).loadNewUrl(str2);
                            super.onPageFinished(webView, str2);
                        }
                    }

                    @Override // X.C1533400ptf, com.bytedance.ies.bullet.service.base.web.WebViewClientDelegate
                    public final void onReceivedError(WebView webView, IWebResourceRequest iWebResourceRequest, IWebResourceError iWebResourceError) throws JSONException {
                        DouPlusMonitorBusiness douPlusMonitorBusiness = (DouPlusMonitorBusiness) this.b.get(DouPlusMonitorBusiness.class);
                        if (douPlusMonitorBusiness != null && douPlusMonitorBusiness.LIZIZ && iWebResourceRequest != null && iWebResourceError != null && iWebResourceRequest.isForMainFrame()) {
                            Uri url = iWebResourceRequest.getUrl();
                            if (url == null) {
                                douPlusMonitorBusiness.LJIIJ(iWebResourceError.getErrorCode(), null);
                            } else {
                                douPlusMonitorBusiness.LJIIJ(iWebResourceError.getErrorCode(), url.toString());
                            }
                        }
                        super.onReceivedError(webView, iWebResourceRequest, iWebResourceError);
                    }

                    @Override // X.C1533400ptf, android.webkit.WebViewClient
                    public final void onPageStarted(WebView webView, String str2, Bitmap bitmap) {
                        DouPlusMonitorBusiness douPlusMonitorBusiness = (DouPlusMonitorBusiness) this.b.get(DouPlusMonitorBusiness.class);
                        if (douPlusMonitorBusiness != null && !TextUtils.isEmpty(str2)) {
                            if (DouPlusMonitorBusiness.LJIIJJI(douPlusMonitorBusiness.LJIIIZ(), str2)) {
                                douPlusMonitorBusiness.LIZIZ = true;
                                douPlusMonitorBusiness.LIZJ = System.currentTimeMillis();
                            } else {
                                douPlusMonitorBusiness.LIZIZ = false;
                            }
                        }
                        if (C0WN4.LIZIZ(webView, HostLancetType.WebViewClientLancet)) {
                            super.onPageStarted(webView, str2, bitmap);
                        } else {
                            WebViewPageContextProvider.INSTANCE.getAndAddPageContainer(webView).loadNewUrl(str2);
                            super.onPageStarted(webView, str2, bitmap);
                        }
                    }

                    @Override // X.C1533400ptf, android.webkit.WebViewClient
                    public final void onReceivedError(WebView webView, int i, String str2, String str3) throws JSONException {
                        DouPlusMonitorBusiness douPlusMonitorBusiness = (DouPlusMonitorBusiness) this.b.get(DouPlusMonitorBusiness.class);
                        if (douPlusMonitorBusiness != null) {
                            douPlusMonitorBusiness.LJIIJ(i, str3);
                        }
                    }
                };
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.landpage.IAdLandPageService
    public final void sendLandPageBottomBarShowLog(Aweme aweme) {
        C1033100csj.LIZLLL(aweme);
    }

    @Override // com.ss.android.ugc.aweme.landpage.IAdLandPageService
    public final boolean adLightPageHandleJs(C1552100qNp c1552100qNp) {
        return C1553120qPT.LIZ(c1552100qNp);
    }

    @Override // com.ss.android.ugc.aweme.landpage.IAdLandPageService
    public final C19QO createMicroAppLynxContainerFragment(Aweme aweme) {
        return new C21576919Po(aweme);
    }

    @Override // com.ss.android.ugc.aweme.landpage.IAdLandPageService
    public final boolean playVideoWhenPopupShow(Aweme aweme) {
        return AdPopUpWebPageCore.Companion.LIZJ(aweme);
    }

    @Override // com.ss.android.ugc.aweme.landpage.IAdLandPageService
    public final boolean showAdPopUpWeb(C1555760qTj c1555760qTj) {
        return AdPopUpWebPageCore.Companion.LJ(c1555760qTj);
    }

    @Override // com.ss.android.ugc.aweme.landpage.IAdLandPageService
    public final InterfaceC1547790qGs createAdProgressBarView(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new C0LYW(context);
    }

    @Override // com.ss.android.ugc.aweme.landpage.IAdLandPageService
    public final InterfaceC1556820qVR createCommonBizWebView(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new CommonBizWebView(context, null, 6, 0);
    }

    @Override // com.ss.android.ugc.aweme.landpage.IAdLandPageService
    public final BaseAdFeedComponent getAdLightWebPageComponent(C146D provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        return new AdLightWebPageComponent(provider);
    }

    @Override // com.ss.android.ugc.aweme.landpage.IAdLandPageService
    public final BaseAdFeedComponent getAnchorLightWebPageComponent(C146D provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        return new AnchorLightWebPageComponent(provider);
    }

    @Override // com.ss.android.ugc.aweme.landpage.IAdLandPageService
    public final InterfaceC1555240qSt getDownloadBusiness(IBulletBusiness iBulletBusiness) {
        if (iBulletBusiness != null) {
            return (BulletDownloadBusinessNew) iBulletBusiness.get(BulletDownloadBusinessNew.class);
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.landpage.IAdLandPageService
    public final BaseAdFeedComponent getPopUpWebPageComponent(C146D provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        return new C1556500qUv(provider);
    }

    @Override // com.ss.android.ugc.aweme.landpage.IAdLandPageService
    public final void mobJumpMarketCreativeIdError(final String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        Task.callInBackground(new Callable() { // from class: X.01xL
            @Override // java.util.concurrent.Callable
            public final Object call() {
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("url", url);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("ad_jump_market_creative_id_error", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.bullet.module.ad.AdExtraParamsMonitor", "com.ss.android.ugc.aweme.bullet.module.ad.AdExtraParamsMonitor$mobJumpMarketCreativeIdError$1", "call", "()V", "0");
                return Unit.INSTANCE;
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.landpage.IAdLandPageService
    public final List<IBridgeMethod> registerAdLynxBridge(ContextProviderFactory providerFactory) {
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        return C1514040pOR.LIZ(providerFactory);
    }

    @Override // com.ss.android.ugc.aweme.landpage.IAdLandPageService
    public final List<IBridgeMethod> registerAdRifleBridge(ContextProviderFactory providerFactory) {
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        return new IBridgeMethodProvider() { // from class: X.0qN0
            @Override // com.bytedance.ies.android.rifle.initializer.depend.business.IBridgeMethodProvider
            public final List<IBridgeMethod> createBridges(ContextProviderFactory providerFactory2) {
                Intrinsics.checkNotNullParameter(providerFactory2, "providerFactory");
                ArrayList arrayList = new ArrayList();
                arrayList.add(new C1566530ql6(providerFactory2));
                arrayList.add(new C1555490qTI(providerFactory2));
                arrayList.add(new C1555500qTJ(providerFactory2));
                arrayList.add(new C1555510qTK(providerFactory2));
                arrayList.add(new C1550000qKR(providerFactory2));
                arrayList.add(new C526390Kdu(providerFactory2));
                arrayList.add(new C1552150qNu(providerFactory2));
                arrayList.add(new C1200590hEs(providerFactory2));
                arrayList.add(new C1550820qLl(providerFactory2));
                arrayList.add(new C116J(providerFactory2));
                arrayList.add(new C0KTE(providerFactory2));
                arrayList.add(new C1509540pHB(providerFactory2));
                arrayList.add(new C1551700qNB(providerFactory2));
                arrayList.add(new C1509750pHW(providerFactory2));
                arrayList.add(new C1513610pNk(providerFactory2));
                arrayList.add(new C1514970pPw(providerFactory2));
                arrayList.add(new C1557580qWf(providerFactory2));
                arrayList.add(new C1349610l7E(providerFactory2));
                InterfaceC1549190qJ8 interfaceC1549190qJ8LIZ = C1033090csi.LIZ.LIZ();
                if (interfaceC1549190qJ8LIZ != null) {
                    arrayList.addAll(interfaceC1549190qJ8LIZ.LJIJI(providerFactory2));
                }
                IAdHybridService iAdHybridServiceLIZ = AdHybridServiceProvider.LIZ();
                if (iAdHybridServiceLIZ != null) {
                    arrayList.add(iAdHybridServiceLIZ.LIZJ(providerFactory2));
                }
                return CollectionsKt___CollectionsKt.plus((Collection) arrayList, (Iterable) CollectionsKt__CollectionsKt.listOf((Object[]) new AbstractC1506330pC0[]{new C1551840qNP(providerFactory2), new C1571120qsV(providerFactory2)}));
            }
        }.createBridges(providerFactory);
    }

    @Override // com.ss.android.ugc.aweme.landpage.IAdLandPageService
    public final List<IBridgeMethod> registerPlayableBridge(ContextProviderFactory providerFactory) {
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        return new C1515620pQz().createBridges(providerFactory);
    }

    @Override // com.ss.android.ugc.aweme.landpage.IAdLandPageService
    public final boolean canShowOnProfile(AwemeRawAd awemeRawAd) {
        if (awemeRawAd == null) {
            return false;
        }
        if (awemeRawAd.getProfileWithWebview() != 1 && awemeRawAd.getProfileWithWebview() != 2) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.landpage.IAdLandPageService
    public final boolean dismissAnchorLightWebPage(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        C1556000qU7 c1556000qU7LIZ = C1329330kaW.LIZ(activity);
        if (c1556000qU7LIZ != null && c1556000qU7LIZ.LIZJ()) {
            c1556000qU7LIZ.LIZIZ();
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.landpage.IAdLandPageService
    public final InterfaceC1566460qkz getPlayableRifleFragment(C1552700qOn config) {
        Intrinsics.checkNotNullParameter(config, "config");
        ContainerType containerType = ContainerType.FRAGMENT;
        config.getClass();
        Intrinsics.checkNotNullParameter(containerType, "<set-?>");
        config.LIZIZ = containerType;
        BasePlayableRifle basePlayableRifleLIZ = C1552720qOp.LIZ(config);
        Intrinsics.checkNotNull(basePlayableRifleLIZ, "null cannot be cast to non-null type com.ss.android.ugc.aweme.playable.PlayableFragmentRifle");
        return (C1552780qOv) basePlayableRifleLIZ;
    }

    @Override // com.ss.android.ugc.aweme.landpage.IAdLandPageService
    public final boolean isAnchorLightWebPageShowing(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        C1556000qU7 c1556000qU7LIZ = C1329330kaW.LIZ(activity);
        if (c1556000qU7LIZ != null && c1556000qU7LIZ.LIZJ()) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.landpage.IAdLandPageService
    public final boolean shouldLoadAnchorLightWebPageComponent(C146D provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        Aweme aweme = provider.getAweme();
        C1340550ksc.LIZ.getClass();
        if (C1340550ksc.LJFF(aweme) != null) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.landpage.IAdLandPageService
    public final List<AbstractC1506330pC0> getBridgeMethod(ContextProviderFactory contextProviderFactory) {
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        return CollectionsKt__CollectionsKt.listOf((Object[]) new AbstractC1506330pC0[]{new C1552870qP4(contextProviderFactory), new C1552890qP6(contextProviderFactory), new C531610KmK(contextProviderFactory), new C531600KmJ(contextProviderFactory), new C19C8(contextProviderFactory), new C116J(contextProviderFactory), new C0KTE(contextProviderFactory)});
    }

    @Override // com.ss.android.ugc.aweme.landpage.IAdLandPageService
    public final void addBottomDeeplinkBar(ViewGroup viewGroup, Aweme aweme) {
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        C1033100csj.LIZ(viewGroup, aweme);
    }

    @Override // com.ss.android.ugc.aweme.landpage.IAdLandPageService
    public final void addLandPageBottomDeepLinkBar(ViewGroup viewGroup, Aweme aweme) {
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        C1033100csj.LIZ(viewGroup, aweme);
    }

    @Override // com.ss.android.ugc.aweme.landpage.IAdLandPageService
    public final InterfaceC1556470qUs initAdLightWebPageView(Activity activity, C1556020qU9 params) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(params, "params");
        return C1552860qP3.LIZJ(activity, params);
    }

    @Override // com.ss.android.ugc.aweme.landpage.IAdLandPageService
    public final void putStoreFollowRelation(String uid, int i) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        C0KTE.a.put(C501110JeE.LIZ(uid), Integer.valueOf(i));
    }

    @Override // com.ss.android.ugc.aweme.landpage.IAdLandPageService
    public final void releaseAdLightWebPage(Activity activity, Integer num) {
        int iIntValue;
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = R.id._0d_res_0x7f0a0474;
        }
        C1552860qP3.LIZLLL(iIntValue, activity);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0026  */
    @Override // com.ss.android.ugc.aweme.landpage.IAdLandPageService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean dismissAdLightWebPage(android.app.Activity r5, java.lang.Integer r6) {
        /*
            r4 = this;
            java.lang.String r0 = "activity"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            if (r6 == 0) goto L38
            int r2 = r6.intValue()
        Lb:
            boolean r0 = com.ss.android.ugc.aweme.experiment.AdLightWebPageViewOptExp.LIZ()
            r3 = 0
            if (r0 == 0) goto L26
            java.util.HashMap<X.0b5g, java.lang.ref.WeakReference<android.widget.FrameLayout>> r1 = X.C1555950qU2.D
            boolean r0 = r1.isEmpty()
            if (r0 != 0) goto L25
            X.0b5g r0 = new X.0b5g
            r0.<init>(r5, r2)
            boolean r0 = r1.containsKey(r0)
            if (r0 != 0) goto L26
        L25:
            return r3
        L26:
            X.0qU2 r2 = X.C1552860qP3.LIZ(r2, r5)
            r1 = 1
            if (r2 == 0) goto L25
            boolean r0 = r2.LIZJ()
            if (r0 != r1) goto L25
            r2.LIZ()
            r3 = 1
            return r3
        L38:
            r2 = 2131362932(0x7f0a0474, float:1.8345659E38)
            goto Lb
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.landpage.AdLandPageServiceImpl.dismissAdLightWebPage(android.app.Activity, java.lang.Integer):boolean");
    }

    @Override // com.ss.android.ugc.aweme.landpage.IAdLandPageService
    public final boolean isAdLightWebPageShowing(Activity activity, Integer num) {
        int iIntValue;
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = R.id._0d_res_0x7f0a0474;
        }
        if (AdLightWebPageViewOptExp.LIZ()) {
            HashMap<C964250b5g, WeakReference<FrameLayout>> map = C1555950qU2.D;
            if (map.isEmpty() || !map.containsKey(new C964250b5g(activity, iIntValue))) {
                return false;
            }
        }
        C1555950qU2 c1555950qU2LIZ = C1552860qP3.LIZ(iIntValue, activity);
        if (c1555950qU2LIZ == null || !c1555950qU2LIZ.LIZJ()) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.landpage.IAdLandPageService
    public final void registerAdLightWebPageMethod(DMTJsBridge dmtJsBridge, IESJsBridge iESJsBridge) {
        Intrinsics.checkNotNullParameter(dmtJsBridge, "dmtJsBridge");
        C1552880qP5 c1552880qP5 = new C1552880qP5(dmtJsBridge, iESJsBridge);
        dmtJsBridge.registerJavaMethod("openPanel", c1552880qP5);
        dmtJsBridge.registerJavaMethod("openLightLandingPage", c1552880qP5);
        dmtJsBridge.registerJavaMethod("closeLightLandingPage", c1552880qP5);
        dmtJsBridge.registerJavaMethod("updateWebViewPresentedHeight", c1552880qP5);
        dmtJsBridge.registerJavaMethod("getSimilarRecommendMethod", c1552880qP5);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x004f  */
    @Override // com.ss.android.ugc.aweme.landpage.IAdLandPageService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean canShowOnFeed(com.ss.android.ugc.aweme.feed.model.AwemeRawAd r7, java.lang.String r8) {
        /*
            r6 = this;
            r5 = 0
            if (r7 == 0) goto L62
            int r1 = r7.getWebviewType()
            r0 = 1
            if (r1 != r0) goto L62
            java.lang.String r4 = "1"
            if (r8 != 0) goto L1d
            if (r7 == 0) goto L16
            java.lang.String r0 = r7.getWebUrl()
            if (r0 != 0) goto L18
        L16:
            java.lang.String r0 = ""
        L18:
            android.net.Uri r1 = android.net.Uri.parse(r0)
            goto L21
        L1d:
            android.net.Uri r1 = android.net.Uri.parse(r8)
        L21:
            java.lang.String r0 = "immersive_mode"
            java.lang.String r3 = r1.getQueryParameter(r0)     // Catch: java.lang.UnsupportedOperationException -> L51
            if (r7 == 0) goto L3a
            boolean r2 = r7.getUseOrdinaryWeb()     // Catch: java.lang.UnsupportedOperationException -> L51
        L2d:
            java.lang.String r0 = "topbar_type"
            java.lang.String r1 = r1.getQueryParameter(r0)     // Catch: java.lang.UnsupportedOperationException -> L51
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r4)     // Catch: java.lang.UnsupportedOperationException -> L51
            if (r0 != 0) goto L4f
            goto L3c
        L3a:
            r2 = 1
            goto L2d
        L3c:
            if (r1 == 0) goto L46
            java.lang.String r0 = "0"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)     // Catch: java.lang.UnsupportedOperationException -> L51
            if (r0 == 0) goto L60
        L46:
            if (r3 == 0) goto L4d
            boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r4)     // Catch: java.lang.UnsupportedOperationException -> L51
            goto L60
        L4d:
            if (r2 != 0) goto L60
        L4f:
            r5 = 1
            goto L60
        L51:
            r3 = move-exception
            java.lang.String r2 = "c.s.a.u.aw.com1.w.adp11"
            java.lang.String r1 = "isimm1mod1"
            java.lang.String r0 = "java/lang/UnsupportedOperationException"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r3, r2, r1, r0, r4)
            java.lang.String r0 = "AdPopUpWebPageWidget"
            com.ss.android.ugc.aweme.ad.base.log.AdALogHelper.LJ(r0, r3)
        L60:
            r5 = r5 ^ 1
        L62:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.landpage.AdLandPageServiceImpl.canShowOnFeed(com.ss.android.ugc.aweme.feed.model.AwemeRawAd, java.lang.String):boolean");
    }

    @Override // com.ss.android.ugc.aweme.landpage.IAdLandPageService
    public final void saveCurFeedBackAdInfo(String str, JSONObject jSONObject) throws JSONException {
        C522500KUj.b = str;
        if (jSONObject != null && jSONObject.length() > 0) {
            Pair<String, ? extends JSONObject> pair = C522500KUj.c;
            if (pair != null && Intrinsics.areEqual(pair.getFirst(), str)) {
                Iterator<String> itKeys = jSONObject.keys();
                Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    pair.getSecond().put(next, jSONObject.get(next));
                }
                return;
            }
            C522500KUj.c = new Pair<>(str, jSONObject);
        }
    }

    @Override // com.ss.android.ugc.aweme.landpage.IAdLandPageService
    public final boolean showPopUpWhenMaskShow(Context context, Aweme aweme) {
        AwemeRawAd awemeRawAdLIZIZ;
        String webUrl;
        String webTitle;
        if (context != null && aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && awemeRawAdLIZIZ.getMaskAutoShowWebType() > 0 && !TextUtils.isEmpty(awemeRawAdLIZIZ.getWebUrl())) {
            int maskAutoShowWebType = awemeRawAdLIZIZ.getMaskAutoShowWebType();
            int i = 3;
            if (maskAutoShowWebType != 1 && maskAutoShowWebType != 2) {
                if (maskAutoShowWebType == 3 || maskAutoShowWebType == 4) {
                    i = 1;
                }
            }
            C1552910qP8 c1552910qP8 = new C1552910qP8();
            c1552910qP8.LIZ = context;
            c1552910qP8.LIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
            AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme);
            String str = "";
            if (awemeRawAdLIZIZ2 == null || (webUrl = awemeRawAdLIZIZ2.getWebUrl()) == null) {
                webUrl = "";
            }
            c1552910qP8.LJ = webUrl;
            c1552910qP8.LJII = aweme.getAid();
            AwemeRawAd awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(aweme);
            if (awemeRawAdLIZIZ3 != null && (webTitle = awemeRawAdLIZIZ3.getWebTitle()) != null) {
                str = webTitle;
            }
            c1552910qP8.LJFF = str;
            c1552910qP8.LIZJ = i;
            c1552910qP8.LJIIIIZZ = true;
            C1555760qTj c1555760qTjLIZ = c1552910qP8.LIZ();
            AdPopUpWebPageCore.Companion.LIZLLL(awemeRawAdLIZIZ, "othershow");
            AdPopUpWebPageCore.Companion.LIZLLL(awemeRawAdLIZIZ, "realtime_click");
            return AdPopUpWebPageCore.Companion.LJ(c1555760qTjLIZ);
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.landpage.IAdLandPageService
    public final boolean openLynxSchema(Context context, String str) {
        if (context == null || TextUtils.isEmpty(str)) {
            return false;
        }
        Bundle bundle = new Bundle();
        bundle.putBoolean("is_lynx_landing_page", true);
        bundle.putBoolean("hide_nav_bar", true);
        bundle.putBoolean("hide_status_bar", false);
        bundle.putBoolean("bundle_nav_bar_status_padding", true);
        Uri uri = Uri.parse(str);
        if (uri.isHierarchical()) {
            bundle.putString("bundle_origin_url", uri.getQueryParameter("fallback_url"));
            if (TextUtils.equals(uri.getQueryParameter("async_layout"), ProfileManager.VERSION)) {
                bundle.putInt("lynx_preset_width_spec", View.MeasureSpec.makeMeasureSpec(UIUtils.getScreenWidth(context), 1073741824));
                bundle.putInt("lynx_preset_height_spec", View.MeasureSpec.makeMeasureSpec(UIUtils.getScreenHeight(context) - StatusBarUtil.getStatusBarHeight(), 1073741824));
                bundle.putBoolean("preset_safe_point", true);
                bundle.putInt("thread_strategy", ThreadStrategyForRendering.PART_ON_LAYOUT.id());
            }
        }
        InterfaceC1549190qJ8 interfaceC1549190qJ8LIZ = C1033090csi.LIZ.LIZ();
        if (interfaceC1549190qJ8LIZ != null) {
            Intrinsics.checkNotNull(str);
            interfaceC1549190qJ8LIZ.LJJIII(context, str, bundle);
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.landpage.IAdLandPageService
    public final InterfaceC1550590qLO createQponPopUpView(InterfaceC1547780qGr interfaceC1547780qGr, Context context, Bundle bundle) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new C1553050qPM().LIZ(interfaceC1547780qGr, context, bundle);
    }

    @Override // com.ss.android.ugc.aweme.landpage.IAdLandPageService
    public final boolean showAdLightWebPageView(Activity activity, final String str, Integer num) throws NumberFormatException {
        int iIntValue;
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = R.id._0d_res_0x7f0a0474;
        }
        C1552860qP3.LJ();
        final C1555950qU2 c1555950qU2LIZ = C1552860qP3.LIZ(iIntValue, activity);
        if (c1555950qU2LIZ != null && !c1555950qU2LIZ.LIZJ()) {
            if (AdVideoOptAB.LIZJ && !c1555950qU2LIZ.getNeedPreload()) {
                TimonTransmit.android_view_View_post(c1555950qU2LIZ, new Runnable() { // from class: X.0qP9
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() throws NumberFormatException {
                        c1555950qU2LIZ.show(str);
                    }
                });
                return true;
            }
            c1555950qU2LIZ.show(str);
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.landpage.IAdLandPageService
    public final IOpenUrlHintConfig getRifleOpenUrlHintConfig(final Activity activity, final String openUrl, final String cid, final Bundle paramsBundle) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(openUrl, "openUrl");
        Intrinsics.checkNotNullParameter(cid, "cid");
        Intrinsics.checkNotNullParameter(paramsBundle, "paramsBundle");
        return new IOpenUrlHintConfig(activity, paramsBundle, openUrl, cid) { // from class: X.0cuK
            public final Activity LIZ;
            public final String LIZIZ;
            public final String LIZJ;
            public final Bundle LIZLLL;
            public final String LJ;
            public final String LJFF;

            @Override // com.bytedance.ies.android.rifle.initializer.depend.business.ad.IOpenUrlHintConfig
            public final String getLogExtra() {
                return this.LJ;
            }

            @Override // com.bytedance.ies.android.rifle.initializer.depend.business.ad.IOpenUrlHintConfig
            public final String getOpenUrl() {
                return this.LIZIZ;
            }

            @Override // com.bytedance.ies.android.rifle.initializer.depend.business.ad.IOpenUrlHintConfig
            public final String getScheme() {
                return this.LIZLLL.getString("scheme");
            }

            @Override // com.bytedance.ies.android.rifle.initializer.depend.business.ad.IOpenUrlHintConfig
            public final int getTipsType() {
                return this.LIZLLL.getInt("tips_type");
            }

            @Override // com.bytedance.ies.android.rifle.initializer.depend.business.ad.IOpenUrlHintConfig
            public void onCloseEvent() {
                AdLogService.LJI().LIZ("draw_ad", "open_card_close", this.LIZJ, this.LJ, this.LJFF, null);
            }

            @Override // com.bytedance.ies.android.rifle.initializer.depend.business.ad.IOpenUrlHintConfig
            public void onJumpEvent() {
                AdLogService.LJI().LIZ("draw_ad", "open_card_jump", this.LIZJ, this.LJ, this.LJFF, null);
            }

            @Override // com.bytedance.ies.android.rifle.initializer.depend.business.ad.IOpenUrlHintConfig
            public final void openWithOpenUrl(String openUrl2) {
                Intrinsics.checkNotNullParameter(openUrl2, "openUrl");
                InterfaceC1549190qJ8 interfaceC1549190qJ8LIZ = C1033090csi.LIZ.LIZ();
                if (interfaceC1549190qJ8LIZ != null) {
                    interfaceC1549190qJ8LIZ.LIZIZ(this.LIZ, C1034100cuL.LIZ);
                }
            }

            {
                Intrinsics.checkNotNullParameter(activity, "activity");
                Intrinsics.checkNotNullParameter(openUrl, "mOpenUrl");
                Intrinsics.checkNotNullParameter(cid, "cid");
                Intrinsics.checkNotNullParameter(paramsBundle, "paramsBundle");
                this.LIZ = activity;
                this.LIZIZ = openUrl;
                this.LIZJ = cid;
                this.LIZLLL = paramsBundle;
                this.LJ = paramsBundle.getString("bundle_download_app_log_extra");
                this.LJFF = paramsBundle.getString("aweme_group_id");
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.landpage.IAdLandPageService
    public final boolean showLandPageAutoJumpBottomBar(Activity activity, String str, String str2, C1550150qKg appLinkModel) {
        List<String> adLandPageAutoJumpDialogWhiteList;
        Intrinsics.checkNotNullParameter(appLinkModel, "appLinkModel");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("url", str);
        eventMapBuilderNewBuilder.appendParam("cid", appLinkModel.LIZ);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("ad_h5_block_app_url", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.landpage.LandPageAutoJumperKt", "com.ss.android.ugc.aweme.landpage.LandPageAutoJumperKt", "showAutoJumpBottomBar", "(Landroid/app/Activity;Ljava/lang/String;Lcom/ss/android/ugc/aweme/main/service/AdAppLinkModel;)Z", ProfileManager.VERSION);
        String str3 = appLinkModel.LIZIZ;
        if (str3 != null && str3.length() != 0 && ((Boolean) LandPageAutoJumpButtonExp.LIZ.getValue()).booleanValue()) {
            Intent intent = new Intent();
            intent.setData(Uri.parse(str));
            AdLandingPageConfig adLandingPageConfigLIZJ = C1545000qCN.LIZJ();
            if (adLandingPageConfigLIZJ != null) {
                adLandPageAutoJumpDialogWhiteList = adLandingPageConfigLIZJ.getAdLandPageAutoJumpDialogWhiteList();
            } else {
                adLandPageAutoJumpDialogWhiteList = null;
            }
            if (str != null && adLandPageAutoJumpDialogWhiteList != null && (!adLandPageAutoJumpDialogWhiteList.isEmpty())) {
                for (String str4 : adLandPageAutoJumpDialogWhiteList) {
                    Intrinsics.checkNotNull(str4);
                    if (StringsKt__StringsJVMKt.startsWith$default(str, str4, false, 2, null)) {
                        if (ToolUtils.isInstalledApp(activity, intent) && activity != null) {
                            View viewFindViewById = activity.findViewById(R.id.v90);
                            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
                            C1033100csj.LIZIZ((ViewGroup) viewFindViewById, str, activity.getString(R.string.__res_0x7f11028e), appLinkModel.LIZ, appLinkModel.LIZIZ);
                            String strValueOf = String.valueOf(appLinkModel.LIZ);
                            String str5 = appLinkModel.LIZIZ;
                            IAdLogService iAdLogServiceLJI = AdLogService.LJI();
                            if (strValueOf == null) {
                                strValueOf = "";
                            }
                            C19818112Zc c19818112ZcLIZ = iAdLogServiceLJI.LIZ("landing_ad", "othershow", strValueOf, str5, null, null);
                            c19818112ZcLIZ.LIZLLL("landing_button_nonclosed_loop", "refer");
                            c19818112ZcLIZ.LJIIIZ();
                            return true;
                        }
                        return false;
                    }
                }
                return false;
            }
            return false;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.landpage.IAdLandPageService
    public final void showLandPageDialogFragment(Context context, Aweme aweme, String str, String str2, String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        if (!(context instanceof FragmentActivity)) {
            return;
        }
        LandPageDialogFragment landPageDialogFragment = new LandPageDialogFragment();
        landPageDialogFragment.setAweme(aweme);
        landPageDialogFragment.setEventType(str);
        landPageDialogFragment.setEnterMethod(str2);
        FragmentActivity fragmentActivity = (FragmentActivity) context;
        if (fragmentActivity.getSupportFragmentManager().findFragmentByTag(tag) == null) {
            FragmentTransaction fragmentTransactionBeginTransaction = fragmentActivity.getSupportFragmentManager().beginTransaction();
            Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "beginTransaction(...)");
            fragmentTransactionBeginTransaction.add(landPageDialogFragment, tag);
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        }
    }
}
