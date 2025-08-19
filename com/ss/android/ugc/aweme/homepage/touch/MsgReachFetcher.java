package com.ss.android.ugc.aweme.homepage.touch;

import X.AbstractC1021420cZt;
import X.AbstractC1021500ca1;
import X.C01JQ;
import X.C01M9;
import X.C01ZO;
import X.C0LXD;
import X.C1005970cAy;
import X.C1007780cDt;
import X.C1013470cN4;
import X.C1021370cZo;
import X.C1021470cZy;
import X.C1021510ca2;
import X.C1021560ca7;
import X.C1021610caC;
import X.C1021680caJ;
import X.C1021720caN;
import X.C1022530cbg;
import X.C1022560cbj;
import X.C1022570cbk;
import X.C1748690vUu;
import X.C1BNK;
import X.C2208461BOv;
import X.C437201gF;
import X.C788130Up6;
import X.C967120bAJ;
import X.C967130bAK;
import X.C968570bCe;
import X.C969690bES;
import X.InterfaceC1021410cZs;
import X.InterfaceC1676770tcu;
import android.app.Activity;
import android.content.ComponentCallbacks2;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aha.util.Json;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.uikit.base.AbsFragment;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.pitaya.api.IPitayaCore;
import com.bytedance.pitaya.api.PTYMessageHandler;
import com.bytedance.pitaya.api.PitayaCoreFactory;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.reflect.TypeToken;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.AccountService;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeTabAbilityCommon;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.frontier.ws.WsServiceManager;
import com.ss.android.ugc.aweme.frontier.ws.callback.WsDataReceiveListener;
import com.ss.android.ugc.aweme.frontier.ws.model.PsmIdentifier;
import com.ss.android.ugc.aweme.frontier.ws.model.WsDataHolder;
import com.ss.android.ugc.aweme.homepage.touch.IMsgReachClientFactory;
import com.ss.android.ugc.aweme.homepage.touch.MsgReachFetcher;
import com.ss.android.ugc.aweme.homepage.touch.ab.MsgReachBlockRequestByAllScenesExp;
import com.ss.android.ugc.aweme.homepage.touch.ab.MsgReachDelayRequestBubbleConfig;
import com.ss.android.ugc.aweme.homepage.touch.ab.MsgReachExcludedSceneConfig;
import com.ss.android.ugc.aweme.homepage.touch.ab.MsgReachFrameConfigAB;
import com.ss.android.ugc.aweme.homepage.touch.ab.MsgReachLeftSideBarAB;
import com.ss.android.ugc.aweme.homepage.touch.ab.MsgReachMultiClientsBlockRequestOptimizeExp;
import com.ss.android.ugc.aweme.homepage.touch.ab.MsgReachOptimizeLinkAB;
import com.ss.android.ugc.aweme.homepage.touch.ab.MsgReachOptimizeLinkRequestLimitAB;
import com.ss.android.ugc.aweme.homepage.touch.ab.MsgReachOptimizeTriggerScenesExp;
import com.ss.android.ugc.aweme.homepage.touch.ab.MsgReachPitayaFeaturesForbidSetting;
import com.ss.android.ugc.aweme.homepage.touch.ab.MsgReachRecallScenesSetting;
import com.ss.android.ugc.aweme.homepage.touch.addup.MsgReachAppBadgeUpdateFixAB;
import com.ss.android.ugc.aweme.homepage.touch.api.MsgReachResponse;
import com.ss.android.ugc.aweme.homepage.touch.delayrequestbubble.DelayRequestBubbleHandler;
import com.ss.android.ugc.aweme.homepage.touch.delayrequestbubble.DelayRequestBubbleManager;
import com.ss.android.ugc.aweme.homepage.touch.mob.MsgReachComponentMobKey;
import com.ss.android.ugc.aweme.homepage.touch.mob.MsgReachFunnelChartMobExtKt;
import com.ss.android.ugc.aweme.homepage.touch.mob.MsgReachMobHelper;
import com.ss.android.ugc.aweme.homepage.touch.task.MsgReachColdStartTask;
import com.ss.android.ugc.aweme.homepage.touch.utils.MsgReachCacheUtil;
import com.ss.android.ugc.aweme.homepage.touch.utils.MsgReachVerifyParamsCacheUtil;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.notice.NoticeCountServiceImpl;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.tetris.BaseComponentGroup;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import java.lang.ref.WeakReference;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.AFLambdaS310S0000000_13;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;
import kotlin.jvm.internal.AFLambdaS358S0000000_6;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.GlobalScope;
import kotlinx.coroutines.Job;
import org.greenrobot.eventbus.EventBus;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes17.dex */
public final class MsgReachFetcher implements IMsgReachService, CoroutineScope {
    public static final MsgReachFetcher b = new MsgReachFetcher();
    public static final Lazy c = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(590));
    public static final Lazy d = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(591));
    public static final Lazy e = LazyKt__LazyJVMKt.lazy(AFLambdaS310S0000000_13.get$arr$(138));
    public static final AtomicReference<Job> f = new AtomicReference<>();
    public static final AtomicBoolean g = new AtomicBoolean(false);
    public static WeakReference<MFMsgReachComponent> h;
    public final /* synthetic */ GlobalScope a = GlobalScope.INSTANCE;

    @Override // kotlinx.coroutines.CoroutineScope
    public final CoroutineContext getCoroutineContext() {
        return this.a.getCoroutineContext();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:265:0x072d  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01ba  */
    /* JADX WARN: Type inference failed for: r2v112, types: [X.0Jk4, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v25, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r6v26, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r6v27, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r6v28, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r9v10, types: [java.lang.StringBuilder] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.List LJJIFFI(X.AbstractC1021500ca1 r34, com.ss.android.ugc.aweme.homepage.touch.MsgReachGlobalContext r35, java.lang.String r36, long r37, long r39, java.util.Set r41, com.ss.android.ugc.aweme.homepage.touch.api.MsgReachResponse r42, java.util.List r43) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 2382
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.homepage.touch.MsgReachFetcher.LJJIFFI(X.0ca1, com.ss.android.ugc.aweme.homepage.touch.MsgReachGlobalContext, java.lang.String, long, long, java.util.Set, com.ss.android.ugc.aweme.homepage.touch.api.MsgReachResponse, java.util.List):java.util.List");
    }

    @Override // com.ss.android.ugc.aweme.homepage.touch.IMsgReachService
    public final BaseComponentGroup<? extends ViewModel> LIZLLL() {
        return new C1021560ca7();
    }

    @Override // com.ss.android.ugc.aweme.homepage.touch.IMsgReachService
    public final LegoTask LJI() {
        return new MsgReachColdStartTask();
    }

    @Override // com.ss.android.ugc.aweme.homepage.touch.IMsgReachService
    public final Set<String> LJIIIIZZ() {
        MsgReachComponentMobKey.Companion.getClass();
        return C1021370cZo.LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.homepage.touch.IMsgReachService
    public final Set<String> LJIIL() {
        MsgReachComponentMobKey.Companion.getClass();
        return C1021370cZo.LIZJ;
    }

    public static boolean LJJIIJ() {
        if (MsgReachOptimizeLinkAB.LIZ() && ((Boolean) MsgReachOptimizeLinkRequestLimitAB.LIZ.getValue()).booleanValue()) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.homepage.touch.IMsgReachService
    public final List<C1021510ca2> LJFF() {
        C0LXD c0lxd = (C0LXD) e.getValue();
        List<C1021510ca2> list = CollectionsKt___CollectionsKt.toList(((LinkedHashMap) c0lxd.LIZIZ).values());
        ((LinkedHashMap) c0lxd.LIZIZ).clear();
        return list;
    }

    @Override // com.ss.android.ugc.aweme.homepage.touch.IMsgReachService
    public final void LJII() {
        Long l = AbstractC1021420cZt.LIZIZ;
        if (AbstractC1021420cZt.LIZIZ == null) {
            AbstractC1021420cZt.LIZIZ = Long.valueOf(System.currentTimeMillis());
        }
    }

    @Override // com.ss.android.ugc.aweme.homepage.touch.IMsgReachService
    public final void LJIIIZ() {
        ALog.i("MsgReachFetcher", "initMsgReachPitaya");
        ThreadPoolHelper.getIOExecutor().submit(new Runnable() { // from class: com.ss.android.ugc.aweme.homepage.touch.MsgReachFetcher$initMsgReachPitaya$1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                IPitayaCore core = PitayaCoreFactory.getCore(String.valueOf(AppContextManager.INSTANCE.getAppId()));
                core.registerMessageHandler("red_dot_trigger", new PTYMessageHandler() { // from class: com.ss.android.ugc.aweme.homepage.touch.MsgReachFetcher$initMsgReachPitaya$1.1
                    @Override // com.bytedance.pitaya.api.PTYMessageHandler
                    public JSONObject onMessage(JSONObject message) {
                        Object objCreateFailure;
                        List list;
                        Map map;
                        Map map2;
                        Intrinsics.checkNotNullParameter(message, "message");
                        try {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("onPitayaMessage, message = ");
                            sb.append(message);
                            ALog.i("MsgReachFetcher", StringBuilderCache.release(sb));
                            String strOptString = message.optString("event_type");
                            if (message.has("scenes")) {
                                list = (List) Json.INSTANCE.getGson().fromJson(JSONObjectProtectorUtils.getString(message, "scenes"), new TypeToken<List<? extends C1005970cAy>>() { // from class: X.0cN1
                                }.getType());
                            } else {
                                list = null;
                            }
                            if (message.has("trigger_extra")) {
                                map = (Map) Json.INSTANCE.getGson().fromJson(JSONObjectProtectorUtils.getString(message, "trigger_extra"), new TypeToken<Map<String, Object>>() { // from class: X.01nR
                                }.getType());
                            } else {
                                map = null;
                            }
                            if (message.has("req_param")) {
                                map2 = (Map) Json.INSTANCE.getGson().fromJson(JSONObjectProtectorUtils.getString(message, "req_param"), new TypeToken<Map<String, ? extends Object>>() { // from class: X.01TI
                                }.getType());
                            } else {
                                map2 = null;
                            }
                            MsgReachFetcher.b.LJIIJ(new AbstractC1021500ca1(strOptString) { // from class: X.0cN2
                                /* JADX WARN: Illegal instructions before constructor call */
                                {
                                    String strRelease;
                                    if (strOptString != null) {
                                        StringBuilder sb2 = StringBuilderCache.get();
                                        sb2.append("pitaya_");
                                        sb2.append(strOptString);
                                        strRelease = StringBuilderCache.release(sb2);
                                    } else {
                                        strRelease = "pitaya";
                                    }
                                    super(strRelease, "Pitaya");
                                }
                            }, new C1013470cN4(list, map, map2, null, null, false, null, null, null, null, 1016));
                            objCreateFailure = Unit.INSTANCE;
                            Result.m1866constructorimpl(objCreateFailure);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ho.tou.MsgReachFetcher$initMsgReachPitaya$1$1", "ome", "java/lang/Throwable", ProfileManager.VERSION);
                            objCreateFailure = ResultKt.createFailure(th);
                            Result.m1866constructorimpl(objCreateFailure);
                        }
                        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                        if (thM1869exceptionOrNullimpl != null) {
                            ALog.w("MsgReachFetcher", "handle Pitaya Message error", thM1869exceptionOrNullimpl);
                        }
                        return null;
                    }
                });
                MsgReachFetcher.b.getClass();
                final String str = "red_dot_trigger_cache_features";
                core.registerMessageHandler("red_dot_trigger_cache_features", new PTYMessageHandler() { // from class: com.ss.android.ugc.aweme.homepage.touch.MsgReachFetcher$registerRedDotTriggerCacheFeatures$1
                    @Override // com.bytedance.pitaya.api.PTYMessageHandler
                    public JSONObject onMessage(JSONObject message) {
                        Intrinsics.checkNotNullParameter(message, "message");
                        String str2 = str;
                        try {
                            ALog.i("MsgReachFetcher", "onPitayaMessage(" + str2 + "), message = " + message);
                            if (((Boolean) MsgReachPitayaFeaturesForbidSetting.LIZ.getValue()).booleanValue()) {
                                ALog.w("MsgReachFetcher", "handle Pitaya Message(" + str2 + ") failed, setting forbid");
                                return new JSONObject().put("ret", 1);
                            }
                            Map<String, Object> mapLIZIZ = C01ZO.LIZIZ(message);
                            if (((HashMap) mapLIZIZ).isEmpty()) {
                                ALog.w("MsgReachFetcher", "handle Pitaya Message(" + str2 + ") failed, message is empty");
                                return new JSONObject().put("ret", 1);
                            }
                            C437201gF.LIZ(mapLIZIZ);
                            return new JSONObject().put("ret", 0);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ho.tou.MsgReachFetcher$registerRedDotTriggerCacheFeatures$1", "ome", "java/lang/Throwable", ProfileManager.VERSION);
                            Object objCreateFailure = ResultKt.createFailure(th);
                            Result.m1866constructorimpl(objCreateFailure);
                            String str3 = str;
                            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                            if (thM1869exceptionOrNullimpl != null) {
                                ALog.w("MsgReachFetcher", "handle Pitaya Message(" + str3 + ") error", thM1869exceptionOrNullimpl);
                            }
                            return new JSONObject().put("ret", 1);
                        }
                    }
                });
            }
        });
    }

    static {
        if (!MsgReachFrameConfigAB.LIZ()) {
            ALog.i("MsgReachFetcher", "ignore init MsgReachFetcher, exp is disabled");
            return;
        }
        ALog.i("MsgReachFetcher", "init MsgReachFetcher, exp is enabled");
        AccountService.LIZLLL().addLoginOrLogoutListener(new IAccountService.ILoginOrLogoutListener() { // from class: X.0ca4
            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final /* synthetic */ AccountListenerParam getListenerParam() {
                return IAccountService.ILoginOrLogoutListener.CC.$default$getListenerParam(this);
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final String getListenerTag() {
                return "MsgReachFetcher";
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
            public final void onAccountResult(int i, boolean z, int i2, User user) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onLoginOrLogout, type=");
                sb.append(i);
                ALog.i("MsgReachFetcher", StringBuilderCache.release(sb));
                Lazy<Keva> lazy = MsgReachCacheUtil.LIZJ;
                MsgReachCacheUtil msgReachCacheUtilLIZ = C1021570ca8.LIZ();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("LoginOrLogout(type=");
                sb2.append(i);
                sb2.append(')');
                String reason = StringBuilderCache.release(sb2);
                Intrinsics.checkNotNullParameter(reason, "reason");
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("clear all cache for ");
                sb3.append(reason);
                ALog.w("MsgReachCacheUtil", StringBuilderCache.release(sb3));
                msgReachCacheUtilLIZ.LIZIZ().clear();
            }
        });
        WsServiceManager.INSTANCE.getWsChannelBridgeService().registerDataReceiveListenerForTargetData(new PsmIdentifier(33554761, 1), new WsDataReceiveListener() { // from class: X.0cMz
            @Override // com.ss.android.ugc.aweme.frontier.ws.callback.WsDataReceiveListener
            public final void onReceiveMsg(WsDataHolder data) {
                final String asString;
                String asString2;
                JsonElement jsonElement;
                String asString3;
                Intrinsics.checkNotNullParameter(data, "data");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onFrontierMessage, data = ");
                byte[] payload = data.getWsChannelMsg().getPayload();
                Intrinsics.checkNotNullExpressionValue(payload, "getPayload(...)");
                Charset charset = Charsets.UTF_8;
                sb.append(new String(payload, charset));
                ALog.i("MsgReachFetcher", StringBuilderCache.release(sb));
                MsgReachFetcher msgReachFetcher = MsgReachFetcher.b;
                byte[] payload2 = data.getWsChannelMsg().getPayload();
                Intrinsics.checkNotNullExpressionValue(payload2, "getPayload(...)");
                String str = new String(payload2, charset);
                msgReachFetcher.getClass();
                ALog.i("MsgReachFetcher", "handleFrontierSyncMessage");
                try {
                    JsonObject jsonObject = (JsonObject) Json.INSTANCE.getGson().fromJson(str, JsonObject.class);
                    if (jsonObject != null) {
                        JsonElement jsonElement2 = jsonObject.get("source");
                        ArrayList arrayList = null;
                        if (jsonElement2 != null) {
                            asString = jsonElement2.getAsString();
                        } else {
                            asString = null;
                        }
                        JsonArray asJsonArray = jsonObject.getAsJsonArray("scenes");
                        if (asJsonArray != null) {
                            arrayList = new ArrayList();
                            Iterator<JsonElement> it = asJsonArray.iterator();
                            while (it.hasNext()) {
                                JsonObject asJsonObject = it.next().getAsJsonObject();
                                if (asJsonObject != null && (jsonElement = asJsonObject.get("loc")) != null && (asString3 = jsonElement.getAsString()) != null) {
                                    arrayList.add(new C1005970cAy(asString3));
                                }
                            }
                        }
                        AbstractC1021500ca1 abstractC1021500ca1 = new AbstractC1021500ca1(asString) { // from class: X.0cN0
                            {
                                super(asString == null ? "frontier" : asString, "Frontier");
                            }
                        };
                        JsonElement jsonElement3 = jsonObject.get("version");
                        if (jsonElement3 == null || (asString2 = jsonElement3.getAsString()) == null) {
                            asString2 = "";
                        }
                        msgReachFetcher.LJIIJ(abstractC1021500ca1, new C1013470cN4(arrayList, null, null, asString2, null, false, null, null, null, null, 1014));
                    }
                    Result.m1866constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ho.tou.msg13", "hfro3syme", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
            }
        });
    }

    public static Set LJIIZILJ() {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        C2208461BOv c2208461BOv = C2208461BOv.LIZ;
        Iterator<T> it = C2208461BOv.LIZIZ().LJFF().iterator();
        while (it.hasNext()) {
            String strLIZLLL = ((C1BNK) it.next()).LIZLLL();
            if (strLIZLLL != null) {
                linkedHashSet.add(strLIZLLL);
            }
        }
        C2208461BOv c2208461BOv2 = C2208461BOv.LIZ;
        Iterator<T> it2 = C2208461BOv.LIZIZ().LJ().iterator();
        while (it2.hasNext()) {
            String strLIZLLL2 = ((C1BNK) it2.next()).LIZLLL();
            if (strLIZLLL2 != null) {
                linkedHashSet.add(strLIZLLL2);
            }
        }
        if (MsgReachOptimizeTriggerScenesExp.LIZ()) {
            linkedHashSet.add(MsgReachLeftSideBarAB.LIZIZ);
        }
        return linkedHashSet;
    }

    public static String LJIJJLI() {
        String simpleName;
        ArrayList arrayList = new ArrayList();
        arrayList.add("send to main page timeout");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isAppBackground=");
        AppMonitor appMonitor = AppMonitor.INSTANCE;
        sb.append(appMonitor.isAppBackground());
        arrayList.add(StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("topActivity=");
        Activity topResumeActivity = appMonitor.getTopResumeActivity();
        if (topResumeActivity != null) {
            simpleName = topResumeActivity.getClass().getSimpleName();
        } else {
            simpleName = null;
        }
        sb2.append(simpleName);
        arrayList.add(StringBuilderCache.release(sb2));
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("isHomeActivityLaunch=");
        sb3.append(appMonitor.isHomeActivityLaunch());
        arrayList.add(StringBuilderCache.release(sb3));
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("isHomeActivityTop=");
        sb4.append(appMonitor.isHomeActivityTop());
        arrayList.add(StringBuilderCache.release(sb4));
        b.getClass();
        LIZ(arrayList);
        return CollectionsKt___CollectionsKt.joinToString$default(arrayList, ", ", null, null, 0, null, null, 62, null);
    }

    @Override // com.ss.android.ugc.aweme.homepage.touch.IMsgReachService
    public final int LJIIJJI() {
        int iIntValue;
        C1022530cbg.LIZ.getClass();
        int iIntValue2 = ((Number) MsgReachAppBadgeUpdateFixAB.LIZ.getValue()).intValue();
        if (iIntValue2 != 1) {
            if (iIntValue2 != 2) {
                IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
                if (bottomTabAbility != null) {
                    iIntValue = bottomTabAbility.getBadgeCountForAppIcon("homepage_notification");
                } else {
                    iIntValue = 0;
                }
            } else {
                IHomeBottomTabAbility bottomTabAbility2 = EzHomePage.getBottomTabAbility();
                if (bottomTabAbility2 != null) {
                    iIntValue = bottomTabAbility2.getBadgeCountForAppIcon("homepage_notification");
                } else {
                    Map<Integer, Integer> noticeUnReadMap = NoticeCountServiceImpl.LIZIZ().getNoticeUnReadMap("MsgReachTabCountAddUpUtils#getTabCountRealTime");
                    LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(noticeUnReadMap.size()));
                    Iterator<T> it = noticeUnReadMap.entrySet().iterator();
                    while (it.hasNext()) {
                        Map.Entry entry = (Map.Entry) it.next();
                        linkedHashMap.put(entry.getKey(), new C1022560cbj(((Number) entry.getValue()).intValue()));
                    }
                    iIntValue = ((Number) C1022530cbg.LIZ(new C1022570cbk(linkedHashMap)).getFirst()).intValue();
                }
            }
        } else {
            Map<Integer, Integer> noticeUnReadMap2 = NoticeCountServiceImpl.LIZIZ().getNoticeUnReadMap("MsgReachTabCountAddUpUtils#getTabCountRealTime");
            LinkedHashMap linkedHashMap2 = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(noticeUnReadMap2.size()));
            Iterator<T> it2 = noticeUnReadMap2.entrySet().iterator();
            while (it2.hasNext()) {
                Map.Entry entry2 = (Map.Entry) it2.next();
                linkedHashMap2.put(entry2.getKey(), new C1022560cbj(((Number) entry2.getValue()).intValue()));
            }
            iIntValue = ((Number) C1022530cbg.LIZ(new C1022570cbk(linkedHashMap2)).getFirst()).intValue();
        }
        C1022530cbg.LIZ.getClass();
        C1022530cbg.LIZIZ(iIntValue, "homepage_notification", "RedBadgeSyncHelper#getNoticeCount");
        ALog.i("MsgReachTabCountAddUpUtils", "calculateTabCount, count=" + iIntValue + ", updateType=" + ((Number) MsgReachAppBadgeUpdateFixAB.LIZ.getValue()).intValue() + ", RedBadgeSyncHelper#getNoticeCount");
        return iIntValue;
    }

    public static void LJJII(AbstractC1021500ca1 abstractC1021500ca1) {
        g.set(false);
        EventBusWrapper.postSticky(new C1021610caC(abstractC1021500ca1));
    }

    public static void LJIILJJIL(AbstractC1021500ca1 abstractC1021500ca1) {
        MsgReachGlobalContext msgReachGlobalContextLIZ;
        MsgReachGlobalContext msgReachGlobalContextLIZ2;
        AbstractC1021500ca1 abstractC1021500ca12;
        C1021470cZy c1021470cZy = (C1021470cZy) EventBusWrapper.getStickyEvent(C1021470cZy.class);
        if (c1021470cZy != null && (msgReachGlobalContextLIZ = C1007780cDt.LIZ(c1021470cZy)) != null && !msgReachGlobalContextLIZ.LIZLLL && (msgReachGlobalContextLIZ2 = C1007780cDt.LIZ(c1021470cZy)) != null && !msgReachGlobalContextLIZ2.LJI) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("request trigger=");
            sb.append(abstractC1021500ca1);
            sb.append(" cancel ");
            MsgReachGlobalContext msgReachGlobalContextLIZ3 = C1007780cDt.LIZ(c1021470cZy);
            if (msgReachGlobalContextLIZ3 != null) {
                abstractC1021500ca12 = msgReachGlobalContextLIZ3.LIZ;
            } else {
                abstractC1021500ca12 = null;
            }
            sb.append(abstractC1021500ca12);
            sb.append(" data which not received by homepage");
            ALog.i("MsgReachFetcher", StringBuilderCache.release(sb));
            MsgReachGlobalContext msgReachGlobalContextLIZ4 = C1007780cDt.LIZ(c1021470cZy);
            if (msgReachGlobalContextLIZ4 != null) {
                msgReachGlobalContextLIZ4.LJI = true;
            }
            EventBusWrapper.removeStickyEvent(c1021470cZy);
            MsgReachFunnelChartMobExtKt.LIZIZ(c1021470cZy, 19, LJIJI(abstractC1021500ca1), 2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZ(List list) {
        Boolean boolValueOf;
        try {
            ArrayList arrayList = (ArrayList) list;
            arrayList.add("hasSubscriberForEvent=" + EventBus.getDefault().hasSubscriberForEvent(C1021470cZy.class));
            ComponentCallbacks2 topResumeActivity = AppMonitor.INSTANCE.getTopResumeActivity();
            if (topResumeActivity != null && (topResumeActivity instanceof AppMonitor.IHomeActivity) && (topResumeActivity instanceof LifecycleOwner)) {
                C788130Up6.LIZ.getClass();
                InterfaceC1676770tcu interfaceC1676770tcu = (InterfaceC1676770tcu) C788130Up6.LJFF(InterfaceC1676770tcu.class, (LifecycleOwner) topResumeActivity);
                StringBuilder sb = new StringBuilder("MF.isViewValid=");
                if (interfaceC1676770tcu == 0) {
                    boolValueOf = null;
                } else {
                    boolValueOf = Boolean.valueOf(interfaceC1676770tcu.isViewValid());
                }
                sb.append(boolValueOf);
                arrayList.add(sb.toString());
                if (interfaceC1676770tcu instanceof AbsFragment) {
                    arrayList.add("MF.isAdded=" + ((Fragment) interfaceC1676770tcu).isAdded());
                    arrayList.add("MF.isActive=" + ((AbsFragment) interfaceC1676770tcu).isActive());
                    arrayList.add("MF.isDestroyed=" + ((AbsFragment) interfaceC1676770tcu).isDestroyed());
                }
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ho.tou.msg13", "appendMainFragmentStateInfo-IoAF18A", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public static Set LJIJ(AbstractC1021500ca1 abstractC1021500ca1) {
        String strCurrentShowTab;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
        if (topTabAbility != null && (strCurrentShowTab = topTabAbility.currentShowTab()) != null) {
            linkedHashSet.add(strCurrentShowTab);
        }
        b.getClass();
        IMsgReachClientFactory.LIZ.getClass();
        Map mapLIZIZ = IMsgReachClientFactory.Companion.LIZIZ();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : mapLIZIZ.entrySet()) {
            if (((Boolean) MsgReachMultiClientsBlockRequestOptimizeExp.LIZ.getValue()).booleanValue()) {
                Iterable iterable = (Iterable) entry.getValue();
                if (!(iterable instanceof Collection) || !((Collection) iterable).isEmpty()) {
                    Iterator it = iterable.iterator();
                    while (it.hasNext()) {
                        if (!((InterfaceC1021410cZs) it.next()).LJIIJ(abstractC1021500ca1)) {
                            break;
                        }
                    }
                }
                linkedHashMap.put(entry.getKey(), entry.getValue());
                break;
            }
            Iterable iterable2 = (Iterable) entry.getValue();
            if (!(iterable2 instanceof Collection) || !((Collection) iterable2).isEmpty()) {
                Iterator it2 = iterable2.iterator();
                while (it2.hasNext()) {
                    if (((InterfaceC1021410cZs) it2.next()).LJIIJ(abstractC1021500ca1)) {
                        linkedHashMap.put(entry.getKey(), entry.getValue());
                        break;
                        break;
                    }
                }
            }
        }
        Set setKeySet = linkedHashMap.keySet();
        if (!setKeySet.isEmpty()) {
            linkedHashSet.addAll(setKeySet);
        }
        Lazy lazy = MsgReachExcludedSceneConfig.LIZIZ;
        if (((Set) lazy.getValue()) != null && (!r0.isEmpty())) {
            Set setEmptySet = (Set) lazy.getValue();
            if (setEmptySet == null) {
                setEmptySet = SetsKt__SetsKt.emptySet();
            }
            linkedHashSet.addAll(setEmptySet);
        }
        return linkedHashSet;
    }

    public static String LJIJI(AbstractC1021500ca1 abstractC1021500ca1) {
        String simpleName;
        ArrayList arrayList = new ArrayList();
        arrayList.add("replace by new request");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("source=");
        sb.append(abstractC1021500ca1.LIZ());
        arrayList.add(StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("isAppBackground=");
        AppMonitor appMonitor = AppMonitor.INSTANCE;
        sb2.append(appMonitor.isAppBackground());
        arrayList.add(StringBuilderCache.release(sb2));
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("topActivity=");
        Activity topResumeActivity = appMonitor.getTopResumeActivity();
        if (topResumeActivity != null) {
            simpleName = topResumeActivity.getClass().getSimpleName();
        } else {
            simpleName = null;
        }
        sb3.append(simpleName);
        arrayList.add(StringBuilderCache.release(sb3));
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("topActivityByAppStack=");
        Activity[] activityStack = ActivityStack.getActivityStack();
        Intrinsics.checkNotNullExpressionValue(activityStack, "getActivityStack(...)");
        sb4.append(ArraysKt___ArraysKt.joinToString$default(activityStack, Constants.ACCEPT_TIME_SEPARATOR_SP, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, AFLambdaS358S0000000_6.get$arr$(279), 30, (Object) null));
        arrayList.add(StringBuilderCache.release(sb4));
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("isHomeActivityLaunch=");
        sb5.append(appMonitor.isHomeActivityLaunch());
        arrayList.add(StringBuilderCache.release(sb5));
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append("isHomeActivityTop=");
        sb6.append(appMonitor.isHomeActivityTop());
        arrayList.add(StringBuilderCache.release(sb6));
        b.getClass();
        LIZ(arrayList);
        return CollectionsKt___CollectionsKt.joinToString$default(arrayList, ", ", null, null, 0, null, null, 62, null);
    }

    public static Set LJIJJ(AbstractC1021500ca1 abstractC1021500ca1) {
        AbstractC1021500ca1 abstractC1021500ca12;
        Set setEmptySet;
        List<String> list;
        if (!MsgReachOptimizeTriggerScenesExp.LIZ()) {
            return SetsKt__SetsKt.emptySet();
        }
        if (abstractC1021500ca1 instanceof C1021680caJ) {
            abstractC1021500ca12 = ((C1021680caJ) abstractC1021500ca1).LIZJ;
        } else {
            abstractC1021500ca12 = abstractC1021500ca1;
        }
        Set setLIZ = MsgReachVerifyParamsCacheUtil.LIZ(abstractC1021500ca12);
        if (setLIZ.isEmpty()) {
            C01M9 c01m9 = MsgReachRecallScenesSetting.LIZ;
            String trigger = abstractC1021500ca12.LIZ();
            Intrinsics.checkNotNullParameter(trigger, "trigger");
            Map<String, List<String>> mapLIZ = ((C01M9) MsgReachRecallScenesSetting.LIZIZ.getValue()).LIZ();
            if (mapLIZ == null || (list = mapLIZ.get(trigger)) == null || (setEmptySet = CollectionsKt___CollectionsKt.toSet(list)) == null) {
                setEmptySet = SetsKt__SetsKt.emptySet();
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getRecallScenes from settings config, trigger: ");
            sb.append(abstractC1021500ca1);
            sb.append(", defaultRecallScenes: ");
            sb.append(setEmptySet);
            ALog.i("MsgReachFetcher", StringBuilderCache.release(sb));
            return setEmptySet;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("getRecallScenes from cache, trigger: ");
        sb2.append(abstractC1021500ca1);
        sb2.append(", cacheRecallScenes: ");
        sb2.append(setLIZ);
        ALog.i("MsgReachFetcher", StringBuilderCache.release(sb2));
        return setLIZ;
    }

    public static void LJIL(List list) {
        if (list == null) {
            return;
        }
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C1021510ca2 c1021510ca2 = (C1021510ca2) it.next();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(c1021510ca2.LIZIZ);
            sb.append('-');
            sb.append(c1021510ca2.LIZJ.size());
            arrayList.add(StringBuilderCache.release(sb));
        }
        String string = arrayList.toString();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("notifyDataReceived, info=");
        sb2.append(string);
        ALog.i("MsgReachFetcher", StringBuilderCache.release(sb2));
        IMsgReachClientFactory.LIZ.getClass();
        Map mapLIZIZ = IMsgReachClientFactory.Companion.LIZIZ();
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            C1021510ca2 c1021510ca22 = (C1021510ca2) it2.next();
            List list2 = (List) mapLIZIZ.get(c1021510ca22.LIZIZ);
            if (list2 != null) {
                Iterator it3 = list2.iterator();
                while (it3.hasNext()) {
                    ((InterfaceC1021410cZs) it3.next()).LIZ(c1021510ca22);
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.homepage.touch.IMsgReachService
    public final void LJ(String message) {
        AbstractC1021500ca1 abstractC1021500ca1;
        final String asString;
        List list;
        String asString2;
        Intrinsics.checkNotNullParameter(message, "message");
        ALog.i("MsgReachFetcher", "handleSyncMessage");
        try {
            Json json = Json.INSTANCE;
            JsonObject jsonObject = (JsonObject) GsonProtectorUtils.fromJson(json.getGson(), message, JsonObject.class);
            JsonElement jsonElement = jsonObject.get("source");
            if (jsonElement == null || (asString = jsonElement.getAsString()) == null) {
                asString = "";
            }
            abstractC1021500ca1 = new AbstractC1021500ca1(asString) { // from class: X.0caH
            };
            list = (List) GsonProtectorUtils.fromJson(json.getGson(), jsonObject.get("scenes"), new TypeToken<List<? extends C1005970cAy>>() { // from class: X.0cN5
            }.getType());
            JsonElement jsonElement2 = jsonObject.get("version");
            if (jsonElement2 == null || (asString2 = jsonElement2.getAsString()) == null) {
                asString2 = "";
            }
        } catch (JSONException e2) {
            e = e2;
        }
        try {
            LJIIJ(abstractC1021500ca1, new C1013470cN4(list, null, null, asString2, null, false, null, null, null, null, 1014));
        } catch (JSONException e3) {
            e = e3;
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ho.tou.msg13", "hsyme", "org/json/JSONException", ProfileManager.VERSION);
            ALog.w("MsgReachFetcher", "handleSyncMessage error", e);
        }
    }

    public static void LJJ(C1013470cN4 c1013470cN4, MsgReachGlobalContext msgReachGlobalContext) {
        ALog.i("MsgReachFetcher", "notifyRequestIntercepted");
        IMsgReachClientFactory.LIZ.getClass();
        Iterator it = CollectionsKt__IterablesKt.flatten(IMsgReachClientFactory.Companion.LIZIZ().values()).iterator();
        while (it.hasNext()) {
            ((InterfaceC1021410cZs) it.next()).LJIILL(c1013470cN4, msgReachGlobalContext);
        }
    }

    @Override // com.ss.android.ugc.aweme.homepage.touch.IMsgReachService
    public final void LJIIJ(AbstractC1021500ca1 trigger, C1013470cN4 c1013470cN4) {
        Intrinsics.checkNotNullParameter(trigger, "trigger");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("request by trigger ");
        sb.append(trigger);
        ALog.i("MsgReachFetcher", StringBuilderCache.release(sb));
        f.set(BuildersKt__Builders_commonKt.launch$default(this, null, null, new MsgReachFetcher$request$job$1(System.currentTimeMillis(), trigger, c1013470cN4, null), 3, null));
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00ef  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJIILLIIL(com.ss.android.ugc.aweme.homepage.touch.MsgReachGlobalContext r9, kotlin.coroutines.Continuation<? super kotlin.Unit> r10) {
        /*
            Method dump skipped, instructions count: 276
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.homepage.touch.MsgReachFetcher.LJIILLIIL(com.ss.android.ugc.aweme.homepage.touch.MsgReachGlobalContext, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static C968570bCe LIZJ(IHomeTabAbilityCommon iHomeTabAbilityCommon, String str, int i) {
        String str2;
        long jLongValue;
        if (i != 1) {
            if (i != 2) {
                return null;
            }
            str2 = "bubble";
        } else {
            str2 = "badge";
        }
        String componentId = iHomeTabAbilityCommon.getComponentId(str, i);
        if (componentId == null || componentId.length() == 0) {
            return null;
        }
        Long componentShowTimestamp = iHomeTabAbilityCommon.getComponentShowTimestamp(str, i);
        if (componentShowTimestamp != null) {
            jLongValue = componentShowTimestamp.longValue();
        } else {
            jLongValue = 0;
        }
        return new C968570bCe(componentId, str2, jLongValue);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v8, types: [X.0cZs] */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.util.ArrayList] */
    public static void LJJI(MsgReachResponse msgReachResponse, C1013470cN4 c1013470cN4, MsgReachGlobalContext msgReachGlobalContext) {
        ?? EmptyList;
        List<C969690bES> listLIZJ;
        ALog.i("MsgReachFetcher", "notifyRequestSuccess");
        C967130bAK c967130bAKLJJLIIIJLJLI = msgReachResponse.LJJLIIIJLJLI();
        if (c967130bAKLJJLIIIJLJLI != null && (listLIZJ = c967130bAKLJJLIIIJLJLI.LIZJ()) != null) {
            EmptyList = new ArrayList();
            for (C969690bES c969690bES : listLIZJ) {
                String strLJI = c969690bES.LJI();
                if (c969690bES.LIZ() == 0 && C1748690vUu.LIZIZ(c969690bES.LIZLLL()) && strLJI != null) {
                    EmptyList.add(strLJI);
                }
            }
        } else {
            EmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        IMsgReachClientFactory.LIZ.getClass();
        Iterator it = CollectionsKt__IterablesKt.flatten(IMsgReachClientFactory.Companion.LIZIZ().values()).iterator();
        while (it.hasNext()) {
            ((InterfaceC1021410cZs) it.next()).LJIIL(EmptyList, c1013470cN4, msgReachGlobalContext);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00a7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJIILL(com.ss.android.ugc.aweme.homepage.touch.MsgReachGlobalContext r7, X.C1021470cZy r8, kotlin.coroutines.Continuation<? super kotlin.Unit> r9) {
        /*
            r6 = this;
            boolean r0 = r9 instanceof com.ss.android.ugc.aweme.homepage.touch.MsgReachFetcher$checkStickEventTimeout$1
            if (r0 == 0) goto La7
            r5 = r9
            com.ss.android.ugc.aweme.homepage.touch.MsgReachFetcher$checkStickEventTimeout$1 r5 = (com.ss.android.ugc.aweme.homepage.touch.MsgReachFetcher$checkStickEventTimeout$1) r5
            int r2 = r5.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto La7
            int r2 = r2 - r1
            r5.label = r2
        L12:
            java.lang.Object r3 = r5.result
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r5.label
            r1 = 2
            r4 = 1
            if (r0 == 0) goto L82
            if (r0 == r4) goto Lb6
            if (r0 != r1) goto Lae
            java.lang.Object r8 = r5.L$2
            X.0cZy r8 = (X.C1021470cZy) r8
            java.lang.Object r7 = r5.L$1
            com.ss.android.ugc.aweme.homepage.touch.MsgReachGlobalContext r7 = (com.ss.android.ugc.aweme.homepage.touch.MsgReachGlobalContext) r7
            java.lang.Object r5 = r5.L$0
            kotlin.ResultKt.throwOnFailure(r3)
        L2f:
            boolean r0 = r7.LIZLLL
            java.lang.String r3 = "request trigger="
            java.lang.String r2 = "MsgReachFetcher"
            if (r0 != 0) goto L69
            boolean r0 = r7.LJI
            if (r0 != 0) goto L69
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r1.append(r3)
            X.0ca1 r0 = r7.LIZ
            r1.append(r0)
            java.lang.String r0 = " data not received by homepage"
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.agilelogger.ALog.i(r2, r0)
            r7.LJI = r4
            r5.getClass()
            java.lang.String r2 = LJIJJLI()
            r0 = 0
            java.lang.Integer r1 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r0)
            r0 = 19
            com.ss.android.ugc.aweme.homepage.touch.mob.MsgReachFunnelChartMobExtKt.LIZIZ(r8, r0, r2, r1)
        L66:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L69:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r1.append(r3)
            X.0ca1 r0 = r7.LIZ
            r1.append(r0)
            java.lang.String r0 = " data has received by homepage"
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.agilelogger.ALog.i(r2, r0)
            goto L66
        L82:
            kotlin.ResultKt.throwOnFailure(r3)
            boolean r0 = com.ss.android.ugc.aweme.homepage.touch.ab.MsgReachDataDispatchOpt.LIZ()
            if (r0 == 0) goto L94
            r5.label = r4
            java.lang.Object r0 = r6.LJIILLIIL(r7, r5)
            if (r0 != r2) goto Lb9
            return r2
        L94:
            r5.L$0 = r6
            r5.L$1 = r7
            r5.L$2 = r8
            r5.label = r1
            r0 = 30000(0x7530, double:1.4822E-319)
            java.lang.Object r0 = kotlinx.coroutines.DelayKt.delay(r0, r5)
            if (r0 != r2) goto La5
            return r2
        La5:
            r5 = r6
            goto L2f
        La7:
            com.ss.android.ugc.aweme.homepage.touch.MsgReachFetcher$checkStickEventTimeout$1 r5 = new com.ss.android.ugc.aweme.homepage.touch.MsgReachFetcher$checkStickEventTimeout$1
            r5.<init>(r6, r9)
            goto L12
        Lae:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        Lb6:
            kotlin.ResultKt.throwOnFailure(r3)
        Lb9:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.homepage.touch.MsgReachFetcher.LJIILL(com.ss.android.ugc.aweme.homepage.touch.MsgReachGlobalContext, X.0cZy, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static void LJJIIJZLJL(AbstractC1021500ca1 abstractC1021500ca1, long j, C967120bAJ c967120bAJ, C1013470cN4 c1013470cN4) {
        C1021720caN c1021720caNLIZIZ;
        AbstractC1021500ca1 trigger = abstractC1021500ca1;
        if (c967120bAJ == null || !MsgReachDelayRequestBubbleConfig.LIZIZ()) {
            return;
        }
        if (trigger instanceof C1021680caJ) {
            trigger = ((C1021680caJ) trigger).LIZJ;
        }
        if (c967120bAJ.LIZ() > 0) {
            int iLIZIZ = c967120bAJ.LIZIZ();
            DelayRequestType delayRequestType = DelayRequestType.FROM_SERVER;
            if (iLIZIZ == delayRequestType.getType()) {
                DelayRequestBubbleManager.LIZ.LIZ(trigger, j, null, c967120bAJ.LIZ(), c1013470cN4, delayRequestType);
                return;
            }
        }
        if (c967120bAJ.LIZIZ() != 0) {
            return;
        }
        DelayRequestBubbleManager delayRequestBubbleManager = DelayRequestBubbleManager.LIZ;
        Intrinsics.checkNotNullParameter(trigger, "trigger");
        DelayRequestBubbleHandler delayRequestBubbleHandler = DelayRequestBubbleManager.LIZIZ;
        if (delayRequestBubbleHandler == null || (c1021720caNLIZIZ = delayRequestBubbleHandler.LIZIZ(trigger)) == null) {
            return;
        }
        delayRequestBubbleHandler.LJFF(c1021720caNLIZIZ);
    }

    public static Pair LJJIII(AbstractC1021500ca1 trigger, C1013470cN4 c1013470cN4, C1013470cN4 c1013470cN42, Set set, Set set2, Set set3) {
        boolean z;
        ArrayList arrayList;
        String strJoinToString$default;
        List<C1005970cAy> list;
        List<C1005970cAy> list2;
        String strJoinToString$default2;
        List<C1005970cAy> list3;
        List<C1005970cAy> list4;
        if (c1013470cN4 != null && (list4 = c1013470cN4.LIZ) != null && (!list4.isEmpty())) {
            z = true;
        } else {
            z = false;
        }
        String string = null;
        if (z && (c1013470cN42 == null || (list3 = c1013470cN42.LIZ) == null || list3.isEmpty())) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("no valid scenes in ");
            List<C1005970cAy> list5 = c1013470cN4.LIZ;
            if (list5 != null) {
                strJoinToString$default2 = CollectionsKt___CollectionsKt.joinToString$default(list5, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
            } else {
                strJoinToString$default2 = null;
            }
            sb.append(strJoinToString$default2);
            String strRelease = StringBuilderCache.release(sb);
            String strLIZ = trigger.LIZ();
            List<C1005970cAy> list6 = c1013470cN4.LIZ;
            if (list6 != null) {
                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list6, 10));
                Iterator<T> it = list6.iterator();
                while (it.hasNext()) {
                    arrayList2.add(((C1005970cAy) it.next()).LIZ());
                }
                string = arrayList2.toString();
            }
            MsgReachMobHelper.LJ(1, strLIZ, string, true);
            return TuplesKt.to(Boolean.TRUE, strRelease);
        }
        if (c1013470cN4 == null || (list2 = c1013470cN4.LIZ) == null || list2.isEmpty()) {
            if (!set3.isEmpty()) {
                ArrayList arrayList3 = new ArrayList();
                for (Object obj : set2) {
                    if (set3.contains(obj)) {
                        arrayList3.add(obj);
                    }
                }
                arrayList = new ArrayList();
                Iterator it2 = arrayList3.iterator();
                while (it2.hasNext()) {
                    Object next = it2.next();
                    if (!set.contains(next)) {
                        arrayList.add(next);
                    }
                }
            } else {
                arrayList = new ArrayList();
                for (Object obj2 : set2) {
                    if (!set.contains(obj2)) {
                        arrayList.add(obj2);
                    }
                }
            }
            if (arrayList.isEmpty()) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("no valid scenes found (recall: ");
                sb2.append(CollectionsKt___CollectionsKt.joinToString$default(set3, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
                sb2.append(", excluded: ");
                string = null;
                boolean z2 = false;
                sb2.append(CollectionsKt___CollectionsKt.joinToString$default(set, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
                sb2.append(')');
                String strRelease2 = StringBuilderCache.release(sb2);
                C01JQ c01jq = MsgReachBlockRequestByAllScenesExp.LIZ;
                Intrinsics.checkNotNullParameter(trigger, "trigger");
                Lazy lazy = MsgReachBlockRequestByAllScenesExp.LIZIZ;
                if (((C01JQ) lazy.getValue()).LIZ() && !((C01JQ) lazy.getValue()).LIZIZ().contains(trigger.LIZ())) {
                    z2 = true;
                }
                String strLIZ2 = trigger.LIZ();
                if (c1013470cN4 != null && (list = c1013470cN4.LIZ) != null) {
                    strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(list, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
                } else {
                    strJoinToString$default = null;
                }
                MsgReachMobHelper.LJ(2, strLIZ2, strJoinToString$default, z2);
                if (z2) {
                    return TuplesKt.to(Boolean.TRUE, strRelease2);
                }
            }
        }
        return TuplesKt.to(Boolean.FALSE, string);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Path cross not found for [B:16:0x0086, B:67:0x017a], limit reached: 139 */
    /* JADX WARN: Path cross not found for [B:37:0x00e3, B:33:0x00db], limit reached: 139 */
    /* JADX WARN: Path cross not found for [B:67:0x017a, B:16:0x0086], limit reached: 139 */
    /* JADX WARN: Path cross not found for [B:76:0x01e4, B:87:0x0207], limit reached: 139 */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0252  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x03b3  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01ca  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:121:0x0359 -> B:13:0x0076). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:87:0x0207 -> B:14:0x0078). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJIILIIL(X.AbstractC1021500ca1 r33, java.lang.String r34, X.C1013470cN4 r35, java.util.Collection<java.lang.String> r36, java.util.Set<java.lang.String> r37, com.ss.android.ugc.aweme.homepage.touch.MsgReachGlobalContext r38, kotlin.coroutines.Continuation<? super java.util.List<X.C968720bCt>> r39) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 970
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.homepage.touch.MsgReachFetcher.LJIILIIL(X.0ca1, java.lang.String, X.0cN4, java.util.Collection, java.util.Set, com.ss.android.ugc.aweme.homepage.touch.MsgReachGlobalContext, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x026f  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0285  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x02cf  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x02fc  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0369  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0377  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x03fc  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0400  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0436  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0348 A[EDGE_INSN: B:179:0x0348->B:134:0x0348 BREAK  A[LOOP:3: B:115:0x02f4->B:182:0x02f4], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0149 A[LOOP:0: B:56:0x0143->B:58:0x0149, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x01f2  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x020d  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0231  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0239  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x023f  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0245  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0269  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x026c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZIZ(X.AbstractC1021500ca1 r39, java.lang.String r40, X.C1013470cN4 r41, java.util.Collection<java.lang.String> r42, java.util.Set<java.lang.String> r43, com.ss.android.ugc.aweme.homepage.touch.MsgReachGlobalContext r44, kotlin.coroutines.Continuation<? super X.C1013460cN3> r45) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 1118
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.homepage.touch.MsgReachFetcher.LIZIZ(X.0ca1, java.lang.String, X.0cN4, java.util.Collection, java.util.Set, com.ss.android.ugc.aweme.homepage.touch.MsgReachGlobalContext, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
