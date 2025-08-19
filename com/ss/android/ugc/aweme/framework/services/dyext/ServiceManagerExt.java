package com.ss.android.ugc.aweme.framework.services.dyext;

import android.content.Context;
import android.os.Handler;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.framework.services.dyext.api.IPluginInitListener;
import com.ss.android.ugc.aweme.framework.services.dyext.api.IPluginInitializer;
import java.util.List;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.ReplaceWith;
import kotlin.jvm.functions.Function0;
import kotlin.reflect.KClass;

/* loaded from: classes47.dex */
public final class ServiceManagerExt {
    public static final void ensurePluginInit(String str) {
        ServiceManagerExt__DeprecatedExtKt.ensurePluginInit(str);
    }

    public static final void unregisterPluginInitializer(String str) {
        ServiceManagerExt__DeprecatedExtKt.unregisterPluginInitializer(str);
    }

    public static final List<IPluginInitListener> getPluginInitListeners(String str) {
        return ServiceManagerExt__DeprecatedExtKt.getPluginInitListeners(str);
    }

    public static final PluginInitializerList getPluginInitializers(String str) {
        return ServiceManagerExt__DeprecatedExtKt.getPluginInitializers(str);
    }

    public static final boolean isToolsPluginAndInitBeforeLoad(String str) {
        return ServiceManagerExt__DeprecatedExtKt.isToolsPluginAndInitBeforeLoad(str);
    }

    public static final boolean isToolsPluginAndInitStarted(String str) {
        return ServiceManagerExt__DeprecatedExtKt.isToolsPluginAndInitStarted(str);
    }

    @Deprecated(message = "该方法已不再维护", replaceWith = @ReplaceWith(expression = "Hive.getPlugin(pluginPackageName).justPrepare()", imports = {"com.bytedance.ies.ugc.aweme.plugin.v2.ext.Hive"}))
    public static final boolean loadPluginIfInstalled(String str) {
        return ServiceManagerExt__DeprecatedExtKt.loadPluginIfInstalled(str);
    }

    @Deprecated(message = "该方法已废弃", replaceWith = @ReplaceWith(expression = "loadService()", imports = {}))
    public static final <T> AsyncService<T> asyncService(KClass<T> kClass) {
        return ServiceManagerExt__DeprecatedExtKt.asyncService(kClass);
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "该方法已废弃", replaceWith = @ReplaceWith(expression = "loadService()", imports = {}))
    public static final <T> AsyncService<T> asyncSpi(KClass<T> kClass) {
        return ServiceManagerExt__DeprecatedExtKt.asyncSpi(kClass);
    }

    public static final <T> T getOrDowngrade(KClass<T> kClass) {
        return (T) ServiceManagerExt__ServiceManagerKt.getOrDowngrade(kClass);
    }

    public static final <T> T getOrNull(Class<T> cls) {
        return (T) ServiceManagerExt__ServiceManagerKt.getOrNull(cls);
    }

    public static final boolean isReady(String str) {
        return ServiceManagerExt__ServiceManagerKt.isReady(str);
    }

    @Deprecated(message = "该方法已不再维护", replaceWith = @ReplaceWith(expression = "Hive.getPlugin(pluginPackageName).justPrepare()", imports = {"com.bytedance.ies.ugc.aweme.plugin.v2.ext.Hive"}))
    public static final LoadPluginFuture loadPlugin(String str) {
        return ServiceManagerExt__DeprecatedExtKt.loadPlugin(str);
    }

    public static final <T> T getOrDowngrade(Class<T> cls) {
        return (T) ServiceManagerExt__ServiceManagerKt.getOrDowngrade(cls);
    }

    public static final <T> T getOrNull(KClass<T> kClass) {
        return (T) ServiceManagerExt__ServiceManagerKt.getOrNull(kClass);
    }

    @Deprecated(message = "该方法已不再维护", replaceWith = @ReplaceWith(expression = "Hive.getPlugin(pluginPackageName).justPrepare()", imports = {"com.bytedance.ies.ugc.aweme.plugin.v2.ext.Hive"}))
    public static final LoadPluginFuture loadPluginDouyinOS(String str) {
        return ServiceManagerExt__DeprecatedExtKt.loadPluginDouyinOS(str);
    }

    @Deprecated(message = "该方法已废弃", replaceWith = @ReplaceWith(expression = "com.ss.android.ugc.aweme.plugin.PluginDeclareImpl", imports = {}))
    public static final void registerBeforeLoadPluginInitializer(String str, IPluginInitializer iPluginInitializer) {
        ServiceManagerExt__DeprecatedExtKt.registerBeforeLoadPluginInitializer(str, iPluginInitializer);
    }

    @Deprecated(message = "该方法已废弃", replaceWith = @ReplaceWith(expression = "com.ss.android.ugc.aweme.plugin.PluginDeclareImpl", imports = {}))
    public static final void registerPluginInitListener(String str, IPluginInitListener iPluginInitListener) {
        ServiceManagerExt__DeprecatedExtKt.registerPluginInitListener(str, iPluginInitListener);
    }

    @Deprecated(message = "该方法已废弃", replaceWith = @ReplaceWith(expression = "com.ss.android.ugc.aweme.plugin.PluginDeclareImpl", imports = {}))
    public static final void registerPluginInitializer(String str, IPluginInitializer iPluginInitializer) {
        ServiceManagerExt__DeprecatedExtKt.registerPluginInitializer(str, iPluginInitializer);
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "该方法已废弃", replaceWith = @ReplaceWith(expression = "loadService()", imports = {}))
    public static final <T> AsyncService<T> asyncService(KClass<T> kClass, Context context) {
        return ServiceManagerExt__DeprecatedExtKt.asyncService(kClass, context);
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "该方法已废弃", replaceWith = @ReplaceWith(expression = "loadService()", imports = {}))
    public static final <T> AsyncService<T> asyncSpi(KClass<T> kClass, Context context) {
        return ServiceManagerExt__DeprecatedExtKt.asyncSpi(kClass, context);
    }

    public static final <T> T getOrDowngrade(ServiceManager serviceManager, KClass<T> kClass) {
        return (T) ServiceManagerExt__ServiceManagerKt.getOrDowngrade(serviceManager, kClass);
    }

    public static final <T> T getOrNull(ServiceManager serviceManager, KClass<T> kClass) {
        return (T) ServiceManagerExt__ServiceManagerKt.getOrNull(serviceManager, kClass);
    }

    public static final boolean isReady(ServiceManager serviceManager, String str) {
        return ServiceManagerExt__ServiceManagerKt.isReady(serviceManager, str);
    }

    @Deprecated(message = "该方法已不再维护", replaceWith = @ReplaceWith(expression = "Hive.getPlugin(pluginPackageName).justPrepare()", imports = {"com.bytedance.ies.ugc.aweme.plugin.v2.ext.Hive"}))
    public static final LoadPluginFuture loadPlugin(String str, Handler handler) {
        return ServiceManagerExt__DeprecatedExtKt.loadPlugin(str, handler);
    }

    public static final <T> T getOrDefault(Class<T> cls, T t2) {
        return (T) ServiceManagerExt__ServiceManagerKt.getOrDefault(cls, t2);
    }

    public static final <T> T getOrElse(Class<T> cls, Function0<? extends T> function0) {
        return (T) ServiceManagerExt__ServiceManagerKt.getOrElse(cls, function0);
    }

    @Deprecated(message = "该方法已不再维护", replaceWith = @ReplaceWith(expression = "Hive.getPlugin(pluginPackageName).justPrepare()", imports = {"com.bytedance.ies.ugc.aweme.plugin.v2.ext.Hive"}))
    public static final LoadPluginFuture loadPluginDouyinOS(String str, Handler handler) {
        return ServiceManagerExt__DeprecatedExtKt.loadPluginDouyinOS(str, handler);
    }

    public static final <T> T getOrDefault(KClass<T> kClass, T t2) {
        return (T) ServiceManagerExt__ServiceManagerKt.getOrDefault(kClass, t2);
    }

    public static final <T> T getOrElse(KClass<T> kClass, Function0<? extends T> function0) {
        return (T) ServiceManagerExt__ServiceManagerKt.getOrElse(kClass, function0);
    }

    public static final <T> T getOrDefault(ServiceManager serviceManager, KClass<T> kClass, T t2) {
        return (T) ServiceManagerExt__ServiceManagerKt.getOrDefault(serviceManager, kClass, t2);
    }

    public static final <T> T getOrElse(ServiceManager serviceManager, KClass<T> kClass, Function0<? extends T> function0) {
        return (T) ServiceManagerExt__ServiceManagerKt.getOrElse(serviceManager, kClass, function0);
    }

    @Deprecated(message = "该方法已不再维护", replaceWith = @ReplaceWith(expression = "Hive.getPlugin(pluginPackageName).justPrepare()", imports = {"com.bytedance.ies.ugc.aweme.plugin.v2.ext.Hive"}))
    public static final LoadPluginFuture loadPluginDouyinOS(String str, Handler handler, Boolean bool) {
        return ServiceManagerExt__DeprecatedExtKt.loadPluginDouyinOS(str, handler, bool);
    }
}
