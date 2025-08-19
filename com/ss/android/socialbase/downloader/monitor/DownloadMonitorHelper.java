package com.ss.android.socialbase.downloader.monitor;

import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.socialbase.downloader.constants.AsyncHandleStatus;
import com.ss.android.socialbase.downloader.constants.ByteInvalidRetryStatus;
import com.ss.android.socialbase.downloader.constants.DownloadStatus;
import com.ss.android.socialbase.downloader.depend.AbsDownloadMonitorDepend;
import com.ss.android.socialbase.downloader.depend.IDownloadCdnListener;
import com.ss.android.socialbase.downloader.depend.IDownloadDepend;
import com.ss.android.socialbase.downloader.depend.IDownloadMonitorDepend;
import com.ss.android.socialbase.downloader.downloader.DownloadComponentManager;
import com.ss.android.socialbase.downloader.downloader.IMonitorConfig;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.exception.DownloadTTNetException;
import com.ss.android.socialbase.downloader.model.DownloadCdnStats;
import com.ss.android.socialbase.downloader.model.DownloadDBInitInfo;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.socialbase.downloader.model.DownloadTask;
import com.ss.android.socialbase.downloader.model.DownloadThreadInfo;
import com.ss.android.socialbase.downloader.model.DownloadTimingInfo;
import com.ss.android.socialbase.downloader.network.AbsDownloadHttpConnection;
import com.ss.android.socialbase.downloader.network.IDownloadHttpConnection;
import com.ss.android.socialbase.downloader.segment.Segment;
import com.ss.android.socialbase.downloader.service.DownloadServiceManager;
import com.ss.android.socialbase.downloader.service.IDownloadComponentManagerService;
import com.ss.android.socialbase.downloader.setting.DownloadSetting;
import com.ss.android.socialbase.downloader.utils.DownloadHelper;
import com.ss.android.socialbase.downloader.utils.DownloadUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public class DownloadMonitorHelper {

    public static class DownloadMonitorInfo {
        public boolean addListenerToSameTask;
        public long allConnectTime;
        public AsyncHandleStatus asyncHandleStatus;
        public long backCurBytes;
        public boolean backUpUrlUsed;
        public List<String> backUpUrls;
        public ByteInvalidRetryStatus byteInvalidRetryStatus;
        public String callStack;
        public String contentEncoding;
        public int curBackUpUrlIndex;
        public long curBytes;
        public int curNetworkRetryCount;
        public long curRetryTime;
        public long curRetryTimeInTotal;
        public double downloadSpeed;
        public DownloadThreadInfo downloadThreadInfo;
        public long downloadTime;
        public DownloadTimingInfo downloadTimingInfo;
        public int enqueueType;
        public String eventPage;
        public BaseException exception;
        public String extra;
        public boolean fastDownload;
        public long firstSpeedTime;
        public List<String> forbiddenBackupUrls;
        public boolean force;
        public String httpRequestHeader;
        public String httpResponseHeader;
        public boolean httpsToHttpRetryUsed;
        public int id;
        public boolean isCacheExistsInDownloading;
        public String md5;
        public long md5Time;
        public String mimeType;
        public int monitorStatus;
        public String name;
        public boolean needDefaultHttpServiceBackUp;
        public boolean needHttpsToHttpRetry;
        public boolean needIndependentProcess;
        public String networkQuality;
        public boolean onlyWifi;
        public JSONObject pcdnStats;
        public long realBackDownloadTime;
        public long realDownloadTime;
        public String requestLog;
        public int retryCount;
        public String savePath;
        public int sleepTime;
        public long throttleNetSpeed;
        public long totalBytes;
        public String url;

        public DownloadMonitorInfo() {
            this.byteInvalidRetryStatus = ByteInvalidRetryStatus.BYTE_INVALID_RETRY_STATUS_NONE;
            this.asyncHandleStatus = AsyncHandleStatus.ASYNC_HANDLE_NONE;
        }
    }

    public static void monitorDownloadDiskCache(JSONObject jSONObject) {
        IDownloadMonitorListener downloadMonitorListener = DownloadComponentManager.getDownloadMonitorListener();
        if (downloadMonitorListener == null) {
            return;
        }
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("disk_data", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
            downloadMonitorListener.monitorEvent("download_disk_cache", jSONObject2, null, null);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.soc26.dow.mon.DownloadMonitorHelper", "monitorDownloadDiskCache", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    public static void monitorLru(boolean z) {
        int i;
        IDownloadMonitorListener downloadMonitorListener = DownloadComponentManager.getDownloadMonitorListener();
        if (downloadMonitorListener == null) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("info_type", "lru_cache");
            if (z) {
                i = 1;
            } else {
                i = 0;
            }
            jSONObject.put("enable_lru", i);
            downloadMonitorListener.monitorEvent("download_other_info", jSONObject, null, null);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.soc26.dow.mon.DownloadMonitorHelper", "monitorLru", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    public static void monitorDownloadDB(DownloadDBInitInfo downloadDBInitInfo) {
        IDownloadMonitorListener downloadMonitorListener = DownloadComponentManager.getDownloadMonitorListener();
        if (downloadMonitorListener == null) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("db_init_duration", downloadDBInitInfo.initDuration);
            jSONObject.put("db_init_disk_cache_count", downloadDBInitInfo.diskCacheCount);
            jSONObject.put("db_init_memory_cache_count", downloadDBInitInfo.memoryCacheCount);
            jSONObject.put("db_init_disk_cache_size", downloadDBInitInfo.diskCacheSize);
            jSONObject.put("db_init_cpu_duration", (downloadDBInitInfo.initCpuDuration / 1000) / 1000);
            downloadMonitorListener.monitorEvent("download_db", jSONObject, null, null);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.soc26.dow.mon.DownloadMonitorHelper", "monitorDownloadDB", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    public static void monitorDownloadOtherError(Throwable th) {
        IDownloadMonitorListener downloadMonitorListener = DownloadComponentManager.getDownloadMonitorListener();
        if (downloadMonitorListener == null) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("error_code", 1091);
            jSONObject.put("error_msg", th.toString());
            jSONObject.put("download_status", -1);
            jSONObject.put("error_stack", Log.getStackTraceString(th));
            downloadMonitorListener.monitorEvent("download_failed", jSONObject, null, null);
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.soc26.dow.mon.DownloadMonitorHelper", "monitorDownloadOtherError", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th2);
        }
    }

    public static JSONObject parseMonitorJson(DownloadMonitorInfo downloadMonitorInfo) throws JSONException {
        JSONObject jSONObject;
        String deviceId;
        String devicePostfix;
        String appId;
        int updateVersion;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int size;
        String string;
        int i8;
        String string2;
        int i9;
        String lastPathSegment;
        String host;
        String path;
        JSONObject jSONObject2 = null;
        try {
            jSONObject = new JSONObject();
        } catch (JSONException e) {
            e = e;
        }
        try {
            IMonitorConfig monitorConfig = DownloadComponentManager.getMonitorConfig();
            int errorCode = 0;
            String errorMessage = "";
            if (monitorConfig == null) {
                updateVersion = 0;
                deviceId = "";
                devicePostfix = "";
                appId = "";
            } else {
                deviceId = monitorConfig.getDeviceId();
                devicePostfix = DownloadUtils.parseDevicePostfix(deviceId);
                appId = monitorConfig.getAppId();
                updateVersion = monitorConfig.getUpdateVersion();
            }
            jSONObject.put("event_page", downloadMonitorInfo.eventPage);
            jSONObject.put(Constants.APP_ID, appId);
            jSONObject.put("device_id", deviceId);
            jSONObject.put("device_id_postfix", devicePostfix);
            jSONObject.put("update_version", updateVersion);
            jSONObject.put("download_status", downloadMonitorInfo.monitorStatus);
            jSONObject.put("setting_tag", DownloadSetting.obtain(downloadMonitorInfo.id).optString("setting_tag"));
            jSONObject.put("download_id", downloadMonitorInfo.id);
            jSONObject.put("name", downloadMonitorInfo.name);
            jSONObject.put("url", downloadMonitorInfo.url);
            jSONObject.put("save_path", downloadMonitorInfo.savePath);
            jSONObject.put("download_time", downloadMonitorInfo.downloadTime);
            jSONObject.put("cur_bytes", downloadMonitorInfo.curBytes);
            jSONObject.put("background_download_bytes", downloadMonitorInfo.backCurBytes);
            jSONObject.put("total_bytes", downloadMonitorInfo.totalBytes);
            jSONObject.put("network_quality", downloadMonitorInfo.networkQuality);
            int i10 = 1;
            if (downloadMonitorInfo.onlyWifi) {
                i = 1;
            } else {
                i = 0;
            }
            jSONObject.put("only_wifi", i);
            if (downloadMonitorInfo.needHttpsToHttpRetry) {
                i2 = 1;
            } else {
                i2 = 0;
            }
            jSONObject.put("need_https_degrade", i2);
            if (downloadMonitorInfo.httpsToHttpRetryUsed) {
                i3 = 1;
            } else {
                i3 = 0;
            }
            jSONObject.put("https_degrade_retry_used", i3);
            String str = downloadMonitorInfo.md5;
            if (str == null) {
                str = "";
            }
            jSONObject.put("md5", str);
            if (downloadMonitorInfo.force) {
                i4 = 1;
            } else {
                i4 = 0;
            }
            jSONObject.put("is_force", i4);
            jSONObject.put("retry_count", downloadMonitorInfo.retryCount);
            if (downloadMonitorInfo.needDefaultHttpServiceBackUp) {
                i5 = 1;
            } else {
                i5 = 0;
            }
            jSONObject.put("default_http_service_backup", i5);
            jSONObject.put("download_byte_error_retry_status", downloadMonitorInfo.byteInvalidRetryStatus.ordinal());
            jSONObject.put("forbidden_handler_status", downloadMonitorInfo.asyncHandleStatus.ordinal());
            if (downloadMonitorInfo.needIndependentProcess) {
                i6 = 1;
            } else {
                i6 = 0;
            }
            jSONObject.put("need_independent_process", i6);
            String str2 = downloadMonitorInfo.extra;
            if (str2 == null) {
                str2 = "";
            }
            jSONObject.put(MiPushMessage.KEY_EXTRA, str2);
            if (downloadMonitorInfo.addListenerToSameTask) {
                i7 = 1;
            } else {
                i7 = 0;
            }
            jSONObject.put("add_listener_to_same_task", i7);
            List<String> list = downloadMonitorInfo.backUpUrls;
            if (list != null) {
                size = list.size();
            } else {
                size = 0;
            }
            jSONObject.put("backup_url_count", size);
            List<String> list2 = downloadMonitorInfo.backUpUrls;
            if (list2 == null) {
                string = "";
            } else {
                string = list2.toString();
            }
            jSONObject.put("backup_url", string);
            if (downloadMonitorInfo.backUpUrls != null) {
                i8 = downloadMonitorInfo.curBackUpUrlIndex;
            } else {
                i8 = -1;
            }
            jSONObject.put("cur_backup_url_index", i8);
            List<String> list3 = downloadMonitorInfo.forbiddenBackupUrls;
            if (list3 == null) {
                string2 = "";
            } else {
                string2 = list3.toString();
            }
            jSONObject.put("forbidden_urls", string2);
            jSONObject.put("network_retry_count", downloadMonitorInfo.curNetworkRetryCount);
            jSONObject.put("cache_exists_in_downloading", downloadMonitorInfo.isCacheExistsInDownloading);
            jSONObject.put("content_type", downloadMonitorInfo.mimeType);
            jSONObject.put("content_encoding", downloadMonitorInfo.contentEncoding);
            if (downloadMonitorInfo.fastDownload) {
                i9 = 1;
            } else {
                i9 = 0;
            }
            jSONObject.put("fast_download", i9);
            String str3 = downloadMonitorInfo.requestLog;
            if (str3 == null) {
                str3 = "";
            }
            jSONObject.put("request_log", str3);
            String str4 = downloadMonitorInfo.httpRequestHeader;
            if (str4 == null) {
                str4 = "";
            }
            jSONObject.put("request_header", str4);
            String str5 = downloadMonitorInfo.httpResponseHeader;
            if (str5 == null) {
                str5 = "";
            }
            jSONObject.put("response_header", str5);
            jSONObject.put("enqueue_type", downloadMonitorInfo.enqueueType);
            jSONObject.put("sleep_time", downloadMonitorInfo.sleepTime);
            String curProcessName = DownloadUtils.getCurProcessName(DownloadComponentManager.getAppContext());
            if (curProcessName == null) {
                curProcessName = "";
            }
            jSONObject.put("process_name", curProcessName);
            String str6 = downloadMonitorInfo.callStack;
            if (str6 == null) {
                str6 = "";
            }
            jSONObject.put("call_stack", str6);
            JSONObject jSONObject3 = downloadMonitorInfo.pcdnStats;
            if (jSONObject3 != null) {
                jSONObject.put("pcdn_log", jSONObject3);
            }
            DownloadTimingInfo downloadTimingInfo = downloadMonitorInfo.downloadTimingInfo;
            if (downloadTimingInfo != null) {
                jSONObject.put("origin_timing_info", downloadTimingInfo.obtainOriginStats());
                jSONObject.put("timing_info", downloadMonitorInfo.downloadTimingInfo.obtainDurationStats());
            }
            DownloadThreadInfo downloadThreadInfo = downloadMonitorInfo.downloadThreadInfo;
            if (downloadThreadInfo != null) {
                jSONObject.put("thread_info", downloadThreadInfo.obtainStats());
            }
            int i11 = downloadMonitorInfo.monitorStatus;
            if (i11 == -3 || i11 == -4 || i11 == -1 || i11 == -2) {
                jSONObject.put("all_connect_time", downloadMonitorInfo.allConnectTime);
                jSONObject.put("first_speed_time", downloadMonitorInfo.firstSpeedTime);
                jSONObject.put("real_download_time", downloadMonitorInfo.realDownloadTime);
                jSONObject.put("background_download_time", downloadMonitorInfo.realBackDownloadTime);
                if (!downloadMonitorInfo.backUpUrlUsed) {
                    i10 = 0;
                }
                jSONObject.put("backup_url_used", i10);
                jSONObject.put("cur_retry_time", downloadMonitorInfo.curRetryTime);
                jSONObject.put("cur_retry_time_in_total", downloadMonitorInfo.curRetryTimeInTotal);
                jSONObject.put("md5_time", downloadMonitorInfo.md5Time);
                try {
                    jSONObject.put("device_available_space", ((DownloadUtils.getAvailableSpaceBytes(downloadMonitorInfo.savePath) / 1024) / 1024) / 100);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.soc26.dow.mon.DownloadMonitorHelper", "parseMonitorJson", "java/lang/Throwable", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                }
            }
            try {
                if (TextUtils.isEmpty(downloadMonitorInfo.url)) {
                    lastPathSegment = "";
                    host = "";
                    path = "";
                } else {
                    Uri uri = Uri.parse(downloadMonitorInfo.url);
                    host = uri.getHost();
                    path = uri.getPath();
                    lastPathSegment = uri.getLastPathSegment();
                    if (!TextUtils.isEmpty(path) && !TextUtils.isEmpty(lastPathSegment)) {
                        try {
                            path = path.substring(0, path.length() - lastPathSegment.length());
                        } catch (Throwable th2) {
                            CatcherTrace.reportThrowable(th2, "c.s.a.soc26.dow.mon.DownloadMonitorHelper", "parseMonitorJson", "java/lang/Throwable", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th2);
                        }
                    }
                }
                jSONObject.put("url_host", host);
                jSONObject.put("url_path", path);
                jSONObject.put("url_last_path_segment", lastPathSegment);
            } catch (Throwable th3) {
                CatcherTrace.reportThrowable(th3, "c.s.a.soc26.dow.mon.DownloadMonitorHelper", "parseMonitorJson", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th3);
            }
            BaseException baseException = downloadMonitorInfo.exception;
            if (baseException != null) {
                errorCode = baseException.getErrorCode();
            }
            jSONObject.put("error_code", errorCode);
            BaseException baseException2 = downloadMonitorInfo.exception;
            if (baseException2 != null) {
                errorMessage = baseException2.getErrorMessage();
            }
            jSONObject.put("error_msg", errorMessage);
            return jSONObject;
        } catch (JSONException e2) {
            e = e2;
            jSONObject2 = jSONObject;
            CatcherTrace.reportThrowable(e, "c.s.a.soc26.dow.mon.DownloadMonitorHelper", "parseMonitorJson", "org/json/JSONException", ProfileManager.VERSION);
            monitorDownloadOtherError(e);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return jSONObject2;
        }
    }

    public static boolean isMonitorStatus(int[] iArr, int i) {
        if (iArr != null && iArr.length > 0) {
            for (int i2 : iArr) {
                if (i == i2) {
                    return true;
                }
            }
        }
        return false;
    }

    public static void monitorSegmentsError(DownloadInfo downloadInfo, List<Segment> list) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("segments", Segment.toString(list));
            jSONObject.put("cur_bytes", downloadInfo.getCurBytes());
            jSONObject.put("total_bytes", downloadInfo.getTotalBytes());
            InnerEventListener eventListener = DownloadComponentManager.getEventListener();
            if (eventListener != null) {
                eventListener.onEvent(downloadInfo.getId(), "segments_error", jSONObject);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.soc26.dow.mon.DownloadMonitorHelper", "monitorSegmentsError", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    public static void putMonitorJsonStatus(DownloadMonitorInfo downloadMonitorInfo, JSONObject jSONObject) throws JSONException {
        String str;
        int i = downloadMonitorInfo.monitorStatus;
        if (i != -5) {
            if (i != -4) {
                if (i != -3) {
                    if (i != -2) {
                        if (i != 0) {
                            if (i != 2) {
                                if (i != 6) {
                                    str = "";
                                } else {
                                    str = "download_first_start";
                                }
                            } else {
                                str = "download_start";
                            }
                        } else {
                            str = "download_create";
                        }
                    } else {
                        str = "download_pause";
                    }
                } else {
                    double d = downloadMonitorInfo.downloadSpeed;
                    if (d >= 0.0d) {
                        jSONObject.put("download_speed", d);
                    }
                    jSONObject.put("throttle_net_speed", downloadMonitorInfo.throttleNetSpeed);
                    str = "download_success";
                }
            } else {
                str = "download_cancel";
            }
        } else {
            str = "download_uncomplete";
        }
        jSONObject.put("status", str);
    }

    public static void monitorDownloadApp(DownloadInfo downloadInfo, String str, int i) {
        IDownloadMonitorListener downloadMonitorListener = DownloadComponentManager.getDownloadMonitorListener();
        if (downloadMonitorListener == null) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("event_page", downloadInfo.getMonitorScene());
            jSONObject.put("url", downloadInfo.getUrl());
            jSONObject.put("total_bytes", downloadInfo.getTotalBytes());
            jSONObject.put("cur_bytes", downloadInfo.getCurBytes());
            jSONObject.put("save_path", downloadInfo.getSavePath());
            jSONObject.put("install_status", str);
            jSONObject.put("install_result_code", i);
            downloadMonitorListener.monitorEvent("download_install_app", jSONObject, null, null);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.soc26.dow.mon.DownloadMonitorHelper", "monitorDownloadApp", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    public static void monitorSend(DownloadTask downloadTask, BaseException baseException, int i) {
        if (downloadTask == null) {
            return;
        }
        try {
            DownloadInfo downloadInfo = downloadTask.getDownloadInfo();
            if (downloadInfo == null) {
                return;
            }
            IDownloadMonitorDepend monitorDepend = downloadTask.getMonitorDepend();
            if (DownloadStatus.isMonitorStatus(i) || isMonitorStatus(downloadInfo.getExtraMonitorStatus(), i) || (monitorDepend != null && (monitorDepend instanceof AbsDownloadMonitorDepend) && isMonitorStatus(((AbsDownloadMonitorDepend) monitorDepend).getAdditionalMonitorStatus(), i))) {
                try {
                    IDownloadDepend depend = downloadTask.getDepend();
                    if (depend != null) {
                        depend.monitorLogSend(downloadInfo, baseException, i);
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.soc26.dow.mon.DownloadMonitorHelper", "monitorSend", "java/lang/Throwable", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                }
                monitorSendWithTaskMonitor(monitorDepend, downloadInfo, baseException, i);
                monitorSendWithGlobalSdkMonitor(DownloadComponentManager.getDownloadMonitorListener(), downloadTask, downloadInfo, baseException, i);
            }
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.soc26.dow.mon.DownloadMonitorHelper", "monitorSend", "java/lang/Throwable", ProfileManager.VERSION);
            monitorDownloadOtherError(th2);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th2);
        }
    }

    public static void monitorSendWithTaskMonitor(final IDownloadMonitorDepend iDownloadMonitorDepend, DownloadInfo downloadInfo, BaseException baseException, int i) {
        if (iDownloadMonitorDepend == null) {
            return;
        }
        String eventPage = iDownloadMonitorDepend.getEventPage();
        if (TextUtils.isEmpty(eventPage)) {
            eventPage = "default";
        }
        final DownloadMonitorInfo downloadMonitorInfoTranslateDownloadMonitorInfo = translateDownloadMonitorInfo(eventPage, downloadInfo, null, baseException, i);
        DownloadComponentManager.submitCPUTask(new Runnable() { // from class: com.ss.android.socialbase.downloader.monitor.DownloadMonitorHelper.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                try {
                    JSONObject monitorJson = DownloadMonitorHelper.parseMonitorJson(downloadMonitorInfoTranslateDownloadMonitorInfo);
                    if (monitorJson == null) {
                        monitorJson = new JSONObject();
                    }
                    iDownloadMonitorDepend.monitorLogSend(monitorJson);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.soc26.dow.mon.DownloadMonitorHelper$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                }
            }
        });
    }

    public static void monitorDownloadCDN(String str, IDownloadHttpConnection iDownloadHttpConnection, Throwable th, IDownloadCdnListener iDownloadCdnListener) {
        if (iDownloadCdnListener != null && str != null) {
            DownloadCdnStats downloadCdnStats = new DownloadCdnStats();
            boolean z = false;
            if (iDownloadHttpConnection != null && (iDownloadHttpConnection instanceof AbsDownloadHttpConnection)) {
                AbsDownloadHttpConnection absDownloadHttpConnection = (AbsDownloadHttpConnection) iDownloadHttpConnection;
                try {
                    if (!absDownloadHttpConnection.isOkhttp()) {
                        z = true;
                    }
                    downloadCdnStats.isTTNet = z;
                    downloadCdnStats.responseCode = absDownloadHttpConnection.getResponseCode();
                    downloadCdnStats.ip = absDownloadHttpConnection.getHostIp();
                    downloadCdnStats.cacheHit = DownloadHelper.isCdnCacheHit(absDownloadHttpConnection.getResponseHeaders());
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.s.a.soc26.dow.mon.DownloadMonitorHelper", "monitorDownloadCDN", "java/lang/Throwable", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th2);
                }
                z = true;
            }
            if (th != null) {
                if (downloadCdnStats.responseCode <= 0) {
                    downloadCdnStats.responseCode = ((IDownloadComponentManagerService) DownloadServiceManager.getService(IDownloadComponentManagerService.class)).getTTNetHandler().getResponseCode(th);
                }
                try {
                    DownloadHelper.parseException(th, "monitor_cdn");
                } catch (DownloadTTNetException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.soc26.dow.mon.DownloadMonitorHelper", "monitorDownloadCDN", "com/ss/android/socialbase/downloader/exception/DownloadTTNetException", ProfileManager.VERSION);
                    if (downloadCdnStats.ip == null) {
                        downloadCdnStats.ip = e.getRemoteIp();
                    }
                    downloadCdnStats.errorCode = e.getErrorCode();
                } catch (BaseException e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.soc26.dow.mon.DownloadMonitorHelper", "monitorDownloadCDN", "com/ss/android/socialbase/downloader/exception/BaseException", ProfileManager.VERSION);
                    downloadCdnStats.errorCode = e2.getErrorCode();
                }
                downloadCdnStats.errorMsg = th.toString();
            } else if (!z) {
                return;
            }
            try {
                downloadCdnStats.host = Uri.parse(str).getHost();
            } catch (Throwable th3) {
                CatcherTrace.reportThrowable(th3, "c.s.a.soc26.dow.mon.DownloadMonitorHelper", "monitorDownloadCDN", "java/lang/Throwable", ProfileManager.VERSION);
            }
            iDownloadCdnListener.onCollectStats(downloadCdnStats);
        }
    }

    public static void monitorSendWithGlobalSdkMonitor(final IDownloadMonitorListener iDownloadMonitorListener, DownloadTask downloadTask, DownloadInfo downloadInfo, BaseException baseException, int i) {
        if (iDownloadMonitorListener != null && downloadInfo.isNeedSDKMonitor()) {
            final DownloadMonitorInfo downloadMonitorInfoTranslateDownloadMonitorInfo = translateDownloadMonitorInfo(downloadInfo.getMonitorScene(), downloadInfo, downloadTask, baseException, i);
            DownloadComponentManager.submitCPUTask(new Runnable() { // from class: com.ss.android.socialbase.downloader.monitor.DownloadMonitorHelper.2
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    int i2;
                    try {
                        JSONObject monitorJson = DownloadMonitorHelper.parseMonitorJson(downloadMonitorInfoTranslateDownloadMonitorInfo);
                        if (monitorJson == null) {
                            monitorJson = new JSONObject();
                        }
                        DownloadMonitorInfo downloadMonitorInfo = downloadMonitorInfoTranslateDownloadMonitorInfo;
                        if (downloadMonitorInfo.monitorStatus == -1) {
                            monitorJson.put("status", downloadMonitorInfo.exception.getErrorCode());
                            if (DownloadUtils.isNetworkConnected(DownloadComponentManager.getAppContext())) {
                                i2 = 1;
                            } else {
                                i2 = 0;
                            }
                            monitorJson.put("net_connected", i2);
                            iDownloadMonitorListener.monitorEvent("download_failed", monitorJson, null, null);
                            return;
                        }
                        DownloadMonitorHelper.putMonitorJsonStatus(downloadMonitorInfo, monitorJson);
                        iDownloadMonitorListener.monitorEvent("download_common", monitorJson, null, null);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.soc26.dow.mon.DownloadMonitorHelper$2", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                        DownloadMonitorHelper.monitorDownloadOtherError(th);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                    }
                }
            });
        }
    }

    public static DownloadMonitorInfo translateDownloadMonitorInfo(String str, DownloadInfo downloadInfo, DownloadTask downloadTask, BaseException baseException, int i) {
        DownloadMonitorInfo downloadMonitorInfo = new DownloadMonitorInfo();
        downloadMonitorInfo.monitorStatus = i;
        downloadMonitorInfo.exception = baseException;
        downloadMonitorInfo.eventPage = str;
        if (downloadInfo != null) {
            downloadMonitorInfo.id = downloadInfo.getId();
            downloadMonitorInfo.name = downloadInfo.getName();
            downloadMonitorInfo.url = downloadInfo.getUrl();
            downloadMonitorInfo.savePath = downloadInfo.getSavePath();
            downloadMonitorInfo.downloadTime = downloadInfo.getDownloadTime();
            downloadMonitorInfo.curBytes = downloadInfo.getCurBytes();
            downloadMonitorInfo.backCurBytes = downloadInfo.getBackCurBytes();
            downloadMonitorInfo.totalBytes = downloadInfo.getTotalBytes();
            downloadMonitorInfo.networkQuality = downloadInfo.getNetworkQuality();
            downloadMonitorInfo.onlyWifi = downloadInfo.isOnlyWifi();
            downloadMonitorInfo.needHttpsToHttpRetry = downloadInfo.isNeedHttpsToHttpRetry();
            downloadMonitorInfo.httpsToHttpRetryUsed = downloadInfo.isHttpsToHttpRetryUsed();
            downloadMonitorInfo.md5 = downloadInfo.getMd5();
            downloadMonitorInfo.force = downloadInfo.isForce();
            downloadMonitorInfo.retryCount = downloadInfo.getRetryCount();
            downloadMonitorInfo.needDefaultHttpServiceBackUp = downloadInfo.isNeedDefaultHttpServiceBackUp();
            downloadMonitorInfo.byteInvalidRetryStatus = downloadInfo.getByteInvalidRetryStatus();
            downloadMonitorInfo.asyncHandleStatus = downloadInfo.getAsyncHandleStatus();
            downloadMonitorInfo.needIndependentProcess = downloadInfo.isNeedIndependentProcess();
            downloadMonitorInfo.extra = downloadInfo.getExtra();
            downloadMonitorInfo.addListenerToSameTask = downloadInfo.isAddListenerToSameTask();
            downloadMonitorInfo.backUpUrls = downloadInfo.getBackUpUrls();
            downloadMonitorInfo.curBackUpUrlIndex = downloadInfo.getCurBackUpUrlIndex();
            downloadMonitorInfo.forbiddenBackupUrls = downloadInfo.getForbiddenBackupUrls();
            downloadMonitorInfo.curNetworkRetryCount = downloadInfo.getCurNetworkRetryCount();
            downloadMonitorInfo.isCacheExistsInDownloading = downloadInfo.isCacheExistsInDownloading();
            downloadMonitorInfo.mimeType = downloadInfo.getMimeType();
            downloadMonitorInfo.contentEncoding = downloadInfo.getContentEncoding();
            downloadMonitorInfo.fastDownload = downloadInfo.isFastDownload();
            downloadMonitorInfo.pcdnStats = downloadInfo.getPcdnStats();
            downloadMonitorInfo.throttleNetSpeed = downloadInfo.getThrottleNetSpeed();
            downloadMonitorInfo.httpRequestHeader = downloadInfo.getHttpRequestHeader();
            downloadMonitorInfo.httpResponseHeader = downloadInfo.getHttpResponseHeader();
            downloadMonitorInfo.requestLog = downloadInfo.getRequestLog();
            downloadMonitorInfo.enqueueType = downloadInfo.getEnqueueType().ordinal();
            downloadMonitorInfo.sleepTime = downloadInfo.getTaskSleepTime();
            downloadMonitorInfo.callStack = downloadInfo.getCallStack();
            if (i == -3 || i == -4 || i == -1 || i == -2) {
                downloadMonitorInfo.allConnectTime = downloadInfo.getAllConnectTime();
                downloadMonitorInfo.firstSpeedTime = downloadInfo.getFirstSpeedTime();
                downloadMonitorInfo.realDownloadTime = downloadInfo.getRealDownloadTime();
                downloadMonitorInfo.realBackDownloadTime = downloadInfo.getRealBackDownloadTime();
                downloadMonitorInfo.backUpUrlUsed = downloadInfo.isBackUpUrlUsed();
                downloadMonitorInfo.curRetryTime = downloadInfo.getCurRetryTime();
                downloadMonitorInfo.curRetryTimeInTotal = downloadInfo.getCurRetryTimeInTotal();
                downloadMonitorInfo.md5Time = downloadInfo.getMd5Time();
            }
            if (i == -3) {
                downloadMonitorInfo.downloadSpeed = downloadInfo.getDownloadSpeed();
            }
        }
        if (downloadTask != null) {
            downloadMonitorInfo.downloadTimingInfo = downloadTask.getTimingInfo().copy();
            downloadMonitorInfo.downloadThreadInfo = downloadTask.getThreadInfo().copy();
        }
        return downloadMonitorInfo;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0042 A[PHI: r6
      0x0042: PHI (r6v9 int) = (r6v0 int), (r6v2 int) binds: [B:12:0x0029, B:17:0x0039] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x007f A[PHI: r6
      0x007f: PHI (r6v8 int) = (r6v4 int), (r6v4 int), (r6v6 int), (r6v4 int) binds: [B:30:0x005c, B:36:0x0075, B:39:0x007d, B:22:0x0049] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void monitorDownloadConnect(com.ss.android.socialbase.downloader.network.IDownloadHeadHttpConnection r15, java.lang.String r16, java.lang.String r17, long r18, java.lang.String r20, int r21, java.io.IOException r22, com.ss.android.socialbase.downloader.model.DownloadInfo r23) {
        /*
            Method dump skipped, instructions count: 343
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.socialbase.downloader.monitor.DownloadMonitorHelper.monitorDownloadConnect(com.ss.android.socialbase.downloader.network.IDownloadHeadHttpConnection, java.lang.String, java.lang.String, long, java.lang.String, int, java.io.IOException, com.ss.android.socialbase.downloader.model.DownloadInfo):void");
    }

    public static void monitorSegmentIO(DownloadSetting downloadSetting, DownloadInfo downloadInfo, String str, String str2, String str3, boolean z, IDownloadHttpConnection iDownloadHttpConnection, BaseException baseException, long j, long j2) {
        monitorIO("segment_io", downloadSetting.optInt("monitor_segment_io"), downloadSetting, downloadInfo, str, str2, str3, iDownloadHttpConnection, z, false, baseException, j, j2, false, -1L, -1L, -1L, null);
    }

    public static void monitorDownloadIO(DownloadSetting downloadSetting, DownloadInfo downloadInfo, String str, IDownloadHttpConnection iDownloadHttpConnection, boolean z, boolean z2, BaseException baseException, long j, long j2, boolean z3, long j3, long j4, long j5, JSONObject jSONObject) {
        monitorIO("download_io", downloadSetting.optInt("monitor_download_io"), downloadSetting, downloadInfo, str, null, null, iDownloadHttpConnection, z, z2, baseException, j, j2, z3, j3, j4, j5, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0124 A[Catch: all -> 0x01a0, TryCatch #0 {all -> 0x01a0, blocks: (B:52:0x00d5, B:54:0x0124, B:55:0x0135, B:57:0x0145, B:59:0x014d, B:60:0x0168, B:71:0x0194, B:67:0x0188, B:69:0x018e), top: B:82:0x00d5 }] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0145 A[Catch: all -> 0x01a0, TryCatch #0 {all -> 0x01a0, blocks: (B:52:0x00d5, B:54:0x0124, B:55:0x0135, B:57:0x0145, B:59:0x014d, B:60:0x0168, B:71:0x0194, B:67:0x0188, B:69:0x018e), top: B:82:0x00d5 }] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x014d A[Catch: all -> 0x01a0, TryCatch #0 {all -> 0x01a0, blocks: (B:52:0x00d5, B:54:0x0124, B:55:0x0135, B:57:0x0145, B:59:0x014d, B:60:0x0168, B:71:0x0194, B:67:0x0188, B:69:0x018e), top: B:82:0x00d5 }] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x008a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v7 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void monitorIO(java.lang.String r24, int r25, com.ss.android.socialbase.downloader.setting.DownloadSetting r26, com.ss.android.socialbase.downloader.model.DownloadInfo r27, java.lang.String r28, java.lang.String r29, java.lang.String r30, com.ss.android.socialbase.downloader.network.IDownloadHttpConnection r31, boolean r32, boolean r33, com.ss.android.socialbase.downloader.exception.BaseException r34, long r35, long r37, boolean r39, long r40, long r42, long r44, org.json.JSONObject r46) {
        /*
            Method dump skipped, instructions count: 438
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.socialbase.downloader.monitor.DownloadMonitorHelper.monitorIO(java.lang.String, int, com.ss.android.socialbase.downloader.setting.DownloadSetting, com.ss.android.socialbase.downloader.model.DownloadInfo, java.lang.String, java.lang.String, java.lang.String, com.ss.android.socialbase.downloader.network.IDownloadHttpConnection, boolean, boolean, com.ss.android.socialbase.downloader.exception.BaseException, long, long, boolean, long, long, long, org.json.JSONObject):void");
    }
}
