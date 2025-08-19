package com.ss.android.ugc.aweme;

import X.AbstractC1506330pC0;
import X.AbstractC1531560pqh;
import X.AbstractC1548420qHt;
import X.AbstractC1549270qJG;
import X.C01Z8;
import X.C0LZW;
import X.C0WV1;
import X.C1271920j5v;
import X.C1504670p9K;
import X.C1530190poU;
import X.C1532150pre;
import X.C1533400ptf;
import X.C1544500qBZ;
import X.C1544540qBd;
import X.C1549300qJJ;
import X.C1550150qKg;
import X.C1550160qKh;
import X.C1552160qNv;
import X.C1552880qP5;
import X.C1554520qRj;
import X.C1554560qRn;
import X.C1555220qSr;
import X.C1555230qSs;
import X.C1555350qT4;
import X.C1556020qU9;
import X.C1556130qUK;
import X.C1558510qYA;
import X.C19577511bu;
import X.C20715515v4;
import X.C2078507yO;
import X.C410660Fwj;
import X.C544270LGc;
import X.C805940Vcj;
import X.C930390aD4;
import X.InterfaceC1530200poV;
import X.InterfaceC1549190qJ8;
import X.InterfaceC1553080qPP;
import X.InterfaceC1555200qSp;
import X.InterfaceC1555210qSq;
import X.InterfaceC1555240qSt;
import X.RunnableC1549400qJT;
import Y.ACListenerS26S0200000_13;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Window;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import bolts.Continuation;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.dux.toast.DuxToastCenterLocation;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.dux.toast.PopupToast;
import com.bytedance.ies.android.base.runtime.depend.IAppLogDepend;
import com.bytedance.ies.bullet.core.BulletContext;
import com.bytedance.ies.bullet.core.BulletRLContext;
import com.bytedance.ies.bullet.core.container.IBulletContainer;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.kit.web.SSWebView;
import com.bytedance.ies.bullet.kit.web.export.BulletWebViewClient;
import com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod;
import com.bytedance.ies.bullet.service.base.resourceloader.config.CustomLoaderConfig;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.web.jsbridge.IESJsBridge;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.im.infra.utils.LayoutParamsExtKt;
import com.ss.android.constants.CommonConstants;
import com.ss.android.download.api.model.DeepLink;
import com.ss.android.downloadad.api.AdWebViewDownloadManager;
import com.ss.android.downloadad.api.download.AdDownloadModel;
import com.ss.android.newmedia.data.AppBaseUtils;
import com.ss.android.newmedia.eplatform.api.EPlatformApi;
import com.ss.android.newmedia.eplatform.api.EPlatformSafetyResponse;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.bullet.container.IBulletRootContainer;
import com.ss.android.ugc.aweme.ad.container.api.AdContainerServiceProvider;
import com.ss.android.ugc.aweme.ad.container.api.IAdContainerService;
import com.ss.android.ugc.aweme.ad.download.AppDownloadServiceDelegate;
import com.ss.android.ugc.aweme.ad.preload.AdLandPagePreloadServiceImpl;
import com.ss.android.ugc.aweme.ad.preload.IAdLandPagePreloadService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.bullet.api.IBulletService;
import com.ss.android.ugc.aweme.bullet.impl.BulletService;
import com.ss.android.ugc.aweme.commercialize.AdCardServiceImpl;
import com.ss.android.ugc.aweme.commercialize.feed.FeedRawAdLogServiceImpl;
import com.ss.android.ugc.aweme.commercialize.search.service.CommercialFlowFeedService;
import com.ss.android.ugc.aweme.commercialize.search.service.ICommercialFlowFeedService;
import com.ss.android.ugc.aweme.commercialize.service.IAdRouterTaskFactoryService;
import com.ss.android.ugc.aweme.commercialize.service.ISendTrackService;
import com.ss.android.ugc.aweme.commercialize.utils.AdOpenUtilsService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.CardStruct;
import com.ss.android.ugc.aweme.lancet.network.CookieMonitor;
import com.ss.android.ugc.aweme.landpage.IAdLandPageService;
import com.ss.android.ugc.aweme.local_test.LocalTest;
import com.ss.android.ugc.aweme.services.IMainService;
import com.ss.android.ugc.aweme.services.MainServiceImpl;
import com.ss.android.ugc.aweme.setting.AppLinkWeChatInterceptAB;
import com.ss.android.ugc.aweme.utils.AdWebLoader;
import com.ss.android.ugc.aweme.utils.GeckoUtils;
import com.ss.android.ugc.aweme.zhima.IBulletBusiness;
import com.xiaomi.mipush.sdk.Constants;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS329S0000000_31;
import kotlin.jvm.internal.ALambdaS156S1100000_31;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class AdLandPageDependImpl implements InterfaceC1549190qJ8 {
    public final C19577511bu LIZ = new C19577511bu();

    @Override // X.InterfaceC1549190qJ8
    public final void LJIL() {
    }

    @Override // X.InterfaceC1549190qJ8
    public final String LIZJ() {
        return String.valueOf(C1271920j5v.LIZ);
    }

    @Override // X.InterfaceC1549190qJ8
    public final void LJJIJLIJ() {
        C1532150pre.LJ.getClass();
    }

    @Override // X.InterfaceC1549190qJ8
    public final String LJJIL() {
        String API_URL_PREFIX_SI = CommonConstants.LIZIZ;
        Intrinsics.checkNotNullExpressionValue(API_URL_PREFIX_SI, "API_URL_PREFIX_SI");
        return API_URL_PREFIX_SI;
    }

    @Override // X.InterfaceC1549190qJ8
    public final void LJ() {
        InterfaceC1553080qPP depend;
        IAdContainerService iAdContainerServiceLIZIZ = AdContainerServiceProvider.LIZIZ();
        if (iAdContainerServiceLIZIZ != null && (depend = iAdContainerServiceLIZIZ.getDepend()) != null) {
            depend.LJ();
        }
    }

    @Override // X.InterfaceC1549190qJ8
    public final Aweme getCardAweme() {
        return AdCardServiceImpl.LIZ().getCardAweme();
    }

    @Override // X.InterfaceC1549190qJ8
    public final CardStruct getCardCouponDialogInfo() {
        return AdCardServiceImpl.LIZ().getCardCouponDialogInfo();
    }

    @Override // X.InterfaceC1549190qJ8
    public final Map<String, String> getCardDataMap() {
        return AdCardServiceImpl.LIZ().getCardDataMap();
    }

    @Override // X.InterfaceC1549190qJ8
    public final CardStruct getCardInfo() {
        return AdCardServiceImpl.LIZ().getCardInfo();
    }

    @Override // X.InterfaceC1549190qJ8
    public final CardStruct getCardMaskInfo() {
        return AdCardServiceImpl.LIZ().getCardMaskInfo();
    }

    @Override // X.InterfaceC1549190qJ8
    public final CardStruct getCloudGameCardInfo() {
        return AdCardServiceImpl.LIZ().getCloudGameCardInfo();
    }

    @Override // X.InterfaceC1549190qJ8
    public final String getSessionId() {
        IMainService iMainServiceCreateIMainServicebyMonsterPlugin = MainServiceImpl.createIMainServicebyMonsterPlugin(false);
        if (iMainServiceCreateIMainServicebyMonsterPlugin != null) {
            return iMainServiceCreateIMainServicebyMonsterPlugin.getSessionId();
        }
        return null;
    }

    @Override // X.InterfaceC1549190qJ8
    public final boolean LJIIIIZZ() {
        InterfaceC1553080qPP depend;
        IAdContainerService iAdContainerServiceLIZIZ = AdContainerServiceProvider.LIZIZ();
        if (iAdContainerServiceLIZIZ != null && (depend = iAdContainerServiceLIZIZ.getDepend()) != null) {
            return depend.LJIIIIZZ();
        }
        return false;
    }

    @Override // X.InterfaceC1549190qJ8
    public final List<Pattern> LJIIIZ() {
        C1532150pre.LJ.getClass();
        List listLIZJ = C1532150pre.LIZJ();
        Intrinsics.checkNotNullExpressionValue(listLIZJ, "offlineHostPrefix(...)");
        return CollectionsKt___CollectionsKt.toMutableList((Collection) listLIZJ);
    }

    @Override // X.InterfaceC1549190qJ8
    public final List<String> LJJJJZ() {
        try {
            List<String> allowJumpList = C01Z8.LIZIZ.LIZ.getAdLandingPageConfig().getAllowJumpList();
            if (allowJumpList == null) {
                return CollectionsKt__CollectionsKt.emptyList();
            }
            return allowJumpList;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.adl5", "allmiappjuli", "java/lang/Exception", ProfileManager.VERSION);
            return new ArrayList();
        }
    }

    @Override // X.InterfaceC1549190qJ8
    public final boolean LJJJLIIL() {
        boolean zBooleanValue = false;
        try {
            Boolean allowJumpControlEnable = C01Z8.LIZIZ.LIZ.getAdLandingPageConfig().getAllowJumpControlEnable();
            if (allowJumpControlEnable != null) {
                zBooleanValue = allowJumpControlEnable.booleanValue();
                return zBooleanValue;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.adl5", "allmiappjucon10ena", "java/lang/Exception", ProfileManager.VERSION);
        }
        return zBooleanValue;
    }

    @Override // X.InterfaceC1549190qJ8
    public final void LJIIZILJ(String str) {
        CookieMonitor.checkCookie(str);
    }

    @Override // X.InterfaceC1549190qJ8
    public final void LJJIIZI(SSWebView sSWebView) {
        C0WV1.LIZ(sSWebView);
    }

    @Override // X.InterfaceC1549190qJ8
    public void onSsoUrlEvent(String str) {
        LocalTest.get().onUrlEvent(str);
    }

    @Override // X.InterfaceC1549190qJ8
    public final boolean LJII(String str) {
        return AdOpenUtilsService.LIZ().LJII(str);
    }

    @Override // X.InterfaceC1549190qJ8
    public final String LJJJJ(int i) {
        String strLIZ = C1558510qYA.LIZ(i);
        Intrinsics.checkNotNullExpressionValue(strLIZ, "mapAppAdFrom(...)");
        return strLIZ;
    }

    @Override // X.InterfaceC1549190qJ8
    public final int LJFF(String str) {
        InterfaceC1553080qPP depend;
        IAdContainerService iAdContainerServiceLIZIZ = AdContainerServiceProvider.LIZIZ();
        if (iAdContainerServiceLIZIZ != null && (depend = iAdContainerServiceLIZIZ.getDepend()) != null) {
            return depend.LJFF(str);
        }
        return 0;
    }

    @Override // X.InterfaceC1549190qJ8
    public final void LJIILJJIL(AbstractC1549270qJG abstractC1549270qJG) {
        InterfaceC1555200qSp interfaceC1555200qSp;
        if ((abstractC1549270qJG instanceof C1549300qJJ) && (interfaceC1555200qSp = (InterfaceC1555200qSp) abstractC1549270qJG.b.get(InterfaceC1555200qSp.class)) != null) {
            interfaceC1555200qSp.LIZ();
        }
    }

    @Override // X.InterfaceC1549190qJ8
    public final List<IBridgeMethod> LJJIJIIJI(ContextProviderFactory providerFactory) {
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        ArrayList arrayList = new ArrayList();
        Object objCreateOpenSchemaMethod = MainServiceImpl.createIMainServicebyMonsterPlugin(false).createOpenSchemaMethod(providerFactory);
        if ((objCreateOpenSchemaMethod instanceof AbstractC1506330pC0) && objCreateOpenSchemaMethod != null) {
            arrayList.add(objCreateOpenSchemaMethod);
        }
        return arrayList;
    }

    @Override // X.InterfaceC1549190qJ8
    public final void LJJJJLL(IBulletRootContainer iBulletRootContainer) {
        IBulletBusiness bulletBusiness;
        IAdLandPageService.Companion.getClass();
        IAdLandPageService iAdLandPageServiceLIZ = C1550160qKh.LIZ();
        if (iBulletRootContainer != null) {
            bulletBusiness = iBulletRootContainer.getBulletBusiness();
        } else {
            bulletBusiness = null;
        }
        InterfaceC1555240qSt downloadBusiness = iAdLandPageServiceLIZ.getDownloadBusiness(bulletBusiness);
        if (downloadBusiness != null) {
            downloadBusiness.LIZIZ();
        }
    }

    @Override // X.InterfaceC1549190qJ8
    public final List<IBridgeMethod> createJSDownloadMethods(ContextProviderFactory providerFactory) {
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        List<IBridgeMethod> listCreateJSDownloadMethods = MainServiceImpl.createIMainServicebyMonsterPlugin(false).createJSDownloadMethods(providerFactory);
        Intrinsics.checkNotNullExpressionValue(listCreateJSDownloadMethods, "createJSDownloadMethods(...)");
        return listCreateJSDownloadMethods;
    }

    @Override // X.InterfaceC1549190qJ8
    public final String getChannelPath(String str) {
        IAdLandPagePreloadService iAdLandPagePreloadServiceLJIILL;
        if (TextUtils.isEmpty(str) || (iAdLandPagePreloadServiceLJIILL = AdLandPagePreloadServiceImpl.LJIILL()) == null) {
            return "";
        }
        return GeckoUtils.getChannelPath(iAdLandPagePreloadServiceLJIILL.LJIILJJIL(iAdLandPagePreloadServiceLJIILL.LJIIIIZZ(str)), str);
    }

    @Override // X.InterfaceC1549190qJ8
    public final List<IBridgeMethod> LJIJI(ContextProviderFactory providerFactory) {
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        ArrayList arrayList = new ArrayList();
        IESJsBridge iESJsBridge = (IESJsBridge) providerFactory.provideInstance(IESJsBridge.class);
        arrayList.add(C1544540qBd.LIZ(providerFactory, IBridgeMethod.Access.PRIVATE, new C1552160qNv(iESJsBridge), "closeLoading"));
        arrayList.add(C1544540qBd.LIZ(providerFactory, IBridgeMethod.Access.PRIVATE, new C805940Vcj(iESJsBridge), "didFinishLoad"));
        return arrayList;
    }

    @Override // X.InterfaceC1549190qJ8
    public final void LJJII(IBulletContainer iBulletContainer) {
        BulletContext bulletContext;
        if (iBulletContainer != null && (bulletContext = iBulletContainer.getBulletContext()) != null) {
            BulletRLContext resourceContext = bulletContext.getResourceContext();
            CustomLoaderConfig customLoaderConfig = new CustomLoaderConfig(false);
            customLoaderConfig.setPriorityHigh(CollectionsKt__CollectionsKt.mutableListOf(AdWebLoader.class));
            resourceContext.LIZ(customLoaderConfig);
        }
    }

    @Override // X.InterfaceC1549190qJ8
    public final boolean LJJIJIIJIL(String str) {
        if (!TextUtils.isEmpty(str)) {
            try {
                return TextUtils.equals(Uri.parse(str).getQueryParameter("bbb815f4751d8b93e7f52e43a9a5c429"), ProfileManager.VERSION);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.new3.epl.blo16", "shobl", "java/lang/Exception", ProfileManager.VERSION);
                return false;
            }
        }
        return false;
    }

    @Override // X.InterfaceC1549190qJ8
    public final Map<String, Object> LJJIJL(IBulletRootContainer iBulletRootContainer) {
        if (iBulletRootContainer instanceof C1549300qJJ) {
            InterfaceC1555200qSp interfaceC1555200qSp = (InterfaceC1555200qSp) ((AbstractC1549270qJG) iBulletRootContainer).b.get(InterfaceC1555200qSp.class);
            if (interfaceC1555200qSp != null) {
                return MapsKt__MapsJVMKt.mapOf(new Pair("local_obj", interfaceC1555200qSp.LJI()));
            }
            return MapsKt__MapsKt.emptyMap();
        }
        return MapsKt__MapsKt.emptyMap();
    }

    @Override // X.InterfaceC1549190qJ8
    public final List<IBridgeMethod> LJJJJJL(ContextProviderFactory providerFactory) {
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        ArrayList arrayList = new ArrayList();
        IESJsBridge iESJsBridge = (IESJsBridge) providerFactory.provideInstance(IESJsBridge.class);
        if (iESJsBridge != null) {
            C1552880qP5 c1552880qP5 = new C1552880qP5(null, iESJsBridge);
            arrayList.add(C1544540qBd.LIZ(providerFactory, IBridgeMethod.Access.PRIVATE, c1552880qP5, "openPanel"));
            arrayList.add(C1544540qBd.LIZ(providerFactory, IBridgeMethod.Access.PRIVATE, c1552880qP5, "openLightLandingPage"));
            arrayList.add(C1544540qBd.LIZ(providerFactory, IBridgeMethod.Access.PRIVATE, c1552880qP5, "closeLightLandingPage"));
            arrayList.add(C1544540qBd.LIZ(providerFactory, IBridgeMethod.Access.PRIVATE, c1552880qP5, "updateWebViewPresentedHeight"));
        }
        return arrayList;
    }

    @Override // X.InterfaceC1549190qJ8
    public final List<IBridgeMethod> LJIJJ(ContextProviderFactory providerFactory) {
        InterfaceC1555210qSq interfaceC1555210qSqCreateAdCardMethod;
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        ArrayList arrayList = new ArrayList();
        IESJsBridge iESJsBridge = (IESJsBridge) providerFactory.provideInstance(IESJsBridge.class);
        Object objProvideInstance = providerFactory.provideInstance(Context.class);
        C2078507yO c2078507yO = (C2078507yO) providerFactory.provideInstance(C2078507yO.class);
        if (objProvideInstance != null) {
            if (iESJsBridge != null) {
                interfaceC1555210qSqCreateAdCardMethod = AdCardServiceImpl.LIZ().createAdCardMethod(new WeakReference<>(objProvideInstance));
                interfaceC1555210qSqCreateAdCardMethod.LIZJ(iESJsBridge);
            } else if (c2078507yO != null) {
                interfaceC1555210qSqCreateAdCardMethod = AdCardServiceImpl.LIZ().createAdCardMethod(new WeakReference<>(objProvideInstance));
                interfaceC1555210qSqCreateAdCardMethod.LJII(c2078507yO);
            }
            arrayList.add(C1544540qBd.LIZ(providerFactory, IBridgeMethod.Access.PRIVATE, interfaceC1555210qSqCreateAdCardMethod, "cardClick"));
            arrayList.add(C1544540qBd.LIZ(providerFactory, IBridgeMethod.Access.PRIVATE, interfaceC1555210qSqCreateAdCardMethod, "cardStatus"));
            arrayList.add(C1544540qBd.LIZ(providerFactory, IBridgeMethod.Access.PRIVATE, interfaceC1555210qSqCreateAdCardMethod, "closeCardDialog"));
            arrayList.add(C1544540qBd.LIZ(providerFactory, IBridgeMethod.Access.PRIVATE, interfaceC1555210qSqCreateAdCardMethod, "openHalfScreenForm"));
            arrayList.add(C1544540qBd.LIZ(providerFactory, IBridgeMethod.Access.PRIVATE, interfaceC1555210qSqCreateAdCardMethod, "callNativePhone"));
            arrayList.add(C1544540qBd.LIZ(providerFactory, IBridgeMethod.Access.PRIVATE, interfaceC1555210qSqCreateAdCardMethod, "download_click"));
            arrayList.add(C1544540qBd.LIZ(providerFactory, IBridgeMethod.Access.PRIVATE, interfaceC1555210qSqCreateAdCardMethod, "setCard"));
            arrayList.add(C1544540qBd.LIZ(providerFactory, IBridgeMethod.Access.PRIVATE, interfaceC1555210qSqCreateAdCardMethod, "closeAdModal"));
            arrayList.add(C1544540qBd.LIZ(providerFactory, IBridgeMethod.Access.PRIVATE, interfaceC1555210qSqCreateAdCardMethod, "modalInteractionURL"));
            arrayList.add(C1544540qBd.LIZ(providerFactory, IBridgeMethod.Access.PRIVATE, interfaceC1555210qSqCreateAdCardMethod, "showModalPage"));
            arrayList.add(C1544540qBd.LIZ(providerFactory, IBridgeMethod.Access.PRIVATE, interfaceC1555210qSqCreateAdCardMethod, "setModalSize"));
            arrayList.add(C1544540qBd.LIZ(providerFactory, IBridgeMethod.Access.PRIVATE, interfaceC1555210qSqCreateAdCardMethod, "cardInteriorShow"));
            arrayList.add(C1544540qBd.LIZ(providerFactory, IBridgeMethod.Access.PRIVATE, interfaceC1555210qSqCreateAdCardMethod, "dontCloseMaskOnResume"));
        }
        arrayList.add(new C1555230qSs(providerFactory));
        arrayList.add(new C544270LGc(providerFactory));
        arrayList.add(new C1504670p9K(providerFactory));
        return arrayList;
    }

    @Override // X.InterfaceC1549190qJ8
    public final void LJJJIL(String str) {
        Lazy lazy = LazyKt__LazyJVMKt.lazy(AFLambdaS329S0000000_31.get$arr$(220));
        C1530190poU c1530190poU = (C1530190poU) lazy.getValue();
        if (c1530190poU != null && !CollectionUtils.isEmpty(c1530190poU.LIZ)) {
            Iterator<InterfaceC1530200poV> it = c1530190poU.LIZ.iterator();
            while (it.hasNext()) {
                InterfaceC1530200poV next = it.next();
                if ((next instanceof AbstractC1531560pqh) && ((AbstractC1531560pqh) next).LIZ) {
                    it.remove();
                }
            }
        }
        IAdLandPagePreloadService iAdLandPagePreloadServiceLJIILL = AdLandPagePreloadServiceImpl.LJIILL();
        if (iAdLandPagePreloadServiceLJIILL != null) {
            if (!TextUtils.isEmpty(null)) {
                String strLJIILJJIL = iAdLandPagePreloadServiceLJIILL.LJIILJJIL("feed");
                if (!TextUtils.isEmpty(strLJIILJJIL)) {
                    C1530190poU c1530190poU2 = (C1530190poU) lazy.getValue();
                    String strLJ = C1532150pre.LJ.LJ(strLJIILJJIL);
                    Intrinsics.checkNotNullExpressionValue(strLJ, "offlineRootDir(...)");
                    C1555350qT4 c1555350qT4 = new C1555350qT4(strLJ, null, "feed");
                    synchronized (c1530190poU2) {
                        c1530190poU2.LIZ.add(c1555350qT4);
                    }
                }
                String strLJIILJJIL2 = iAdLandPagePreloadServiceLJIILL.LJIILJJIL("splash");
                if (!TextUtils.isEmpty(strLJIILJJIL2)) {
                    C1530190poU c1530190poU3 = (C1530190poU) lazy.getValue();
                    String strLJ2 = C1532150pre.LJ.LJ(strLJIILJJIL2);
                    Intrinsics.checkNotNullExpressionValue(strLJ2, "offlineRootDir(...)");
                    c1530190poU3.LIZ(new C1555350qT4(strLJ2, null, "splash"));
                }
            }
            if (!TextUtils.isEmpty(str)) {
                String strLJIILJJIL3 = iAdLandPagePreloadServiceLJIILL.LJIILJJIL("lynx_feed");
                if (!TextUtils.isEmpty(strLJIILJJIL3)) {
                    C1530190poU c1530190poU4 = (C1530190poU) lazy.getValue();
                    String strLJ3 = C1532150pre.LJ.LJ(strLJIILJJIL3);
                    Intrinsics.checkNotNullExpressionValue(strLJ3, "offlineRootDir(...)");
                    c1530190poU4.LIZ(new C1555350qT4(strLJ3, str, "lynx_feed"));
                }
            }
        }
    }

    @Override // X.InterfaceC1549190qJ8
    public final void LJJ(Context context, SSWebView sSWebView) {
        C0WV1.LIZIZ(context, sSWebView);
    }

    @Override // X.InterfaceC1549190qJ8
    public final boolean LIZIZ(Context context, Aweme aweme) {
        return C1555220qSr.LIZ.LIZJ(context, aweme);
    }

    @Override // X.InterfaceC1549190qJ8
    public final String LJJJJI(int i, String str) {
        return AbstractC1548420qHt.LIZ(i, str);
    }

    @Override // X.InterfaceC1549190qJ8
    public final JSONObject LIZ(Context context, Aweme aweme) {
        return FeedRawAdLogServiceImpl.LJLLI().LIZ(context, aweme);
    }

    @Override // X.InterfaceC1549190qJ8
    public final void LIZLLL(Activity activity, String str) {
        InterfaceC1553080qPP depend;
        IAdContainerService iAdContainerServiceLIZIZ = AdContainerServiceProvider.LIZIZ();
        if (iAdContainerServiceLIZIZ != null && (depend = iAdContainerServiceLIZIZ.getDepend()) != null) {
            depend.LIZLLL(activity, str);
        }
    }

    @Override // X.InterfaceC1549190qJ8
    public final boolean LJJJI(Context context, String str) {
        this.LIZ.getClass();
        return C19577511bu.LIZ(context, str);
    }

    @Override // X.InterfaceC1549190qJ8
    public final void LJIIL(IBulletRootContainer iBulletRootContainer, SSWebView sSWebView) {
        IBulletBusiness bulletBusiness;
        IAdLandPageService.Companion.getClass();
        IAdLandPageService iAdLandPageServiceLIZ = C1550160qKh.LIZ();
        if (iBulletRootContainer != null) {
            bulletBusiness = iBulletRootContainer.getBulletBusiness();
        } else {
            bulletBusiness = null;
        }
        InterfaceC1555240qSt downloadBusiness = iAdLandPageServiceLIZ.getDownloadBusiness(bulletBusiness);
        if (downloadBusiness != null) {
            downloadBusiness.LJ(sSWebView);
        }
    }

    @Override // X.InterfaceC1549190qJ8
    public final void LJIILIIL(BulletWebViewClient bulletWebViewClient, String str) {
        InterfaceC1555200qSp interfaceC1555200qSp;
        if ((bulletWebViewClient instanceof C1533400ptf) && (interfaceC1555200qSp = (InterfaceC1555200qSp) ((C1533400ptf) bulletWebViewClient).b.get(InterfaceC1555200qSp.class)) != null) {
            interfaceC1555200qSp.LIZLLL(str);
        }
    }

    @Override // X.InterfaceC1549190qJ8
    public final void LJIILL(String str, boolean z) throws JSONException {
        JSONObject jSONObjectPut = new JSONObject().put("jump_url", str).put("jump_has_click", z);
        jSONObjectPut.put("container_type", "bullet");
        TerminalMonitor.monitorStatusRate("h5_block_app_url", 1, jSONObjectPut);
    }

    @Override // X.InterfaceC1549190qJ8
    public final void LJIJ(IBulletRootContainer iBulletRootContainer, String str) {
        InterfaceC1555200qSp interfaceC1555200qSp;
        if ((iBulletRootContainer instanceof C1549300qJJ) && (interfaceC1555200qSp = (InterfaceC1555200qSp) ((AbstractC1549270qJG) iBulletRootContainer).b.get(InterfaceC1555200qSp.class)) != null) {
            interfaceC1555200qSp.LJFF(str);
        }
    }

    @Override // X.InterfaceC1549190qJ8
    public final String LJIJJLI(String str, String str2) {
        if (Intrinsics.areEqual("sslocal", str) || Intrinsics.areEqual("localsdk", str)) {
            return AppBaseUtils.LJ(str2);
        }
        return str2;
    }

    @Override // X.InterfaceC1549190qJ8
    public final void LJJIIJ(AbstractC1549270qJG abstractC1549270qJG, SSWebView sSWebView) {
        InterfaceC1555200qSp interfaceC1555200qSp;
        if ((abstractC1549270qJG instanceof C1549300qJJ) && (interfaceC1555200qSp = (InterfaceC1555200qSp) abstractC1549270qJG.b.get(InterfaceC1555200qSp.class)) != null) {
            interfaceC1555200qSp.LJII(sSWebView);
        }
    }

    @Override // X.InterfaceC1549190qJ8
    public final void LJJIJIL(IBulletRootContainer iBulletRootContainer, SSWebView sSWebView) {
        InterfaceC1555200qSp interfaceC1555200qSp;
        if ((iBulletRootContainer instanceof C1549300qJJ) && (interfaceC1555200qSp = (InterfaceC1555200qSp) ((AbstractC1549270qJG) iBulletRootContainer).b.get(InterfaceC1555200qSp.class)) != null) {
            interfaceC1555200qSp.setWebView(sSWebView);
        }
    }

    @Override // X.InterfaceC1549190qJ8
    public final void LJJJJIZL(IBulletRootContainer iBulletRootContainer, String str) {
        InterfaceC1555200qSp interfaceC1555200qSp;
        if ((iBulletRootContainer instanceof C1549300qJJ) && (interfaceC1555200qSp = (InterfaceC1555200qSp) ((AbstractC1549270qJG) iBulletRootContainer).b.get(InterfaceC1555200qSp.class)) != null) {
            interfaceC1555200qSp.LIZLLL(str);
        }
    }

    @Override // X.InterfaceC1549190qJ8
    public final void LJJJJLI(AbstractC1549270qJG abstractC1549270qJG, boolean z) {
        InterfaceC1555200qSp interfaceC1555200qSp;
        if ((abstractC1549270qJG instanceof C1549300qJJ) && (interfaceC1555200qSp = (InterfaceC1555200qSp) abstractC1549270qJG.b.get(InterfaceC1555200qSp.class)) != null) {
            interfaceC1555200qSp.LJIIIIZZ(z);
        }
    }

    @Override // X.InterfaceC1549190qJ8
    public final BaseCommonJavaMethod LJJIFFI(ContextProviderFactory providerFactory, String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        IESJsBridge iESJsBridge = (IESJsBridge) providerFactory.provideInstance(IESJsBridge.class);
        if (Intrinsics.areEqual(name, "closeLoading")) {
            return new C1552160qNv(iESJsBridge);
        }
        if (Intrinsics.areEqual(name, "didFinishLoad")) {
            return new C805940Vcj(iESJsBridge);
        }
        return null;
    }

    @Override // X.InterfaceC1549190qJ8
    public final List<IBridgeMethod> LJJIZ(ContextProviderFactory providerFactory, WeakReference<Context> contextRef) {
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        Intrinsics.checkNotNullParameter(contextRef, "contextRef");
        ArrayList arrayList = new ArrayList();
        arrayList.add(C1544540qBd.LIZ(providerFactory, IBridgeMethod.Access.PRIVATE, AdCardServiceImpl.LIZ().createAdCardMethod(contextRef), "getLiveRoomInfo"));
        return arrayList;
    }

    @Override // X.InterfaceC1549190qJ8
    public final void LJJJJJ(String str, boolean z) throws JSONException {
        JSONObject jSONObjectPut = new JSONObject().put("jump_url", str).put("jump_has_click", z).put("jump_block_by", "apk_download");
        jSONObjectPut.put("container_type", "bullet");
        TerminalMonitor.monitorStatusRate("h5_block_app_url", 0, jSONObjectPut);
    }

    @Override // X.InterfaceC1549190qJ8
    public final void LJIIJJI(Context context, Aweme aweme) {
        String feedbackUrl;
        Uri.Builder builderLJIIZILJ;
        long jLongValue;
        AwemeRawAd awemeRawAdLIZIZ;
        String logExtra;
        AwemeRawAd awemeRawAdLIZIZ2;
        Long creativeId;
        AwemeRawAd awemeRawAdLIZIZ3;
        String str = "";
        if (aweme == null || (awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(aweme)) == null || (feedbackUrl = awemeRawAdLIZIZ3.getFeedbackUrl()) == null) {
            feedbackUrl = "";
        }
        Uri uriBuild = null;
        if (StringsKt__StringsJVMKt.startsWith$default(feedbackUrl, "aweme://lynxview_popup", false, 2, null)) {
            SmartRouter.buildRoute(context, Uri.parse(feedbackUrl).buildUpon().build().toString()).open();
            return;
        }
        String strReplace$default = StringsKt__StringsJVMKt.replace$default(feedbackUrl, "aweme://webview/?url=", "", false, 4, (Object) null);
        ICommercialFlowFeedService iCommercialFlowFeedServiceLIZ = CommercialFlowFeedService.LIZ();
        if (iCommercialFlowFeedServiceLIZ != null) {
            builderLJIIZILJ = iCommercialFlowFeedServiceLIZ.LJIIZILJ(aweme, strReplace$default);
        } else {
            builderLJIIZILJ = null;
        }
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(context, "//webview");
        if (builderLJIIZILJ != null) {
            uriBuild = builderLJIIZILJ.build();
        }
        smartRouteBuildRoute.withParam(uriBuild);
        if (aweme != null && (awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme)) != null && (creativeId = awemeRawAdLIZIZ2.getCreativeId()) != null) {
            jLongValue = creativeId.longValue();
        } else {
            jLongValue = 0;
        }
        smartRouteBuildRoute.withParam("ad_id", jLongValue);
        if (aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && (logExtra = awemeRawAdLIZIZ.getLogExtra()) != null) {
            str = logExtra;
        }
        smartRouteBuildRoute.withParam("bundle_download_app_log_extra", str);
        smartRouteBuildRoute.open();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC1549190qJ8
    public final void LJJJJL(Activity activity, Function1<? super Boolean, Boolean> clickCallBack) {
        long jLongValue;
        LifecycleOwner lifecycleOwner;
        Lifecycle lifecycle;
        Intrinsics.checkNotNullParameter(clickCallBack, "clickCallBack");
        C0LZW c0lzw = new C0LZW();
        c0lzw.h = activity;
        c0lzw.f = clickCallBack;
        AppLinkWeChatInterceptAB appLinkWeChatInterceptAB = AppLinkWeChatInterceptAB.INSTANCE;
        Long interceptToastTime = appLinkWeChatInterceptAB.getInterceptToastTime();
        if (interceptToastTime != null) {
            jLongValue = interceptToastTime.longValue();
        } else {
            jLongValue = 0;
        }
        c0lzw.e = jLongValue;
        if ((activity instanceof LifecycleOwner) && (lifecycleOwner = (LifecycleOwner) activity) != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
            lifecycle.addObserver(c0lzw);
        }
        if (appLinkWeChatInterceptAB.isToastIntercept()) {
            DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, activity, activity.getString(R.string.__res_0x7f113647), null, null, 1, false, new DuxToastCenterLocation(0, 0), false, 172, null);
            clickCallBack.invoke(Boolean.FALSE);
            return;
        }
        if (appLinkWeChatInterceptAB.isPopIntercept()) {
            PopupToast popupToast = c0lzw.a;
            if (popupToast != null) {
                popupToast.showToast(0, 0, 80, -1);
            } else {
                RelativeLayout relativeLayout = new RelativeLayout(activity);
                GradientDrawable gradientDrawable = new GradientDrawable();
                gradientDrawable.setShape(0);
                gradientDrawable.setCornerRadius(16.0f);
                gradientDrawable.setColor(-1);
                relativeLayout.setBackground(gradientDrawable);
                float f = 48;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(relativeLayout, new RelativeLayout.LayoutParams(-1, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))));
                float f2 = 16;
                relativeLayout.setPadding(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0);
                TextView textView = new TextView(activity);
                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                layoutParams.addRule(20);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, layoutParams);
                textView.setGravity(16);
                textView.setText(activity.getString(R.string.__res_0x7f113647));
                textView.setTextSize(16.0f);
                textView.setTextColor(ViewCompat.MEASURED_STATE_MASK);
                TextView textView2 = new TextView(activity);
                textView2.setId(R.id.a17);
                SceneContextHookUtil.setViewInvokePoint(textView2, "com.ss.android.ugc.aweme.utils.AppLinkWechatInterceptHelper.getPopInterceptView()");
                RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                layoutParams2.addRule(21);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView2, layoutParams2);
                textView2.setGravity(17);
                textView2.setText(activity.getString(R.string.__res_0x7f113649, Long.valueOf(c0lzw.e / c0lzw.g)));
                textView2.setTextSize(16.0f);
                textView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(activity, R.color.__res_0x7f061bfd));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView2, new ACListenerS26S0200000_13(clickCallBack, c0lzw, 90));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(relativeLayout);
                relativeLayout.addView(textView);
                relativeLayout.addView(textView2);
                PopupToast popupToast2 = new PopupToast(activity, relativeLayout);
                popupToast2.allowClickable();
                popupToast2.setShowOffset(0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 90, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                popupToast2.showToast(0, 0, 80, -1);
                Window window = popupToast2.LIZLLL.getWindow();
                if (window != null) {
                    window.setLayout(-1, -2);
                }
                c0lzw.a = popupToast2;
            }
            PopupToast popupToast3 = c0lzw.a;
            if (popupToast3 == null || !popupToast3.LIZLLL.isShowing()) {
                return;
            }
            c0lzw.b.postDelayed(c0lzw.c, c0lzw.g);
            return;
        }
        if (appLinkWeChatInterceptAB.isDialogIntercept()) {
            PopupToast popupToast4 = c0lzw.a;
            if (popupToast4 != null) {
                popupToast4.showToast(0, 0, 17, -1);
            } else {
                RelativeLayout relativeLayout2 = new RelativeLayout(activity);
                float f3 = 264;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(relativeLayout2, new RelativeLayout.LayoutParams(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 280, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))));
                LinearLayout linearLayout = new LinearLayout(activity);
                linearLayout.setOrientation(1);
                GradientDrawable gradientDrawable2 = new GradientDrawable();
                gradientDrawable2.setShape(0);
                gradientDrawable2.setCornerRadius(16.0f);
                gradientDrawable2.setColor(-1);
                linearLayout.setBackground(gradientDrawable2);
                linearLayout.setGravity(1);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, new LinearLayout.LayoutParams(-1, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))));
                ImageView imageView = new ImageView(activity);
                float f4 = 60;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, new LinearLayout.LayoutParams(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))));
                imageView.setImageResource(R.drawable.__res_0x7f0830df);
                float f5 = 20;
                LayoutParamsExtKt.LJ(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f5, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), imageView);
                TextView textView3 = new TextView(activity);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView3, new LinearLayout.LayoutParams(-2, -2));
                textView3.setText(activity.getString(R.string.__res_0x7f113647));
                textView3.setTextSize(18.0f);
                textView3.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(activity, R.color.TextReverse));
                LayoutParamsExtKt.LJ(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f5, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), textView3);
                TextView textView4 = new TextView(activity);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView4, new LinearLayout.LayoutParams(-2, -2));
                textView4.setText(activity.getString(R.string.__res_0x7f113648));
                textView4.setTextSize(14.0f);
                textView4.setGravity(17);
                textView4.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(activity, R.color.TextReverse2));
                LayoutParamsExtKt.LJ(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 15, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), textView4);
                LayoutParamsExtKt.LIZJ(textView4, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f5, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                LayoutParamsExtKt.setLayoutMarginRight(textView4, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f5, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                TextView textView5 = new TextView(activity);
                textView5.setId(R.id.a17);
                SceneContextHookUtil.setViewInvokePoint(textView5, "com.ss.android.ugc.aweme.utils.AppLinkWechatInterceptHelper.getPopInterceptView()");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView5, new LinearLayout.LayoutParams(-1, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 44, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))));
                textView5.setGravity(17);
                textView5.setText(activity.getString(R.string.__res_0x7f113649, Long.valueOf(c0lzw.e / c0lzw.g)));
                textView5.setTextSize(15.0f);
                textView5.setTypeface(Typeface.DEFAULT_BOLD);
                GradientDrawable gradientDrawable3 = new GradientDrawable();
                gradientDrawable3.setShape(0);
                gradientDrawable3.setCornerRadius(16.0f);
                gradientDrawable3.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(activity, R.color.__res_0x7f06103a));
                textView5.setBackground(gradientDrawable3);
                textView5.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(activity, R.color.ConstTextInverse));
                LayoutParamsExtKt.LJ(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f5, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), textView5);
                LayoutParamsExtKt.LIZJ(textView5, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f5, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                LayoutParamsExtKt.setLayoutMarginRight(textView5, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f5, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView5, new ACListenerS26S0200000_13(clickCallBack, c0lzw, 89));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(linearLayout);
                linearLayout.addView(imageView);
                linearLayout.addView(textView3);
                linearLayout.addView(textView4);
                linearLayout.addView(textView5);
                relativeLayout2.addView(linearLayout);
                PopupToast popupToast5 = new PopupToast(activity, relativeLayout2);
                popupToast5.allowClickable();
                popupToast5.showToast(0, 0, 17, -1);
                c0lzw.a = popupToast5;
            }
            PopupToast popupToast6 = c0lzw.a;
            if (popupToast6 == null || !popupToast6.LIZLLL.isShowing()) {
                return;
            }
            c0lzw.b.postDelayed(c0lzw.c, c0lzw.g);
            return;
        }
        clickCallBack.invoke(Boolean.FALSE);
    }

    @Override // X.InterfaceC1549190qJ8
    public final boolean LJJI(Activity activity, String str, RunnableC1549400qJT runnableC1549400qJT) {
        InterfaceC1553080qPP depend;
        IAdContainerService iAdContainerServiceLIZIZ = AdContainerServiceProvider.LIZIZ();
        if (iAdContainerServiceLIZIZ != null && (depend = iAdContainerServiceLIZIZ.getDepend()) != null) {
            return depend.LIZIZ(activity, str, runnableC1549400qJT, "landing_popup");
        }
        return false;
    }

    @Override // X.InterfaceC1549190qJ8
    public final void LJJIII(Context context, String schema, Bundle bundle) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(schema, "schema");
        IBulletService iBulletServiceCreateIBulletServicebyMonsterPlugin = BulletService.createIBulletServicebyMonsterPlugin(false);
        if (iBulletServiceCreateIBulletServicebyMonsterPlugin != null) {
            iBulletServiceCreateIBulletServicebyMonsterPlugin.open(context, schema, null, bundle);
        }
    }

    @Override // X.InterfaceC1549190qJ8
    public final void LJJIJ(final SSWebView sSWebView, final String str, final Function0 shouldOverrideUrlLoadingInternal) {
        Intrinsics.checkNotNullParameter(shouldOverrideUrlLoadingInternal, "shouldOverrideUrlLoadingInternal");
        if (sSWebView != null && str != null) {
            EPlatformApi ePlatformApi = C410660Fwj.LIZ;
            C410660Fwj.LIZ.hostVerify(str).continueWith((Continuation<EPlatformSafetyResponse, TContinuationResult>) new Continuation<EPlatformSafetyResponse, Unit>() { // from class: X.0VmJ
                @Override // bolts.Continuation
                public final Unit then(Task<EPlatformSafetyResponse> task) {
                    if (task != null && !task.isFaulted() && !task.isCancelled() && task.getResult() != null) {
                        boolean z = false;
                        if (StringsKt__StringsJVMKt.startsWith$default(str, "http://", false, 2, null) || StringsKt__StringsJVMKt.startsWith$default(str, "https://", false, 2, null)) {
                            z = true;
                        }
                        EPlatformSafetyResponse result = task.getResult();
                        Intrinsics.checkNotNull(result);
                        if (result.LIZ()) {
                            if (TextUtils.isEmpty(C01ZC.LIZIZ())) {
                                if (!TextUtils.isEmpty(C01ZC.LIZ())) {
                                    DmtToast.makeNeutralToast(sSWebView.getContext(), C01ZC.LIZ()).show();
                                } else {
                                    DmtToast.makeNeutralToast(sSWebView.getContext(), sSWebView.getContext().getString(R.string.__res_0x7f116154)).show();
                                    return null;
                                }
                            } else {
                                Uri.Builder builderBuildUpon = Uri.parse(C01ZC.LIZIZ()).buildUpon();
                                EPlatformSafetyResponse result2 = task.getResult();
                                Intrinsics.checkNotNull(result2);
                                Uri.Builder builderAppendQueryParameter = builderBuildUpon.appendQueryParameter("risk_level", String.valueOf(result2.LIZIZ()));
                                if (z) {
                                    builderAppendQueryParameter.appendQueryParameter("forbidden_url", str);
                                }
                                GlobalProxyLancet.com_ss_android_ugc_aweme_security_web_WebviewLancet_loadUrl_com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_loadUrl_com_ss_android_ugc_aweme_lancet_H5UrlCheckLancet_loadUrl_com_bytedance_ies_security_lancet_web_WebViewLancet_loadUrl_com_bytedance_ies_security_lancet_web_SecLinkLancet_loadUrl(sSWebView, builderAppendQueryParameter.toString());
                                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                                eventMapBuilderNewBuilder.appendParam("black_list_type", "intercept_page");
                                TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_blacklist_page", eventMapBuilderNewBuilder.builder(), "com.ss.android.newmedia.eplatform.BlockPolicy", "com.ss.android.newmedia.eplatform.BlockPolicy$ePlatformFilter$1", "then", "(Lbolts/Task;)Lkotlin/Unit;", "0");
                                return null;
                            }
                        } else if (!shouldOverrideUrlLoadingInternal.invoke().booleanValue()) {
                            if (z) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_security_web_WebviewLancet_loadUrl_com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_loadUrl_com_ss_android_ugc_aweme_lancet_H5UrlCheckLancet_loadUrl_com_bytedance_ies_security_lancet_web_WebViewLancet_loadUrl_com_bytedance_ies_security_lancet_web_SecLinkLancet_loadUrl(sSWebView, str);
                                return null;
                            }
                            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str));
                            intent.addFlags(268435456);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(AppContextManager.INSTANCE.getApplicationContext(), intent);
                            return null;
                        }
                        return null;
                    }
                    DmtToast.makeNeutralToast(sSWebView.getContext(), sSWebView.getContext().getString(R.string.__res_0x7f116154)).show();
                    return null;
                }
            }, Task.UI_THREAD_EXECUTOR);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC1549190qJ8
    public final boolean LJIIJ(Activity activity, String str, String str2) {
        if (!TextUtils.isEmpty(str) && activity != null) {
            IAdLandPageService.Companion.getClass();
            IAdLandPageService iAdLandPageServiceLIZ = C1550160qKh.LIZ();
            C1556130qUK c1556130qUK = new C1556130qUK();
            c1556130qUK.LIZ(new ALambdaS156S1100000_31(str, activity, 10));
            iAdLandPageServiceLIZ.initAdLightWebPageView(activity, (C1556020qU9) c1556130qUK.LIZ).show(str2);
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1549190qJ8
    public final void LJIILLIIL(Activity activity, String str, String enterMethod) {
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Aweme awemeLJI = AwemeService.LJIJI().LJI(str);
        if (awemeLJI == null) {
            return;
        }
        ComplianceServiceProvider.reportService().LJIIIIZZ(C20715515v4.LIZIZ(awemeLJI, "homepage_hot"));
        ComplianceServiceProvider.reportService().LJIIIZ(activity, C20715515v4.LIZ(new Uri.Builder(), awemeLJI, "landing_page", "ad", enterMethod), awemeLJI);
    }

    @Override // X.InterfaceC1549190qJ8
    public final boolean LJJIIJZLJL(Context context, Aweme aweme, C1550150qKg c1550150qKg) {
        if (context == null) {
            return false;
        }
        IAdRouterTaskFactoryService iAdRouterTaskFactoryService = C1555220qSr.LIZ;
        C1554520qRj c1554520qRjLJIIIIZZ = iAdRouterTaskFactoryService.LJIIIIZZ(aweme, c1550150qKg.LJ);
        C1554560qRn c1554560qRn = c1554520qRjLJIIIIZZ.LJ;
        String str = c1550150qKg.LJFF;
        if (str == null) {
            str = "";
        }
        c1554560qRn.getClass();
        c1554560qRn.LIZIZ = str;
        return iAdRouterTaskFactoryService.LJ(c1554520qRjLJIIIIZZ, context).execute();
    }

    @Override // X.InterfaceC1549190qJ8
    public final boolean LJJJJZI(String str, String str2, List<String> list) {
        boolean zStartsWith;
        if (TextUtils.isEmpty(str) || list == null || list.isEmpty()) {
            return false;
        }
        if (str2 == null) {
            str2 = Uri.parse(str).getScheme();
        }
        if (!TextUtils.equals(str2, "sslocal")) {
            for (String str3 : list) {
                if (str != null && str2 != null && str3 != null) {
                    if (!str3.contains(Constants.COLON_SEPARATOR)) {
                        zStartsWith = TextUtils.equals(str2, str3);
                    } else {
                        zStartsWith = str.startsWith(str3);
                    }
                    if (zStartsWith) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1549190qJ8
    public final void track(String trackLabel, List list, Long l, String str) {
        Intrinsics.checkNotNullParameter(trackLabel, "trackLabel");
        ISendTrackService.LIZ.getClass();
        C930390aD4.LIZ().track(trackLabel, list, l, str);
    }

    @Override // X.InterfaceC1549190qJ8
    public final boolean LJJIIZ(Context context, String str, String str2, String str3, boolean z) {
        IAppLogDepend iAppLogDepend;
        if (str != null && StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "//ame/webview", false, 2, (Object) null) && (iAppLogDepend = C1544500qBZ.LIZIZ) != null) {
            iAppLogDepend.onEventV3Map("deeplink_ame", MapsKt__MapsKt.mapOf(TuplesKt.to("url", str), TuplesKt.to("cid", str2), TuplesKt.to("origin_url", str3)));
        }
        return AppBaseUtils.startAdsAppActivity(context, str, str3, null, AppBaseUtils.LIZ("bpea-ad_web_open_appjump", str3, null), z, true);
    }

    @Override // X.InterfaceC1549190qJ8
    public final void LJI(String str, String str2, int i, String str3, Long l, int i2, Long l2) {
        InterfaceC1553080qPP depend;
        IAdContainerService iAdContainerServiceLIZIZ = AdContainerServiceProvider.LIZIZ();
        if (iAdContainerServiceLIZIZ != null && (depend = iAdContainerServiceLIZIZ.getDepend()) != null) {
            depend.LJI(str, str2, i, str3, l, i2, l2);
        }
    }

    @Override // X.InterfaceC1549190qJ8
    public final void LJJJ(Context context, Uri uri, String str, String str2, String str3, String str4, String str5, JSONObject jSONObject, String str6, String str7, String str8, String str9) {
        AdDownloadModel adDownloadModelLJIIIZ = AppDownloadServiceDelegate.LJIIL().LJIIIZ(str, str2, str3, str4, str5, jSONObject, str6);
        adDownloadModelLJIIIZ.setDeepLink(new DeepLink(str8, str7, str9));
        AdWebViewDownloadManager webViewDownloadManager = AppDownloadServiceDelegate.LJIIL().getWebViewDownloadManager();
        if (webViewDownloadManager != null) {
            webViewDownloadManager.tryOpenMarket(context, uri, adDownloadModelLJIIIZ);
        }
    }
}
