package com.ss.android.socialbase.downloader.utils;

import O.O;
import X.C440580H9h;
import X.C709802j7;
import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.net.Uri;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.util.Pair;
import android.util.SparseArray;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.socialbase.downloader.constants.DownloadInnerConstants;
import com.ss.android.socialbase.downloader.constants.ListenerType;
import com.ss.android.socialbase.downloader.depend.IDownloadMonitorDepend;
import com.ss.android.socialbase.downloader.depend.IDownloadThreadCheckListener;
import com.ss.android.socialbase.downloader.depend.ITempFileSaveCompleteCallback;
import com.ss.android.socialbase.downloader.downloader.DownloadComponentManager;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.exception.DownloadHttpException;
import com.ss.android.socialbase.downloader.exception.DownloadTTNetException;
import com.ss.android.socialbase.downloader.file.DownloadFile;
import com.ss.android.socialbase.downloader.file.DownloadFileUtils;
import com.ss.android.socialbase.downloader.impls.DownloadProxy;
import com.ss.android.socialbase.downloader.logger.Logger;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.socialbase.downloader.model.HttpHeader;
import com.ss.android.socialbase.downloader.model.RandomAccessOutputStream;
import com.ss.android.socialbase.downloader.monitor.DownloadMonitorHelper;
import com.ss.android.socialbase.downloader.network.AbsDownloadHttpConnection;
import com.ss.android.socialbase.downloader.network.IDownloadHeadHttpConnection;
import com.ss.android.socialbase.downloader.network.IDownloadHttpConnection;
import com.ss.android.socialbase.downloader.setting.DownloadSetting;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.net.ConnectException;
import java.net.HttpRetryException;
import java.net.MalformedURLException;
import java.net.NoRouteToHostException;
import java.net.PortUnreachableException;
import java.net.ProtocolException;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.net.UnknownServiceException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLHandshakeException;
import okhttp3.internal.http2.StreamResetException;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public class DownloadHelper {
    public static volatile String sAid;
    public static volatile String sChannel;
    public static volatile String sFullSecurityValue;
    public static Boolean sIsDownloaderProcess;
    public static Boolean sIsMainProcess;
    public static final String TAG = "DownloadHelper";
    public static volatile SparseArray<Boolean> saveTempFileStatusMap = new SparseArray<>();
    public static volatile SparseArray<List<ITempFileSaveCompleteCallback>> saveTempFileListeners = new SparseArray<>();
    public static volatile boolean mSleepDownloadingTask = false;

    /* renamed from: com_ss_android_socialbase_downloader_utils_DownloadHelper_-1216201004_android_database_Cursor_getColumnIndex, reason: not valid java name */
    public static int m804xc3533567(Cursor cursor, String str) {
        if (HeliosOptimize.shouldSkip(104503, cursor)) {
            return cursor.getColumnIndex(str);
        }
        Object[] objArr = {str};
        if (HeliosOptimize.shouldSkip(104503, cursor, objArr)) {
            return cursor.getColumnIndex(str);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)I");
        extraInfo.setHashTokenValue(-1216201004);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, "int", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return ((Integer) resultPreInvoke.getReturnValue()).intValue();
        }
        int columnIndex = cursor.getColumnIndex(str);
        heliosApiHook.postInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, Integer.valueOf(columnIndex), extraInfo, true);
        return columnIndex;
    }

    public static int convertToBytes(double d) {
        return (int) ((d * 1000.0d) / 8.0d);
    }

    public static boolean isMainProcess() {
        return com_ss_android_socialbase_downloader_utils_DownloadHelper_com_ss_android_ugc_aweme_lancet_MainProcessLancet_isMainProcess_DownloadHelper();
    }

    public static boolean isResponseDataFromBegin(int i) {
        return i == 200 || i == 201 || i == 0;
    }

    public static boolean com_ss_android_socialbase_downloader_utils_DownloadHelper_com_ss_android_ugc_aweme_lancet_MainProcessLancet_isMainProcess_DownloadHelper() {
        if (C440580H9h.LIZ()) {
            return C709802j7.LIZIZ();
        }
        return com_ss_android_socialbase_downloader_utils_DownloadHelper__isMainProcess$___twin___();
    }

    public static Set<String> getDbInitSceneSet() {
        return parseJSONArrayToSet(DownloadSetting.obtainGlobal().optJSONArray("db_init_monitor_scene_list"));
    }

    public static Set<String> getSkipDbInitExpectMimeTypeSet() {
        return parseJSONArrayToSet(DownloadSetting.obtainGlobal().optJSONArray("skip_db_init_expect_mime_type"));
    }

    public static Set<String> getSkipDbInitSceneSet() {
        return parseJSONArrayToSet(DownloadSetting.obtainGlobal().optJSONArray("skip_db_init_monitor_scene_list"));
    }

    public static boolean needNotifyDownloaderProcess() {
        if (!isDownloaderProcess() && DownloadComponentManager.isDownloadInMultiProcess() && DownloadProxy.get(true).isServiceAlive()) {
            return true;
        }
        return false;
    }

    public static String getSecurityValue() {
        if (sFullSecurityValue != null) {
            return sFullSecurityValue;
        }
        if (!TextUtils.isEmpty(sAid) && !TextUtils.isEmpty(sChannel)) {
            sFullSecurityValue = O.C("StaticResource/file/Downloader aid/", sAid, "/", sChannel, "/Android");
            return sFullSecurityValue;
        }
        return "StaticResource/file/Downloader";
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0067  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean com_ss_android_socialbase_downloader_utils_DownloadHelper__isMainProcess$___twin___() {
        /*
            java.lang.Boolean r0 = com.ss.android.socialbase.downloader.utils.DownloadHelper.sIsMainProcess
            if (r0 == 0) goto L9
            boolean r0 = r0.booleanValue()
            return r0
        L9:
            com.ss.android.socialbase.downloader.setting.DownloadSetting r1 = com.ss.android.socialbase.downloader.setting.DownloadSetting.obtainGlobal()
            java.lang.String r0 = "force_independent_process"
            int r0 = r1.optInt(r0)
            if (r0 <= 0) goto L1e
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            com.ss.android.socialbase.downloader.utils.DownloadHelper.sIsMainProcess = r0
            boolean r0 = r0.booleanValue()
            return r0
        L1e:
            com.ss.android.socialbase.downloader.setting.DownloadSetting r1 = com.ss.android.socialbase.downloader.setting.DownloadSetting.obtainGlobal()
            java.lang.String r0 = "force_main_process"
            int r0 = r1.optInt(r0)
            if (r0 <= 0) goto L33
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            com.ss.android.socialbase.downloader.utils.DownloadHelper.sIsMainProcess = r0
            boolean r0 = r0.booleanValue()
            return r0
        L33:
            android.content.Context r0 = com.ss.android.socialbase.downloader.downloader.DownloadComponentManager.getAppContext()
            r2 = 1
            if (r0 != 0) goto L3b
            return r2
        L3b:
            android.content.Context r0 = com.ss.android.socialbase.downloader.downloader.DownloadComponentManager.getAppContext()
            java.lang.String r1 = com.ss.android.socialbase.downloader.utils.DownloadUtils.getCurProcessName(r0)
            if (r1 == 0) goto L67
            java.lang.String r0 = ":"
            boolean r0 = r1.contains(r0)
            if (r0 == 0) goto L58
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            com.ss.android.socialbase.downloader.utils.DownloadHelper.sIsMainProcess = r0
        L51:
            java.lang.Boolean r0 = com.ss.android.socialbase.downloader.utils.DownloadHelper.sIsMainProcess
            boolean r0 = r0.booleanValue()
            return r0
        L58:
            android.content.Context r0 = com.ss.android.socialbase.downloader.downloader.DownloadComponentManager.getAppContext()
            java.lang.String r0 = r0.getPackageName()
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L67
            goto L68
        L67:
            r2 = 0
        L68:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r2)
            com.ss.android.socialbase.downloader.utils.DownloadHelper.sIsMainProcess = r0
            goto L51
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.socialbase.downloader.utils.DownloadHelper.com_ss_android_socialbase_downloader_utils_DownloadHelper__isMainProcess$___twin___():boolean");
    }

    public static Map<String, SceneLruLimitInfo> getDbInitSceneLruLimitMap() {
        int i;
        Set<String> jSONArrayToSet = parseJSONArrayToSet(DownloadSetting.obtainGlobal().optJSONArray("lru_db_init_monitor_scene_limit_list"));
        if (jSONArrayToSet == null || jSONArrayToSet.isEmpty()) {
            return null;
        }
        HashMap map = new HashMap();
        try {
            Iterator<String> it = jSONArrayToSet.iterator();
            while (it.hasNext()) {
                String[] strArrSplit = it.next().split(Constants.COLON_SEPARATOR);
                if (strArrSplit != null && strArrSplit.length > 0) {
                    String str = strArrSplit[0];
                    if (!TextUtils.isEmpty(str) && (i = Integer.parseInt(strArrSplit[1])) > 0) {
                        map.put(str, new SceneLruLimitInfo(0, i));
                    }
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.soc26.dow.ut.dow38", "getDbInitSceneLruLimitMap", "java/lang/Throwable", ProfileManager.VERSION);
            String str2 = TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Error");
            sb.append(th);
            Logger.globalError(str2, "getDbInitSceneLruLimitSet", StringBuilderCache.release(sb));
        }
        if (map.isEmpty()) {
            return null;
        }
        return map;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0044  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean isDownloaderProcess() {
        /*
            java.lang.Boolean r0 = com.ss.android.socialbase.downloader.utils.DownloadHelper.sIsDownloaderProcess
            if (r0 == 0) goto L9
            boolean r0 = r0.booleanValue()
            return r0
        L9:
            android.content.Context r0 = com.ss.android.socialbase.downloader.downloader.DownloadComponentManager.getAppContext()
            if (r0 != 0) goto L11
            r0 = 0
            return r0
        L11:
            android.content.Context r0 = com.ss.android.socialbase.downloader.downloader.DownloadComponentManager.getAppContext()
            java.lang.String r2 = com.ss.android.socialbase.downloader.utils.DownloadUtils.getCurProcessName(r0)
            if (r2 == 0) goto L44
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            android.content.Context r0 = com.ss.android.socialbase.downloader.downloader.DownloadComponentManager.getAppContext()
            java.lang.String r0 = r0.getPackageName()
            r1.append(r0)
            java.lang.String r0 = ":downloader"
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L44
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            com.ss.android.socialbase.downloader.utils.DownloadHelper.sIsDownloaderProcess = r0
        L3d:
            java.lang.Boolean r0 = com.ss.android.socialbase.downloader.utils.DownloadHelper.sIsDownloaderProcess
            boolean r0 = r0.booleanValue()
            return r0
        L44:
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            com.ss.android.socialbase.downloader.utils.DownloadHelper.sIsDownloaderProcess = r0
            goto L3d
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.socialbase.downloader.utils.DownloadHelper.isDownloaderProcess():boolean");
    }

    public static void updateCacheSetting() {
        try {
            String[] strArr = {"lru_download_info_cache_enable", "optimize_download_cache"};
            int i = 0;
            SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(DownloadComponentManager.getAppContext(), "sp_download_setting_cache", 0);
            JSONObject globalSettings = DownloadSetting.getGlobalSettings();
            if (globalSettings.optInt("enable_setting_cache") > 0) {
                SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                int i2 = 0;
                boolean z = false;
                do {
                    String str = strArr[i2];
                    int iOptInt = globalSettings.optInt(str, 0);
                    if (sharedPreferences.getInt(str, 0) != iOptInt) {
                        editorEdit.putInt(str, iOptInt);
                        if (Logger.debug()) {
                            Logger.globalDebug(TAG, "updateCacheSetting", "Key:" + str + " Value:" + iOptInt);
                        }
                        z = true;
                    }
                    i2++;
                } while (i2 < 2);
                if (z) {
                    editorEdit.apply();
                    return;
                }
                return;
            }
            while (true) {
                if (sharedPreferences.contains(strArr[i])) {
                    sharedPreferences.edit().clear().apply();
                    break;
                } else {
                    i++;
                    if (i >= 2) {
                        break;
                    }
                }
            }
            if (Logger.debug()) {
                Logger.globalDebug(TAG, "updateCacheSetting", "Disable cache setting");
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.soc26.dow.ut.dow38", "updateCacheSetting", "java/lang/Throwable", ProfileManager.VERSION);
            Logger.globalError(TAG, "updateCacheSetting", "Error:" + th);
        }
    }

    public static long getFirstOffset(DownloadInfo downloadInfo) {
        if (downloadInfo == null) {
            return -1L;
        }
        return downloadInfo.getCurBytes();
    }

    public static ListenerType convertListenerType(int i) {
        ListenerType listenerType = ListenerType.MAIN;
        ListenerType listenerType2 = ListenerType.SUB;
        if (i != listenerType2.ordinal()) {
            listenerType2 = ListenerType.NOTIFICATION;
            if (i != listenerType2.ordinal()) {
                return listenerType;
            }
        }
        return listenerType2;
    }

    public static boolean isChunkedTask(IDownloadHeadHttpConnection iDownloadHeadHttpConnection) {
        if (iDownloadHeadHttpConnection == null) {
            return false;
        }
        if (!"chunked".equals(iDownloadHeadHttpConnection.getResponseHeaderField("Transfer-Encoding")) && DownloadUtils.getContentLength(iDownloadHeadHttpConnection) != -1) {
            return false;
        }
        return true;
    }

    public static boolean isConnectionException(Throwable th) {
        if (th == null) {
            return false;
        }
        String throwableMsg = DownloadUtils.getThrowableMsg(th);
        if (TextUtils.isEmpty(throwableMsg) || !throwableMsg.contains("Exception in connect")) {
            return false;
        }
        return true;
    }

    public static boolean isHttpsError(BaseException baseException) {
        if (baseException == null) {
            return false;
        }
        if (baseException.getErrorCode() != 1011 && (baseException.getCause() == null || !(baseException.getCause() instanceof SSLHandshakeException))) {
            return false;
        }
        return true;
    }

    public static boolean isInterceptError(Throwable th) {
        if (th != null && (th instanceof BaseException) && ((BaseException) th).getErrorCode() == 1083) {
            return true;
        }
        return false;
    }

    public static boolean isNetNotAvailableException(Throwable th) {
        if (th == null) {
            return false;
        }
        String throwableMsg = DownloadUtils.getThrowableMsg(th);
        if (TextUtils.isEmpty(throwableMsg) || !throwableMsg.contains("network not available")) {
            return false;
        }
        return true;
    }

    public static boolean isResponseCodeError(BaseException baseException) {
        if (baseException instanceof DownloadHttpException) {
            DownloadHttpException downloadHttpException = (DownloadHttpException) baseException;
            if (downloadHttpException.getHttpStatusCode() == 412 || downloadHttpException.getHttpStatusCode() == 416) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static List<Integer> setConvertToList(Set<Integer> set) {
        if (set == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<Integer> it = set.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        return arrayList;
    }

    public static void checkWorkerThread(String str) {
        if (Logger.debug() && DownloadUtils.isMainThread()) {
            String str2 = TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("This method:");
            sb.append(str);
            sb.append(" cannot be executed on the main thread");
            Logger.globalError(str2, "checkWorkerThread", StringBuilderCache.release(sb));
            IDownloadThreadCheckListener downloadThreadCheckListener = DownloadComponentManager.getDownloadThreadCheckListener();
            if (downloadThreadCheckListener != null) {
                downloadThreadCheckListener.onError(str);
            }
        }
    }

    public static long getCurByte(DownloadInfo downloadInfo) {
        if (downloadInfo == null) {
            return 0L;
        }
        boolean zIsFileDataValid = downloadInfo.isFileDataValid();
        if (Logger.debugScene(downloadInfo)) {
            String str = TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ResumeAvailable:");
            sb.append(zIsFileDataValid);
            Logger.taskDebug(str, downloadInfo, "getCurByte", StringBuilderCache.release(sb));
        }
        if (!zIsFileDataValid) {
            return 0L;
        }
        return downloadInfo.getCurBytes();
    }

    public static boolean isCdnCacheHit(List<Pair<String, String>> list) {
        if (list == null) {
            return false;
        }
        for (Pair<String, String> pair : list) {
            if (!TextUtils.isEmpty((CharSequence) pair.second) && ((String) pair.second).toLowerCase().contains("hit")) {
                return true;
            }
        }
        return false;
    }

    public static boolean isForbiddenException(Throwable th) {
        if (th == null) {
            return false;
        }
        String throwableMsg = DownloadUtils.getThrowableMsg(th);
        if ((th instanceof DownloadHttpException) && (((DownloadHttpException) th).getHttpStatusCode() == 403 || (!TextUtils.isEmpty(throwableMsg) && throwableMsg.contains("403")))) {
            return true;
        }
        if (TextUtils.isEmpty(throwableMsg) || !throwableMsg.contains("Forbidden")) {
            return false;
        }
        return true;
    }

    public static boolean isHttpDataDirtyError(BaseException baseException) {
        if (baseException != null) {
            if (baseException.getErrorCode() == 1051 || baseException.getErrorCode() == 1027 || baseException.getErrorCode() == 1026 || baseException.getErrorCode() == 1044) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static boolean isResponseCode412Error(Throwable th) {
        if (th == null) {
            return false;
        }
        if (DownloadComponentManager.getTTNetHandler().getResponseCode(th) == 412) {
            return true;
        }
        String throwableMsg = DownloadUtils.getThrowableMsg(th);
        if (TextUtils.isEmpty(throwableMsg) || !throwableMsg.contains("Precondition Failed")) {
            return false;
        }
        return true;
    }

    public static boolean isResponseCode416Error(Throwable th) {
        if (th == null) {
            return false;
        }
        if (DownloadComponentManager.getTTNetHandler().getResponseCode(th) == 416) {
            return true;
        }
        String throwableMsg = DownloadUtils.getThrowableMsg(th);
        if (TextUtils.isEmpty(throwableMsg) || !throwableMsg.contains("Requested Range Not Satisfiable")) {
            return false;
        }
        return true;
    }

    public static boolean isTimeOutException(Throwable th) {
        if (th == null) {
            return false;
        }
        String throwableMsg = DownloadUtils.getThrowableMsg(th);
        if (!(th instanceof SocketTimeoutException)) {
            if (TextUtils.isEmpty(throwableMsg)) {
                return false;
            }
            if (!throwableMsg.contains("time out") && !throwableMsg.contains("Time-out")) {
                return false;
            }
        }
        return true;
    }

    public static HashMap<String, Integer> jsonObjectToHashMap(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        HashMap<String, Integer> map = new HashMap<>();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            if (next != null) {
                map.put(next, Integer.valueOf(jSONObject.optInt(next, 0)));
            }
        }
        if (map.isEmpty()) {
            return null;
        }
        return map;
    }

    public static Map<Integer, DownloadInfo> listConvertToMap(List<DownloadInfo> list) {
        if (list == null) {
            return null;
        }
        HashMap map = new HashMap();
        for (DownloadInfo downloadInfo : list) {
            if (downloadInfo.getId() != 0) {
                map.put(Integer.valueOf(downloadInfo.getId()), downloadInfo);
            }
        }
        return map;
    }

    public static long parseContentRangeOfInstanceLength(String str) {
        if (str == null) {
            return -1L;
        }
        String[] strArrSplit = str.split("/");
        if (strArrSplit.length >= 2) {
            try {
                return Long.parseLong(strArrSplit[1]);
            } catch (NumberFormatException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.soc26.dow.ut.dow38", "parseContentRangeOfInstanceLength", "java/lang/NumberFormatException", ProfileManager.VERSION);
                Logger.globalError(TAG, "parseContentRangeOfInstanceLength", "Exception:" + e);
            }
        }
        return -1L;
    }

    public static Set<String> parseJSONArrayToSet(JSONArray jSONArray) {
        if (jSONArray != null && jSONArray.length() > 0) {
            HashSet hashSet = new HashSet();
            for (int i = 0; i < jSONArray.length(); i++) {
                try {
                    hashSet.add(JSONArrayProtectorUtils.getString(jSONArray, i));
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.soc26.dow.ut.dow38", "parseJSONArrayToSet", "org/json/JSONException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
            return hashSet;
        }
        return null;
    }

    public static long parserMaxAge(String str) {
        long j = 0;
        if (TextUtils.isEmpty(str)) {
            return 0L;
        }
        try {
            Matcher matcher = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("max-age=([0-9]+)").matcher(str);
            if (matcher.find()) {
                j = Long.parseLong(matcher.group(1));
                return j;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.soc26.dow.ut.dow38", "parserMaxAge", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
        return j;
    }

    public static void setSleepDownloadingTask(boolean z) {
        mSleepDownloadingTask = z;
        if (Logger.debug()) {
            String str = TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("SleepDownloadingTask:");
            sb.append(mSleepDownloadingTask);
            Logger.globalDebug(str, "setSleepDownloadingTask", StringBuilderCache.release(sb));
        }
    }

    public static <K> HashMap<Integer, K> sparseArrayToHashMap(SparseArray<K> sparseArray) {
        if (sparseArray == null) {
            return null;
        }
        HashMap<Integer, K> map = new HashMap<>();
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            int iKeyAt = sparseArray.keyAt(i);
            map.put(Integer.valueOf(iKeyAt), sparseArray.valueAt(i));
        }
        return map;
    }

    public static int getCacheSettingInt(String str) {
        int i = 0;
        try {
            i = KevaSpAopHook.getSharedPreferences(DownloadComponentManager.getAppContext(), "sp_download_setting_cache", 0).getInt(str, 0);
            if (Logger.debug()) {
                Logger.globalDebug(TAG, "getCacheSettingInt", "Key:" + str + " Value:" + i);
                return i;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.soc26.dow.ut.dow38", "getCacheSettingInt", "java/lang/Throwable", ProfileManager.VERSION);
            Logger.globalError(TAG, "getCacheSettingInt", "Error:" + th);
        }
        return i;
    }

    public static void trySleepDownloadingTask(DownloadInfo downloadInfo) {
        if (mSleepDownloadingTask && downloadInfo != null && downloadInfo.getTaskSleepTime() <= 0) {
            try {
                int iOptInt = DownloadSetting.obtainGlobal().optInt("downloading_task_anr_sleep_time_s");
                if (iOptInt <= 0) {
                    return;
                }
                JSONArray jSONArrayOptJSONArray = DownloadSetting.obtainGlobal().optJSONArray("downloading_task_anr_sleep_prohibit_scene_list");
                if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                    for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                        String strOptString = jSONArrayOptJSONArray.optString(i);
                        if (!TextUtils.isEmpty(strOptString) && strOptString.equalsIgnoreCase(downloadInfo.getMonitorScene())) {
                            return;
                        }
                    }
                }
                downloadInfo.setTaskSleepTime(iOptInt);
                if (Logger.debugScene(downloadInfo.getMonitorScene())) {
                    String str = TAG;
                    int id = downloadInfo.getId();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Sleep:");
                    sb.append(iOptInt);
                    Logger.taskDebug(str, id, "trySleepDownloadingTask", StringBuilderCache.release(sb));
                }
                Thread.sleep(iOptInt * 1000);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.soc26.dow.ut.dow38", "trySleepDownloadingTask", "java/lang/Throwable", ProfileManager.VERSION);
                String str2 = TAG;
                int id2 = downloadInfo.getId();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("Error:");
                sb2.append(th);
                Logger.taskError(str2, id2, "trySleepDownloadingTask", StringBuilderCache.release(sb2));
            }
        }
    }

    public static DownloadInfo parseDownloadInfo(Cursor cursor) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        if (cursor == null) {
            return new DownloadInfo();
        }
        DownloadInfo.RawBuilder rawBuilder = new DownloadInfo.RawBuilder();
        try {
            int iM804xc3533567 = m804xc3533567(cursor, "_id");
            if (iM804xc3533567 != -1) {
                rawBuilder.id = cursor.getInt(iM804xc3533567);
            }
            int iM804xc35335672 = m804xc3533567(cursor, "name");
            if (iM804xc35335672 != -1) {
                rawBuilder.name(cursor.getString(iM804xc35335672));
            }
            int iM804xc35335673 = m804xc3533567(cursor, MiPushMessage.KEY_TITLE);
            if (iM804xc35335673 != -1) {
                rawBuilder.title(cursor.getString(iM804xc35335673));
            }
            int iM804xc35335674 = m804xc3533567(cursor, "url");
            if (iM804xc35335674 != -1) {
                rawBuilder.url(cursor.getString(iM804xc35335674));
            }
            int iM804xc35335675 = m804xc3533567(cursor, "savePath");
            if (iM804xc35335675 != -1) {
                rawBuilder.savePath(cursor.getString(iM804xc35335675));
            }
            int iM804xc35335676 = m804xc3533567(cursor, "tempPath");
            if (iM804xc35335676 != -1) {
                rawBuilder.tempPath(cursor.getString(iM804xc35335676));
            }
            int iM804xc35335677 = m804xc3533567(cursor, "chunkCount");
            if (iM804xc35335677 != -1) {
                rawBuilder.chunkCount = cursor.getInt(iM804xc35335677);
            }
            int iM804xc35335678 = m804xc3533567(cursor, "status");
            boolean z9 = false;
            if (iM804xc35335678 != -1) {
                rawBuilder.status = cursor.getInt(iM804xc35335678);
            } else {
                rawBuilder.status = 0;
            }
            int iM804xc35335679 = m804xc3533567(cursor, "curBytes");
            if (iM804xc35335679 != -1) {
                rawBuilder.curBytes = cursor.getLong(iM804xc35335679);
            } else {
                rawBuilder.curBytes = 0L;
            }
            int iM804xc353356710 = m804xc3533567(cursor, "backCurBytes");
            if (iM804xc353356710 != -1) {
                rawBuilder.backCurBytes = cursor.getLong(iM804xc353356710);
            } else {
                rawBuilder.backCurBytes = 0L;
            }
            int iM804xc353356711 = m804xc3533567(cursor, "totalBytes");
            if (iM804xc353356711 != -1) {
                rawBuilder.totalBytes = cursor.getLong(iM804xc353356711);
            }
            int iM804xc353356712 = m804xc3533567(cursor, "eTag");
            if (iM804xc353356712 != -1) {
                rawBuilder.etag = cursor.getString(iM804xc353356712);
            }
            int iM804xc353356713 = m804xc3533567(cursor, "onlyWifi");
            if (iM804xc353356713 != -1) {
                if (cursor.getInt(iM804xc353356713) != 0) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                rawBuilder.onlyWifi(z8);
            }
            int iM804xc353356714 = m804xc3533567(cursor, "force");
            if (iM804xc353356714 != -1) {
                if (cursor.getInt(iM804xc353356714) != 0) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                rawBuilder.force(z7);
            }
            int iM804xc353356715 = m804xc3533567(cursor, "retryCount");
            if (iM804xc353356715 != -1) {
                rawBuilder.retryCount(cursor.getInt(iM804xc353356715));
            }
            int iM804xc353356716 = m804xc3533567(cursor, MiPushMessage.KEY_EXTRA);
            if (iM804xc353356716 != -1) {
                rawBuilder.extra(cursor.getString(iM804xc353356716));
            }
            int iM804xc353356717 = m804xc3533567(cursor, "mimeType");
            if (iM804xc353356717 != -1) {
                rawBuilder.mimeType(cursor.getString(iM804xc353356717));
            }
            int iM804xc353356718 = m804xc3533567(cursor, "notificationEnable");
            if (iM804xc353356718 != -1) {
                if (cursor.getInt(iM804xc353356718) != 0) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                rawBuilder.showNotification(z6);
            }
            int iM804xc353356719 = m804xc3533567(cursor, "notificationVisibility");
            if (iM804xc353356719 != -1) {
                rawBuilder.notificationVisibility = cursor.getInt(iM804xc353356719);
            }
            int iM804xc353356720 = m804xc3533567(cursor, "isFirstDownload");
            if (iM804xc353356720 != -1) {
                if (cursor.getInt(iM804xc353356720) == 1) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                rawBuilder.isFirstDownload = z5;
            }
            int iM804xc353356721 = m804xc3533567(cursor, "isFirstSuccess");
            if (iM804xc353356721 != -1) {
                if (cursor.getInt(iM804xc353356721) == 1) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                rawBuilder.isFirstSuccess = z4;
            }
            int iM804xc353356722 = m804xc3533567(cursor, "needHttpsToHttpRetry");
            if (iM804xc353356722 != -1) {
                if (cursor.getInt(iM804xc353356722) == 1) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                rawBuilder.needHttpsToHttpRetry(z3);
            }
            int iM804xc353356723 = m804xc3533567(cursor, "downloadTime");
            if (iM804xc353356723 != -1) {
                rawBuilder.downloadTime = cursor.getLong(iM804xc353356723);
            }
            int iM804xc353356724 = m804xc3533567(cursor, "packageName");
            if (iM804xc353356724 != -1) {
                rawBuilder.packageName(cursor.getString(iM804xc353356724));
            }
            int iM804xc353356725 = m804xc3533567(cursor, "md5");
            if (iM804xc353356725 != -1) {
                rawBuilder.md5(cursor.getString(iM804xc353356725));
            }
            int iM804xc353356726 = m804xc3533567(cursor, "curRetryTime");
            if (iM804xc353356726 != -1) {
                rawBuilder.curRetryTime = cursor.getInt(iM804xc353356726);
            }
            int iM804xc353356727 = m804xc3533567(cursor, "defaultHttpServiceBackUp");
            if (iM804xc353356727 != -1) {
                if (cursor.getInt(iM804xc353356727) == 1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                rawBuilder.needDefaultHttpServiceBackUp(z2);
            }
            int iM804xc353356728 = m804xc3533567(cursor, "backUpUrlsStr");
            if (iM804xc353356728 != -1) {
                rawBuilder.backUpUrlsStr = cursor.getString(iM804xc353356728);
            }
            int iM804xc353356729 = m804xc3533567(cursor, "backUpUrlRetryCount");
            if (iM804xc353356729 != -1) {
                rawBuilder.backUpUrlRetryCount(cursor.getInt(iM804xc353356729));
            }
            int iM804xc353356730 = m804xc3533567(cursor, "realDownloadTime");
            if (iM804xc353356730 != -1) {
                rawBuilder.realDownloadTime = cursor.getLong(iM804xc353356730);
            }
            int iM804xc353356731 = m804xc3533567(cursor, "realBackDownloadTime");
            if (iM804xc353356731 != -1) {
                rawBuilder.realBackDownloadTime = cursor.getLong(iM804xc353356731);
            }
            int iM804xc353356732 = m804xc3533567(cursor, "independentProcess");
            if (iM804xc353356732 != -1) {
                if (cursor.getInt(iM804xc353356732) == 1) {
                    z = true;
                } else {
                    z = false;
                }
                rawBuilder.needIndependentProcess(z);
            }
            int iM804xc353356733 = m804xc3533567(cursor, "auxiliaryJsonobjectString");
            if (iM804xc353356733 != -1) {
                rawBuilder.dbJsonDataString = cursor.getString(iM804xc353356733);
            }
            int iM804xc353356734 = m804xc3533567(cursor, "iconUrl");
            if (iM804xc353356734 != -1) {
                rawBuilder.iconUrl(cursor.getString(iM804xc353356734));
            }
            int iM804xc353356735 = m804xc3533567(cursor, "appVersionCode");
            if (iM804xc353356735 != -1) {
                rawBuilder.appVersionCode(cursor.getInt(iM804xc353356735));
            }
            int iM804xc353356736 = m804xc3533567(cursor, "downloadStartTimeStamp");
            if (iM804xc353356736 != -1) {
                rawBuilder.downloadStartTimeStamp = cursor.getLong(iM804xc353356736);
            }
            int iM804xc353356737 = m804xc3533567(cursor, "downloadFinishTimeStamp");
            if (iM804xc353356737 != -1) {
                rawBuilder.downloadFinishTimeStamp = cursor.getLong(iM804xc353356737);
            }
            int iM804xc353356738 = m804xc3533567(cursor, "installedTimeStamp");
            if (iM804xc353356738 != -1) {
                rawBuilder.installedTimeStamp = cursor.getLong(iM804xc353356738);
            }
            int iM804xc353356739 = m804xc3533567(cursor, "cacheLifeTimeMax");
            if (iM804xc353356739 != -1) {
                rawBuilder.cacheLifeTimeMax(cursor.getLong(iM804xc353356739));
            }
            int iM804xc353356740 = m804xc3533567(cursor, "hasDoInstallation");
            if (iM804xc353356740 != -1) {
                if (cursor.getInt(iM804xc353356740) == 1) {
                    z9 = true;
                }
                rawBuilder.hasDoInstallation = z9;
            }
            int iM804xc353356741 = m804xc3533567(cursor, "pcdnUrlsStr");
            if (iM804xc353356741 != -1) {
                rawBuilder.pcdnUrlsStr = cursor.getString(iM804xc353356741);
            }
            int iM804xc353356742 = m804xc3533567(cursor, "cdnUrlsStr");
            if (iM804xc353356742 != -1) {
                rawBuilder.cdnUrlsStr = cursor.getString(iM804xc353356742);
            }
            int iM804xc353356743 = m804xc3533567(cursor, "monitorScene");
            if (iM804xc353356743 != -1) {
                rawBuilder.monitorScene(cursor.getString(iM804xc353356743));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.soc26.dow.ut.dow38", "padowi", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        return rawBuilder.build();
    }

    public static ContentValues toContentValues(DownloadInfo downloadInfo) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("_id", Integer.valueOf(downloadInfo.getRawId()));
        contentValues.put("url", downloadInfo.getUrl());
        contentValues.put("savePath", downloadInfo.getSavePath());
        contentValues.put("tempPath", downloadInfo.getRawTempPath());
        contentValues.put("name", downloadInfo.getName());
        contentValues.put("chunkCount", Integer.valueOf(downloadInfo.getChunkCount()));
        contentValues.put("status", Integer.valueOf(downloadInfo.getStatus()));
        contentValues.put("curBytes", Long.valueOf(downloadInfo.getCurBytes()));
        contentValues.put("backCurBytes", Long.valueOf(downloadInfo.getBackCurBytes()));
        contentValues.put("totalBytes", Long.valueOf(downloadInfo.getTotalBytes()));
        contentValues.put("eTag", downloadInfo.geteTag());
        contentValues.put("onlyWifi", Integer.valueOf(downloadInfo.isOnlyWifi() ? 1 : 0));
        contentValues.put("force", Integer.valueOf(downloadInfo.isForce() ? 1 : 0));
        contentValues.put("retryCount", Integer.valueOf(downloadInfo.getRetryCount()));
        contentValues.put(MiPushMessage.KEY_EXTRA, downloadInfo.getExtra());
        contentValues.put("mimeType", downloadInfo.getMimeType());
        contentValues.put(MiPushMessage.KEY_TITLE, downloadInfo.getRawTitle());
        contentValues.put("notificationEnable", Integer.valueOf(downloadInfo.isShowNotification() ? 1 : 0));
        contentValues.put("notificationVisibility", Integer.valueOf(downloadInfo.getNotificationVisibility()));
        contentValues.put("isFirstDownload", Integer.valueOf(downloadInfo.getIsFirstDownload() ? 1 : 0));
        contentValues.put("isFirstSuccess", Integer.valueOf(downloadInfo.isFirstSuccess() ? 1 : 0));
        contentValues.put("needHttpsToHttpRetry", Integer.valueOf(downloadInfo.isNeedHttpsToHttpRetry() ? 1 : 0));
        contentValues.put("downloadTime", Long.valueOf(downloadInfo.getDownloadTime()));
        contentValues.put("packageName", downloadInfo.getPackageName());
        contentValues.put("md5", downloadInfo.getMd5());
        contentValues.put("curRetryTime", Integer.valueOf(downloadInfo.getCurRetryTime()));
        contentValues.put("defaultHttpServiceBackUp", Integer.valueOf(downloadInfo.isNeedDefaultHttpServiceBackUp() ? 1 : 0));
        contentValues.put("chunkRunnableReuse", (Integer) 0);
        contentValues.put("chunkDowngradeRetry", (Integer) 0);
        contentValues.put("backUpUrlsStr", downloadInfo.getBackUpUrlsStr());
        contentValues.put("backUpUrlRetryCount", Integer.valueOf(downloadInfo.getBackUpUrlRetryCount()));
        contentValues.put("realDownloadTime", Long.valueOf(downloadInfo.getRawRealDownloadTime()));
        contentValues.put("realBackDownloadTime", Long.valueOf(downloadInfo.getRawRealBackDownloadTime()));
        contentValues.put("independentProcess", Integer.valueOf(downloadInfo.isNeedIndependentProcess() ? 1 : 0));
        contentValues.put("auxiliaryJsonobjectString", downloadInfo.getDBJsonDataString());
        contentValues.put("iconUrl", downloadInfo.getIconUrl());
        contentValues.put("appVersionCode", Integer.valueOf(downloadInfo.getAppVersionCode()));
        contentValues.put("taskId", (String) null);
        contentValues.put("downloadStartTimeStamp", Long.valueOf(downloadInfo.getDownloadStartTimeStamp()));
        contentValues.put("downloadFinishTimeStamp", Long.valueOf(downloadInfo.getDownloadFinishTimeStamp()));
        contentValues.put("installedTimeStamp", Long.valueOf(downloadInfo.getInstalledTimeStamp()));
        contentValues.put("hasDoInstallation", Integer.valueOf(downloadInfo.isHasDoInstallation() ? 1 : 0));
        contentValues.put("cacheLifeTimeMax", Long.valueOf(downloadInfo.getCacheLifeTimeMax()));
        contentValues.put("pcdnUrlsStr", downloadInfo.getPcdnUrlsStr());
        contentValues.put("cdnUrlsStr", downloadInfo.getCdnUrlsStr());
        contentValues.put("monitorScene", downloadInfo.getMonitorScene());
        return contentValues;
    }

    public static class SceneLruLimitInfo {
        public int curCount;
        public int limit;

        public SceneLruLimitInfo(int i, int i2) {
            this.curCount = i;
            this.limit = i2;
        }
    }

    public static boolean copyFile(File file, File file2) {
        return copyFile(file, file2, true);
    }

    public static void parseTTNetException(Throwable th, String str) throws DownloadTTNetException {
        DownloadTTNetException tTNetException = getTTNetException(th, str);
        if (tTNetException == null) {
        } else {
            throw tTNetException;
        }
    }

    public static boolean canAcceptPartial(int i, String str) {
        if (i >= 400) {
            return false;
        }
        if (i != 206 && i != 1 && !"bytes".equals(str)) {
            return false;
        }
        return true;
    }

    public static boolean checkPermission(Context context, String str) {
        if (context == null || TextUtils.isEmpty(str) || context.checkCallingOrSelfPermission(str) != 0) {
            return false;
        }
        return true;
    }

    public static String getFixLengthString(String str, int i) {
        if (i == 0) {
            return "";
        }
        if (!TextUtils.isEmpty(str) && str.length() > i) {
            return str.substring(0, i);
        }
        return str;
    }

    public static void setAppInfo(String str, String str2) {
        if (!TextUtils.isEmpty(str)) {
            sAid = str;
        }
        if (!TextUtils.isEmpty(str2)) {
            sChannel = str2;
        }
    }

    public static <K, V> void copyMap(Map<K, V> map, Map<K, V> map2) {
        if (map != null && map2 != null) {
            for (Map.Entry<K, V> entry : map.entrySet()) {
                if (entry.getKey() != null) {
                    map2.put(entry.getKey(), entry.getValue());
                }
            }
        }
    }

    public static DownloadTTNetException getTTNetException(Throwable th, String str) {
        DownloadTTNetException downloadTTNetExceptionTranslateTTNetException = DownloadComponentManager.getTTNetHandler().translateTTNetException(th, null);
        if (downloadTTNetExceptionTranslateTTNetException == null && (downloadTTNetExceptionTranslateTTNetException = DownloadComponentManager.getTTNetHandler().translateTTNetException(th.getCause(), null)) == null) {
            return null;
        }
        DownloadTTNetException downloadTTNetException = new DownloadTTNetException(downloadTTNetExceptionTranslateTTNetException.getErrorCode(), DownloadUtils.getErrorMsgWithTagPrefix(downloadTTNetExceptionTranslateTTNetException, str));
        downloadTTNetException.setRequestLog(downloadTTNetExceptionTranslateTTNetException.getRequestLog());
        downloadTTNetException.setRemoteIp(downloadTTNetExceptionTranslateTTNetException.getRemoteIp());
        return downloadTTNetException;
    }

    public static void injectRemoteIp(IDownloadHttpConnection iDownloadHttpConnection, BaseException baseException) {
        if (iDownloadHttpConnection != null && (iDownloadHttpConnection instanceof AbsDownloadHttpConnection) && baseException != null && (baseException instanceof DownloadTTNetException)) {
            String hostIp = ((AbsDownloadHttpConnection) iDownloadHttpConnection).getHostIp();
            if (!TextUtils.isEmpty(hostIp)) {
                ((DownloadTTNetException) baseException).setRemoteIp(hostIp);
            }
            ((DownloadTTNetException) baseException).parseRemoteIp();
        }
    }

    public static <K, V> void mapConvertToList(Map<K, V> map, List<V> list) {
        if (map != null && list != null) {
            for (Map.Entry<K, V> entry : map.entrySet()) {
                if (entry.getKey() != null) {
                    list.add(entry.getValue());
                }
            }
        }
    }

    public static void removeHeaderKey(List<HttpHeader> list, String str) {
        if (list != null && str != null) {
            Iterator<HttpHeader> it = list.iterator();
            while (it.hasNext()) {
                HttpHeader next = it.next();
                if (next != null && !TextUtils.isEmpty(next.getName()) && next.getName().contains(str)) {
                    it.remove();
                    return;
                }
            }
        }
    }

    public static <K> void sparseArrayPutAll(SparseArray<K> sparseArray, Map<Integer, K> map) {
        if (map != null && sparseArray != null) {
            for (Map.Entry<Integer, K> entry : map.entrySet()) {
                if (entry.getKey() != null) {
                    sparseArray.put(entry.getKey().intValue(), entry.getValue());
                }
            }
        }
    }

    public static void deleteDir(String str, String str2) {
        if (!TextUtils.isEmpty(str) && !str.contains(str2)) {
            File file = new File(str);
            if (file.exists() && file.isDirectory()) {
                File[] fileArrListFiles = file.listFiles();
                if (fileArrListFiles != null && fileArrListFiles.length != 0) {
                    for (File file2 : fileArrListFiles) {
                        if (file2.isFile()) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file2);
                        } else if (file2.isDirectory()) {
                            deleteDir(file2.getAbsolutePath(), str2);
                            return;
                        }
                    }
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
            }
        }
    }

    public static boolean moveFile(DownloadFile downloadFile, DownloadFile downloadFile2) throws BaseException {
        boolean zRenameTo;
        if (Logger.debug()) {
            Logger.globalDebug(TAG, "moveFile", O.C("DownloadFile Src:", downloadFile.getPath(), " Dest:", downloadFile2.getPath()));
        }
        if ((DownloadFileUtils.isScopedStorage() && !DownloadFileUtils.isFilePathInExternalPublicDir(downloadFile.getAbsolutePath()) && DownloadFileUtils.isFilePathInExternalPublicDir(downloadFile2.getAbsolutePath())) || !(zRenameTo = downloadFile.renameTo(downloadFile2))) {
            zRenameTo = copyFile(downloadFile, downloadFile2, true);
            try {
                if (Logger.debug()) {
                    Logger.globalDebug(TAG, "moveFile", O.C("Copy DownloadFile Src:", downloadFile.getPath(), " Dest:", downloadFile2.getPath()));
                }
                downloadFile.delete();
                return zRenameTo;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.soc26.dow.ut.dow38", "moveFile", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            }
        }
        return zRenameTo;
    }

    public static void parseException(Throwable th, String str) throws BaseException {
        String str2;
        if (!TextUtils.isEmpty(str)) {
            str2 = str;
        } else {
            str2 = "";
        }
        if (!(th instanceof BaseException)) {
            if (!(th instanceof SSLHandshakeException)) {
                if (!isTimeOutException(th)) {
                    if (!isResponseCode412Error(th)) {
                        if (!isResponseCode416Error(th)) {
                            if (!isForbiddenException(th)) {
                                if (!isNetNotAvailableException(th)) {
                                    if (!isConnectionException(th)) {
                                        if (th instanceof IOException) {
                                            parseTTNetException(th, str);
                                            parseIOException((IOException) th, str);
                                            return;
                                        }
                                        throw new BaseException(1000, DownloadUtils.getErrorMsgWithTagPrefix(th, str2));
                                    }
                                    throw new BaseException(1041, DownloadUtils.getErrorMsgWithTagPrefix(th, str2));
                                }
                                throw new BaseException(1049, DownloadUtils.getErrorMsgWithTagPrefix(th, str2));
                            }
                            throw new BaseException(1047, DownloadUtils.getErrorMsgWithTagPrefix(th, str2));
                        }
                        throw new DownloadHttpException(1004, 416, DownloadUtils.getErrorMsgWithTagPrefix(th, str2));
                    }
                    throw new DownloadHttpException(1004, 412, DownloadUtils.getErrorMsgWithTagPrefix(th, str2));
                }
                throw new BaseException(1048, DownloadUtils.getErrorMsgWithTagPrefix(th, str2));
            }
            throw new BaseException(1011, DownloadUtils.getErrorMsgWithTagPrefix(th, str2));
        }
        BaseException baseException = (BaseException) th;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str2);
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
        sb.append(baseException.getErrorMessage());
        baseException.setErrorMsg(StringBuilderCache.release(sb));
        throw baseException;
    }

    public static void parseIOException(IOException iOException, String str) throws BaseException {
        if (str == null) {
            str = "";
        }
        String errorMsgWithTagPrefix = DownloadUtils.getErrorMsgWithTagPrefix(iOException, str);
        if (!(iOException instanceof ConnectException)) {
            if (!(iOException instanceof UnknownHostException)) {
                if (!(iOException instanceof NoRouteToHostException)) {
                    if (!(iOException instanceof UnknownServiceException)) {
                        if (!(iOException instanceof PortUnreachableException)) {
                            if (!(iOException instanceof SocketTimeoutException)) {
                                if (!(iOException instanceof SocketException)) {
                                    if (!(iOException instanceof HttpRetryException)) {
                                        if (!(iOException instanceof ProtocolException)) {
                                            if (!(iOException instanceof MalformedURLException)) {
                                                if (!(iOException instanceof FileNotFoundException)) {
                                                    if (!(iOException instanceof InterruptedIOException)) {
                                                        if (!(iOException instanceof UnsupportedEncodingException)) {
                                                            if (!(iOException instanceof EOFException)) {
                                                                if (!(iOException instanceof StreamResetException)) {
                                                                    if (!(iOException instanceof SSLException)) {
                                                                        if (DownloadUtils.isInsufficientSpaceError(iOException)) {
                                                                            throw new BaseException(1006, errorMsgWithTagPrefix);
                                                                        }
                                                                        throw new BaseException(1023, errorMsgWithTagPrefix);
                                                                    }
                                                                    throw new BaseException(1011, errorMsgWithTagPrefix);
                                                                }
                                                                throw new BaseException(1067, errorMsgWithTagPrefix);
                                                            }
                                                            throw new BaseException(1066, errorMsgWithTagPrefix);
                                                        }
                                                        throw new BaseException(1065, errorMsgWithTagPrefix);
                                                    }
                                                    throw new BaseException(1064, errorMsgWithTagPrefix);
                                                }
                                                throw new BaseException(1063, errorMsgWithTagPrefix);
                                            }
                                            throw new BaseException(1062, errorMsgWithTagPrefix);
                                        }
                                        throw new BaseException(1061, errorMsgWithTagPrefix);
                                    }
                                    throw new BaseException(1060, errorMsgWithTagPrefix);
                                }
                                throw new BaseException(1059, errorMsgWithTagPrefix);
                            }
                            throw new BaseException(1048, errorMsgWithTagPrefix);
                        }
                        throw new BaseException(1058, errorMsgWithTagPrefix);
                    }
                    throw new BaseException(1057, errorMsgWithTagPrefix);
                }
                throw new BaseException(1056, errorMsgWithTagPrefix);
            }
            throw new BaseException(1055, errorMsgWithTagPrefix);
        }
        throw new BaseException(1041, errorMsgWithTagPrefix);
    }

    public static boolean copyFile(File file, File file2, boolean z) {
        return copyFile(new DownloadFile(file), new DownloadFile(file2), z);
    }

    public static void handleTempSaveCallback(int i, boolean z, BaseException baseException) {
        synchronized (saveTempFileStatusMap) {
            List<ITempFileSaveCompleteCallback> list = saveTempFileListeners.get(i);
            if (list != null) {
                for (ITempFileSaveCompleteCallback iTempFileSaveCompleteCallback : list) {
                    if (iTempFileSaveCompleteCallback != null) {
                        if (z) {
                            iTempFileSaveCompleteCallback.onSuccess();
                        } else {
                            iTempFileSaveCompleteCallback.onFailed(baseException);
                        }
                    }
                }
            }
            if (Logger.debug()) {
                Logger.taskDebug(TAG, i, "handleTempSaveCallback", "Run");
            }
            saveTempFileStatusMap.remove(i);
        }
    }

    public static void addTTNetParam(DownloadSetting downloadSetting, List<HttpHeader> list, DownloadInfo downloadInfo) {
        long throttleNetSpeed = downloadInfo.getThrottleNetSpeed();
        if (throttleNetSpeed > 0) {
            list.add(new HttpHeader("extra_throttle_net_speed", String.valueOf(throttleNetSpeed)));
        }
        long ttnetProtectTimeout = downloadInfo.getTtnetProtectTimeout();
        if (ttnetProtectTimeout > 300) {
            list.add(new HttpHeader("extra_ttnet_protect_timeout", String.valueOf(ttnetProtectTimeout)));
        }
        if (downloadInfo.isAddTTNetCommonParam()) {
            list.add(new HttpHeader("extra_ttnet_common_param", "true"));
        }
        if (downloadSetting.optInt("enable_download_network_tag", 0) > 0) {
            list.add(new HttpHeader(DownloadInnerConstants.TTNET_BIZ_ID_HEADER_NAME, "dl"));
            list.add(new HttpHeader(DownloadInnerConstants.TTNET_BIZ_VERSION_HEADER_NAME, "1.3.8.103"));
        }
        int iOptInt = downloadSetting.optInt("ttnet_proto_type", 0);
        if (iOptInt > 0) {
            list.add(new HttpHeader("x-ttnet-http-proto-type", String.valueOf(iOptInt)));
        }
        if (downloadSetting.optInt("fix_vulnerability_csrf", 1) > 0) {
            list.add(new HttpHeader("x-security-argus", getSecurityValue()));
        }
    }

    public static boolean copyFile(DownloadFile downloadFile, DownloadFile downloadFile2, boolean z) throws BaseException {
        File parentFile;
        if (downloadFile != null && downloadFile2 != null) {
            try {
                if (downloadFile.exists() && !downloadFile.isDirectory() && !downloadFile.getAbsolutePath().equals(downloadFile2.getAbsolutePath())) {
                    if (downloadFile2.isTypeFile() && (parentFile = downloadFile2.getParentFile()) != null && !parentFile.mkdirs() && !parentFile.isDirectory()) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("Destination '");
                        sb.append(parentFile);
                        sb.append("' directory cannot be created");
                        throw new BaseException(1053, StringBuilderCache.release(sb));
                    }
                    if (Logger.debug()) {
                        String str = TAG;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("SrcFile:");
                        sb2.append(downloadFile.getPath());
                        sb2.append(" DestFile:");
                        sb2.append(downloadFile2.getPath());
                        Logger.globalDebug(str, "copyFile", StringBuilderCache.release(sb2));
                    }
                    if (downloadFile2.exists() && !downloadFile2.canWrite()) {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("Destination '");
                        sb3.append(downloadFile2.getAbsolutePath());
                        sb3.append("' exists but is read-only");
                        throw new IOException(StringBuilderCache.release(sb3));
                    }
                    doCopyFile(downloadFile, downloadFile2, z);
                    return true;
                }
            } catch (BaseException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.soc26.dow.ut.dow38", "copfi", "com/ss/android/socialbase/downloader/exception/BaseException", ProfileManager.VERSION);
                throw e;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.soc26.dow.ut.dow38", "copfi", "java/lang/Throwable", ProfileManager.VERSION);
                parseException(th, "CopyFile");
                return false;
            }
        }
        return false;
    }

    public static void copyFileFromExistFileWithSameName(DownloadInfo downloadInfo, String str, String str2) {
        if (downloadInfo != null && !TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str) && !str2.equals(downloadInfo.getName())) {
            DownloadFile downloadFile = new DownloadFile(downloadInfo.getSavePath(), str2);
            DownloadFile downloadFile2 = new DownloadFile(downloadInfo.getSavePath(), downloadInfo.getName());
            if (Logger.debugScene(downloadInfo)) {
                String str3 = TAG;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("ExistFile:");
                sb.append(downloadFile.getPath());
                sb.append(" targetFile:");
                sb.append(downloadFile2.getPath());
                Logger.taskDebug(str3, downloadInfo, "copyFileFromExistFileWithSameName", StringBuilderCache.release(sb));
            }
            if (downloadFile2.exists() && !downloadFile2.canWrite()) {
                throw new BaseException(1001, "targetPath file exists but read-only");
            }
            if (!(!copyFile(downloadFile, downloadFile2, true))) {
            } else {
                throw new BaseException(1001, String.format("Can't copy the exist file(%s/%s) to the target file(%s/%s)", downloadInfo.getSavePath(), str2, downloadInfo.getSavePath(), downloadInfo.getName()));
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [java.io.Closeable[]] */
    /* JADX WARN: Type inference failed for: r9v1, types: [java.io.FileInputStream, java.io.InputStream] */
    public static void copyFileToExternal(Context context, String str, Uri uri) throws Throwable {
        OutputStream outputStream;
        ContentResolver contentResolver = context.getContentResolver();
        OutputStream outputStreamOpenOutputStream = null;
        try {
            ?? fileInputStream = new FileInputStream(new File(str));
            if (uri != null) {
                try {
                    outputStreamOpenOutputStream = contentResolver.openOutputStream(uri);
                    if (outputStreamOpenOutputStream != null) {
                        byte[] bArr = new byte[DownloadComponentManager.getWriteBufferSize()];
                        while (true) {
                            int i = fileInputStream.read(bArr);
                            if (i == -1) {
                                break;
                            } else {
                                outputStreamOpenOutputStream.write(bArr, 0, i);
                            }
                        }
                    }
                } catch (IOException e) {
                    e = e;
                    outputStream = outputStreamOpenOutputStream;
                    outputStreamOpenOutputStream = fileInputStream;
                    try {
                        CatcherTrace.reportThrowable(e, "c.s.a.soc26.dow.ut.dow38", "copyFileToExternal", "java/io/IOException", ProfileManager.VERSION);
                        String str2 = TAG;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("Error:");
                        sb.append(e);
                        Logger.globalError(str2, "copyFileToExternal", StringBuilderCache.release(sb));
                        DownloadUtils.safeClose(outputStreamOpenOutputStream);
                        DownloadUtils.safeClose(outputStream);
                        return;
                    } catch (Throwable th) {
                        th = th;
                        DownloadUtils.safeClose(outputStreamOpenOutputStream);
                        DownloadUtils.safeClose(outputStream);
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    outputStream = outputStreamOpenOutputStream;
                    outputStreamOpenOutputStream = fileInputStream;
                    DownloadUtils.safeClose(outputStreamOpenOutputStream);
                    DownloadUtils.safeClose(outputStream);
                    throw th;
                }
            }
            DownloadUtils.safeClose((Closeable[]) new Closeable[]{fileInputStream});
            DownloadUtils.safeClose(outputStreamOpenOutputStream);
        } catch (IOException e2) {
            e = e2;
            outputStream = null;
        } catch (Throwable th3) {
            th = th3;
            outputStream = null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x00cb, code lost:
    
        r16.close();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void doCopyFile(com.ss.android.socialbase.downloader.file.DownloadFile r20, com.ss.android.socialbase.downloader.file.DownloadFile r21, boolean r22) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 404
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.socialbase.downloader.utils.DownloadHelper.doCopyFile(com.ss.android.socialbase.downloader.file.DownloadFile, com.ss.android.socialbase.downloader.file.DownloadFile, boolean):void");
    }

    public static void saveFileAsTargetName(DownloadInfo downloadInfo, IDownloadMonitorDepend iDownloadMonitorDepend, ITempFileSaveCompleteCallback iTempFileSaveCompleteCallback) {
        boolean z;
        if (Logger.debugScene(downloadInfo)) {
            String str = TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("TargetName: ");
            sb.append(downloadInfo.getTargetFilePath());
            Logger.taskDebug(str, downloadInfo, "saveFileAsTargetName", StringBuilderCache.release(sb));
        }
        try {
            synchronized (saveTempFileStatusMap) {
                Boolean bool = saveTempFileStatusMap.get(downloadInfo.getId());
                Boolean bool2 = Boolean.TRUE;
                if (bool == bool2) {
                    if (Logger.debugScene(downloadInfo)) {
                        Logger.taskDebug(TAG, downloadInfo, "saveFileAsTargetName", "Has another same task is saving temp file");
                    }
                    if (iTempFileSaveCompleteCallback != null) {
                        List<ITempFileSaveCompleteCallback> arrayList = saveTempFileListeners.get(downloadInfo.getId());
                        if (arrayList == null) {
                            arrayList = new ArrayList<>();
                            saveTempFileListeners.put(downloadInfo.getId(), arrayList);
                        }
                        arrayList.add(iTempFileSaveCompleteCallback);
                        iTempFileSaveCompleteCallback.onSameTaskSave();
                    }
                    return;
                }
                if (Logger.debugScene(downloadInfo)) {
                    String str2 = TAG;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("SaveTempFileStatusMap put id:");
                    sb2.append(downloadInfo.getId());
                    Logger.taskDebug(str2, downloadInfo, "saveFileAsTargetName", StringBuilderCache.release(sb2));
                }
                saveTempFileStatusMap.put(downloadInfo.getId(), bool2);
                DownloadFile downloadFile = new DownloadFile(downloadInfo.getTempPath(), downloadInfo.getTempName());
                DownloadFile downloadFile2 = new DownloadFile(downloadInfo.getSavePath(), downloadInfo.getName());
                if (!downloadInfo.isForce() && DownloadFileUtils.existsAndNotEmpty(downloadFile2) && DownloadUtils.checkFileLength(downloadInfo, downloadFile2)) {
                    if (Logger.debugScene(downloadInfo)) {
                        Logger.taskDebug(TAG, downloadInfo, "saveFileAsTargetName", "TargetFile exist");
                    }
                    long jUptimeMillis = SystemClock.uptimeMillis();
                    int iCheckMd5Status = DownloadUtils.checkMd5Status(downloadFile2, downloadInfo.getMd5());
                    downloadInfo.setMd5Time(SystemClock.uptimeMillis() - jUptimeMillis);
                    if (DownloadUtils.isMd5Valid(iCheckMd5Status)) {
                        if (Logger.debugScene(downloadInfo)) {
                            Logger.taskDebug(TAG, downloadInfo, "saveFileAsTargetName", "TempFile not exist , targetFile exists and md5 check valid");
                        }
                        downloadInfo.setTTMd5CheckStatus(iCheckMd5Status);
                        if (iTempFileSaveCompleteCallback != null) {
                            iTempFileSaveCompleteCallback.onSuccess();
                        }
                        handleTempSaveCallback(downloadInfo.getId(), true, null);
                        return;
                    }
                    if (!downloadFile.exists()) {
                        BaseException baseException = new BaseException(1005, String.format("Can't save the temp downloaded file(%s/%s) to the target file(%s/%s) because tempFile is not exist and target file is exist but md5 verify invalid :%s", downloadInfo.getTempPath(), downloadInfo.getTempName(), downloadInfo.getSavePath(), downloadInfo.getName(), DownloadUtils.getMd5StatusMsg(iCheckMd5Status)));
                        if (iTempFileSaveCompleteCallback != null) {
                            iTempFileSaveCompleteCallback.onFailed(baseException);
                        }
                        handleTempSaveCallback(downloadInfo.getId(), false, baseException);
                        z = false;
                    } else {
                        z = true;
                    }
                    if (!downloadFile2.delete()) {
                        if (!z) {
                            if (iDownloadMonitorDepend != null) {
                                DownloadMonitorHelper.monitorSendWithTaskMonitor(iDownloadMonitorDepend, downloadInfo, new BaseException(1038, "tempFile is not exist and target file is exist but md5 verify invalid, delete target file failed"), downloadInfo.getStatus());
                                return;
                            }
                            return;
                        }
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("delete targetPath file existed with md5 check invalid status:");
                        sb3.append(DownloadUtils.getMd5StatusMsg(iCheckMd5Status));
                        BaseException baseException2 = new BaseException(1037, StringBuilderCache.release(sb3));
                        if (iTempFileSaveCompleteCallback != null) {
                            iTempFileSaveCompleteCallback.onFailed(baseException2);
                        }
                        handleTempSaveCallback(downloadInfo.getId(), false, baseException2);
                        return;
                    }
                    if (!z) {
                        return;
                    }
                } else if (!downloadFile.exists()) {
                    BaseException baseException3 = new BaseException(1005, String.format("Can't save the temp downloaded file(%s/%s) to the target file(%s/%s) because tempFile is not exist", downloadInfo.getTempPath(), downloadInfo.getTempName(), downloadInfo.getSavePath(), downloadInfo.getName()));
                    if (iTempFileSaveCompleteCallback != null) {
                        iTempFileSaveCompleteCallback.onFailed(baseException3);
                    }
                    handleTempSaveCallback(downloadInfo.getId(), false, baseException3);
                    return;
                }
                try {
                    int iOptInt = DownloadSetting.obtain(downloadInfo.getId()).optInt("download_finish_check_ttmd5", 2);
                    if (iOptInt > 0) {
                        long jUptimeMillis2 = SystemClock.uptimeMillis();
                        int iCheckMd5Status2 = DownloadUtils.checkMd5Status(downloadFile, downloadInfo.getMd5());
                        downloadInfo.setMd5Time(SystemClock.uptimeMillis() - jUptimeMillis2);
                        downloadInfo.setTTMd5CheckStatus(iCheckMd5Status2);
                        if (iOptInt >= 2 && !DownloadUtils.isMd5Valid(iCheckMd5Status2)) {
                            BaseException baseException4 = new BaseException(1034, DownloadUtils.getMd5StatusMsg(iCheckMd5Status2));
                            if (iTempFileSaveCompleteCallback != null) {
                                iTempFileSaveCompleteCallback.onFailed(baseException4);
                            }
                            handleTempSaveCallback(downloadInfo.getId(), false, baseException4);
                            DownloadUtils.deleteAllDownloadFiles(downloadInfo, DownloadDirUtils.isSavePathSecurity(downloadInfo.getSavePath()));
                            return;
                        }
                    }
                    e = null;
                } catch (BaseException e) {
                    e = e;
                    CatcherTrace.reportThrowable(e, "c.s.a.soc26.dow.ut.dow38", "saveFileAsTargetName", "com/ss/android/socialbase/downloader/exception/BaseException", ProfileManager.VERSION);
                }
                if (!moveFile(downloadFile, downloadFile2)) {
                    if (0 == 0) {
                        e = new BaseException(1038, String.format("Can't save the temp downloaded file(%s/%s) to the target file(%s/%s)", downloadInfo.getTempPath(), downloadInfo.getTempName(), downloadInfo.getSavePath(), downloadInfo.getName()));
                    }
                    if (iTempFileSaveCompleteCallback != null) {
                        iTempFileSaveCompleteCallback.onFailed(e);
                    }
                    handleTempSaveCallback(downloadInfo.getId(), false, e);
                    return;
                }
                if (iTempFileSaveCompleteCallback != null) {
                    iTempFileSaveCompleteCallback.onSuccess();
                }
                handleTempSaveCallback(downloadInfo.getId(), true, null);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.soc26.dow.ut.dow38", "saveFileAsTargetName", "java/lang/Throwable", ProfileManager.VERSION);
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(DownloadUtils.getErrorMsgWithTagPrefix(th, "saveFileAsTargetName"));
            sb4.append(" ");
            sb4.append(Log.getStackTraceString(th));
            BaseException baseException5 = new BaseException(1038, StringBuilderCache.release(sb4));
            if (Logger.debugScene(downloadInfo)) {
                String str3 = TAG;
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("Error: ");
                sb5.append(baseException5);
                Logger.taskDebug(str3, downloadInfo, "saveFileAsTargetName", StringBuilderCache.release(sb5));
            }
            if (iTempFileSaveCompleteCallback != null) {
                iTempFileSaveCompleteCallback.onFailed(baseException5);
            }
            handleTempSaveCallback(downloadInfo.getId(), false, baseException5);
        }
    }

    public static List<HttpHeader> addRangeHeader(List<HttpHeader> list, String str, long j, long j2) {
        String str2;
        ArrayList arrayList = new ArrayList();
        if (list != null && list.size() > 0) {
            for (HttpHeader httpHeader : list) {
                if (httpHeader != null && (!"Accept-Encoding".equalsIgnoreCase(httpHeader.getName()) || !"gzip".equalsIgnoreCase(httpHeader.getValue()))) {
                    arrayList.add(httpHeader);
                }
            }
        }
        if (!TextUtils.isEmpty(str)) {
            arrayList.add(new HttpHeader("If-Match", str));
        }
        arrayList.add(new HttpHeader("Accept-Encoding", "identity"));
        if (j2 <= 0) {
            str2 = String.format(Locale.US, "bytes=%d-", Long.valueOf(j));
        } else {
            str2 = String.format(Locale.US, "bytes=%d-%d", Long.valueOf(j), Long.valueOf(j2));
        }
        arrayList.add(new HttpHeader("Range", str2));
        if (Logger.debug()) {
            String str3 = TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("CurrentOffset:");
            sb.append(j);
            sb.append(" EndOffset:");
            sb.append(j2);
            sb.append(", range = ");
            sb.append(str2);
            Logger.globalDebug(str3, "addRangeHeader", StringBuilderCache.release(sb));
        }
        return arrayList;
    }

    public static boolean hitSkipDbInitScene(Set<String> set, Set<String> set2, Set<String> set3, String str, String str2) {
        if (set != null && !TextUtils.isEmpty(str2) && set.contains(str2)) {
            return true;
        }
        if (set2 != null && !set2.contains(str)) {
            if (set3 == null || !set3.contains(str2)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static RandomAccessOutputStream createOutputStream(DownloadInfo downloadInfo, String str, String str2, int i, boolean z) throws InterruptedException, IOException, BaseException {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            File file = new File(str, str2);
            if (file.exists() && file.isDirectory()) {
                throw new BaseException(1035, new IOException(String.format("path is :%s, path is directory:%B:", str, Boolean.valueOf(file.isDirectory()))));
            }
            if (!file.exists()) {
                try {
                    File file2 = new File(str);
                    if (!file2.exists() || !file2.isDirectory()) {
                        if (!file2.exists()) {
                            if (!file2.mkdirs() && !file2.exists()) {
                                if (DownloadSetting.obtain(downloadInfo).optInt("opt_mkdir_failed", 0) == 1) {
                                    int i2 = 0;
                                    do {
                                        int i3 = i2 + 1;
                                        if (i2 < 3) {
                                            try {
                                                Thread.sleep(10L);
                                                i2 = i3;
                                            } catch (InterruptedException e) {
                                                CatcherTrace.reportThrowable(e, "c.s.a.soc26.dow.ut.dow38", "createOutputStream", "java/lang/InterruptedException", ProfileManager.VERSION);
                                            }
                                        }
                                        if (DownloadUtils.getAvailableSpaceBytes(downloadInfo.getSavePath()) < 16384) {
                                            StringBuilder sb = StringBuilderCache.get();
                                            sb.append("download savePath directory can not created:");
                                            sb.append(str);
                                            throw new BaseException(1006, StringBuilderCache.release(sb));
                                        }
                                        StringBuilder sb2 = StringBuilderCache.get();
                                        sb2.append("download savePath directory can not created:");
                                        sb2.append(str);
                                        throw new BaseException(1030, StringBuilderCache.release(sb2));
                                    } while (!file2.mkdirs());
                                }
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("download savePath directory can not created:");
                                sb3.append(str);
                                throw new BaseException(1030, StringBuilderCache.release(sb3));
                            }
                        } else {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file2);
                            if (!file2.mkdirs() && !file2.exists()) {
                                StringBuilder sb4 = StringBuilderCache.get();
                                sb4.append("download savePath is not directory:path=");
                                sb4.append(str);
                                throw new BaseException(1031, StringBuilderCache.release(sb4));
                            }
                            StringBuilder sb5 = StringBuilderCache.get();
                            sb5.append("download savePath is not directory:");
                            sb5.append(str);
                            throw new BaseException(1031, StringBuilderCache.release(sb5));
                        }
                    }
                    file.createNewFile();
                } catch (IOException e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.soc26.dow.ut.dow38", "createOutputStream", "java/io/IOException", ProfileManager.VERSION);
                    throw new BaseException(1036, e2);
                }
            }
            return new RandomAccessOutputStream(file, i, z);
        }
        throw new BaseException(1021, new IOException("path must be not empty"));
    }
}
