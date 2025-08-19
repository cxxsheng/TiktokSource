package com.ss.android.ugc.aweme.commercialize.bottomsheet;

import X.C08MJ;
import X.C1550160qKh;
import X.C1567270qmI;
import X.C1567310qmM;
import X.C1567320qmN;
import X.C1567330qmO;
import X.InterfaceC2282331EEy;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.webkit.WebView;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.android.rifle.initializer.depend.business.BaseUriLoadDelegate;
import com.bytedance.ies.android.rifle.initializer.depend.business.IBridgeMethodProvider;
import com.bytedance.ies.bullet.core.container.IBulletContainer;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.service.base.IMonitorReportService;
import com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod;
import com.bytedance.ies.bullet.service.base.web.IWebKitViewService;
import com.bytedance.ies.bullet.service.schema.SchemaModelUnion;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.ad.container.api.AdContainerServiceProvider;
import com.ss.android.ugc.aweme.ad.model.AdExtraParamsBundle;
import com.ss.android.ugc.aweme.bottomsheet.dialogfragment.AbsBottomSheetDialogFragment;
import com.ss.android.ugc.aweme.bottomsheet.dialogfragment.WebBottomSheetDialogFragment;
import com.ss.android.ugc.aweme.commercialize.depend.BottomSheetWebPageDependImpl;
import com.ss.android.ugc.aweme.commercialize.depend.IBottomSheetWebPageDepend;
import com.ss.android.ugc.aweme.commercialize.service.IBottomSheetWebPageService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.landpage.IAdLandPageService;
import com.ss.android.ugc.aweme.zhima.IBulletBusiness;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class BottomSheetWebPageServiceImpl implements IBottomSheetWebPageService {
    public static BottomSheetWebPageServiceImpl LJ() {
        return new BottomSheetWebPageServiceImpl();
    }

    public static IBottomSheetWebPageService LIZLLL() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IBottomSheetWebPageService.class, false);
        if (serviceFromMap != null) {
            return (IBottomSheetWebPageService) serviceFromMap;
        }
        return new BottomSheetWebPageServiceImpl();
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IBottomSheetWebPageService
    public final DialogFragment LIZJ(Bundle bundle, Aweme aweme) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        return AdContainerServiceProvider.LIZ().LJIJI(bundle, aweme);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IBottomSheetWebPageService
    public final AbsBottomSheetDialogFragment LIZIZ(int i, Bundle bundle, String webUrl) {
        List<InterfaceC2282331EEy> behaviorListenerList;
        WebBottomSheetDialogFragment webBottomSheetDialogFragment;
        WebBottomSheetDialogFragment webBottomSheetDialogFragment2;
        WebBottomSheetDialogFragment webBottomSheetDialogFragment3;
        Intrinsics.checkNotNullParameter(webUrl, "webUrl");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        IAdLandPageService.Companion.getClass();
        IBulletBusiness bulletBusiness = C1550160qKh.LIZ().getBulletBusiness();
        ContextProviderFactory contextProviderFactory = new ContextProviderFactory();
        C1567320qmN c1567320qmN = new C1567320qmN();
        C1567270qmI c1567270qmI = c1567320qmN.LIZ;
        c1567270qmI.LIZ = 2;
        c1567270qmI.LIZLLL = i;
        c1567270qmI.LIZIZ = false;
        C1567330qmO c1567330qmO = c1567320qmN.LIZIZ;
        c1567330qmO.LIZIZ = webUrl;
        c1567330qmO.LIZ = 58;
        c1567320qmN.LIZ.LJ = 3;
        final C1567310qmM c1567310qmM = new C1567310qmM(c1567320qmN.LIZ());
        IBridgeMethodProvider iBridgeMethodProvider = new IBridgeMethodProvider() { // from class: X.0qRV
            @Override // com.bytedance.ies.android.rifle.initializer.depend.business.IBridgeMethodProvider
            public final List<IBridgeMethod> createBridges(ContextProviderFactory providerFactory) {
                List<IBridgeMethod> arrayList;
                Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
                IBottomSheetWebPageDepend iBottomSheetWebPageDependLIZ = BottomSheetWebPageDependImpl.LIZ();
                if (iBottomSheetWebPageDependLIZ == null || (arrayList = iBottomSheetWebPageDependLIZ.LIZJ(providerFactory)) == null) {
                    arrayList = new ArrayList<>();
                }
                return CollectionsKt___CollectionsKt.plus((Collection) new ArrayList(), (Iterable) arrayList);
            }
        };
        AbsBottomSheetDialogFragment absBottomSheetDialogFragment = c1567310qmM.LIZJ;
        if ((absBottomSheetDialogFragment instanceof WebBottomSheetDialogFragment) && (webBottomSheetDialogFragment3 = (WebBottomSheetDialogFragment) absBottomSheetDialogFragment) != null) {
            webBottomSheetDialogFragment3.setBridgeMethodProvider(iBridgeMethodProvider);
        }
        contextProviderFactory.registerWeakHolder(IBulletBusiness.class, bulletBusiness);
        AbsBottomSheetDialogFragment absBottomSheetDialogFragment2 = c1567310qmM.LIZJ;
        if ((absBottomSheetDialogFragment2 instanceof WebBottomSheetDialogFragment) && (webBottomSheetDialogFragment2 = (WebBottomSheetDialogFragment) absBottomSheetDialogFragment2) != null) {
            webBottomSheetDialogFragment2.setContextProviderFactory(contextProviderFactory);
        }
        BaseUriLoadDelegate baseUriLoadDelegate = new BaseUriLoadDelegate() { // from class: X.0qJK
            @Override // com.bytedance.ies.android.rifle.initializer.depend.business.BaseUriLoadDelegate, com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
            public final void onKitViewCreate(Uri uri, IKitViewService iKitViewService) {
                InterfaceC895170YxM contextProviderFactory2;
                Intrinsics.checkNotNullParameter(uri, "uri");
                WebView webView = null;
                if (iKitViewService != null) {
                    contextProviderFactory2 = iKitViewService.getContextProviderFactory();
                } else {
                    contextProviderFactory2 = null;
                }
                if (contextProviderFactory2 instanceof ContextProviderFactory) {
                    InterfaceC895170YxM contextProviderFactory3 = iKitViewService.getContextProviderFactory();
                    Intrinsics.checkNotNull(contextProviderFactory3, "null cannot be cast to non-null type com.bytedance.ies.bullet.core.model.context.ContextProviderFactory");
                    IBulletBusiness iBulletBusiness = (IBulletBusiness) ((ContextProviderFactory) contextProviderFactory3).provideInstance(IBulletBusiness.class);
                    if (iBulletBusiness != null && (iKitViewService instanceof IWebKitViewService)) {
                        IWebKitViewService iWebKitViewService = (IWebKitViewService) iKitViewService;
                        View viewRealView = iWebKitViewService.realView();
                        if (viewRealView instanceof WebView) {
                            webView = (WebView) viewRealView;
                        }
                        iBulletBusiness.attachWebView(webView);
                        iBulletBusiness.attachWebJsBridge(iWebKitViewService.getMWebJsBridge());
                        iBulletBusiness.attachMonitor((IMonitorReportService) iWebKitViewService.getContext().getService(IMonitorReportService.class));
                    }
                }
            }

            @Override // com.bytedance.ies.android.rifle.initializer.depend.business.BaseUriLoadDelegate, com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
            public final void onLoadModelSuccess(Uri uri, IKitViewService iKitViewService, SchemaModelUnion schemaModelUnion) {
                InterfaceC895170YxM contextProviderFactory2;
                Intrinsics.checkNotNullParameter(uri, "uri");
                Intrinsics.checkNotNullParameter(schemaModelUnion, "schemaModelUnion");
                AdExtraParamsBundle adExtraParamsBundle = null;
                if (iKitViewService != null) {
                    contextProviderFactory2 = iKitViewService.getContextProviderFactory();
                } else {
                    contextProviderFactory2 = null;
                }
                if (contextProviderFactory2 instanceof ContextProviderFactory) {
                    InterfaceC895170YxM contextProviderFactory3 = iKitViewService.getContextProviderFactory();
                    Intrinsics.checkNotNull(contextProviderFactory3, "null cannot be cast to non-null type com.bytedance.ies.bullet.core.model.context.ContextProviderFactory");
                    ContextProviderFactory contextProviderFactory4 = (ContextProviderFactory) contextProviderFactory3;
                    IBulletBusiness iBulletBusiness = (IBulletBusiness) contextProviderFactory4.provideInstance(IBulletBusiness.class);
                    if (iBulletBusiness == null) {
                        return;
                    }
                    IBulletContainer iBulletContainer = (IBulletContainer) contextProviderFactory4.provideInstance(IBulletContainer.class);
                    if (iBulletContainer != null) {
                        adExtraParamsBundle = (AdExtraParamsBundle) iBulletContainer.extraSchemaModelOfType(AdExtraParamsBundle.class);
                    }
                    iBulletBusiness.attachSchemaModelUnion(schemaModelUnion);
                    iBulletBusiness.attachExtraParams(adExtraParamsBundle);
                }
            }
        };
        AbsBottomSheetDialogFragment absBottomSheetDialogFragment3 = c1567310qmM.LIZJ;
        if ((absBottomSheetDialogFragment3 instanceof WebBottomSheetDialogFragment) && (webBottomSheetDialogFragment = (WebBottomSheetDialogFragment) absBottomSheetDialogFragment3) != null) {
            webBottomSheetDialogFragment.setUriLoadDelegate(baseUriLoadDelegate);
        }
        InterfaceC2282331EEy interfaceC2282331EEy = new InterfaceC2282331EEy() { // from class: X.0qmK
            public final /* synthetic */ int LIZ = 58;

            @Override // X.InterfaceC2282331EEy
            public final void LIZ(int i2) {
                if (i2 == 1 && this.LIZ == 46) {
                    HashMap map = new HashMap();
                    map.put("enter_method", "feeds");
                    map.put("enter_from", "");
                    TrackerAttributionWrapper.LIZJ("ads_explain_click", "com.ss.android.ugc.aweme.commercialize.bottomsheet.BottomSheetWebPageServiceImpl", "com.ss.android.ugc.aweme.commercialize.bottomsheet.BottomSheetWebPageServiceImpl$createAdExplainDialogFragment$4", "onBehavior", "(I)V", "0", map);
                }
            }
        };
        AbsBottomSheetDialogFragment absBottomSheetDialogFragment4 = c1567310qmM.LIZJ;
        if (absBottomSheetDialogFragment4 != null && (behaviorListenerList = absBottomSheetDialogFragment4.getBehaviorListenerList()) != null) {
            behaviorListenerList.add(interfaceC2282331EEy);
        }
        c1567310qmM.LIZ(new C08MJ() { // from class: X.0qmS
            @Override // X.C08MJ
            public final void onClick(int i2) {
                AbsBottomSheetDialogFragment absBottomSheetDialogFragment5 = c1567310qmM.LIZJ;
                if (absBottomSheetDialogFragment5 != null) {
                    absBottomSheetDialogFragment5.dismiss();
                }
            }
        });
        AbsBottomSheetDialogFragment absBottomSheetDialogFragment5 = c1567310qmM.LIZJ;
        if (absBottomSheetDialogFragment5 != null) {
            absBottomSheetDialogFragment5.setArguments(bundle);
        }
        return c1567310qmM.LIZJ;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.IBottomSheetWebPageService
    public final AbsBottomSheetDialogFragment LIZ(int i, String webUrl, final Bundle bundle, final FragmentActivity fragmentActivity) {
        WebBottomSheetDialogFragment webBottomSheetDialogFragment;
        WebBottomSheetDialogFragment webBottomSheetDialogFragment2;
        WebBottomSheetDialogFragment webBottomSheetDialogFragment3;
        Intrinsics.checkNotNullParameter(webUrl, "webUrl");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        IAdLandPageService.Companion.getClass();
        IBulletBusiness bulletBusiness = C1550160qKh.LIZ().getBulletBusiness();
        ContextProviderFactory contextProviderFactory = new ContextProviderFactory();
        C1567320qmN c1567320qmN = new C1567320qmN();
        C1567270qmI c1567270qmI = c1567320qmN.LIZ;
        c1567270qmI.LIZ = 2;
        c1567270qmI.LIZLLL = i;
        c1567270qmI.LIZIZ = true;
        C1567330qmO c1567330qmO = c1567320qmN.LIZIZ;
        c1567330qmO.LIZIZ = webUrl;
        c1567330qmO.LIZ = 65280;
        c1567320qmN.LIZ.LJ = 4;
        final C1567310qmM c1567310qmM = new C1567310qmM(c1567320qmN.LIZ());
        IBridgeMethodProvider iBridgeMethodProvider = new IBridgeMethodProvider() { // from class: X.0qRW
            @Override // com.bytedance.ies.android.rifle.initializer.depend.business.IBridgeMethodProvider
            public final List<IBridgeMethod> createBridges(ContextProviderFactory providerFactory) {
                List<IBridgeMethod> arrayList;
                Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
                IBottomSheetWebPageDepend iBottomSheetWebPageDependLIZ = BottomSheetWebPageDependImpl.LIZ();
                if (iBottomSheetWebPageDependLIZ == null || (arrayList = iBottomSheetWebPageDependLIZ.LIZJ(providerFactory)) == null) {
                    arrayList = new ArrayList<>();
                }
                return CollectionsKt___CollectionsKt.plus((Collection) new ArrayList(), (Iterable) arrayList);
            }
        };
        AbsBottomSheetDialogFragment absBottomSheetDialogFragment = c1567310qmM.LIZJ;
        if ((absBottomSheetDialogFragment instanceof WebBottomSheetDialogFragment) && (webBottomSheetDialogFragment3 = (WebBottomSheetDialogFragment) absBottomSheetDialogFragment) != null) {
            webBottomSheetDialogFragment3.setBridgeMethodProvider(iBridgeMethodProvider);
        }
        contextProviderFactory.registerWeakHolder(IBulletBusiness.class, bulletBusiness);
        AbsBottomSheetDialogFragment absBottomSheetDialogFragment2 = c1567310qmM.LIZJ;
        if ((absBottomSheetDialogFragment2 instanceof WebBottomSheetDialogFragment) && (webBottomSheetDialogFragment2 = (WebBottomSheetDialogFragment) absBottomSheetDialogFragment2) != null) {
            webBottomSheetDialogFragment2.setContextProviderFactory(contextProviderFactory);
        }
        BaseUriLoadDelegate baseUriLoadDelegate = new BaseUriLoadDelegate() { // from class: X.0qJL
            @Override // com.bytedance.ies.android.rifle.initializer.depend.business.BaseUriLoadDelegate, com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
            public final void onKitViewCreate(Uri uri, IKitViewService iKitViewService) {
                ContextProviderFactory contextProviderFactory2;
                IBulletBusiness iBulletBusiness;
                Intrinsics.checkNotNullParameter(uri, "uri");
                InterfaceC895170YxM contextProviderFactory3 = null;
                if (iKitViewService != null) {
                    contextProviderFactory3 = iKitViewService.getContextProviderFactory();
                }
                if ((contextProviderFactory3 instanceof ContextProviderFactory) && (contextProviderFactory2 = (ContextProviderFactory) contextProviderFactory3) != null && (iBulletBusiness = (IBulletBusiness) contextProviderFactory2.provideInstance(IBulletBusiness.class)) != null && (iKitViewService instanceof IWebKitViewService)) {
                    IWebKitViewService iWebKitViewService = (IWebKitViewService) iKitViewService;
                    if (iWebKitViewService.realView() instanceof WebView) {
                        View viewRealView = iWebKitViewService.realView();
                        Intrinsics.checkNotNull(viewRealView, "null cannot be cast to non-null type android.webkit.WebView");
                        iBulletBusiness.attachWebView((WebView) viewRealView);
                    }
                    iBulletBusiness.attachWebJsBridge(iWebKitViewService.getMWebJsBridge());
                    iBulletBusiness.attachMonitor((IMonitorReportService) iWebKitViewService.getContext().getService(IMonitorReportService.class));
                }
            }

            @Override // com.bytedance.ies.android.rifle.initializer.depend.business.BaseUriLoadDelegate, com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
            public final void onLoadModelSuccess(Uri uri, IKitViewService iKitViewService, SchemaModelUnion schemaModelUnion) {
                InterfaceC895170YxM contextProviderFactory2;
                ContextProviderFactory contextProviderFactory3;
                IBulletBusiness iBulletBusiness;
                InterfaceC895170YxM contextProviderFactory4;
                ContextProviderFactory contextProviderFactory5;
                IBulletContainer iBulletContainer;
                Intrinsics.checkNotNullParameter(uri, "uri");
                Intrinsics.checkNotNullParameter(schemaModelUnion, "schemaModelUnion");
                AdExtraParamsBundle adExtraParamsBundle = null;
                if (iKitViewService != null) {
                    contextProviderFactory2 = iKitViewService.getContextProviderFactory();
                } else {
                    contextProviderFactory2 = null;
                }
                if ((contextProviderFactory2 instanceof ContextProviderFactory) && (contextProviderFactory3 = (ContextProviderFactory) contextProviderFactory2) != null && (iBulletBusiness = (IBulletBusiness) contextProviderFactory3.provideInstance(IBulletBusiness.class)) != null) {
                    if (iKitViewService != null) {
                        contextProviderFactory4 = iKitViewService.getContextProviderFactory();
                    } else {
                        contextProviderFactory4 = null;
                    }
                    if ((contextProviderFactory4 instanceof ContextProviderFactory) && (contextProviderFactory5 = (ContextProviderFactory) contextProviderFactory4) != null && (iBulletContainer = (IBulletContainer) contextProviderFactory5.provideInstance(IBulletContainer.class)) != null) {
                        adExtraParamsBundle = (AdExtraParamsBundle) iBulletContainer.extraSchemaModelOfType(AdExtraParamsBundle.class);
                    }
                    iBulletBusiness.attachSchemaModelUnion(schemaModelUnion);
                    iBulletBusiness.attachExtraParams(adExtraParamsBundle);
                }
            }
        };
        AbsBottomSheetDialogFragment absBottomSheetDialogFragment3 = c1567310qmM.LIZJ;
        if ((absBottomSheetDialogFragment3 instanceof WebBottomSheetDialogFragment) && (webBottomSheetDialogFragment = (WebBottomSheetDialogFragment) absBottomSheetDialogFragment3) != null) {
            webBottomSheetDialogFragment.setUriLoadDelegate(baseUriLoadDelegate);
        }
        c1567310qmM.LIZ(new C08MJ() { // from class: X.0qmJ
            @Override // X.C08MJ
            public final void onClick(int i2) {
                if (i2 == 5) {
                    C1033090csi.LIZ.LIZ().LJIILLIIL(fragmentActivity, bundle.getString("aweme_id"), "");
                    return;
                }
                AbsBottomSheetDialogFragment absBottomSheetDialogFragment4 = c1567310qmM.LIZJ;
                if (absBottomSheetDialogFragment4 == null) {
                    return;
                }
                absBottomSheetDialogFragment4.dismiss();
            }
        });
        AbsBottomSheetDialogFragment absBottomSheetDialogFragment4 = c1567310qmM.LIZJ;
        if (absBottomSheetDialogFragment4 != null) {
            absBottomSheetDialogFragment4.setArguments(bundle);
        }
        return c1567310qmM.LIZJ;
    }
}
