package com.bytedance.minigame.merge.app.miniapp.business.autotest.contextservice;

import X.C0J9U;
import X.C0JTV;
import X.C406070FpK;
import X.C484670Iso;
import android.content.Intent;
import android.os.Looper;
import android.os.SystemClock;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.bdptask.BdpHandler;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.bdp.bdpbase.util.IOUtils;
import com.bytedance.bdp.bdpbase.util.MglStorageUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.minigame.merge.app.miniapp.base.helper.MiniAppSchemaParseHelper;
import com.bytedance.minigame.merge.appbase.base.thread.HandlerThreadUtil;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapphost.AppBrandLogger;
import com.tt.miniapphost.AppbrandHostConstants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS362S0000000_9;
import kotlin.jvm.internal.ALambdaS21S2000000_9;
import kotlin.jvm.internal.ALambdaS60S1000000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public class AutoTestManager extends ContextService<C484670Iso> {
    public static final Companion Companion;
    public static final Map<String, Function1<Map<String, ? extends List<C406070FpK>>, Object>> DEFAULT_CALCULATORS;
    public static final Function1<Map<String, ? extends List<C406070FpK>>, Object> isPreloadCalculator;
    public static final Function1<Map<String, ? extends List<C406070FpK>>, Object> pageFrameWaitDurationCalculator;
    public static final Function1<Map<String, ? extends List<C406070FpK>>, Object> path2DomReadyCalculator;
    public static final Function1<Map<String, ? extends List<C406070FpK>>, Object> pathFrameWaitDurationCalculator;
    public static final Function1<Map<String, ? extends List<C406070FpK>>, Object> readMainPageFrameCalculator;
    public static final Function1<Map<String, ? extends List<C406070FpK>>, Object> readPathFrameCalculator;
    public static final Function1<Map<String, ? extends List<C406070FpK>>, Object> readSubPageFrameCalculator;
    public static final Function1<Map<String, ? extends List<C406070FpK>>, Object> webviewEvalMainPageFrameJs;
    public static final Function1<Map<String, ? extends List<C406070FpK>>, Object> webviewEvalPathFrameJs;
    public boolean isEnableTrace;
    public boolean isFinish;
    public LinkedHashMap<String, Function1<Map<String, ? extends List<C406070FpK>>, Object>> mCalculatorList;
    public ArrayList<C406070FpK> mEventList;
    public BdpHandler mHandler;

    public final void addEvent(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        addEvent$default(this, id, 0L, 2, null);
    }

    public final void addEventWithValue(String id, Object value) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(value, "value");
        addEventWithValue$default(this, id, value, 0L, 4, null);
    }

    public final void onAppCreated() {
    }

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
    }

    public static final class Companion {
        public final Function1<Map<String, ? extends List<C406070FpK>>, Object> evalAppServiceTimeCalculator() {
            return AFLambdaS362S0000000_9.get$arr$(26);
        }

        public final Function1<Map<String, ? extends List<C406070FpK>>, Object> evalFinish2StopAppServiceWaitCalculator() {
            return AFLambdaS362S0000000_9.get$arr$(27);
        }

        public final Function1<Map<String, ? extends List<C406070FpK>>, Object> start2EvalAppServiceWaitCalculator() {
            return AFLambdaS362S0000000_9.get$arr$(35);
        }

        public final Function1<Map<String, ? extends List<C406070FpK>>, Object> v8AppServiceCalculator() {
            return AFLambdaS362S0000000_9.get$arr$(36);
        }

        public final Function1<Map<String, ? extends List<C406070FpK>>, Object> v8FirstServiceCalculator() {
            return AFLambdaS362S0000000_9.get$arr$(37);
        }

        public final Function1<Map<String, ? extends List<C406070FpK>>, Object> timestampSumCalculator(String str) {
            return new ALambdaS60S1000000_9(str, 2);
        }

        public final Function1<Map<String, ? extends List<C406070FpK>>, Object> firstValueCalculator(String id) {
            Intrinsics.checkNotNullParameter(id, "id");
            return new ALambdaS60S1000000_9(id, 1);
        }

        public static final boolean v8FirstServiceCalculator$isPathServiceJs(String str) {
            if (!StringsKt__StringsJVMKt.endsWith$default(str, "-service.js", false, 2, null) || Intrinsics.areEqual(str, "app-service.js")) {
                return false;
            }
            return true;
        }

        public final Function1<Map<String, ? extends List<C406070FpK>>, Object> intervalCalculator(String str, String str2) {
            return new ALambdaS21S2000000_9(str, str2, 1);
        }

        public final long searchWebviewEvalJsTimestamp(Map<String, ? extends List<C406070FpK>> map, String str, Function1<? super String, Boolean> function1) {
            String strOptString;
            JSONObject jSONObjectOptJSONObject;
            Long lValueOf;
            List<C406070FpK> list = map.get("reportTimelinePoints");
            if (list != null) {
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    try {
                        Object obj = ((C406070FpK) it.next()).LIZJ;
                        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.String");
                        JSONArray jSONArray = new JSONArray((String) obj);
                        int length = jSONArray.length();
                        if (length >= 0) {
                            int i = 0;
                            while (true) {
                                JSONObject jSONObjectOptJSONObject2 = jSONArray.optJSONObject(i);
                                String strOptString2 = null;
                                if (jSONObjectOptJSONObject2 != null) {
                                    strOptString = jSONObjectOptJSONObject2.optString("name");
                                    jSONObjectOptJSONObject = jSONObjectOptJSONObject2.optJSONObject(MiPushMessage.KEY_EXTRA);
                                    lValueOf = Long.valueOf(jSONObjectOptJSONObject2.optLong("timestamp"));
                                } else {
                                    strOptString = null;
                                    jSONObjectOptJSONObject = null;
                                    lValueOf = null;
                                }
                                if (jSONObjectOptJSONObject != null) {
                                    strOptString2 = jSONObjectOptJSONObject.optString("file_path");
                                }
                                if (Intrinsics.areEqual(str, strOptString) && lValueOf != null && strOptString2 != null && function1.invoke(strOptString2).booleanValue()) {
                                    return lValueOf.longValue();
                                }
                                if (i != length) {
                                    i++;
                                }
                            }
                        } else {
                            continue;
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.mi.me.ap.m.bu.aut1.con8.aut44", "seawebeva3jstim3", "java/lang/Exception", ProfileManager.VERSION);
                        BdpLogger.e("AutoTestManager", "searchWebviewEvalJsTimestamp", e);
                    }
                }
                return -1L;
            }
            return -1L;
        }
    }

    public final void endAutoTest() {
        BdpHandler bdpHandler;
        if (!this.isFinish && this.isEnableTrace && (bdpHandler = this.mHandler) != null) {
            bdpHandler.post(new Runnable() { // from class: com.bytedance.minigame.merge.app.miniapp.business.autotest.contextservice.AutoTestManager.endAutoTest.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    LinkedHashMap<String, Function1<Map<String, ? extends List<C406070FpK>>, Object>> linkedHashMap;
                    AutoTestManager autoTestManager = AutoTestManager.this;
                    if (!autoTestManager.isFinish) {
                        autoTestManager.isFinish = true;
                        BdpLogger.d("AutoTestManager", "endAutoTest");
                        AutoTestManager autoTestManager2 = AutoTestManager.this;
                        ArrayList<C406070FpK> arrayList = autoTestManager2.mEventList;
                        if (arrayList != null && (linkedHashMap = autoTestManager2.mCalculatorList) != null) {
                            final C484670Iso context = autoTestManager2.getAppContext();
                            Intrinsics.checkNotNullParameter(context, "context");
                            JSONObject jSONObject = new JSONObject();
                            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                            Iterator<C406070FpK> it = arrayList.iterator();
                            while (it.hasNext()) {
                                C406070FpK next = it.next();
                                AppBrandLogger.d("AutoTestReport", next);
                                List linkedList = (List) linkedHashMap2.get(next.LIZ);
                                if (linkedList == null) {
                                    linkedList = new LinkedList();
                                }
                                linkedList.add(next);
                                linkedHashMap2.put(next.LIZ, linkedList);
                            }
                            JSONObject jSONObject2 = new JSONObject();
                            for (Map.Entry<String, Function1<Map<String, ? extends List<C406070FpK>>, Object>> entry : linkedHashMap.entrySet()) {
                                jSONObject2.put(entry.getKey(), entry.getValue().invoke(linkedHashMap2));
                            }
                            jSONObject.put("calculator", jSONObject2);
                            JSONArray jSONArray = new JSONArray();
                            Iterator<C406070FpK> it2 = arrayList.iterator();
                            while (it2.hasNext()) {
                                C406070FpK next2 = it2.next();
                                next2.getClass();
                                JSONObject jSONObject3 = new JSONObject();
                                jSONObject3.put("id", next2.LIZ);
                                jSONObject3.put("timestamp", next2.LIZIZ);
                                jSONObject3.put("value", next2.LIZJ);
                                jSONArray.put(jSONObject3);
                            }
                            jSONObject.put("event", jSONArray);
                            AppBrandLogger.d("AutoTestReport", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                            final Intent intent = new Intent("com.minigame.merge.miniapp.autotest");
                            String absolutePath = new File(MglStorageUtils.getExtCacheDir(context.getApplicationContext(), null), "autotest.json").getAbsolutePath();
                            IOUtils.writeStringToFile(absolutePath, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject), "utf-8");
                            intent.putExtra(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, absolutePath);
                            C0J9U.LIZJ(new Runnable() { // from class: X.0G7y
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    context.getApplicationContext().sendBroadcast(intent);
                                }
                            }, 2000L);
                        }
                    }
                }
            });
        }
    }

    private final void initManager() {
        this.mEventList = new ArrayList<>();
        this.mCalculatorList = new LinkedHashMap<>(DEFAULT_CALCULATORS);
        Looper looper = HandlerThreadUtil.getBackgroundHandlerThread().getLooper();
        Intrinsics.checkNotNullExpressionValue(looper, "getBackgroundHandlerThread().looper");
        BdpHandler bdpHandler = new BdpHandler(looper);
        QmiHandler.setName2(bdpHandler, "AutoTestManager_initManager_mHandler");
        this.mHandler = bdpHandler;
    }

    public final void onAppInfoInited() {
        boolean z;
        BdpHandler bdpHandler;
        if (C0JTV.LIZIZ() && MiniAppSchemaParseHelper.INSTANCE.isAutoTest(getAppContext().e.getSchemeInfo())) {
            z = true;
        } else {
            z = false;
        }
        this.isEnableTrace = z;
        if (!z && (bdpHandler = this.mHandler) != null) {
            bdpHandler.post(new Runnable() { // from class: com.bytedance.minigame.merge.app.miniapp.business.autotest.contextservice.AutoTestManager.onAppInfoInited.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    BdpLogger.d("AutoTestManager", "clear auto test event");
                    ArrayList<C406070FpK> arrayList = AutoTestManager.this.mEventList;
                    if (arrayList != null) {
                        arrayList.clear();
                    }
                }
            });
        }
    }

    static {
        Companion companion = new Companion();
        Companion = companion;
        AFLambdaS362S0000000_9 aFLambdaS362S0000000_9 = AFLambdaS362S0000000_9.get$arr$(32);
        readMainPageFrameCalculator = aFLambdaS362S0000000_9;
        AFLambdaS362S0000000_9 aFLambdaS362S0000000_92 = AFLambdaS362S0000000_9.get$arr$(34);
        readSubPageFrameCalculator = aFLambdaS362S0000000_92;
        AFLambdaS362S0000000_9 aFLambdaS362S0000000_93 = AFLambdaS362S0000000_9.get$arr$(29);
        pageFrameWaitDurationCalculator = aFLambdaS362S0000000_93;
        webviewEvalMainPageFrameJs = AFLambdaS362S0000000_9.get$arr$(40);
        AFLambdaS362S0000000_9 aFLambdaS362S0000000_94 = AFLambdaS362S0000000_9.get$arr$(33);
        readPathFrameCalculator = aFLambdaS362S0000000_94;
        AFLambdaS362S0000000_9 aFLambdaS362S0000000_95 = AFLambdaS362S0000000_9.get$arr$(31);
        pathFrameWaitDurationCalculator = aFLambdaS362S0000000_95;
        webviewEvalPathFrameJs = AFLambdaS362S0000000_9.get$arr$(43);
        AFLambdaS362S0000000_9 aFLambdaS362S0000000_96 = AFLambdaS362S0000000_9.get$arr$(30);
        path2DomReadyCalculator = aFLambdaS362S0000000_96;
        AFLambdaS362S0000000_9 aFLambdaS362S0000000_97 = AFLambdaS362S0000000_9.get$arr$(28);
        isPreloadCalculator = aFLambdaS362S0000000_97;
        DEFAULT_CALCULATORS = MapsKt__MapsKt.mapOf(TuplesKt.to("appId", companion.firstValueCalculator("appId")), TuplesKt.to("startLaunchFrom", companion.firstValueCalculator("startLaunchFrom")), TuplesKt.to("isMetaExist", companion.firstValueCalculator("isMetaExist")), TuplesKt.to("isPreloaded", aFLambdaS362S0000000_97), TuplesKt.to("pkgType", companion.firstValueCalculator("finishDownloadPkgs")), TuplesKt.to("jsRuntimeReady-startLaunch", companion.intervalCalculator("startLaunchTime", "JsRuntimeLoaded")), TuplesKt.to("pageFrameHtmlReady-startLaunch", companion.intervalCalculator("startLaunchTime", "onPageFrameHtmlReady")), TuplesKt.to("parseOpenSchema", companion.intervalCalculator("startActivityTime", "startLaunchTime")), TuplesKt.to("miniViewLaunchDuration", companion.intervalCalculator("afterLaunchMiniAppView", "beforeLaunchMiniAppView")), TuplesKt.to("miniViewBindDuration", companion.intervalCalculator("afterBindMiniAppView", "beforeBindMiniAppView")), TuplesKt.to("startLaunchDuration", companion.intervalCalculator("startLaunchEnd", "startLaunchBegin")), TuplesKt.to("beforeRequestMeta", companion.intervalCalculator("startRequestMeta", "startLaunchTime")), TuplesKt.to("requestMeta", companion.intervalCalculator("requestAppInfoSuccess", "startRequestMeta")), TuplesKt.to("requestMetaSuccess-startDownload", companion.intervalCalculator("startDownloadPkgs", "requestAppInfoSuccess")), TuplesKt.to("beforeDownload", companion.intervalCalculator("startDownloadPkgs", "startLaunchTime")), TuplesKt.to("pkgHeaderDuration", companion.intervalCalculator("mainPkgHeaderSuccess", "startDownloadPkgs")), TuplesKt.to("pkgsDownloadDuration", companion.intervalCalculator("finishDownloadPkgs", "startDownloadPkgs")), TuplesKt.to("loadAppConfig", companion.intervalCalculator("loadAppConfigEnd", "loadAppConfigBegin")), TuplesKt.to("pkgHeaderSuccess-startAppService", companion.intervalCalculator("startAppService", "mainPkgHeaderSuccess")), TuplesKt.to("beforeSendPageFrame", companion.intervalCalculator("sendLoadPageFrame", "startLaunchTime")), TuplesKt.to("mainPkgReadPageFrame", aFLambdaS362S0000000_9), TuplesKt.to("subPkgReadPageFrame", aFLambdaS362S0000000_92), TuplesKt.to("pageFrameWait", aFLambdaS362S0000000_93), TuplesKt.to("sendPageFrame-sendPathFrame", companion.intervalCalculator("sendLoadPathFrame", "sendLoadPageFrame")), TuplesKt.to("beforeSendPathFrame", companion.intervalCalculator("sendLoadPathFrame", "startLaunchTime")), TuplesKt.to("readPathFrame", aFLambdaS362S0000000_94), TuplesKt.to("pathFrameWait", aFLambdaS362S0000000_95), TuplesKt.to("beforeAppService", companion.intervalCalculator("startAppService", "startLaunchTime")), TuplesKt.to("appServiceTime", companion.intervalCalculator("finishAppService", "startAppService")), TuplesKt.to("evalAppServiceTime", companion.evalAppServiceTimeCalculator()), TuplesKt.to("startAppService-evalAppService", companion.start2EvalAppServiceWaitCalculator()), TuplesKt.to("evalAppServiceSuccess-stopAppService", companion.evalFinish2StopAppServiceWaitCalculator()), TuplesKt.to("v8LoadFirstServiceTime", companion.v8FirstServiceCalculator()), TuplesKt.to("v8LoadAppServiceTime", companion.v8AppServiceCalculator()), TuplesKt.to("startAppService-sendAppRoute", companion.intervalCalculator("sendAppRoute", "startAppService")), TuplesKt.to("finishAppService-sendAppRoute", companion.intervalCalculator("sendAppRoute", "finishAppService")), TuplesKt.to("jsBridgeOnDocReady-sendAppRoute", companion.intervalCalculator("sendAppRoute", "JsBridgeDocumentReady")), TuplesKt.to("sendAppRoute-loadMainJsSuccess", companion.intervalCalculator("loadMainJsSuccess", "sendAppRoute")), TuplesKt.to("JsBridgeDocumentReady-loadMainJsSuccess", companion.intervalCalculator("loadMainJsSuccess", "JsBridgeDocumentReady")), TuplesKt.to("beforeAppRoute", companion.intervalCalculator("sendAppRoute", "startLaunchTime")), TuplesKt.to("afterAppRoute", companion.intervalCalculator("stopLaunchTime", "sendAppRoute")), TuplesKt.to("loadFileSync", companion.timestampSumCalculator("loadFileSync")), TuplesKt.to("sendAppRoute-addEvalInitData", companion.intervalCalculator("addEvalInitData", "sendAppRoute")), TuplesKt.to("addEvalInitData-realEvalInitData", companion.intervalCalculator("realEvalInitData", "addEvalInitData")), TuplesKt.to("realEvalInitData-domReady", companion.intervalCalculator("stopLaunchTime", "realEvalInitData")), TuplesKt.to("jsCoreReady-EnvReady", companion.intervalCalculator("onEnvironmentReady", "onJsCoreReady")), TuplesKt.to("webviewReady-EnvReady", companion.intervalCalculator("onEnvironmentReady", "onWebviewReady")), TuplesKt.to("realEvalPublish-DomReady", companion.intervalCalculator("stopLaunchTime", "realEvalInitData")), TuplesKt.to("pathFrameReadFinish-DomReady", aFLambdaS362S0000000_96), TuplesKt.to("jsInvokeDuration", companion.timestampSumCalculator("JsBridgeInvoke")), TuplesKt.to("jsCallDuration", companion.timestampSumCalculator("JsBridgeCall")), TuplesKt.to("totalLaunchTime", companion.intervalCalculator("stopLaunchTime", "startLaunchTime")), TuplesKt.to("failedMsg", companion.firstValueCalculator("miniProcessFail")));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AutoTestManager(C484670Iso context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.isEnableTrace = C0JTV.LIZIZ();
    }

    public final void addCalculator(final String name, final Function1<? super Map<String, ? extends List<C406070FpK>>, ? extends Object> calculator) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(calculator, "calculator");
        if (!this.isFinish && this.isEnableTrace) {
            if (this.mHandler == null) {
                initManager();
            }
            BdpHandler bdpHandler = this.mHandler;
            if (bdpHandler != null) {
                bdpHandler.post(new Runnable() { // from class: com.bytedance.minigame.merge.app.miniapp.business.autotest.contextservice.AutoTestManager.addCalculator.1
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        LinkedHashMap<String, Function1<Map<String, ? extends List<C406070FpK>>, Object>> linkedHashMap = AutoTestManager.this.mCalculatorList;
                        if (linkedHashMap != null) {
                            linkedHashMap.put(name, calculator);
                        }
                    }
                });
            }
        }
    }

    public final void addEvent(final String id, final long j) {
        Intrinsics.checkNotNullParameter(id, "id");
        if (!this.isFinish && this.isEnableTrace) {
            BdpLogger.i("AutoTestManager", id, Long.valueOf(j));
            if (this.mHandler == null) {
                initManager();
            }
            BdpHandler bdpHandler = this.mHandler;
            if (bdpHandler != null) {
                bdpHandler.post(new Runnable() { // from class: com.bytedance.minigame.merge.app.miniapp.business.autotest.contextservice.AutoTestManager.addEvent.1
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        ArrayList<C406070FpK> arrayList;
                        AutoTestManager autoTestManager = AutoTestManager.this;
                        if (!autoTestManager.isFinish && (arrayList = autoTestManager.mEventList) != null) {
                            arrayList.add(new C406070FpK(j, null, id));
                        }
                    }
                });
            }
        }
    }

    public final void addEventWithValue(final String id, final Object value, final long j) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(value, "value");
        if (!this.isFinish && this.isEnableTrace) {
            BdpLogger.i("AutoTestManager", id, value, Long.valueOf(j));
            if (this.mHandler == null) {
                initManager();
            }
            BdpHandler bdpHandler = this.mHandler;
            if (bdpHandler != null) {
                bdpHandler.post(new Runnable() { // from class: com.bytedance.minigame.merge.app.miniapp.business.autotest.contextservice.AutoTestManager.addEventWithValue.1
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        ArrayList<C406070FpK> arrayList;
                        AutoTestManager autoTestManager = AutoTestManager.this;
                        if (!autoTestManager.isFinish && (arrayList = autoTestManager.mEventList) != null) {
                            arrayList.add(new C406070FpK(j, value, id));
                        }
                    }
                });
            }
        }
    }

    public static /* synthetic */ void addEvent$default(AutoTestManager autoTestManager, String str, long j, int i, Object obj) {
        if (obj == null) {
            if ((i & 2) != 0) {
                j = SystemClock.elapsedRealtime();
            }
            autoTestManager.addEvent(str, j);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addEvent");
    }

    public static /* synthetic */ void addEventWithValue$default(AutoTestManager autoTestManager, String str, Object obj, long j, int i, Object obj2) {
        if (obj2 == null) {
            if ((i & 4) != 0) {
                j = SystemClock.elapsedRealtime();
            }
            autoTestManager.addEventWithValue(str, obj, j);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addEventWithValue");
    }
}
