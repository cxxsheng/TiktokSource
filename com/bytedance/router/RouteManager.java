package com.bytedance.router;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.RouteManager;
import com.bytedance.router.dynamic.ServerParam;
import com.bytedance.router.interceptor.IInterceptor;
import com.bytedance.router.interceptor.IInterceptorProvider;
import com.bytedance.router.listener.RouteCallbackProxy;
import com.bytedance.router.plugin.Plugin;
import com.bytedance.router.plugin.SupportPluginCallback;
import com.bytedance.router.route.BaseRoute;
import com.bytedance.router.route.ICustomIntentRoute;
import com.bytedance.router.route.IRoute;
import com.bytedance.router.route.IRouteAction;
import com.bytedance.router.route.RouteFactory;
import com.bytedance.router.util.EventReporter;
import com.bytedance.router.util.Lazy;
import com.bytedance.router.util.Logger;
import com.bytedance.router.util.Util;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import io.reactivex.Flowable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import io.reactivex.functions.Predicate;
import io.reactivex.schedulers.Schedulers;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes44.dex */
public class RouteManager {
    public final RouteManagerHolder holder;
    public final AtomicBoolean isInterceptManagerInited;
    public Map<String, IInterceptor> mAssignInterceptorCache;
    public final Lazy<Context> mContextLazy;
    public final Lazy<ExperimentConfig> mExpConfigLazy;
    public IInterceptorProvider mIInterceptorProviderCache;
    public final Lazy<InterceptManager> mInterceptManagerLazy;
    public LinkedList<IInterceptor> mInterceptorsCache;
    public List<Plugin> mPluginsList;
    public final RouteCallbackProxy mRouteCallbackProxy;
    public final Lazy<RouteMapper> mRouteMapperLazy;
    public final Lazy<RoutesConfig> mRoutesConfigLazy;
    public LinkedList<IInterceptor> mSafeInterceptorCache;
    public final Lazy<SupportPluginCallback> mSupportPluginCallbackLazy;
    public WeakReference<OpenExceptionCallback> mTempOpenExceptionCallback;

    public static class SingleBuilder {
        public static RouteManager sInstance = new RouteManager();
    }

    public static RouteManager getInstance() {
        return SingleBuilder.sInstance;
    }

    public RouteCallbackProxy getRouteCallbackProxy() {
        return this.mRouteCallbackProxy;
    }

    public void preloadInterceptManager() {
        this.mInterceptManagerLazy.get();
    }

    public Context getContext() {
        return this.mContextLazy.get();
    }

    public ExperimentConfig getExpConfig() {
        return this.mExpConfigLazy.get();
    }

    public Map<String, String> getRouteMap() {
        return this.mRouteMapperLazy.get().getRouteMap();
    }

    public RoutesConfig getRoutesConfig() {
        return this.mRoutesConfigLazy.get();
    }

    public List<String> getTestUrlList() {
        return this.mRouteMapperLazy.get().getTestUrlList();
    }

    public void requestRouteConfig() {
        this.mRouteMapperLazy.get().requestRouteConfig();
    }

    public void preloadRouteManager() {
        this.mRouteMapperLazy.get();
        this.mRoutesConfigLazy.get();
        this.mSupportPluginCallbackLazy.get();
        this.mContextLazy.get();
        this.mInterceptManagerLazy.get();
    }

    public RouteManager() {
        this.mRouteMapperLazy = new Lazy<RouteMapper>() { // from class: com.bytedance.router.RouteManager.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.bytedance.router.util.Lazy
            public RouteMapper initialValue() {
                return RouteManager.this.holder.getRouteMapper();
            }
        };
        this.mRoutesConfigLazy = new Lazy<RoutesConfig>() { // from class: com.bytedance.router.RouteManager.2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.bytedance.router.util.Lazy
            public RoutesConfig initialValue() {
                RoutesConfig routesConfig = RouteManagerDefaultConfigProvider.getRoutesConfig();
                if (routesConfig != null) {
                    return routesConfig;
                }
                return RoutesConfig.defaultConfig();
            }
        };
        this.mExpConfigLazy = new Lazy<ExperimentConfig>() { // from class: com.bytedance.router.RouteManager.3
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.bytedance.router.util.Lazy
            public ExperimentConfig initialValue() {
                ExperimentConfig expConfig = RouteManagerDefaultConfigProvider.getExpConfig();
                if (expConfig != null) {
                    return expConfig;
                }
                return new ExperimentConfig();
            }
        };
        this.mInterceptorsCache = new LinkedList<>();
        this.mSafeInterceptorCache = new LinkedList<>();
        this.mAssignInterceptorCache = new HashMap();
        this.isInterceptManagerInited = new AtomicBoolean(false);
        this.mInterceptManagerLazy = new Lazy<InterceptManager>(true) { // from class: com.bytedance.router.RouteManager.4
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.bytedance.router.util.Lazy
            public InterceptManager initialValue() {
                Logger.d("mInterceptManagerLazy initialValue");
                return RouteManager.this.holder.getInterceptManager();
            }

            /* JADX WARN: Removed duplicated region for block: B:8:0x0019 A[Catch: all -> 0x005f, TryCatch #0 {, blocks: (B:5:0x000c, B:6:0x000f, B:8:0x0019, B:9:0x0055, B:10:0x005d), top: B:15:0x000c }] */
            @Override // com.bytedance.router.util.Lazy
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public void config(com.bytedance.router.InterceptManager r4) {
                /*
                    r3 = this;
                    java.lang.String r0 = "mInterceptManagerLazy config"
                    com.bytedance.router.util.Logger.d(r0)
                    com.bytedance.router.RouteManager r0 = com.bytedance.router.RouteManager.this
                    java.util.concurrent.atomic.AtomicBoolean r2 = r0.isInterceptManagerInited
                    monitor-enter(r2)
                    if (r4 == 0) goto Lf
                    com.bytedance.router.RouteManagerDefaultConfigProvider.injectInitInterceptors()     // Catch: java.lang.Throwable -> L5f
                Lf:
                    com.bytedance.router.RouteManager r0 = com.bytedance.router.RouteManager.this     // Catch: java.lang.Throwable -> L5f
                    com.bytedance.router.ExperimentConfig r0 = r0.getExpConfig()     // Catch: java.lang.Throwable -> L5f
                    boolean r0 = r0.enableAddInterceptorOpt     // Catch: java.lang.Throwable -> L5f
                    if (r0 == 0) goto L55
                    com.bytedance.router.RouteManager r0 = com.bytedance.router.RouteManager.this     // Catch: java.lang.Throwable -> L5f
                    com.bytedance.router.RouteManagerHolder r0 = r0.holder     // Catch: java.lang.Throwable -> L5f
                    com.bytedance.router.InterceptManager r1 = r0.getInterceptManager()     // Catch: java.lang.Throwable -> L5f
                    com.bytedance.router.RouteManager r0 = com.bytedance.router.RouteManager.this     // Catch: java.lang.Throwable -> L5f
                    java.util.LinkedList<com.bytedance.router.interceptor.IInterceptor> r0 = r0.mInterceptorsCache     // Catch: java.lang.Throwable -> L5f
                    r1.addInterceptors(r0)     // Catch: java.lang.Throwable -> L5f
                    com.bytedance.router.RouteManager r0 = com.bytedance.router.RouteManager.this     // Catch: java.lang.Throwable -> L5f
                    com.bytedance.router.RouteManagerHolder r0 = r0.holder     // Catch: java.lang.Throwable -> L5f
                    com.bytedance.router.InterceptManager r1 = r0.getInterceptManager()     // Catch: java.lang.Throwable -> L5f
                    com.bytedance.router.RouteManager r0 = com.bytedance.router.RouteManager.this     // Catch: java.lang.Throwable -> L5f
                    java.util.LinkedList<com.bytedance.router.interceptor.IInterceptor> r0 = r0.mSafeInterceptorCache     // Catch: java.lang.Throwable -> L5f
                    r1.addSafeInterceptors(r0)     // Catch: java.lang.Throwable -> L5f
                    com.bytedance.router.RouteManager r0 = com.bytedance.router.RouteManager.this     // Catch: java.lang.Throwable -> L5f
                    com.bytedance.router.RouteManagerHolder r0 = r0.holder     // Catch: java.lang.Throwable -> L5f
                    com.bytedance.router.InterceptManager r1 = r0.getInterceptManager()     // Catch: java.lang.Throwable -> L5f
                    com.bytedance.router.RouteManager r0 = com.bytedance.router.RouteManager.this     // Catch: java.lang.Throwable -> L5f
                    java.util.Map<java.lang.String, com.bytedance.router.interceptor.IInterceptor> r0 = r0.mAssignInterceptorCache     // Catch: java.lang.Throwable -> L5f
                    r1.addAssignInterceptors(r0)     // Catch: java.lang.Throwable -> L5f
                    com.bytedance.router.RouteManager r0 = com.bytedance.router.RouteManager.this     // Catch: java.lang.Throwable -> L5f
                    com.bytedance.router.RouteManagerHolder r0 = r0.holder     // Catch: java.lang.Throwable -> L5f
                    com.bytedance.router.InterceptManager r1 = r0.getInterceptManager()     // Catch: java.lang.Throwable -> L5f
                    com.bytedance.router.RouteManager r0 = com.bytedance.router.RouteManager.this     // Catch: java.lang.Throwable -> L5f
                    com.bytedance.router.interceptor.IInterceptorProvider r0 = r0.mIInterceptorProviderCache     // Catch: java.lang.Throwable -> L5f
                    r1.addInterceptorProvider(r0)     // Catch: java.lang.Throwable -> L5f
                L55:
                    com.bytedance.router.RouteManager r0 = com.bytedance.router.RouteManager.this     // Catch: java.lang.Throwable -> L5f
                    java.util.concurrent.atomic.AtomicBoolean r1 = r0.isInterceptManagerInited     // Catch: java.lang.Throwable -> L5f
                    r0 = 1
                    r1.set(r0)     // Catch: java.lang.Throwable -> L5f
                    monitor-exit(r2)     // Catch: java.lang.Throwable -> L5f
                    return
                L5f:
                    r0 = move-exception
                    monitor-exit(r2)     // Catch: java.lang.Throwable -> L5f
                    throw r0
                */
                throw new UnsupportedOperationException("Method not decompiled: com.bytedance.router.RouteManager.AnonymousClass4.config(com.bytedance.router.InterceptManager):void");
            }
        };
        this.mSupportPluginCallbackLazy = new Lazy<SupportPluginCallback>() { // from class: com.bytedance.router.RouteManager.5
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.bytedance.router.util.Lazy
            public SupportPluginCallback initialValue() {
                return RouteManagerDefaultConfigProvider.getSupportPluginCallback();
            }
        };
        this.mContextLazy = new Lazy<Context>() { // from class: com.bytedance.router.RouteManager.6
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.bytedance.router.util.Lazy
            public Context initialValue() {
                return RouteManagerDefaultConfigProvider.getContext();
            }
        };
        this.holder = new RouteManagerHolder();
        this.mTempOpenExceptionCallback = null;
        this.mRouteCallbackProxy = new RouteCallbackProxy();
    }

    public void addGlobalResultCallback(OpenResultCallback openResultCallback) {
        this.mRouteCallbackProxy.addCallback(openResultCallback);
    }

    public void addGlobalStatusCallback(OpenStatusCallback openStatusCallback) {
        this.mRouteCallbackProxy.addStatusCallback(openStatusCallback);
    }

    public void init(Context context) {
        init(context, null);
    }

    public void removeGlobalResultCallback(OpenResultCallback openResultCallback) {
        this.mRouteCallbackProxy.removeCallback(openResultCallback);
    }

    public void removeGlobalStatusCallback(OpenStatusCallback openStatusCallback) {
        this.mRouteCallbackProxy.removeStatusCallback(openStatusCallback);
    }

    public void setConfig(RoutesConfig routesConfig) {
        this.mRoutesConfigLazy.set(routesConfig);
    }

    public void setSupportPluginCallback(SupportPluginCallback supportPluginCallback) {
        this.mSupportPluginCallbackLazy.set(supportPluginCallback);
    }

    public void setTempStatusCallback(OpenStatusCallback openStatusCallback) {
        this.mRouteCallbackProxy.setTempStatusCallback(openStatusCallback);
    }

    private synchronized boolean loadPluginsSchemas(String str) {
        return loadPluginsSchemas(null, str);
    }

    public void removeAssignInterceptor(String str) {
        this.mInterceptManagerLazy.get().removeAssignInterceptor(str);
    }

    public void removeInterceptor(IInterceptor iInterceptor) {
        this.mInterceptManagerLazy.get().removeInterceptor(iInterceptor);
    }

    public void removeSafeInterceptor(IInterceptor iInterceptor) {
        this.mInterceptManagerLazy.get().removeSafeInterceptor(iInterceptor);
    }

    public void setCustomInitializer(IMappingInitializer iMappingInitializer) {
        this.mRouteMapperLazy.get().setCustomInitializer(iMappingInitializer);
    }

    public void setRewriteMap(Map<String, String> map) {
        this.mInterceptManagerLazy.get().getRewriteManager().setRewriteMap(map);
    }

    public void setTempOpenExceptionCallback(OpenExceptionCallback openExceptionCallback) {
        if (openExceptionCallback != null) {
            this.mTempOpenExceptionCallback = new WeakReference<>(openExceptionCallback);
        }
    }

    private boolean checkLegality(RouteIntent routeIntent) {
        String url = routeIntent.getUrl();
        if (Util.isLegalUrl(url, this.mRoutesConfigLazy.get())) {
            return true;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RouteManager#checkLegality originUrl is illegal: ");
        sb.append(url);
        sb.append(". \n");
        sb.append(this.mRoutesConfigLazy.get().toString());
        Logger.e(StringBuilderCache.release(sb));
        return false;
    }

    public void addInterceptor(IInterceptor iInterceptor) {
        if (getExpConfig().enableAddInterceptorOpt && !this.isInterceptManagerInited.get()) {
            synchronized (this.isInterceptManagerInited) {
                this.mInterceptorsCache.add(iInterceptor);
            }
            return;
        }
        this.mInterceptManagerLazy.get().addInterceptor(iInterceptor);
    }

    public void addInterceptorProvider(IInterceptorProvider iInterceptorProvider) {
        if (getExpConfig().enableAddInterceptorOpt && !this.isInterceptManagerInited.get()) {
            synchronized (this.isInterceptManagerInited) {
                this.mIInterceptorProviderCache = iInterceptorProvider;
            }
            return;
        }
        this.mInterceptManagerLazy.get().addInterceptorProvider(iInterceptorProvider);
    }

    public void addSafeInterceptor(IInterceptor iInterceptor) {
        if (getExpConfig().enableAddInterceptorOpt && !this.isInterceptManagerInited.get()) {
            synchronized (this.isInterceptManagerInited) {
                this.mSafeInterceptorCache.add(iInterceptor);
            }
            return;
        }
        this.mInterceptManagerLazy.get().addSafeInterceptor(iInterceptor);
    }

    private RouteIntent processRouteIntent(RouteIntent routeIntent) {
        String url = routeIntent.getUrl();
        if (!Util.isLegalUrl(url)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("RouteManager#RouteIntent-outputUrl is illegal and url is : ");
            sb.append(url);
            Logger.e(StringBuilderCache.release(sb));
            return null;
        }
        routeIntent.setUrl(Util.completeUrl(this.mRoutesConfigLazy.get().getScheme(), url));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("RouteManager#processRouteIntent originUlr: ");
        sb2.append(routeIntent.getOriginUrl());
        Logger.i(StringBuilderCache.release(sb2));
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("RouteManager#processRouteIntent outputUlr: ");
        sb3.append(routeIntent.getUrl());
        Logger.i(StringBuilderCache.release(sb3));
        return routeIntent;
    }

    public void init(Context context, ServerParam serverParam) {
        this.mContextLazy.set(context);
        this.holder.initRouteManager(context, serverParam);
        this.holder.initInterceptManager();
    }

    public void putRewriteValue(String str, String str2) {
        this.mInterceptManagerLazy.get().getRewriteManager().addRewriteValue(str, str2);
    }

    private void appendPathParamsToExtra(RouteIntent routeIntent, Map<String, String> map) {
        if (!map.isEmpty()) {
            Intent extra = routeIntent.getExtra();
            Bundle bundle = new Bundle();
            for (Map.Entry<String, String> entry : map.entrySet()) {
                bundle.putString(entry.getKey(), entry.getValue());
            }
            extra.putExtras(bundle);
        }
    }

    private IRoute getRoute(RouteIntent routeIntent, String str) {
        BaseRoute baseRouteCreateRoute = RouteFactory.createRoute(routeIntent.getUrl(), str, this.mRoutesConfigLazy.get());
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getRoute = ");
        sb.append(baseRouteCreateRoute);
        Logger.e(StringBuilderCache.release(sb));
        if (baseRouteCreateRoute != null) {
            baseRouteCreateRoute.init(routeIntent, this.mRouteMapperLazy.get());
        }
        return baseRouteCreateRoute;
    }

    public void addAssignInterceptor(String str, IInterceptor iInterceptor) {
        if (getExpConfig().enableAddInterceptorOpt && !this.isInterceptManagerInited.get()) {
            synchronized (this.isInterceptManagerInited) {
                this.mAssignInterceptorCache.put(str, iInterceptor);
            }
            return;
        }
        this.mInterceptManagerLazy.get().addAssignInterceptor(str, iInterceptor);
    }

    public synchronized boolean loadPluginsSchemas(Context context, String str) {
        boolean z = false;
        if (this.mSupportPluginCallbackLazy.get() == null) {
            Logger.w("if you use urls in plugins, you must set SupportPluginCallback to support plugins.");
            return false;
        }
        if (this.mPluginsList == null) {
            this.mPluginsList = this.mSupportPluginCallbackLazy.get().initPlugins();
        }
        if (this.mPluginsList == null) {
            throw new NullPointerException("size");
        }
        Iterator<Plugin> it = this.mPluginsList.iterator();
        while (it.hasNext()) {
            Plugin next = it.next();
            if (next.containsUrl(str)) {
                boolean zLoadPlugin = this.mSupportPluginCallbackLazy.get().loadPlugin(context, next, str);
                if (this.mRouteMapperLazy.get().loadModuleMapping(next.getName())) {
                    z = true;
                }
                if (zLoadPlugin) {
                    it.remove();
                }
            }
        }
        return z;
    }

    public boolean canOpen(String str, boolean z) {
        if (TextUtils.isEmpty(str)) {
            Logger.w("SmartRoute#url is null!!!");
            return false;
        }
        if (!Util.isLegalUrl(str)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("SmartRoute#url is illegal and url is ");
            sb.append(str);
            Logger.w(StringBuilderCache.release(sb));
            return false;
        }
        String realRouteUrl = Util.getRealRouteUrl(str);
        String rewriteUrl = this.mInterceptManagerLazy.get().getRewriteManager().getRewriteUrl(realRouteUrl);
        if (!TextUtils.isEmpty(rewriteUrl)) {
            realRouteUrl = rewriteUrl;
        }
        String scheme = Uri.parse(realRouteUrl).getScheme();
        if (TextUtils.isEmpty(scheme)) {
            scheme = Uri.parse(str).getScheme();
        }
        if (!this.mRoutesConfigLazy.get().supportScheme(scheme)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("SmartRouter not supports this scheme: ");
            sb2.append(scheme);
            Logger.w(StringBuilderCache.release(sb2));
            return false;
        }
        if (!this.mRoutesConfigLazy.get().supportScheme(scheme)) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("SmartRouter not supports this scheme: ");
            sb3.append(scheme);
            Logger.w(StringBuilderCache.release(sb3));
            return false;
        }
        HashMap map = new HashMap();
        String targetClass = this.mRouteMapperLazy.get().getTargetClass(realRouteUrl, map);
        if (TextUtils.isEmpty(targetClass) && loadPluginsSchemas(realRouteUrl)) {
            targetClass = this.mRouteMapperLazy.get().getTargetClass(realRouteUrl, map);
        }
        if (TextUtils.isEmpty(targetClass) && !this.mInterceptManagerLazy.get().whetherIntercept(str, z)) {
            return false;
        }
        return true;
    }

    public Intent buildIntent(Context context, RouteIntent routeIntent) {
        Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName;
        if (handleInterceptorFirst(context, routeIntent, "buildIntent")) {
            return null;
        }
        HashMap map = new HashMap();
        String targetClass = this.mRouteMapperLazy.get().getTargetClass(routeIntent.getUrl(), map);
        if (TextUtils.isEmpty(targetClass)) {
            if (!loadPluginsSchemas(routeIntent.getUrl())) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("RouteManager#buildIntent cannot find the routeUri with ");
                sb.append(routeIntent.getUrl());
                Logger.w(StringBuilderCache.release(sb));
                HashMap map2 = new HashMap();
                map2.put("context", context);
                map2.put("routeIntent.uri", routeIntent.getUrl());
                Logger.w("RouteManager#buildIntent cannot find the routeUri", map2);
                EventReporter.reportSmartRouterResult("buildIntent", false, routeIntent.getUrl(), "loadPluginsSchemas failed", "", routeIntent.getCreateTime());
                return null;
            }
            targetClass = this.mRouteMapperLazy.get().getTargetClass(routeIntent.getUrl(), map);
        }
        if (TextUtils.isEmpty(targetClass)) {
            Logger.d("buildIntent() returned: with routeUri is empty");
            CallbackCenter.onFail(routeIntent.getCallback(), routeIntent.getOriginUrl(), "TargetClass is null");
            notifyOpenExceptionCallback(routeIntent.getOriginUrl(), "TargetClass is null", null);
            EventReporter.reportSmartRouterResult("buildIntent", false, routeIntent.getUrl(), "TargetClass is null", "", routeIntent.getCreateTime());
            return null;
        }
        appendPathParamsToExtra(routeIntent, map);
        try {
            clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(targetClass);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ro.RouteManager", "buint2", "java/lang/Exception", ProfileManager.VERSION);
            HashMap map3 = new HashMap();
            map3.put("context", context);
            map3.put("routeIntent.uri", routeIntent.getUrl());
            map3.put(BgAudioManagerClient.API_CALLBACK_EXCEPTION, e.getMessage());
            Logger.e("buildIntent with exception", map3);
            Logger.printException(e);
            String url = routeIntent.getUrl();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("buildIntent error: ");
            sb2.append(e.getMessage());
            EventReporter.reportSmartRouterResult("buildIntent", false, url, StringBuilderCache.release(sb2), "", routeIntent.getCreateTime());
        }
        if (ICustomIntentRoute.class.isAssignableFrom(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName)) {
            HashMap map4 = new HashMap();
            map4.put("context", context);
            map4.put("routeIntent.uri", routeIntent.getUrl());
            map4.put("className", clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getName());
            Logger.i("buildIntent() returned: with ICustomIntentRoute.getIntent", map4);
            EventReporter.reportSmartRouterResult("buildIntent", true, routeIntent.getUrl(), "ICustomIntentRoute", clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getName(), routeIntent.getCreateTime());
            return ((ICustomIntentRoute) clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.newInstance()).getIntent(context, routeIntent.getOriginUrl(), routeIntent.getExtra().getExtras());
        }
        if (IRouteAction.class.isAssignableFrom(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName)) {
            HashMap map5 = new HashMap();
            map5.put("context", context);
            map5.put("routeIntent.uri", routeIntent.getUrl());
            map5.put("className", clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getName());
            Logger.i("buildIntent() returned: with IRouteAction judgement", map5);
            EventReporter.reportSmartRouterResult("buildIntent", true, routeIntent.getUrl(), "IRouteAction", clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getName(), routeIntent.getCreateTime());
            return null;
        }
        routeIntent.getExtra().setComponent(new ComponentName(context.getPackageName(), targetClass));
        CallbackCenter.onSuccess(routeIntent.getCallback());
        EventReporter.reportSmartRouterResult("buildIntent", true, routeIntent.getUrl(), "ComponentName", targetClass, routeIntent.getCreateTime());
        return routeIntent.getExtra();
    }

    public void open(final Context context, final RouteIntent routeIntent) {
        if (handleInterceptorFirst(context, routeIntent, "open")) {
            return;
        }
        final HashMap map = new HashMap();
        String targetClass = this.mRouteMapperLazy.get().getTargetClass(routeIntent.getUrl(), map);
        final String[] strArr = {targetClass};
        if (!TextUtils.isEmpty(targetClass)) {
            if (TextUtils.isEmpty(strArr[0])) {
                CallbackCenter.onMissed(routeIntent.getCallback(), routeIntent.getOriginUrl());
            } else {
                CallbackCenter.onMatched(routeIntent.getCallback(), routeIntent.getUrl());
            }
            appendPathParamsToExtra(routeIntent, map);
            IRoute route = getRoute(routeIntent, strArr[0]);
            if (route == null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("RouteManager#Not support the route with url：");
                sb.append(routeIntent.getUrl());
                Logger.e(StringBuilderCache.release(sb));
                Logger.d("open() returned: with route == null");
                CallbackCenter.onFail(routeIntent.getCallback(), routeIntent.getOriginUrl(), "Not support the route");
                notifyOpenExceptionCallback(routeIntent.getOriginUrl(), "Not support the route", null);
                EventReporter.reportSmartRouterResult("open", false, routeIntent.getUrl(), "route == null", "", routeIntent.getCreateTime());
                return;
            }
            try {
                route.open(context);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ro.RouteManager", "op", "java/lang/Exception", ProfileManager.VERSION);
                Logger.e("Please check the scheme and its mapping class!!!");
                Logger.printException(e);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("Please check the scheme and its mapping class! stacktrace:\n");
                sb2.append(Log.getStackTraceString(e));
                String strRelease = StringBuilderCache.release(sb2);
                Logger.e(strRelease);
                CallbackCenter.onFail(routeIntent.getCallback(), routeIntent.getOriginUrl(), strRelease);
                notifyOpenExceptionCallback(routeIntent.getOriginUrl(), strRelease, e);
                String url = routeIntent.getUrl();
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("IRoute#open error: ");
                sb3.append(e.getMessage());
                EventReporter.reportSmartRouterResult("open", false, url, StringBuilderCache.release(sb3), "", routeIntent.getCreateTime());
            }
            HashMap map2 = new HashMap();
            map2.put("targetClass", strArr[0]);
            Logger.i("open() returned", map2);
            EventReporter.reportSmartRouterResult("open", true, routeIntent.getUrl(), "IRoute", route.getClass().getName(), routeIntent.getCreateTime());
            return;
        }
        Flowable flowableLJIL = Flowable.LJIL("");
        if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper() == Looper.myLooper()) {
            flowableLJIL = flowableLJIL.observeOn(Schedulers.io());
        }
        flowableLJIL.map(new Function<String, Boolean>() { // from class: com.bytedance.router.RouteManager.8
            @Override // io.reactivex.functions.Function
            public Boolean apply(String str) {
                if (TextUtils.isEmpty(strArr[0])) {
                    if (!RouteManager.this.loadPluginsSchemas(context, routeIntent.getUrl())) {
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("aync RouteManager#open cannot find the routeUri with ");
                        sb4.append(routeIntent.getUrl());
                        Logger.w(StringBuilderCache.release(sb4));
                        HashMap map3 = new HashMap();
                        map3.put("context", context);
                        map3.put("routeIntent.uri", routeIntent.getUrl());
                        Logger.w("aync RouteManager#open cannot find the routeUri", map3);
                        OpenResultCallback callback = routeIntent.getCallback();
                        String originUrl = routeIntent.getOriginUrl();
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append("RouteManager#open cannot find the routeUri with ");
                        sb5.append(routeIntent.getUrl());
                        CallbackCenter.onFail(callback, originUrl, StringBuilderCache.release(sb5));
                        RouteManager routeManager = RouteManager.this;
                        String originUrl2 = routeIntent.getOriginUrl();
                        StringBuilder sb6 = StringBuilderCache.get();
                        sb6.append("RouteManager#open cannot find the routeUri with ");
                        sb6.append(routeIntent.getUrl());
                        routeManager.notifyOpenExceptionCallback(originUrl2, StringBuilderCache.release(sb6), null);
                        EventReporter.reportSmartRouterResult("open", false, routeIntent.getUrl(), "loadPluginsSchemas failed", "", routeIntent.getCreateTime());
                        return Boolean.FALSE;
                    }
                    strArr[0] = RouteManager.this.mRouteMapperLazy.get().getTargetClass(routeIntent.getUrl(), map);
                }
                return Boolean.TRUE;
            }
        }).observeOn(AndroidSchedulers.mainThread()).LJIILJJIL(new Predicate<Boolean>() { // from class: com.bytedance.router.RouteManager.7
            @Override // io.reactivex.functions.Predicate
            public boolean test(Boolean bool) {
                return bool.booleanValue();
            }
        }).subscribe(new Consumer() { // from class: X.19nk
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                this.a.lambda$open$0(strArr, routeIntent, map, context, (Boolean) obj);
            }
        }, new Consumer() { // from class: X.1CwG
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                RouteManager.lambda$open$1(context, routeIntent, (Throwable) obj);
            }
        });
    }

    public void notifyOpenExceptionCallback(String str, String str2, Exception exc) {
        OpenExceptionCallback openExceptionCallback;
        WeakReference<OpenExceptionCallback> weakReference = this.mTempOpenExceptionCallback;
        if (weakReference != null && (openExceptionCallback = weakReference.get()) != null) {
            openExceptionCallback.onFailWithException(str, str2, exc);
        }
    }

    public static /* synthetic */ void lambda$open$1(Context context, RouteIntent routeIntent, Throwable th) {
        String string;
        String str;
        if (th != null) {
            string = th.toString();
        } else {
            string = "";
        }
        if (string.length() > 0) {
            str = string;
        } else {
            str = "aync flowable throwable==null error!";
        }
        Logger.e(str);
        HashMap map = new HashMap();
        map.put("context", context);
        map.put("throwable.message", string);
        Logger.e("aync flowable error", map);
        String url = routeIntent.getUrl();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("async flowable error");
        sb.append(string);
        EventReporter.reportSmartRouterResult("open", false, url, StringBuilderCache.release(sb), "", routeIntent.getCreateTime());
    }

    private boolean handleInterceptorFirst(Context context, RouteIntent routeIntent, String str) {
        String url;
        List<String> interceptorList;
        String strProcessAssignInterceptor;
        HashMap map = new HashMap();
        map.put("context", context);
        if (routeIntent == null) {
            url = "";
        } else {
            url = routeIntent.getUrl();
        }
        map.put("routeIntent.uri", url);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleInterceptorFirst() called from ");
        sb.append(str);
        Logger.i(StringBuilderCache.release(sb), map);
        this.mRouteCallbackProxy.setTempStatusCallback(routeIntent.getStatusCallback());
        this.mRouteCallbackProxy.onStart(routeIntent.getOriginUrl());
        if (!checkLegality(routeIntent)) {
            CallbackCenter.onFail(routeIntent.getCallback(), routeIntent.getOriginUrl(), "OriginUrl is illegal");
            notifyOpenExceptionCallback(routeIntent.getOriginUrl(), "OriginUrl is illegal", null);
            HashMap map2 = new HashMap();
            map2.put("context", context);
            map2.put("routeIntent.uri", routeIntent.getUrl());
            Logger.i("handleInterceptorFirst by checkLegality failed", map2);
            EventReporter.reportSmartRouterResult(str, false, routeIntent.getUrl(), "checkLegality failed", "", routeIntent.getCreateTime());
            return true;
        }
        if (routeIntent.isSafeMode()) {
            String strProcessSafeInterceptor = this.mInterceptManagerLazy.get().processSafeInterceptor(context, routeIntent);
            if (strProcessSafeInterceptor != null) {
                CallbackCenter.onIntercept(routeIntent.getCallback(), routeIntent.getUrl());
                CallbackCenter.onSuccess(routeIntent.getCallback());
                Logger.i("handleInterceptorFirst() returned: by processSafeInterceptor");
                EventReporter.reportSmartRouterResult(str, true, routeIntent.getUrl(), "SafeInterceptor", strProcessSafeInterceptor, routeIntent.getCreateTime());
                return true;
            }
        } else {
            if (getInstance().getExpConfig().enableInterceptorArchOpt) {
                String strExecCommonInterceptor = InterceptorArchOptHelper.execCommonInterceptor(context, routeIntent);
                if (strExecCommonInterceptor != null) {
                    CallbackCenter.onIntercept(routeIntent.getCallback(), routeIntent.getUrl());
                    CallbackCenter.onSuccess(routeIntent.getCallback());
                    Logger.i("handleInterceptorFirst() returned: by execCommonInterceptor");
                    EventReporter.reportSmartRouterResult(str, true, routeIntent.getUrl(), "CommonInterceptor", strExecCommonInterceptor, routeIntent.getCreateTime());
                    return true;
                }
                InterceptorArchOptHelper.execCommonListenInterceptor(context, routeIntent);
                String strExecBizInterceptor = InterceptorArchOptHelper.execBizInterceptor(context, routeIntent);
                if (strExecBizInterceptor != null) {
                    CallbackCenter.onIntercept(routeIntent.getCallback(), routeIntent.getUrl());
                    CallbackCenter.onSuccess(routeIntent.getCallback());
                    Logger.i("handleInterceptorFirst() returned: by execBizInterceptor");
                    EventReporter.reportSmartRouterResult(str, true, routeIntent.getUrl(), "BizInterceptor", strExecBizInterceptor, routeIntent.getCreateTime());
                    return true;
                }
            }
            String strProcessRouteIntent = this.mInterceptManagerLazy.get().processRouteIntent(context, routeIntent);
            if (strProcessRouteIntent != null) {
                CallbackCenter.onIntercept(routeIntent.getCallback(), routeIntent.getUrl());
                CallbackCenter.onSuccess(routeIntent.getCallback());
                Logger.i("handleInterceptorFirst() returned: by processRouteIntent");
                EventReporter.reportSmartRouterResult(str, true, routeIntent.getUrl(), "NormalInterceptor", strProcessRouteIntent, routeIntent.getCreateTime());
                return true;
            }
        }
        RouteIntent routeIntentProcessRouteIntent = processRouteIntent(routeIntent);
        if (routeIntentProcessRouteIntent == null) {
            CallbackCenter.onFail(null, "", "RouteIntent-outputUrl is illegal");
            notifyOpenExceptionCallback("", "RouteIntent-outputUrl is illegal", null);
            Logger.w("handleInterceptorFirst() returned: by routeIntent == null");
            EventReporter.reportSmartRouterResult(str, false, "", "routeIntent == null", "", 0L);
            return true;
        }
        if (!routeIntentProcessRouteIntent.isSafeMode() && (interceptorList = this.mRouteMapperLazy.get().getInterceptorList(routeIntentProcessRouteIntent.getUrl())) != null && (strProcessAssignInterceptor = this.mInterceptManagerLazy.get().processAssignInterceptor(context, interceptorList, routeIntentProcessRouteIntent)) != null) {
            CallbackCenter.onIntercept(routeIntentProcessRouteIntent.getCallback(), routeIntentProcessRouteIntent.getUrl());
            CallbackCenter.onSuccess(routeIntentProcessRouteIntent.getCallback());
            Logger.i("reportSmartRouterResult() returned: by processAssignInterceptor");
            EventReporter.reportSmartRouterResult(str, true, routeIntentProcessRouteIntent.getUrl(), "AssignInterceptor", strProcessAssignInterceptor, routeIntentProcessRouteIntent.getCreateTime());
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$open$0(String[] strArr, RouteIntent routeIntent, Map map, Context context, Boolean bool) {
        if (TextUtils.isEmpty(strArr[0])) {
            CallbackCenter.onMissed(routeIntent.getCallback(), routeIntent.getOriginUrl());
        } else {
            CallbackCenter.onMatched(routeIntent.getCallback(), routeIntent.getUrl());
        }
        appendPathParamsToExtra(routeIntent, map);
        IRoute route = getRoute(routeIntent, strArr[0]);
        if (route == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("aync RouteManager#Not support the route with url：");
            sb.append(routeIntent.getUrl());
            Logger.e(StringBuilderCache.release(sb));
            HashMap map2 = new HashMap();
            map2.put("routeIntent.uri", routeIntent.getUrl());
            Logger.e("aync RouteManager#Not support the route", map2);
            CallbackCenter.onFail(routeIntent.getCallback(), routeIntent.getOriginUrl(), "aync Not support the route");
            notifyOpenExceptionCallback(routeIntent.getOriginUrl(), "aync Not support the route", null);
            EventReporter.reportSmartRouterResult("open", false, routeIntent.getUrl(), "async route == null", "", routeIntent.getCreateTime());
            return;
        }
        try {
            route.open(context);
            EventReporter.reportSmartRouterResult("open", true, routeIntent.getUrl(), "async IRoute", route.getClass().getName(), routeIntent.getCreateTime());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ro.RouteManager", "lambda$open$0", "java/lang/Exception", ProfileManager.VERSION);
            String stackTraceString = Log.getStackTraceString(e);
            HashMap map3 = new HashMap();
            map3.put("context", context);
            map3.put("stacktrace", stackTraceString);
            Logger.e("aync Please check the scheme and its mapping class!!!", map3);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("aync Please check the scheme and its mapping class! stacktrace:\n");
            sb2.append(stackTraceString);
            String strRelease = StringBuilderCache.release(sb2);
            Logger.e(strRelease);
            CallbackCenter.onFail(routeIntent.getCallback(), routeIntent.getOriginUrl(), strRelease);
            notifyOpenExceptionCallback(routeIntent.getOriginUrl(), strRelease, e);
            String url = routeIntent.getUrl();
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("async IRoute#open error");
            sb3.append(e.getMessage());
            EventReporter.reportSmartRouterResult("open", false, url, StringBuilderCache.release(sb3), "", routeIntent.getCreateTime());
        }
    }
}
