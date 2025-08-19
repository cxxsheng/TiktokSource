package com.bytedance.bdp.app.miniapp.core;

import android.app.Application;
import android.content.Context;
import com.bytedance.bdp.app.miniapp.basebundle.UnisusBaseBundleManagerImpl;
import com.bytedance.bdp.app.miniapp.business.unisus.UnisusAbTestServiceImpl;
import com.bytedance.bdp.app.miniapp.business.unisus.UnisusCloudSyncServiceImpl;
import com.bytedance.bdp.app.miniapp.business.unisus.UnisusEnvServiceImpl;
import com.bytedance.bdp.app.miniapp.business.unisus.UnisusLoggerServiceImpl;
import com.bytedance.bdp.app.miniapp.business.unisus.UnisusNetworkServiceImpl;
import com.bytedance.bdp.app.miniapp.business.unisus.UnisusPoolServiceImpl;
import com.bytedance.bdp.app.miniapp.business.unisus.UnisusSlardarServiceImpl;
import com.bytedance.bdp.app.miniapp.business.unisus.UnisusTraceServiceImpl;
import com.bytedance.bdp.app.miniapp.business.unisus.UnisusTrackerServiceImpl;
import com.bytedance.bdp.appbase.BdpBaseApp;
import com.bytedance.bdp.appbase.base.bdptask.BdpTrace;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.ProcessUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.unisus.uniservice.IUnisusService;
import com.bytedance.unisus.uniservice.UnisusServiceManager;
import com.bytedance.unisus.uniservice.abtest.UnisusAbTestService;
import com.bytedance.unisus.uniservice.base_bundle.UnisusBaseBundleManager;
import com.bytedance.unisus.uniservice.cloud.UnisusCloudSyncService;
import com.bytedance.unisus.uniservice.env.UnisusEnvService;
import com.bytedance.unisus.uniservice.logger.UnisusLoggerService;
import com.bytedance.unisus.uniservice.network.UnisusNetworkService;
import com.bytedance.unisus.uniservice.path.UnisusPathService;
import com.bytedance.unisus.uniservice.resource.UnisusResourceService;
import com.bytedance.unisus.uniservice.settings.UnisusSettingsService;
import com.bytedance.unisus.uniservice.task.UnisusPoolService;
import com.bytedance.unisus.uniservice.tracker.UnisusTrackerService;
import com.he.Library;
import com.he.jsbinding.JsEngine;
import com.tt.miniapp.process.bdpipc.BdpHostSupportService;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function8;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.ALambdaS587S0200000_11;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class UnisusIniter {
    public static final UnisusIniter INSTANCE = new UnisusIniter();
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(82));
    public static volatile boolean LIZIZ;

    @JvmStatic
    public static final String getUnisusVersion() {
        return UnisusServiceManager.getVersion();
    }

    public final boolean enableSettings() {
        JSONObject jSONObject = (JSONObject) LIZ.getValue();
        if (jSONObject != null) {
            return jSONObject.optBoolean("settings_switch");
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @JvmStatic
    public static final void LIZIZ() {
        Application application = BdpBaseApp.getApplication();
        Intrinsics.checkNotNullExpressionValue(application, "getApplication()");
        if (ProcessUtil.isMainProcess(application)) {
            LIZ(application);
            return;
        }
        try {
            LIZ(application);
        } catch (UnsatisfiedLinkError e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.co.UnisusIniter", "initExtraWithRetry", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
            long jCurrentTimeMillis = System.currentTimeMillis();
            final CountDownLatch countDownLatch = new CountDownLatch(1);
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            objectRef.element = "null";
            ((BdpHostSupportService) BdpManager.getInst().getService(BdpHostSupportService.class)).loadMiniAppStartPlugin(new BdpHostSupportService.PluginCallback() { // from class: X.0IdH
                /* JADX WARN: Multi-variable type inference failed */
                @Override // com.tt.miniapp.process.bdpipc.BdpHostSupportService.PluginCallback
                public final void onResult(String str, boolean z) {
                    Ref.ObjectRef<String> objectRef2 = objectRef;
                    T t2 = str;
                    if (z) {
                        t2 = "success";
                    } else if (str == null) {
                        t2 = "fail";
                    }
                    objectRef2.element = t2;
                    countDownLatch.countDown();
                }
            });
            try {
                countDownLatch.await(5L, TimeUnit.SECONDS);
            } catch (InterruptedException e2) {
                CatcherTrace.reportThrowable(e2, "c.b.bd.ap.m.co.UnisusIniter", "initExtraWithRetry", "java/lang/InterruptedException", ProfileManager.VERSION);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("initExtraWithRetry result:");
            sb.append((String) objectRef.element);
            sb.append(" cost:");
            sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
            BdpLogger.i("UnisusIniter", StringBuilderCache.release(sb));
            JsEngine.type = JsEngine.Type.Unknown;
            LIZ(application);
        }
    }

    @JvmStatic
    public static final void init(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (LIZIZ) {
            return;
        }
        BdpLogger.i("UnisusIniter", "init unisus start");
        long jCurrentTimeMillis = System.currentTimeMillis();
        LIZJ(context);
        LIZ(context);
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("init unisus end, cost ");
        sb.append(jCurrentTimeMillis2);
        sb.append(" ms");
        BdpLogger.i("UnisusIniter", StringBuilderCache.release(sb));
    }

    @JvmStatic
    public static final void LIZ(Context context) {
        UnisusTraceServiceImpl unisusTraceServiceImpl;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("init initExtra start : ");
        sb.append(KernelInitFlag.LIZ());
        BdpLogger.i("UnisusIniter", StringBuilderCache.release(sb));
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (UnisusServiceManager.initMainOnce.inited) {
            UnisusServiceManager.OnceFlag onceFlag = UnisusServiceManager.initExtraOnce;
            if (!onceFlag.inited) {
                JsEngine.loadLibs();
                if (!onceFlag.inited) {
                    synchronized (onceFlag) {
                        if (!onceFlag.inited) {
                            ALambdaS587S0200000_11 aLambdaS587S0200000_11 = new ALambdaS587S0200000_11(context, context, 37);
                            UnisusSlardarServiceImpl unisusSlardarServiceImpl = new UnisusSlardarServiceImpl(context);
                            if (BdpTrace.ENABLE) {
                                unisusTraceServiceImpl = new UnisusTraceServiceImpl();
                            } else {
                                unisusTraceServiceImpl = null;
                            }
                            aLambdaS587S0200000_11.invoke(unisusSlardarServiceImpl, unisusTraceServiceImpl);
                            onceFlag.inited = true;
                        }
                    }
                }
            }
            LIZIZ = true;
            KernelInitFlag.LIZ.set(true);
            long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("init initExtra end cost ");
            sb2.append(jCurrentTimeMillis2);
            sb2.append(" ms");
            BdpLogger.i("UnisusIniter", StringBuilderCache.release(sb2));
            return;
        }
        throw new IllegalStateException("call initMain first");
    }

    @JvmStatic
    public static final void LIZJ(final Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("init initMain start : : ");
        sb.append(KernelInitFlag.LIZ());
        BdpLogger.i("UnisusIniter", StringBuilderCache.release(sb));
        long jCurrentTimeMillis = System.currentTimeMillis();
        UnisusServiceManager.OnceFlag onceFlag = UnisusServiceManager.initMainOnce;
        if (!onceFlag.inited) {
            synchronized (onceFlag) {
                if (!onceFlag.inited) {
                    Library.load("unicorn-main");
                    new UnisusPathService(context);
                    new UnisusResourceService(context);
                    new Function8<UnisusLoggerService, UnisusCloudSyncService, UnisusBaseBundleManager, UnisusAbTestService, UnisusTrackerService, UnisusEnvService, UnisusNetworkService, UnisusPoolService, Unit>() { // from class: com.bytedance.bdp.app.miniapp.core.UnisusIniter$initMain$$inlined$initMain$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(8);
                        }

                        @Override // kotlin.jvm.functions.Function8
                        public /* bridge */ /* synthetic */ Unit invoke(UnisusLoggerService unisusLoggerService, UnisusCloudSyncService unisusCloudSyncService, UnisusBaseBundleManager unisusBaseBundleManager, UnisusAbTestService unisusAbTestService, UnisusTrackerService unisusTrackerService, UnisusEnvService unisusEnvService, UnisusNetworkService unisusNetworkService, UnisusPoolService unisusPoolService) {
                            UnisusPoolService unisusPoolService2 = unisusPoolService;
                            ConcurrentHashMap<Class<?>, IUnisusService> concurrentHashMap = UnisusServiceManager.serviceInstanceMap;
                            concurrentHashMap.put(UnisusLoggerService.class, unisusLoggerService);
                            concurrentHashMap.put(UnisusCloudSyncService.class, unisusCloudSyncService);
                            concurrentHashMap.put(UnisusBaseBundleManager.class, unisusBaseBundleManager);
                            concurrentHashMap.put(UnisusAbTestService.class, unisusAbTestService);
                            concurrentHashMap.put(UnisusTrackerService.class, unisusTrackerService);
                            concurrentHashMap.put(UnisusSettingsService.class, new UnisusSettingsService(context));
                            if (unisusPoolService2 != null) {
                                concurrentHashMap.put(UnisusPoolService.class, unisusPoolService2);
                            }
                            return Unit.INSTANCE;
                        }
                    }.invoke(new UnisusLoggerServiceImpl(), new UnisusCloudSyncServiceImpl(context), new UnisusBaseBundleManagerImpl(), new UnisusAbTestServiceImpl(), new UnisusTrackerServiceImpl(), new UnisusEnvServiceImpl(context), new UnisusNetworkServiceImpl(context), new UnisusPoolServiceImpl());
                    onceFlag.inited = true;
                }
            }
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("init initMain end cost ");
        sb2.append(jCurrentTimeMillis2);
        sb2.append(" ms");
        BdpLogger.i("UnisusIniter", StringBuilderCache.release(sb2));
    }
}
