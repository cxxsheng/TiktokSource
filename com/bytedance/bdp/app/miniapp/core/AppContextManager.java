package com.bytedance.bdp.app.miniapp.core;

import X.C483920Irb;
import Y.ACallableS398S0100000_11;
import android.app.Application;
import android.os.SystemClock;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.bdp.app.miniapp.core.AppContextManager;
import com.bytedance.bdp.app.miniapp.temp.ReverseDepsContextService;
import com.bytedance.bdp.appbase.base.bdptask.ILifecycleObserver;
import com.bytedance.bdp.appbase.base.log.BdpAppContextLogger;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.Accumulate;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.chain.ICnCall;
import com.bytedance.bdp.appbase.chain.PuppetValue;
import com.bytedance.bdp.appbase.chain.TimeoutEvent;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.service.protocol.forebackground.ForeBackgroundService;
import com.bytedance.bdp.bdpbase.core.preload.ExtraParams;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpContextService;
import com.bytedance.memoryx.StringBuilderCache;
import com.tt.SafeBundle;
import com.tt.miniapp.process.manager.base.LaunchInfo;
import com.tt.miniapp.process.manager.base.ProcessManager;
import com.tt.miniapp.trace.AppContextTracer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS424S0000000_11;
import kotlin.jvm.internal.ALambdaS17S0100200_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class AppContextManager {
    public static final ConcurrentHashMap<Class<?>, BdpAppContext> LIZ;
    public static final ConcurrentHashMap<String, BdpAppContext> LIZIZ;
    public static Long LIZJ;
    public static final C483920Irb LIZLLL;

    @JvmStatic
    public static final Long getFirstPreloadTimestamp() {
        return LIZJ;
    }

    @JvmStatic
    public static final List<BdpAppContext> getAllAppContext() {
        return new ArrayList(LIZIZ.values());
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.0Irb] */
    static {
        new AppContextManager();
        LIZ = new ConcurrentHashMap<>();
        LIZIZ = new ConcurrentHashMap<>();
        LIZLLL = new ILifecycleObserver() { // from class: X.0Irb
            @Override // com.bytedance.bdp.appbase.base.bdptask.ILifecycleObserver
            public final void stateChanged(LifecycleOwner source, Lifecycle.Event event) {
                BdpAppContext bdpAppContext;
                Intrinsics.checkNotNullParameter(source, "source");
                Intrinsics.checkNotNullParameter(event, "event");
                if ((source instanceof BdpAppContext) && (bdpAppContext = (BdpAppContext) source) != null && event == Lifecycle.Event.ON_DESTROY) {
                    AppContextManager.LIZIZ(bdpAppContext);
                }
            }
        };
    }

    @JvmStatic
    public static final Chain LIZ() {
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        final long j = 60000;
        Chain<N> chainFoldJoin = Chain.Companion.create().foldJoin(60000L, new Function3<Flow, Object, Accumulate<Long>, Chain<Boolean>>() { // from class: com.bytedance.bdp.app.miniapp.core.AppContextManager$checkNoForegroundApp$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(3);
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Chain<Boolean> invoke(Flow flow, Object obj, Accumulate<Long> accumulate) {
                Flow foldJoin = flow;
                Accumulate<Long> acc = accumulate;
                Intrinsics.checkNotNullParameter(foldJoin, "$this$foldJoin");
                Intrinsics.checkNotNullParameter(acc, "acc");
                final long jLongValue = acc.acc.longValue();
                Chain<N> map = Chain.Companion.create().map(new Function2<Flow, Object, Boolean>() { // from class: com.bytedance.bdp.app.miniapp.core.AppContextManager$onceNoForegroundApp$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Boolean invoke(Flow flow2, Object obj2) {
                        Flow map2 = flow2;
                        Intrinsics.checkNotNullParameter(map2, "$this$map");
                        final PuppetValue puppetValueSuspendChain = map2.suspendChain();
                        Iterator<BdpAppContext> it = AppContextManager.getAllAppContext().iterator();
                        while (true) {
                            if (it.hasNext()) {
                                BdpAppContext next = it.next();
                                if (!((ForeBackgroundService) next.getService(ForeBackgroundService.class)).isBackground()) {
                                    ((ForeBackgroundService) next.getService(ForeBackgroundService.class)).registerForeBackgroundListener(new ForeBackgroundService.DefaultForeBackgroundListener() { // from class: X.0HV4
                                        @Override // com.bytedance.bdp.appbase.service.protocol.forebackground.ForeBackgroundService.DefaultForeBackgroundListener, com.bytedance.bdp.appbase.service.protocol.forebackground.ForeBackgroundService.ForeBackgroundListener
                                        public final void onBackground() {
                                            puppetValueSuspendChain.resume(null);
                                        }
                                    });
                                    break;
                                }
                            } else {
                                puppetValueSuspendChain.resume(Boolean.TRUE);
                                break;
                            }
                        }
                        return (Boolean) puppetValueSuspendChain.suspend(Math.max(0L, jLongValue), TimeUnit.MILLISECONDS);
                    }
                });
                final AFLambdaS424S0000000_11 aFLambdaS424S0000000_11 = AFLambdaS424S0000000_11.get$arr$(23);
                return map.catchJava(TimeoutEvent.class, new ICnCall() { // from class: X.0Ho7
                    @Override // com.bytedance.bdp.appbase.chain.ICnCall
                    public final Object call(Object param, Flow flow2) {
                        Function2 function2 = aFLambdaS424S0000000_11;
                        Intrinsics.checkNotNullExpressionValue(flow2, "flow");
                        Intrinsics.checkNotNullExpressionValue(param, "param");
                        return function2.invoke(flow2, param);
                    }
                }).map(new ALambdaS17S0100200_11(j, jElapsedRealtime, (long) acc, (Accumulate<Long>) 0));
            }
        });
        chainFoldJoin.runOnAsync();
        return chainFoldJoin;
    }

    @JvmStatic
    public static final BdpAppContext getAppContextByAppId(String str) {
        if (str == null) {
            return null;
        }
        return LIZIZ.get(str);
    }

    @JvmStatic
    public static final void LIZIZ(BdpAppContext bdpAppContext) {
        ConcurrentHashMap<String, BdpAppContext> concurrentHashMap = LIZIZ;
        synchronized (concurrentHashMap) {
            String appId = bdpAppContext.getAppInfo().getAppId();
            if (appId == null) {
                appId = "";
            }
            if (Intrinsics.areEqual(concurrentHashMap.get(appId), bdpAppContext)) {
                concurrentHashMap.remove(appId);
            }
        }
    }

    @JvmStatic
    public static final <T extends BdpAppContext> T LIZJ(IAppContextCreator<T> iAppContextCreator) {
        Application context = ((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication();
        Intrinsics.checkNotNullExpressionValue(context, "context");
        T t2 = (T) iAppContextCreator.createContext(context);
        String uniqueId = t2.getUniqueId();
        BdpAppContextLogger log = t2.getLog();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("#createAppContext uniqueId=");
        sb.append(uniqueId);
        log.i("AppContextManager", StringBuilderCache.release(sb));
        t2.init();
        return t2;
    }

    @JvmStatic
    public static final BdpAppContext getAppContextByUniqueId(String str) {
        if (str == null) {
            return null;
        }
        for (Map.Entry<String, BdpAppContext> entry : LIZIZ.entrySet()) {
            if (Intrinsics.areEqual(entry.getValue().getUniqueId(), str)) {
                return entry.getValue();
            }
        }
        return null;
    }

    @JvmStatic
    public static final void finishAppContext(BdpAppContext appContext, int i) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        LIZIZ(appContext);
        appContext.finishApp(i);
    }

    @JvmStatic
    public static final boolean checkStartupValid(SchemaInfo schemaInfo, SafeBundle startUpBundle) {
        BdpAppContext bdpAppContext;
        Intrinsics.checkNotNullParameter(schemaInfo, "schemaInfo");
        Intrinsics.checkNotNullParameter(startUpBundle, "startUpBundle");
        String appId = schemaInfo.getAppId();
        String strLIZIZ = startUpBundle.LIZIZ("bdp_open_route_id");
        if (strLIZIZ == null) {
            BdpLogger.e("AppContextManager", "checkStartupEnable can not found routeId!");
            return false;
        }
        ConcurrentHashMap<String, BdpAppContext> concurrentHashMap = LIZIZ;
        synchronized (concurrentHashMap) {
            bdpAppContext = concurrentHashMap.get(appId);
        }
        if (bdpAppContext == null) {
            return true;
        }
        LaunchInfo bindLaunchInfo = ProcessManager.getBindLaunchInfo(schemaInfo);
        if (bindLaunchInfo == null) {
            ((ReverseDepsContextService) bdpAppContext.getService(ReverseDepsContextService.class)).collectEndOfNotReady(strLIZIZ, appId, "no launchInfo");
            BdpLogger.e("AppContextManager", "checkStartupEnable can not found launchInfo!");
            return false;
        }
        if (bindLaunchInfo.getCurBindInfo() != null) {
            return true;
        }
        ((ReverseDepsContextService) bdpAppContext.getService(ReverseDepsContextService.class)).collectEndOfNotReady(strLIZIZ, appId, "no bindInfo");
        BdpLogger.e("AppContextManager", "checkStartupEnable can not found bindInfo!");
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0104 A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0106 A[Catch: all -> 0x0161, TRY_ENTER, TryCatch #0 {, blocks: (B:4:0x000d, B:7:0x0018, B:9:0x0049, B:12:0x0084, B:14:0x0090, B:17:0x00a0, B:19:0x00aa, B:25:0x00be, B:27:0x00c2, B:29:0x00c8, B:39:0x0122, B:41:0x0130, B:42:0x013e, B:30:0x00dd, B:34:0x0106, B:36:0x0115, B:20:0x00ad, B:22:0x00b7, B:23:0x00ba), top: B:48:0x000d }] */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final <T extends com.bytedance.bdp.appbase.context.BdpAppContext> T bindAppContext(com.bytedance.bdp.bdpbase.schema.SchemaInfo r10, com.bytedance.bdp.app.miniapp.core.IAppContextCreator<T> r11, java.lang.Class<? extends android.app.Activity> r12) {
        /*
            Method dump skipped, instructions count: 356
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.bdp.app.miniapp.core.AppContextManager.bindAppContext(com.bytedance.bdp.bdpbase.schema.SchemaInfo, com.bytedance.bdp.app.miniapp.core.IAppContextCreator, java.lang.Class):com.bytedance.bdp.appbase.context.BdpAppContext");
    }

    @JvmStatic
    public static final <T extends BdpAppContext> void preloadContext(IAppContextCreator<T> creator, String preloadId, String enterType, ExtraParams extraParams) {
        Intrinsics.checkNotNullParameter(creator, "creator");
        Intrinsics.checkNotNullParameter(preloadId, "preloadId");
        Intrinsics.checkNotNullParameter(enterType, "enterType");
        BdpLogger.i("AppContextManager", "#preloadContext");
        if (LIZJ == null) {
            LIZJ = Long.valueOf(SystemClock.elapsedRealtime());
        }
        ConcurrentHashMap<Class<?>, BdpAppContext> concurrentHashMap = LIZ;
        synchronized (concurrentHashMap) {
            if (concurrentHashMap.containsKey(creator.getClass())) {
                return;
            }
            BdpAppContext appContext = AppContextTracer.instance().traceAppCreate(new ACallableS398S0100000_11(creator, 1));
            Class<?> cls = creator.getClass();
            Intrinsics.checkNotNullExpressionValue(appContext, "appContext");
            concurrentHashMap.put(cls, appContext);
            appContext.preloadContext(preloadId, enterType, extraParams);
        }
    }
}
