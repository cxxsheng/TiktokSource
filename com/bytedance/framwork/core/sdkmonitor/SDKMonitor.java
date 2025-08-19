package com.bytedance.framwork.core.sdkmonitor;

import O.O;
import X.C1267400iyd;
import X.C1284320jPv;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.framwork.core.sdklib.apm6.LogReportController;
import com.bytedance.framwork.core.sdklib.apm6.LogReporter;
import com.bytedance.framwork.core.sdklib.apm6.Monitor;
import com.bytedance.framwork.core.sdklib.apm6.NetworkHelper;
import com.bytedance.framwork.core.sdklib.apm6.SDKContext;
import com.bytedance.framwork.core.sdklib.apm6.downgrade.DowngradeController;
import com.bytedance.framwork.core.sdklib.apm6.safety.EnhancedLogger;
import com.bytedance.framwork.core.sdklib.apm6.safety.Logger;
import com.bytedance.framwork.core.sdklib.thread.AsyncEventManager;
import com.bytedance.framwork.core.sdklib.thread.IMonitorTimeTask;
import com.bytedance.framwork.core.sdklib.util.DebugHelper;
import com.bytedance.framwork.core.sdklib.util.JsonUtil;
import com.bytedance.framwork.core.sdklib.util.ListUtils;
import com.bytedance.framwork.core.sdklib.util.ProcessUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.news.common.service.manager.ServiceManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.bytedance.services.apm.api.IHttpService;
import com.bytedance.services.apm.api.QuotaHelper;
import com.bytedance.services.slardar.config.IConfigListener;
import com.bytedance.services.slardar.config.IConfigManager;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.URI;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;
import java.util.regex.Pattern;
import java.util.zip.GZIPOutputStream;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public class SDKMonitor implements IMonitorTimeTask {
    public static AtomicLong atomicLong = new AtomicLong(0);
    public static volatile String hostAid;
    public static volatile IHttpService hostHttpService;
    public static long sid;
    public final int SETTINGS_CODE_FULL_MODIFIED;
    public volatile long lastCalculateTimestamp;
    public volatile long lastFullCalculateTimestamp;
    public String mAid;
    public volatile JSONObject mAllowLogType;
    public volatile List<String> mAllowReportList;
    public volatile List<Pattern> mAllowReportPatterns;
    public volatile JSONObject mAllowService;
    public volatile List<String> mBlockReportList;
    public volatile List<Pattern> mBlockReportPatterns;
    public Map<String, String> mCommonParams;
    public Context mContext;
    public volatile JSONObject mCustomAllowLogType;
    public volatile int mDisableReportApiError;
    public volatile long mFetchSettingInterval;
    public volatile boolean mHasInit;
    public JSONObject mHeaderInfo;
    public volatile IHttpService mHttpService;
    public IGetExtendParams mIGetExtendParams;
    public volatile long mLastFetchSettingTime;
    public boolean mOversea;
    public volatile int mReportCount;
    public volatile int mReportInterval;
    public volatile int mReportSLA;
    public final int SETTINGS_CODE_FAIL = -1;
    public final int SETTINGS_CODE_NOT_MODIFIED = 1;
    public final int SETTINGS_CODE_INCREMENT_MODIFIED = 2;
    public List<String> mConfigUrls = new LinkedList();
    public volatile boolean mIsEncrypt = true;
    public volatile boolean mConfigExit = false;
    public CacheData mCacheData = new CacheData();

    public interface ICallback {
        void callback(boolean z);
    }

    public interface IGetCommonParams {
        String getSessionId();
    }

    /* loaded from: classes3.dex */
    public interface IGetExtendParams {
        Map<String, String> getCommonParams();

        String getSessionId();
    }

    public void flushBuffer() {
    }

    public void flushBuffer(ICallback iCallback) {
    }

    public boolean isHasInit() {
        return this.mHasInit;
    }

    public JSONObject reportJsonHeaderInfo() {
        return this.mHeaderInfo;
    }

    private String getSessionId() {
        IGetExtendParams iGetExtendParams = this.mIGetExtendParams;
        if (iGetExtendParams != null) {
            return iGetExtendParams.getSessionId();
        }
        return null;
    }

    public int getNetWorkType() {
        return NetworkUtils.getNetworkType(this.mContext).getValue();
    }

    private boolean needUpdateConfigFromNet() {
        if (System.currentTimeMillis() - this.mLastFetchSettingTime > this.mFetchSettingInterval * 1000) {
            return true;
        }
        return false;
    }

    public void flushReport() {
        AsyncEventManager.getInstance().post(new Runnable() { // from class: com.bytedance.framwork.core.sdkmonitor.SDKMonitor.10
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                LogReporter.getInstance().forceReport();
            }
        });
    }

    public IHttpService getHttpService() {
        IHttpService iHttpService;
        if (this.mHttpService == null) {
            this.mHttpService = (IHttpService) ServiceManager.getService(IHttpService.class);
        }
        if (this.mHttpService != null) {
            return this.mHttpService;
        }
        synchronized (this) {
            iHttpService = hostHttpService;
        }
        return iHttpService;
    }

    private SharedPreferences getSp() {
        Context context = this.mContext;
        if (context != null) {
            String shortProcessName = MonitorHelper.getShortProcessName(context);
            Context context2 = this.mContext;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("monitor_config");
            sb.append(this.mAid);
            sb.append(shortProcessName);
            return KevaSpAopHook.getSharedPreferences(context2, StringBuilderCache.release(sb), 0);
        }
        return null;
    }

    public JSONObject retrieveSettingsParams() {
        HashMap map;
        if (this.mCommonParams != null) {
            map = new HashMap(this.mCommonParams);
        } else {
            map = new HashMap();
        }
        if (!TextUtils.isEmpty(hostAid)) {
            map.put("host_aid", hostAid);
        }
        map.put("sdk_version", String.valueOf(400));
        map.put("encrypt", "close");
        if (System.currentTimeMillis() - this.lastCalculateTimestamp >= 604800000) {
            map.put("force_refresh", String.valueOf(1));
        }
        map.put("last_calculate_timestamp", String.valueOf(this.lastCalculateTimestamp / 1000));
        map.put("last_full_calculate_timestamp", String.valueOf(this.lastFullCalculateTimestamp / 1000));
        return new JSONObject(map);
    }

    private void initConfig() {
        boolean z;
        SharedPreferences sp = getSp();
        String string = sp.getString("monitor_net_config", null);
        this.mLastFetchSettingTime = sp.getLong("monitor_configure_refresh_time", 0L);
        this.lastCalculateTimestamp = sp.getLong("monitor_last_calculate_timestamp", 0L);
        this.lastFullCalculateTimestamp = sp.getLong("monitor_last_full_calculate_timestamp", 0L);
        if (sp.getInt("monitor_config_update", 0) == 1) {
            z = true;
        } else {
            z = false;
        }
        AsyncEventManager.getInstance().addTimeTask(this);
        if (!TextUtils.isEmpty(string)) {
            try {
                this.mConfigExit = true;
                if (SDKContext.isDebugMode()) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("local_config:");
                    sb.append(string);
                    Logger.i("APM-SDK", StringBuilderCache.release(sb));
                }
                JSONObject jSONObject = new JSONObject(string);
                if (!z) {
                    jSONObject.remove("report_host_new");
                }
                updateConfig(jSONObject);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.framwork.co.sdkmonitor.sdk3", "incon", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        IConfigManager iConfigManager = (IConfigManager) ServiceManager.getService(IConfigManager.class);
        if (iConfigManager != null) {
            iConfigManager.registerConfigListener(new IConfigListener() { // from class: com.bytedance.framwork.core.sdkmonitor.SDKMonitor.5
                @Override // com.bytedance.services.slardar.config.IConfigListener
                public void onReady() {
                }

                @Override // com.bytedance.services.slardar.config.IConfigListener
                public void onRefresh(JSONObject jSONObject2, boolean z2) {
                    JSONObject jSONObjectOptJSONObject;
                    JSONObject jSONObjectOptJSONObject2;
                    String str = MonitorConstants.SETTING_GENERAL;
                    String str2 = MonitorConstants.SETTING_GENERAL_API;
                    String str3 = MonitorConstants.SETTING_GENERAL_API_REPORT;
                    JSONObject jSONObjectOptJSONObject3 = null;
                    if (jSONObject2 != null && (jSONObjectOptJSONObject = jSONObject2.optJSONObject(str)) != null && (jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject(str2)) != null) {
                        jSONObjectOptJSONObject3 = jSONObjectOptJSONObject2.optJSONObject(str3);
                    }
                    NetworkHelper.getInstance().setCompressType(jSONObjectOptJSONObject3.optInt(MonitorConstants.COMPRESS_TYPE, 2));
                }
            });
        }
        updateConfigFromNet(false);
        DowngradeController.getInstance().init(SDKContext.getContext());
    }

    public static void setHostAid(String str) {
        hostAid = str;
    }

    private boolean isMatchAllowURI(String str) {
        return isMatch(str, this.mAllowReportList, this.mAllowReportPatterns);
    }

    private boolean isMatchBlackURI(String str) {
        return isMatch(str, this.mBlockReportList, this.mBlockReportPatterns);
    }

    public static void setHttpService(IHttpService iHttpService) {
        synchronized (SDKMonitor.class) {
            hostHttpService = iHttpService;
        }
    }

    public void flushReport(final ICallback iCallback) {
        AsyncEventManager.getInstance().post(new Runnable() { // from class: com.bytedance.framwork.core.sdkmonitor.SDKMonitor.11
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                try {
                    LogReporter.getInstance().forceReport();
                } finally {
                    iCallback.callback(false);
                }
            }
        });
    }

    @Override // com.bytedance.framwork.core.sdklib.thread.IMonitorTimeTask
    public void onTimeEvent(long j) {
        if (this.mFetchSettingInterval <= 0) {
            return;
        }
        updateConfigFromNet(false);
    }

    public boolean getLogTypeSwitch(String str) {
        if (this.mAllowLogType == null || TextUtils.isEmpty(str) || this.mAllowLogType.optInt(str) != 1) {
            return false;
        }
        return true;
    }

    public boolean getServiceSwitch(String str) {
        if (this.mAllowService == null || TextUtils.isEmpty(str) || this.mAllowService.optInt(str) != 1) {
            return false;
        }
        return true;
    }

    public void resetConfigUrls(List<String> list) {
        if (list != null && !ListUtils.isEmpty(list)) {
            this.mConfigUrls.clear();
            this.mConfigUrls.addAll(list);
        }
    }

    public void resetReportUrls(List<String> list) {
        if (list != null && !ListUtils.isEmpty(list)) {
            LogReportController.getInstance().setReportUrlList(this.mAid, list);
        }
    }

    public SDKMonitor(String str) {
        this.mAid = str;
    }

    private void addDebugMessage(JSONObject jSONObject) throws JSONException {
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("aid", this.mAid);
            DebugHelper.addSeqNum(jSONObject2);
            jSONObject2.put("process_name", ProcessUtils.getCurProcessName(this.mContext));
            StringBuilder sb = StringBuilderCache.get();
            sb.append(sid);
            sb.append("_");
            sb.append(atomicLong.getAndAdd(1L));
            jSONObject2.put("_debug_uuid", StringBuilderCache.release(sb));
            jSONObject.put("_debug_self", jSONObject2);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.framwork.co.sdkmonitor.sdk3", "addDebugMessage", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public void updateConfigFromNet(boolean z) {
        boolean z2;
        if (this.mFetchSettingInterval < 600) {
            this.mFetchSettingInterval = 600L;
        }
        if (SDKContext.isDebugMode()) {
            StringBuilder sb = new StringBuilder("updateConfigFromNet:");
            if ((z || needUpdateConfigFromNet()) && MonitorNetUtil.isNetworkAvailable(this.mContext)) {
                z2 = true;
            } else {
                z2 = false;
            }
            sb.append(z2);
            Logger.d("APM-SDK", sb.toString());
        }
        if ((z || needUpdateConfigFromNet()) && MonitorNetUtil.isNetworkAvailable(this.mContext)) {
            synchronized (SDKMonitor.class) {
                this.mLastFetchSettingTime = System.currentTimeMillis();
            }
            try {
                AsyncEventManager.getInstance().post(new Runnable() { // from class: com.bytedance.framwork.core.sdkmonitor.SDKMonitor.6
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public void run() {
                        byte[] responseBytes;
                        try {
                            SDKMonitor sDKMonitor = SDKMonitor.this;
                            if (sDKMonitor.mCommonParams != null) {
                                for (String str : sDKMonitor.mConfigUrls) {
                                    JSONObject jSONObjectRetrieveSettingsParams = SDKMonitor.this.retrieveSettingsParams();
                                    HashMap map = new HashMap();
                                    map.put("Content-Type", "application/json; charset=utf-8");
                                    JSONObject jSONObject = new JSONObject();
                                    jSONObject.put(SDKMonitor.this.mAid, jSONObjectRetrieveSettingsParams);
                                    byte[] bArrCompress = SDKMonitor.compress(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject).getBytes(), map);
                                    if (SDKContext.isDebugMode()) {
                                        StringBuilder sb2 = StringBuilderCache.get();
                                        sb2.append("url:");
                                        sb2.append(str);
                                        Logger.d("APM-SDK", StringBuilderCache.release(sb2));
                                    }
                                    try {
                                        if (SDKMonitor.this.getHttpService() != null) {
                                            responseBytes = SDKMonitor.this.getHttpService().doPost(str, bArrCompress, map).getResponseBytes();
                                        } else {
                                            responseBytes = MonitorNetUtil.excuteRequest(str, bArrCompress, "application/json; charset=utf-8", "gzip", "POST", true, SDKMonitor.this.mIsEncrypt).getResponseBytes();
                                        }
                                        if (responseBytes != null) {
                                            JSONObject jSONObject2 = new JSONObject(new String(responseBytes));
                                            if (SDKContext.isDebugMode()) {
                                                StringBuilder sb3 = StringBuilderCache.get();
                                                sb3.append("resultJSON:");
                                                sb3.append(jSONObject2);
                                                Logger.d("APM-SDK", StringBuilderCache.release(sb3));
                                            }
                                            JSONObject jSONObjectOptJSONObject = jSONObject2.optJSONObject(SDKMonitor.this.mAid);
                                            if (jSONObjectOptJSONObject != null) {
                                                SDKMonitor.this.updateWithSpecificAidResult(jSONObjectOptJSONObject);
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                    } catch (Throwable th) {
                                        CatcherTrace.reportThrowable(th, "c.b.framwork.co.sdkmonitor.SDKMonitor$6", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                                        EnsureManager.ensureNotReachHere(th, "SDKMonitor->updateConfigFromNet");
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                                    }
                                }
                            }
                        } catch (Throwable th2) {
                            CatcherTrace.reportThrowable(th2, "c.b.framwork.co.sdkmonitor.SDKMonitor$6", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                            EnsureManager.ensureNotReachHere(th2, "SDKMonitor->updateConfigFromNet tag2");
                            if (!SDKMonitor.this.mConfigExit) {
                                SDKMonitor.this.mConfigExit = true;
                                SDKMonitor sDKMonitor2 = SDKMonitor.this;
                                sDKMonitor2.mCacheData.handleCacheData(sDKMonitor2);
                            }
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th2);
                        }
                    }
                });
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.framwork.co.sdkmonitor.sdk3", "updateConfigFromNet", "java/lang/Throwable", ProfileManager.VERSION);
                EnsureManager.ensureNotReachHere(th, "SDKMonitor->updateConfigFromNet tag3");
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0102 A[Catch: all -> 0x0164, TRY_ENTER, TryCatch #0 {, blocks: (B:6:0x0005, B:8:0x0010, B:11:0x0017, B:13:0x001f, B:14:0x0029, B:16:0x0031, B:17:0x0033, B:19:0x003c, B:20:0x0041, B:22:0x0049, B:24:0x004f, B:26:0x0056, B:28:0x005e, B:30:0x0066, B:32:0x006e, B:33:0x0072, B:35:0x0078, B:37:0x0080, B:38:0x0083, B:41:0x0092, B:43:0x0098, B:44:0x00a1, B:46:0x00af, B:47:0x00b1, B:49:0x00cd, B:50:0x00cf, B:40:0x0087, B:51:0x00e4, B:53:0x00ee, B:55:0x00f4, B:56:0x00f7, B:62:0x0102, B:64:0x010a, B:65:0x0122, B:67:0x012c, B:69:0x0132), top: B:75:0x0005, inners: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public synchronized void updateConfig(org.json.JSONObject r10) {
        /*
            Method dump skipped, instructions count: 359
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.framwork.core.sdkmonitor.SDKMonitor.updateConfig(org.json.JSONObject):void");
    }

    public boolean updateWithSpecificAidResult(JSONObject jSONObject) {
        int iOptInt = jSONObject.optInt("code", -1);
        if (iOptInt == -1) {
            return false;
        }
        SharedPreferences sp = getSp();
        SharedPreferences.Editor editorEdit = sp.edit();
        if (iOptInt == 1) {
            this.lastCalculateTimestamp = jSONObject.optInt("last_calculate_timestamp", 0) * 1000;
            this.lastFullCalculateTimestamp = jSONObject.optInt("last_full_calculate_timestamp", 0) * 1000;
            this.mLastFetchSettingTime = System.currentTimeMillis();
            editorEdit.putLong("monitor_configure_refresh_time", this.mLastFetchSettingTime);
            editorEdit.putLong("monitor_last_calculate_timestamp", this.lastCalculateTimestamp);
            editorEdit.putLong("monitor_last_full_calculate_timestamp", this.lastFullCalculateTimestamp);
            editorEdit.putInt("monitor_config_update", 1);
            editorEdit.apply();
            return true;
        }
        if (iOptInt != 0 && iOptInt != 2) {
            return true;
        }
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
        if (jSONObjectOptJSONObject != null) {
            if (jSONObjectOptJSONObject == null) {
                return false;
            }
        } else {
            String string = sp.getString("monitor_net_config", "");
            if (TextUtils.isEmpty(string)) {
                string = "{}";
            }
            try {
                jSONObjectOptJSONObject = new JSONObject(string);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.framwork.co.sdkmonitor.sdk3", "updateWithSpecificAidResult", "org/json/JSONException", ProfileManager.VERSION);
                EnsureManager.ensureNotReachHere(e, "SDKMonitor->updateWithSpecificAidResult");
                return false;
            }
        }
        try {
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("data_to_merge");
            if (jSONObjectOptJSONObject2 != null) {
                C1267400iyd.LIZLLL(jSONObjectOptJSONObject, jSONObjectOptJSONObject2);
            }
        } catch (JSONException e2) {
            CatcherTrace.reportThrowable(e2, "c.b.framwork.co.sdkmonitor.sdk3", "updateWithSpecificAidResult", "org/json/JSONException", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(e2, "SDKMonitor->updateWithSpecificAidResult 2");
            if (SDKContext.isDebugMode()) {
                C1284320jPv.LIZIZ("APM-SDK", "error nested data: dataToMerge");
            }
        }
        try {
            JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("data_to_delete");
            if (jSONObjectOptJSONObject3 != null) {
                C1267400iyd.LIZIZ(jSONObjectOptJSONObject, jSONObjectOptJSONObject3);
            }
        } catch (JSONException e3) {
            CatcherTrace.reportThrowable(e3, "c.b.framwork.co.sdkmonitor.sdk3", "updateWithSpecificAidResult", "org/json/JSONException", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(e3, "SDKMonitor->updateWithSpecificAidResult 3");
            if (SDKContext.isDebugMode()) {
                C1284320jPv.LIZIZ("APM-SDK", "error nested data: dataToDelete");
            }
        }
        this.lastCalculateTimestamp = jSONObject.optInt("last_calculate_timestamp", 0) * 1000;
        this.lastFullCalculateTimestamp = jSONObject.optInt("last_full_calculate_timestamp", 0) * 1000;
        updateConfig(jSONObjectOptJSONObject);
        this.mLastFetchSettingTime = System.currentTimeMillis();
        editorEdit.putLong("monitor_configure_refresh_time", this.mLastFetchSettingTime);
        editorEdit.putString("monitor_net_config", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject));
        editorEdit.putLong("monitor_last_calculate_timestamp", this.lastCalculateTimestamp);
        editorEdit.putLong("monitor_last_full_calculate_timestamp", this.lastFullCalculateTimestamp);
        editorEdit.putInt("monitor_config_update", 1);
        if (!this.mConfigExit) {
            this.mConfigExit = true;
            this.mCacheData.handleCacheData(this);
        }
        editorEdit.apply();
        return true;
    }

    public static String encode(String str, String str2) {
        if (str2 == null) {
            str2 = "UTF-8";
        }
        try {
            return URLEncoder.encode(str, str2);
        } catch (UnsupportedEncodingException e) {
            CatcherTrace.reportThrowable(e, "c.b.framwork.co.sdkmonitor.sdk3", "enc", "java/io/UnsupportedEncodingException", ProfileManager.VERSION);
            throw new IllegalArgumentException(e);
        }
    }

    private void combineJson(JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
        if (jSONObject != null && jSONObject2 != null && jSONObject2.length() > 0) {
            try {
                Iterator<String> itKeys = jSONObject2.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    jSONObject.put(next, jSONObject2.get(next));
                }
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.framwork.co.sdkmonitor.sdk3", "combineJson", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    public static byte[] compress(byte[] bArr, Map<String, String> map) throws IOException {
        if (bArr.length > 128) {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(8192);
            GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
            try {
                try {
                    gZIPOutputStream.write(bArr);
                    gZIPOutputStream.close();
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    map.put("Content-Encoding", "gzip");
                    return byteArray;
                } catch (IOException e) {
                    CatcherTrace.reportThrowable(e, "c.b.framwork.co.sdkmonitor.sdk3", "com3", "java/io/IOException", ProfileManager.VERSION);
                    EnsureManager.ensureNotReachHere(e, "SDKMonitor->compress");
                    throw e;
                }
            } catch (Throwable th) {
                gZIPOutputStream.close();
                throw th;
            }
        }
        return bArr;
    }

    public void monitorCommonLog(String str, JSONObject jSONObject) {
        try {
            if (!this.mConfigExit) {
                this.mCacheData.insertCommonLogData(new CommonLogData(str, jSONObject, System.currentTimeMillis()));
            } else {
                monitorCommonLogAsync(str, jSONObject, System.currentTimeMillis());
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.framwork.co.sdkmonitor.sdk3", "mocoml", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public boolean getLogTypeSwitch(String str, JSONObject jSONObject) throws JSONException {
        if (this.mAllowLogType != null && !TextUtils.isEmpty(str) && this.mAllowLogType.optInt(str) == 1) {
            if (this.mCustomAllowLogType == null) {
                return true;
            }
            String strOptString = this.mCustomAllowLogType.optString(str);
            if (StringUtils.isEmpty(strOptString)) {
                return true;
            }
            try {
                JSONObject jSONObject2 = new JSONObject(strOptString);
                Iterator<String> itKeys = jSONObject2.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    Object obj = jSONObject2.get(next);
                    if (next.startsWith("$.data.")) {
                        String[] strArrSplit = next.replace("$.data.", "").split("\\.");
                        Object objOpt = jSONObject;
                        int i = 0;
                        boolean z = false;
                        while (true) {
                            if (i < strArrSplit.length) {
                                if (objOpt != null) {
                                    if (objOpt instanceof JSONObject) {
                                        objOpt = ((JSONObject) objOpt).opt(strArrSplit[i]);
                                    } else {
                                        z = true;
                                    }
                                    i++;
                                }
                            } else if (!z && objOpt != null && (obj instanceof JSONObject) && ((JSONObject) obj).optInt(objOpt.toString(), 1) != 1) {
                                return false;
                            }
                        }
                    }
                }
                return true;
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.framwork.co.sdkmonitor.sdk3", "getLogTypeSwitch", "org/json/JSONException", ProfileManager.VERSION);
                return true;
            }
        }
        return false;
    }

    public void monitorDuration(String str, JSONObject jSONObject, JSONObject jSONObject2) {
        monitorStatusAndDuration(str, 0, jSONObject, jSONObject2);
    }

    public void monitorStatusRate(String str, int i, JSONObject jSONObject) {
        monitorStatusAndDuration(str, i, null, jSONObject);
    }

    public void monitorCommonLogAsync(final String str, final JSONObject jSONObject, final long j) {
        AsyncEventManager.getInstance().post(new Runnable() { // from class: com.bytedance.framwork.core.sdkmonitor.SDKMonitor.12
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                SDKMonitor.this.monitorCommonLogInternal(str, jSONObject, j);
            }
        });
    }

    public boolean init(Context context, JSONObject jSONObject, final IGetCommonParams iGetCommonParams) {
        if (iGetCommonParams == null) {
            return init(context, jSONObject, new IGetExtendParams() { // from class: com.bytedance.framwork.core.sdkmonitor.SDKMonitor.1
                @Override // com.bytedance.framwork.core.sdkmonitor.SDKMonitor.IGetExtendParams
                public Map<String, String> getCommonParams() {
                    return null;
                }

                @Override // com.bytedance.framwork.core.sdkmonitor.SDKMonitor.IGetExtendParams
                public String getSessionId() {
                    return null;
                }
            });
        }
        return init(context, jSONObject, new IGetExtendParams() { // from class: com.bytedance.framwork.core.sdkmonitor.SDKMonitor.2
            @Override // com.bytedance.framwork.core.sdkmonitor.SDKMonitor.IGetExtendParams
            public Map<String, String> getCommonParams() {
                return null;
            }

            @Override // com.bytedance.framwork.core.sdkmonitor.SDKMonitor.IGetExtendParams
            public String getSessionId() {
                return iGetCommonParams.getSessionId();
            }
        });
    }

    private StringBuilder appendUrlParam(StringBuilder sb, String str, String str2) {
        if (sb.charAt(sb.length() - 1) != '?') {
            sb.append("&");
        }
        sb.append(encode(str, "UTF-8"));
        sb.append('=');
        sb.append(encode(str2, "UTF-8"));
        return sb;
    }

    public boolean init(final Context context, final JSONObject jSONObject, final IGetExtendParams iGetExtendParams) {
        if (this.mHasInit) {
            return true;
        }
        this.mHasInit = true;
        sid = System.currentTimeMillis();
        Logger.setLoggerImpl(EnhancedLogger.getInstance());
        AsyncEventManager.getInstance().postDelay(new Runnable() { // from class: com.bytedance.framwork.core.sdkmonitor.SDKMonitor.3
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() throws JSONException {
                SDKMonitor.this.initMonitor(context, jSONObject, iGetExtendParams);
                if (SDKMonitor.this.mConfigExit) {
                    SDKMonitor sDKMonitor = SDKMonitor.this;
                    sDKMonitor.mCacheData.handleCacheData(sDKMonitor);
                }
            }
        }, 5000L);
        return true;
    }

    private boolean isMatch(String str, List<String> list, List<Pattern> list2) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        if (!ListUtils.isEmpty(list)) {
            Iterator<String> it = list.iterator();
            while (it.hasNext()) {
                if (str.contains(it.next())) {
                    return true;
                }
            }
        }
        try {
            String path = new URI(str).getPath();
            if (!ListUtils.isEmpty(list2)) {
                Iterator<Pattern> it2 = list2.iterator();
                while (it2.hasNext()) {
                    if (it2.next().matcher(path).matches()) {
                        return true;
                    }
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.framwork.co.sdkmonitor.sdk3", "ismat", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return false;
    }

    public void monitorCommonLogInternal(String str, JSONObject jSONObject, long j) {
        try {
            jSONObject.put("log_type", str);
            jSONObject.put("network_type", getNetWorkType());
            if (!TextUtils.isEmpty(getSessionId())) {
                jSONObject.put("session_id", getSessionId());
            }
            if (jSONObject.isNull("timestamp")) {
                jSONObject.put("timestamp", j);
            }
            if (getLogTypeSwitch(str, jSONObject)) {
                addDebugMessage(jSONObject);
                Monitor.getInstance().record(Long.parseLong(this.mAid), jSONObject);
            } else if (SDKContext.isDebugMode()) {
                Logger.i("APM-SDK", O.C("aid:", this.mAid, " ", str, " notSampled"));
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.framwork.co.sdkmonitor.sdk3", "monitorCommonLogInternal", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public void initMonitor(Context context, JSONObject jSONObject, IGetExtendParams iGetExtendParams) throws JSONException {
        PackageInfo packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo;
        if (context != null && jSONObject != null) {
            this.mHasInit = true;
            this.mContext = context.getApplicationContext();
            this.mHeaderInfo = jSONObject;
            try {
                jSONObject.put("aid", this.mAid);
                this.mHeaderInfo.put("os", "Android");
                this.mHeaderInfo.put("device_platform", "android");
                this.mHeaderInfo.put("os_version", Build.VERSION.RELEASE);
                this.mHeaderInfo.put("os_api", Build.VERSION.SDK_INT);
                this.mHeaderInfo.put("device_model", Build.MODEL);
                this.mHeaderInfo.put("device_brand", Build.BRAND);
                this.mHeaderInfo.put("device_manufacturer", Build.MANUFACTURER);
                this.mHeaderInfo.put("sdkmonitor_version", "2.0.47-rc.1-douyin");
                this.mHeaderInfo.put("monitor_from", "sdk");
                if (TextUtils.isEmpty(this.mHeaderInfo.optString(Constants.PACKAGE_NAME))) {
                    this.mHeaderInfo.put(Constants.PACKAGE_NAME, context.getPackageName());
                }
                if (TextUtils.isEmpty(this.mHeaderInfo.optString("version_name"))) {
                    packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(this.mContext.getPackageManager(), this.mContext.getPackageName(), 0);
                    this.mHeaderInfo.put("version_name", packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo.versionName);
                } else {
                    packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo = null;
                }
                if (TextUtils.isEmpty(this.mHeaderInfo.optString("version_code"))) {
                    if (packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo == null) {
                        packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(this.mContext.getPackageManager(), this.mContext.getPackageName(), 0);
                    }
                    this.mHeaderInfo.put("version_code", packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo.versionCode);
                }
                this.mIGetExtendParams = iGetExtendParams;
                if (iGetExtendParams == null) {
                    this.mIGetExtendParams = new IGetExtendParams() { // from class: com.bytedance.framwork.core.sdkmonitor.SDKMonitor.4
                        @Override // com.bytedance.framwork.core.sdkmonitor.SDKMonitor.IGetExtendParams
                        public Map<String, String> getCommonParams() {
                            return null;
                        }

                        @Override // com.bytedance.framwork.core.sdkmonitor.SDKMonitor.IGetExtendParams
                        public String getSessionId() {
                            return null;
                        }
                    };
                }
                Map<String, String> commonParams = this.mIGetExtendParams.getCommonParams();
                this.mCommonParams = commonParams;
                if (commonParams == null) {
                    this.mCommonParams = new HashMap();
                }
                this.mOversea = TextUtils.equals(this.mCommonParams.get("oversea"), ProfileManager.VERSION);
                this.mCommonParams.put("aid", this.mAid);
                this.mCommonParams.put("device_id", this.mHeaderInfo.optString("device_id"));
                this.mCommonParams.put("device_platform", "android");
                this.mCommonParams.put("os", "Android");
                this.mCommonParams.put(Constants.PACKAGE_NAME, this.mHeaderInfo.optString(Constants.PACKAGE_NAME));
                this.mCommonParams.put("channel", this.mHeaderInfo.optString("channel"));
                this.mCommonParams.put(Constants.EXTRA_KEY_APP_VERSION, this.mHeaderInfo.optString(Constants.EXTRA_KEY_APP_VERSION));
                this.mCommonParams.put("sdkmonitor_version", "2.0.47-rc.1-douyin");
                this.mCommonParams.put("minor_version", ProfileManager.VERSION);
                String strOptString = this.mHeaderInfo.optString("host_aid");
                this.mCommonParams.put("host_aid", strOptString);
                if (SDKContext.isDebugMode()) {
                    Logger.d("APM-SDK", "initSDK:" + this.mAid + " " + this.mCommonParams);
                    Logger.d("APM-SDK", "headerInfo:" + this.mAid + " " + this.mHeaderInfo);
                }
                if (!TextUtils.isEmpty(strOptString)) {
                    QuotaHelper.setHostAid(Long.parseLong(strOptString));
                }
                SDKContext.setContext(context);
                SDKContext.setCommonParams(this.mCommonParams);
                SDKContext.setHeader(this.mAid, JsonUtil.deepCopy(this.mHeaderInfo));
                this.mHttpService = (IHttpService) ServiceManager.getService(IHttpService.class);
                initConfig();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.framwork.co.sdkmonitor.sdk3", "inmo", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    public void monitorEvent(String str, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) {
        try {
            if (!this.mConfigExit) {
                this.mCacheData.insertServiceMonitorData(new ServiceMonitorData(str, 0, null, jSONObject, jSONObject2, jSONObject3, System.currentTimeMillis()));
            } else {
                monitorServiceAsync(str, 0, null, jSONObject, jSONObject2, jSONObject3, System.currentTimeMillis());
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.framwork.co.sdkmonitor.sdk3", "moe", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public void monitorStatusAndDuration(String str, int i, JSONObject jSONObject, JSONObject jSONObject2) {
        try {
            if (!this.mConfigExit) {
                this.mCacheData.insertServiceMonitorData(new ServiceMonitorData(str, i, jSONObject, null, null, jSONObject2, System.currentTimeMillis()));
            } else {
                monitorServiceAsync(str, i, jSONObject, null, null, jSONObject2, System.currentTimeMillis());
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.framwork.co.sdkmonitor.sdk3", "mostaanddu", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public void monitorStatusAndEvent(String str, int i, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) {
        try {
            if (!this.mConfigExit) {
                this.mCacheData.insertServiceMonitorData(new ServiceMonitorData(str, i, null, jSONObject, jSONObject2, jSONObject3, System.currentTimeMillis()));
            } else {
                monitorServiceAsync(str, i, null, jSONObject, jSONObject2, jSONObject3, System.currentTimeMillis());
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.framwork.co.sdkmonitor.sdk3", "monitorStatusAndEvent", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public void monitorServiceAsync(final String str, final int i, final JSONObject jSONObject, final JSONObject jSONObject2, final JSONObject jSONObject3, final JSONObject jSONObject4, final long j) {
        AsyncEventManager.getInstance().post(new Runnable() { // from class: com.bytedance.framwork.core.sdkmonitor.SDKMonitor.9
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                SDKMonitor.this.monitorService(str, i, jSONObject, jSONObject2, jSONObject3, jSONObject4, j);
            }
        });
    }

    private JSONObject packLog(String str, long j, long j2, String str2, String str3, String str4, int i) throws JSONException {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("log_type", str);
            jSONObject.put("duration", j);
            if (!TextUtils.isEmpty(str2)) {
                jSONObject.put("uri", Uri.parse(str2));
            }
            if (j2 > 0) {
                jSONObject.put("timestamp", j2);
            }
            jSONObject.put("status", i);
            if (!TextUtils.isEmpty(str3)) {
                jSONObject.put("ip", str3);
            }
            if (!TextUtils.isEmpty(str4)) {
                jSONObject.put("trace_code", str4);
            } else {
                jSONObject.put("trace_code", "");
            }
            jSONObject.put("network_type", getNetWorkType());
            return jSONObject;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.framwork.co.sdkmonitor.sdk3", "packLog", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public void handleApiError(long j, long j2, String str, String str2, String str3, int i, JSONObject jSONObject) throws JSONException {
        if (this.mDisableReportApiError != 1 && !isMatchBlackURI(str)) {
            JSONObject jSONObjectPackLog = packLog("api_error", j, j2, str, str2, str3, i);
            combineJson(jSONObjectPackLog, jSONObject);
            if (jSONObjectPackLog != null && jSONObjectPackLog.length() > 0) {
                addDebugMessage(jSONObjectPackLog);
                Monitor.getInstance().record(Long.parseLong(this.mAid), jSONObjectPackLog);
                return;
            }
            return;
        }
        if (SDKContext.isDebugMode()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("isMatchBlackURI or DisableReportApiError:");
            sb.append(str);
            Logger.i("APM-SDK", StringBuilderCache.release(sb));
        }
    }

    public void monitorApiError(final long j, final long j2, final String str, final String str2, final String str3, final int i, final JSONObject jSONObject) {
        try {
            if (!this.mConfigExit) {
                this.mCacheData.insertApiData(new ApiData("api_all", j, j2, str, str2, str3, i, jSONObject));
            } else {
                AsyncEventManager.getInstance().post(new Runnable() { // from class: com.bytedance.framwork.core.sdkmonitor.SDKMonitor.8
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public void run() throws JSONException {
                        SDKMonitor.this.handleApiError(j, j2, str, str2, str3, i, jSONObject);
                    }
                });
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.framwork.co.sdkmonitor.sdk3", "moapier", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public void monitorSLA(final long j, final long j2, final String str, final String str2, final String str3, final int i, final JSONObject jSONObject) {
        try {
            if (!this.mConfigExit) {
                this.mCacheData.insertApiData(new ApiData("api_all", j, j2, str, str2, str3, i, jSONObject));
            } else {
                AsyncEventManager.getInstance().post(new Runnable() { // from class: com.bytedance.framwork.core.sdkmonitor.SDKMonitor.7
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public void run() throws JSONException {
                        SDKMonitor.this.handleNetSLA(j, j2, str, str2, str3, i, jSONObject);
                    }
                });
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.framwork.co.sdkmonitor.sdk3", "monitorSLA", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public void handleNetSLA(long j, long j2, String str, String str2, String str3, int i, JSONObject jSONObject) throws JSONException {
        if (!isMatchBlackURI(str) && MonitorNetUtil.isNetworkAvailable(this.mContext)) {
            JSONObject jSONObjectPackLog = packLog("api_all", j, j2, str, str2, str3, i);
            combineJson(jSONObjectPackLog, jSONObject);
            if ((jSONObjectPackLog == null || !isMatchAllowURI(str)) && this.mReportSLA == 0) {
                if (SDKContext.isDebugMode()) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("not sampled:");
                    sb.append(str);
                    Logger.i("APM-SDK", StringBuilderCache.release(sb));
                    return;
                }
                return;
            }
            try {
                jSONObjectPackLog.put("hit_rules", 1);
                addDebugMessage(jSONObjectPackLog);
                Monitor.getInstance().record(Long.parseLong(this.mAid), jSONObjectPackLog);
                return;
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.framwork.co.sdkmonitor.sdk3", "handleNetSLA", "org/json/JSONException", ProfileManager.VERSION);
                return;
            }
        }
        if (SDKContext.isDebugMode()) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("isMatchBlackURI or net not available:");
            sb2.append(str);
            Logger.i("APM-SDK", StringBuilderCache.release(sb2));
        }
    }

    public void monitorService(String str, int i, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3, JSONObject jSONObject4, long j) {
        if (jSONObject4 == null) {
            try {
                jSONObject4 = new JSONObject();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.framwork.co.sdkmonitor.sdk3", "monitorService", "java/lang/Throwable", ProfileManager.VERSION);
                return;
            }
        }
        jSONObject4.put("log_type", "service_monitor");
        jSONObject4.put("service", str);
        jSONObject4.put("status", i);
        jSONObject4.put("network_type", getNetWorkType());
        jSONObject4.put("value", jSONObject);
        if (jSONObject2 != null) {
            jSONObject4.put("category", jSONObject2);
        }
        if (jSONObject3 != null) {
            jSONObject4.put("metric", jSONObject3);
        }
        if (jSONObject4.isNull("timestamp")) {
            jSONObject4.put("timestamp", j);
        }
        if (!TextUtils.isEmpty(getSessionId())) {
            jSONObject4.put("session_id", getSessionId());
        }
        if (getServiceSwitch(str)) {
            addDebugMessage(jSONObject4);
            Monitor.getInstance().record(Long.parseLong(this.mAid), jSONObject4);
        } else if (SDKContext.isDebugMode()) {
            Logger.i("APM-SDK", O.C("aid:", this.mAid, " ", str, " notSampled"));
        }
    }
}
