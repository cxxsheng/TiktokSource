package com.bytedance.ies.bullet.lynx.bridge;

import X.C1506160pBj;
import X.C1517160pTT;
import X.C541660L6b;
import X.InterfaceC1506120pBf;
import Y.ACallableS16S0100100_31;
import Y.ACallableS29S1200000_31;
import Y.AObjectS124S0000000_31;
import android.content.Context;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.monitorV2.entity.JsbErrorData;
import com.bytedance.android.monitorV2.entity.JsbInfoData;
import com.bytedance.android.monitorV2.lynx.LynxViewMonitor;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.BulletContext;
import com.bytedance.ies.bullet.core.kit.bridge.BridgeRegistry;
import com.bytedance.ies.bullet.core.kit.bridge.IIDLGenericBridgeMethod;
import com.bytedance.ies.bullet.lynx.bridge.LynxBridgeModule;
import com.bytedance.ies.bullet.lynx.util.JsonConvertHelper;
import com.bytedance.ies.bullet.service.base.BulletLogger;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.service.base.IMonitorReportService;
import com.bytedance.ies.bullet.service.base.ITestService;
import com.bytedance.ies.bullet.service.base.ReportInfo;
import com.bytedance.ies.bullet.service.base.api.IServiceCenter;
import com.bytedance.ies.bullet.service.base.api.LogLevel;
import com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod;
import com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod;
import com.bytedance.ies.bullet.service.base.impl.ServiceCenter;
import com.bytedance.ies.bullet.service.base.settings.CommonConfig;
import com.bytedance.ies.bullet.service.base.settings.IBulletSettingsService;
import com.bytedance.ies.bullet.service.base.standard.StandardServiceManager;
import com.bytedance.ies.security.lancet.lynx.LynxBridgeHook;
import com.bytedance.ies.xbridge.BridgeDataConverterHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.jsbridge.Arguments;
import com.lynx.jsbridge.LynxMethod;
import com.lynx.jsbridge.LynxModule;
import com.lynx.react.bridge.Callback;
import com.lynx.react.bridge.JavaOnlyMap;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.react.bridge.WritableMap;
import com.lynx.tasm.LynxView;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Deprecated;
import kotlin.ReplaceWith;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS504S0200000_31;
import kotlin.jvm.internal.ALambdaS915S0100000_31;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

@Deprecated(message = "XBridge3.0 is ready, XBridge2.0's Lynx Bridge Module is not recommended to continue to use", replaceWith = @ReplaceWith(expression = "XBridgeLynxModule", imports = {}))
/* loaded from: classes26.dex */
public final class LynxBridgeModule extends LynxModule {
    public static final Companion Companion = new Companion();
    public final BulletContext bulletContext;
    public boolean firstBridgeInit;
    public final ITestService testService;

    public static final class Companion {
    }

    public final InterfaceC1506120pBf getBridgeRegistry() {
        BulletContext bulletContext = this.bulletContext;
        if (bulletContext != null) {
            return bulletContext.getBridgeRegistry();
        }
        return null;
    }

    private final List<String> getBridgeAsyncExecuteList() {
        CommonConfig commonConfig;
        C541660L6b c541660L6bLJIIZILJ;
        List<String> listLIZIZ;
        IBulletSettingsService iBulletSettingsService = (IBulletSettingsService) StandardServiceManager.INSTANCE.get(IBulletSettingsService.class);
        if (iBulletSettingsService == null || (commonConfig = (CommonConfig) iBulletSettingsService.obtainSettings(CommonConfig.class)) == null || (c541660L6bLJIIZILJ = commonConfig.LJIIZILJ()) == null || (listLIZIZ = c541660L6bLJIIZILJ.LIZIZ()) == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return listLIZIZ;
    }

    private final int getBridgeExecuteStrategy() {
        CommonConfig commonConfig;
        C541660L6b c541660L6bLJIIZILJ;
        IBulletSettingsService iBulletSettingsService = (IBulletSettingsService) StandardServiceManager.INSTANCE.get(IBulletSettingsService.class);
        if (iBulletSettingsService != null && (commonConfig = (CommonConfig) iBulletSettingsService.obtainSettings(CommonConfig.class)) != null && (c541660L6bLJIIZILJ = commonConfig.LJIIZILJ()) != null) {
            return c541660L6bLJIIZILJ.LIZ();
        }
        return 0;
    }

    public final void doMonitorInitLog(long j) {
        Task.callInBackground(new ACallableS16S0100100_31(this, j, 1));
    }

    public final void onReady(C1517160pTT c1517160pTT, String str) {
        Task.callInBackground(new ACallableS29S1200000_31(this, str, c1517160pTT, 6));
    }

    private final ReadableMap optMap(ReadableMap readableMap, String str) {
        ReadableMap javaOnlyMap;
        try {
            if (readableMap.hasKey(str)) {
                javaOnlyMap = readableMap.getMap(str);
            } else {
                javaOnlyMap = new JavaOnlyMap();
            }
            Intrinsics.checkNotNullExpressionValue(javaOnlyMap, "{\n            if (this.h…e JavaOnlyMap()\n        }");
            return javaOnlyMap;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.bul.ly.br.lyn54", "optma", "java/lang/Exception", ProfileManager.VERSION);
            return new JavaOnlyMap();
        }
    }

    public final String composeErrorMessage(String message, int i) {
        Intrinsics.checkNotNullParameter(message, "message");
        try {
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject().putOpt("message", message).putOpt("code", Integer.valueOf(i)));
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "JSONObject()\n           …              .toString()");
            return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.bul.ly.br.lyn54", "com9erme", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return message;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LynxBridgeModule(Context context, Object param) {
        BulletContext bulletContext;
        String bid;
        super(context, param);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(param, "param");
        if (param instanceof BulletContext) {
            bulletContext = (BulletContext) param;
        } else {
            bulletContext = null;
        }
        this.bulletContext = bulletContext;
        this.testService = (ITestService) ServiceCenter.Companion.instance().get((bulletContext == null || (bid = bulletContext.getBid()) == null) ? "default_bid" : bid, ITestService.class);
        AObjectS124S0000000_31 aObjectS124S0000000_31 = new AObjectS124S0000000_31(0);
        BridgeDataConverterHolder.Strategy strategy = BridgeDataConverterHolder.Strategy.IGNORE;
        Intrinsics.checkNotNullParameter(strategy, "strategy");
        int i = C1506160pBj.LIZ[strategy.ordinal()];
        if (i != 1) {
            if (i == 2) {
                Map<String, Function1<Object, JSONObject>> map = BridgeDataConverterHolder.LIZJ;
                if (!map.containsKey("LYNX")) {
                    map.put("LYNX", aObjectS124S0000000_31);
                    return;
                }
                return;
            }
            return;
        }
        BridgeDataConverterHolder.LIZJ.put("LYNX", aObjectS124S0000000_31);
    }

    public final int getExecuteThread(String func, ReadableMap params) {
        Intrinsics.checkNotNullParameter(func, "func");
        Intrinsics.checkNotNullParameter(params, "params");
        InterfaceC1506120pBf bridgeRegistry = getBridgeRegistry();
        Intrinsics.checkNotNull(bridgeRegistry, "null cannot be cast to non-null type com.bytedance.ies.bullet.core.kit.bridge.BridgeRegistry");
        if (!((BridgeRegistry) bridgeRegistry).h) {
            BulletLogger bulletLogger = BulletLogger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(func);
            sb.append(" use main thread");
            bulletLogger.printLog(StringBuilderCache.release(sb), LogLevel.D, "XLynxKit");
            return 0;
        }
        if (params.hasKey("data")) {
            params = optMap(params, "data");
        }
        if (params.hasKey("useUIThread")) {
            return !params.getBoolean("useUIThread") ? 1 : 0;
        }
        int bridgeExecuteStrategy = getBridgeExecuteStrategy();
        if (bridgeExecuteStrategy == 0 || !getBridgeAsyncExecuteList().contains(func) || (bridgeExecuteStrategy != 1 && bridgeExecuteStrategy != 2)) {
            return 0;
        }
        return bridgeExecuteStrategy;
    }

    @LynxMethod
    public final void call(String func, ReadableMap params, Callback callback) {
        LynxBridgeHook lynxBridgeHook = LynxBridgeHook.INSTANCE;
        if (lynxBridgeHook.hookParams(this.mContext, new String[]{"com/bytedance/ies/bullet/lynx/bridge/LynxBridgeModule", "call", "(Ljava/lang/String;Lcom/lynx/react/bridge/ReadableMap;Lcom/lynx/react/bridge/Callback;)V"}, func, params, callback)) {
            return;
        }
        Intrinsics.checkNotNullParameter(func, "func");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (TextUtils.isEmpty(func)) {
            lynxBridgeHook.hookReturn(null);
            return;
        }
        if (getBridgeRegistry() == null) {
            BulletLogger.INSTANCE.printLog("bridgeRegistry is null", LogLevel.E, "XLynxKit");
            lynxBridgeHook.hookReturn(null);
            return;
        }
        InterfaceC1506120pBf bridgeRegistry = getBridgeRegistry();
        Intrinsics.checkNotNull(bridgeRegistry);
        if (bridgeRegistry.hasReleased()) {
            BulletLogger.INSTANCE.printLog("bridgeRegistry is released", LogLevel.E, "XLynxKit");
            lynxBridgeHook.hookReturn(null);
            return;
        }
        InterfaceC1506120pBf bridgeRegistry2 = getBridgeRegistry();
        Intrinsics.checkNotNull(bridgeRegistry2, "null cannot be cast to non-null type com.bytedance.ies.bullet.core.kit.bridge.BridgeRegistry");
        if (!((BridgeRegistry) bridgeRegistry2).h && !this.firstBridgeInit) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            this.firstBridgeInit = true;
            BulletLogger.INSTANCE.printLog("init bridge", LogLevel.D, "XLynxKit");
            Task.call(new ACallableS16S0100100_31(this, jElapsedRealtime, 0), Task.UI_THREAD_EXECUTOR);
        }
        C1517160pTT c1517160pTT = new C1517160pTT();
        long jCurrentTimeMillis = System.currentTimeMillis();
        c1517160pTT.LIZ = jCurrentTimeMillis;
        c1517160pTT.LIZIZ = jCurrentTimeMillis;
        int executeThread = getExecuteThread(func, params);
        Callable<?> executeTask = getExecuteTask(func, params, callback, executeThread, c1517160pTT);
        if (executeThread != 0) {
            if (executeThread != 1) {
                if (executeThread == 2) {
                    Task.call(executeTask);
                }
            } else {
                Task.callInBackground(executeTask);
            }
        } else {
            Task.call(executeTask, Task.UI_THREAD_EXECUTOR);
        }
        lynxBridgeHook.hookReturn(null);
    }

    private final Callable<?> getExecuteTask(final String str, final ReadableMap readableMap, final Callback callback, final int i, final C1517160pTT c1517160pTT) {
        return new Callable() { // from class: X.0pTR
            @Override // java.util.concurrent.Callable
            public final Object call() throws JSONException {
                View viewRealView;
                IGenericBridgeMethod iGenericBridgeMethodOt;
                long j;
                IKitViewService viewService;
                BulletLogger bulletLogger = BulletLogger.INSTANCE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str);
                sb.append(" execute in ");
                sb.append(ThreadMethodProxy.currentThread().getName());
                bulletLogger.printLog(StringBuilderCache.release(sb), LogLevel.D, "XLynxKit");
                LynxBridgeModule lynxBridgeModule = this;
                ITestService iTestService = lynxBridgeModule.testService;
                if (iTestService != null) {
                    String str2 = str;
                    int i2 = i;
                    C0UW2 c0uw2 = new C0UW2("BridgeTest");
                    BulletContext bulletContext = lynxBridgeModule.bulletContext;
                    if (bulletContext != null) {
                        bulletContext.getSessionId();
                    }
                    ((ConcurrentHashMap) c0uw2.LIZ).put("method", str2);
                    Map<String, Object> map = c0uw2.LIZ;
                    String name = ThreadMethodProxy.currentThread().getName();
                    Intrinsics.checkNotNullExpressionValue(name, "currentThread().name");
                    ((ConcurrentHashMap) map).put("thread", name);
                    ((ConcurrentHashMap) c0uw2.LIZ).put("strategy", String.valueOf(i2));
                    iTestService.onEvent(c0uw2);
                }
                final long jElapsedRealtime = SystemClock.elapsedRealtime();
                BulletContext bulletContext2 = this.bulletContext;
                if (bulletContext2 != null && (viewService = bulletContext2.getViewService()) != null) {
                    viewRealView = viewService.realView();
                } else {
                    viewRealView = null;
                }
                Intrinsics.checkNotNull(viewRealView, "null cannot be cast to non-null type com.lynx.tasm.LynxView");
                final LynxView lynxView = (LynxView) viewRealView;
                C1517160pTT c1517160pTT2 = c1517160pTT;
                c1517160pTT2.getClass();
                c1517160pTT2.LIZJ = System.currentTimeMillis();
                InterfaceC1506120pBf bridgeRegistry = this.getBridgeRegistry();
                if (bridgeRegistry != null) {
                    bridgeRegistry.Sc(new ALambdaS915S0100000_31(c1517160pTT, 74));
                }
                InterfaceC1506120pBf bridgeRegistry2 = this.getBridgeRegistry();
                if (bridgeRegistry2 != null && (iGenericBridgeMethodOt = bridgeRegistry2.ot(str)) != null && !(iGenericBridgeMethodOt instanceof IBridgeMethod)) {
                    IIDLGenericBridgeMethod iIDLGenericBridgeMethod = (IIDLGenericBridgeMethod) iGenericBridgeMethodOt;
                    Function2<Object, Class<?>, Object> function2ProvideTypeConverter = BridgeDataConverterHolder.provideTypeConverter(ReadableMap.class, Map.class);
                    Function2<Object, Class<?>, Object> function2ProvideTypeConverter2 = BridgeDataConverterHolder.provideTypeConverter(Map.class, ReadableMap.class);
                    iIDLGenericBridgeMethod.setLocalInputConverter(new ALambdaS504S0200000_31((Function2) function2ProvideTypeConverter, (Function2<Object, ? super Class<?>, ? extends Object>) iIDLGenericBridgeMethod, (IIDLGenericBridgeMethod<JSONObject, JSONObject>) 36));
                    iIDLGenericBridgeMethod.setLocalOutputConverter(new ALambdaS504S0200000_31((Function2) function2ProvideTypeConverter2, (Function2<Object, ? super Class<?>, ? extends Object>) iIDLGenericBridgeMethod, (IIDLGenericBridgeMethod<JSONObject, JSONObject>) 37));
                    try {
                        InterfaceC1506120pBf bridgeRegistry3 = this.getBridgeRegistry();
                        if (bridgeRegistry3 == null) {
                            return null;
                        }
                        final String str3 = str;
                        ReadableMap readableMap2 = readableMap;
                        final LynxBridgeModule lynxBridgeModule2 = this;
                        final C1517160pTT c1517160pTT3 = c1517160pTT;
                        final Callback callback2 = callback;
                        final int i3 = i;
                        j = jElapsedRealtime;
                        try {
                            bridgeRegistry3.PI(str3, readableMap2, new IIDLGenericBridgeMethod.ICallback<ReadableMap>(lynxBridgeModule2, c1517160pTT3, str3, callback2, jElapsedRealtime, i3, lynxView) { // from class: X.0pTV
                                public final C1517160pTT LIZ;
                                public final String LIZIZ;
                                public final Callback LIZJ;
                                public final long LIZLLL;
                                public final int LJ;
                                public final LynxView LJFF;
                                public final /* synthetic */ LynxBridgeModule LJI;

                                @Override // com.bytedance.ies.bullet.core.kit.bridge.IIDLGenericBridgeMethod.ICallback
                                public final void onComplete(ReadableMap data) {
                                    Intrinsics.checkNotNullParameter(data, "data");
                                    C1517160pTT.LIZIZ(this.LIZ);
                                    try {
                                        this.LIZJ.invoke(data);
                                    } catch (Throwable th) {
                                        CatcherTrace.reportThrowable(th, "c.b.ie.bul.ly.br.lyn31", "ocom10", "java/lang/Throwable", ProfileManager.VERSION);
                                        BulletLogger.INSTANCE.printReject(th, "onComplete", "XLynxKit");
                                    }
                                    C1517160pTT c1517160pTT4 = this.LIZ;
                                    LynxBridgeModule lynxBridgeModule3 = this.LJI;
                                    C1517160pTT.LIZJ(c1517160pTT4);
                                    c1517160pTT4.LJI = System.currentTimeMillis();
                                    lynxBridgeModule3.onReady(c1517160pTT4, this.LIZIZ);
                                    LynxView lynxView2 = this.LJFF;
                                    if (lynxView2 != null) {
                                        LynxViewMonitor instance = LynxViewMonitor.Companion.getINSTANCE();
                                        JsbInfoData jsbInfoData = new JsbInfoData();
                                        jsbInfoData.setBridgeName(this.LIZIZ);
                                        jsbInfoData.setStatusCode(0);
                                        jsbInfoData.setCostTime(SystemClock.elapsedRealtime() - jsbInfoData.getInvokeTime());
                                        instance.reportJsbInfo(lynxView2, jsbInfoData);
                                    }
                                    this.LJI.doMonitorLog(this.LIZIZ, "complete Lynx bridge success", this.LIZLLL, "xbridge", this.LJ, true, 0, null);
                                }

                                @Override // com.bytedance.ies.bullet.core.kit.bridge.IIDLGenericBridgeMethod.ICallback
                                public final void onError(int i4, String message) {
                                    Intrinsics.checkNotNullParameter(message, "message");
                                    C1517160pTT.LIZIZ(this.LIZ);
                                    WritableMap writableMapCreateMap = Arguments.createMap();
                                    writableMapCreateMap.putInt("code", i4);
                                    writableMapCreateMap.putString("message", message);
                                    this.LIZJ.invoke(writableMapCreateMap);
                                    C1517160pTT c1517160pTT4 = this.LIZ;
                                    LynxBridgeModule lynxBridgeModule3 = this.LJI;
                                    C1517160pTT.LIZJ(c1517160pTT4);
                                    c1517160pTT4.LJI = System.currentTimeMillis();
                                    lynxBridgeModule3.onReady(c1517160pTT4, this.LIZIZ);
                                    LynxView lynxView2 = this.LJFF;
                                    if (lynxView2 != null) {
                                        LynxBridgeModule lynxBridgeModule4 = this.LJI;
                                        LynxViewMonitor instance = LynxViewMonitor.Companion.getINSTANCE();
                                        JsbErrorData jsbErrorData = new JsbErrorData();
                                        jsbErrorData.setBridgeName(this.LIZIZ);
                                        jsbErrorData.setErrorCode(4);
                                        jsbErrorData.setErrorMessage(lynxBridgeModule4.composeErrorMessage(message, i4));
                                        instance.reportJsbError(lynxView2, jsbErrorData);
                                    }
                                    this.LJI.doMonitorLog(this.LIZIZ, "complete lynx bridge failed", this.LIZLLL, "xbridge", this.LJ, false, 4, this.LJI.composeErrorMessage(message, i4));
                                }

                                /* JADX WARN: Removed duplicated region for block: B:14:0x009c A[Catch: all -> 0x00a1, TRY_LEAVE, TryCatch #0 {all -> 0x00a1, blocks: (B:9:0x0078, B:11:0x007e, B:13:0x0098, B:14:0x009c), top: B:23:0x0078 }] */
                                @Override // com.bytedance.ies.bullet.core.kit.bridge.IIDLGenericBridgeMethod.ICallback
                                /*
                                    Code decompiled incorrectly, please refer to instructions dump.
                                    To view partially-correct add '--show-bad-code' argument
                                */
                                public final void onError(int r19, java.lang.String r20, com.lynx.react.bridge.ReadableMap r21) {
                                    /*
                                        Method dump skipped, instructions count: 256
                                        To view this dump add '--comments-level debug' option
                                    */
                                    throw new UnsupportedOperationException("Method not decompiled: X.C1517180pTV.onError(int, java.lang.String, java.lang.Object):void");
                                }

                                {
                                    Intrinsics.checkNotNullParameter(c1517160pTT3, "perfData");
                                    Intrinsics.checkNotNullParameter(str3, "func");
                                    Intrinsics.checkNotNullParameter(callback2, "callback");
                                    this.LIZ = c1517160pTT3;
                                    this.LIZIZ = str3;
                                    this.LIZJ = callback2;
                                    this.LIZLLL = jElapsedRealtime;
                                    this.LJ = i3;
                                    this.LJFF = lynxView;
                                }
                            }, new C1517150pTS(this, c1517160pTT, str, callback, jElapsedRealtime, i, lynxView));
                            return Unit.INSTANCE;
                        } catch (Throwable th) {
                            th = th;
                            CatcherTrace.reportThrowable(th, "c.b.ie.bul.ly.br.LynxBridgeModule$getExecuteTask$1", "cal", "java/lang/Throwable", ProfileManager.VERSION);
                            C1517160pTT.LIZIZ(c1517160pTT);
                            WritableMap writableMapCreateMap = Arguments.createMap();
                            writableMapCreateMap.putInt("code", 0);
                            writableMapCreateMap.putString("message", th.toString());
                            callback.invoke(writableMapCreateMap);
                            C1517160pTT c1517160pTT4 = c1517160pTT;
                            LynxBridgeModule lynxBridgeModule3 = this;
                            String str4 = str;
                            C1517160pTT.LIZJ(c1517160pTT4);
                            c1517160pTT4.LJI = System.currentTimeMillis();
                            lynxBridgeModule3.onReady(c1517160pTT4, str4);
                            String str5 = str;
                            LynxBridgeModule lynxBridgeModule4 = this;
                            LynxViewMonitor instance = LynxViewMonitor.Companion.getINSTANCE();
                            JsbErrorData jsbErrorData = new JsbErrorData();
                            jsbErrorData.setBridgeName(str5);
                            jsbErrorData.setErrorCode(4);
                            jsbErrorData.setErrorMessage(lynxBridgeModule4.composeErrorMessage(th.toString(), 0));
                            instance.reportJsbError(lynxView, jsbErrorData);
                            this.doMonitorLog(str, "lynx bridge catch exception", j, "xbridge", i, false, 4, this.composeErrorMessage(th.toString(), 0));
                            return Unit.INSTANCE;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        j = jElapsedRealtime;
                    }
                } else {
                    InterfaceC1506120pBf bridgeRegistry4 = this.getBridgeRegistry();
                    if (bridgeRegistry4 == null) {
                        return null;
                    }
                    String str6 = str;
                    JsonConvertHelper jsonConvertHelper = JsonConvertHelper.INSTANCE;
                    ReadableMap readableMap3 = readableMap;
                    jsonConvertHelper.getClass();
                    JSONObject jSONObjectLIZJ = JsonConvertHelper.LIZJ(readableMap3);
                    JSONObject jSONObjectOptJSONObject = jSONObjectLIZJ.optJSONObject("data");
                    if (jSONObjectOptJSONObject != null) {
                        jSONObjectLIZJ = jSONObjectOptJSONObject;
                    }
                    final LynxBridgeModule lynxBridgeModule5 = this;
                    final C1517160pTT c1517160pTT5 = c1517160pTT;
                    final String str7 = str;
                    final Callback callback3 = callback;
                    final int i4 = i;
                    IBridgeMethod.ICallback iCallback = new IBridgeMethod.ICallback(lynxBridgeModule5, c1517160pTT5, str7, callback3, jElapsedRealtime, i4, lynxView) { // from class: X.0pTU
                        public final C1517160pTT LIZ;
                        public final String LIZIZ;
                        public final Callback LIZJ;
                        public final long LIZLLL;
                        public final int LJ;
                        public final LynxView LJFF;
                        public final /* synthetic */ LynxBridgeModule LJI;

                        @Override // com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod.ICallback
                        public final void onComplete(JSONObject data) {
                            Intrinsics.checkNotNullParameter(data, "data");
                            C1517160pTT.LIZIZ(this.LIZ);
                            try {
                                this.LIZJ.invoke(JsonConvertHelper.INSTANCE.jsonToReact(data));
                            } catch (JSONException e) {
                                CatcherTrace.reportThrowable(e, "c.b.ie.bul.ly.br.lyn46", "ocom10", "org/json/JSONException", ProfileManager.VERSION);
                                BulletLogger.INSTANCE.printReject(e, "onComplete", "XLynxKit");
                            }
                            C1517160pTT c1517160pTT6 = this.LIZ;
                            LynxBridgeModule lynxBridgeModule6 = this.LJI;
                            C1517160pTT.LIZJ(c1517160pTT6);
                            c1517160pTT6.LJI = System.currentTimeMillis();
                            lynxBridgeModule6.onReady(c1517160pTT6, this.LIZIZ);
                            LynxView lynxView2 = this.LJFF;
                            if (lynxView2 != null) {
                                LynxViewMonitor instance2 = LynxViewMonitor.Companion.getINSTANCE();
                                JsbInfoData jsbInfoData = new JsbInfoData();
                                jsbInfoData.setBridgeName(this.LIZIZ);
                                jsbInfoData.setStatusCode(0);
                                jsbInfoData.setCostTime(SystemClock.elapsedRealtime() - this.LIZLLL);
                                instance2.reportJsbInfo(lynxView2, jsbInfoData);
                            }
                            this.LJI.doMonitorLog(this.LIZIZ, "complete Lynx bridge  IBridgeMethod success", this.LIZLLL, "bdlynxbridge", this.LJ, true, 0, null);
                        }

                        @Override // com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod.ICallback
                        public final void onError(int i5, String message) {
                            Intrinsics.checkNotNullParameter(message, "message");
                            C1517160pTT.LIZIZ(this.LIZ);
                            WritableMap writableMapCreateMap2 = Arguments.createMap();
                            writableMapCreateMap2.putInt("code", i5);
                            writableMapCreateMap2.putString("message", message);
                            this.LIZJ.invoke(writableMapCreateMap2);
                            C1517160pTT c1517160pTT6 = this.LIZ;
                            LynxBridgeModule lynxBridgeModule6 = this.LJI;
                            C1517160pTT.LIZJ(c1517160pTT6);
                            c1517160pTT6.LJI = System.currentTimeMillis();
                            lynxBridgeModule6.onReady(c1517160pTT6, this.LIZIZ);
                            LynxView lynxView2 = this.LJFF;
                            if (lynxView2 != null) {
                                LynxBridgeModule lynxBridgeModule7 = this.LJI;
                                LynxViewMonitor instance2 = LynxViewMonitor.Companion.getINSTANCE();
                                JsbErrorData jsbErrorData2 = new JsbErrorData();
                                jsbErrorData2.setBridgeName(this.LIZIZ);
                                jsbErrorData2.setErrorCode(4);
                                jsbErrorData2.setErrorMessage(lynxBridgeModule7.composeErrorMessage(message, i5));
                                instance2.reportJsbError(lynxView2, jsbErrorData2);
                            }
                            this.LJI.doMonitorLog(this.LIZIZ, "complete lynx bridge  IBridgeMethod failed", this.LIZLLL, "bdlynxbridge", this.LJ, false, 4, this.LJI.composeErrorMessage(message, i5));
                        }

                        /* JADX WARN: Removed duplicated region for block: B:14:0x008d A[Catch: all -> 0x0097, TRY_LEAVE, TryCatch #0 {all -> 0x0097, blocks: (B:9:0x0069, B:11:0x006f, B:13:0x0089, B:14:0x008d), top: B:23:0x0069 }] */
                        @Override // com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod.ICallback
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct add '--show-bad-code' argument
                        */
                        public final void onError(int r19, java.lang.String r20, org.json.JSONObject r21) {
                            /*
                                r18 = this;
                                java.lang.String r13 = "1"
                                java.lang.String r12 = "oer"
                                java.lang.String r8 = "c.b.ie.bul.ly.br.lyn46"
                                java.lang.String r1 = "message"
                                r6 = r20
                                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r1)
                                java.lang.String r5 = "data"
                                r14 = r21
                                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r14, r5)
                                r4 = r18
                                X.0pTT r0 = r4.LIZ
                                X.C1517160pTT.LIZIZ(r0)
                                com.lynx.react.bridge.WritableMap r3 = com.lynx.jsbridge.Arguments.createMap()
                                java.lang.String r0 = "code"
                                r7 = r19
                                r3.putInt(r0, r7)
                                java.lang.String r0 = "msg"
                                r3.putString(r0, r6)
                                r3.putString(r1, r6)
                                com.bytedance.ies.bullet.lynx.util.JsonConvertHelper r0 = com.bytedance.ies.bullet.lynx.util.JsonConvertHelper.INSTANCE     // Catch: org.json.JSONException -> L38
                                com.lynx.react.bridge.WritableMap r0 = r0.jsonToReact(r14)     // Catch: org.json.JSONException -> L38
                                r3.putMap(r5, r0)     // Catch: org.json.JSONException -> L38
                                goto L45
                            L38:
                                r2 = move-exception
                                java.lang.String r0 = "org/json/JSONException"
                                com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r2, r8, r12, r0, r13)
                                com.bytedance.ies.bullet.service.base.BulletLogger r1 = com.bytedance.ies.bullet.service.base.BulletLogger.INSTANCE
                                java.lang.String r0 = "XLynxKit"
                                r1.printReject(r2, r6, r0)
                            L45:
                                com.lynx.react.bridge.Callback r1 = r4.LIZJ
                                r0 = 1
                                java.lang.Object[] r0 = new java.lang.Object[r0]
                                r15 = 0
                                r0[r15] = r3
                                r1.invoke(r0)
                                X.0pTT r9 = r4.LIZ
                                com.bytedance.ies.bullet.lynx.bridge.LynxBridgeModule r2 = r4.LJI
                                X.C1517160pTT.LIZJ(r9)
                                long r0 = java.lang.System.currentTimeMillis()
                                r9.LJI = r0
                                java.lang.String r0 = r4.LIZIZ
                                r2.onReady(r9, r0)
                                com.lynx.tasm.LynxView r10 = r4.LJFF
                                r2 = 4
                                if (r10 == 0) goto Lca
                                com.bytedance.ies.bullet.lynx.bridge.LynxBridgeModule r11 = r4.LJI
                                int r0 = r6.length()     // Catch: java.lang.Throwable -> L97
                                if (r0 <= 0) goto L8d
                                java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Throwable -> L97
                                r1.append(r6)     // Catch: java.lang.Throwable -> L97
                                java.lang.String r0 = " with ["
                                r1.append(r0)     // Catch: java.lang.Throwable -> L97
                                r1.append(r14)     // Catch: java.lang.Throwable -> L97
                                r0 = 93
                                r1.append(r0)     // Catch: java.lang.Throwable -> L97
                                java.lang.String r9 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Throwable -> L97
                                if (r9 == 0) goto L8d
                            L89:
                                kotlin.Result.m1866constructorimpl(r9)     // Catch: java.lang.Throwable -> L97
                                goto La4
                            L8d:
                                java.lang.String r9 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(r14)     // Catch: java.lang.Throwable -> L97
                                java.lang.String r0 = "data.toString()"
                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r9, r0)     // Catch: java.lang.Throwable -> L97
                                goto L89
                            L97:
                                r1 = move-exception
                                java.lang.String r0 = "java/lang/Throwable"
                                com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r8, r12, r0, r13)
                                java.lang.Object r9 = kotlin.ResultKt.createFailure(r1)
                                kotlin.Result.m1866constructorimpl(r9)
                            La4:
                                boolean r0 = kotlin.Result.m1872isFailureimpl(r9)
                                if (r0 == 0) goto Lab
                                r9 = r6
                            Lab:
                                java.lang.String r9 = (java.lang.String) r9
                                com.bytedance.android.monitorV2.lynx.LynxViewMonitor$Companion r0 = com.bytedance.android.monitorV2.lynx.LynxViewMonitor.Companion
                                com.bytedance.android.monitorV2.lynx.LynxViewMonitor r8 = r0.getINSTANCE()
                                com.bytedance.android.monitorV2.entity.JsbErrorData r1 = new com.bytedance.android.monitorV2.entity.JsbErrorData
                                r1.<init>()
                                java.lang.String r0 = r4.LIZIZ
                                r1.setBridgeName(r0)
                                r1.setErrorCode(r2)
                                java.lang.String r0 = r11.composeErrorMessage(r9, r7)
                                r1.setErrorMessage(r0)
                                r8.reportJsbError(r10, r1)
                            Lca:
                                java.lang.String r9 = r4.LIZIZ
                                long r11 = r4.LIZLLL
                                int r14 = r4.LJ
                                java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                                com.bytedance.ies.bullet.lynx.bridge.LynxBridgeModule r0 = r4.LJI
                                java.lang.String r0 = r0.composeErrorMessage(r6, r7)
                                r1.append(r0)
                                com.lynx.react.bridge.ReadableMap r0 = r3.getMap(r5)
                                r1.append(r0)
                                java.lang.String r17 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                                com.bytedance.ies.bullet.lynx.bridge.LynxBridgeModule r8 = r4.LJI
                                java.lang.String r10 = "complete lynx bridge IBridgeMethod failed"
                                java.lang.String r13 = "bdlynxbridge"
                                java.lang.Integer r16 = java.lang.Integer.valueOf(r2)
                                r8.doMonitorLog(r9, r10, r11, r13, r14, r15, r16, r17)
                                return
                            */
                            throw new UnsupportedOperationException("Method not decompiled: X.C1517170pTU.onError(int, java.lang.String, org.json.JSONObject):void");
                        }

                        {
                            Intrinsics.checkNotNullParameter(c1517160pTT5, "perfData");
                            Intrinsics.checkNotNullParameter(str7, "func");
                            Intrinsics.checkNotNullParameter(callback3, "callback");
                            this.LIZ = c1517160pTT5;
                            this.LIZIZ = str7;
                            this.LIZJ = callback3;
                            this.LIZLLL = jElapsedRealtime;
                            this.LJ = i4;
                            this.LJFF = lynxView;
                        }
                    };
                    C1517150pTS c1517150pTS = new C1517150pTS(this, c1517160pTT, str, callback, jElapsedRealtime, i, lynxView);
                    c1517150pTS.g = "lynx bridge IBridgeMethod rejected";
                    bridgeRegistry4.PI(str6, jSONObjectLIZJ, iCallback, c1517150pTS);
                    return Unit.INSTANCE;
                }
            }
        };
    }

    private final void doMonitorLog(String str, String str2, long j, String str3, int i) {
        doMonitorLog(str, str2, j, str3, i, true, null, null);
    }

    private final void doMonitorLog(String str, String str2, long j, String str3, int i, boolean z) {
        doMonitorLog(str, str2, j, str3, i, z, null, null);
    }

    private final void doMonitorLog(String str, String str2, long j, String str3, int i, boolean z, Integer num) {
        doMonitorLog(str, str2, j, str3, i, z, num, null);
    }

    public final void doMonitorLog(final String str, String str2, long j, final String str3, final int i, final boolean z, Integer num, String str4) {
        Task.callInBackground(new Callable() { // from class: X.0pTf
            @Override // java.util.concurrent.Callable
            public final Object call() {
                int i2;
                Object obj;
                String bid;
                IMonitorReportService iMonitorReportService;
                C1224980hsD uriIdentifier;
                Object obj2;
                String strLIZ;
                String strLIZIZ;
                C1224980hsD uriIdentifier2;
                C1224980hsD uriIdentifier3;
                boolean z2 = z;
                LynxBridgeModule lynxBridgeModule = this;
                int i3 = i;
                String str5 = str;
                String str6 = str3;
                if (!z2) {
                    i2 = -1;
                } else {
                    i2 = 1;
                }
                try {
                    IServiceCenter iServiceCenterInstance = ServiceCenter.Companion.instance();
                    BulletContext bulletContext = lynxBridgeModule.bulletContext;
                    if (bulletContext == null || (bid = bulletContext.getBid()) == null) {
                        bid = "default_bid";
                    }
                    IMonitorReportService iMonitorReportService2 = (IMonitorReportService) iServiceCenterInstance.get(bid, IMonitorReportService.class);
                    if (iMonitorReportService2 != null) {
                        ReportInfo reportInfo = new ReportInfo("bdx_monitor_bridge_pv", null, null, null, null, Boolean.FALSE, null, null);
                        BulletContext bulletContext2 = lynxBridgeModule.bulletContext;
                        if (bulletContext2 != null) {
                            uriIdentifier = bulletContext2.getUriIdentifier();
                        } else {
                            uriIdentifier = null;
                        }
                        reportInfo.setPageIdentifier(uriIdentifier);
                        String str7 = "main";
                        if (i3 == 0) {
                            obj2 = "main";
                        } else {
                            obj2 = "child";
                        }
                        if (!Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
                            str7 = "child";
                        }
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("method_name", str5);
                        BulletContext bulletContext3 = lynxBridgeModule.bulletContext;
                        if (bulletContext3 != null && (uriIdentifier3 = bulletContext3.getUriIdentifier()) != null) {
                            strLIZ = uriIdentifier3.LIZ();
                        } else {
                            strLIZ = null;
                        }
                        jSONObject.put("_full_url", strLIZ);
                        jSONObject.put("type", str6);
                        jSONObject.put("call_thread", obj2);
                        jSONObject.put("callback_thread", str7);
                        jSONObject.put("result", i2);
                        reportInfo.setCategory(jSONObject);
                        BulletContext bulletContext4 = lynxBridgeModule.bulletContext;
                        if (bulletContext4 == null || (uriIdentifier2 = bulletContext4.getUriIdentifier()) == null || (strLIZIZ = uriIdentifier2.LIZIZ()) == null) {
                            strLIZIZ = "Unknown";
                        }
                        reportInfo.setUrl(strLIZIZ);
                        reportInfo.setPlatform("lynx");
                        reportInfo.setHighFrequency(Boolean.TRUE);
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("platform", 3);
                        reportInfo.setCommon(jSONObject2);
                        iMonitorReportService2.report(reportInfo);
                        iMonitorReportService = iMonitorReportService2;
                    } else {
                        iMonitorReportService = null;
                    }
                    Result.m1866constructorimpl(iMonitorReportService);
                    obj = iMonitorReportService;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.ie.bul.ly.br.LynxBridgeModule$doMonitorLog$1", "call-xLWZpok", "java/lang/Throwable", ProfileManager.VERSION);
                    Object objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                    obj = objCreateFailure;
                }
                return Result.m1865boximpl(obj);
            }
        });
    }
}
