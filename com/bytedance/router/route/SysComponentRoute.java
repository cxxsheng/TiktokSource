package com.bytedance.router.route;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.CallbackCenter;
import com.bytedance.router.RouteIntent;
import com.bytedance.router.util.Logger;

/* loaded from: classes44.dex */
public abstract class SysComponentRoute extends BaseRoute {
    public abstract void openComponent(Context context, Intent intent);

    @Override // com.bytedance.router.route.IRoute
    public void open(Context context) {
        ComponentName componentName;
        Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName;
        RouteIntent routeIntent = getRouteIntent();
        if (routeIntent == null) {
            CallbackCenter.onFail(null, "", "The RouteIntent is null");
            Logger.e("SysComponentRoute open routeIntent but the routeIntent is null!!!");
            return;
        }
        String targetClass = getTargetClass();
        if (TextUtils.isEmpty(targetClass)) {
            CallbackCenter.onFail(routeIntent.getCallback(), routeIntent.getOriginUrl(), "ClassPath is null");
            Logger.e("SysComponentRoute open routeIntent but the classPath is null!!!");
            return;
        }
        Intent extra = routeIntent.getExtra();
        if (extra == null) {
            CallbackCenter.onFail(routeIntent.getCallback(), routeIntent.getOriginUrl(), "Intent is null");
            Logger.e("SysComponentRoute open routeIntent but the intent is null!!!");
            return;
        }
        try {
            clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(targetClass);
        } catch (ClassNotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.b.ro.rou.SysComponentRoute", "op", "java/lang/ClassNotFoundException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        if (clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName == null) {
            componentName = new ComponentName(context.getPackageName(), targetClass);
        } else {
            componentName = new ComponentName(context, (Class<?>) clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName);
        }
        extra.setComponent(componentName);
        extra.setPackage(context.getPackageName());
        openComponent(context, extra);
        CallbackCenter.onSuccess(routeIntent.getCallback());
    }
}
