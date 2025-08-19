package com.bytedance.apm;

import X.AbstractC1284360jPz;
import X.C1284340jPx;
import X.C1284350jPy;
import X.C440390H8o;
import X.C467910IGk;
import X.InterfaceC1283970jPM;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.os.Build;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.apm.core.IDynamicParams;
import com.bytedance.apm.core.IQueryParams;
import com.bytedance.apm.net.DefaultHttpServiceImpl;
import com.bytedance.apm.util.AppUtils;
import com.bytedance.apm.util.JsonUtils;
import com.bytedance.apm6.consumer.slardar.BuildConfig;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.HttpResponse;
import com.bytedance.services.apm.api.IHttpService;
import com.bytedance.services.apm.api.IMultipartUploader;
import com.bytedance.services.apm.api.IRequestTagHeaderProvider;
import com.bytedance.services.apm.api.QuotaHelper;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public class ApmContext {
    public static IRequestTagHeaderProvider httpProvider;
    public static C1284340jPx params;
    public static AbstractC1284360jPz progressListener;
    public static String sAlogFilesDir;
    public static long sAppLaunchStartTimestamp;
    public static boolean sAutomationTest;
    public static Context sContext;
    public static String sCurrentProcessName;
    public static boolean sDebugMode;
    public static boolean sDoctorDebugMode;
    public static boolean sExceptionTrafficDetect;
    public static long sInitCostTime;
    public static long sInitTimeStamp;
    public static InterfaceC1283970jPM sInterceptor;
    public static boolean sIsDeviceInfoOnPerfDataEnabled;
    public static boolean sIsInternalTest;
    public static boolean sIsMainProcess;
    public static List<String> sSlardarConfigUrls;
    public static long sStartCostTime;
    public static long sStartTimeStamp;
    public static boolean sSupportMultiFrameRate;
    public static JSONObject sHeader = new JSONObject();
    public static IDynamicParams sDynamicParams = new IDynamicParams() { // from class: X.0j2E
        @Override // com.bytedance.apm.core.IDynamicParams
        public final String getSessionId() {
            return null;
        }

        @Override // com.bytedance.apm.core.IDynamicParams
        public final long getUid() {
            return 0L;
        }

        @Override // com.bytedance.apm.core.IDynamicParams
        public final Map<String, String> getCommonParams() {
            return Collections.emptyMap();
        }
    };
    public static Map<String, String> sQueryParamsMap = Collections.emptyMap();
    public static IHttpService sHttpService = new DefaultHttpServiceImpl();
    public static long sStartId = -1;
    public static volatile int sLaunchMode = -1;
    public static boolean sStopWhenBackground = false;
    public static boolean sTrafficMetricEnabled = true;
    public static boolean sTrafficQuerySummaryEnabled = true;
    public static boolean sTrafficSocketEnabled = false;
    public static long sReportSeqNo = 0;
    public static boolean sNeedSalvage = true;
    public static boolean isInitFinish = false;
    public static IQueryParams sQueryParams = null;
    public static int sSocketMode = 0;

    public static AbstractC1284360jPz getProgressListener() {
        return null;
    }

    public static void setProgressListener(AbstractC1284360jPz abstractC1284360jPz) {
    }

    public static String getAlogFilesDir() {
        return sAlogFilesDir;
    }

    public static long getAppLaunchStartTimestamp() {
        return sAppLaunchStartTimestamp;
    }

    public static Context getContext() {
        return sContext;
    }

    public static IDynamicParams getDynamicParams() {
        return sDynamicParams;
    }

    public static JSONObject getHeader() {
        return sHeader;
    }

    public static IHttpService getHttpService() {
        return sHttpService;
    }

    public static long getInitCostTime() {
        return sInitCostTime;
    }

    public static InterfaceC1283970jPM getInterceptor() {
        return sInterceptor;
    }

    public static int getLaunchMode() {
        return sLaunchMode;
    }

    public static IRequestTagHeaderProvider getRequestTagHeaderProvider() {
        return httpProvider;
    }

    public static List<String> getSlardarConfigUrls() {
        return sSlardarConfigUrls;
    }

    public static long getStartCostTime() {
        return sStartCostTime;
    }

    public static long getStartTimeStamp() {
        return sStartTimeStamp;
    }

    public static int getTrafficSocketMode() {
        return sSocketMode;
    }

    public static boolean isAutomationTest() {
        return sAutomationTest;
    }

    public static boolean isDeviceInfoOnPerfDataEnabled() {
        return sIsDeviceInfoOnPerfDataEnabled;
    }

    public static boolean isExceptionTrafficSwitchOn() {
        return sExceptionTrafficDetect;
    }

    public static boolean isInitFinish() {
        return isInitFinish;
    }

    public static boolean isInternalTest() {
        return sIsInternalTest;
    }

    public static boolean isNeedSalvage() {
        return sNeedSalvage;
    }

    public static boolean isStopWhenBackground() {
        return sStopWhenBackground;
    }

    public static boolean isTrafficMetricEnabled() {
        return sTrafficMetricEnabled;
    }

    public static boolean isTrafficQuerySummaryEnabled() {
        return sTrafficQuerySummaryEnabled;
    }

    public static boolean isTrafficSocketEnabled() {
        return sTrafficSocketEnabled;
    }

    public static boolean supportMultiFrameRate() {
        return sSupportMultiFrameRate;
    }

    public static long getReportSeqNo() {
        long j = sReportSeqNo;
        sReportSeqNo = 1 + j;
        return j;
    }

    public static long getDeltaTime() {
        return System.currentTimeMillis() - SystemClock.uptimeMillis();
    }

    public static String getPackageName() {
        Context context = sContext;
        if (context == null) {
            return "";
        }
        return context.getPackageName();
    }

    public static synchronized C1284340jPx getParams() {
        return params;
    }

    public static synchronized IQueryParams getQueryParams() {
        return sQueryParams;
    }

    public static boolean isDebugMode() {
        if (!sDebugMode && !sDoctorDebugMode) {
            return false;
        }
        return true;
    }

    public static String getCurrentProcessName() {
        if (TextUtils.isEmpty(sCurrentProcessName)) {
            sCurrentProcessName = AppUtils.getProcessName(Process.myPid());
        }
        return sCurrentProcessName;
    }

    public static long getInitTimeStamp() {
        if (sInitTimeStamp == 0) {
            sInitTimeStamp = System.currentTimeMillis();
        }
        return sInitTimeStamp;
    }

    public static String getNetType() {
        String simpleName = sHttpService.getClass().getSimpleName();
        if ("DefaultTTNetImpl".equals(simpleName)) {
            return "ttnet";
        }
        return simpleName;
    }

    public static long getStartId() {
        if (sStartId == -1) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            sStartId = jCurrentTimeMillis;
            sInitTimeStamp = jCurrentTimeMillis;
        }
        return sStartId;
    }

    public static boolean isLocalChannel() {
        JSONObject jSONObject = sHeader;
        if (jSONObject != null && jSONObject.optString("channel") != null) {
            return sHeader.optString("channel").contains("local");
        }
        return false;
    }

    public static boolean isMainProcessSimple() {
        String currentProcessName;
        if (sIsMainProcess || (currentProcessName = getCurrentProcessName()) == null || !currentProcessName.contains(Constants.COLON_SEPARATOR)) {
            return true;
        }
        return false;
    }

    public static synchronized Map<String, String> getParamsExtras() {
        Map<String, String> queryParams;
        IQueryParams iQueryParams = sQueryParams;
        if (iQueryParams != null && (queryParams = iQueryParams.getQueryParams()) != null && queryParams.size() > 0) {
            if (params.LJIIIZ != null) {
                HashMap map = new HashMap(params.LJIIIZ);
                map.putAll(queryParams);
                return map;
            }
            return queryParams;
        }
        C1284340jPx c1284340jPx = params;
        if (c1284340jPx != null) {
            return c1284340jPx.LJIIIZ;
        }
        return null;
    }

    public static synchronized Map<String, String> getQueryParamsMap() {
        Map<String, String> queryParams;
        IQueryParams iQueryParams = sQueryParams;
        if (iQueryParams != null && (queryParams = iQueryParams.getQueryParams()) != null && queryParams.size() > 0) {
            HashMap map = new HashMap(sQueryParamsMap);
            map.putAll(queryParams);
            return map;
        }
        return sQueryParamsMap;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0030  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean isMainProcess() {
        /*
            boolean r0 = com.bytedance.apm.ApmContext.sIsMainProcess
            r3 = 1
            if (r0 == 0) goto L6
            return r3
        L6:
            android.content.Context r0 = com.bytedance.apm.ApmContext.sContext
            if (r0 != 0) goto Lf
            boolean r0 = isMainProcessSimple()
            return r0
        Lf:
            java.lang.String r2 = getCurrentProcessName()
            r1 = 0
            if (r2 == 0) goto L30
            java.lang.String r0 = ":"
            boolean r0 = r2.contains(r0)
            if (r0 == 0) goto L23
            com.bytedance.apm.ApmContext.sIsMainProcess = r1
        L20:
            boolean r0 = com.bytedance.apm.ApmContext.sIsMainProcess
            return r0
        L23:
            android.content.Context r0 = com.bytedance.apm.ApmContext.sContext
            java.lang.String r0 = r0.getPackageName()
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L30
            goto L31
        L30:
            r3 = 0
        L31:
            com.bytedance.apm.ApmContext.sIsMainProcess = r3
            goto L20
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.apm.ApmContext.isMainProcess():boolean");
    }

    public static void setAlogFilesDir(String str) {
        sAlogFilesDir = str;
    }

    public static void setAutomationTest(boolean z) {
        sAutomationTest = z;
    }

    public static void setCurrentProcessName(String str) {
        sCurrentProcessName = str;
    }

    public static void setDeviceInfoOnPerfDataEnabled(boolean z) {
        sIsDeviceInfoOnPerfDataEnabled = z;
    }

    public static void setExceptionTrafficDetect(boolean z) {
        sExceptionTrafficDetect = z;
    }

    public static void setInitCostTime(long j) {
        sInitCostTime = j;
    }

    public static void setInitTimeStamp(long j) {
        sInitTimeStamp = j;
    }

    public static void setInterceptor(InterfaceC1283970jPM interfaceC1283970jPM) {
        sInterceptor = interfaceC1283970jPM;
    }

    public static void setInternalTest(boolean z) {
        sIsInternalTest = z;
    }

    public static void setIsInitFinish(boolean z) {
        isInitFinish = z;
    }

    public static void setLaunchMode(int i) {
        sLaunchMode = i;
    }

    public static void setNeedSalvage(boolean z) {
        sNeedSalvage = z;
    }

    public static void setRequestTagHeaderProvider(IRequestTagHeaderProvider iRequestTagHeaderProvider) {
        httpProvider = iRequestTagHeaderProvider;
    }

    public static void setSlardarConfigUrls(List<String> list) {
        sSlardarConfigUrls = list;
    }

    public static void setStartCostTime(long j) {
        sStartCostTime = j;
    }

    public static void setStartTimeStamp(long j) {
        sStartTimeStamp = j;
    }

    public static void setStopWhenBackground(boolean z) {
        sStopWhenBackground = z;
    }

    public static void setSupportMultiFrameRate(boolean z) {
        sSupportMultiFrameRate = z;
    }

    public static void setTrafficMetricEnabled(boolean z) {
        sTrafficMetricEnabled = z;
    }

    public static void setTrafficQuerySummaryEnabled(boolean z) {
        sTrafficQuerySummaryEnabled = z;
    }

    public static void setTrafficSocketEnabled(boolean z) {
        sTrafficSocketEnabled = z;
    }

    public static void setTrafficSocketMode(int i) {
        sSocketMode = i;
    }

    public static void setHttpService(IHttpService iHttpService) {
        if (iHttpService != null) {
            sHttpService = iHttpService;
        }
    }

    public static void setContext(Context context) {
        if (context == null) {
            return;
        }
        sContext = AppUtils.getApplication(context);
    }

    public static void setDebugMode(boolean z) {
        sDebugMode = z;
        C1284350jPy.LIZ = isDebugMode();
    }

    public static void setDoctorDebugMode(boolean z) {
        sDoctorDebugMode = z;
        C1284350jPy.LIZ = isDebugMode();
    }

    public static synchronized void setQueryParams(IQueryParams iQueryParams) {
        sQueryParams = iQueryParams;
    }

    public static void setAppLaunchStartTimestamp(long j) {
        if (j <= 0) {
            return;
        }
        long j2 = sAppLaunchStartTimestamp;
        if (j2 == 0 || j < j2) {
            sAppLaunchStartTimestamp = j;
        }
    }

    public static String getTimeRange(long j) {
        long j2 = j - sInitTimeStamp;
        if (j2 < 30000) {
            return "0 - 30s";
        }
        if (j2 < 60000) {
            return "30s - 1min";
        }
        if (j2 < 120000) {
            return "1min - 2min";
        }
        if (j2 < Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL) {
            return "2min - 5min";
        }
        if (j2 < 600000) {
            return "5min - 10min";
        }
        if (j2 < 1800000) {
            return "10min - 30min";
        }
        if (j2 < 3600000) {
            return "30min - 1h";
        }
        return "1h - ";
    }

    public static synchronized void setDynamicParams(IDynamicParams iDynamicParams) {
        sDynamicParams = iDynamicParams;
        Map<String, String> commonParams = iDynamicParams.getCommonParams();
        sQueryParamsMap = commonParams;
        if (commonParams == null) {
            sQueryParamsMap = new HashMap();
        }
        if (!sQueryParamsMap.containsKey("aid")) {
            sQueryParamsMap.put("aid", sHeader.optString("aid"));
        }
        if (!sQueryParamsMap.containsKey(Constants.APP_ID)) {
            sQueryParamsMap.put(Constants.APP_ID, sHeader.optString("aid"));
        }
        if (!sQueryParamsMap.containsKey("device_id")) {
            sQueryParamsMap.put("device_id", sHeader.optString("device_id"));
        }
        if (!sQueryParamsMap.containsKey("device_platform")) {
            sQueryParamsMap.put("device_platform", "android");
        }
        sQueryParamsMap.put("os", "Android");
        if (!sQueryParamsMap.containsKey("update_version_code")) {
            sQueryParamsMap.put("update_version_code", sHeader.optString("update_version_code"));
        }
        if (!sQueryParamsMap.containsKey("version_code")) {
            sQueryParamsMap.put("version_code", sHeader.optString("version_code"));
        }
        if (!sQueryParamsMap.containsKey("channel")) {
            sQueryParamsMap.put("channel", sHeader.optString("channel"));
        }
        if (!sQueryParamsMap.containsKey("os_api")) {
            Map<String, String> map = sQueryParamsMap;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(Build.VERSION.SDK_INT);
            sb.append("");
            map.put("os_api", StringBuilderCache.release(sb));
        }
        if (isDebugMode() && !sQueryParamsMap.containsKey("_log_level")) {
            sQueryParamsMap.put("_log_level", "debug");
        }
        if (params == null) {
            params = new C1284340jPx();
        }
        params.LJIIIZ = new HashMap(sQueryParamsMap);
    }

    public static synchronized void setHeaderInfo(JSONObject jSONObject) {
        PackageInfo packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo;
        try {
            if (params == null) {
                params = new C1284340jPx();
            }
            jSONObject.put("os", "Android");
            jSONObject.put("device_platform", "android");
            jSONObject.put("os_version", Build.VERSION.RELEASE);
            jSONObject.put("os_api", Build.VERSION.SDK_INT);
            jSONObject.put("device_model", Build.MODEL);
            jSONObject.put("device_brand", Build.BRAND);
            jSONObject.put("device_manufacturer", Build.MANUFACTURER);
            jSONObject.put("process_name", AppUtils.getProcessName(Process.myPid()));
            jSONObject.put("sid", getStartId());
            jSONObject.put("phone_startup_time", getInitTimeStamp());
            jSONObject.put("verify_info", C467910IGk.LIZ());
            jSONObject.put("rom_version", C440390H8o.LIZ());
            if (!jSONObject.has("version_name")) {
                packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(getContext().getPackageManager(), getContext().getPackageName(), 0);
                jSONObject.put("version_name", packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo.versionName);
            } else {
                packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo = null;
            }
            if (TextUtils.isEmpty(jSONObject.optString(Constants.EXTRA_KEY_APP_VERSION))) {
                jSONObject.put(Constants.EXTRA_KEY_APP_VERSION, jSONObject.optString("version_name"));
            }
            if (!jSONObject.has("version_code")) {
                if (packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo == null) {
                    packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(getContext().getPackageManager(), getContext().getPackageName(), 0);
                }
                jSONObject.put("version_code", packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo.versionCode);
            }
            if (TextUtils.isEmpty(jSONObject.optString("package"))) {
                jSONObject.put("package", getContext().getPackageName());
            }
            jSONObject.put("monitor_version", BuildConfig.VERSION_NAME);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.apm.ApmContext", "setHeaderInfo", "java/lang/Exception", ProfileManager.VERSION);
        }
        C1284340jPx c1284340jPx = params;
        jSONObject.optString("process_name");
        c1284340jPx.getClass();
        params.LIZIZ = jSONObject.optString("device_id");
        try {
            int i = JSONObjectProtectorUtils.getInt(jSONObject, "aid");
            params.LIZ = i;
            QuotaHelper.setAppAid(i);
            params.LIZJ = jSONObject.optString("channel");
            if (jSONObject.has("update_version_code")) {
                if (jSONObject.get("update_version_code") instanceof String) {
                    params.LIZLLL = Integer.valueOf(jSONObject.optString("update_version_code")).intValue();
                } else {
                    params.LIZLLL = jSONObject.optInt("update_version_code");
                }
            }
            if (jSONObject.has("version_name")) {
                params.LJ = jSONObject.optString("version_name");
            }
            if (jSONObject.has("manifest_version_code")) {
                if (jSONObject.get("manifest_version_code") instanceof String) {
                    params.LJFF = Integer.valueOf(jSONObject.optString("manifest_version_code")).intValue();
                } else {
                    params.LJFF = jSONObject.optInt("manifest_version_code");
                }
            }
            if (jSONObject.has("version_code")) {
                if (jSONObject.get("version_code") instanceof String) {
                    C1284340jPx c1284340jPx2 = params;
                    Integer.valueOf(jSONObject.optString("version_code")).intValue();
                    c1284340jPx2.getClass();
                } else {
                    C1284340jPx c1284340jPx3 = params;
                    jSONObject.optInt("version_code");
                    c1284340jPx3.getClass();
                }
            }
            if (jSONObject.has(Constants.EXTRA_KEY_APP_VERSION)) {
                params.LJI = jSONObject.optString(Constants.EXTRA_KEY_APP_VERSION);
            }
            if (!C467910IGk.LIZ().isEmpty()) {
                params.LJII = C467910IGk.LIZ();
            } else if (jSONObject.has("release_build")) {
                params.LJII = jSONObject.optString("release_build");
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.apm.ApmContext", "setHeaderInfo", "java/lang/Exception", ProfileManager.VERSION);
        }
        params.LJIIIIZZ = JsonUtils.deepCopy(jSONObject);
        sHeader = jSONObject;
    }

    public static HttpResponse doGet(String str, Map<String, String> map) {
        return sHttpService.doGet(str, map);
    }

    public static boolean extendHeader(String str, String str2) throws JSONException {
        JSONObject jSONObject = sHeader;
        if (jSONObject == null) {
            return false;
        }
        try {
            jSONObject.put(str, str2);
            return true;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.apm.ApmContext", "extendHeader", "org/json/JSONException", ProfileManager.VERSION);
            return false;
        }
    }

    public static IMultipartUploader buildMultipartUploader(String str, String str2, boolean z) {
        return sHttpService.buildMultipartUpload(str, str2, z);
    }

    public static HttpResponse doPost(String str, byte[] bArr, Map<String, String> map) {
        return sHttpService.doPost(str, bArr, map);
    }

    public static HttpResponse uploadFiles(String str, List<File> list, Map<String, String> map) {
        return sHttpService.uploadFiles(str, list, map);
    }

    public static IMultipartUploader buildMultipartUploader(String str, String str2, boolean z, Map<String, String> map) {
        return sHttpService.buildMultipartUpload(str, str2, z, map);
    }
}
