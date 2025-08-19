package com.bytedance.router;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.dynamic.RouterConfig;
import com.bytedance.router.dynamic.ServerParam;
import com.bytedance.router.mapping.SmartRouter$$Mapping;
import com.bytedance.router.path.DynamicPathUriMatcher;
import com.bytedance.router.util.Logger;
import com.bytedance.router.util.Util;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.hook.AsyncTaskHook;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes41.dex */
public class RouteMapper {
    public IConfigUpdateListener mConfigUpdateListener;
    public Context mContext;
    public IMappingInitializer mIMappingInitializer;
    public Map<String, String> mOriginMap;
    public ServerParam mServerParam;
    public final Object mRouteMapLock = new Object();
    public SmartRouter$$Mapping mSmartRouter$$Mapping = new SmartRouter$$Mapping();
    public AtomicBoolean mIsInited = new AtomicBoolean(false);
    public Map<String, String> mRouteMap = new HashMap(this.mSmartRouter$$Mapping.getMapSize() + 1, 1.0f);
    public Map<DynamicPathUriMatcher, String> mPathDynamicMap = new HashMap();
    public Map<String, List<String>> mRouteInterceptorMap = new HashMap();
    public List<String> mTestUrlList = new ArrayList();

    public interface IConfigUpdateListener {
        void onConfigChanged(RouterConfig routerConfig);
    }

    public void updateNetRouteConfig() {
    }

    public Map<String, String> getRouteMap() {
        return this.mRouteMap;
    }

    public ServerParam getServerParam() {
        return this.mServerParam;
    }

    public List<String> getTestUrlList() {
        return this.mTestUrlList;
    }

    public void requestRouteConfig() {
        ServerParam serverParam = this.mServerParam;
        if (serverParam != null && serverParam.isAvailable()) {
            AsyncTaskHook.execute(new Runnable() { // from class: com.bytedance.router.RouteMapper.2
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    RouteMapper.this.updateNetRouteConfig();
                }
            });
        } else {
            Logger.e("RouteMapper#requestRouteConfig serverParam is null or unavailable,You must use SmartRouter#init(Context, ServerParam) before !!!");
        }
    }

    private void initRouteMap() {
        synchronized (this.mRouteMapLock) {
            if (!this.mIsInited.get()) {
                this.mSmartRouter$$Mapping.init(this.mRouteMap);
                updatePathDynamicMapping(this.mRouteMap);
                this.mSmartRouter$$Mapping.initInterceptorMap(this.mRouteInterceptorMap);
                this.mIsInited.set(true);
            }
        }
    }

    public void loadLocalRouteConfig() {
        String string = KevaSpAopHook.getSharedPreferences(this.mContext, "smartrouter_conf", 0).getString("smartrouter_config", "");
        if (!TextUtils.isEmpty(string)) {
            RouterConfig routerConfigLoad = RouterConfig.load(string);
            if (this.mConfigUpdateListener != null && routerConfigLoad != null && !RouterConfig.isExpired(this.mContext, routerConfigLoad)) {
                this.mConfigUpdateListener.onConfigChanged(routerConfigLoad);
                if (Logger.isDebug()) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Load local routerConfig: ");
                    sb.append(string);
                    Logger.d(StringBuilderCache.release(sb));
                }
            }
        }
    }

    public void setCustomInitializer(IMappingInitializer iMappingInitializer) {
        this.mIMappingInitializer = iMappingInitializer;
    }

    public void init(Context context) {
        init(context, null, null);
    }

    private void initDynamicRoutes(ServerParam serverParam) {
        this.mServerParam = serverParam;
        if (serverParam != null && serverParam.isAvailable()) {
            AsyncTaskHook.execute(new Runnable() { // from class: com.bytedance.router.RouteMapper.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    RouteMapper.this.loadLocalRouteConfig();
                    RouteMapper.this.updateNetRouteConfig();
                }
            });
        } else {
            Logger.e("RouteMapper#initDynamicRoutes serverParam is null or unavailable!!!");
        }
    }

    public List<String> getInterceptorList(String str) {
        if (this.mRouteInterceptorMap == null) {
            return null;
        }
        return this.mRouteInterceptorMap.get(Util.getRealRouteUrl(str));
    }

    public void updateMapping(Map<String, String> map) {
        synchronized (this.mRouteMapLock) {
            if (this.mOriginMap == null) {
                HashMap map2 = new HashMap();
                this.mOriginMap = map2;
                map2.putAll(this.mRouteMap);
                HashMap map3 = new HashMap();
                map3.putAll(map);
                updatePathDynamicMapping(map3);
                this.mRouteMap.putAll(map3);
            } else {
                HashMap map4 = new HashMap();
                map4.putAll(this.mOriginMap);
                map4.putAll(map);
                updatePathDynamicMapping(map4);
                this.mRouteMap = map4;
            }
        }
    }

    public void updatePathDynamicMapping(Map<String, String> map) {
        if (this.mPathDynamicMap == null) {
            this.mPathDynamicMap = new HashMap();
        }
        this.mPathDynamicMap.clear();
        for (Map.Entry<String, String> entry : map.entrySet()) {
            String key = entry.getKey();
            if (key.contains("{") && key.contains("}")) {
                String value = entry.getValue();
                this.mPathDynamicMap.put(new DynamicPathUriMatcher(key), value);
            }
        }
    }

    public boolean loadModuleMapping(String str) throws IllegalAccessException, InstantiationException {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("loadModuleMapping() called with: moduleName = [");
        sb.append(str);
        sb.append("]");
        Logger.i(StringBuilderCache.release(sb));
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            Object objNewInstance = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(String.format("com.bytedance.router.generator.mapping.SmartrouterMapping$$%s", str)).newInstance();
            if (objNewInstance instanceof IMappingInitializer) {
                synchronized (this.mRouteMapLock) {
                    ((IMappingInitializer) objNewInstance).init(this.mRouteMap);
                    ((IMappingInitializer) objNewInstance).initInterceptorMap(this.mRouteInterceptorMap);
                }
                return true;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ro.RouteMapper", "loadModuleMapping", "java/lang/Exception", ProfileManager.VERSION);
            Logger.printException(e);
        }
        try {
            Object objNewInstance2 = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(String.format("com.bytedance.router.mapping.SmartRouter$$Mapping$$%s", str.replace(".", "_"))).newInstance();
            if (objNewInstance2 instanceof IMappingInitializer) {
                synchronized (this.mRouteMapLock) {
                    ((IMappingInitializer) objNewInstance2).init(this.mRouteMap);
                    ((IMappingInitializer) objNewInstance2).initInterceptorMap(this.mRouteInterceptorMap);
                }
                return true;
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.ro.RouteMapper", "loadModuleMapping", "java/lang/Exception", ProfileManager.VERSION);
            Logger.printException(e2);
        }
        return false;
    }

    private String tryFindTargetClassByDynamic(String str, Map<String, String> map) {
        for (Map.Entry<DynamicPathUriMatcher, String> entry : this.mPathDynamicMap.entrySet()) {
            if (entry.getKey().match(str, map)) {
                return entry.getValue();
            }
        }
        return "";
    }

    public String getTargetClass(String str, Map<String, String> map) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        String targetClassFromUri = getTargetClassFromUri(str, map);
        if (TextUtils.isEmpty(targetClassFromUri) && !this.mIsInited.get()) {
            initRouteMap();
            targetClassFromUri = getTargetClassFromUri(str, map);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RouteMapper#getTargetClass url: ");
        sb.append(str);
        sb.append("  |  targetClass: ");
        sb.append(targetClassFromUri);
        Logger.d(StringBuilderCache.release(sb));
        return targetClassFromUri;
    }

    private String getTargetClassFromUri(String str, Map<String, String> map) {
        String realRouteUrl = Util.getRealRouteUrl(str);
        String str2 = this.mRouteMap.get(realRouteUrl);
        if (TextUtils.isEmpty(str2) && realRouteUrl.endsWith("/") && realRouteUrl.length() > 1) {
            realRouteUrl = realRouteUrl.substring(0, realRouteUrl.length() - 1);
            str2 = this.mRouteMap.get(realRouteUrl);
        }
        if (TextUtils.isEmpty(str2)) {
            realRouteUrl = Util.getRouteUrl(str);
            str2 = this.mRouteMap.get(realRouteUrl);
        }
        if (TextUtils.isEmpty(str2) && realRouteUrl.endsWith("/") && realRouteUrl.length() > 1) {
            str2 = this.mRouteMap.get(realRouteUrl.substring(0, realRouteUrl.length() - 1));
        }
        if (TextUtils.isEmpty(str2)) {
            return tryFindTargetClassByDynamic(str, map);
        }
        return str2;
    }

    public void init(Context context, ServerParam serverParam, IConfigUpdateListener iConfigUpdateListener) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RouteMapper#init RouteMapper ");
        sb.append(Log.getStackTraceString(new Throwable()));
        Logger.d(StringBuilderCache.release(sb));
        this.mContext = context;
        this.mConfigUpdateListener = iConfigUpdateListener;
        if (!this.mIsInited.get()) {
            initRouteMap();
        }
        Logger.d(String.format("RouteMapper#loadMappingByRouter routes: %d .", Integer.valueOf(this.mRouteMap.size())));
        if (serverParam != null) {
            initDynamicRoutes(serverParam);
        }
    }
}
