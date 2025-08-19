package com.bytedance.router.route;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.CallbackCenter;
import com.bytedance.router.OpenResultCallback;

/* loaded from: classes44.dex */
public class ActionRoute extends BaseRoute {
    public IRouteAction mMethodRoute;

    public ActionRoute(Class cls) {
        try {
            this.mMethodRoute = (IRouteAction) cls.newInstance();
        } catch (IllegalAccessException e) {
            CatcherTrace.reportThrowable(e, "c.b.ro.rou.ActionRoute", "<i", "java/lang/IllegalAccessException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        } catch (InstantiationException e2) {
            CatcherTrace.reportThrowable(e2, "c.b.ro.rou.ActionRoute", "<i", "java/lang/InstantiationException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
        }
    }

    @Override // com.bytedance.router.route.IRoute
    public void open(Context context) {
        IRouteAction iRouteAction = this.mMethodRoute;
        if (iRouteAction != null) {
            Object objOpen = iRouteAction.open(context, getUrl(), getParams());
            OpenResultCallback callback = getRouteIntent().getCallback();
            if (callback != null) {
                callback.onActionResult(objOpen);
            }
            CallbackCenter.onSuccess(callback);
        }
    }
}
