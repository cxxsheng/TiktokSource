package com.bytedance.framwork.core.sdkmonitor;

import O.O;
import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.framwork.core.sdklib.apm6.safety.CustomExceptionHelper;
import com.bytedance.framwork.core.sdklib.util.ListUtils;
import com.bytedance.framwork.core.sdkmonitor.SDKMonitor;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.IHttpService;
import com.bytedance.services.apm.api.QuotaHelper;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public class SDKMonitorUtils {
    public static ConcurrentHashMap<String, SDKMonitor> sAidToMonitorCommon = new ConcurrentHashMap<>();
    public static ConcurrentHashMap<String, List<String>> sAidToDefaultReportUrl = new ConcurrentHashMap<>();
    public static ConcurrentHashMap<String, List<String>> sAidToConfigUrl = new ConcurrentHashMap<>();
    public static final Object[] LOCKS = new Object[16];

    public static String getSdkVersion() {
        return "2.0.47-rc.1-douyin";
    }

    static {
        int i = 0;
        while (true) {
            Object[] objArr = LOCKS;
            if (i < objArr.length) {
                objArr[i] = new Object();
                i++;
            } else {
                return;
            }
        }
    }

    public static void setHostAid(String str) {
        SDKMonitor.setHostAid(str);
    }

    public static void setHttpService(IHttpService iHttpService) {
        SDKMonitor.setHttpService(iHttpService);
    }

    public static SDKMonitor getInstance(String str) {
        SDKMonitor sDKMonitor;
        if (!TextUtils.isEmpty(str)) {
            int iHashCode = str.hashCode();
            Object[] objArr = LOCKS;
            synchronized (objArr[iHashCode % objArr.length]) {
                sDKMonitor = sAidToMonitorCommon.get(str);
                if (sDKMonitor == null) {
                    sDKMonitor = new SDKMonitor(str);
                    sAidToMonitorCommon.put(str, sDKMonitor);
                }
            }
            return sDKMonitor;
        }
        throw new IllegalArgumentException("param 'aid' is not allowed to assign empty string");
    }

    public static List<String> convertReportUrl(List<String> list) {
        LinkedList linkedList = new LinkedList();
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            try {
                URL url = new URL(it.next());
                new StringBuilder();
                String strC = O.C("https://", url.getHost());
                new StringBuilder();
                linkedList.add(O.C(strC, "/monitor/collect/"));
            } catch (MalformedURLException e) {
                CatcherTrace.reportThrowable(e, "c.b.framwork.co.sdkmonitor.SDKMonitorUtils", "convertReportUrl", "java/net/MalformedURLException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        return linkedList;
    }

    public static void setDeafultReportUrl(String str, List<String> list) {
        if (!TextUtils.isEmpty(str) && !ListUtils.isEmpty(list)) {
            int iHashCode = str.hashCode();
            Object[] objArr = LOCKS;
            synchronized (objArr[iHashCode % objArr.length]) {
                sAidToDefaultReportUrl.put(str, convertReportUrl(list));
            }
        }
    }

    public static void setDefaultReportUrl(String str, List<String> list) {
        if (!TextUtils.isEmpty(str) && !ListUtils.isEmpty(list)) {
            int iHashCode = str.hashCode();
            Object[] objArr = LOCKS;
            synchronized (objArr[iHashCode % objArr.length]) {
                sAidToDefaultReportUrl.put(str, convertReportUrl(list));
                try {
                    String host = new URL(list.get(0)).getHost();
                    CustomExceptionHelper.setHost(O.C("https://", host));
                    QuotaHelper.setSdkMonitorHost(host);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.framwork.co.sdkmonitor.SDKMonitorUtils", "setDefaultReportUrl", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        }
    }

    public static void setConfigUrl(String str, List<String> list) {
        if (!TextUtils.isEmpty(str) && !ListUtils.isEmpty(list)) {
            int iHashCode = str.hashCode();
            Object[] objArr = LOCKS;
            synchronized (objArr[iHashCode % objArr.length]) {
                try {
                    String host = new URL(list.get(0)).getHost();
                    CustomExceptionHelper.setHost(O.C("https://", host));
                    QuotaHelper.setSdkMonitorHost(host);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.framwork.co.sdkmonitor.SDKMonitorUtils", "setConfigUrl", "java/lang/Exception", ProfileManager.VERSION);
                }
                LinkedList linkedList = new LinkedList();
                Iterator<String> it = list.iterator();
                while (it.hasNext()) {
                    try {
                        URL url = new URL(it.next());
                        new StringBuilder();
                        String strC = O.C("https://", url.getHost());
                        new StringBuilder();
                        linkedList.add(O.C(strC, "/monitor/appmonitor/v5/batch_settings"));
                    } catch (MalformedURLException e2) {
                        CatcherTrace.reportThrowable(e2, "c.b.framwork.co.sdkmonitor.SDKMonitorUtils", "setConfigUrl", "java/net/MalformedURLException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                    }
                }
                sAidToConfigUrl.put(str, linkedList);
            }
        }
    }

    public static void init(Context context, String str, JSONObject jSONObject, SDKMonitor.IGetCommonParams iGetCommonParams) {
        if (context == null) {
            return;
        }
        if (!TextUtils.isEmpty(str)) {
            if (jSONObject != null) {
                int iHashCode = str.hashCode();
                Object[] objArr = LOCKS;
                synchronized (objArr[iHashCode % objArr.length]) {
                    if (sAidToMonitorCommon.get(str) != null && sAidToMonitorCommon.get(str).isHasInit()) {
                        return;
                    }
                    SDKMonitor sDKMonitor = sAidToMonitorCommon.get(str);
                    if (sDKMonitor == null) {
                        sDKMonitor = new SDKMonitor(str);
                        sAidToMonitorCommon.put(str, sDKMonitor);
                    }
                    sDKMonitor.resetConfigUrls(sAidToConfigUrl.remove(str));
                    sDKMonitor.resetReportUrls(sAidToDefaultReportUrl.remove(str));
                    sDKMonitor.init(context, jSONObject, iGetCommonParams);
                    return;
                }
            }
            throw new IllegalArgumentException("param 'headerInfo' is not allowed to be null");
        }
        throw new IllegalArgumentException("param 'aid' is not allowed to assigned empty string");
    }

    public static void initMonitor(Context context, String str, JSONObject jSONObject, SDKMonitor.IGetExtendParams iGetExtendParams) {
        if (context == null) {
            return;
        }
        if (!TextUtils.isEmpty(str)) {
            if (jSONObject != null) {
                int iHashCode = str.hashCode();
                Object[] objArr = LOCKS;
                synchronized (objArr[iHashCode % objArr.length]) {
                    if (sAidToMonitorCommon.get(str) != null && sAidToMonitorCommon.get(str).isHasInit()) {
                        return;
                    }
                    SDKMonitor sDKMonitor = sAidToMonitorCommon.get(str);
                    if (sDKMonitor == null) {
                        sDKMonitor = new SDKMonitor(str);
                        sAidToMonitorCommon.put(str, sDKMonitor);
                    }
                    sDKMonitor.resetConfigUrls(sAidToConfigUrl.remove(str));
                    sDKMonitor.resetReportUrls(sAidToDefaultReportUrl.remove(str));
                    sDKMonitor.init(context, jSONObject, iGetExtendParams);
                    return;
                }
            }
            throw new IllegalArgumentException("param 'headerInfo' is not allowed to be null");
        }
        throw new IllegalArgumentException("param 'aid' is not allowed to assigned empty string");
    }
}
