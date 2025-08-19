package com.ss.android.ugc.aweme.bullet.module;

import X.AbstractC1506330pC0;
import X.AnonymousClass1195;
import X.C0KTC;
import X.C0L0N;
import X.C0VTG;
import X.C0VTO;
import X.C0VV8;
import X.C0VVR;
import X.C0W6R;
import X.C1029960cnf;
import X.C1029970cng;
import X.C1030000cnj;
import X.C1031180cpd;
import X.C1031380cpx;
import X.C1031400cpz;
import X.C1031420cq1;
import X.C1031440cq3;
import X.C1031460cq5;
import X.C1031620cqL;
import X.C1033070csg;
import X.C1106720enT;
import X.C1139070fde;
import X.C1145960fol;
import X.C116H;
import X.C1211560hWZ;
import X.C1213650hZw;
import X.C1218090hh6;
import X.C1279090jHU;
import X.C1280420jJd;
import X.C1280440jJf;
import X.C1280460jJh;
import X.C12V8;
import X.C1346570l2K;
import X.C1346650l2S;
import X.C1346700l2X;
import X.C1346780l2f;
import X.C1347370l3c;
import X.C1349680l7L;
import X.C1493650orY;
import X.C1505250pAG;
import X.C1505310pAM;
import X.C1506420pC9;
import X.C1506490pCG;
import X.C1509540pHB;
import X.C1512450pLs;
import X.C1514060pOT;
import X.C1521810pay;
import X.C1522750pcU;
import X.C1522760pcV;
import X.C1544540qBd;
import X.C1550060qKX;
import X.C1551340qMb;
import X.C1551350qMc;
import X.C1551450qMm;
import X.C1551510qMs;
import X.C1551700qNB;
import X.C1551910qNW;
import X.C1551960qNb;
import X.C1552020qNh;
import X.C1552190qNy;
import X.C1553430qPy;
import X.C1555280qSx;
import X.C1555410qTA;
import X.C1555450qTE;
import X.C1555520qTL;
import X.C1555530qTM;
import X.C1555540qTN;
import X.C1558350qXu;
import X.C1565260qj3;
import X.C1570710qrq;
import X.C1571120qsV;
import X.C16NS;
import X.C16X6;
import X.C19859112gE;
import X.C21315018Mv;
import X.C2353641Gxz;
import X.C526780KeX;
import X.C526980Ker;
import X.C535730Ksy;
import X.C537100KvB;
import X.C537500Kvp;
import X.C537850KwO;
import X.C540630L2c;
import X.C540740L2n;
import X.C805610VcC;
import X.C806010Vcq;
import X.C806400VdT;
import X.C806520Vdf;
import X.C806530Vdg;
import X.C806650Vds;
import X.C809060Vhl;
import X.C809070Vhm;
import X.C811500Vlh;
import X.C812310Vn0;
import X.C812370Vn6;
import X.C813850VpU;
import X.C814150Vpy;
import X.C815430Vs2;
import X.C815750VsY;
import X.C815760VsZ;
import X.C815770Vsa;
import X.C815800Vsd;
import X.C817720Vvj;
import X.C817840Vvv;
import X.C818630VxC;
import X.InterfaceC1552240qO3;
import android.content.Context;
import android.text.TextUtils;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.bridge.BtmBridgeProvider;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.bullet.core.container.IBulletContainer;
import com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod;
import com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.novelapi.jsb.NovelBridgeServiceImpl;
import com.bytedance.ies.web.jsbridge.IESJsBridge;
import com.bytedance.ies.web.jsbridge.IJavaMethod;
import com.bytedance.ies.web.jsbridge.JsMsg;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.XBridge;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.api.INameSpaceProvider;
import com.bytedance.ies.xbridge.event.depend.IHostEventDepend;
import com.bytedance.ies.xbridge.model.context.XContextProviderFactory;
import com.bytedance.ies.xbridge.pay.base.IXPayBaseMethod;
import com.bytedance.ies.xbridge.platform.bullet.utils.XBridgeBulletStarter;
import com.bytedance.ies.xbridge.platform.bullet.utils.XBridgePlatformDataProcessorHolder;
import com.bytedance.ies.xbridge.platform.web.WebPlatformDataProcessor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.GameCenterServiceImpl;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.ad.bridge.api.AdBridgeServiceProvider;
import com.ss.android.ugc.aweme.ad.hybrid.api.AdHybridServiceProvider;
import com.ss.android.ugc.aweme.ad.hybrid.api.IAdHybridService;
import com.ss.android.ugc.aweme.bizmodule.serviceimpl.NearbyServiceImpl;
import com.ss.android.ugc.aweme.bridge.IMusicBridgeService;
import com.ss.android.ugc.aweme.bullet.BridgeMethodFactory;
import com.ss.android.ugc.aweme.bullet.bridge.ad.LocalPhoneNoMethod;
import com.ss.android.ugc.aweme.bullet.bridge.commerce.ECGalleryMethod;
import com.ss.android.ugc.aweme.bullet.bridge.commerce.OpenECommerceLegalModalMethod;
import com.ss.android.ugc.aweme.bullet.bridge.common.CalendarMethod;
import com.ss.android.ugc.aweme.bullet.bridge.common.GetAbTestMethod;
import com.ss.android.ugc.aweme.bullet.bridge.common.MusicCollectMethod;
import com.ss.android.ugc.aweme.bullet.bridge.common.OnBackPressedMethod;
import com.ss.android.ugc.aweme.bullet.bridge.common.OpenPhoneAreaMethod;
import com.ss.android.ugc.aweme.bullet.bridge.common.RebindPhoneSucceedMethod;
import com.ss.android.ugc.aweme.bullet.bridge.common.UploadFileMethod;
import com.ss.android.ugc.aweme.bullet.bridge.common.UserFollowMethod;
import com.ss.android.ugc.aweme.bullet.bridge.jsdownload.JSDownloadMethodsRegistry;
import com.ss.android.ugc.aweme.campaign_api.api.ICampaignBaseService;
import com.ss.android.ugc.aweme.campaign_impl.CampaignBaseServiceImpl;
import com.ss.android.ugc.aweme.choosemusic.bullet.ChooseMusicModuleImpl;
import com.ss.android.ugc.aweme.choosemusic.bullet.IChooseMusicBulletService;
import com.ss.android.ugc.aweme.commerce.v5.OpenPanelMethod;
import com.ss.android.ugc.aweme.compliance.protection.serviceimpl.AntiAddictionServiceImpl;
import com.ss.android.ugc.aweme.downgradeimpl.GrowthShoppingDowngradeImpl;
import com.ss.android.ugc.aweme.dsp.bridge.MusicBridgeService;
import com.ss.android.ugc.aweme.enterprise.service.EnterpriseServiceImpl;
import com.ss.android.ugc.aweme.feelgood.serviceimpl.FeelGoodServiceImpl;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.framework.services.dyext.config.FlavorConfig;
import com.ss.android.ugc.aweme.goldbooster.GoldBoosterDowngradeImpl;
import com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService;
import com.ss.android.ugc.aweme.goldbooster_api.IRealNameService;
import com.ss.android.ugc.aweme.goldbooster_api.dummy.RealNameDummyServiceImpl;
import com.ss.android.ugc.aweme.growth_shopping_api.IGrowthShoppingService;
import com.ss.android.ugc.aweme.landpage.AdLandPageServiceImpl;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.openplatform.serviceimpl.OpenPlatformServiceImpl;
import com.ss.android.ugc.aweme.poi.PoiServiceImpl;
import com.ss.android.ugc.aweme.rewarded_ad.RewardedAdHostService;
import com.ss.android.ugc.aweme.search.ISearchService;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.xbridge.depend.runtime.XBridgeServiceInitializer;
import com.ss.android.ugc.aweme.xbridge.utils.AuthRecoveryManager;
import com.ss.android.ugc.campaign.api.coin.ICoinService;
import com.ss.android.ugc.campaign.host.CoinServiceImpl;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.AFLambdaS384S0000000_26;
import kotlin.jvm.internal.AFLambdaS389S0000000_31;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.ALambdaS915S0100000_31;
import kotlin.jvm.internal.Intrinsics;
import m.l.lynx.svs.api.IBDXBridgeLynxService;
import m.l.lynx.svs.impl.BDXBridgeLynxServiceImpl;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class DefaultBridges {
    public static final /* synthetic */ int LIZ = 0;

    public static List LIZJ(ContextProviderFactory contextProviderFactory) {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new AbstractC1506330pC0[]{new C1030000cnj(contextProviderFactory), new C1571120qsV(contextProviderFactory), new C1031420cq1(contextProviderFactory), new C1029970cng(contextProviderFactory), new C812370Vn6(contextProviderFactory), new C1029960cnf(contextProviderFactory), new C812310Vn0(contextProviderFactory), new C1551450qMm(contextProviderFactory), new C19859112gE(contextProviderFactory), new C1145960fol(contextProviderFactory), new C12V8(contextProviderFactory), new C1031380cpx(contextProviderFactory), new OpenECommerceLegalModalMethod(contextProviderFactory), new C1280440jJf(contextProviderFactory), new C1512450pLs(contextProviderFactory), new C1493650orY(contextProviderFactory), new C1031440cq3(contextProviderFactory), new C1031460cq5(contextProviderFactory), new C1552020qNh(contextProviderFactory)});
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [T, java.util.List] */
    public static List LJ(ContextProviderFactory contextProviderFactory) throws IllegalAccessException, InstantiationException {
        IBDXBridgeLynxService iBDXBridgeLynxServiceLIZIZ;
        IBDXBridgeLynxService iBDXBridgeLynxServiceLIZIZ2;
        List<Class<? extends IDLXBridgeMethod>> listLJIIIIZZ;
        C1505310pAM.LIZ();
        ICoinService iCoinServiceLJIIIZ = CoinServiceImpl.LJIIIZ();
        if (iCoinServiceLJIIIZ != null && (listLJIIIIZZ = iCoinServiceLJIIIZ.LJIIIIZZ()) != null) {
            Iterator<T> it = listLJIIIIZZ.iterator();
            while (it.hasNext()) {
                XBridge.INSTANCE.registerIDLMethod((Class) it.next(), XBridgePlatformType.ALL, "DEFAULT");
            }
        }
        XContextProviderFactory xContextProviderFactory = new XContextProviderFactory();
        xContextProviderFactory.registerWeakHolder(Context.class, contextProviderFactory.provideInstance(Context.class));
        xContextProviderFactory.registerWeakHolder(ContextProviderFactory.class, contextProviderFactory);
        xContextProviderFactory.registerHolder(INameSpaceProvider.class, new INameSpaceProvider() { // from class: X.0qMd
            @Override // com.bytedance.ies.xbridge.api.INameSpaceProvider
            public final String getNameSpace() {
                return "DEFAULT";
            }
        });
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            ?? RegisterXBridgeIDLModuleDynamicBridge = XBridgeBulletStarter.registerXBridgeIDLModuleDynamicBridge(xContextProviderFactory, contextProviderFactory, "DEFAULT");
            Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IBDXBridgeLynxService.class, false);
            if (serviceFromMap != null) {
                iBDXBridgeLynxServiceLIZIZ = (IBDXBridgeLynxService) serviceFromMap;
            } else {
                iBDXBridgeLynxServiceLIZIZ = BDXBridgeLynxServiceImpl.LIZIZ();
            }
            iBDXBridgeLynxServiceLIZIZ.LIZ().registerPlatformTypeConverter();
            XBridgePlatformType xBridgePlatformType = XBridgePlatformType.LYNX;
            Object serviceFromMap2 = MonsterSingleTon.getServiceFromMap(IBDXBridgeLynxService.class, false);
            if (serviceFromMap2 != null) {
                iBDXBridgeLynxServiceLIZIZ2 = (IBDXBridgeLynxService) serviceFromMap2;
            } else {
                iBDXBridgeLynxServiceLIZIZ2 = BDXBridgeLynxServiceImpl.LIZIZ();
            }
            XBridgePlatformDataProcessorHolder.registerPlatformDataProcessor(xBridgePlatformType, iBDXBridgeLynxServiceLIZIZ2.LIZ());
            new WebPlatformDataProcessor().registerPlatformTypeConverter();
            XBridgePlatformDataProcessorHolder.registerPlatformDataProcessor(XBridgePlatformType.WEB, new WebPlatformDataProcessor());
            callResult.value = RegisterXBridgeIDLModuleDynamicBridge;
        }
        return (List) callScope.getCallResult().value;
    }

    public static List LIZIZ(final ContextProviderFactory providerFactory) {
        List listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(new C1506490pCG(providerFactory), new C1506420pC9(providerFactory), new C805610VcC(providerFactory), new C0VV8(providerFactory), new C815430Vs2(providerFactory), new C1280420jJd(providerFactory), new C814150Vpy(providerFactory), new C1550060qKX(providerFactory), new UploadFileMethod(providerFactory), new C1570710qrq(providerFactory), new AnonymousClass1195(providerFactory), new C16X6(providerFactory), new C540740L2n(providerFactory), new C537100KvB(providerFactory), new C806650Vds(providerFactory), new C818630VxC(providerFactory), new C1139070fde(providerFactory), new ECGalleryMethod(providerFactory), new C0W6R(providerFactory), new C806520Vdf(providerFactory), new C806530Vdg(providerFactory), new C1551910qNW(providerFactory), new OpenPhoneAreaMethod(providerFactory), new C817720Vvj(providerFactory), new C0VVR(providerFactory), new OpenPanelMethod(providerFactory), new C1031400cpz(providerFactory), new GetAbTestMethod(providerFactory), new MusicCollectMethod(providerFactory), new UserFollowMethod(providerFactory), new OnBackPressedMethod(providerFactory), new AbstractC1506330pC0(providerFactory) { // from class: X.0hEt
            public final String a;

            @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
            public final String getName() {
                return this.a;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(providerFactory);
                Intrinsics.checkNotNullParameter(providerFactory, "contextProviderFactory");
                this.a = "showFeelGood";
            }

            @Override // X.AbstractC1506330pC0
            public final void handle(JSONObject params, final InterfaceC537170KvI iReturn) throws JSONException {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(iReturn, "iReturn");
                FeelGoodServiceImpl.LIZIZ().LIZ();
                C1214360hb5 c1214360hb5 = C818840VxX.LIZ;
                c1214360hb5.LIZIZ = new C1214390hb8(params.optString("app_key"), params.optString("device_id"), params.optString("user_id"), params.optString("user_name"), String.valueOf(AppContextManager.INSTANCE.getUpdateVersionCode()));
                C1196760h8h c1196760h8h = new C1196760h8h(getContext(), params.optBoolean("need_loading"));
                if (!Intrinsics.areEqual(params.optString("bg_color"), "")) {
                    c1196760h8h.LIZLLL = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(params.optString("bg_color"));
                }
                c1214360hb5.LJ(params.optString("event_id"), c1196760h8h, new InterfaceC1214530hbM() { // from class: X.0hEz
                    @Override // X.InterfaceC1214530hbM
                    public final void LIZ() {
                    }

                    @Override // X.InterfaceC1214530hbM
                    public final void LIZIZ() {
                    }

                    @Override // X.InterfaceC1214530hbM
                    public final void LIZJ() {
                    }

                    @Override // X.InterfaceC1214530hbM
                    public final void LJ(int i, String str) {
                    }

                    @Override // X.InterfaceC1214530hbM
                    public final void LIZLLL(boolean z) throws JSONException {
                        String sessionId;
                        C1200600hEt c1200600hEt = this.LIZ;
                        JSONObject jSONObject = new JSONObject();
                        C1200600hEt c1200600hEt2 = this.LIZ;
                        jSONObject.put("eventName", "feel_good_on_close");
                        IBulletContainer kitContainerApi = c1200600hEt2.getKitContainerApi();
                        if (kitContainerApi == null || (sessionId = kitContainerApi.getSessionId()) == null) {
                            sessionId = "";
                        }
                        jSONObject.put("react_id", sessionId);
                        jSONObject.put("survey_success", z);
                        c1200600hEt.sendEvent("notification", jSONObject);
                    }

                    @Override // X.InterfaceC1214530hbM
                    public final void LJFF(boolean z, C1214500hbJ c1214500hbJ, int i, String str) {
                        if (z) {
                            iReturn.onSuccess(GsonProtectorUtils.toJson(new Gson(), c1214500hbJ));
                        } else {
                            iReturn.onFailed(i, str);
                        }
                    }
                });
            }
        }, new C1346700l2X(providerFactory), new C1346650l2S(providerFactory), new C809070Vhm(providerFactory), new C1106720enT(providerFactory), new C535730Ksy(providerFactory), new C537500Kvp(providerFactory), new C537850KwO(providerFactory), new CalendarMethod(providerFactory), new C16NS(providerFactory), new C1031620cqL(providerFactory), new C526980Ker(providerFactory), new C817840Vvv(providerFactory), new RebindPhoneSucceedMethod(providerFactory), new C813850VpU(providerFactory), new C0VTG(providerFactory), new C1279090jHU(providerFactory), new C1211560hWZ(providerFactory), new AbstractC1506330pC0(providerFactory) { // from class: X.0l2M
            public final String a;

            @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
            public final String getName() {
                return this.a;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(providerFactory);
                Intrinsics.checkNotNullParameter(providerFactory, "contextProviderFactory");
                this.a = "closeChallengeDetailPage";
            }

            @Override // X.AbstractC1506330pC0
            public final void handle(JSONObject params, InterfaceC537170KvI iReturn) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(iReturn, "iReturn");
                EventBusWrapper.post(new Object() { // from class: X.0kdE
                });
            }
        }, new C1349680l7L(providerFactory));
        AccountProxyService.hybridService().getClass();
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        listMutableListOf.add(new C806400VdT(providerFactory));
        return listMutableListOf;
    }

    /* JADX WARN: Type inference failed for: r2v5, types: [T, java.util.List] */
    public static List LJFF(ContextProviderFactory providerFactory) throws IllegalAccessException, InstantiationException {
        boolean booleanValue;
        IBDXBridgeLynxService iBDXBridgeLynxServiceLIZIZ;
        List<Class<? extends XBridgeMethod>> listLIZ;
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        try {
            booleanValue = ABManager.getInstance().getBooleanValue(true, "bullet_use_bdxbridge", 31744, false);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.xb.ex.bdx7", "g", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            booleanValue = false;
        }
        AuthRecoveryManager.LIZ.getClass();
        AuthRecoveryManager.LIZ();
        XBridgeServiceInitializer.initialize();
        XBridgeServiceInitializer xBridgeServiceInitializer = XBridgeServiceInitializer.LIZ;
        IHostEventDepend iHostEventDepend = new IHostEventDepend() { // from class: X.0jGf
            @Override // com.bytedance.ies.xbridge.event.depend.IHostEventDepend
            public final void broadcastEvent(String eventName, Map<String, ? extends Object> eventParams) throws JSONException {
                Intrinsics.checkNotNullParameter(eventName, "eventName");
                Intrinsics.checkNotNullParameter(eventParams, "eventParams");
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("eventName", eventName);
                jSONObject.put("data", new JSONObject(eventParams));
                C20786416Fn.LJIIIIZZ(jSONObject, new C1278570jGe(null));
            }
        };
        xBridgeServiceInitializer.getClass();
        if (C1551350qMc.LIZIZ == null) {
            C1551350qMc c1551350qMc = new C1551350qMc();
            c1551350qMc.LIZ = iHostEventDepend;
            synchronized (c1551350qMc) {
                if (C1551350qMc.LIZIZ == null) {
                    C1551350qMc.LIZIZ = c1551350qMc;
                }
            }
        }
        if (booleanValue) {
            C1521810pay.LIZ(false);
            IHostEventDepend iHostEventDepend2 = new IHostEventDepend() { // from class: X.0jGg
                @Override // com.bytedance.ies.xbridge.event.depend.IHostEventDepend
                public final void broadcastEvent(String eventName, Map<String, ? extends Object> eventParams) throws JSONException {
                    Intrinsics.checkNotNullParameter(eventName, "eventName");
                    Intrinsics.checkNotNullParameter(eventParams, "eventParams");
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("eventName", eventName);
                    jSONObject.put("data", new JSONObject(eventParams));
                    C20786416Fn.LJIIIIZZ(jSONObject, new C1278570jGe(null));
                }
            };
            if (C1551350qMc.LIZIZ == null) {
                C1551350qMc c1551350qMc2 = new C1551350qMc();
                c1551350qMc2.LIZ = iHostEventDepend2;
                c1551350qMc2.LIZ();
            }
        }
        C1505250pAG.LIZ();
        XBridge xBridge = XBridge.INSTANCE;
        AccountProxyService.hybridService().getClass();
        new C21315018Mv();
        xBridge.registerMethod(C21315018Mv.class, XBridgePlatformType.ALL, "DEFAULT");
        for (Class<? extends XBridgeMethod> cls : BtmBridgeProvider.INSTANCE.getBridges()) {
            XBridge xBridge2 = XBridge.INSTANCE;
            xBridge2.registerMethod(cls, XBridgePlatformType.ALL, "rifle_x_bridge");
            xBridge2.registerMethod(cls, XBridgePlatformType.ALL, "DEFAULT");
        }
        ICampaignBaseService iCampaignBaseServiceLJFF = CampaignBaseServiceImpl.LJFF();
        if (iCampaignBaseServiceLJFF != null && (listLIZ = iCampaignBaseServiceLJFF.LIZ()) != null) {
            Iterator<Class<? extends XBridgeMethod>> it = listLIZ.iterator();
            while (it.hasNext()) {
                XBridge.INSTANCE.registerMethod(it.next(), XBridgePlatformType.ALL, "DEFAULT");
            }
        }
        IXPayBaseMethod.Companion.registerAllMethods();
        XContextProviderFactory xContextProviderFactory = new XContextProviderFactory();
        xContextProviderFactory.registerWeakHolder(Context.class, providerFactory.provideInstance(Context.class));
        xContextProviderFactory.registerWeakHolder(ContextProviderFactory.class, providerFactory);
        xContextProviderFactory.registerHolder(INameSpaceProvider.class, new INameSpaceProvider() { // from class: X.0qMe
            @Override // com.bytedance.ies.xbridge.api.INameSpaceProvider
            public final String getNameSpace() {
                return "DEFAULT";
            }
        });
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            ?? RegisterXBridgeModuleDynamicBridge = XBridgeBulletStarter.registerXBridgeModuleDynamicBridge(xContextProviderFactory, providerFactory, "DEFAULT");
            XBridgePlatformType xBridgePlatformType = XBridgePlatformType.LYNX;
            Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IBDXBridgeLynxService.class, false);
            if (serviceFromMap != null) {
                iBDXBridgeLynxServiceLIZIZ = (IBDXBridgeLynxService) serviceFromMap;
            } else {
                iBDXBridgeLynxServiceLIZIZ = BDXBridgeLynxServiceImpl.LIZIZ();
            }
            XBridgePlatformDataProcessorHolder.registerPlatformDataProcessor(xBridgePlatformType, iBDXBridgeLynxServiceLIZIZ.LIZ());
            XBridgePlatformDataProcessorHolder.registerPlatformDataProcessor(XBridgePlatformType.WEB, new WebPlatformDataProcessor());
            callResult.value = RegisterXBridgeModuleDynamicBridge;
        }
        List list = (List) callScope.getCallResult().value;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (!Intrinsics.areEqual(((IGenericBridgeMethod) obj).getName(), "x.subscribeEvent")) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v181, types: [T, kotlin.Unit] */
    /* JADX WARN: Type inference failed for: r0v182, types: [T, kotlin.Unit] */
    public static List LIZLLL(final ContextProviderFactory contextProviderFactory) {
        IRealNameService iRealNameServiceLIZ;
        final String str = "close";
        final AFLambdaS389S0000000_31 aFLambdaS389S0000000_31 = AFLambdaS389S0000000_31.get$arr$(69);
        AbstractC1506330pC0 abstractC1506330pC0 = new AbstractC1506330pC0(str, contextProviderFactory, aFLambdaS389S0000000_31) { // from class: X.0hs1
            public final Function1<ContextProviderFactory, IBridgeMethod> a;
            public final String b;
            public IBridgeMethod c;

            @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
            public final String getName() {
                return this.b;
            }

            @Override // com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod, com.bytedance.ies.bullet.service.base.IReleasable, com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod
            public final void release() {
                String simpleName;
                super.release();
                IBridgeMethod iBridgeMethod = this.c;
                if (iBridgeMethod != null) {
                    iBridgeMethod.release();
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("release ");
                sb.append(this.b);
                sb.append(" with real bridge ");
                IBridgeMethod iBridgeMethod2 = this.c;
                if (iBridgeMethod2 != null) {
                    simpleName = iBridgeMethod2.getClass().getSimpleName();
                } else {
                    simpleName = null;
                }
                sb.append(simpleName);
                StringBuilderCache.release(sb);
            }

            @Override // X.AbstractC1506330pC0
            public final void handle(JSONObject params, InterfaceC537170KvI iReturn) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(iReturn, "iReturn");
                super.handle(params, iReturn);
            }

            @Override // X.AbstractC1506330pC0, com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod
            public final void handle(JSONObject params, IBridgeMethod.ICallback callback) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                if (this.c == null) {
                    String name = this.b;
                    Intrinsics.checkNotNullParameter(name, "name");
                    Intrinsics.areEqual(this.b, name);
                    if (this.c != null) {
                        MapsKt__MapsKt.emptyMap();
                    } else {
                        IBridgeMethod iBridgeMethodInvoke = this.a.invoke(getContextProviderFactory());
                        this.c = iBridgeMethodInvoke;
                        MapsKt__MapsJVMKt.mapOf(TuplesKt.to(name, iBridgeMethodInvoke));
                    }
                }
                IBridgeMethod iBridgeMethod = this.c;
                if (iBridgeMethod != null) {
                    iBridgeMethod.handle(params, callback);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(contextProviderFactory);
                Intrinsics.checkNotNullParameter(str, "bridgeName");
                Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
                Intrinsics.checkNotNullParameter(aFLambdaS389S0000000_31, "bridgeDesc");
                this.a = aFLambdaS389S0000000_31;
                this.b = str;
            }
        };
        IBridgeMethod.Access access = IBridgeMethod.Access.PUBLIC;
        abstractC1506330pC0.setAccess(access);
        final String str2 = "userInfo";
        final AFLambdaS365S0000000_12 aFLambdaS365S0000000_12 = AFLambdaS365S0000000_12.get$arr$(164);
        final String str3 = "sendLog";
        final AFLambdaS389S0000000_31 aFLambdaS389S0000000_312 = AFLambdaS389S0000000_31.get$arr$(84);
        final String str4 = "sendLogV3";
        final AFLambdaS389S0000000_31 aFLambdaS389S0000000_313 = AFLambdaS389S0000000_31.get$arr$(85);
        final String str5 = "monitorLog";
        final AFLambdaS389S0000000_31 aFLambdaS389S0000000_314 = AFLambdaS389S0000000_31.get$arr$(86);
        final String str6 = "openSchema";
        final AFLambdaS389S0000000_31 aFLambdaS389S0000000_315 = AFLambdaS389S0000000_31.get$arr$(87);
        final String str7 = "requestJoinImGroup";
        final AFLambdaS389S0000000_31 aFLambdaS389S0000000_316 = AFLambdaS389S0000000_31.get$arr$(88);
        final String str8 = "syncElderlyPeopleAnswerResultToChat";
        final AFLambdaS389S0000000_31 aFLambdaS389S0000000_317 = AFLambdaS389S0000000_31.get$arr$(89);
        final String str9 = "imActivityEmoticon";
        final AFLambdaS389S0000000_31 aFLambdaS389S0000000_318 = AFLambdaS389S0000000_31.get$arr$(60);
        final String str10 = "openChatRoom";
        final AFLambdaS389S0000000_31 aFLambdaS389S0000000_319 = AFLambdaS389S0000000_31.get$arr$(61);
        final String str11 = "openConversation";
        final AFLambdaS389S0000000_31 aFLambdaS389S0000000_3110 = AFLambdaS389S0000000_31.get$arr$(62);
        final String str12 = "sendMessage";
        final AFLambdaS389S0000000_31 aFLambdaS389S0000000_3111 = AFLambdaS389S0000000_31.get$arr$(63);
        final String str13 = "sendGroupInviteCardToChat";
        final AFLambdaS389S0000000_31 aFLambdaS389S0000000_3112 = AFLambdaS389S0000000_31.get$arr$(64);
        final String str14 = "share";
        final AFLambdaS389S0000000_31 aFLambdaS389S0000000_3113 = AFLambdaS389S0000000_31.get$arr$(65);
        final String str15 = "showToast";
        final AFLambdaS389S0000000_31 aFLambdaS389S0000000_3114 = AFLambdaS389S0000000_31.get$arr$(66);
        final String str16 = "openBrowser";
        final AFLambdaS389S0000000_31 aFLambdaS389S0000000_3115 = AFLambdaS389S0000000_31.get$arr$(67);
        final String str17 = "appInfo";
        final AFLambdaS389S0000000_31 aFLambdaS389S0000000_3116 = AFLambdaS389S0000000_31.get$arr$(68);
        AbstractC1506330pC0 abstractC1506330pC02 = new AbstractC1506330pC0(str17, contextProviderFactory, aFLambdaS389S0000000_3116) { // from class: X.0hs1
            public final Function1<ContextProviderFactory, IBridgeMethod> a;
            public final String b;
            public IBridgeMethod c;

            @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
            public final String getName() {
                return this.b;
            }

            @Override // com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod, com.bytedance.ies.bullet.service.base.IReleasable, com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod
            public final void release() {
                String simpleName;
                super.release();
                IBridgeMethod iBridgeMethod = this.c;
                if (iBridgeMethod != null) {
                    iBridgeMethod.release();
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("release ");
                sb.append(this.b);
                sb.append(" with real bridge ");
                IBridgeMethod iBridgeMethod2 = this.c;
                if (iBridgeMethod2 != null) {
                    simpleName = iBridgeMethod2.getClass().getSimpleName();
                } else {
                    simpleName = null;
                }
                sb.append(simpleName);
                StringBuilderCache.release(sb);
            }

            @Override // X.AbstractC1506330pC0
            public final void handle(JSONObject params, InterfaceC537170KvI iReturn) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(iReturn, "iReturn");
                super.handle(params, iReturn);
            }

            @Override // X.AbstractC1506330pC0, com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod
            public final void handle(JSONObject params, IBridgeMethod.ICallback callback) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                if (this.c == null) {
                    String name = this.b;
                    Intrinsics.checkNotNullParameter(name, "name");
                    Intrinsics.areEqual(this.b, name);
                    if (this.c != null) {
                        MapsKt__MapsKt.emptyMap();
                    } else {
                        IBridgeMethod iBridgeMethodInvoke = this.a.invoke(getContextProviderFactory());
                        this.c = iBridgeMethodInvoke;
                        MapsKt__MapsJVMKt.mapOf(TuplesKt.to(name, iBridgeMethodInvoke));
                    }
                }
                IBridgeMethod iBridgeMethod = this.c;
                if (iBridgeMethod != null) {
                    iBridgeMethod.handle(params, callback);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(contextProviderFactory);
                Intrinsics.checkNotNullParameter(str17, "bridgeName");
                Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
                Intrinsics.checkNotNullParameter(aFLambdaS389S0000000_3116, "bridgeDesc");
                this.a = aFLambdaS389S0000000_3116;
                this.b = str17;
            }
        };
        abstractC1506330pC02.setAccess(access);
        final String str18 = "getAnchorExtraData";
        final AFLambdaS389S0000000_31 aFLambdaS389S0000000_3117 = AFLambdaS389S0000000_31.get$arr$(70);
        final String str19 = "getAppInfo";
        final AFLambdaS389S0000000_31 aFLambdaS389S0000000_3118 = AFLambdaS389S0000000_31.get$arr$(71);
        final String str20 = "componentDidMount";
        final AFLambdaS389S0000000_31 aFLambdaS389S0000000_3119 = AFLambdaS389S0000000_31.get$arr$(72);
        final String str21 = "loadFeedsFlow";
        final AFLambdaS384S0000000_26 aFLambdaS384S0000000_26 = AFLambdaS384S0000000_26.get$arr$(8);
        final String str22 = "openFeedsFlow";
        final AFLambdaS384S0000000_26 aFLambdaS384S0000000_262 = AFLambdaS384S0000000_26.get$arr$(9);
        final String str23 = "openAwemeDetail";
        final AFLambdaS384S0000000_26 aFLambdaS384S0000000_263 = AFLambdaS384S0000000_26.get$arr$(10);
        final String str24 = "loadFeeds";
        final AFLambdaS384S0000000_26 aFLambdaS384S0000000_264 = AFLambdaS384S0000000_26.get$arr$(11);
        final String str25 = "darkMode";
        final AFLambdaS365S0000000_12 aFLambdaS365S0000000_122 = AFLambdaS365S0000000_12.get$arr$(BalanceExecutionNormalLow.ID);
        final String str26 = "routePop";
        final AFLambdaS389S0000000_31 aFLambdaS389S0000000_3120 = AFLambdaS389S0000000_31.get$arr$(73);
        final String str27 = "routePush";
        final AFLambdaS389S0000000_31 aFLambdaS389S0000000_3121 = AFLambdaS389S0000000_31.get$arr$(74);
        final String str28 = "open_short_video";
        final AFLambdaS389S0000000_31 aFLambdaS389S0000000_3122 = AFLambdaS389S0000000_31.get$arr$(75);
        final String str29 = "openHalfDialog";
        final AFLambdaS384S0000000_26 aFLambdaS384S0000000_265 = AFLambdaS384S0000000_26.get$arr$(12);
        final String str30 = "closeHalfDialog";
        final AFLambdaS389S0000000_31 aFLambdaS389S0000000_3123 = AFLambdaS389S0000000_31.get$arr$(76);
        final String str31 = "showLocationSelect";
        final AFLambdaS389S0000000_31 aFLambdaS389S0000000_3124 = AFLambdaS389S0000000_31.get$arr$(77);
        final String str32 = "uniUserInfo";
        final AFLambdaS365S0000000_12 aFLambdaS365S0000000_123 = AFLambdaS365S0000000_12.get$arr$(161);
        final String str33 = "uniAppInfo";
        final AFLambdaS389S0000000_31 aFLambdaS389S0000000_3125 = AFLambdaS389S0000000_31.get$arr$(78);
        final String str34 = "openRecord";
        final AFLambdaS389S0000000_31 aFLambdaS389S0000000_3126 = AFLambdaS389S0000000_31.get$arr$(79);
        final String str35 = "reportCustomEvent";
        final AFLambdaS389S0000000_31 aFLambdaS389S0000000_3127 = AFLambdaS389S0000000_31.get$arr$(80);
        final String str36 = "faceLiveness";
        final AFLambdaS365S0000000_12 aFLambdaS365S0000000_124 = AFLambdaS365S0000000_12.get$arr$(162);
        final String str37 = "faceVerification";
        final AFLambdaS365S0000000_12 aFLambdaS365S0000000_125 = AFLambdaS365S0000000_12.get$arr$(163);
        final String str38 = "getContainerId";
        final AFLambdaS384S0000000_26 aFLambdaS384S0000000_266 = AFLambdaS384S0000000_26.get$arr$(13);
        final String str39 = "launchChat";
        final AFLambdaS389S0000000_31 aFLambdaS389S0000000_3128 = AFLambdaS389S0000000_31.get$arr$(81);
        final String str40 = "openLiveRoom";
        final AFLambdaS389S0000000_31 aFLambdaS389S0000000_3129 = AFLambdaS389S0000000_31.get$arr$(82);
        final String str41 = "handleSharedKv";
        final AFLambdaS365S0000000_12 aFLambdaS365S0000000_126 = AFLambdaS365S0000000_12.get$arr$(165);
        final String str42 = "getContainerType";
        final AFLambdaS383S0000000_25 aFLambdaS383S0000000_25 = AFLambdaS383S0000000_25.get$arr$(264);
        final String str43 = "readClipboardSwitch";
        final AFLambdaS389S0000000_31 aFLambdaS389S0000000_3130 = AFLambdaS389S0000000_31.get$arr$(83);
        final String str44 = "shareActivity";
        final AFLambdaS383S0000000_25 aFLambdaS383S0000000_252 = AFLambdaS383S0000000_25.get$arr$(265);
        List listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(abstractC1506330pC0, new AbstractC1506330pC0(str2, contextProviderFactory, aFLambdaS365S0000000_12) { // from class: X.0hs1
            public final Function1<ContextProviderFactory, IBridgeMethod> a;
            public final String b;
            public IBridgeMethod c;

            @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
            public final String getName() {
                return this.b;
            }

            @Override // com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod, com.bytedance.ies.bullet.service.base.IReleasable, com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod
            public final void release() {
                String simpleName;
                super.release();
                IBridgeMethod iBridgeMethod = this.c;
                if (iBridgeMethod != null) {
                    iBridgeMethod.release();
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("release ");
                sb.append(this.b);
                sb.append(" with real bridge ");
                IBridgeMethod iBridgeMethod2 = this.c;
                if (iBridgeMethod2 != null) {
                    simpleName = iBridgeMethod2.getClass().getSimpleName();
                } else {
                    simpleName = null;
                }
                sb.append(simpleName);
                StringBuilderCache.release(sb);
            }

            @Override // X.AbstractC1506330pC0
            public final void handle(JSONObject params, InterfaceC537170KvI iReturn) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(iReturn, "iReturn");
                super.handle(params, iReturn);
            }

            @Override // X.AbstractC1506330pC0, com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod
            public final void handle(JSONObject params, IBridgeMethod.ICallback callback) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                if (this.c == null) {
                    String name = this.b;
                    Intrinsics.checkNotNullParameter(name, "name");
                    Intrinsics.areEqual(this.b, name);
                    if (this.c != null) {
                        MapsKt__MapsKt.emptyMap();
                    } else {
                        IBridgeMethod iBridgeMethodInvoke = this.a.invoke(getContextProviderFactory());
                        this.c = iBridgeMethodInvoke;
                        MapsKt__MapsJVMKt.mapOf(TuplesKt.to(name, iBridgeMethodInvoke));
                    }
                }
                IBridgeMethod iBridgeMethod = this.c;
                if (iBridgeMethod != null) {
                    iBridgeMethod.handle(params, callback);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(contextProviderFactory);
                Intrinsics.checkNotNullParameter(str2, "bridgeName");
                Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
                Intrinsics.checkNotNullParameter(aFLambdaS365S0000000_12, "bridgeDesc");
                this.a = aFLambdaS365S0000000_12;
                this.b = str2;
            }
        }, new AbstractC1506330pC0(str3, contextProviderFactory, aFLambdaS389S0000000_312) { // from class: X.0hs1
            public final Function1<ContextProviderFactory, IBridgeMethod> a;
            public final String b;
            public IBridgeMethod c;

            @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
            public final String getName() {
                return this.b;
            }

            @Override // com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod, com.bytedance.ies.bullet.service.base.IReleasable, com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod
            public final void release() {
                String simpleName;
                super.release();
                IBridgeMethod iBridgeMethod = this.c;
                if (iBridgeMethod != null) {
                    iBridgeMethod.release();
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("release ");
                sb.append(this.b);
                sb.append(" with real bridge ");
                IBridgeMethod iBridgeMethod2 = this.c;
                if (iBridgeMethod2 != null) {
                    simpleName = iBridgeMethod2.getClass().getSimpleName();
                } else {
                    simpleName = null;
                }
                sb.append(simpleName);
                StringBuilderCache.release(sb);
            }

            @Override // X.AbstractC1506330pC0
            public final void handle(JSONObject params, InterfaceC537170KvI iReturn) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(iReturn, "iReturn");
                super.handle(params, iReturn);
            }

            @Override // X.AbstractC1506330pC0, com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod
            public final void handle(JSONObject params, IBridgeMethod.ICallback callback) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                if (this.c == null) {
                    String name = this.b;
                    Intrinsics.checkNotNullParameter(name, "name");
                    Intrinsics.areEqual(this.b, name);
                    if (this.c != null) {
                        MapsKt__MapsKt.emptyMap();
                    } else {
                        IBridgeMethod iBridgeMethodInvoke = this.a.invoke(getContextProviderFactory());
                        this.c = iBridgeMethodInvoke;
                        MapsKt__MapsJVMKt.mapOf(TuplesKt.to(name, iBridgeMethodInvoke));
                    }
                }
                IBridgeMethod iBridgeMethod = this.c;
                if (iBridgeMethod != null) {
                    iBridgeMethod.handle(params, callback);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(contextProviderFactory);
                Intrinsics.checkNotNullParameter(str3, "bridgeName");
                Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
                Intrinsics.checkNotNullParameter(aFLambdaS389S0000000_312, "bridgeDesc");
                this.a = aFLambdaS389S0000000_312;
                this.b = str3;
            }
        }, new AbstractC1506330pC0(str4, contextProviderFactory, aFLambdaS389S0000000_313) { // from class: X.0hs1
            public final Function1<ContextProviderFactory, IBridgeMethod> a;
            public final String b;
            public IBridgeMethod c;

            @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
            public final String getName() {
                return this.b;
            }

            @Override // com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod, com.bytedance.ies.bullet.service.base.IReleasable, com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod
            public final void release() {
                String simpleName;
                super.release();
                IBridgeMethod iBridgeMethod = this.c;
                if (iBridgeMethod != null) {
                    iBridgeMethod.release();
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("release ");
                sb.append(this.b);
                sb.append(" with real bridge ");
                IBridgeMethod iBridgeMethod2 = this.c;
                if (iBridgeMethod2 != null) {
                    simpleName = iBridgeMethod2.getClass().getSimpleName();
                } else {
                    simpleName = null;
                }
                sb.append(simpleName);
                StringBuilderCache.release(sb);
            }

            @Override // X.AbstractC1506330pC0
            public final void handle(JSONObject params, InterfaceC537170KvI iReturn) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(iReturn, "iReturn");
                super.handle(params, iReturn);
            }

            @Override // X.AbstractC1506330pC0, com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod
            public final void handle(JSONObject params, IBridgeMethod.ICallback callback) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                if (this.c == null) {
                    String name = this.b;
                    Intrinsics.checkNotNullParameter(name, "name");
                    Intrinsics.areEqual(this.b, name);
                    if (this.c != null) {
                        MapsKt__MapsKt.emptyMap();
                    } else {
                        IBridgeMethod iBridgeMethodInvoke = this.a.invoke(getContextProviderFactory());
                        this.c = iBridgeMethodInvoke;
                        MapsKt__MapsJVMKt.mapOf(TuplesKt.to(name, iBridgeMethodInvoke));
                    }
                }
                IBridgeMethod iBridgeMethod = this.c;
                if (iBridgeMethod != null) {
                    iBridgeMethod.handle(params, callback);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(contextProviderFactory);
                Intrinsics.checkNotNullParameter(str4, "bridgeName");
                Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
                Intrinsics.checkNotNullParameter(aFLambdaS389S0000000_313, "bridgeDesc");
                this.a = aFLambdaS389S0000000_313;
                this.b = str4;
            }
        }, new AbstractC1506330pC0(str5, contextProviderFactory, aFLambdaS389S0000000_314) { // from class: X.0hs1
            public final Function1<ContextProviderFactory, IBridgeMethod> a;
            public final String b;
            public IBridgeMethod c;

            @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
            public final String getName() {
                return this.b;
            }

            @Override // com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod, com.bytedance.ies.bullet.service.base.IReleasable, com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod
            public final void release() {
                String simpleName;
                super.release();
                IBridgeMethod iBridgeMethod = this.c;
                if (iBridgeMethod != null) {
                    iBridgeMethod.release();
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("release ");
                sb.append(this.b);
                sb.append(" with real bridge ");
                IBridgeMethod iBridgeMethod2 = this.c;
                if (iBridgeMethod2 != null) {
                    simpleName = iBridgeMethod2.getClass().getSimpleName();
                } else {
                    simpleName = null;
                }
                sb.append(simpleName);
                StringBuilderCache.release(sb);
            }

            @Override // X.AbstractC1506330pC0
            public final void handle(JSONObject params, InterfaceC537170KvI iReturn) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(iReturn, "iReturn");
                super.handle(params, iReturn);
            }

            @Override // X.AbstractC1506330pC0, com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod
            public final void handle(JSONObject params, IBridgeMethod.ICallback callback) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                if (this.c == null) {
                    String name = this.b;
                    Intrinsics.checkNotNullParameter(name, "name");
                    Intrinsics.areEqual(this.b, name);
                    if (this.c != null) {
                        MapsKt__MapsKt.emptyMap();
                    } else {
                        IBridgeMethod iBridgeMethodInvoke = this.a.invoke(getContextProviderFactory());
                        this.c = iBridgeMethodInvoke;
                        MapsKt__MapsJVMKt.mapOf(TuplesKt.to(name, iBridgeMethodInvoke));
                    }
                }
                IBridgeMethod iBridgeMethod = this.c;
                if (iBridgeMethod != null) {
                    iBridgeMethod.handle(params, callback);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(contextProviderFactory);
                Intrinsics.checkNotNullParameter(str5, "bridgeName");
                Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
                Intrinsics.checkNotNullParameter(aFLambdaS389S0000000_314, "bridgeDesc");
                this.a = aFLambdaS389S0000000_314;
                this.b = str5;
            }
        }, new AbstractC1506330pC0(str6, contextProviderFactory, aFLambdaS389S0000000_315) { // from class: X.0hs1
            public final Function1<ContextProviderFactory, IBridgeMethod> a;
            public final String b;
            public IBridgeMethod c;

            @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
            public final String getName() {
                return this.b;
            }

            @Override // com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod, com.bytedance.ies.bullet.service.base.IReleasable, com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod
            public final void release() {
                String simpleName;
                super.release();
                IBridgeMethod iBridgeMethod = this.c;
                if (iBridgeMethod != null) {
                    iBridgeMethod.release();
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("release ");
                sb.append(this.b);
                sb.append(" with real bridge ");
                IBridgeMethod iBridgeMethod2 = this.c;
                if (iBridgeMethod2 != null) {
                    simpleName = iBridgeMethod2.getClass().getSimpleName();
                } else {
                    simpleName = null;
                }
                sb.append(simpleName);
                StringBuilderCache.release(sb);
            }

            @Override // X.AbstractC1506330pC0
            public final void handle(JSONObject params, InterfaceC537170KvI iReturn) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(iReturn, "iReturn");
                super.handle(params, iReturn);
            }

            @Override // X.AbstractC1506330pC0, com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod
            public final void handle(JSONObject params, IBridgeMethod.ICallback callback) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                if (this.c == null) {
                    String name = this.b;
                    Intrinsics.checkNotNullParameter(name, "name");
                    Intrinsics.areEqual(this.b, name);
                    if (this.c != null) {
                        MapsKt__MapsKt.emptyMap();
                    } else {
                        IBridgeMethod iBridgeMethodInvoke = this.a.invoke(getContextProviderFactory());
                        this.c = iBridgeMethodInvoke;
                        MapsKt__MapsJVMKt.mapOf(TuplesKt.to(name, iBridgeMethodInvoke));
                    }
                }
                IBridgeMethod iBridgeMethod = this.c;
                if (iBridgeMethod != null) {
                    iBridgeMethod.handle(params, callback);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(contextProviderFactory);
                Intrinsics.checkNotNullParameter(str6, "bridgeName");
                Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
                Intrinsics.checkNotNullParameter(aFLambdaS389S0000000_315, "bridgeDesc");
                this.a = aFLambdaS389S0000000_315;
                this.b = str6;
            }
        }, new AbstractC1506330pC0(str7, contextProviderFactory, aFLambdaS389S0000000_316) { // from class: X.0hs1
            public final Function1<ContextProviderFactory, IBridgeMethod> a;
            public final String b;
            public IBridgeMethod c;

            @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
            public final String getName() {
                return this.b;
            }

            @Override // com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod, com.bytedance.ies.bullet.service.base.IReleasable, com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod
            public final void release() {
                String simpleName;
                super.release();
                IBridgeMethod iBridgeMethod = this.c;
                if (iBridgeMethod != null) {
                    iBridgeMethod.release();
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("release ");
                sb.append(this.b);
                sb.append(" with real bridge ");
                IBridgeMethod iBridgeMethod2 = this.c;
                if (iBridgeMethod2 != null) {
                    simpleName = iBridgeMethod2.getClass().getSimpleName();
                } else {
                    simpleName = null;
                }
                sb.append(simpleName);
                StringBuilderCache.release(sb);
            }

            @Override // X.AbstractC1506330pC0
            public final void handle(JSONObject params, InterfaceC537170KvI iReturn) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(iReturn, "iReturn");
                super.handle(params, iReturn);
            }

            @Override // X.AbstractC1506330pC0, com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod
            public final void handle(JSONObject params, IBridgeMethod.ICallback callback) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                if (this.c == null) {
                    String name = this.b;
                    Intrinsics.checkNotNullParameter(name, "name");
                    Intrinsics.areEqual(this.b, name);
                    if (this.c != null) {
                        MapsKt__MapsKt.emptyMap();
                    } else {
                        IBridgeMethod iBridgeMethodInvoke = this.a.invoke(getContextProviderFactory());
                        this.c = iBridgeMethodInvoke;
                        MapsKt__MapsJVMKt.mapOf(TuplesKt.to(name, iBridgeMethodInvoke));
                    }
                }
                IBridgeMethod iBridgeMethod = this.c;
                if (iBridgeMethod != null) {
                    iBridgeMethod.handle(params, callback);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(contextProviderFactory);
                Intrinsics.checkNotNullParameter(str7, "bridgeName");
                Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
                Intrinsics.checkNotNullParameter(aFLambdaS389S0000000_316, "bridgeDesc");
                this.a = aFLambdaS389S0000000_316;
                this.b = str7;
            }
        }, new AbstractC1506330pC0(str8, contextProviderFactory, aFLambdaS389S0000000_317) { // from class: X.0hs1
            public final Function1<ContextProviderFactory, IBridgeMethod> a;
            public final String b;
            public IBridgeMethod c;

            @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
            public final String getName() {
                return this.b;
            }

            @Override // com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod, com.bytedance.ies.bullet.service.base.IReleasable, com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod
            public final void release() {
                String simpleName;
                super.release();
                IBridgeMethod iBridgeMethod = this.c;
                if (iBridgeMethod != null) {
                    iBridgeMethod.release();
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("release ");
                sb.append(this.b);
                sb.append(" with real bridge ");
                IBridgeMethod iBridgeMethod2 = this.c;
                if (iBridgeMethod2 != null) {
                    simpleName = iBridgeMethod2.getClass().getSimpleName();
                } else {
                    simpleName = null;
                }
                sb.append(simpleName);
                StringBuilderCache.release(sb);
            }

            @Override // X.AbstractC1506330pC0
            public final void handle(JSONObject params, InterfaceC537170KvI iReturn) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(iReturn, "iReturn");
                super.handle(params, iReturn);
            }

            @Override // X.AbstractC1506330pC0, com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod
            public final void handle(JSONObject params, IBridgeMethod.ICallback callback) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                if (this.c == null) {
                    String name = this.b;
                    Intrinsics.checkNotNullParameter(name, "name");
                    Intrinsics.areEqual(this.b, name);
                    if (this.c != null) {
                        MapsKt__MapsKt.emptyMap();
                    } else {
                        IBridgeMethod iBridgeMethodInvoke = this.a.invoke(getContextProviderFactory());
                        this.c = iBridgeMethodInvoke;
                        MapsKt__MapsJVMKt.mapOf(TuplesKt.to(name, iBridgeMethodInvoke));
                    }
                }
                IBridgeMethod iBridgeMethod = this.c;
                if (iBridgeMethod != null) {
                    iBridgeMethod.handle(params, callback);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(contextProviderFactory);
                Intrinsics.checkNotNullParameter(str8, "bridgeName");
                Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
                Intrinsics.checkNotNullParameter(aFLambdaS389S0000000_317, "bridgeDesc");
                this.a = aFLambdaS389S0000000_317;
                this.b = str8;
            }
        }, new AbstractC1506330pC0(str9, contextProviderFactory, aFLambdaS389S0000000_318) { // from class: X.0hs1
            public final Function1<ContextProviderFactory, IBridgeMethod> a;
            public final String b;
            public IBridgeMethod c;

            @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
            public final String getName() {
                return this.b;
            }

            @Override // com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod, com.bytedance.ies.bullet.service.base.IReleasable, com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod
            public final void release() {
                String simpleName;
                super.release();
                IBridgeMethod iBridgeMethod = this.c;
                if (iBridgeMethod != null) {
                    iBridgeMethod.release();
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("release ");
                sb.append(this.b);
                sb.append(" with real bridge ");
                IBridgeMethod iBridgeMethod2 = this.c;
                if (iBridgeMethod2 != null) {
                    simpleName = iBridgeMethod2.getClass().getSimpleName();
                } else {
                    simpleName = null;
                }
                sb.append(simpleName);
                StringBuilderCache.release(sb);
            }

            @Override // X.AbstractC1506330pC0
            public final void handle(JSONObject params, InterfaceC537170KvI iReturn) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(iReturn, "iReturn");
                super.handle(params, iReturn);
            }

            @Override // X.AbstractC1506330pC0, com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod
            public final void handle(JSONObject params, IBridgeMethod.ICallback callback) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                if (this.c == null) {
                    String name = this.b;
                    Intrinsics.checkNotNullParameter(name, "name");
                    Intrinsics.areEqual(this.b, name);
                    if (this.c != null) {
                        MapsKt__MapsKt.emptyMap();
                    } else {
                        IBridgeMethod iBridgeMethodInvoke = this.a.invoke(getContextProviderFactory());
                        this.c = iBridgeMethodInvoke;
                        MapsKt__MapsJVMKt.mapOf(TuplesKt.to(name, iBridgeMethodInvoke));
                    }
                }
                IBridgeMethod iBridgeMethod = this.c;
                if (iBridgeMethod != null) {
                    iBridgeMethod.handle(params, callback);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(contextProviderFactory);
                Intrinsics.checkNotNullParameter(str9, "bridgeName");
                Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
                Intrinsics.checkNotNullParameter(aFLambdaS389S0000000_318, "bridgeDesc");
                this.a = aFLambdaS389S0000000_318;
                this.b = str9;
            }
        }, new AbstractC1506330pC0(str10, contextProviderFactory, aFLambdaS389S0000000_319) { // from class: X.0hs1
            public final Function1<ContextProviderFactory, IBridgeMethod> a;
            public final String b;
            public IBridgeMethod c;

            @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
            public final String getName() {
                return this.b;
            }

            @Override // com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod, com.bytedance.ies.bullet.service.base.IReleasable, com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod
            public final void release() {
                String simpleName;
                super.release();
                IBridgeMethod iBridgeMethod = this.c;
                if (iBridgeMethod != null) {
                    iBridgeMethod.release();
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("release ");
                sb.append(this.b);
                sb.append(" with real bridge ");
                IBridgeMethod iBridgeMethod2 = this.c;
                if (iBridgeMethod2 != null) {
                    simpleName = iBridgeMethod2.getClass().getSimpleName();
                } else {
                    simpleName = null;
                }
                sb.append(simpleName);
                StringBuilderCache.release(sb);
            }

            @Override // X.AbstractC1506330pC0
            public final void handle(JSONObject params, InterfaceC537170KvI iReturn) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(iReturn, "iReturn");
                super.handle(params, iReturn);
            }

            @Override // X.AbstractC1506330pC0, com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod
            public final void handle(JSONObject params, IBridgeMethod.ICallback callback) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                if (this.c == null) {
                    String name = this.b;
                    Intrinsics.checkNotNullParameter(name, "name");
                    Intrinsics.areEqual(this.b, name);
                    if (this.c != null) {
                        MapsKt__MapsKt.emptyMap();
                    } else {
                        IBridgeMethod iBridgeMethodInvoke = this.a.invoke(getContextProviderFactory());
                        this.c = iBridgeMethodInvoke;
                        MapsKt__MapsJVMKt.mapOf(TuplesKt.to(name, iBridgeMethodInvoke));
                    }
                }
                IBridgeMethod iBridgeMethod = this.c;
                if (iBridgeMethod != null) {
                    iBridgeMethod.handle(params, callback);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(contextProviderFactory);
                Intrinsics.checkNotNullParameter(str10, "bridgeName");
                Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
                Intrinsics.checkNotNullParameter(aFLambdaS389S0000000_319, "bridgeDesc");
                this.a = aFLambdaS389S0000000_319;
                this.b = str10;
            }
        }, new AbstractC1506330pC0(str11, contextProviderFactory, aFLambdaS389S0000000_3110) { // from class: X.0hs1
            public final Function1<ContextProviderFactory, IBridgeMethod> a;
            public final String b;
            public IBridgeMethod c;

            @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
            public final String getName() {
                return this.b;
            }

            @Override // com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod, com.bytedance.ies.bullet.service.base.IReleasable, com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod
            public final void release() {
                String simpleName;
                super.release();
                IBridgeMethod iBridgeMethod = this.c;
                if (iBridgeMethod != null) {
                    iBridgeMethod.release();
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("release ");
                sb.append(this.b);
                sb.append(" with real bridge ");
                IBridgeMethod iBridgeMethod2 = this.c;
                if (iBridgeMethod2 != null) {
                    simpleName = iBridgeMethod2.getClass().getSimpleName();
                } else {
                    simpleName = null;
                }
                sb.append(simpleName);
                StringBuilderCache.release(sb);
            }

            @Override // X.AbstractC1506330pC0
            public final void handle(JSONObject params, InterfaceC537170KvI iReturn) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(iReturn, "iReturn");
                super.handle(params, iReturn);
            }

            @Override // X.AbstractC1506330pC0, com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod
            public final void handle(JSONObject params, IBridgeMethod.ICallback callback) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                if (this.c == null) {
                    String name = this.b;
                    Intrinsics.checkNotNullParameter(name, "name");
                    Intrinsics.areEqual(this.b, name);
                    if (this.c != null) {
                        MapsKt__MapsKt.emptyMap();
                    } else {
                        IBridgeMethod iBridgeMethodInvoke = this.a.invoke(getContextProviderFactory());
                        this.c = iBridgeMethodInvoke;
                        MapsKt__MapsJVMKt.mapOf(TuplesKt.to(name, iBridgeMethodInvoke));
                    }
                }
                IBridgeMethod iBridgeMethod = this.c;
                if (iBridgeMethod != null) {
                    iBridgeMethod.handle(params, callback);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(contextProviderFactory);
                Intrinsics.checkNotNullParameter(str11, "bridgeName");
                Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
                Intrinsics.checkNotNullParameter(aFLambdaS389S0000000_3110, "bridgeDesc");
                this.a = aFLambdaS389S0000000_3110;
                this.b = str11;
            }
        }, new AbstractC1506330pC0(str12, contextProviderFactory, aFLambdaS389S0000000_3111) { // from class: X.0hs1
            public final Function1<ContextProviderFactory, IBridgeMethod> a;
            public final String b;
            public IBridgeMethod c;

            @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
            public final String getName() {
                return this.b;
            }

            @Override // com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod, com.bytedance.ies.bullet.service.base.IReleasable, com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod
            public final void release() {
                String simpleName;
                super.release();
                IBridgeMethod iBridgeMethod = this.c;
                if (iBridgeMethod != null) {
                    iBridgeMethod.release();
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("release ");
                sb.append(this.b);
                sb.append(" with real bridge ");
                IBridgeMethod iBridgeMethod2 = this.c;
                if (iBridgeMethod2 != null) {
                    simpleName = iBridgeMethod2.getClass().getSimpleName();
                } else {
                    simpleName = null;
                }
                sb.append(simpleName);
                StringBuilderCache.release(sb);
            }

            @Override // X.AbstractC1506330pC0
            public final void handle(JSONObject params, InterfaceC537170KvI iReturn) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(iReturn, "iReturn");
                super.handle(params, iReturn);
            }

            @Override // X.AbstractC1506330pC0, com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod
            public final void handle(JSONObject params, IBridgeMethod.ICallback callback) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                if (this.c == null) {
                    String name = this.b;
                    Intrinsics.checkNotNullParameter(name, "name");
                    Intrinsics.areEqual(this.b, name);
                    if (this.c != null) {
                        MapsKt__MapsKt.emptyMap();
                    } else {
                        IBridgeMethod iBridgeMethodInvoke = this.a.invoke(getContextProviderFactory());
                        this.c = iBridgeMethodInvoke;
                        MapsKt__MapsJVMKt.mapOf(TuplesKt.to(name, iBridgeMethodInvoke));
                    }
                }
                IBridgeMethod iBridgeMethod = this.c;
                if (iBridgeMethod != null) {
                    iBridgeMethod.handle(params, callback);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(contextProviderFactory);
                Intrinsics.checkNotNullParameter(str12, "bridgeName");
                Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
                Intrinsics.checkNotNullParameter(aFLambdaS389S0000000_3111, "bridgeDesc");
                this.a = aFLambdaS389S0000000_3111;
                this.b = str12;
            }
        }, new AbstractC1506330pC0(str13, contextProviderFactory, aFLambdaS389S0000000_3112) { // from class: X.0hs1
            public final Function1<ContextProviderFactory, IBridgeMethod> a;
            public final String b;
            public IBridgeMethod c;

            @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
            public final String getName() {
                return this.b;
            }

            @Override // com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod, com.bytedance.ies.bullet.service.base.IReleasable, com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod
            public final void release() {
                String simpleName;
                super.release();
                IBridgeMethod iBridgeMethod = this.c;
                if (iBridgeMethod != null) {
                    iBridgeMethod.release();
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("release ");
                sb.append(this.b);
                sb.append(" with real bridge ");
                IBridgeMethod iBridgeMethod2 = this.c;
                if (iBridgeMethod2 != null) {
                    simpleName = iBridgeMethod2.getClass().getSimpleName();
                } else {
                    simpleName = null;
                }
                sb.append(simpleName);
                StringBuilderCache.release(sb);
            }

            @Override // X.AbstractC1506330pC0
            public final void handle(JSONObject params, InterfaceC537170KvI iReturn) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(iReturn, "iReturn");
                super.handle(params, iReturn);
            }

            @Override // X.AbstractC1506330pC0, com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod
            public final void handle(JSONObject params, IBridgeMethod.ICallback callback) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                if (this.c == null) {
                    String name = this.b;
                    Intrinsics.checkNotNullParameter(name, "name");
                    Intrinsics.areEqual(this.b, name);
                    if (this.c != null) {
                        MapsKt__MapsKt.emptyMap();
                    } else {
                        IBridgeMethod iBridgeMethodInvoke = this.a.invoke(getContextProviderFactory());
                        this.c = iBridgeMethodInvoke;
                        MapsKt__MapsJVMKt.mapOf(TuplesKt.to(name, iBridgeMethodInvoke));
                    }
                }
                IBridgeMethod iBridgeMethod = this.c;
                if (iBridgeMethod != null) {
                    iBridgeMethod.handle(params, callback);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(contextProviderFactory);
                Intrinsics.checkNotNullParameter(str13, "bridgeName");
                Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
                Intrinsics.checkNotNullParameter(aFLambdaS389S0000000_3112, "bridgeDesc");
                this.a = aFLambdaS389S0000000_3112;
                this.b = str13;
            }
        }, new AbstractC1506330pC0(str14, contextProviderFactory, aFLambdaS389S0000000_3113) { // from class: X.0hs1
            public final Function1<ContextProviderFactory, IBridgeMethod> a;
            public final String b;
            public IBridgeMethod c;

            @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
            public final String getName() {
                return this.b;
            }

            @Override // com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod, com.bytedance.ies.bullet.service.base.IReleasable, com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod
            public final void release() {
                String simpleName;
                super.release();
                IBridgeMethod iBridgeMethod = this.c;
                if (iBridgeMethod != null) {
                    iBridgeMethod.release();
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("release ");
                sb.append(this.b);
                sb.append(" with real bridge ");
                IBridgeMethod iBridgeMethod2 = this.c;
                if (iBridgeMethod2 != null) {
                    simpleName = iBridgeMethod2.getClass().getSimpleName();
                } else {
                    simpleName = null;
                }
                sb.append(simpleName);
                StringBuilderCache.release(sb);
            }

            @Override // X.AbstractC1506330pC0
            public final void handle(JSONObject params, InterfaceC537170KvI iReturn) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(iReturn, "iReturn");
                super.handle(params, iReturn);
            }

            @Override // X.AbstractC1506330pC0, com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod
            public final void handle(JSONObject params, IBridgeMethod.ICallback callback) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                if (this.c == null) {
                    String name = this.b;
                    Intrinsics.checkNotNullParameter(name, "name");
                    Intrinsics.areEqual(this.b, name);
                    if (this.c != null) {
                        MapsKt__MapsKt.emptyMap();
                    } else {
                        IBridgeMethod iBridgeMethodInvoke = this.a.invoke(getContextProviderFactory());
                        this.c = iBridgeMethodInvoke;
                        MapsKt__MapsJVMKt.mapOf(TuplesKt.to(name, iBridgeMethodInvoke));
                    }
                }
                IBridgeMethod iBridgeMethod = this.c;
                if (iBridgeMethod != null) {
                    iBridgeMethod.handle(params, callback);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(contextProviderFactory);
                Intrinsics.checkNotNullParameter(str14, "bridgeName");
                Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
                Intrinsics.checkNotNullParameter(aFLambdaS389S0000000_3113, "bridgeDesc");
                this.a = aFLambdaS389S0000000_3113;
                this.b = str14;
            }
        }, new AbstractC1506330pC0(str15, contextProviderFactory, aFLambdaS389S0000000_3114) { // from class: X.0hs1
            public final Function1<ContextProviderFactory, IBridgeMethod> a;
            public final String b;
            public IBridgeMethod c;

            @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
            public final String getName() {
                return this.b;
            }

            @Override // com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod, com.bytedance.ies.bullet.service.base.IReleasable, com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod
            public final void release() {
                String simpleName;
                super.release();
                IBridgeMethod iBridgeMethod = this.c;
                if (iBridgeMethod != null) {
                    iBridgeMethod.release();
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("release ");
                sb.append(this.b);
                sb.append(" with real bridge ");
                IBridgeMethod iBridgeMethod2 = this.c;
                if (iBridgeMethod2 != null) {
                    simpleName = iBridgeMethod2.getClass().getSimpleName();
                } else {
                    simpleName = null;
                }
                sb.append(simpleName);
                StringBuilderCache.release(sb);
            }

            @Override // X.AbstractC1506330pC0
            public final void handle(JSONObject params, InterfaceC537170KvI iReturn) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(iReturn, "iReturn");
                super.handle(params, iReturn);
            }

            @Override // X.AbstractC1506330pC0, com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod
            public final void handle(JSONObject params, IBridgeMethod.ICallback callback) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                if (this.c == null) {
                    String name = this.b;
                    Intrinsics.checkNotNullParameter(name, "name");
                    Intrinsics.areEqual(this.b, name);
                    if (this.c != null) {
                        MapsKt__MapsKt.emptyMap();
                    } else {
                        IBridgeMethod iBridgeMethodInvoke = this.a.invoke(getContextProviderFactory());
                        this.c = iBridgeMethodInvoke;
                        MapsKt__MapsJVMKt.mapOf(TuplesKt.to(name, iBridgeMethodInvoke));
                    }
                }
                IBridgeMethod iBridgeMethod = this.c;
                if (iBridgeMethod != null) {
                    iBridgeMethod.handle(params, callback);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(contextProviderFactory);
                Intrinsics.checkNotNullParameter(str15, "bridgeName");
                Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
                Intrinsics.checkNotNullParameter(aFLambdaS389S0000000_3114, "bridgeDesc");
                this.a = aFLambdaS389S0000000_3114;
                this.b = str15;
            }
        }, new AbstractC1506330pC0(str16, contextProviderFactory, aFLambdaS389S0000000_3115) { // from class: X.0hs1
            public final Function1<ContextProviderFactory, IBridgeMethod> a;
            public final String b;
            public IBridgeMethod c;

            @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
            public final String getName() {
                return this.b;
            }

            @Override // com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod, com.bytedance.ies.bullet.service.base.IReleasable, com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod
            public final void release() {
                String simpleName;
                super.release();
                IBridgeMethod iBridgeMethod = this.c;
                if (iBridgeMethod != null) {
                    iBridgeMethod.release();
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("release ");
                sb.append(this.b);
                sb.append(" with real bridge ");
                IBridgeMethod iBridgeMethod2 = this.c;
                if (iBridgeMethod2 != null) {
                    simpleName = iBridgeMethod2.getClass().getSimpleName();
                } else {
                    simpleName = null;
                }
                sb.append(simpleName);
                StringBuilderCache.release(sb);
            }

            @Override // X.AbstractC1506330pC0
            public final void handle(JSONObject params, InterfaceC537170KvI iReturn) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(iReturn, "iReturn");
                super.handle(params, iReturn);
            }

            @Override // X.AbstractC1506330pC0, com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod
            public final void handle(JSONObject params, IBridgeMethod.ICallback callback) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                if (this.c == null) {
                    String name = this.b;
                    Intrinsics.checkNotNullParameter(name, "name");
                    Intrinsics.areEqual(this.b, name);
                    if (this.c != null) {
                        MapsKt__MapsKt.emptyMap();
                    } else {
                        IBridgeMethod iBridgeMethodInvoke = this.a.invoke(getContextProviderFactory());
                        this.c = iBridgeMethodInvoke;
                        MapsKt__MapsJVMKt.mapOf(TuplesKt.to(name, iBridgeMethodInvoke));
                    }
                }
                IBridgeMethod iBridgeMethod = this.c;
                if (iBridgeMethod != null) {
                    iBridgeMethod.handle(params, callback);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(contextProviderFactory);
                Intrinsics.checkNotNullParameter(str16, "bridgeName");
                Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
                Intrinsics.checkNotNullParameter(aFLambdaS389S0000000_3115, "bridgeDesc");
                this.a = aFLambdaS389S0000000_3115;
                this.b = str16;
            }
        }, abstractC1506330pC02, new AbstractC1506330pC0(str18, contextProviderFactory, aFLambdaS389S0000000_3117) { // from class: X.0hs1
            public final Function1<ContextProviderFactory, IBridgeMethod> a;
            public final String b;
            public IBridgeMethod c;

            @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
            public final String getName() {
                return this.b;
            }

            @Override // com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod, com.bytedance.ies.bullet.service.base.IReleasable, com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod
            public final void release() {
                String simpleName;
                super.release();
                IBridgeMethod iBridgeMethod = this.c;
                if (iBridgeMethod != null) {
                    iBridgeMethod.release();
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("release ");
                sb.append(this.b);
                sb.append(" with real bridge ");
                IBridgeMethod iBridgeMethod2 = this.c;
                if (iBridgeMethod2 != null) {
                    simpleName = iBridgeMethod2.getClass().getSimpleName();
                } else {
                    simpleName = null;
                }
                sb.append(simpleName);
                StringBuilderCache.release(sb);
            }

            @Override // X.AbstractC1506330pC0
            public final void handle(JSONObject params, InterfaceC537170KvI iReturn) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(iReturn, "iReturn");
                super.handle(params, iReturn);
            }

            @Override // X.AbstractC1506330pC0, com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod
            public final void handle(JSONObject params, IBridgeMethod.ICallback callback) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                if (this.c == null) {
                    String name = this.b;
                    Intrinsics.checkNotNullParameter(name, "name");
                    Intrinsics.areEqual(this.b, name);
                    if (this.c != null) {
                        MapsKt__MapsKt.emptyMap();
                    } else {
                        IBridgeMethod iBridgeMethodInvoke = this.a.invoke(getContextProviderFactory());
                        this.c = iBridgeMethodInvoke;
                        MapsKt__MapsJVMKt.mapOf(TuplesKt.to(name, iBridgeMethodInvoke));
                    }
                }
                IBridgeMethod iBridgeMethod = this.c;
                if (iBridgeMethod != null) {
                    iBridgeMethod.handle(params, callback);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(contextProviderFactory);
                Intrinsics.checkNotNullParameter(str18, "bridgeName");
                Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
                Intrinsics.checkNotNullParameter(aFLambdaS389S0000000_3117, "bridgeDesc");
                this.a = aFLambdaS389S0000000_3117;
                this.b = str18;
            }
        }, new AbstractC1506330pC0(str19, contextProviderFactory, aFLambdaS389S0000000_3118) { // from class: X.0hs1
            public final Function1<ContextProviderFactory, IBridgeMethod> a;
            public final String b;
            public IBridgeMethod c;

            @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
            public final String getName() {
                return this.b;
            }

            @Override // com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod, com.bytedance.ies.bullet.service.base.IReleasable, com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod
            public final void release() {
                String simpleName;
                super.release();
                IBridgeMethod iBridgeMethod = this.c;
                if (iBridgeMethod != null) {
                    iBridgeMethod.release();
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("release ");
                sb.append(this.b);
                sb.append(" with real bridge ");
                IBridgeMethod iBridgeMethod2 = this.c;
                if (iBridgeMethod2 != null) {
                    simpleName = iBridgeMethod2.getClass().getSimpleName();
                } else {
                    simpleName = null;
                }
                sb.append(simpleName);
                StringBuilderCache.release(sb);
            }

            @Override // X.AbstractC1506330pC0
            public final void handle(JSONObject params, InterfaceC537170KvI iReturn) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(iReturn, "iReturn");
                super.handle(params, iReturn);
            }

            @Override // X.AbstractC1506330pC0, com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod
            public final void handle(JSONObject params, IBridgeMethod.ICallback callback) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                if (this.c == null) {
                    String name = this.b;
                    Intrinsics.checkNotNullParameter(name, "name");
                    Intrinsics.areEqual(this.b, name);
                    if (this.c != null) {
                        MapsKt__MapsKt.emptyMap();
                    } else {
                        IBridgeMethod iBridgeMethodInvoke = this.a.invoke(getContextProviderFactory());
                        this.c = iBridgeMethodInvoke;
                        MapsKt__MapsJVMKt.mapOf(TuplesKt.to(name, iBridgeMethodInvoke));
                    }
                }
                IBridgeMethod iBridgeMethod = this.c;
                if (iBridgeMethod != null) {
                    iBridgeMethod.handle(params, callback);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(contextProviderFactory);
                Intrinsics.checkNotNullParameter(str19, "bridgeName");
                Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
                Intrinsics.checkNotNullParameter(aFLambdaS389S0000000_3118, "bridgeDesc");
                this.a = aFLambdaS389S0000000_3118;
                this.b = str19;
            }
        }, new AbstractC1506330pC0(str20, contextProviderFactory, aFLambdaS389S0000000_3119) { // from class: X.0hs1
            public final Function1<ContextProviderFactory, IBridgeMethod> a;
            public final String b;
            public IBridgeMethod c;

            @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
            public final String getName() {
                return this.b;
            }

            @Override // com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod, com.bytedance.ies.bullet.service.base.IReleasable, com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod
            public final void release() {
                String simpleName;
                super.release();
                IBridgeMethod iBridgeMethod = this.c;
                if (iBridgeMethod != null) {
                    iBridgeMethod.release();
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("release ");
                sb.append(this.b);
                sb.append(" with real bridge ");
                IBridgeMethod iBridgeMethod2 = this.c;
                if (iBridgeMethod2 != null) {
                    simpleName = iBridgeMethod2.getClass().getSimpleName();
                } else {
                    simpleName = null;
                }
                sb.append(simpleName);
                StringBuilderCache.release(sb);
            }

            @Override // X.AbstractC1506330pC0
            public final void handle(JSONObject params, InterfaceC537170KvI iReturn) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(iReturn, "iReturn");
                super.handle(params, iReturn);
            }

            @Override // X.AbstractC1506330pC0, com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod
            public final void handle(JSONObject params, IBridgeMethod.ICallback callback) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                if (this.c == null) {
                    String name = this.b;
                    Intrinsics.checkNotNullParameter(name, "name");
                    Intrinsics.areEqual(this.b, name);
                    if (this.c != null) {
                        MapsKt__MapsKt.emptyMap();
                    } else {
                        IBridgeMethod iBridgeMethodInvoke = this.a.invoke(getContextProviderFactory());
                        this.c = iBridgeMethodInvoke;
                        MapsKt__MapsJVMKt.mapOf(TuplesKt.to(name, iBridgeMethodInvoke));
                    }
                }
                IBridgeMethod iBridgeMethod = this.c;
                if (iBridgeMethod != null) {
                    iBridgeMethod.handle(params, callback);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(contextProviderFactory);
                Intrinsics.checkNotNullParameter(str20, "bridgeName");
                Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
                Intrinsics.checkNotNullParameter(aFLambdaS389S0000000_3119, "bridgeDesc");
                this.a = aFLambdaS389S0000000_3119;
                this.b = str20;
            }
        }, new AbstractC1506330pC0(str21, contextProviderFactory, aFLambdaS384S0000000_26) { // from class: X.0hs1
            public final Function1<ContextProviderFactory, IBridgeMethod> a;
            public final String b;
            public IBridgeMethod c;

            @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
            public final String getName() {
                return this.b;
            }

            @Override // com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod, com.bytedance.ies.bullet.service.base.IReleasable, com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod
            public final void release() {
                String simpleName;
                super.release();
                IBridgeMethod iBridgeMethod = this.c;
                if (iBridgeMethod != null) {
                    iBridgeMethod.release();
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("release ");
                sb.append(this.b);
                sb.append(" with real bridge ");
                IBridgeMethod iBridgeMethod2 = this.c;
                if (iBridgeMethod2 != null) {
                    simpleName = iBridgeMethod2.getClass().getSimpleName();
                } else {
                    simpleName = null;
                }
                sb.append(simpleName);
                StringBuilderCache.release(sb);
            }

            @Override // X.AbstractC1506330pC0
            public final void handle(JSONObject params, InterfaceC537170KvI iReturn) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(iReturn, "iReturn");
                super.handle(params, iReturn);
            }

            @Override // X.AbstractC1506330pC0, com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod
            public final void handle(JSONObject params, IBridgeMethod.ICallback callback) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                if (this.c == null) {
                    String name = this.b;
                    Intrinsics.checkNotNullParameter(name, "name");
                    Intrinsics.areEqual(this.b, name);
                    if (this.c != null) {
                        MapsKt__MapsKt.emptyMap();
                    } else {
                        IBridgeMethod iBridgeMethodInvoke = this.a.invoke(getContextProviderFactory());
                        this.c = iBridgeMethodInvoke;
                        MapsKt__MapsJVMKt.mapOf(TuplesKt.to(name, iBridgeMethodInvoke));
                    }
                }
                IBridgeMethod iBridgeMethod = this.c;
                if (iBridgeMethod != null) {
                    iBridgeMethod.handle(params, callback);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(contextProviderFactory);
                Intrinsics.checkNotNullParameter(str21, "bridgeName");
                Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
                Intrinsics.checkNotNullParameter(aFLambdaS384S0000000_26, "bridgeDesc");
                this.a = aFLambdaS384S0000000_26;
                this.b = str21;
            }
        }, new AbstractC1506330pC0(str22, contextProviderFactory, aFLambdaS384S0000000_262) { // from class: X.0hs1
            public final Function1<ContextProviderFactory, IBridgeMethod> a;
            public final String b;
            public IBridgeMethod c;

            @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
            public final String getName() {
                return this.b;
            }

            @Override // com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod, com.bytedance.ies.bullet.service.base.IReleasable, com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod
            public final void release() {
                String simpleName;
                super.release();
                IBridgeMethod iBridgeMethod = this.c;
                if (iBridgeMethod != null) {
                    iBridgeMethod.release();
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("release ");
                sb.append(this.b);
                sb.append(" with real bridge ");
                IBridgeMethod iBridgeMethod2 = this.c;
                if (iBridgeMethod2 != null) {
                    simpleName = iBridgeMethod2.getClass().getSimpleName();
                } else {
                    simpleName = null;
                }
                sb.append(simpleName);
                StringBuilderCache.release(sb);
            }

            @Override // X.AbstractC1506330pC0
            public final void handle(JSONObject params, InterfaceC537170KvI iReturn) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(iReturn, "iReturn");
                super.handle(params, iReturn);
            }

            @Override // X.AbstractC1506330pC0, com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod
            public final void handle(JSONObject params, IBridgeMethod.ICallback callback) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                if (this.c == null) {
                    String name = this.b;
                    Intrinsics.checkNotNullParameter(name, "name");
                    Intrinsics.areEqual(this.b, name);
                    if (this.c != null) {
                        MapsKt__MapsKt.emptyMap();
                    } else {
                        IBridgeMethod iBridgeMethodInvoke = this.a.invoke(getContextProviderFactory());
                        this.c = iBridgeMethodInvoke;
                        MapsKt__MapsJVMKt.mapOf(TuplesKt.to(name, iBridgeMethodInvoke));
                    }
                }
                IBridgeMethod iBridgeMethod = this.c;
                if (iBridgeMethod != null) {
                    iBridgeMethod.handle(params, callback);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(contextProviderFactory);
                Intrinsics.checkNotNullParameter(str22, "bridgeName");
                Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
                Intrinsics.checkNotNullParameter(aFLambdaS384S0000000_262, "bridgeDesc");
                this.a = aFLambdaS384S0000000_262;
                this.b = str22;
            }
        }, new AbstractC1506330pC0(str23, contextProviderFactory, aFLambdaS384S0000000_263) { // from class: X.0hs1
            public final Function1<ContextProviderFactory, IBridgeMethod> a;
            public final String b;
            public IBridgeMethod c;

            @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
            public final String getName() {
                return this.b;
            }

            @Override // com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod, com.bytedance.ies.bullet.service.base.IReleasable, com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod
            public final void release() {
                String simpleName;
                super.release();
                IBridgeMethod iBridgeMethod = this.c;
                if (iBridgeMethod != null) {
                    iBridgeMethod.release();
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("release ");
                sb.append(this.b);
                sb.append(" with real bridge ");
                IBridgeMethod iBridgeMethod2 = this.c;
                if (iBridgeMethod2 != null) {
                    simpleName = iBridgeMethod2.getClass().getSimpleName();
                } else {
                    simpleName = null;
                }
                sb.append(simpleName);
                StringBuilderCache.release(sb);
            }

            @Override // X.AbstractC1506330pC0
            public final void handle(JSONObject params, InterfaceC537170KvI iReturn) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(iReturn, "iReturn");
                super.handle(params, iReturn);
            }

            @Override // X.AbstractC1506330pC0, com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod
            public final void handle(JSONObject params, IBridgeMethod.ICallback callback) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                if (this.c == null) {
                    String name = this.b;
                    Intrinsics.checkNotNullParameter(name, "name");
                    Intrinsics.areEqual(this.b, name);
                    if (this.c != null) {
                        MapsKt__MapsKt.emptyMap();
                    } else {
                        IBridgeMethod iBridgeMethodInvoke = this.a.invoke(getContextProviderFactory());
                        this.c = iBridgeMethodInvoke;
                        MapsKt__MapsJVMKt.mapOf(TuplesKt.to(name, iBridgeMethodInvoke));
                    }
                }
                IBridgeMethod iBridgeMethod = this.c;
                if (iBridgeMethod != null) {
                    iBridgeMethod.handle(params, callback);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(contextProviderFactory);
                Intrinsics.checkNotNullParameter(str23, "bridgeName");
                Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
                Intrinsics.checkNotNullParameter(aFLambdaS384S0000000_263, "bridgeDesc");
                this.a = aFLambdaS384S0000000_263;
                this.b = str23;
            }
        }, new AbstractC1506330pC0(str24, contextProviderFactory, aFLambdaS384S0000000_264) { // from class: X.0hs1
            public final Function1<ContextProviderFactory, IBridgeMethod> a;
            public final String b;
            public IBridgeMethod c;

            @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
            public final String getName() {
                return this.b;
            }

            @Override // com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod, com.bytedance.ies.bullet.service.base.IReleasable, com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod
            public final void release() {
                String simpleName;
                super.release();
                IBridgeMethod iBridgeMethod = this.c;
                if (iBridgeMethod != null) {
                    iBridgeMethod.release();
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("release ");
                sb.append(this.b);
                sb.append(" with real bridge ");
                IBridgeMethod iBridgeMethod2 = this.c;
                if (iBridgeMethod2 != null) {
                    simpleName = iBridgeMethod2.getClass().getSimpleName();
                } else {
                    simpleName = null;
                }
                sb.append(simpleName);
                StringBuilderCache.release(sb);
            }

            @Override // X.AbstractC1506330pC0
            public final void handle(JSONObject params, InterfaceC537170KvI iReturn) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(iReturn, "iReturn");
                super.handle(params, iReturn);
            }

            @Override // X.AbstractC1506330pC0, com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod
            public final void handle(JSONObject params, IBridgeMethod.ICallback callback) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                if (this.c == null) {
                    String name = this.b;
                    Intrinsics.checkNotNullParameter(name, "name");
                    Intrinsics.areEqual(this.b, name);
                    if (this.c != null) {
                        MapsKt__MapsKt.emptyMap();
                    } else {
                        IBridgeMethod iBridgeMethodInvoke = this.a.invoke(getContextProviderFactory());
                        this.c = iBridgeMethodInvoke;
                        MapsKt__MapsJVMKt.mapOf(TuplesKt.to(name, iBridgeMethodInvoke));
                    }
                }
                IBridgeMethod iBridgeMethod = this.c;
                if (iBridgeMethod != null) {
                    iBridgeMethod.handle(params, callback);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(contextProviderFactory);
                Intrinsics.checkNotNullParameter(str24, "bridgeName");
                Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
                Intrinsics.checkNotNullParameter(aFLambdaS384S0000000_264, "bridgeDesc");
                this.a = aFLambdaS384S0000000_264;
                this.b = str24;
            }
        }, new AbstractC1506330pC0(str25, contextProviderFactory, aFLambdaS365S0000000_122) { // from class: X.0hs1
            public final Function1<ContextProviderFactory, IBridgeMethod> a;
            public final String b;
            public IBridgeMethod c;

            @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
            public final String getName() {
                return this.b;
            }

            @Override // com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod, com.bytedance.ies.bullet.service.base.IReleasable, com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod
            public final void release() {
                String simpleName;
                super.release();
                IBridgeMethod iBridgeMethod = this.c;
                if (iBridgeMethod != null) {
                    iBridgeMethod.release();
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("release ");
                sb.append(this.b);
                sb.append(" with real bridge ");
                IBridgeMethod iBridgeMethod2 = this.c;
                if (iBridgeMethod2 != null) {
                    simpleName = iBridgeMethod2.getClass().getSimpleName();
                } else {
                    simpleName = null;
                }
                sb.append(simpleName);
                StringBuilderCache.release(sb);
            }

            @Override // X.AbstractC1506330pC0
            public final void handle(JSONObject params, InterfaceC537170KvI iReturn) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(iReturn, "iReturn");
                super.handle(params, iReturn);
            }

            @Override // X.AbstractC1506330pC0, com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod
            public final void handle(JSONObject params, IBridgeMethod.ICallback callback) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                if (this.c == null) {
                    String name = this.b;
                    Intrinsics.checkNotNullParameter(name, "name");
                    Intrinsics.areEqual(this.b, name);
                    if (this.c != null) {
                        MapsKt__MapsKt.emptyMap();
                    } else {
                        IBridgeMethod iBridgeMethodInvoke = this.a.invoke(getContextProviderFactory());
                        this.c = iBridgeMethodInvoke;
                        MapsKt__MapsJVMKt.mapOf(TuplesKt.to(name, iBridgeMethodInvoke));
                    }
                }
                IBridgeMethod iBridgeMethod = this.c;
                if (iBridgeMethod != null) {
                    iBridgeMethod.handle(params, callback);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(contextProviderFactory);
                Intrinsics.checkNotNullParameter(str25, "bridgeName");
                Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
                Intrinsics.checkNotNullParameter(aFLambdaS365S0000000_122, "bridgeDesc");
                this.a = aFLambdaS365S0000000_122;
                this.b = str25;
            }
        }, new AbstractC1506330pC0(str26, contextProviderFactory, aFLambdaS389S0000000_3120) { // from class: X.0hs1
            public final Function1<ContextProviderFactory, IBridgeMethod> a;
            public final String b;
            public IBridgeMethod c;

            @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
            public final String getName() {
                return this.b;
            }

            @Override // com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod, com.bytedance.ies.bullet.service.base.IReleasable, com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod
            public final void release() {
                String simpleName;
                super.release();
                IBridgeMethod iBridgeMethod = this.c;
                if (iBridgeMethod != null) {
                    iBridgeMethod.release();
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("release ");
                sb.append(this.b);
                sb.append(" with real bridge ");
                IBridgeMethod iBridgeMethod2 = this.c;
                if (iBridgeMethod2 != null) {
                    simpleName = iBridgeMethod2.getClass().getSimpleName();
                } else {
                    simpleName = null;
                }
                sb.append(simpleName);
                StringBuilderCache.release(sb);
            }

            @Override // X.AbstractC1506330pC0
            public final void handle(JSONObject params, InterfaceC537170KvI iReturn) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(iReturn, "iReturn");
                super.handle(params, iReturn);
            }

            @Override // X.AbstractC1506330pC0, com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod
            public final void handle(JSONObject params, IBridgeMethod.ICallback callback) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                if (this.c == null) {
                    String name = this.b;
                    Intrinsics.checkNotNullParameter(name, "name");
                    Intrinsics.areEqual(this.b, name);
                    if (this.c != null) {
                        MapsKt__MapsKt.emptyMap();
                    } else {
                        IBridgeMethod iBridgeMethodInvoke = this.a.invoke(getContextProviderFactory());
                        this.c = iBridgeMethodInvoke;
                        MapsKt__MapsJVMKt.mapOf(TuplesKt.to(name, iBridgeMethodInvoke));
                    }
                }
                IBridgeMethod iBridgeMethod = this.c;
                if (iBridgeMethod != null) {
                    iBridgeMethod.handle(params, callback);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(contextProviderFactory);
                Intrinsics.checkNotNullParameter(str26, "bridgeName");
                Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
                Intrinsics.checkNotNullParameter(aFLambdaS389S0000000_3120, "bridgeDesc");
                this.a = aFLambdaS389S0000000_3120;
                this.b = str26;
            }
        }, new AbstractC1506330pC0(str27, contextProviderFactory, aFLambdaS389S0000000_3121) { // from class: X.0hs1
            public final Function1<ContextProviderFactory, IBridgeMethod> a;
            public final String b;
            public IBridgeMethod c;

            @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
            public final String getName() {
                return this.b;
            }

            @Override // com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod, com.bytedance.ies.bullet.service.base.IReleasable, com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod
            public final void release() {
                String simpleName;
                super.release();
                IBridgeMethod iBridgeMethod = this.c;
                if (iBridgeMethod != null) {
                    iBridgeMethod.release();
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("release ");
                sb.append(this.b);
                sb.append(" with real bridge ");
                IBridgeMethod iBridgeMethod2 = this.c;
                if (iBridgeMethod2 != null) {
                    simpleName = iBridgeMethod2.getClass().getSimpleName();
                } else {
                    simpleName = null;
                }
                sb.append(simpleName);
                StringBuilderCache.release(sb);
            }

            @Override // X.AbstractC1506330pC0
            public final void handle(JSONObject params, InterfaceC537170KvI iReturn) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(iReturn, "iReturn");
                super.handle(params, iReturn);
            }

            @Override // X.AbstractC1506330pC0, com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod
            public final void handle(JSONObject params, IBridgeMethod.ICallback callback) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                if (this.c == null) {
                    String name = this.b;
                    Intrinsics.checkNotNullParameter(name, "name");
                    Intrinsics.areEqual(this.b, name);
                    if (this.c != null) {
                        MapsKt__MapsKt.emptyMap();
                    } else {
                        IBridgeMethod iBridgeMethodInvoke = this.a.invoke(getContextProviderFactory());
                        this.c = iBridgeMethodInvoke;
                        MapsKt__MapsJVMKt.mapOf(TuplesKt.to(name, iBridgeMethodInvoke));
                    }
                }
                IBridgeMethod iBridgeMethod = this.c;
                if (iBridgeMethod != null) {
                    iBridgeMethod.handle(params, callback);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(contextProviderFactory);
                Intrinsics.checkNotNullParameter(str27, "bridgeName");
                Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
                Intrinsics.checkNotNullParameter(aFLambdaS389S0000000_3121, "bridgeDesc");
                this.a = aFLambdaS389S0000000_3121;
                this.b = str27;
            }
        }, new AbstractC1506330pC0(str28, contextProviderFactory, aFLambdaS389S0000000_3122) { // from class: X.0hs1
            public final Function1<ContextProviderFactory, IBridgeMethod> a;
            public final String b;
            public IBridgeMethod c;

            @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
            public final String getName() {
                return this.b;
            }

            @Override // com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod, com.bytedance.ies.bullet.service.base.IReleasable, com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod
            public final void release() {
                String simpleName;
                super.release();
                IBridgeMethod iBridgeMethod = this.c;
                if (iBridgeMethod != null) {
                    iBridgeMethod.release();
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("release ");
                sb.append(this.b);
                sb.append(" with real bridge ");
                IBridgeMethod iBridgeMethod2 = this.c;
                if (iBridgeMethod2 != null) {
                    simpleName = iBridgeMethod2.getClass().getSimpleName();
                } else {
                    simpleName = null;
                }
                sb.append(simpleName);
                StringBuilderCache.release(sb);
            }

            @Override // X.AbstractC1506330pC0
            public final void handle(JSONObject params, InterfaceC537170KvI iReturn) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(iReturn, "iReturn");
                super.handle(params, iReturn);
            }

            @Override // X.AbstractC1506330pC0, com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod
            public final void handle(JSONObject params, IBridgeMethod.ICallback callback) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                if (this.c == null) {
                    String name = this.b;
                    Intrinsics.checkNotNullParameter(name, "name");
                    Intrinsics.areEqual(this.b, name);
                    if (this.c != null) {
                        MapsKt__MapsKt.emptyMap();
                    } else {
                        IBridgeMethod iBridgeMethodInvoke = this.a.invoke(getContextProviderFactory());
                        this.c = iBridgeMethodInvoke;
                        MapsKt__MapsJVMKt.mapOf(TuplesKt.to(name, iBridgeMethodInvoke));
                    }
                }
                IBridgeMethod iBridgeMethod = this.c;
                if (iBridgeMethod != null) {
                    iBridgeMethod.handle(params, callback);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(contextProviderFactory);
                Intrinsics.checkNotNullParameter(str28, "bridgeName");
                Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
                Intrinsics.checkNotNullParameter(aFLambdaS389S0000000_3122, "bridgeDesc");
                this.a = aFLambdaS389S0000000_3122;
                this.b = str28;
            }
        }, new AbstractC1506330pC0(str29, contextProviderFactory, aFLambdaS384S0000000_265) { // from class: X.0hs1
            public final Function1<ContextProviderFactory, IBridgeMethod> a;
            public final String b;
            public IBridgeMethod c;

            @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
            public final String getName() {
                return this.b;
            }

            @Override // com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod, com.bytedance.ies.bullet.service.base.IReleasable, com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod
            public final void release() {
                String simpleName;
                super.release();
                IBridgeMethod iBridgeMethod = this.c;
                if (iBridgeMethod != null) {
                    iBridgeMethod.release();
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("release ");
                sb.append(this.b);
                sb.append(" with real bridge ");
                IBridgeMethod iBridgeMethod2 = this.c;
                if (iBridgeMethod2 != null) {
                    simpleName = iBridgeMethod2.getClass().getSimpleName();
                } else {
                    simpleName = null;
                }
                sb.append(simpleName);
                StringBuilderCache.release(sb);
            }

            @Override // X.AbstractC1506330pC0
            public final void handle(JSONObject params, InterfaceC537170KvI iReturn) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(iReturn, "iReturn");
                super.handle(params, iReturn);
            }

            @Override // X.AbstractC1506330pC0, com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod
            public final void handle(JSONObject params, IBridgeMethod.ICallback callback) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                if (this.c == null) {
                    String name = this.b;
                    Intrinsics.checkNotNullParameter(name, "name");
                    Intrinsics.areEqual(this.b, name);
                    if (this.c != null) {
                        MapsKt__MapsKt.emptyMap();
                    } else {
                        IBridgeMethod iBridgeMethodInvoke = this.a.invoke(getContextProviderFactory());
                        this.c = iBridgeMethodInvoke;
                        MapsKt__MapsJVMKt.mapOf(TuplesKt.to(name, iBridgeMethodInvoke));
                    }
                }
                IBridgeMethod iBridgeMethod = this.c;
                if (iBridgeMethod != null) {
                    iBridgeMethod.handle(params, callback);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(contextProviderFactory);
                Intrinsics.checkNotNullParameter(str29, "bridgeName");
                Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
                Intrinsics.checkNotNullParameter(aFLambdaS384S0000000_265, "bridgeDesc");
                this.a = aFLambdaS384S0000000_265;
                this.b = str29;
            }
        }, new AbstractC1506330pC0(str30, contextProviderFactory, aFLambdaS389S0000000_3123) { // from class: X.0hs1
            public final Function1<ContextProviderFactory, IBridgeMethod> a;
            public final String b;
            public IBridgeMethod c;

            @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
            public final String getName() {
                return this.b;
            }

            @Override // com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod, com.bytedance.ies.bullet.service.base.IReleasable, com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod
            public final void release() {
                String simpleName;
                super.release();
                IBridgeMethod iBridgeMethod = this.c;
                if (iBridgeMethod != null) {
                    iBridgeMethod.release();
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("release ");
                sb.append(this.b);
                sb.append(" with real bridge ");
                IBridgeMethod iBridgeMethod2 = this.c;
                if (iBridgeMethod2 != null) {
                    simpleName = iBridgeMethod2.getClass().getSimpleName();
                } else {
                    simpleName = null;
                }
                sb.append(simpleName);
                StringBuilderCache.release(sb);
            }

            @Override // X.AbstractC1506330pC0
            public final void handle(JSONObject params, InterfaceC537170KvI iReturn) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(iReturn, "iReturn");
                super.handle(params, iReturn);
            }

            @Override // X.AbstractC1506330pC0, com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod
            public final void handle(JSONObject params, IBridgeMethod.ICallback callback) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                if (this.c == null) {
                    String name = this.b;
                    Intrinsics.checkNotNullParameter(name, "name");
                    Intrinsics.areEqual(this.b, name);
                    if (this.c != null) {
                        MapsKt__MapsKt.emptyMap();
                    } else {
                        IBridgeMethod iBridgeMethodInvoke = this.a.invoke(getContextProviderFactory());
                        this.c = iBridgeMethodInvoke;
                        MapsKt__MapsJVMKt.mapOf(TuplesKt.to(name, iBridgeMethodInvoke));
                    }
                }
                IBridgeMethod iBridgeMethod = this.c;
                if (iBridgeMethod != null) {
                    iBridgeMethod.handle(params, callback);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(contextProviderFactory);
                Intrinsics.checkNotNullParameter(str30, "bridgeName");
                Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
                Intrinsics.checkNotNullParameter(aFLambdaS389S0000000_3123, "bridgeDesc");
                this.a = aFLambdaS389S0000000_3123;
                this.b = str30;
            }
        }, new AbstractC1506330pC0(str31, contextProviderFactory, aFLambdaS389S0000000_3124) { // from class: X.0hs1
            public final Function1<ContextProviderFactory, IBridgeMethod> a;
            public final String b;
            public IBridgeMethod c;

            @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
            public final String getName() {
                return this.b;
            }

            @Override // com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod, com.bytedance.ies.bullet.service.base.IReleasable, com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod
            public final void release() {
                String simpleName;
                super.release();
                IBridgeMethod iBridgeMethod = this.c;
                if (iBridgeMethod != null) {
                    iBridgeMethod.release();
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("release ");
                sb.append(this.b);
                sb.append(" with real bridge ");
                IBridgeMethod iBridgeMethod2 = this.c;
                if (iBridgeMethod2 != null) {
                    simpleName = iBridgeMethod2.getClass().getSimpleName();
                } else {
                    simpleName = null;
                }
                sb.append(simpleName);
                StringBuilderCache.release(sb);
            }

            @Override // X.AbstractC1506330pC0
            public final void handle(JSONObject params, InterfaceC537170KvI iReturn) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(iReturn, "iReturn");
                super.handle(params, iReturn);
            }

            @Override // X.AbstractC1506330pC0, com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod
            public final void handle(JSONObject params, IBridgeMethod.ICallback callback) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                if (this.c == null) {
                    String name = this.b;
                    Intrinsics.checkNotNullParameter(name, "name");
                    Intrinsics.areEqual(this.b, name);
                    if (this.c != null) {
                        MapsKt__MapsKt.emptyMap();
                    } else {
                        IBridgeMethod iBridgeMethodInvoke = this.a.invoke(getContextProviderFactory());
                        this.c = iBridgeMethodInvoke;
                        MapsKt__MapsJVMKt.mapOf(TuplesKt.to(name, iBridgeMethodInvoke));
                    }
                }
                IBridgeMethod iBridgeMethod = this.c;
                if (iBridgeMethod != null) {
                    iBridgeMethod.handle(params, callback);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(contextProviderFactory);
                Intrinsics.checkNotNullParameter(str31, "bridgeName");
                Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
                Intrinsics.checkNotNullParameter(aFLambdaS389S0000000_3124, "bridgeDesc");
                this.a = aFLambdaS389S0000000_3124;
                this.b = str31;
            }
        }, new AbstractC1506330pC0(str32, contextProviderFactory, aFLambdaS365S0000000_123) { // from class: X.0hs1
            public final Function1<ContextProviderFactory, IBridgeMethod> a;
            public final String b;
            public IBridgeMethod c;

            @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
            public final String getName() {
                return this.b;
            }

            @Override // com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod, com.bytedance.ies.bullet.service.base.IReleasable, com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod
            public final void release() {
                String simpleName;
                super.release();
                IBridgeMethod iBridgeMethod = this.c;
                if (iBridgeMethod != null) {
                    iBridgeMethod.release();
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("release ");
                sb.append(this.b);
                sb.append(" with real bridge ");
                IBridgeMethod iBridgeMethod2 = this.c;
                if (iBridgeMethod2 != null) {
                    simpleName = iBridgeMethod2.getClass().getSimpleName();
                } else {
                    simpleName = null;
                }
                sb.append(simpleName);
                StringBuilderCache.release(sb);
            }

            @Override // X.AbstractC1506330pC0
            public final void handle(JSONObject params, InterfaceC537170KvI iReturn) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(iReturn, "iReturn");
                super.handle(params, iReturn);
            }

            @Override // X.AbstractC1506330pC0, com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod
            public final void handle(JSONObject params, IBridgeMethod.ICallback callback) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                if (this.c == null) {
                    String name = this.b;
                    Intrinsics.checkNotNullParameter(name, "name");
                    Intrinsics.areEqual(this.b, name);
                    if (this.c != null) {
                        MapsKt__MapsKt.emptyMap();
                    } else {
                        IBridgeMethod iBridgeMethodInvoke = this.a.invoke(getContextProviderFactory());
                        this.c = iBridgeMethodInvoke;
                        MapsKt__MapsJVMKt.mapOf(TuplesKt.to(name, iBridgeMethodInvoke));
                    }
                }
                IBridgeMethod iBridgeMethod = this.c;
                if (iBridgeMethod != null) {
                    iBridgeMethod.handle(params, callback);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(contextProviderFactory);
                Intrinsics.checkNotNullParameter(str32, "bridgeName");
                Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
                Intrinsics.checkNotNullParameter(aFLambdaS365S0000000_123, "bridgeDesc");
                this.a = aFLambdaS365S0000000_123;
                this.b = str32;
            }
        }, new AbstractC1506330pC0(str33, contextProviderFactory, aFLambdaS389S0000000_3125) { // from class: X.0hs1
            public final Function1<ContextProviderFactory, IBridgeMethod> a;
            public final String b;
            public IBridgeMethod c;

            @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
            public final String getName() {
                return this.b;
            }

            @Override // com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod, com.bytedance.ies.bullet.service.base.IReleasable, com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod
            public final void release() {
                String simpleName;
                super.release();
                IBridgeMethod iBridgeMethod = this.c;
                if (iBridgeMethod != null) {
                    iBridgeMethod.release();
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("release ");
                sb.append(this.b);
                sb.append(" with real bridge ");
                IBridgeMethod iBridgeMethod2 = this.c;
                if (iBridgeMethod2 != null) {
                    simpleName = iBridgeMethod2.getClass().getSimpleName();
                } else {
                    simpleName = null;
                }
                sb.append(simpleName);
                StringBuilderCache.release(sb);
            }

            @Override // X.AbstractC1506330pC0
            public final void handle(JSONObject params, InterfaceC537170KvI iReturn) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(iReturn, "iReturn");
                super.handle(params, iReturn);
            }

            @Override // X.AbstractC1506330pC0, com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod
            public final void handle(JSONObject params, IBridgeMethod.ICallback callback) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                if (this.c == null) {
                    String name = this.b;
                    Intrinsics.checkNotNullParameter(name, "name");
                    Intrinsics.areEqual(this.b, name);
                    if (this.c != null) {
                        MapsKt__MapsKt.emptyMap();
                    } else {
                        IBridgeMethod iBridgeMethodInvoke = this.a.invoke(getContextProviderFactory());
                        this.c = iBridgeMethodInvoke;
                        MapsKt__MapsJVMKt.mapOf(TuplesKt.to(name, iBridgeMethodInvoke));
                    }
                }
                IBridgeMethod iBridgeMethod = this.c;
                if (iBridgeMethod != null) {
                    iBridgeMethod.handle(params, callback);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(contextProviderFactory);
                Intrinsics.checkNotNullParameter(str33, "bridgeName");
                Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
                Intrinsics.checkNotNullParameter(aFLambdaS389S0000000_3125, "bridgeDesc");
                this.a = aFLambdaS389S0000000_3125;
                this.b = str33;
            }
        }, new AbstractC1506330pC0(str34, contextProviderFactory, aFLambdaS389S0000000_3126) { // from class: X.0hs1
            public final Function1<ContextProviderFactory, IBridgeMethod> a;
            public final String b;
            public IBridgeMethod c;

            @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
            public final String getName() {
                return this.b;
            }

            @Override // com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod, com.bytedance.ies.bullet.service.base.IReleasable, com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod
            public final void release() {
                String simpleName;
                super.release();
                IBridgeMethod iBridgeMethod = this.c;
                if (iBridgeMethod != null) {
                    iBridgeMethod.release();
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("release ");
                sb.append(this.b);
                sb.append(" with real bridge ");
                IBridgeMethod iBridgeMethod2 = this.c;
                if (iBridgeMethod2 != null) {
                    simpleName = iBridgeMethod2.getClass().getSimpleName();
                } else {
                    simpleName = null;
                }
                sb.append(simpleName);
                StringBuilderCache.release(sb);
            }

            @Override // X.AbstractC1506330pC0
            public final void handle(JSONObject params, InterfaceC537170KvI iReturn) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(iReturn, "iReturn");
                super.handle(params, iReturn);
            }

            @Override // X.AbstractC1506330pC0, com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod
            public final void handle(JSONObject params, IBridgeMethod.ICallback callback) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                if (this.c == null) {
                    String name = this.b;
                    Intrinsics.checkNotNullParameter(name, "name");
                    Intrinsics.areEqual(this.b, name);
                    if (this.c != null) {
                        MapsKt__MapsKt.emptyMap();
                    } else {
                        IBridgeMethod iBridgeMethodInvoke = this.a.invoke(getContextProviderFactory());
                        this.c = iBridgeMethodInvoke;
                        MapsKt__MapsJVMKt.mapOf(TuplesKt.to(name, iBridgeMethodInvoke));
                    }
                }
                IBridgeMethod iBridgeMethod = this.c;
                if (iBridgeMethod != null) {
                    iBridgeMethod.handle(params, callback);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(contextProviderFactory);
                Intrinsics.checkNotNullParameter(str34, "bridgeName");
                Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
                Intrinsics.checkNotNullParameter(aFLambdaS389S0000000_3126, "bridgeDesc");
                this.a = aFLambdaS389S0000000_3126;
                this.b = str34;
            }
        }, new AbstractC1506330pC0(str35, contextProviderFactory, aFLambdaS389S0000000_3127) { // from class: X.0hs1
            public final Function1<ContextProviderFactory, IBridgeMethod> a;
            public final String b;
            public IBridgeMethod c;

            @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
            public final String getName() {
                return this.b;
            }

            @Override // com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod, com.bytedance.ies.bullet.service.base.IReleasable, com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod
            public final void release() {
                String simpleName;
                super.release();
                IBridgeMethod iBridgeMethod = this.c;
                if (iBridgeMethod != null) {
                    iBridgeMethod.release();
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("release ");
                sb.append(this.b);
                sb.append(" with real bridge ");
                IBridgeMethod iBridgeMethod2 = this.c;
                if (iBridgeMethod2 != null) {
                    simpleName = iBridgeMethod2.getClass().getSimpleName();
                } else {
                    simpleName = null;
                }
                sb.append(simpleName);
                StringBuilderCache.release(sb);
            }

            @Override // X.AbstractC1506330pC0
            public final void handle(JSONObject params, InterfaceC537170KvI iReturn) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(iReturn, "iReturn");
                super.handle(params, iReturn);
            }

            @Override // X.AbstractC1506330pC0, com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod
            public final void handle(JSONObject params, IBridgeMethod.ICallback callback) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                if (this.c == null) {
                    String name = this.b;
                    Intrinsics.checkNotNullParameter(name, "name");
                    Intrinsics.areEqual(this.b, name);
                    if (this.c != null) {
                        MapsKt__MapsKt.emptyMap();
                    } else {
                        IBridgeMethod iBridgeMethodInvoke = this.a.invoke(getContextProviderFactory());
                        this.c = iBridgeMethodInvoke;
                        MapsKt__MapsJVMKt.mapOf(TuplesKt.to(name, iBridgeMethodInvoke));
                    }
                }
                IBridgeMethod iBridgeMethod = this.c;
                if (iBridgeMethod != null) {
                    iBridgeMethod.handle(params, callback);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(contextProviderFactory);
                Intrinsics.checkNotNullParameter(str35, "bridgeName");
                Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
                Intrinsics.checkNotNullParameter(aFLambdaS389S0000000_3127, "bridgeDesc");
                this.a = aFLambdaS389S0000000_3127;
                this.b = str35;
            }
        }, new AbstractC1506330pC0(str36, contextProviderFactory, aFLambdaS365S0000000_124) { // from class: X.0hs1
            public final Function1<ContextProviderFactory, IBridgeMethod> a;
            public final String b;
            public IBridgeMethod c;

            @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
            public final String getName() {
                return this.b;
            }

            @Override // com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod, com.bytedance.ies.bullet.service.base.IReleasable, com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod
            public final void release() {
                String simpleName;
                super.release();
                IBridgeMethod iBridgeMethod = this.c;
                if (iBridgeMethod != null) {
                    iBridgeMethod.release();
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("release ");
                sb.append(this.b);
                sb.append(" with real bridge ");
                IBridgeMethod iBridgeMethod2 = this.c;
                if (iBridgeMethod2 != null) {
                    simpleName = iBridgeMethod2.getClass().getSimpleName();
                } else {
                    simpleName = null;
                }
                sb.append(simpleName);
                StringBuilderCache.release(sb);
            }

            @Override // X.AbstractC1506330pC0
            public final void handle(JSONObject params, InterfaceC537170KvI iReturn) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(iReturn, "iReturn");
                super.handle(params, iReturn);
            }

            @Override // X.AbstractC1506330pC0, com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod
            public final void handle(JSONObject params, IBridgeMethod.ICallback callback) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                if (this.c == null) {
                    String name = this.b;
                    Intrinsics.checkNotNullParameter(name, "name");
                    Intrinsics.areEqual(this.b, name);
                    if (this.c != null) {
                        MapsKt__MapsKt.emptyMap();
                    } else {
                        IBridgeMethod iBridgeMethodInvoke = this.a.invoke(getContextProviderFactory());
                        this.c = iBridgeMethodInvoke;
                        MapsKt__MapsJVMKt.mapOf(TuplesKt.to(name, iBridgeMethodInvoke));
                    }
                }
                IBridgeMethod iBridgeMethod = this.c;
                if (iBridgeMethod != null) {
                    iBridgeMethod.handle(params, callback);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(contextProviderFactory);
                Intrinsics.checkNotNullParameter(str36, "bridgeName");
                Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
                Intrinsics.checkNotNullParameter(aFLambdaS365S0000000_124, "bridgeDesc");
                this.a = aFLambdaS365S0000000_124;
                this.b = str36;
            }
        }, new AbstractC1506330pC0(str37, contextProviderFactory, aFLambdaS365S0000000_125) { // from class: X.0hs1
            public final Function1<ContextProviderFactory, IBridgeMethod> a;
            public final String b;
            public IBridgeMethod c;

            @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
            public final String getName() {
                return this.b;
            }

            @Override // com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod, com.bytedance.ies.bullet.service.base.IReleasable, com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod
            public final void release() {
                String simpleName;
                super.release();
                IBridgeMethod iBridgeMethod = this.c;
                if (iBridgeMethod != null) {
                    iBridgeMethod.release();
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("release ");
                sb.append(this.b);
                sb.append(" with real bridge ");
                IBridgeMethod iBridgeMethod2 = this.c;
                if (iBridgeMethod2 != null) {
                    simpleName = iBridgeMethod2.getClass().getSimpleName();
                } else {
                    simpleName = null;
                }
                sb.append(simpleName);
                StringBuilderCache.release(sb);
            }

            @Override // X.AbstractC1506330pC0
            public final void handle(JSONObject params, InterfaceC537170KvI iReturn) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(iReturn, "iReturn");
                super.handle(params, iReturn);
            }

            @Override // X.AbstractC1506330pC0, com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod
            public final void handle(JSONObject params, IBridgeMethod.ICallback callback) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                if (this.c == null) {
                    String name = this.b;
                    Intrinsics.checkNotNullParameter(name, "name");
                    Intrinsics.areEqual(this.b, name);
                    if (this.c != null) {
                        MapsKt__MapsKt.emptyMap();
                    } else {
                        IBridgeMethod iBridgeMethodInvoke = this.a.invoke(getContextProviderFactory());
                        this.c = iBridgeMethodInvoke;
                        MapsKt__MapsJVMKt.mapOf(TuplesKt.to(name, iBridgeMethodInvoke));
                    }
                }
                IBridgeMethod iBridgeMethod = this.c;
                if (iBridgeMethod != null) {
                    iBridgeMethod.handle(params, callback);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(contextProviderFactory);
                Intrinsics.checkNotNullParameter(str37, "bridgeName");
                Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
                Intrinsics.checkNotNullParameter(aFLambdaS365S0000000_125, "bridgeDesc");
                this.a = aFLambdaS365S0000000_125;
                this.b = str37;
            }
        }, new AbstractC1506330pC0(str38, contextProviderFactory, aFLambdaS384S0000000_266) { // from class: X.0hs1
            public final Function1<ContextProviderFactory, IBridgeMethod> a;
            public final String b;
            public IBridgeMethod c;

            @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
            public final String getName() {
                return this.b;
            }

            @Override // com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod, com.bytedance.ies.bullet.service.base.IReleasable, com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod
            public final void release() {
                String simpleName;
                super.release();
                IBridgeMethod iBridgeMethod = this.c;
                if (iBridgeMethod != null) {
                    iBridgeMethod.release();
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("release ");
                sb.append(this.b);
                sb.append(" with real bridge ");
                IBridgeMethod iBridgeMethod2 = this.c;
                if (iBridgeMethod2 != null) {
                    simpleName = iBridgeMethod2.getClass().getSimpleName();
                } else {
                    simpleName = null;
                }
                sb.append(simpleName);
                StringBuilderCache.release(sb);
            }

            @Override // X.AbstractC1506330pC0
            public final void handle(JSONObject params, InterfaceC537170KvI iReturn) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(iReturn, "iReturn");
                super.handle(params, iReturn);
            }

            @Override // X.AbstractC1506330pC0, com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod
            public final void handle(JSONObject params, IBridgeMethod.ICallback callback) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                if (this.c == null) {
                    String name = this.b;
                    Intrinsics.checkNotNullParameter(name, "name");
                    Intrinsics.areEqual(this.b, name);
                    if (this.c != null) {
                        MapsKt__MapsKt.emptyMap();
                    } else {
                        IBridgeMethod iBridgeMethodInvoke = this.a.invoke(getContextProviderFactory());
                        this.c = iBridgeMethodInvoke;
                        MapsKt__MapsJVMKt.mapOf(TuplesKt.to(name, iBridgeMethodInvoke));
                    }
                }
                IBridgeMethod iBridgeMethod = this.c;
                if (iBridgeMethod != null) {
                    iBridgeMethod.handle(params, callback);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(contextProviderFactory);
                Intrinsics.checkNotNullParameter(str38, "bridgeName");
                Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
                Intrinsics.checkNotNullParameter(aFLambdaS384S0000000_266, "bridgeDesc");
                this.a = aFLambdaS384S0000000_266;
                this.b = str38;
            }
        }, new AbstractC1506330pC0(str39, contextProviderFactory, aFLambdaS389S0000000_3128) { // from class: X.0hs1
            public final Function1<ContextProviderFactory, IBridgeMethod> a;
            public final String b;
            public IBridgeMethod c;

            @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
            public final String getName() {
                return this.b;
            }

            @Override // com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod, com.bytedance.ies.bullet.service.base.IReleasable, com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod
            public final void release() {
                String simpleName;
                super.release();
                IBridgeMethod iBridgeMethod = this.c;
                if (iBridgeMethod != null) {
                    iBridgeMethod.release();
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("release ");
                sb.append(this.b);
                sb.append(" with real bridge ");
                IBridgeMethod iBridgeMethod2 = this.c;
                if (iBridgeMethod2 != null) {
                    simpleName = iBridgeMethod2.getClass().getSimpleName();
                } else {
                    simpleName = null;
                }
                sb.append(simpleName);
                StringBuilderCache.release(sb);
            }

            @Override // X.AbstractC1506330pC0
            public final void handle(JSONObject params, InterfaceC537170KvI iReturn) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(iReturn, "iReturn");
                super.handle(params, iReturn);
            }

            @Override // X.AbstractC1506330pC0, com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod
            public final void handle(JSONObject params, IBridgeMethod.ICallback callback) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                if (this.c == null) {
                    String name = this.b;
                    Intrinsics.checkNotNullParameter(name, "name");
                    Intrinsics.areEqual(this.b, name);
                    if (this.c != null) {
                        MapsKt__MapsKt.emptyMap();
                    } else {
                        IBridgeMethod iBridgeMethodInvoke = this.a.invoke(getContextProviderFactory());
                        this.c = iBridgeMethodInvoke;
                        MapsKt__MapsJVMKt.mapOf(TuplesKt.to(name, iBridgeMethodInvoke));
                    }
                }
                IBridgeMethod iBridgeMethod = this.c;
                if (iBridgeMethod != null) {
                    iBridgeMethod.handle(params, callback);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(contextProviderFactory);
                Intrinsics.checkNotNullParameter(str39, "bridgeName");
                Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
                Intrinsics.checkNotNullParameter(aFLambdaS389S0000000_3128, "bridgeDesc");
                this.a = aFLambdaS389S0000000_3128;
                this.b = str39;
            }
        }, new AbstractC1506330pC0(str40, contextProviderFactory, aFLambdaS389S0000000_3129) { // from class: X.0hs1
            public final Function1<ContextProviderFactory, IBridgeMethod> a;
            public final String b;
            public IBridgeMethod c;

            @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
            public final String getName() {
                return this.b;
            }

            @Override // com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod, com.bytedance.ies.bullet.service.base.IReleasable, com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod
            public final void release() {
                String simpleName;
                super.release();
                IBridgeMethod iBridgeMethod = this.c;
                if (iBridgeMethod != null) {
                    iBridgeMethod.release();
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("release ");
                sb.append(this.b);
                sb.append(" with real bridge ");
                IBridgeMethod iBridgeMethod2 = this.c;
                if (iBridgeMethod2 != null) {
                    simpleName = iBridgeMethod2.getClass().getSimpleName();
                } else {
                    simpleName = null;
                }
                sb.append(simpleName);
                StringBuilderCache.release(sb);
            }

            @Override // X.AbstractC1506330pC0
            public final void handle(JSONObject params, InterfaceC537170KvI iReturn) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(iReturn, "iReturn");
                super.handle(params, iReturn);
            }

            @Override // X.AbstractC1506330pC0, com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod
            public final void handle(JSONObject params, IBridgeMethod.ICallback callback) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                if (this.c == null) {
                    String name = this.b;
                    Intrinsics.checkNotNullParameter(name, "name");
                    Intrinsics.areEqual(this.b, name);
                    if (this.c != null) {
                        MapsKt__MapsKt.emptyMap();
                    } else {
                        IBridgeMethod iBridgeMethodInvoke = this.a.invoke(getContextProviderFactory());
                        this.c = iBridgeMethodInvoke;
                        MapsKt__MapsJVMKt.mapOf(TuplesKt.to(name, iBridgeMethodInvoke));
                    }
                }
                IBridgeMethod iBridgeMethod = this.c;
                if (iBridgeMethod != null) {
                    iBridgeMethod.handle(params, callback);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(contextProviderFactory);
                Intrinsics.checkNotNullParameter(str40, "bridgeName");
                Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
                Intrinsics.checkNotNullParameter(aFLambdaS389S0000000_3129, "bridgeDesc");
                this.a = aFLambdaS389S0000000_3129;
                this.b = str40;
            }
        }, new AbstractC1506330pC0(str41, contextProviderFactory, aFLambdaS365S0000000_126) { // from class: X.0hs1
            public final Function1<ContextProviderFactory, IBridgeMethod> a;
            public final String b;
            public IBridgeMethod c;

            @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
            public final String getName() {
                return this.b;
            }

            @Override // com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod, com.bytedance.ies.bullet.service.base.IReleasable, com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod
            public final void release() {
                String simpleName;
                super.release();
                IBridgeMethod iBridgeMethod = this.c;
                if (iBridgeMethod != null) {
                    iBridgeMethod.release();
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("release ");
                sb.append(this.b);
                sb.append(" with real bridge ");
                IBridgeMethod iBridgeMethod2 = this.c;
                if (iBridgeMethod2 != null) {
                    simpleName = iBridgeMethod2.getClass().getSimpleName();
                } else {
                    simpleName = null;
                }
                sb.append(simpleName);
                StringBuilderCache.release(sb);
            }

            @Override // X.AbstractC1506330pC0
            public final void handle(JSONObject params, InterfaceC537170KvI iReturn) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(iReturn, "iReturn");
                super.handle(params, iReturn);
            }

            @Override // X.AbstractC1506330pC0, com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod
            public final void handle(JSONObject params, IBridgeMethod.ICallback callback) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                if (this.c == null) {
                    String name = this.b;
                    Intrinsics.checkNotNullParameter(name, "name");
                    Intrinsics.areEqual(this.b, name);
                    if (this.c != null) {
                        MapsKt__MapsKt.emptyMap();
                    } else {
                        IBridgeMethod iBridgeMethodInvoke = this.a.invoke(getContextProviderFactory());
                        this.c = iBridgeMethodInvoke;
                        MapsKt__MapsJVMKt.mapOf(TuplesKt.to(name, iBridgeMethodInvoke));
                    }
                }
                IBridgeMethod iBridgeMethod = this.c;
                if (iBridgeMethod != null) {
                    iBridgeMethod.handle(params, callback);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(contextProviderFactory);
                Intrinsics.checkNotNullParameter(str41, "bridgeName");
                Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
                Intrinsics.checkNotNullParameter(aFLambdaS365S0000000_126, "bridgeDesc");
                this.a = aFLambdaS365S0000000_126;
                this.b = str41;
            }
        }, new AbstractC1506330pC0(str42, contextProviderFactory, aFLambdaS383S0000000_25) { // from class: X.0hs1
            public final Function1<ContextProviderFactory, IBridgeMethod> a;
            public final String b;
            public IBridgeMethod c;

            @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
            public final String getName() {
                return this.b;
            }

            @Override // com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod, com.bytedance.ies.bullet.service.base.IReleasable, com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod
            public final void release() {
                String simpleName;
                super.release();
                IBridgeMethod iBridgeMethod = this.c;
                if (iBridgeMethod != null) {
                    iBridgeMethod.release();
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("release ");
                sb.append(this.b);
                sb.append(" with real bridge ");
                IBridgeMethod iBridgeMethod2 = this.c;
                if (iBridgeMethod2 != null) {
                    simpleName = iBridgeMethod2.getClass().getSimpleName();
                } else {
                    simpleName = null;
                }
                sb.append(simpleName);
                StringBuilderCache.release(sb);
            }

            @Override // X.AbstractC1506330pC0
            public final void handle(JSONObject params, InterfaceC537170KvI iReturn) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(iReturn, "iReturn");
                super.handle(params, iReturn);
            }

            @Override // X.AbstractC1506330pC0, com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod
            public final void handle(JSONObject params, IBridgeMethod.ICallback callback) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                if (this.c == null) {
                    String name = this.b;
                    Intrinsics.checkNotNullParameter(name, "name");
                    Intrinsics.areEqual(this.b, name);
                    if (this.c != null) {
                        MapsKt__MapsKt.emptyMap();
                    } else {
                        IBridgeMethod iBridgeMethodInvoke = this.a.invoke(getContextProviderFactory());
                        this.c = iBridgeMethodInvoke;
                        MapsKt__MapsJVMKt.mapOf(TuplesKt.to(name, iBridgeMethodInvoke));
                    }
                }
                IBridgeMethod iBridgeMethod = this.c;
                if (iBridgeMethod != null) {
                    iBridgeMethod.handle(params, callback);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(contextProviderFactory);
                Intrinsics.checkNotNullParameter(str42, "bridgeName");
                Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
                Intrinsics.checkNotNullParameter(aFLambdaS383S0000000_25, "bridgeDesc");
                this.a = aFLambdaS383S0000000_25;
                this.b = str42;
            }
        }, new AbstractC1506330pC0(str43, contextProviderFactory, aFLambdaS389S0000000_3130) { // from class: X.0hs1
            public final Function1<ContextProviderFactory, IBridgeMethod> a;
            public final String b;
            public IBridgeMethod c;

            @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
            public final String getName() {
                return this.b;
            }

            @Override // com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod, com.bytedance.ies.bullet.service.base.IReleasable, com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod
            public final void release() {
                String simpleName;
                super.release();
                IBridgeMethod iBridgeMethod = this.c;
                if (iBridgeMethod != null) {
                    iBridgeMethod.release();
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("release ");
                sb.append(this.b);
                sb.append(" with real bridge ");
                IBridgeMethod iBridgeMethod2 = this.c;
                if (iBridgeMethod2 != null) {
                    simpleName = iBridgeMethod2.getClass().getSimpleName();
                } else {
                    simpleName = null;
                }
                sb.append(simpleName);
                StringBuilderCache.release(sb);
            }

            @Override // X.AbstractC1506330pC0
            public final void handle(JSONObject params, InterfaceC537170KvI iReturn) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(iReturn, "iReturn");
                super.handle(params, iReturn);
            }

            @Override // X.AbstractC1506330pC0, com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod
            public final void handle(JSONObject params, IBridgeMethod.ICallback callback) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                if (this.c == null) {
                    String name = this.b;
                    Intrinsics.checkNotNullParameter(name, "name");
                    Intrinsics.areEqual(this.b, name);
                    if (this.c != null) {
                        MapsKt__MapsKt.emptyMap();
                    } else {
                        IBridgeMethod iBridgeMethodInvoke = this.a.invoke(getContextProviderFactory());
                        this.c = iBridgeMethodInvoke;
                        MapsKt__MapsJVMKt.mapOf(TuplesKt.to(name, iBridgeMethodInvoke));
                    }
                }
                IBridgeMethod iBridgeMethod = this.c;
                if (iBridgeMethod != null) {
                    iBridgeMethod.handle(params, callback);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(contextProviderFactory);
                Intrinsics.checkNotNullParameter(str43, "bridgeName");
                Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
                Intrinsics.checkNotNullParameter(aFLambdaS389S0000000_3130, "bridgeDesc");
                this.a = aFLambdaS389S0000000_3130;
                this.b = str43;
            }
        }, new AbstractC1506330pC0(str44, contextProviderFactory, aFLambdaS383S0000000_252) { // from class: X.0hs1
            public final Function1<ContextProviderFactory, IBridgeMethod> a;
            public final String b;
            public IBridgeMethod c;

            @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
            public final String getName() {
                return this.b;
            }

            @Override // com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod, com.bytedance.ies.bullet.service.base.IReleasable, com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod
            public final void release() {
                String simpleName;
                super.release();
                IBridgeMethod iBridgeMethod = this.c;
                if (iBridgeMethod != null) {
                    iBridgeMethod.release();
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("release ");
                sb.append(this.b);
                sb.append(" with real bridge ");
                IBridgeMethod iBridgeMethod2 = this.c;
                if (iBridgeMethod2 != null) {
                    simpleName = iBridgeMethod2.getClass().getSimpleName();
                } else {
                    simpleName = null;
                }
                sb.append(simpleName);
                StringBuilderCache.release(sb);
            }

            @Override // X.AbstractC1506330pC0
            public final void handle(JSONObject params, InterfaceC537170KvI iReturn) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(iReturn, "iReturn");
                super.handle(params, iReturn);
            }

            @Override // X.AbstractC1506330pC0, com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod
            public final void handle(JSONObject params, IBridgeMethod.ICallback callback) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                if (this.c == null) {
                    String name = this.b;
                    Intrinsics.checkNotNullParameter(name, "name");
                    Intrinsics.areEqual(this.b, name);
                    if (this.c != null) {
                        MapsKt__MapsKt.emptyMap();
                    } else {
                        IBridgeMethod iBridgeMethodInvoke = this.a.invoke(getContextProviderFactory());
                        this.c = iBridgeMethodInvoke;
                        MapsKt__MapsJVMKt.mapOf(TuplesKt.to(name, iBridgeMethodInvoke));
                    }
                }
                IBridgeMethod iBridgeMethod = this.c;
                if (iBridgeMethod != null) {
                    iBridgeMethod.handle(params, callback);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(contextProviderFactory);
                Intrinsics.checkNotNullParameter(str44, "bridgeName");
                Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
                Intrinsics.checkNotNullParameter(aFLambdaS383S0000000_252, "bridgeDesc");
                this.a = aFLambdaS383S0000000_252;
                this.b = str44;
            }
        });
        FlavorConfig flavorConfig = FlavorConfig.INSTANCE;
        flavorConfig.ensureFlavorSet();
        if (flavorConfig.getFlavor() == 1) {
            Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IRealNameService.class, false);
            if (serviceFromMap != null) {
                iRealNameServiceLIZ = (IRealNameService) serviceFromMap;
            } else {
                iRealNameServiceLIZ = RealNameDummyServiceImpl.LIZ();
            }
            Map<String, BridgeMethod> bridges = iRealNameServiceLIZ.getBridges(contextProviderFactory);
            if (bridges != null) {
                for (Map.Entry<String, BridgeMethod> entry : bridges.entrySet()) {
                    final String key = entry.getKey();
                    final ALambdaS910S0100000_26 aLambdaS910S0100000_26 = new ALambdaS910S0100000_26(entry, (Map.Entry<String, ? extends BridgeMethod>) 15);
                    listMutableListOf.add(new AbstractC1506330pC0(key, contextProviderFactory, aLambdaS910S0100000_26) { // from class: X.0hs1
                        public final Function1<ContextProviderFactory, IBridgeMethod> a;
                        public final String b;
                        public IBridgeMethod c;

                        @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
                        public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                            super.onStateChanged(lifecycleOwner, event);
                        }

                        @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
                        public final String getName() {
                            return this.b;
                        }

                        @Override // com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod, com.bytedance.ies.bullet.service.base.IReleasable, com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod
                        public final void release() {
                            String simpleName;
                            super.release();
                            IBridgeMethod iBridgeMethod = this.c;
                            if (iBridgeMethod != null) {
                                iBridgeMethod.release();
                            }
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("release ");
                            sb.append(this.b);
                            sb.append(" with real bridge ");
                            IBridgeMethod iBridgeMethod2 = this.c;
                            if (iBridgeMethod2 != null) {
                                simpleName = iBridgeMethod2.getClass().getSimpleName();
                            } else {
                                simpleName = null;
                            }
                            sb.append(simpleName);
                            StringBuilderCache.release(sb);
                        }

                        @Override // X.AbstractC1506330pC0
                        public final void handle(JSONObject params, InterfaceC537170KvI iReturn) {
                            Intrinsics.checkNotNullParameter(params, "params");
                            Intrinsics.checkNotNullParameter(iReturn, "iReturn");
                            super.handle(params, iReturn);
                        }

                        @Override // X.AbstractC1506330pC0, com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod
                        public final void handle(JSONObject params, IBridgeMethod.ICallback callback) {
                            Intrinsics.checkNotNullParameter(params, "params");
                            Intrinsics.checkNotNullParameter(callback, "callback");
                            if (this.c == null) {
                                String name = this.b;
                                Intrinsics.checkNotNullParameter(name, "name");
                                Intrinsics.areEqual(this.b, name);
                                if (this.c != null) {
                                    MapsKt__MapsKt.emptyMap();
                                } else {
                                    IBridgeMethod iBridgeMethodInvoke = this.a.invoke(getContextProviderFactory());
                                    this.c = iBridgeMethodInvoke;
                                    MapsKt__MapsJVMKt.mapOf(TuplesKt.to(name, iBridgeMethodInvoke));
                                }
                            }
                            IBridgeMethod iBridgeMethod = this.c;
                            if (iBridgeMethod != null) {
                                iBridgeMethod.handle(params, callback);
                            }
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(contextProviderFactory);
                            Intrinsics.checkNotNullParameter(key, "bridgeName");
                            Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
                            Intrinsics.checkNotNullParameter(aLambdaS910S0100000_26, "bridgeDesc");
                            this.a = aLambdaS910S0100000_26;
                            this.b = key;
                        }
                    });
                }
            }
        }
        ServiceManager.get();
        Set<BridgeMethodFactory> setCom_ss_android_ugc_aweme_bullet_BridgeMethodFactory = MonsterSingleTon.com_ss_android_ugc_aweme_bullet_BridgeMethodFactory(false);
        Intrinsics.checkNotNullExpressionValue(setCom_ss_android_ugc_aweme_bullet_BridgeMethodFactory, "getServices(...)");
        for (BridgeMethodFactory bridgeMethodFactory : setCom_ss_android_ugc_aweme_bullet_BridgeMethodFactory) {
            final String name = bridgeMethodFactory.getName();
            final ALambdaS915S0100000_31 aLambdaS915S0100000_31 = new ALambdaS915S0100000_31(bridgeMethodFactory, 132);
            listMutableListOf.add(new AbstractC1506330pC0(name, contextProviderFactory, aLambdaS915S0100000_31) { // from class: X.0hs1
                public final Function1<ContextProviderFactory, IBridgeMethod> a;
                public final String b;
                public IBridgeMethod c;

                @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
                public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                    super.onStateChanged(lifecycleOwner, event);
                }

                @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
                public final String getName() {
                    return this.b;
                }

                @Override // com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod, com.bytedance.ies.bullet.service.base.IReleasable, com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod
                public final void release() {
                    String simpleName;
                    super.release();
                    IBridgeMethod iBridgeMethod = this.c;
                    if (iBridgeMethod != null) {
                        iBridgeMethod.release();
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("release ");
                    sb.append(this.b);
                    sb.append(" with real bridge ");
                    IBridgeMethod iBridgeMethod2 = this.c;
                    if (iBridgeMethod2 != null) {
                        simpleName = iBridgeMethod2.getClass().getSimpleName();
                    } else {
                        simpleName = null;
                    }
                    sb.append(simpleName);
                    StringBuilderCache.release(sb);
                }

                @Override // X.AbstractC1506330pC0
                public final void handle(JSONObject params, InterfaceC537170KvI iReturn) {
                    Intrinsics.checkNotNullParameter(params, "params");
                    Intrinsics.checkNotNullParameter(iReturn, "iReturn");
                    super.handle(params, iReturn);
                }

                @Override // X.AbstractC1506330pC0, com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod
                public final void handle(JSONObject params, IBridgeMethod.ICallback callback) {
                    Intrinsics.checkNotNullParameter(params, "params");
                    Intrinsics.checkNotNullParameter(callback, "callback");
                    if (this.c == null) {
                        String name2 = this.b;
                        Intrinsics.checkNotNullParameter(name2, "name");
                        Intrinsics.areEqual(this.b, name2);
                        if (this.c != null) {
                            MapsKt__MapsKt.emptyMap();
                        } else {
                            IBridgeMethod iBridgeMethodInvoke = this.a.invoke(getContextProviderFactory());
                            this.c = iBridgeMethodInvoke;
                            MapsKt__MapsJVMKt.mapOf(TuplesKt.to(name2, iBridgeMethodInvoke));
                        }
                    }
                    IBridgeMethod iBridgeMethod = this.c;
                    if (iBridgeMethod != null) {
                        iBridgeMethod.handle(params, callback);
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(contextProviderFactory);
                    Intrinsics.checkNotNullParameter(name, "bridgeName");
                    Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
                    Intrinsics.checkNotNullParameter(aLambdaS915S0100000_31, "bridgeDesc");
                    this.a = aLambdaS915S0100000_31;
                    this.b = name;
                }
            });
        }
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Unit.INSTANCE;
        }
        callScope.getCallResult();
        CallScope callScope2 = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope2.getHasMatched()) {
            callScope2.getCallResult().value = Unit.INSTANCE;
        }
        callScope2.getCallResult();
        return listMutableListOf;
    }

    public static List LIZ(ContextProviderFactory providerFactory) {
        List<IBridgeMethod> listEmptyList;
        IChooseMusicBulletService iChooseMusicBulletServiceLIZJ;
        IMusicBridgeService musicBridgeService;
        List<IBridgeMethod> listEmptyList2;
        List<IBridgeMethod> listLIZJ;
        Map<String, IJavaMethod> mapLIZ;
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(LIZIZ(providerFactory));
        arrayList.addAll(LJFF(providerFactory));
        arrayList.addAll(LIZLLL(providerFactory));
        arrayList.addAll(CollectionsKt__CollectionsKt.listOf((Object[]) new AbstractC1506330pC0[]{new C1213650hZw(providerFactory), new C540630L2c(providerFactory)}));
        arrayList.addAll(ISearchService.Companion.LIZ(ISearchService.LIZ).v(providerFactory));
        arrayList.addAll(LIZJ(providerFactory));
        ArrayList arrayList2 = new ArrayList();
        IESJsBridge iESJsBridge = (IESJsBridge) providerFactory.provideInstance(IESJsBridge.class);
        Object objProvideInstance = providerFactory.provideInstance(Context.class);
        if (iESJsBridge != null && objProvideInstance != null) {
            C815800Vsd c815800Vsd = new C815800Vsd(new WeakReference(objProvideInstance), iESJsBridge);
            IBridgeMethod.Access access = IBridgeMethod.Access.PROTECT;
            arrayList2.add(C1544540qBd.LIZ(providerFactory, access, c815800Vsd, "openAweme"));
            arrayList2.add(C1544540qBd.LIZ(providerFactory, access, new C1347370l3c(new WeakReference(objProvideInstance)), "openRecord"));
            arrayList2.add(C1544540qBd.LIZ(providerFactory, access, new C1551340qMb(), "hasLocalAdAccount"));
            C1346570l2K c1346570l2K = new C1346570l2K(iESJsBridge);
            c1346570l2K.attach(new WeakReference<>(objProvideInstance));
            arrayList2.add(C1544540qBd.LIZ(providerFactory, access, c1346570l2K, "startMission"));
            arrayList2.add(C1544540qBd.LIZ(providerFactory, access, new C1522750pcU(iESJsBridge), "getVideoCountdownInfo"));
            arrayList2.add(C1544540qBd.LIZ(providerFactory, access, new C1522760pcV(iESJsBridge), "startVideoCountdownTask"));
            arrayList2.add(C1544540qBd.LIZ(providerFactory, access, new C811500Vlh(), "communityDisciplineInvite"));
            arrayList2.add(C1544540qBd.LIZ(providerFactory, access, new C809060Vhl(new WeakReference(objProvideInstance), iESJsBridge), "copy"));
            C526780KeX c526780KeX = new C526780KeX(iESJsBridge);
            c526780KeX.attach(new WeakReference<>(objProvideInstance));
            arrayList2.add(C1544540qBd.LIZ(providerFactory, access, c526780KeX, "downloadMedia"));
            IJavaMethod novelMethod = NovelBridgeServiceImpl.createINovelBridgeServicebyMonsterPlugin(false).getNovelMethod(new WeakReference<>(providerFactory.provideInstance(Context.class)), iESJsBridge);
            if (novelMethod != null) {
                ArrayList<String> novelMethodList = NovelBridgeServiceImpl.createINovelBridgeServicebyMonsterPlugin(false).getNovelMethodList();
                ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(novelMethodList, 10));
                Iterator<String> it = novelMethodList.iterator();
                int i = 0;
                while (it.hasNext()) {
                    String next = it.next();
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    arrayList3.add(Boolean.valueOf(arrayList2.add(C1544540qBd.LIZ(providerFactory, IBridgeMethod.Access.PROTECT, novelMethod, next))));
                    i = i2;
                }
            }
        }
        arrayList.addAll(arrayList2);
        ArrayList arrayList4 = new ArrayList();
        IESJsBridge iESJsBridge2 = (IESJsBridge) providerFactory.provideInstance(IESJsBridge.class);
        Object objProvideInstance2 = providerFactory.provideInstance(Context.class);
        if (iESJsBridge2 != null && objProvideInstance2 != null && (mapLIZ = ((C806010Vcq) AccountProxyService.hybridService()).LIZ(new WeakReference<>(objProvideInstance2), iESJsBridge2)) != null) {
            for (Map.Entry<String, IJavaMethod> entry : mapLIZ.entrySet()) {
                if (!TextUtils.equals(entry.getKey(), "localPhoneNo")) {
                    arrayList4.add(C1544540qBd.LIZ(providerFactory, IBridgeMethod.Access.PRIVATE, entry.getValue(), entry.getKey()));
                }
            }
        }
        arrayList4.add(new LocalPhoneNoMethod(providerFactory));
        arrayList.addAll(arrayList4);
        ArrayList arrayList5 = new ArrayList();
        Object objProvideInstance3 = providerFactory.provideInstance(IESJsBridge.class);
        Object objProvideInstance4 = providerFactory.provideInstance(Context.class);
        if (objProvideInstance3 != null && objProvideInstance4 != null) {
            C815760VsZ c815760VsZ = new C815760VsZ(new WeakReference(objProvideInstance4));
            IBridgeMethod.Access access2 = IBridgeMethod.Access.PROTECT;
            arrayList5.add(C1544540qBd.LIZ(providerFactory, access2, c815760VsZ, "isAppInstalled"));
            arrayList5.add(C1544540qBd.LIZ(providerFactory, access2, new C0VTO(new WeakReference(objProvideInstance4)), "copyToClipboard"));
            arrayList5.add(C1544540qBd.LIZ(providerFactory, access2, new C815750VsY(new WeakReference(objProvideInstance4)), "openThirdApp"));
            arrayList5.add(C1544540qBd.LIZ(providerFactory, access2, new C815770Vsa(new WeakReference(objProvideInstance4)), "open"));
        }
        arrayList.addAll(arrayList5);
        List listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(new C1555450qTE(providerFactory), new C1551700qNB(providerFactory), new C1555410qTA(providerFactory), new C1033070csg(providerFactory), new C1555540qTN(providerFactory), new C1553430qPy(providerFactory), new C1218090hh6(providerFactory), new C0L0N(providerFactory), new C1551960qNb(providerFactory), new C1514060pOT(providerFactory), new C1558350qXu(providerFactory), new C1555520qTL(providerFactory), new C1555530qTM(providerFactory), new C1555280qSx(providerFactory), new C2353641Gxz(providerFactory), new C1509540pHB(providerFactory), new C1552190qNy(providerFactory), new C1565260qj3(providerFactory), new C1031180cpd(providerFactory), new C1551510qMs(providerFactory), new C1346780l2f(providerFactory));
        listMutableListOf.addAll(AdLandPageServiceImpl.LIZ().getBridgeMethod(providerFactory));
        InterfaceC1552240qO3 interfaceC1552240qO3 = (InterfaceC1552240qO3) AdBridgeServiceProvider.LIZ.getValue();
        if (interfaceC1552240qO3 == null || (listEmptyList = interfaceC1552240qO3.providerLegacyBridges(providerFactory, CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"getPersonAiModel", "getShakeComplianceParameters", "setShakeComplianceParameters", "openPopup"}))) == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        listMutableListOf.addAll(listEmptyList);
        listMutableListOf.addAll(RewardedAdHostService.LJII().LIZLLL(providerFactory));
        listMutableListOf.add(new C1280460jJh(providerFactory));
        IAdHybridService iAdHybridServiceLIZ = AdHybridServiceProvider.LIZ();
        if (iAdHybridServiceLIZ != null) {
            listMutableListOf.add(iAdHybridServiceLIZ.LIZJ(providerFactory));
        }
        arrayList.addAll(listMutableListOf);
        arrayList.addAll(JSDownloadMethodsRegistry.LIZ(providerFactory));
        arrayList.addAll(EnterpriseServiceImpl.LJJJJLL().LJIIZILJ(providerFactory));
        arrayList.addAll(PoiServiceImpl.LLJJJJLIIL().LJJJLIIL(providerFactory));
        arrayList.addAll(NearbyServiceImpl.LIZIZ().LLJJIJI(providerFactory));
        List<IBridgeMethod> listRegisterGameCenterBridge = GameCenterServiceImpl.LIZIZ().registerGameCenterBridge(providerFactory);
        Intrinsics.checkNotNullExpressionValue(listRegisterGameCenterBridge, "registerGameCenterBridge(...)");
        arrayList.addAll(listRegisterGameCenterBridge);
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IChooseMusicBulletService.class, false);
        if (serviceFromMap != null) {
            iChooseMusicBulletServiceLIZJ = (IChooseMusicBulletService) serviceFromMap;
        } else {
            iChooseMusicBulletServiceLIZJ = ChooseMusicModuleImpl.LIZJ();
        }
        List<IBridgeMethod> listLIZ = iChooseMusicBulletServiceLIZJ.LIZ(providerFactory);
        Intrinsics.checkNotNull(listLIZ, "null cannot be cast to non-null type kotlin.collections.List<com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod>");
        arrayList.addAll(listLIZ);
        Object serviceFromMap2 = MonsterSingleTon.getServiceFromMap(IMusicBridgeService.class, false);
        if (serviceFromMap2 != null) {
            musicBridgeService = (IMusicBridgeService) serviceFromMap2;
        } else {
            musicBridgeService = new MusicBridgeService();
        }
        arrayList.addAll(musicBridgeService.LIZIZ(providerFactory));
        arrayList.addAll(OpenPlatformServiceImpl.LJJIII().LJJIFFI(providerFactory));
        ArrayList arrayList6 = new ArrayList();
        ICoinService iCoinServiceLJIIIZ = CoinServiceImpl.LJIIIZ();
        if (iCoinServiceLJIIIZ != null && (listLIZJ = iCoinServiceLJIIIZ.LIZJ(providerFactory)) != null) {
            arrayList6.addAll(listLIZJ);
        }
        arrayList6.add(new C116H(providerFactory));
        arrayList.addAll(arrayList6);
        Map<String, IJavaMethod> mapLJIJJLI = AntiAddictionServiceImpl.LIZIZ().LJIJJLI();
        ArrayList arrayList7 = new ArrayList(mapLJIJJLI.size());
        for (Map.Entry<String, IJavaMethod> entry2 : mapLJIJJLI.entrySet()) {
            final String name = entry2.getKey();
            final IJavaMethod value = entry2.getValue();
            Intrinsics.checkNotNullParameter(value, "<this>");
            Intrinsics.checkNotNullParameter(name, "name");
            arrayList7.add(new BridgeMethod(name, value) { // from class: X.0hmr
                public final String a;
                public final IJavaMethod b;
                public boolean c;
                public IBridgeMethod.Access d;

                @Override // com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod, com.bytedance.ies.bullet.service.base.IReleasable, com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod
                public final void release() {
                }

                @Override // com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod, com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
                public final IBridgeMethod.Access getAccess() {
                    return this.d;
                }

                @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
                public final String getName() {
                    return this.a;
                }

                @Override // com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod, com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
                public final boolean getNeedCallback() {
                    return this.c;
                }

                @Override // com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod
                public final void setNeedCallback(boolean z) {
                    this.c = z;
                }

                @Override // com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod
                public final void setAccess(IBridgeMethod.Access access3) {
                    Intrinsics.checkNotNullParameter(access3, "<set-?>");
                    this.d = access3;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(new ContextProviderFactory());
                    Intrinsics.checkNotNullParameter(name, "name");
                    Intrinsics.checkNotNullParameter(value, "delegate");
                    this.a = name;
                    this.b = value;
                    this.d = IBridgeMethod.Access.PRIVATE;
                }

                @Override // com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod
                public final void handle(JSONObject params, IBridgeMethod.ICallback callback) {
                    Intrinsics.checkNotNullParameter(params, "params");
                    Intrinsics.checkNotNullParameter(callback, "callback");
                    JsMsg jsMsg = new JsMsg();
                    jsMsg.params = params;
                    JSONObject jSONObject = new JSONObject();
                    try {
                        this.b.call(jsMsg, jSONObject);
                        callback.onComplete(jSONObject);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bul.mod.sim58", "h", "java/lang/Exception", ProfileManager.VERSION);
                        callback.onError(-1, "发生了异常");
                    }
                }
            });
        }
        arrayList.addAll(arrayList7);
        IGoldBoosterService iGoldBoosterServiceLIZ = GoldBoosterDowngradeImpl.LIZ();
        if (iGoldBoosterServiceLIZ != null) {
            listEmptyList2 = iGoldBoosterServiceLIZ.getGoldBoosterBridges(providerFactory);
        } else {
            listEmptyList2 = CollectionsKt__CollectionsKt.emptyList();
        }
        arrayList.addAll(listEmptyList2);
        ArrayList arrayList8 = new ArrayList();
        arrayList8.add(new C0KTC(providerFactory));
        arrayList.addAll(arrayList8);
        IGrowthShoppingService iGrowthShoppingServiceLJIL = GrowthShoppingDowngradeImpl.LJIL();
        if (iGrowthShoppingServiceLJIL != null) {
            iGrowthShoppingServiceLJIL.LJIIIIZZ();
        }
        arrayList.addAll(CollectionsKt__CollectionsKt.emptyList());
        return arrayList;
    }
}
