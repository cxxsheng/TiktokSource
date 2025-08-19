package com.bytedance.router;

import O.O;
import android.content.Context;
import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.interceptor.IInterceptor;
import com.bytedance.router.interceptor.RewriteManager;
import com.bytedance.router.util.Logger;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes44.dex */
public class InterceptorArchOptHelper {
    public static List<IInterceptor> commonInterceptorList;
    public static List<IInterceptor> commonListenInterceptorList;
    public static final Map<String, List<IInterceptor>> bizInterceptorMap = new ConcurrentHashMap();
    public static final Object commonInterceptorLock = new Object();
    public static final Object commonListenInterceptorLock = new Object();

    public static List<IInterceptor> getOrInitCommonInterceptorList() {
        if (commonInterceptorList == null) {
            commonInterceptorList = RouteManagerDefaultConfigProvider.getCommonInterceptor();
            addInternalCommonInterceptor();
        }
        return commonInterceptorList;
    }

    public static List<IInterceptor> getOrInitCommonListenInterceptorList() {
        if (commonListenInterceptorList == null) {
            commonListenInterceptorList = RouteManagerDefaultConfigProvider.getCommonListenInterceptor();
        }
        return commonListenInterceptorList;
    }

    public static void addInternalCommonInterceptor() {
        if (RouteManager.getInstance().getExpConfig().enableInterceptorArchOpt) {
            if (InterceptManager.mRewriteManager == null) {
                InterceptManager.mRewriteManager = new RewriteManager();
            }
            if (!commonInterceptorList.contains(InterceptManager.mRewriteManager)) {
                commonInterceptorList.add(InterceptManager.mRewriteManager);
            }
        }
    }

    public static boolean whetherInterceptByCommon(RouteIntent routeIntent) {
        routeIntent.curInterceptorExecMode = 1;
        return whetherIntercept(routeIntent, getOrInitCommonInterceptorList());
    }

    public static boolean whetherInterceptByCommonListen(RouteIntent routeIntent) {
        routeIntent.curInterceptorExecMode = 2;
        return whetherIntercept(routeIntent, getOrInitCommonListenInterceptorList());
    }

    public static List<IInterceptor> getOrInitBizInterceptor(String str) {
        Map<String, List<IInterceptor>> map = bizInterceptorMap;
        List<IInterceptor> list = map.get(str);
        if (list == null) {
            List<IInterceptor> bizInterceptorByHostPath = RouteManagerDefaultConfigProvider.getBizInterceptorByHostPath(str);
            map.put(str, bizInterceptorByHostPath);
            return bizInterceptorByHostPath;
        }
        return list;
    }

    public static boolean whetherInterceptByBizInterceptor(RouteIntent routeIntent) {
        String url;
        if (routeIntent == null) {
            url = "";
        } else {
            url = routeIntent.getUrl();
        }
        try {
            List<IInterceptor> orInitBizInterceptor = getOrInitBizInterceptor(Uri.parse(url).getHost());
            routeIntent.curInterceptorExecMode = 3;
            return whetherIntercept(routeIntent, orInitBizInterceptor);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ro.InterceptorArchOptHelper", "whetherInterceptByBizInterceptor", "java/lang/Throwable", ProfileManager.VERSION);
            HashMap map = new HashMap();
            map.put("routeIntent.uri", url);
            Logger.w("whetherInterceptByBizInterceptor() interceptor, error", map);
            return false;
        }
    }

    public static boolean whetherIntercept(RouteIntent routeIntent, List<IInterceptor> list) {
        if (list != null && !list.isEmpty()) {
            Iterator<IInterceptor> it = list.iterator();
            while (it.hasNext()) {
                if (it.next().matchInterceptRules(routeIntent)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static String execBizInterceptor(Context context, RouteIntent routeIntent) {
        String url;
        String str = "";
        if (routeIntent == null) {
            url = "";
        } else {
            url = routeIntent.getUrl();
        }
        try {
            Uri uri = Uri.parse(url);
            String host = uri.getHost();
            String path = uri.getPath();
            new StringBuilder();
            if (host == null) {
                host = "";
            }
            if (path != null) {
                str = path;
            }
            List<IInterceptor> orInitBizInterceptor = getOrInitBizInterceptor(O.C(host, str));
            if (orInitBizInterceptor.isEmpty()) {
                return null;
            }
            routeIntent.curInterceptorExecMode = 3;
            return execBizInterceptorList(orInitBizInterceptor, context, routeIntent);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ro.InterceptorArchOptHelper", "execBizInterceptor", "java/lang/Throwable", ProfileManager.VERSION);
            HashMap map = new HashMap();
            map.put("context", context);
            map.put("routeIntent.uri", url);
            Logger.w("execCommonInterceptor() interceptor, error", map);
            return null;
        }
    }

    public static String execCommonInterceptor(Context context, RouteIntent routeIntent) {
        String url;
        if (routeIntent == null) {
            url = "";
        } else {
            url = routeIntent.getUrl();
        }
        HashMap map = new HashMap();
        map.put("context", context);
        map.put("routeIntent.uri", url);
        synchronized (commonInterceptorLock) {
            getOrInitCommonInterceptorList();
            if (commonInterceptorList.isEmpty()) {
                return null;
            }
            routeIntent.curInterceptorExecMode = 1;
            for (IInterceptor iInterceptor : commonInterceptorList) {
                if (iInterceptor.matchInterceptRules(routeIntent)) {
                    map.put("interceptor", iInterceptor.getName());
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("execCommonInterceptor() matchInterceptRules by ");
                    sb.append(iInterceptor.getName());
                    Logger.i(StringBuilderCache.release(sb), map);
                    if (iInterceptor.onInterceptRoute(context, routeIntent)) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("execCommonInterceptor() onInterceptRoute by ");
                        sb2.append(iInterceptor.getName());
                        Logger.i(StringBuilderCache.release(sb2), map);
                        return iInterceptor.getName();
                    }
                }
            }
            return null;
        }
    }

    public static void execCommonListenInterceptor(Context context, RouteIntent routeIntent) {
        String url;
        if (routeIntent == null) {
            url = "";
        } else {
            url = routeIntent.getUrl();
        }
        HashMap map = new HashMap();
        map.put("context", context);
        map.put("routeIntent.uri", url);
        synchronized (commonListenInterceptorLock) {
            getOrInitCommonListenInterceptorList();
            if (commonListenInterceptorList.isEmpty()) {
                return;
            }
            routeIntent.curInterceptorExecMode = 2;
            for (IInterceptor iInterceptor : commonListenInterceptorList) {
                if (iInterceptor.matchInterceptRules(routeIntent)) {
                    map.put("interceptor", iInterceptor.getName());
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("execListenInterceptor() matchInterceptRules by ");
                    sb.append(iInterceptor.getName());
                    Logger.i(StringBuilderCache.release(sb), map);
                    if (iInterceptor.onInterceptRoute(context, routeIntent)) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("execListenInterceptor() onInterceptRoute by ");
                        sb2.append(iInterceptor.getName());
                        Logger.i(StringBuilderCache.release(sb2), map);
                    }
                }
            }
        }
    }

    public static String execBizInterceptorList(List<IInterceptor> list, Context context, RouteIntent routeIntent) {
        for (IInterceptor iInterceptor : list) {
            if (iInterceptor.matchInterceptRules(routeIntent)) {
                HashMap map = new HashMap();
                map.put("interceptor", iInterceptor.getName());
                StringBuilder sb = StringBuilderCache.get();
                sb.append("execBizInterceptorList() matchInterceptRules by ");
                sb.append(iInterceptor.getName());
                Logger.i(StringBuilderCache.release(sb), map);
                if (iInterceptor.onInterceptRoute(context, routeIntent)) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("execBizInterceptorList() return by ");
                    sb2.append(iInterceptor.getName());
                    Logger.i(StringBuilderCache.release(sb2), map);
                    return iInterceptor.getName();
                }
            }
        }
        return null;
    }
}
