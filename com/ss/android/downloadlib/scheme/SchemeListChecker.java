package com.ss.android.downloadlib.scheme;

import android.content.SharedPreferences;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.download.api.config.IHttpCallback;
import com.ss.android.download.api.model.AppInfo;
import com.ss.android.download.api.runtime.IAdEventProvider;
import com.ss.android.download.api.runtime.IAdNetworkProvider;
import com.ss.android.download.api.runtime.IAdUserInfoProvider;
import com.ss.android.downloadlib.DownloadComponentManager;
import com.ss.android.downloadlib.addownload.DownloadAdRuntimeProvider;
import com.ss.android.downloadlib.addownload.GlobalInfo;
import com.ss.android.downloadlib.addownload.model.SharedPrefsManager;
import com.ss.android.downloadlib.exception.TTDownloaderMonitor;
import com.ss.android.downloadlib.utils.TTDownloaderLogger;
import com.ss.android.downloadlib.utils.ToolUtils;
import com.ss.android.socialbase.downloader.common.AppStatusManager;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitHandlerThread;
import com.ss.android.ugc.bytex.async.stack.delegate.idelegate.IContextGetter;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.xiaomi.mipush.sdk.Constants;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public class SchemeListChecker {
    public static final String TAG = "SchemeListChecker";
    public static final String VERSION = "version";
    public Handler mHandler;
    public AppStatusObserver sLastObserver;
    public final AtomicInteger querySchemeListRetryCount = new AtomicInteger(0);
    public HashMap<String, OpenUrlStatus> schemeCache = new HashMap<>();
    public HandlerThread mHandlerThread = new TransmitHandlerThread("SchemeListChecker", 10) { // from class: com.ss.android.downloadlib.scheme.SchemeListChecker.1
        public CallbackRunnable _d_p;

        @Override // android.os.HandlerThread
        public void onLooperPrepared() {
            try {
                StackCarrier.replay((IContextGetter) this);
                com_ss_android_downloadlib_scheme_SchemeListChecker$1_fork_by_async_onLooperPrepared();
            } finally {
                StackCarrier.restore((IContextGetter) this);
            }
        }

        public void com_ss_android_downloadlib_scheme_SchemeListChecker$1_fork_by_async_onLooperPrepared() {
            long jSchemeListCheckInterval;
            super.onLooperPrepared();
            SchemeListChecker schemeListChecker = SchemeListChecker.this;
            TransmitHandler transmitHandler = new TransmitHandler(SchemeListChecker.this.mHandlerThread.getLooper()) { // from class: com.ss.android.downloadlib.scheme.SchemeListChecker.1.1
                @Override // android.os.Handler
                public void handleMessage(Message message) {
                    try {
                        StackCarrier.replay(message);
                        com_ss_android_downloadlib_scheme_SchemeListChecker$1$1_fork_by_async_handleMessage(message);
                    } finally {
                        StackCarrier.restore();
                    }
                }

                public void com_ss_android_downloadlib_scheme_SchemeListChecker$1$1_fork_by_async_handleMessage(Message message) {
                    super.handleMessage(message);
                    switch (message.what) {
                        case 10902:
                            SchemeListChecker.this.querySchemeList();
                            break;
                        case 10903:
                            SchemeListChecker.this.handleSchemeList((JSONArray) message.obj);
                            break;
                        case 10904:
                            SchemeListChecker.this.resumeHandleSchemeList();
                            break;
                    }
                }
            };
            QmiHandler.setName2(transmitHandler, "SchemeListChecker$1_com_ss_android_downloadlib_scheme_SchemeListChecker$1_fork_by_async_onLooperPrepared");
            schemeListChecker.mHandler = transmitHandler;
            long lastCheckTime = SchemeListChecker.this.getLastCheckTime();
            if (System.currentTimeMillis() - lastCheckTime < SchemeListHelper.schemeListCheckInterval()) {
                jSchemeListCheckInterval = (lastCheckTime + SchemeListHelper.schemeListCheckInterval()) - System.currentTimeMillis();
            } else {
                jSchemeListCheckInterval = 0;
            }
            SchemeListChecker.this.checkNextSchemeList(jSchemeListCheckInterval);
        }
    };

    public enum OpenUrlStatus {
        INSTALLED,
        UNINSTALLED,
        UNKNOWN
    }

    public long getLastCheckTime() {
        return SharedPrefsManager.getSpByName("scheme_list_checker", 0).getLong("scheme_list_check_time", 0L);
    }

    public void recordLastCheckerTime() {
        SharedPreferences.Editor editorEdit = SharedPrefsManager.getSpByName("scheme_list_checker", 0).edit();
        editorEdit.putLong("scheme_list_check_time", System.currentTimeMillis());
        editorEdit.apply();
    }

    public class AppStatusObserver implements AppStatusManager.AppStatusChangeListener {
        @Override // com.ss.android.socialbase.downloader.common.AppStatusManager.AppStatusChangeListener
        public void onAppBackground() {
        }

        @Override // com.ss.android.socialbase.downloader.common.AppStatusManager.AppStatusChangeListener
        public void onAppForeground() {
            if (SchemeListHelper.schemeListSwitch() && SchemeListHelper.schemeCacheSwitch()) {
                SchemeListChecker schemeListChecker = SchemeListChecker.this;
                if (schemeListChecker.mHandler != null && ThreadMethodProxy.isAlive(schemeListChecker.mHandlerThread)) {
                    Message message = new Message();
                    message.what = 10904;
                    SchemeListChecker.this.mHandler.sendMessageDelayed(message, 0L);
                }
            }
        }

        public AppStatusObserver() {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void startCheck() {
        /*
            r4 = this;
            java.lang.Class<com.ss.android.download.api.runtime.IAdDownloadCheckerProvider> r0 = com.ss.android.download.api.runtime.IAdDownloadCheckerProvider.class
            java.lang.Object r2 = com.ss.android.downloadlib.addownload.DownloadAdRuntimeProvider.getInnerService(r0)
            com.ss.android.download.api.runtime.IAdDownloadCheckerProvider r2 = (com.ss.android.download.api.runtime.IAdDownloadCheckerProvider) r2
            com.ss.android.download.api.settings.TTDownloadSettingsAdapter r0 = com.ss.android.download.api.settings.TTDownloadSettingsAdapter.INSTANCE
            java.lang.Object r0 = r0.get()
            com.ss.android.download.api.settings.TTDownloadSettingsModel r0 = (com.ss.android.download.api.settings.TTDownloadSettingsModel) r0
            if (r0 == 0) goto L1f
            int r1 = r0.getEnableSchemeCheckerOpt()
            r0 = 1
            if (r1 != r0) goto L1f
            if (r2 != 0) goto L21
            com.ss.android.download.api.runtime.IAdDownloadCheckerProvider r2 = com.ss.android.downloadlib.addownload.GlobalInfo.getDownloadCheckerFactory()
        L1f:
            if (r2 == 0) goto L2d
        L21:
            boolean r0 = r2.checkBasicMode()
            if (r0 == 0) goto L2d
            r0 = 0
            r4.startCheck(r0)
            return
        L2d:
            com.ss.android.downloadlib.utils.TTDownloaderLogger r3 = com.ss.android.downloadlib.utils.TTDownloaderLogger.INSTANCE
            java.lang.String r2 = com.ss.android.downloadlib.scheme.SchemeListChecker.TAG
            java.lang.String r1 = "startCheck"
            java.lang.String r0 = "当前处于基本模式或无法判断是否处于非基本模式,不允许进行scheme探针"
            r3.innerLogD(r2, r1, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.downloadlib.scheme.SchemeListChecker.startCheck():void");
    }

    public void querySchemeList() {
        final IAdNetworkProvider iAdNetworkProvider = (IAdNetworkProvider) DownloadAdRuntimeProvider.getInnerService(IAdNetworkProvider.class);
        final IAdEventProvider iAdEventProvider = (IAdEventProvider) DownloadAdRuntimeProvider.getInnerService(IAdEventProvider.class);
        if (!SchemeListHelper.schemeListSwitch()) {
            this.mHandlerThread.quitSafely();
            return;
        }
        if (!AppStatusManager.getInstance().isAppForeground()) {
            checkNextSchemeList(SchemeListHelper.schemeListCheckInterval());
        } else if (iAdNetworkProvider == null) {
            checkNextSchemeList(SchemeListHelper.schemeListCheckInterval());
        } else {
            DownloadComponentManager.getInstance().submitCPUTask(new Runnable() { // from class: X.11aX
                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    this.a.lambda$querySchemeList$0(iAdNetworkProvider, iAdEventProvider);
                }
            });
        }
    }

    public void resumeHandleSchemeList() {
        if (this.schemeCache.isEmpty()) {
            return;
        }
        try {
            JSONArray jSONArray = new JSONArray();
            JSONArray jSONArray2 = new JSONArray();
            for (String str : this.schemeCache.keySet()) {
                OpenUrlStatus openUrlStatus = this.schemeCache.get(str);
                OpenUrlStatus openUrlStatus2 = OpenUrlStatus.INSTALLED;
                if (openUrlStatus == openUrlStatus2) {
                    jSONArray.put(str);
                } else {
                    OpenUrlStatus openUrlStatus3 = this.schemeCache.get(str);
                    OpenUrlStatus openUrlStatus4 = OpenUrlStatus.UNINSTALLED;
                    if (openUrlStatus3 == openUrlStatus4) {
                        jSONArray2.put(str);
                    } else if (AppStatusManager.getInstance().isAppForeground()) {
                        if (checkSchemeResult(str)) {
                            jSONArray.put(str);
                            this.schemeCache.put(str, openUrlStatus2);
                        } else {
                            jSONArray2.put(str);
                            this.schemeCache.put(str, openUrlStatus4);
                        }
                    }
                }
            }
            reportSchemeList(jSONArray, jSONArray2);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.dow1.sch6.sch7", "res3hschli", "java/lang/Exception", ProfileManager.VERSION);
            GlobalInfo.getTTMonitor().monitorException(e, "resumeSchemeList");
        }
    }

    private boolean checkSchemeResult(String str) {
        return ToolUtils.isOpenUrlValid(str);
    }

    public void checkNextSchemeList(JSONArray jSONArray) {
        if (SchemeListHelper.schemeListSwitch() && this.mHandler != null && ThreadMethodProxy.isAlive(this.mHandlerThread)) {
            Message message = new Message();
            message.what = 10903;
            message.obj = jSONArray;
            this.mHandler.sendMessage(message);
        }
    }

    public void checkNextSchemeList(long j) {
        TTDownloaderLogger tTDownloaderLogger = TTDownloaderLogger.INSTANCE;
        String str = TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("当前剩余的query访问次数为: ");
        sb.append(this.querySchemeListRetryCount.get());
        tTDownloaderLogger.innerLogD(str, "checkNextSchemeList", StringBuilderCache.release(sb));
        if (SchemeListHelper.schemeListSwitch() && this.mHandler != null && ThreadMethodProxy.isAlive(this.mHandlerThread) && this.querySchemeListRetryCount.get() > 0) {
            Message message = new Message();
            message.what = 10902;
            this.mHandler.sendMessageDelayed(message, j);
        }
    }

    public void handleSchemeList(JSONArray jSONArray) {
        if (jSONArray == null) {
            return;
        }
        try {
            int length = jSONArray.length();
            JSONArray jSONArray2 = new JSONArray();
            JSONArray jSONArray3 = new JSONArray();
            this.schemeCache.clear();
            for (int i = 0; i < length; i++) {
                String strOptString = jSONArray.optString(i);
                if (AppStatusManager.getInstance().isAppForeground()) {
                    if (checkSchemeResult(strOptString)) {
                        jSONArray2.put(strOptString);
                        this.schemeCache.put(strOptString, OpenUrlStatus.INSTALLED);
                    } else {
                        jSONArray3.put(strOptString);
                        this.schemeCache.put(strOptString, OpenUrlStatus.UNINSTALLED);
                    }
                } else {
                    this.schemeCache.put(strOptString, OpenUrlStatus.UNKNOWN);
                }
            }
            reportSchemeList(jSONArray2, jSONArray3);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.dow1.sch6.sch7", "hschli", "java/lang/Exception", ProfileManager.VERSION);
            GlobalInfo.getTTMonitor().monitorException(e, "handleSchemeList");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void startCheck(long r6) {
        /*
            r5 = this;
            java.lang.Class<com.ss.android.download.api.runtime.IAdDownloadCheckerProvider> r0 = com.ss.android.download.api.runtime.IAdDownloadCheckerProvider.class
            java.lang.Object r2 = com.ss.android.downloadlib.addownload.DownloadAdRuntimeProvider.getInnerService(r0)
            com.ss.android.download.api.runtime.IAdDownloadCheckerProvider r2 = (com.ss.android.download.api.runtime.IAdDownloadCheckerProvider) r2
            com.ss.android.download.api.settings.TTDownloadSettingsAdapter r0 = com.ss.android.download.api.settings.TTDownloadSettingsAdapter.INSTANCE
            java.lang.Object r0 = r0.get()
            com.ss.android.download.api.settings.TTDownloadSettingsModel r0 = (com.ss.android.download.api.settings.TTDownloadSettingsModel) r0
            if (r0 == 0) goto L1f
            int r1 = r0.getEnableSchemeCheckerOpt()
            r0 = 1
            if (r1 != r0) goto L1f
            if (r2 != 0) goto L21
            com.ss.android.download.api.runtime.IAdDownloadCheckerProvider r2 = com.ss.android.downloadlib.addownload.GlobalInfo.getDownloadCheckerFactory()
        L1f:
            if (r2 == 0) goto L61
        L21:
            boolean r0 = r2.checkBasicMode()
            if (r0 == 0) goto L61
            boolean r0 = com.ss.android.downloadlib.scheme.SchemeListHelper.schemeListSwitch()
            if (r0 == 0) goto L60
            long r0 = com.ss.android.downloadlib.scheme.SchemeListHelper.schemeListCheckDelay()
            long r2 = java.lang.Math.max(r0, r6)
            java.util.concurrent.atomic.AtomicInteger r4 = r5.querySchemeListRetryCount
            r1 = 0
            int r0 = com.ss.android.downloadlib.scheme.SchemeListHelper.schemeListQueryCount()
            r4.compareAndSet(r1, r0)
            com.ss.android.downloadlib.scheme.SchemeListChecker$AppStatusObserver r0 = r5.sLastObserver
            if (r0 != 0) goto L54
            com.ss.android.downloadlib.scheme.SchemeListChecker$AppStatusObserver r1 = new com.ss.android.downloadlib.scheme.SchemeListChecker$AppStatusObserver
            r0 = 0
            r1.<init>()
            r5.sLastObserver = r1
            com.ss.android.socialbase.downloader.common.AppStatusManager r1 = com.ss.android.socialbase.downloader.common.AppStatusManager.getInstance()
            com.ss.android.downloadlib.scheme.SchemeListChecker$AppStatusObserver r0 = r5.sLastObserver
            r1.registerAppSwitchListener(r0)
        L54:
            com.ss.android.downloadlib.DownloadComponentManager r1 = com.ss.android.downloadlib.DownloadComponentManager.getInstance()
            com.ss.android.downloadlib.scheme.SchemeListChecker$2 r0 = new com.ss.android.downloadlib.scheme.SchemeListChecker$2
            r0.<init>()
            r1.submitScheduledTask(r0, r2)
        L60:
            return
        L61:
            com.ss.android.downloadlib.utils.TTDownloaderLogger r3 = com.ss.android.downloadlib.utils.TTDownloaderLogger.INSTANCE
            java.lang.String r2 = com.ss.android.downloadlib.scheme.SchemeListChecker.TAG
            java.lang.String r1 = "startCheck"
            java.lang.String r0 = "当前处于基本模式或无法判断是否处于非基本模式,不允许进行scheme探针"
            r3.innerLogD(r2, r1, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.downloadlib.scheme.SchemeListChecker.startCheck(long):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$querySchemeList$0(IAdNetworkProvider iAdNetworkProvider, IAdEventProvider iAdEventProvider) throws JSONException {
        try {
            TTDownloaderLogger.INSTANCE.innerLogD(TAG, "querySchemeList", "开始访问query接口");
            this.querySchemeListRetryCount.decrementAndGet();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(SchemeListHelper.getSchemeListDomain());
            sb.append("api/ad/v1/scheme/query/");
            iAdNetworkProvider.execute("GET", StringBuilderCache.release(sb), null, new IHttpCallback() { // from class: com.ss.android.downloadlib.scheme.SchemeListChecker.3
                @Override // com.ss.android.download.api.config.IHttpCallback
                public void onError(Throwable th) {
                    TTDownloaderLogger.INSTANCE.innerLogD(SchemeListChecker.TAG, "querySchemeList", "query接口访问失败,尝试再次访问");
                    SchemeListChecker.this.checkNextSchemeList(SchemeListHelper.schemeListCheckInterval());
                }

                @Override // com.ss.android.download.api.config.IHttpCallback
                public void onResponse(String str) {
                    try {
                        try {
                            JSONArray jSONArrayOptJSONArray = new JSONObject(str).optJSONArray("data");
                            if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                                SchemeListChecker.this.checkNextSchemeList(jSONArrayOptJSONArray);
                            }
                            TTDownloaderLogger.INSTANCE.innerLogD(SchemeListChecker.TAG, "querySchemeList", "成功获取query接口的返回结果");
                        } catch (JSONException e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.dow1.sch6.SchemeListChecker$3", "ores1", "org/json/JSONException", ProfileManager.VERSION);
                            GlobalInfo.getTTMonitor().monitorException(e, "querySchemeList onResponse");
                        }
                    } finally {
                        SchemeListChecker.this.checkNextSchemeList(SchemeListHelper.schemeListCheckInterval());
                    }
                }
            });
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.dow1.sch6.sch7", "lam27schlis6", "java/lang/Exception", ProfileManager.VERSION);
            TTDownloaderMonitor.inst().monitorException(e, "访问scheme探针query接口时抛出异常");
            JSONObject jSONObject = new JSONObject();
            ToolUtils.safePut(jSONObject, "scheme_list_checker_scene", 1);
            ToolUtils.safePut(jSONObject, "scheme_list_exception_message", e.getMessage());
            int iSchemeListQueryCount = SchemeListHelper.schemeListQueryCount() - this.querySchemeListRetryCount.get();
            TTDownloaderLogger tTDownloaderLogger = TTDownloaderLogger.INSTANCE;
            String str = TAG;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("当前已访问query接口的次数为:");
            sb2.append(iSchemeListQueryCount);
            tTDownloaderLogger.innerLogD(str, "querySchemeList", StringBuilderCache.release(sb2));
            ToolUtils.safePut(jSONObject, "scheme_query_count", Integer.valueOf(iSchemeListQueryCount));
            if (iAdEventProvider != null) {
                iAdEventProvider.sendUserEvent("bdal_scheme_list_check_error", jSONObject);
            } else {
                GlobalInfo.getDownloadUserEventLogger().onUserEvent("bdal_scheme_list_check_error", jSONObject);
            }
            checkNextSchemeList(SchemeListHelper.schemeListCheckInterval());
        }
    }

    private void reportSchemeList(JSONArray jSONArray, JSONArray jSONArray2) throws JSONException {
        String userId;
        String deviceId;
        String appId;
        AppInfo appUserInfo;
        if (jSONArray == null || jSONArray2 == null || !AppStatusManager.getInstance().isAppForeground()) {
            return;
        }
        final JSONObject jSONObject = new JSONObject();
        IAdUserInfoProvider iAdUserInfoProvider = (IAdUserInfoProvider) DownloadAdRuntimeProvider.getInnerService(IAdUserInfoProvider.class);
        final IAdNetworkProvider iAdNetworkProvider = (IAdNetworkProvider) DownloadAdRuntimeProvider.getInnerService(IAdNetworkProvider.class);
        final IAdEventProvider iAdEventProvider = (IAdEventProvider) DownloadAdRuntimeProvider.getInnerService(IAdEventProvider.class);
        if (iAdUserInfoProvider != null && (appUserInfo = iAdUserInfoProvider.getAppUserInfo()) != null) {
            userId = appUserInfo.getUserId();
            deviceId = appUserInfo.getDeviceId();
            appId = appUserInfo.getAppId();
        } else {
            userId = "0";
            deviceId = "";
            appId = "0";
        }
        try {
            jSONObject.put("user_id", userId);
            jSONObject.put(Constants.APP_ID, appId);
            jSONObject.put("device_id", deviceId);
            jSONObject.put("device_platform", "android");
            jSONObject.put("device_type", Build.MODEL);
            jSONObject.put("version", appId);
            jSONObject.put("datetime", System.currentTimeMillis());
            jSONObject.put("scheme_success_list", jSONArray);
            jSONObject.put("scheme_fail_list", jSONArray2);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.dow1.sch6.sch7", "rschli", "java/lang/Exception", ProfileManager.VERSION);
            GlobalInfo.getTTMonitor().monitorException(e, "reportSchemeList");
        }
        if (iAdNetworkProvider == null) {
            return;
        }
        DownloadComponentManager.getInstance().submitCPUTask(new Runnable() { // from class: com.ss.android.downloadlib.scheme.SchemeListChecker.4
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() throws JSONException {
                TTDownloaderLogger.INSTANCE.innerLogD(SchemeListChecker.TAG, "reportSchemeList", "访问report接口");
                try {
                    IAdNetworkProvider iAdNetworkProvider2 = iAdNetworkProvider;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(SchemeListHelper.getSchemeListDomain());
                    sb.append("api/ad/v1/scheme/report/");
                    iAdNetworkProvider2.postBody(StringBuilderCache.release(sb), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject).getBytes(), "application/json; charset=utf-8", 0, new IHttpCallback() { // from class: com.ss.android.downloadlib.scheme.SchemeListChecker.4.1
                        @Override // com.ss.android.download.api.config.IHttpCallback
                        public void onError(Throwable th) {
                            TTDownloaderLogger.INSTANCE.innerLogD(SchemeListChecker.TAG, "reportSchemeList", "report接口访问失败");
                        }

                        @Override // com.ss.android.download.api.config.IHttpCallback
                        public void onResponse(String str) {
                            TTDownloaderLogger.INSTANCE.innerLogD(SchemeListChecker.TAG, "reportSchemeList", "report接口访问成功");
                            SchemeListChecker.this.recordLastCheckerTime();
                        }
                    });
                    SchemeListChecker.this.schemeCache.clear();
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.dow1.sch6.SchemeListChecker$4", "ru", "java/lang/Exception", ProfileManager.VERSION);
                    TTDownloaderMonitor.inst().monitorException(e2, "访问scheme探针结果上报接口时抛出异常");
                    JSONObject jSONObject2 = new JSONObject();
                    ToolUtils.safePut(jSONObject2, "scheme_list_checker_scene", 2);
                    ToolUtils.safePut(jSONObject2, "scheme_list_exception_message", e2.getMessage());
                    IAdEventProvider iAdEventProvider2 = iAdEventProvider;
                    if (iAdEventProvider2 != null) {
                        iAdEventProvider2.sendUserEvent("bdal_scheme_list_check_error", jSONObject2);
                    } else {
                        GlobalInfo.getDownloadUserEventLogger().onUserEvent("bdal_scheme_list_check_error", jSONObject2);
                    }
                }
            }
        });
    }
}
