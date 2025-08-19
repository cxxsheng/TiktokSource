package com.ss.android.excitingvideo.utils;

import X.C21472218tp;
import android.content.Context;
import com.bytedance.android.ad.rewarded.spi.BDAServiceManager;
import com.ss.android.excitingvideo.IOpenWebListener;
import com.ss.android.excitingvideo.depend.IRouterDepend;
import com.ss.android.excitingvideo.model.BaseAd;
import com.ss.android.excitingvideo.model.RouterParams;
import com.ss.android.excitingvideo.monitor.ExcitingSdkMonitorUtils;
import kotlin.jvm.JvmStatic;
import org.json.JSONException;

/* loaded from: classes40.dex */
public final class RouterUtils {
    public static final RouterUtils INSTANCE = new RouterUtils();

    @JvmStatic
    public static final void open(Context context, RouterParams routerParams) throws JSONException {
        open(context, routerParams, 0);
    }

    @JvmStatic
    public static final void open(Context context, BaseAd baseAd) {
        open(context, baseAd, 0);
    }

    @JvmStatic
    public static final void open(Context context, BaseAd baseAd, int i) throws JSONException {
        if (baseAd == null) {
            return;
        }
        RouterParams.Companion.getClass();
        open(context, C21472218tp.LIZ(baseAd), i);
    }

    @JvmStatic
    public static final void open(Context context, RouterParams routerParams, int i) throws JSONException {
        if (context == null || routerParams == null) {
            return;
        }
        BaseAd baseAd = routerParams.getBaseAd();
        IRouterDepend iRouterDepend = (IRouterDepend) BDAServiceManager.getService(IRouterDepend.class, null);
        if (iRouterDepend != null && iRouterDepend.open(context, routerParams)) {
            ExcitingSdkMonitorUtils.monitorLogInfo(baseAd, 16, null, null, i);
            return;
        }
        IOpenWebListener iOpenWebListener = (IOpenWebListener) BDAServiceManager.getService(IOpenWebListener.class, null);
        if (iOpenWebListener != null) {
            iOpenWebListener.openWebUrl(context, routerParams.getOpenUrl(), routerParams.getWebUrl(), routerParams.getMicroAppUrl(), null, routerParams.getBaseAd());
        }
        ExcitingSdkMonitorUtils.monitorLogInfo(baseAd, 17, null, null, i);
    }
}
