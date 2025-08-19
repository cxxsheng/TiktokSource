package com.ss.android.ugc.aweme.commerce.sdk.service;

import O.O;
import X.AnonymousClass0148;
import X.C01IH;
import X.C01ZB;
import X.C0CXM;
import X.C0NDH;
import X.C0NDJ;
import X.C0NDR;
import X.C0NDS;
import X.C0NDT;
import X.C0NDU;
import X.C0NEH;
import X.C0NF8;
import X.C0NFN;
import X.C0NFS;
import X.C0NFX;
import X.C0NIQ;
import X.C0NVX;
import X.C0OEE;
import X.C1027220cjF;
import X.C1B2O;
import X.C2068807wp;
import X.C2254591D6g;
import X.C3187015i;
import X.C404170FmG;
import X.C584250Mp2;
import X.C584260Mp3;
import X.C584270Mp4;
import X.C589710Mxq;
import X.C592460N5l;
import X.C593520N9n;
import X.C593570N9s;
import X.C840820Wrt;
import X.C978530bSi;
import android.content.Context;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Bundle;
import android.os.Looper;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.host.impl.HybridHostService;
import com.bytedance.android.ec.hybrid.ECHybrid;
import com.bytedance.android.ec.hybrid.data.entity.ECHybridConfigDTO;
import com.bytedance.android.ec.hybrid.data.entity.ECHybridNetworkVO;
import com.bytedance.android.ec.hybrid.data.network.ECHybridNetworkTask;
import com.bytedance.android.ec.hybrid.log.mall.ECMallLogUtil;
import com.bytedance.android.ec.sdk.helper.ECRouterService;
import com.bytedance.android.shopping.api.mall.IECNativeDataEngine;
import com.bytedance.android.shopping.api.mall.IECNativeHomeHost;
import com.bytedance.android.shopping.api.mall.IECNativeHomeService;
import com.bytedance.android.shopping.mall.homepage.tools.DataEngineMap;
import com.bytedance.android.shopping.mall.homepage.tools.DataEngineWrapper;
import com.bytedance.android.shopping.mall.impl.IECNativeMallHomePageServiceImpl;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.pitaya.api.PTYMessageHandler;
import com.bytedance.pitaya.api.PitayaCoreFactory;
import com.bytedance.pitaya.api.mutilinstance.HostSetupWatcher;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.commerce.sdk.mall.ShoppingMallBottomEntranceFragment;
import com.ss.android.ugc.aweme.commerce.sdk.mall.ShoppingMallEntranceFragment;
import com.ss.android.ugc.aweme.commerce.sdk.mall.SuperMallFragment;
import com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.MallCategoryTabFragment;
import com.ss.android.ugc.aweme.commerce.sdk.mall.coldstart.MallColdStartTask;
import com.ss.android.ugc.aweme.commerce.sdk.mall.homepage.component.MPFMallComponent;
import com.ss.android.ugc.aweme.commerce.sdk.mall.multitab.view.ECMallMultiTabFragment;
import com.ss.android.ugc.aweme.commerce.sdk.mall.multitab.view.ECMallPreloadUI;
import com.ss.android.ugc.aweme.commerce.sdk.mall.pitaya.ECMallPitayaSignalCenter;
import com.ss.android.ugc.aweme.commerce.sdk.mall.popupwindow.MallTeachPopupWindowManager;
import com.ss.android.ugc.aweme.commerce.sdk.mall.prefetch.ECMallAIPrefetch;
import com.ss.android.ugc.aweme.commerce.sdk.mall.preload.MallDrainageUtil;
import com.ss.android.ugc.aweme.commerce.sdk.mall.preload.MallPreloadCardTask;
import com.ss.android.ugc.aweme.commerce.sdk.mall.preload.MixedMallConfigPreloadTask;
import com.ss.android.ugc.aweme.commerce.sdk.mall.preload.MixedMallPreloadUtil;
import com.ss.android.ugc.aweme.commerce.sdk.setting.prefetch.ECPrefetchSetting;
import com.ss.android.ugc.aweme.commerce.service.ICommerceService;
import com.ss.android.ugc.aweme.commerce.service.models.TransConfig;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.android.ugc.aweme.pad_api.fold.IFoldCommonServiceDelegate;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.legou.shopping.api.IMallHomepageService;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class MallHomepageService implements IMallHomepageService {
    public static MallHomepageService LIZIZ() {
        return new MallHomepageService();
    }

    @Override // com.ss.android.ugc.legou.shopping.api.IMallHomepageService
    public final void clearMallRedPointData() {
        C0NDR.LIZ = null;
    }

    @Override // com.ss.android.ugc.legou.shopping.api.IMallHomepageService
    public final C2254591D6g getMallRedPointData() {
        return C0NDR.LIZ;
    }

    @Override // com.ss.android.ugc.legou.shopping.api.IMallHomepageService
    public final void unRegisterMallPitaya() {
        ECMallAIPrefetch.LJII();
    }

    @Override // com.ss.android.ugc.legou.shopping.api.IMallHomepageService
    public final ShoppingMallEntranceFragment createMallEntranceFragment() {
        return new ShoppingMallEntranceFragment();
    }

    @Override // com.ss.android.ugc.legou.shopping.api.IMallHomepageService
    public final MPFMallComponent getMPFMallComponent() {
        return new MPFMallComponent();
    }

    @Override // com.ss.android.ugc.legou.shopping.api.IMallHomepageService
    public final MallColdStartTask getMallColdStartTask() {
        return new MallColdStartTask();
    }

    @Override // com.ss.android.ugc.legou.shopping.api.IMallHomepageService
    public final MallPreloadCardTask getMallLynxCardPreloadTask() {
        return new MallPreloadCardTask();
    }

    @Override // com.ss.android.ugc.legou.shopping.api.IMallHomepageService
    public final MixedMallConfigPreloadTask getMixedMallConfigPreloadTask() {
        return new MixedMallConfigPreloadTask();
    }

    @Override // com.ss.android.ugc.legou.shopping.api.IMallHomepageService
    public final boolean isTabMallBottomBarTheme() {
        C0NIQ.LIZ.getClass();
        return C0NIQ.LJII;
    }

    @Override // com.ss.android.ugc.legou.shopping.api.IMallHomepageService
    public final Class<?> getBottomMallFragmentClazz() {
        if (C3187015i.LIZ()) {
            return MallCategoryTabFragment.class;
        }
        if (C593570N9s.LIZ()) {
            return ECMallMultiTabFragment.class;
        }
        return ShoppingMallBottomEntranceFragment.class;
    }

    @Override // com.ss.android.ugc.legou.shopping.api.IMallHomepageService
    public final boolean getTabMallTheme() {
        if (C593520N9n.LIZ()) {
            return C0NF8.LIZ("xtab_homepage");
        }
        C0NIQ.LIZ.getClass();
        return C0NIQ.LIZIZ();
    }

    @Override // com.ss.android.ugc.legou.shopping.api.IMallHomepageService
    public final void onClickToMall() {
        if (!C0NDU.LIZ) {
            C0NDU.LIZ = true;
            MixedMallPreloadUtil.LIZ.getClass();
            MixedMallPreloadUtil.LJIIL("bottom_xtab", true);
        }
    }

    @Override // com.ss.android.ugc.legou.shopping.api.IMallHomepageService
    public final void registerEcomTopTabMallActionRecordTabEvent() {
        try {
            ECMallPitayaSignalCenter eCMallPitayaSignalCenter = ECMallPitayaSignalCenter.LIZ;
            ThreadPoolHelper.getIOExecutor().submit(new Runnable() { // from class: X.0NEh
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ECMallPitayaSignalCenter eCMallPitayaSignalCenter2 = ECMallPitayaSignalCenter.LIZ;
                    try {
                        if (AnonymousClass0176.LIZ()) {
                            Lazy lazy = ECMallLogUtil.LIZ;
                            ECMallLogUtil.LIZLLL(C584270Mp4.LIZIZ, "ECMallPitayaSignalCenter, registerPredictMallBehaviorPitayaMessageHandler");
                            PitayaCoreFactory.getCore((String) ECMallPitayaSignalCenter.LIZIZ.getValue()).registerMessageHandler("commerce_predict_mall_behavior", new PTYMessageHandler() { // from class: com.ss.android.ugc.aweme.commerce.sdk.mall.pitaya.ECMallPitayaSignalCenter$registerPredictMallBehaviorPitayaMessageHandler$1
                                @Override // com.bytedance.pitaya.api.PTYMessageHandler
                                public JSONObject onMessage(JSONObject message) {
                                    Object objCreateFailure;
                                    int iOptInt;
                                    Intrinsics.checkNotNullParameter(message, "message");
                                    Lazy lazy2 = ECMallLogUtil.LIZ;
                                    C584260Mp3 c584260Mp3 = C584260Mp3.LIZIZ;
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("ECMallPitayaSignalCenter, onPredictMallBehaviorPitayaMessage: ");
                                    sb.append(message);
                                    ECMallLogUtil.LIZLLL(c584260Mp3, StringBuilderCache.release(sb));
                                    try {
                                        iOptInt = message.optInt("code");
                                    } catch (Throwable th) {
                                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com2.sd.ma.pit.ECMallPitayaSignalCenter$registerPredictMallBehaviorPitayaMessageHandler$1", "ome", "java/lang/Throwable", ProfileManager.VERSION);
                                        objCreateFailure = ResultKt.createFailure(th);
                                        Result.m1866constructorimpl(objCreateFailure);
                                    }
                                    if (iOptInt != 0) {
                                        StringBuilder sb2 = StringBuilderCache.get();
                                        sb2.append("ECMallPitayaSignalCenter, onPredictMallBehaviorPitayaMessage, code not matched, code = ");
                                        sb2.append(iOptInt);
                                        ECMallLogUtil.LIZLLL(c584260Mp3, StringBuilderCache.release(sb2));
                                        ECMallPitayaSignalCenter eCMallPitayaSignalCenter3 = ECMallPitayaSignalCenter.LIZ;
                                        ECMallPitayaSignalCenter.LIZLLL(false, null, Integer.valueOf(iOptInt), null, "code not matched");
                                        return null;
                                    }
                                    String strOptString = message.optString("type");
                                    if (!Intrinsics.areEqual(strOptString, "enter_mall_purpose")) {
                                        StringBuilder sb3 = StringBuilderCache.get();
                                        sb3.append("ECMallPitayaSignalCenter, onPredictMallBehaviorPitayaMessage, type not matched, type = ");
                                        sb3.append(strOptString);
                                        ECMallLogUtil.LIZLLL(c584260Mp3, StringBuilderCache.release(sb3));
                                        ECMallPitayaSignalCenter eCMallPitayaSignalCenter4 = ECMallPitayaSignalCenter.LIZ;
                                        ECMallPitayaSignalCenter.LIZLLL(false, null, -1, null, "type not matched");
                                        return null;
                                    }
                                    JSONObject jSONObjectOptJSONObject = message.optJSONObject("data");
                                    if (jSONObjectOptJSONObject == null) {
                                        ECMallLogUtil.LIZLLL(c584260Mp3, "ECMallPitayaSignalCenter, onPredictMallBehaviorPitayaMessage, data is null");
                                        ECMallPitayaSignalCenter eCMallPitayaSignalCenter5 = ECMallPitayaSignalCenter.LIZ;
                                        ECMallPitayaSignalCenter.LIZLLL(false, null, -2, null, "data is null");
                                        return null;
                                    }
                                    int iOptInt2 = jSONObjectOptJSONObject.optInt("purpose");
                                    if (iOptInt2 == 1) {
                                        String strOptString2 = jSONObjectOptJSONObject.optString("page_name");
                                        JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("order_schema_info");
                                        Map mapMapOf = MapsKt__MapsJVMKt.mapOf(TuplesKt.to(strOptString, new JSONObject(MapsKt__MapsKt.mapOf(TuplesKt.to("page_name", strOptString2), TuplesKt.to("purpose", Integer.valueOf(iOptInt2)), TuplesKt.to("prob", Double.valueOf(jSONObjectOptJSONObject.optDouble("prob")))))));
                                        ECMallPitayaSignalCenter eCMallPitayaSignalCenter6 = ECMallPitayaSignalCenter.LIZ;
                                        ECMallPitayaSignalCenter.LIZIZ(strOptString2, mapMapOf, jSONObjectOptJSONObject2);
                                        objCreateFailure = Unit.INSTANCE;
                                        Result.m1866constructorimpl(objCreateFailure);
                                        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                                        if (thM1869exceptionOrNullimpl != null) {
                                            Lazy lazy3 = ECMallLogUtil.LIZ;
                                            C584260Mp3 c584260Mp32 = C584260Mp3.LIZIZ;
                                            StringBuilder sb4 = StringBuilderCache.get();
                                            sb4.append("ECMallPitayaSignalCenter, onPredictMallBehaviorPitayaMessage, handle failed, e = ");
                                            sb4.append(thM1869exceptionOrNullimpl);
                                            ECMallLogUtil.LIZIZ(c584260Mp32, StringBuilderCache.release(sb4));
                                            ECMallPitayaSignalCenter eCMallPitayaSignalCenter7 = ECMallPitayaSignalCenter.LIZ;
                                            ECMallPitayaSignalCenter.LIZLLL(false, null, null, null, thM1869exceptionOrNullimpl.getMessage());
                                        }
                                        return null;
                                    }
                                    StringBuilder sb5 = StringBuilderCache.get();
                                    sb5.append("ECMallPitayaSignalCenter, onPredictMallBehaviorPitayaMessage, purpose not matched, purpose = ");
                                    sb5.append(iOptInt2);
                                    ECMallLogUtil.LIZLLL(c584260Mp3, StringBuilderCache.release(sb5));
                                    ECMallPitayaSignalCenter eCMallPitayaSignalCenter8 = ECMallPitayaSignalCenter.LIZ;
                                    ECMallPitayaSignalCenter.LIZLLL(false, null, -3, null, "purpose not matched");
                                    return null;
                                }
                            });
                            EventBusWrapper.register(eCMallPitayaSignalCenter2);
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.ma.pit.ECMallPitayaSignalCenter", "registerPredictMallBehaviorPitayaMessageHandler", "java/lang/Exception", ProfileManager.VERSION);
                        Lazy lazy2 = ECMallLogUtil.LIZ;
                        ECMallLogUtil.LIZIZ(C584270Mp4.LIZIZ, "ECMallPitayaSignalCenter, registerPredictMallBehaviorPitayaMessageHandler failed, e = " + e);
                        EnsureManager.ensureNotReachHere(e, "ECMallPitayaSignalCenter, registerPredictMallBehaviorPitayaMessageHandler");
                    }
                    ECMallPitayaSignalCenter eCMallPitayaSignalCenter3 = ECMallPitayaSignalCenter.LIZ;
                    try {
                        C594800NEl.LIZJ("ECMallPitayaSignalCenter registerMallActionRecordMessageHandler");
                        PitayaCoreFactory.getCore((String) ECMallPitayaSignalCenter.LIZIZ.getValue()).registerMessageHandler("ecom_top_tab_mall_action_record", ECMallPitayaSignalCenter.LJFF);
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.com2.sd.ma.pit.ECMallPitayaSignalCenter", "registerMallActionRecordMessageHandler", "java/lang/Exception", ProfileManager.VERSION);
                        String str = "ECMallPitayaSignalCenter registerMallActionRecordMessageHandler, " + e2.getMessage();
                        C594800NEl.LIZIZ(str);
                        EnsureManager.ensureNotReachHere(e2, str);
                    }
                }
            });
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com2.sd.se.MallHomepageService", "registerEcomTopTabMallActionRecordTabEvent", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    @Override // com.ss.android.ugc.legou.shopping.api.IMallHomepageService
    public final void registerLoadMallBottomTabEvent() {
        try {
            if (C0NDS.LIZ == null) {
                C0NDS.LIZ = Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "ecom_mall_ai_prefetch", 31744, false));
            }
            if (!Intrinsics.areEqual(C0NDS.LIZ, Boolean.TRUE)) {
                return;
            }
            if (!C0OEE.LIZ()) {
                ECMallAIPrefetch.LJ(102);
                return;
            }
            boolean z = ECMallAIPrefetch.LIZIZ;
            ThreadPoolHelper.getIOExecutor().submit(new Runnable() { // from class: com.ss.android.ugc.aweme.commerce.sdk.mall.prefetch.ECMallAIPrefetch$registerPitaya$1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        Lazy lazy = ECMallLogUtil.LIZ;
                        ECMallLogUtil.LIZLLL(C584270Mp4.LIZIZ, "registerPitaya");
                        boolean z2 = ECMallAIPrefetch.LIZIZ;
                        ECMallAIPrefetch.LIZJ = System.currentTimeMillis();
                        HostSetupWatcher.INSTANCE.registerHostSetupListener(ECMallAIPrefetch.LJIILIIL);
                        PitayaCoreFactory.getCore("1128").registerMessageHandler("commerce_predict_load_bottom_tab_mall", new PTYMessageHandler() { // from class: com.ss.android.ugc.aweme.commerce.sdk.mall.prefetch.ECMallAIPrefetch$registerPitaya$1.1
                            @Override // com.bytedance.pitaya.api.PTYMessageHandler
                            public JSONObject onMessage(final JSONObject message) {
                                boolean z3;
                                Thread looperThread;
                                final DataEngineWrapper dataEngine;
                                Fragment fragmentTe1;
                                Intrinsics.checkNotNullParameter(message, "message");
                                boolean z4 = true;
                                ECMallAIPrefetch.LJII++;
                                ECMallAIPrefetch.LJ = System.currentTimeMillis();
                                Lazy lazy2 = ECMallLogUtil.LIZ;
                                C584260Mp3 c584260Mp3 = C584260Mp3.LIZIZ;
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("count ");
                                sb.append(ECMallAIPrefetch.LJII);
                                sb.append(", message: ");
                                sb.append(message);
                                ECMallLogUtil.LIZLLL(c584260Mp3, StringBuilderCache.release(sb));
                                ECMallAIPrefetch.LJFF = message;
                                double dOptDouble = message.optDouble("probability", 0.0d);
                                double dOptDouble2 = message.optDouble("threshold", 0.0d);
                                ECMallAIPrefetch.LIZ = message.optLong("valid_time", 0L);
                                C589710Mxq c589710MxqLIZLLL = ECMallAIPrefetch.LIZLLL();
                                IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
                                if (bottomTabAbility != null && (fragmentTe1 = bottomTabAbility.te1("MALL")) != null && fragmentTe1.isAdded()) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                                if (z3) {
                                    ECMallAIPrefetch.LJFF(2, null, message);
                                } else if (dOptDouble > 0.0d && dOptDouble >= dOptDouble2) {
                                    if (ECMallAIPrefetch.LIZIZ) {
                                        ECMallAIPrefetch.LJFF(5, null, message);
                                        return null;
                                    }
                                    if (ECMallAIPrefetch.LJI >= ECMallAIPrefetch.LIZJ()) {
                                        ECMallAIPrefetch.LJFF(4, null, message);
                                        return null;
                                    }
                                    if (c589710MxqLIZLLL != null && System.currentTimeMillis() - c589710MxqLIZLLL.LIZJ <= ECMallAIPrefetch.LIZ * 1000) {
                                        ECMallAIPrefetch.LJFF(6, null, message);
                                        return null;
                                    }
                                    ECMallAIPrefetch.LIZIZ = true;
                                    ECMallAIPrefetch.LJI++;
                                    C584250Mp2 c584250Mp2 = C584250Mp2.LIZIZ;
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("fetchMallHomepage, is main thread: ");
                                    Thread threadCurrentThread = ThreadMethodProxy.currentThread();
                                    Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
                                    if (looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper != null) {
                                        looperThread = ThreadMethodProxy.getLooperThread(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper);
                                    } else {
                                        looperThread = null;
                                    }
                                    if (threadCurrentThread != looperThread) {
                                        z4 = false;
                                    }
                                    sb2.append(z4);
                                    sb2.append(", requestCount:");
                                    sb2.append(ECMallAIPrefetch.LJI);
                                    ECMallLogUtil.LIZLLL(c584250Mp2, StringBuilderCache.release(sb2));
                                    new Ref.ObjectRef();
                                    MixedMallPreloadUtil.LIZ.getClass();
                                    synchronized (MixedMallPreloadUtil.LJIILJJIL) {
                                        IECNativeHomeService iECNativeHomeServiceLJIILJJIL = IECNativeMallHomePageServiceImpl.LJIILJJIL();
                                        if (iECNativeHomeServiceLJIILJJIL != null && (dataEngine = iECNativeHomeServiceLJIILJJIL.getDataEngine("bottom_xtab")) != null) {
                                            C592460N5l.LIZ.getClass();
                                            dataEngine.initDataEngine(C592460N5l.LIZ().LIZ(), ECMallAIPrefetch.LIZIZ());
                                        } else {
                                            dataEngine = null;
                                        }
                                    }
                                    if (dataEngine != null) {
                                        dataEngine.onBundleStart(System.currentTimeMillis());
                                        dataEngine.LJIIJJI(new Function5<Boolean, Throwable, String, Long, ECHybridConfigDTO, Unit>() { // from class: com.ss.android.ugc.aweme.commerce.sdk.mall.prefetch.ECMallAIPrefetch$fetchMallHomepage$2$1
                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            {
                                                super(5);
                                            }

                                            /* JADX WARN: Multi-variable type inference failed */
                                            /* JADX WARN: Type inference failed for: r4v0, types: [X.0Mxg] */
                                            @Override // kotlin.jvm.functions.Function5
                                            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, Throwable th, String str, Long l, ECHybridConfigDTO eCHybridConfigDTO) {
                                                boolean zBooleanValue = bool.booleanValue();
                                                String str2 = str;
                                                Lazy lazy3 = ECMallLogUtil.LIZ;
                                                C0NFS c0nfs = C0NFS.LIZIZ;
                                                StringBuilder sb3 = StringBuilderCache.get();
                                                sb3.append("check version in ECMallAIPrefetch , is valid: ");
                                                sb3.append(zBooleanValue);
                                                sb3.append(", from: ");
                                                sb3.append(str2);
                                                sb3.append(", version: ");
                                                sb3.append(l);
                                                ECMallLogUtil.LIZLLL(c0nfs, StringBuilderCache.release(sb3));
                                                if (zBooleanValue) {
                                                    dataEngine.LJII(System.currentTimeMillis(), str2);
                                                    final long jCurrentTimeMillis = System.currentTimeMillis();
                                                    Object value = ECMallAIPrefetch.LJIIJ.getValue();
                                                    Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                                                    final String curUserId = ((IAccountUserService) value).getCurUserId();
                                                    if (curUserId == null) {
                                                        curUserId = "";
                                                    }
                                                    IECNativeDataEngine iECNativeDataEngine = dataEngine;
                                                    final JSONObject jSONObject = message;
                                                    iECNativeDataEngine.LJI(new ECHybridNetworkTask.Callback() { // from class: X.0Mxg
                                                        @Override // com.bytedance.android.ec.hybrid.data.network.ECHybridNetworkTask.Callback
                                                        public final void LIZIZ(ECHybridNetworkVO eCHybridNetworkVO, String str3, String str4, boolean z5) {
                                                            C582800Mmh.LIZIZ(str3, str4, eCHybridNetworkVO);
                                                        }

                                                        @Override // com.bytedance.android.ec.hybrid.data.network.ECHybridNetworkTask.Callback
                                                        public final void LIZLLL(ECHybridNetworkVO eCHybridNetworkVO, String str3, String str4, boolean z5) {
                                                            C582800Mmh.LIZJ(str3, str4, eCHybridNetworkVO);
                                                        }

                                                        @Override // com.bytedance.android.ec.hybrid.data.network.ECHybridNetworkTask.Callback
                                                        public final void LIZJ(ECHybridNetworkVO requestVO, String apiKey, String result, boolean z5) {
                                                            Intrinsics.checkNotNullParameter(apiKey, "apiKey");
                                                            Intrinsics.checkNotNullParameter(result, "result");
                                                            Intrinsics.checkNotNullParameter(requestVO, "requestVO");
                                                            ECMallAIPrefetch.LIZIZ = false;
                                                            ((ConcurrentHashMap) ECMallAIPrefetch.LJIIL.getValue()).put(apiKey, new C589710Mxq(apiKey, jCurrentTimeMillis, System.currentTimeMillis(), result, curUserId, requestVO, jSONObject, null));
                                                            ECMallAIPrefetch.LJFF(1, null, jSONObject);
                                                        }

                                                        @Override // com.bytedance.android.ec.hybrid.data.network.ECHybridNetworkTask.Callback
                                                        public final void LJ(String apiKey, Throwable t2, ECHybridNetworkVO eCHybridNetworkVO, boolean z5) {
                                                            Intrinsics.checkNotNullParameter(apiKey, "apiKey");
                                                            Intrinsics.checkNotNullParameter(t2, "t");
                                                            ECMallAIPrefetch.LIZIZ = false;
                                                            ((ConcurrentHashMap) ECMallAIPrefetch.LJIIL.getValue()).put(apiKey, new C589710Mxq(apiKey, jCurrentTimeMillis, System.currentTimeMillis(), null, curUserId, eCHybridNetworkVO, jSONObject, t2));
                                                            ECMallAIPrefetch.LJFF(7, t2.getMessage(), jSONObject);
                                                        }
                                                    }, new C2068807wp(Boolean.TRUE, null, null, 6));
                                                }
                                                return Unit.INSTANCE;
                                            }
                                        });
                                        return null;
                                    }
                                } else {
                                    ECMallAIPrefetch.LJFF(3, null, message);
                                    return null;
                                }
                                return null;
                            }
                        });
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.ma.pre3.ECMallAIPrefetch$registerPitaya$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                        EnsureManager.ensureNotReachHere(e, O.C("ECMallAIPrefetch ", e.getMessage()));
                    }
                }
            });
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com2.sd.se.MallHomepageService", "registerLoadMallBottomTabEvent", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    @Override // com.ss.android.ugc.legou.shopping.api.IMallHomepageService
    public final void registerPitayaPredictEnterMall() {
        C0NVX.LIZ.getClass();
        ABManager aBManager = ABManager.getInstance();
        final Map<String, String> map = AnonymousClass0148.LIZ;
        Map<String, String> map2 = (Map) aBManager.getValueSafely(true, "ecom_pitaya_match_event", 31744, Map.class, map);
        if (map2 != null) {
            map = map2;
        }
        for (final String str : map.keySet()) {
            PitayaCoreFactory.getCore(String.valueOf(AppContextManager.INSTANCE.getAppId())).registerMessageHandler(str, new PTYMessageHandler() { // from class: com.ss.android.ugc.aweme.commerce.sdk.util.PitayaEComUtil$registerPitayaEComs$1$1
                @Override // com.bytedance.pitaya.api.PTYMessageHandler
                public JSONObject onMessage(JSONObject message) {
                    Intrinsics.checkNotNullParameter(message, "message");
                    try {
                        C0NVX c0nvx = C0NVX.LIZ;
                        String str2 = map.get(str);
                        if (str2 == null) {
                            str2 = "";
                        }
                        String str3 = str;
                        c0nvx.getClass();
                        C0NVX.LIZIZ(str2, str3, message);
                        return message;
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.uti.PitayaEComUtil$registerPitayaEComs$1$1", "ome", "java/lang/Exception", ProfileManager.VERSION);
                        return null;
                    }
                }
            });
        }
        if (!C01ZB.LIZ) {
            C0NFN c0nfnLIZ = C0NDT.LIZ;
            if (c0nfnLIZ == null) {
                ECPrefetchSetting.LIZ.getClass();
                c0nfnLIZ = ECPrefetchSetting.LIZ();
                C0NDT.LIZ = c0nfnLIZ;
            }
            Integer numLJIIIIZZ = c0nfnLIZ.LJIIIIZZ();
            if (numLJIIIIZZ != null && numLJIIIIZZ.intValue() == 1) {
                ThreadPoolHelper.getIOExecutor().submit(new Runnable() { // from class: com.ss.android.ugc.aweme.commerce.sdk.mall.NativePrefetchHelper$pitayaPredictEnterMall$1
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        PitayaCoreFactory.getCore("1128").registerMessageHandler("aweme_ecom_preload", new PTYMessageHandler() { // from class: com.ss.android.ugc.aweme.commerce.sdk.mall.NativePrefetchHelper$pitayaPredictEnterMall$1.1
                            @Override // com.bytedance.pitaya.api.PTYMessageHandler
                            public JSONObject onMessage(final JSONObject message) {
                                Intrinsics.checkNotNullParameter(message, "message");
                                C978530bSi.LIZ.getClass();
                                C978530bSi.LIZIZ.post(new Runnable() { // from class: X.0NGe
                                    public CallbackRunnable _d_p;

                                    /* JADX WARN: Removed duplicated region for block: B:50:0x00fd  */
                                    /* JADX WARN: Removed duplicated region for block: B:52:0x0103  */
                                    /* JADX WARN: Removed duplicated region for block: B:54:0x010d  */
                                    /* JADX WARN: Removed duplicated region for block: B:69:? A[RETURN, SYNTHETIC] */
                                    @Override // java.lang.Runnable
                                    /*
                                        Code decompiled incorrectly, please refer to instructions dump.
                                        To view partially-correct add '--show-bad-code' argument
                                    */
                                    public final void run() throws org.json.JSONException {
                                        /*
                                            Method dump skipped, instructions count: 336
                                            To view this dump add '--comments-level debug' option
                                        */
                                        throw new UnsupportedOperationException("Method not decompiled: X.RunnableC595250NGe.run():void");
                                    }
                                });
                                return null;
                            }
                        });
                    }
                });
            }
        }
    }

    @Override // com.ss.android.ugc.legou.shopping.api.IMallHomepageService
    public final boolean checkIsMallFragment(Fragment fragment) {
        return fragment instanceof SuperMallFragment;
    }

    @Override // com.ss.android.ugc.legou.shopping.api.IMallHomepageService
    public final boolean isMultiTabMallFragment(Fragment fragment) {
        return fragment instanceof ECMallMultiTabFragment;
    }

    @Override // com.ss.android.ugc.legou.shopping.api.IMallHomepageService
    public final void setReplaceToBottomMallTab(boolean z) {
        C0NEH.LIZJ = z;
    }

    @Override // com.ss.android.ugc.legou.shopping.api.IMallHomepageService
    public final void setReplaceToTopMallTab(boolean z) {
        C0NEH.LIZIZ = z;
    }

    @Override // com.ss.android.ugc.legou.shopping.api.IMallHomepageService
    public final Map<String, Object> handleMallSchema(Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        return MallDrainageUtil.LIZ(uri);
    }

    @Override // com.ss.android.ugc.legou.shopping.api.IMallHomepageService
    public final void releaseMallDataEngine(boolean z) {
        String str;
        if (!z) {
            str = "bottom_xtab";
        } else {
            str = "top_xtab";
        }
        DataEngineMap.LIZ.getClass();
        DataEngineMap.LIZIZ(str);
    }

    @Override // com.ss.android.ugc.legou.shopping.api.IMallHomepageService
    public final boolean LLIILII(Fragment fragment) {
        if (!(fragment instanceof SuperMallFragment)) {
            return false;
        }
        C1B2O c1b2o = (C1B2O) fragment;
        if (c1b2o != null) {
            c1b2o.setUserVisibleHint(false);
            c1b2o.handlePageStop(true);
            SceneContextTracker.pop(SceneContextTracker.push(c1b2o, "handlePauseP", "fragment"));
        }
        return true;
    }

    @Override // com.ss.android.ugc.legou.shopping.api.IMallHomepageService
    public final void preloadMultiTabMallLayout(Context context) {
        if (C593570N9s.LIZ()) {
            Lazy lazy = ECMallPreloadUI.LIZ;
            if (context != null) {
                C1027220cjF.LIZIZ().preloadLayout(context, (List) ECMallPreloadUI.LIZ.getValue(), true);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x011e  */
    @Override // com.ss.android.ugc.legou.shopping.api.IMallHomepageService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void prefetchMallApis(java.lang.String r11) {
        /*
            Method dump skipped, instructions count: 299
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commerce.sdk.service.MallHomepageService.prefetchMallApis(java.lang.String):void");
    }

    @Override // com.ss.android.ugc.legou.shopping.api.IMallHomepageService
    public final void onMallRouterHandle(Bundle bundle, Map<String, Object> extraParams) {
        String str;
        Fragment fragment;
        final Context context;
        final IECNativeHomeHost iECNativeHomeHost;
        Set<String> setKeySet;
        Object obj;
        Intrinsics.checkNotNullParameter(extraParams, "extraParams");
        boolean z = MallDrainageUtil.LIZ;
        final LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.putAll(extraParams);
        if (bundle != null && (setKeySet = bundle.keySet()) != null) {
            for (String str2 : setKeySet) {
                if (!linkedHashMap.containsKey(str2) && (obj = bundle.get(str2)) != null) {
                    linkedHashMap.put(str2, obj);
                }
            }
        }
        Object obj2 = linkedHashMap.get("enter_from");
        if ((obj2 instanceof String) && (str = (String) obj2) != null && str.length() != 0) {
            if (!MallDrainageUtil.LIZJ) {
                Map<String, C0CXM> mapLIZIZ = ((C404170FmG) MallDrainageUtil.LJ.getValue()).LIZIZ();
                if (mapLIZIZ != null && mapLIZIZ.containsKey(str)) {
                    ThreadPoolHelper.getDefaultExecutor().submit(new Runnable() { // from class: com.ss.android.ugc.aweme.commerce.sdk.mall.preload.MallDrainageUtil$preloadMallApi$1
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            new C0NDH(new C0NDJ(null, linkedHashMap, (MallDrainageUtil$preloadMallApi$1$params$1) new Function4<String, Long, ECHybridConfigDTO, String, Unit>() { // from class: com.ss.android.ugc.aweme.commerce.sdk.mall.preload.MallDrainageUtil$preloadMallApi$1$params$1
                                @Override // kotlin.jvm.functions.Function4
                                public /* bridge */ /* synthetic */ Unit invoke(String str3, Long l, ECHybridConfigDTO eCHybridConfigDTO, String str4) {
                                    String str5 = str4;
                                    if (str5 != null && str5.length() > 0) {
                                        boolean z2 = MallDrainageUtil.LIZ;
                                        MallDrainageUtil.LIZ = true;
                                        MallDrainageUtil.LIZIZ = str5;
                                    }
                                    return Unit.INSTANCE;
                                }
                            })).LIZJ();
                        }
                    });
                    return;
                }
                return;
            }
            ArrayList<String> arrayListLIZ = ((C404170FmG) MallDrainageUtil.LJ.getValue()).LIZ();
            if (arrayListLIZ != null && arrayListLIZ.contains(str) && (iECNativeHomeHost = MallDrainageUtil.LIZLLL) != null) {
                final Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("enter_from", C0NFX.LIZ()), TuplesKt.to("page_name", "xtab_homepage"));
                ThreadPoolHelper.getDefaultExecutor().submit(new Runnable() { // from class: X.0NDG
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        String str3;
                        String str4;
                        DataEngineWrapper dataEngine;
                        C585820MrZ c585820MrZLJIIJ;
                        String str5;
                        String str6;
                        Map<String, Object> transMap;
                        C0NDL c0ndl = new C0NDL(iECNativeHomeHost, mapMutableMapOf, linkedHashMap);
                        Float fLIZ = C555301zI.LIZ();
                        if (fLIZ != null) {
                            c0ndl.LIZIZ.put("ec_device_score", String.valueOf(fLIZ.floatValue()));
                        }
                        TransConfig transConfigLJFF = C616680O0p.LJFF();
                        if (transConfigLJFF != null && (transMap = transConfigLJFF.getTransMap()) != null) {
                            try {
                                c0ndl.LIZIZ.put(MiPushMessage.KEY_EXTRA, Uri.encode(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(C600002Fn.LIZLLL(transMap))));
                            } catch (JSONException e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.ma.pre1.dra67", "gerep", "org/json/JSONException", ProfileManager.VERSION);
                                EnsureManager.ensureNotReachHere(e, "MallIconUtils transMap json error.");
                            }
                        }
                        c0ndl.LIZIZ.put("is_guide_to_mall_by_schema", Boolean.TRUE);
                        c0ndl.LIZIZ.put("skin_sp_name", "js_kv_methods_20191113");
                        c0ndl.LIZIZ.put("skin_sp_key", "ecom_skin_config_v1");
                        c0ndl.LIZIZ.put("is_android_pad", Integer.valueOf(IPadCommonServiceDelegate.INSTANCE.isPad() ? 1 : 0));
                        c0ndl.LIZIZ.put("is_android_fold", Integer.valueOf(IFoldCommonServiceDelegate.INSTANCE.isFoldDevice() ? 1 : 0));
                        C593480N9j.LIZ(c0ndl.LIZIZ);
                        C593550N9q.LIZ(c0ndl.LIZIZ);
                        MixedMallPreloadUtil mixedMallPreloadUtil = MixedMallPreloadUtil.LIZ;
                        Map<String, Object> map = c0ndl.LIZIZ;
                        mixedMallPreloadUtil.getClass();
                        MixedMallPreloadUtil.LJIIIIZZ(map);
                        Object obj3 = c0ndl.LIZJ.get("routerParams");
                        if (obj3 instanceof String) {
                            str3 = (String) obj3;
                        } else {
                            str3 = null;
                        }
                        Uri uri = Uri.parse("schema://mall/xtab?" + str3);
                        Object obj4 = c0ndl.LIZJ.get("enter_from");
                        String str7 = "";
                        if (obj4 == null) {
                            obj4 = "";
                        }
                        String str8 = C0NFX.LIZ() + '.' + obj4;
                        Set<String> queryParameterNames = uri.getQueryParameterNames();
                        Intrinsics.checkNotNullExpressionValue(queryParameterNames, "getQueryParameterNames(...)");
                        for (String str9 : queryParameterNames) {
                            Map<String, Object> map2 = c0ndl.LIZIZ;
                            String queryParameter = uri.getQueryParameter(str9);
                            if (queryParameter == null) {
                                queryParameter = "";
                            }
                            map2.put(str9, queryParameter);
                        }
                        c0ndl.LIZIZ.put("enter_from", str8);
                        C0NA8.LIZLLL(c0ndl.LIZIZ);
                        Map<String, ? extends Object> map3 = c0ndl.LIZIZ;
                        if (C0OEE.LIZ()) {
                            str4 = "a1.b250658.c0.d0";
                        } else {
                            str4 = "a1.b1923.c0.d0";
                        }
                        ECHybrid eCHybrid = ECHybrid.INSTANCE;
                        HybridHostService hybridHostService = new HybridHostService();
                        ExecutorService iOExecutor = ThreadPoolHelper.getIOExecutor();
                        eCHybrid.getClass();
                        ECHybrid.LJ(hybridHostService, iOExecutor);
                        IECNativeHomeService iECNativeHomeServiceLJIILJJIL = IECNativeMallHomePageServiceImpl.LJIILJJIL();
                        if (iECNativeHomeServiceLJIILJJIL != null) {
                            MixedMallPreloadUtil.LIZ.getClass();
                            dataEngine = iECNativeHomeServiceLJIILJJIL.getDataEngine(MixedMallPreloadUtil.LJFF());
                            if (dataEngine != null) {
                                C592460N5l.LIZ.getClass();
                                dataEngine.initDataEngine(C592460N5l.LIZ().LIZ(), map3);
                            }
                        } else {
                            dataEngine = null;
                        }
                        Map linkedHashMap2 = new LinkedHashMap();
                        Object obj5 = c0ndl.LIZJ.get("enter_from");
                        if ((obj5 instanceof String) && (str5 = (String) obj5) != null) {
                            if (C1027220cjF.LIZIZ().isMallNeedGetGrassParams(str5)) {
                                ICommerceService iCommerceServiceLIZIZ = C1027220cjF.LIZIZ();
                                C595190NFy.LIZ.getClass();
                                linkedHashMap2 = MapsKt__MapsKt.toMutableMap(iCommerceServiceLIZIZ.getGrassParams(C595190NFy.LIZ(str5), str5));
                            }
                            Object obj6 = c0ndl.LIZIZ.get("xtab_toast_info");
                            if (obj6 instanceof String) {
                                str6 = (String) obj6;
                            } else {
                                str6 = null;
                            }
                            if (!linkedHashMap2.containsKey("xtab_toast_info") && C1027390cjW.LIZ(str6) && str6 != null) {
                                linkedHashMap2.put("xtab_toast_info", str6);
                            }
                            if (TextUtils.equals(str5, "product_flow_page_inflow_card")) {
                                String str10 = C1027220cjF.LIZIZ().getVideoGuideMallForInflowFeed().get("video_guide_mall");
                                if (str10 != null) {
                                    str7 = str10;
                                }
                                linkedHashMap2.put("video_guide_mall", str7);
                            }
                        } else {
                            linkedHashMap2 = null;
                        }
                        IECNativeHomeService iECNativeHomeServiceLJIILJJIL2 = IECNativeMallHomePageServiceImpl.LJIILJJIL();
                        if (iECNativeHomeServiceLJIILJJIL2 != null && (c585820MrZLJIIJ = iECNativeHomeServiceLJIILJJIL2.LJIIJ(new C583070Mn8(str4, c0ndl.LIZIZ, linkedHashMap2))) != null) {
                            if (dataEngine != null) {
                                dataEngine.LJJJ(c585820MrZLJIIJ);
                            } else {
                                return;
                            }
                        } else if (dataEngine == null) {
                            return;
                        }
                        dataEngine.LJIILL(false, new C2068807wp(Boolean.TRUE, null, null, 6));
                    }
                });
            }
            if (!((ArrayList) MallDrainageUtil.LJI.getValue()).contains(str)) {
                return;
            }
            Object obj3 = MallDrainageUtil.LIZLLL;
            if (!(obj3 instanceof Fragment) || (fragment = (Fragment) obj3) == null || (context = fragment.getContext()) == null) {
                return;
            }
            ThreadPoolHelper.getDefaultExecutor().submit(new Runnable() { // from class: X.0NBu
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    IECNativeHomeService iECNativeHomeServiceLJIILJJIL = IECNativeMallHomePageServiceImpl.LJIILJJIL();
                    if (iECNativeHomeServiceLJIILJJIL != null) {
                        iECNativeHomeServiceLJIILJJIL.LJIIJJI(context);
                    }
                }
            });
        }
    }

    @Override // com.ss.android.ugc.legou.shopping.api.IMallHomepageService
    public final boolean showMallTeachPopupWindow(String scene, String mallSchema) throws JSONException {
        C01IH c01ih;
        Map<String, Object> mapLIZIZ;
        Object obj;
        int iDoubleValue;
        C01IH c01ih2;
        Map<String, Object> mapLIZIZ2;
        Object obj2;
        C01IH c01ih3;
        String strLIZJ;
        Double d;
        Map map;
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(mallSchema, "mallSchema");
        Lazy lazy = MallTeachPopupWindowManager.LIZ;
        Lazy lazy2 = MallTeachPopupWindowManager.LIZ;
        Object obj3 = null;
        if (lazy2.getValue() != null && (c01ih = (C01IH) lazy2.getValue()) != null && (mapLIZIZ = c01ih.LIZIZ()) != null && (obj = mapLIZIZ.get(scene)) != null) {
            if ((obj instanceof Map) && (map = (Map) obj) != null) {
                obj3 = map.get("freq");
            }
            if ((obj3 instanceof Double) && (d = (Double) obj3) != null) {
                iDoubleValue = (int) d.doubleValue();
            } else {
                iDoubleValue = 0;
            }
            Keva keva = (Keva) MallTeachPopupWindowManager.LIZIZ.getValue();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("mall_teach_window_show_count_");
            sb.append(scene);
            if (keva.getInt(StringBuilderCache.release(sb), 0) < iDoubleValue && (c01ih2 = (C01IH) lazy2.getValue()) != null && (mapLIZIZ2 = c01ih2.LIZIZ()) != null && (obj2 = mapLIZIZ2.get(scene)) != null && (c01ih3 = (C01IH) lazy2.getValue()) != null && (strLIZJ = c01ih3.LIZJ()) != null) {
                SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(C840820Wrt.LIZJ(), "js_kv_methods_20191113", 0);
                if (sharedPreferences != null) {
                    JSONObject jSONObject = FormatExtensionKtKt.toJSONObject(obj2);
                    if (jSONObject.length() != 0) {
                        jSONObject.put("mall_schema", mallSchema);
                        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                        sharedPreferences.edit().putString("ec_mall_guide_popup_data", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString).commit();
                    } else {
                        return false;
                    }
                }
                Lazy lazy3 = MallTeachPopupWindowManager.LIZIZ;
                int i = ((Keva) lazy3.getValue()).getInt("mall_teach_window_show_count", 0);
                Keva keva2 = (Keva) lazy3.getValue();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("mall_teach_window_show_count_");
                sb2.append(scene);
                keva2.storeInt(StringBuilderCache.release(sb2), i + 1);
                ECRouterService.INSTANCE.openSchema(C840820Wrt.LIZJ(), strLIZJ);
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // com.ss.android.ugc.legou.shopping.api.IMallHomepageService
    public final void LIZ(Integer num, String bizId, String componentId, String source, Function1<? super Integer, Unit> function1) {
        Intrinsics.checkNotNullParameter(bizId, "bizId");
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        Intrinsics.checkNotNullParameter(source, "source");
        C0NDR.LIZ(num, bizId, componentId, source, function1);
    }
}
