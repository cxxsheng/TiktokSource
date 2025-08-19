package com.bytedance.router.route;

import android.app.Service;
import android.content.BroadcastReceiver;
import android.net.Uri;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.RoutesConfig;
import com.bytedance.router.util.Logger;

/* loaded from: classes3.dex */
public class RouteFactory {
    public static boolean isSchemeLegal(String str, RoutesConfig routesConfig) {
        if (str.equals(routesConfig.getScheme())) {
            return true;
        }
        String[] otherSchemes = routesConfig.getOtherSchemes();
        if (otherSchemes != null && otherSchemes.length > 0) {
            for (String str2 : otherSchemes) {
                if (str.equals(str2)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static BaseRoute createRoute(String str, String str2, RoutesConfig routesConfig) {
        if (TextUtils.isEmpty(str)) {
            Logger.e("RouteFactory#createRoute url is null!!!");
            return null;
        }
        Uri uri = Uri.parse(str);
        if (!uri.isHierarchical()) {
            Logger.e("RouteFactory#createRoute url is not illegal!!!");
            return null;
        }
        String scheme = uri.getScheme();
        if (TextUtils.isEmpty(scheme)) {
            Logger.e("RouteFactory#createRoute scheme is null!!!");
            return null;
        }
        String host = uri.getHost();
        if (TextUtils.isEmpty(host)) {
            Logger.e("RouteFactory#createRoute host is null!!!");
            return null;
        }
        if (!isSchemeLegal(scheme, routesConfig)) {
            Logger.e(String.format("RouteFactory#createRoute router cannot support this scheme protocol: %s\nRouteConfig:\n%s", str, routesConfig.toString()));
            return null;
        }
        if (host.startsWith("bt.")) {
            Class<? extends BaseRoute> routeClass = routesConfig.getRouteClass(host);
            if (routeClass == null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("RouteFactory#createRoute there is no route for this host: ");
                sb.append(host);
                Logger.e(StringBuilderCache.release(sb));
                return null;
            }
            try {
                return routeClass.newInstance();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ro.rou.RouteFactory", "createRoute", "java/lang/Exception", ProfileManager.VERSION);
                Logger.e("RouteFactory#createRoute routeClass new instance exception!!!");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return null;
            }
        }
        try {
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(str2);
            if (clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName != null) {
                if (Service.class.isAssignableFrom(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName)) {
                    return new ServiceRoute();
                }
                if (BroadcastReceiver.class.isAssignableFrom(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName)) {
                    return new BroadcastRoute();
                }
                if (IRouteAction.class.isAssignableFrom(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName)) {
                    return new ActionRoute(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName);
                }
            }
        } catch (ClassNotFoundException e2) {
            CatcherTrace.reportThrowable(e2, "c.b.ro.rou.RouteFactory", "createRoute", "java/lang/ClassNotFoundException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ro.rou.RouteFactory", "createRoute", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
        return new ActivityRoute();
    }
}
