package com.sina.weibo.sdk.statistic;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.sina.weibo.sdk.utils.LogUtil;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class LogBuilder {
    public static boolean isDataValid(long j, long j2) {
        return j - j2 < 86400000;
    }

    /* renamed from: com.sina.weibo.sdk.statistic.LogBuilder$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] $SwitchMap$com$sina$weibo$sdk$statistic$LogType;

        static {
            int[] iArr = new int[LogType.values().length];
            $SwitchMap$com$sina$weibo$sdk$statistic$LogType = iArr;
            try {
                iArr[LogType.SESSION_START.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$sina$weibo$sdk$statistic$LogType[LogType.SESSION_END.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$sina$weibo$sdk$statistic$LogType[LogType.FRAGMENT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$sina$weibo$sdk$statistic$LogType[LogType.EVENT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$sina$weibo$sdk$statistic$LogType[LogType.ACTIVITY.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$sina$weibo$sdk$statistic$LogType[LogType.APP_AD_START.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    public static String getPageLogs(CopyOnWriteArrayList<PageLog> copyOnWriteArrayList) {
        StringBuilder sb = new StringBuilder();
        Iterator<PageLog> it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(getLogInfo(it.next())));
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        }
        return sb.toString();
    }

    public static String getVersion(Context context) {
        try {
            PackageInfo packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(context.getPackageManager(), context.getPackageName(), 0);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("versionName: ");
            sb.append(packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo.versionName);
            LogUtil.i("WBAgent", StringBuilderCache.release(sb));
            return packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo.versionName;
        } catch (PackageManager.NameNotFoundException e) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Could not read versionName from AndroidManifest.xml.");
            sb2.append(e);
            LogUtil.e("WBAgent", StringBuilderCache.release(sb2));
            return null;
        }
    }

    public static String buildUploadLogs(String str) {
        String appLogs = LogFileUtil.getAppLogs(LogFileUtil.getAppLogPath("app_logs"));
        if (TextUtils.isEmpty(appLogs) && TextUtils.isEmpty(str)) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("{applogs:[");
        if (!TextUtils.isEmpty(appLogs)) {
            sb.append(appLogs);
        }
        if (!TextUtils.isEmpty(str)) {
            sb.append(str);
        }
        if (sb.charAt(sb.length() - 1) == ',') {
            sb.replace(sb.length() - 1, sb.length(), "");
        }
        sb.append("]}");
        return sb.toString();
    }

    public static String getAppKey(Context context) {
        try {
            ApplicationInfo applicationInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo(context.getPackageManager(), context.getPackageName(), 128);
            if (applicationInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo != null) {
                Object obj = applicationInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo.metaData.get("WEIBO_APPKEY");
                if (obj != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("APPKEY: ");
                    sb.append(String.valueOf(obj));
                    LogUtil.i("WBAgent", StringBuilderCache.release(sb));
                    return String.valueOf(obj);
                }
                LogUtil.e("WBAgent", "Could not read WEIBO_APPKEY meta-data from AndroidManifest.xml.");
                return null;
            }
            return null;
        } catch (Exception e) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Could not read WEIBO_APPKEY meta-data from AndroidManifest.xml.");
            sb2.append(e);
            LogUtil.e("WBAgent", StringBuilderCache.release(sb2));
            return null;
        }
    }

    public static String getChannel(Context context) {
        try {
            ApplicationInfo applicationInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo(context.getPackageManager(), context.getPackageName(), 128);
            if (applicationInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo != null) {
                String string = applicationInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo.metaData.getString("WEIBO_CHANNEL");
                if (string != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("CHANNEL: ");
                    sb.append(string.trim());
                    LogUtil.i("WBAgent", StringBuilderCache.release(sb));
                    return string.trim();
                }
                LogUtil.e("WBAgent", "Could not read WEIBO_CHANNEL meta-data from AndroidManifest.xml.");
                return null;
            }
            return null;
        } catch (Exception e) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Could not read WEIBO_CHANNEL meta-data from AndroidManifest.xml.");
            sb2.append(e);
            LogUtil.e("WBAgent", StringBuilderCache.release(sb2));
            return null;
        }
    }

    public static List<JSONArray> getValidUploadLogs(String str) {
        String strBuildUploadLogs = buildUploadLogs(str);
        if (TextUtils.isEmpty(strBuildUploadLogs)) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        JSONArray jSONArray = new JSONArray();
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            JSONArray jSONArray2 = JSONObjectProtectorUtils.getJSONArray(new JSONObject(strBuildUploadLogs), "applogs");
            int i = 0;
            for (int i2 = 0; i2 < jSONArray2.length(); i2++) {
                JSONObject jSONObject = JSONArrayProtectorUtils.getJSONObject(jSONArray2, i2);
                if (isDataValid(jCurrentTimeMillis, JSONObjectProtectorUtils.getLong(jSONObject, "time") * 1000)) {
                    if (i < 500) {
                        jSONArray.put(jSONObject);
                        i++;
                    } else {
                        arrayList.add(jSONArray);
                        jSONArray = new JSONArray();
                        i = 0;
                    }
                }
            }
            if (jSONArray.length() > 0) {
                arrayList.add(jSONArray);
                return arrayList;
            }
        } catch (JSONException e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        return arrayList;
    }

    public static JSONObject getLogInfo(PageLog pageLog) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            switch (AnonymousClass1.$SwitchMap$com$sina$weibo$sdk$statistic$LogType[pageLog.getType().ordinal()]) {
                case 1:
                    jSONObject.put("type", 0);
                    jSONObject.put("time", pageLog.getStartTime() / 1000);
                    break;
                case 2:
                    jSONObject.put("type", 1);
                    jSONObject.put("time", pageLog.getEndTime() / 1000);
                    jSONObject.put("duration", pageLog.getDuration() / 1000);
                    break;
                case 3:
                    jSONObject.put("type", 2);
                    jSONObject.put("page_id", pageLog.getPage_id());
                    jSONObject.put("time", pageLog.getStartTime() / 1000);
                    jSONObject.put("duration", pageLog.getDuration() / 1000);
                    break;
                case 4:
                    jSONObject.put("type", 3);
                    jSONObject.put("page_id", pageLog.getPage_id());
                    jSONObject.put("time", pageLog.getStartTime() / 1000);
                    addEventData(jSONObject, (EventLog) pageLog);
                    break;
                case 5:
                    jSONObject.put("type", 4);
                    jSONObject.put("page_id", pageLog.getPage_id());
                    jSONObject.put("time", pageLog.getStartTime() / 1000);
                    jSONObject.put("duration", pageLog.getDuration() / 1000);
                    break;
                case 6:
                    AdEventLog adEventLog = (AdEventLog) pageLog;
                    jSONObject.put("type", 0);
                    jSONObject.put("page_id", adEventLog.getmImei());
                    jSONObject.put("time", adEventLog.getStartTime());
                    jSONObject.put("aid", adEventLog.getmAid());
                    addEventData(jSONObject, adEventLog);
                    break;
            }
            return jSONObject;
        } catch (Exception e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("get page log error.");
            sb.append(e);
            LogUtil.e("WBAgent", StringBuilderCache.release(sb));
            return jSONObject;
        }
    }

    public static JSONObject addEventData(JSONObject jSONObject, EventLog eventLog) throws JSONException {
        try {
            jSONObject.put("event_id", eventLog.getEvent_id());
            if (eventLog.getExtend() != null) {
                Map<String, String> extend = eventLog.getExtend();
                StringBuilder sb = new StringBuilder();
                int i = 0;
                for (String str : extend.keySet()) {
                    if (i >= 10) {
                        break;
                    }
                    if (!TextUtils.isEmpty(extend.get(str))) {
                        if (sb.length() > 0) {
                            sb.append("|");
                        }
                        sb.append(str);
                        sb.append(Constants.COLON_SEPARATOR);
                        sb.append(extend.get(str));
                        i++;
                    }
                }
                jSONObject.put("extend", sb.toString());
                return jSONObject;
            }
        } catch (Exception e) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("add event log error.");
            sb2.append(e);
            LogUtil.e("WBAgent", StringBuilderCache.release(sb2));
        }
        return jSONObject;
    }
}
