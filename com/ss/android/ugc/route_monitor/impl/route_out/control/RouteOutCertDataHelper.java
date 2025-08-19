package com.ss.android.ugc.route_monitor.impl.route_out.control;

import X.C1254020id3;
import X.C1254150idG;
import X.C1254630ie2;
import X.C599902Fm;
import android.app.Activity;
import android.app.Application;
import android.content.Intent;
import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.route_monitor.utils.Logger;
import java.util.Map;

/* loaded from: classes21.dex */
public final class RouteOutCertDataHelper {
    public static final RouteOutCertDataHelper INSTANCE = new RouteOutCertDataHelper();

    public final void removeNotifiedRouteOutCertId(String str) {
        Application application = C1254020id3.LIZ;
        C1254150idG c1254150idG = new C1254150idG(false, str, 6);
        C1254630ie2 c1254630ie2 = C1254020id3.LJI;
        synchronized (c1254630ie2) {
            c1254630ie2.remove(c1254150idG);
        }
    }

    public final void injectBizReportParamsToIntent(Intent intent, Map map) {
        intent.putExtra("route_out_biz_report_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(C599902Fm.LJFF(map)));
    }

    public final void injectRouteOutCertIdToIntent(String str, Intent intent) {
        Logger logger = Logger.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("injectRouteOutCertIdToIntent() called with: certId = ");
        sb.append(str);
        sb.append(", intent = ");
        sb.append(intent);
        logger.i("RouteOutCertDataHelper", StringBuilderCache.release(sb));
        if (str.length() == 0) {
            logger.w("RouteOutCertDataHelper", "injectRouteOutCertIdToIntent() called with empty certId");
        } else {
            intent.putExtra("ug_open_third_app_cert_id", str);
        }
    }

    public final void injectRouteOutCertIdToIntentData(Intent intent, String str) {
        Logger logger = Logger.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("injectRouteOutCertIdToIntentData() called with: certId = ");
        sb.append(str);
        sb.append(", intent = ");
        sb.append(intent);
        logger.i("RouteOutCertDataHelper", StringBuilderCache.release(sb));
        if (str.length() == 0) {
            logger.w("RouteOutCertDataHelper", "injectRouteOutCertIdToIntentData() called with empty certId");
            return;
        }
        Uri data = intent.getData();
        if (data != null) {
            if (data.isOpaque()) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("injectRouteOutCertIdToIntentData() called with: certId = ");
                sb2.append(str);
                sb2.append(", intent#data is isOpaque, return");
                logger.w("RouteOutCertDataHelper", StringBuilderCache.release(sb2));
                return;
            }
            intent.setData(data.buildUpon().appendQueryParameter("ug_open_third_app_cert_id", Uri.encode(str)).build());
        }
    }

    public final void notifyRouteOutCertIdOnce(String str, Map<String, ? extends Object> map, Map<String, ? extends Object> map2) {
        boolean z = true;
        if (str.length() == 0) {
            Logger.LIZJ.w("RouteOutCertDataHelper", "notifyRouteOutCertIdOnce() called with empty certId");
        } else {
            Application application = C1254020id3.LIZ;
            C1254020id3.LJIIJJI(null, new C1254150idG(z, str, 4), map2, map);
        }
    }

    public final void notifyRouteOutCertId(String str, Map<String, ? extends Object> map, Activity activity, Map<String, ? extends Object> map2) {
        notifyRouteOutCertId(activity, new C1254150idG(false, str, 6), map, map2);
    }

    public final void notifyRouteOutCertId(Activity activity, C1254150idG c1254150idG, Map map, Map map2) {
        if (c1254150idG.LJ.length() == 0) {
            Logger.LIZJ.w("RouteOutCertDataHelper", "notifyRouteOutCertId() called with empty certId");
        } else {
            Application application = C1254020id3.LIZ;
            C1254020id3.LJIIJJI(activity, c1254150idG, map2, map);
        }
    }
}
