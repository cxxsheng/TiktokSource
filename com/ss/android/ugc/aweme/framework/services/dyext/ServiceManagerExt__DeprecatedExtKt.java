package com.ss.android.ugc.aweme.framework.services.dyext;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.framework.services.dyext.api.ILoadPlugin;
import com.ss.android.ugc.aweme.framework.services.dyext.api.IPluginInitListener;
import com.ss.android.ugc.aweme.framework.services.dyext.api.IPluginInitializer;
import com.ss.android.ugc.aweme.framework.services.dyext.impl.LoadPluginImpl;
import com.ss.android.ugc.aweme.framework.services.dyext.utils.SpiExtLogger;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.FutureTask;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;

/* loaded from: classes47.dex */
public final /* synthetic */ class ServiceManagerExt__DeprecatedExtKt {
    public static ConcurrentHashMap<String, PluginInitializerList> pluginInitializerMap = new ConcurrentHashMap<>();
    public static ConcurrentHashMap<String, List<IPluginInitListener>> pluginInitListenerMap = new ConcurrentHashMap<>();

    @Deprecated(message = "该方法已废弃", replaceWith = @ReplaceWith(expression = "loadService()", imports = {}))
    public static final <T> AsyncService<T> asyncService(KClass<T> kClass) {
        Intrinsics.checkNotNullParameter(kClass, "<this>");
        return AsyncService.Companion.from(JvmClassMappingKt.getJavaClass((KClass) kClass));
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "该方法已废弃", replaceWith = @ReplaceWith(expression = "loadService()", imports = {}))
    public static final <T> AsyncService<T> asyncSpi(KClass<T> kClass) {
        Intrinsics.checkNotNullParameter(kClass, "<this>");
        return AsyncService.Companion.from(JvmClassMappingKt.getJavaClass((KClass) kClass));
    }

    public static final List<IPluginInitListener> getPluginInitListeners(String packageName) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        return pluginInitListenerMap.get(packageName);
    }

    public static final PluginInitializerList getPluginInitializers(String packageName) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        return pluginInitializerMap.get(packageName);
    }

    @Deprecated(message = "该方法已不再维护", replaceWith = @ReplaceWith(expression = "Hive.getPlugin(pluginPackageName).justPrepare()", imports = {"com.bytedance.ies.ugc.aweme.plugin.v2.ext.Hive"}))
    public static final LoadPluginFuture loadPlugin(String pluginPackageName) {
        Intrinsics.checkNotNullParameter(pluginPackageName, "pluginPackageName");
        return ServiceManagerExt.loadPlugin(pluginPackageName, null);
    }

    @Deprecated(message = "该方法已不再维护", replaceWith = @ReplaceWith(expression = "Hive.getPlugin(pluginPackageName).justPrepare()", imports = {"com.bytedance.ies.ugc.aweme.plugin.v2.ext.Hive"}))
    public static final LoadPluginFuture loadPluginDouyinOS(String pluginPackageName) {
        Intrinsics.checkNotNullParameter(pluginPackageName, "pluginPackageName");
        return ServiceManagerExt.loadPluginDouyinOS(pluginPackageName, null, Boolean.FALSE);
    }

    @Deprecated(message = "该方法已不再维护", replaceWith = @ReplaceWith(expression = "Hive.getPlugin(pluginPackageName).justPrepare()", imports = {"com.bytedance.ies.ugc.aweme.plugin.v2.ext.Hive"}))
    public static final boolean loadPluginIfInstalled(String pluginPackageName) {
        Intrinsics.checkNotNullParameter(pluginPackageName, "pluginPackageName");
        return LoadPluginImpl.createILoadPluginbyMonsterPlugin(false).loadPluginIfInstalled(pluginPackageName, null);
    }

    public static final void doInitPlugin$ServiceManagerExt__DeprecatedExtKt(PluginInitializerList pluginInitializerList) {
        pluginInitializerList.setInitStarted(true);
        Iterator<IPluginInitializer> it = pluginInitializerList.iterator();
        while (it.hasNext()) {
            it.next().init();
        }
        pluginInitializerList.setInit(true);
    }

    public static final boolean isToolsPluginAndInitBeforeLoad(String pkg) {
        Intrinsics.checkNotNullParameter(pkg, "pkg");
        if (Intrinsics.areEqual(pkg, "m.l.plugin.tools_plugin")) {
            ServiceManagerExt.ensurePluginInit("m.l.plugin.tools_plugin_Head");
            return true;
        }
        return true;
    }

    public static final boolean isToolsPluginAndInitStarted(String pkg) {
        PluginInitializerList pluginInitializers;
        Intrinsics.checkNotNullParameter(pkg, "pkg");
        if (!Intrinsics.areEqual(pkg, "m.l.plugin.tools_plugin") || (pluginInitializers = ServiceManagerExt.getPluginInitializers("m.l.plugin.tools_plugin_Head")) == null || !pluginInitializers.isInitStarted()) {
            return false;
        }
        return true;
    }

    public static final void unregisterPluginInitializer(String packageName) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        SpiExtLogger spiExtLogger = SpiExtLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("unregisterPluginInitializer: ");
        sb.append(packageName);
        spiExtLogger.d("PluginInitManager", StringBuilderCache.release(sb), true);
        pluginInitializerMap.remove(packageName);
    }

    public static final void ensurePluginInit(String packageName) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        final PluginInitializerList pluginInitializers = ServiceManagerExt.getPluginInitializers(packageName);
        if (pluginInitializers == null || pluginInitializers.isInit()) {
            return;
        }
        synchronized (pluginInitializers) {
            if (pluginInitializers.isInit()) {
                return;
            }
            if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
                doInitPlugin$ServiceManagerExt__DeprecatedExtKt(pluginInitializers);
                return;
            }
            final FutureTask futureTask = new FutureTask(new Callable() { // from class: com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt__DeprecatedExtKt$ensurePluginInit$initFutureTask$1
                @Override // java.util.concurrent.Callable
                public /* bridge */ /* synthetic */ Object call() {
                    call();
                    return Unit.INSTANCE;
                }

                @Override // java.util.concurrent.Callable
                public final void call() {
                    if (!pluginInitializers.isInit()) {
                        PluginInitializerList pluginInitializerList = pluginInitializers;
                        synchronized (pluginInitializerList) {
                            if (!pluginInitializerList.isInit()) {
                                ServiceManagerExt__DeprecatedExtKt.doInitPlugin$ServiceManagerExt__DeprecatedExtKt(pluginInitializerList);
                            }
                        }
                    }
                }
            });
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "ServiceManagerExt__DeprecatedExtKt_ensurePluginInit");
            transmitHandler.post(new Runnable() { // from class: com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt__DeprecatedExtKt.ensurePluginInit.2
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    futureTask.run();
                }
            });
            futureTask.get();
        }
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "该方法已废弃", replaceWith = @ReplaceWith(expression = "loadService()", imports = {}))
    public static final <T> AsyncService<T> asyncService(KClass<T> kClass, Context context) {
        Intrinsics.checkNotNullParameter(kClass, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        return AsyncService.Companion.from(JvmClassMappingKt.getJavaClass((KClass) kClass));
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "该方法已废弃", replaceWith = @ReplaceWith(expression = "loadService()", imports = {}))
    public static final <T> AsyncService<T> asyncSpi(KClass<T> kClass, Context context) {
        Intrinsics.checkNotNullParameter(kClass, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        return AsyncService.Companion.from(JvmClassMappingKt.getJavaClass((KClass) kClass));
    }

    @Deprecated(message = "该方法已不再维护", replaceWith = @ReplaceWith(expression = "Hive.getPlugin(pluginPackageName).justPrepare()", imports = {"com.bytedance.ies.ugc.aweme.plugin.v2.ext.Hive"}))
    public static final LoadPluginFuture loadPlugin(String pluginPackageName, Handler handler) {
        Intrinsics.checkNotNullParameter(pluginPackageName, "pluginPackageName");
        return ILoadPlugin.DefaultImpls.loadPlugin$default(LoadPluginImpl.createILoadPluginbyMonsterPlugin(false), pluginPackageName, handler, null, null, 8, null);
    }

    @Deprecated(message = "该方法已不再维护", replaceWith = @ReplaceWith(expression = "Hive.getPlugin(pluginPackageName).justPrepare()", imports = {"com.bytedance.ies.ugc.aweme.plugin.v2.ext.Hive"}))
    public static final LoadPluginFuture loadPluginDouyinOS(String pluginPackageName, Handler handler) {
        Intrinsics.checkNotNullParameter(pluginPackageName, "pluginPackageName");
        return ServiceManagerExt.loadPluginDouyinOS(pluginPackageName, handler, Boolean.FALSE);
    }

    @Deprecated(message = "该方法已废弃", replaceWith = @ReplaceWith(expression = "com.ss.android.ugc.aweme.plugin.PluginDeclareImpl", imports = {}))
    public static final void registerBeforeLoadPluginInitializer(String packageName, IPluginInitializer pluginInitializer) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(pluginInitializer, "pluginInitializer");
        SpiExtLogger spiExtLogger = SpiExtLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("registerPluginInitializer: plugin: '");
        sb.append(packageName);
        sb.append("', initializer: ");
        sb.append(pluginInitializer);
        spiExtLogger.d("PluginInitManager", StringBuilderCache.release(sb), true);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(packageName);
        sb2.append("_Head");
        ServiceManagerExt.registerPluginInitializer(StringBuilderCache.release(sb2), pluginInitializer);
    }

    @Deprecated(message = "该方法已废弃", replaceWith = @ReplaceWith(expression = "com.ss.android.ugc.aweme.plugin.PluginDeclareImpl", imports = {}))
    public static final void registerPluginInitListener(String packageName, IPluginInitListener pluginInitListener) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(pluginInitListener, "pluginInitListener");
        SpiExtLogger spiExtLogger = SpiExtLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("registerPluginInitListener: ");
        sb.append(pluginInitListener);
        spiExtLogger.d("PluginInitManager", StringBuilderCache.release(sb), false);
        List<IPluginInitListener> copyOnWriteArrayList = pluginInitListenerMap.get(packageName);
        if (copyOnWriteArrayList == null) {
            copyOnWriteArrayList = new CopyOnWriteArrayList<>();
        }
        copyOnWriteArrayList.add(pluginInitListener);
        pluginInitListenerMap.put(packageName, copyOnWriteArrayList);
    }

    @Deprecated(message = "该方法已废弃", replaceWith = @ReplaceWith(expression = "com.ss.android.ugc.aweme.plugin.PluginDeclareImpl", imports = {}))
    public static final void registerPluginInitializer(String packageName, IPluginInitializer pluginInitializer) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(pluginInitializer, "pluginInitializer");
        SpiExtLogger spiExtLogger = SpiExtLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("registerPluginInitializer: plugin: '");
        sb.append(packageName);
        sb.append("', initializer: ");
        sb.append(pluginInitializer);
        spiExtLogger.d("PluginInitManager", StringBuilderCache.release(sb), true);
        PluginInitializerList pluginInitializerList = pluginInitializerMap.get(packageName);
        if (pluginInitializerList == null) {
            pluginInitializerList = new PluginInitializerList();
        }
        pluginInitializerList.add(pluginInitializer);
        pluginInitializerMap.put(packageName, pluginInitializerList);
    }

    @Deprecated(message = "该方法已不再维护", replaceWith = @ReplaceWith(expression = "Hive.getPlugin(pluginPackageName).justPrepare()", imports = {"com.bytedance.ies.ugc.aweme.plugin.v2.ext.Hive"}))
    public static final LoadPluginFuture loadPluginDouyinOS(String pluginPackageName, Handler handler, Boolean bool) {
        Intrinsics.checkNotNullParameter(pluginPackageName, "pluginPackageName");
        return LoadPluginImpl.createILoadPluginbyMonsterPlugin(false).loadPlugin(pluginPackageName, handler, null, bool);
    }
}
