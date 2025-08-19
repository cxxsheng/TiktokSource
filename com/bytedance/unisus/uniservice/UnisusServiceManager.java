package com.bytedance.unisus.uniservice;

import android.content.Context;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.unisus.unicorn.BuildConfig;
import com.bytedance.unisus.uniservice.abtest.UnisusAbTestService;
import com.bytedance.unisus.uniservice.base_bundle.UnisusBaseBundleManager;
import com.bytedance.unisus.uniservice.cloud.UnisusCloudSyncService;
import com.bytedance.unisus.uniservice.env.UnisusEnvService;
import com.bytedance.unisus.uniservice.logger.UnisusLoggerService;
import com.bytedance.unisus.uniservice.network.UnisusNetworkService;
import com.bytedance.unisus.uniservice.path.UnisusPathService;
import com.bytedance.unisus.uniservice.resource.UnisusResourceService;
import com.bytedance.unisus.uniservice.settings.UnisusSettingsService;
import com.bytedance.unisus.uniservice.slardar.UnisusSlardarService;
import com.bytedance.unisus.uniservice.task.UnisusPoolService;
import com.bytedance.unisus.uniservice.trace.UnisusTraceService;
import com.bytedance.unisus.uniservice.tracker.UnisusTrackerService;
import com.he.Library;
import com.he.jsbinding.JsEngine;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function8;
import kotlin.jvm.internal.ALambdaS587S0200000_11;
import kotlin.jvm.internal.InlineMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class UnisusServiceManager {
    public static final UnisusServiceManager INSTANCE = new UnisusServiceManager();
    public static final OnceFlag initMainOnce = new OnceFlag();
    public static final OnceFlag initExtraOnce = new OnceFlag();
    public static final ConcurrentHashMap<Class<?>, IUnisusService> serviceInstanceMap = new ConcurrentHashMap<>();

    @JvmStatic
    public static final String getVersion() {
        return BuildConfig.VERSION;
    }

    public static final class OnceFlag {
        public boolean inited;

        public final boolean get() {
            return this.inited;
        }

        public final void runOnce(Function0<Unit> function0) {
            if (this.inited) {
                return;
            }
            synchronized (this) {
                try {
                    if (this.inited) {
                        InlineMarker.finallyStart(2);
                        InlineMarker.finallyEnd(2);
                    } else {
                        function0.invoke();
                        this.inited = true;
                        InlineMarker.finallyStart(1);
                        InlineMarker.finallyEnd(1);
                    }
                } catch (Throwable th) {
                    InlineMarker.finallyStart(1);
                    InlineMarker.finallyEnd(1);
                    throw th;
                }
            }
        }
    }

    @JvmStatic
    public static final /* synthetic */ <T extends IUnisusService> T getServiceOrNull() {
        ConcurrentHashMap<Class<?>, IUnisusService> concurrentHashMap = serviceInstanceMap;
        Intrinsics.reifiedOperationMarker(4, "T");
        IUnisusService iUnisusService = concurrentHashMap.get(IUnisusService.class);
        Intrinsics.reifiedOperationMarker(2, "T");
        return (T) iUnisusService;
    }

    @JvmStatic
    public static final /* synthetic */ <T extends IUnisusService> T getService() {
        Intrinsics.reifiedOperationMarker(4, "T");
        T t2 = (T) serviceInstanceMap.get(IUnisusService.class);
        if (t2 != null) {
            return t2;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(IUnisusService.class.getName());
        sb.append(" must register service before");
        throw new RuntimeException(StringBuilderCache.release(sb));
    }

    @JvmStatic
    public static final <T> T getServiceOrNull(Class<T> cls) {
        T t2 = (T) serviceInstanceMap.get(cls);
        if (!(t2 instanceof Object)) {
            return null;
        }
        return t2;
    }

    @JvmStatic
    public static final /* synthetic */ <T extends IUnisusService> void registerService(T t2) {
        ConcurrentHashMap<Class<?>, IUnisusService> concurrentHashMap = serviceInstanceMap;
        Intrinsics.reifiedOperationMarker(4, "T");
        concurrentHashMap.put(IUnisusService.class, t2);
    }

    @JvmStatic
    public static final <T extends IUnisusService> T getService(Class<T> cls) {
        T t2 = (T) serviceInstanceMap.get(cls);
        if (t2 != null) {
            return t2;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(cls.getName());
        sb.append(" must register service before");
        throw new RuntimeException(StringBuilderCache.release(sb));
    }

    @JvmStatic
    public static final void initExtra(Context context, Function1<? super Function2<? super UnisusSlardarService, ? super UnisusTraceService, Unit>, Unit> function1) {
        if (initMainOnce.inited) {
            OnceFlag onceFlag = initExtraOnce;
            if (onceFlag.inited) {
                return;
            }
            JsEngine.loadLibs();
            if (!onceFlag.inited) {
                synchronized (onceFlag) {
                    try {
                        if (onceFlag.inited) {
                            InlineMarker.finallyStart(2);
                            InlineMarker.finallyEnd(2);
                            return;
                        } else {
                            function1.invoke(new ALambdaS587S0200000_11(function1, context, 152));
                            onceFlag.inited = true;
                            InlineMarker.finallyStart(1);
                            InlineMarker.finallyEnd(1);
                            return;
                        }
                    } catch (Throwable th) {
                        InlineMarker.finallyStart(1);
                        InlineMarker.finallyEnd(1);
                        throw th;
                    }
                }
            }
            return;
        }
        throw new IllegalStateException("call initMain first");
    }

    @JvmStatic
    public static final void initMain(final Context context, final Function1<? super Function8<? super UnisusLoggerService, ? super UnisusCloudSyncService, ? super UnisusBaseBundleManager, ? super UnisusAbTestService, ? super UnisusTrackerService, ? super UnisusEnvService, ? super UnisusNetworkService, ? super UnisusPoolService, Unit>, Unit> function1) {
        OnceFlag onceFlag = initMainOnce;
        if (!onceFlag.inited) {
            synchronized (onceFlag) {
                try {
                    if (onceFlag.inited) {
                        InlineMarker.finallyStart(2);
                        InlineMarker.finallyEnd(2);
                        return;
                    }
                    Library.load("unicorn-main");
                    new UnisusPathService(context);
                    new UnisusResourceService(context);
                    function1.invoke(new Function8<UnisusLoggerService, UnisusCloudSyncService, UnisusBaseBundleManager, UnisusAbTestService, UnisusTrackerService, UnisusEnvService, UnisusNetworkService, UnisusPoolService, Unit>() { // from class: com.bytedance.unisus.uniservice.UnisusServiceManager$initMain$$inlined$runOnce$lambda$1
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
                    });
                    onceFlag.inited = true;
                    InlineMarker.finallyStart(1);
                    InlineMarker.finallyEnd(1);
                } catch (Throwable th) {
                    InlineMarker.finallyStart(1);
                    InlineMarker.finallyEnd(1);
                    throw th;
                }
            }
        }
    }
}
