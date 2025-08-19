package com.huawei.hms.support.hianalytics;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.huawei.hms.android.SystemUtils;
import com.huawei.hms.common.internal.RequestHeader;
import com.huawei.hms.common.internal.ResponseHeader;
import com.huawei.hms.common.internal.TransactionIdCreater;
import com.huawei.hms.support.log.HMSLog;
import com.huawei.hms.utils.Util;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes3.dex */
public class HiAnalyticsUtil {
    public static final Object a = new Object();
    public static HiAnalyticsUtil b;
    public static HiAnalyticsUtils c;

    public static HiAnalyticsUtil getInstance() {
        HiAnalyticsUtil hiAnalyticsUtil;
        synchronized (a) {
            if (b == null) {
                b = new HiAnalyticsUtil();
                c = HiAnalyticsUtils.getInstance();
            }
            hiAnalyticsUtil = b;
        }
        return hiAnalyticsUtil;
    }

    public boolean hasError() {
        if (!SystemUtils.isChinaROM()) {
            HMSLog.i("HiAnalyticsUtil", "not ChinaROM ");
            return true;
        }
        return false;
    }

    public static String versionCodeToName(String str) {
        return HiAnalyticsUtils.versionCodeToName(str);
    }

    public boolean hasError(Context context) {
        return c.hasError(context);
    }

    public static Map<String, String> getMapFromForegroundResponseHeader(ResponseHeader responseHeader) {
        HashMap map = new HashMap();
        if (responseHeader == null) {
            return map;
        }
        map.put("transId", responseHeader.getTransactionId());
        map.put("appid", responseHeader.getActualAppID());
        map.put("service", responseHeader.getSrvName());
        map.put("apiName", responseHeader.getApiName());
        map.put("package", responseHeader.getPkgName());
        map.put("statusCode", String.valueOf(responseHeader.getStatusCode()));
        map.put("result", String.valueOf(responseHeader.getErrorCode()));
        map.put("errorReason", responseHeader.getErrorReason());
        map.put("callTime", String.valueOf(System.currentTimeMillis()));
        map.put("baseVersion", "6.4.0.302");
        return map;
    }

    public Map<String, String> getMapFromForegroundRequestHeader(RequestHeader requestHeader) {
        HashMap map = new HashMap();
        if (requestHeader == null) {
            return map;
        }
        map.put("transId", requestHeader.getTransactionId());
        map.put("appid", requestHeader.getActualAppID());
        map.put("service", requestHeader.getSrvName());
        map.put("apiName", requestHeader.getApiName());
        map.put("package", requestHeader.getPkgName());
        map.put("callTime", String.valueOf(System.currentTimeMillis()));
        map.put("baseVersion", "6.4.0.302");
        return map;
    }

    public Map<String, String> getMapFromRequestHeader(RequestHeader requestHeader) {
        HashMap map = new HashMap();
        if (requestHeader == null) {
            return map;
        }
        map.put("transId", requestHeader.getTransactionId());
        map.put("appid", requestHeader.getActualAppID());
        map.put("service", requestHeader.getSrvName());
        String apiName = requestHeader.getApiName();
        if (!TextUtils.isEmpty(apiName)) {
            String[] strArrSplit = apiName.split("\\.");
            if (strArrSplit.length >= 2) {
                map.put("apiName", strArrSplit[1]);
            }
        }
        map.put("package", requestHeader.getPkgName());
        map.put("callTime", String.valueOf(System.currentTimeMillis()));
        map.put("baseVersion", "6.4.0.302");
        return map;
    }

    public static Map<String, String> getMapFromRequestHeader(ResponseHeader responseHeader) {
        HashMap map = new HashMap();
        if (responseHeader == null) {
            return map;
        }
        map.put("transId", responseHeader.getTransactionId());
        map.put("appid", responseHeader.getActualAppID());
        map.put("service", responseHeader.getSrvName());
        String apiName = responseHeader.getApiName();
        if (!TextUtils.isEmpty(apiName)) {
            String[] strArrSplit = apiName.split("\\.");
            if (strArrSplit.length >= 2) {
                map.put("apiName", strArrSplit[1]);
            }
        }
        map.put("package", responseHeader.getPkgName());
        map.put("statusCode", String.valueOf(responseHeader.getStatusCode()));
        map.put("result", String.valueOf(responseHeader.getErrorCode()));
        map.put("errorReason", responseHeader.getErrorReason());
        map.put("callTime", String.valueOf(System.currentTimeMillis()));
        map.put("baseVersion", "6.4.0.302");
        return map;
    }

    private String a(Context context, String str) {
        String packageName = context.getPackageName();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("01|");
        sb.append("");
        sb.append("|");
        sb.append(packageName);
        sb.append("|");
        sb.append(Util.getAppId(context));
        sb.append("|");
        sb.append(60400302);
        sb.append("|");
        sb.append(str);
        return StringBuilderCache.release(sb);
    }

    public Map<String, String> getMapForBi(Context context, String str) {
        HashMap map = new HashMap();
        String[] strArrSplit = str.split("\\.");
        if (strArrSplit.length >= 2) {
            String str2 = strArrSplit[0];
            String str3 = strArrSplit[1];
            String appId = Util.getAppId(context);
            map.put("transId", TransactionIdCreater.getId(appId, str));
            map.put("appid", appId);
            map.put("service", str2);
            map.put("apiName", str3);
            map.put("package", context.getPackageName());
            map.put("version", "6.4.0.302");
            map.put("callTime", String.valueOf(System.currentTimeMillis()));
        }
        return map;
    }

    public void onBuoyEvent(Context context, String str, String str2) {
        c.onBuoyEvent(context, str, str2);
    }

    public void onEvent(Context context, String str, Map<String, String> map) {
        c.onEvent(context, str, map);
    }

    public void onEvent2(Context context, String str, String str2) {
        c.onEvent2(context, str, str2);
    }

    public void onNewEvent(Context context, String str, Map map) {
        c.onNewEvent(context, str, map);
    }

    public void onEvent(Context context, String str, String str2) {
        if (context != null) {
            onEvent2(context, str, a(context, str2));
        }
    }
}
