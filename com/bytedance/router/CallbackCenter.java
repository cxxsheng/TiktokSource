package com.bytedance.router;

/* loaded from: classes44.dex */
public class CallbackCenter {
    public static void onSuccess(OpenResultCallback openResultCallback) {
        RouteManager.getInstance().getRouteCallbackProxy().onSuccess();
        if (openResultCallback != null) {
            openResultCallback.onSuccess();
        }
    }

    public static void onIntercept(OpenResultCallback openResultCallback, String str) {
        RouteManager.getInstance().getRouteCallbackProxy().onIntercept(str);
        if (openResultCallback != null) {
            openResultCallback.onIntercept(str);
        }
    }

    public static void onMatched(OpenResultCallback openResultCallback, String str) {
        RouteManager.getInstance().getRouteCallbackProxy().onMatched(str);
        if (openResultCallback != null) {
            openResultCallback.onMatched(str);
        }
    }

    public static void onMissed(OpenResultCallback openResultCallback, String str) {
        RouteManager.getInstance().getRouteCallbackProxy().onMissed(str);
        if (openResultCallback != null) {
            openResultCallback.onMissed(str);
        }
    }

    public static void onFail(OpenResultCallback openResultCallback, String str, String str2) {
        RouteManager.getInstance().getRouteCallbackProxy().onFail(str, str2);
        if (openResultCallback != null) {
            openResultCallback.onFail(str, str2);
        }
    }
}
