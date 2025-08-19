package com.ss.android.socialbase.downloader.impls;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkInfo;
import android.net.NetworkRequest;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.util.SparseArray;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.socialbase.downloader.common.AppStatusManager;
import com.ss.android.socialbase.downloader.constants.DownloadConstants;
import com.ss.android.socialbase.downloader.downloader.DownloadComponentManager;
import com.ss.android.socialbase.downloader.downloader.Downloader;
import com.ss.android.socialbase.downloader.downloader.IDownloadLaunchHandler;
import com.ss.android.socialbase.downloader.downloader.IReserveWifiStatusListener;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.exception.DownloadOutOfSpaceException;
import com.ss.android.socialbase.downloader.impls.RetryScheduler;
import com.ss.android.socialbase.downloader.logger.Logger;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.socialbase.downloader.setting.DownloadSetting;
import com.ss.android.socialbase.downloader.utils.DownloadHelper;
import com.ss.android.socialbase.downloader.utils.DownloadUtils;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.xiaomi.clientreport.data.Config;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public class RetrySchedulerImpl implements Handler.Callback, AppStatusManager.AppStatusChangeListener {
    public static volatile RetrySchedulerImpl sInstance;
    public static RetryScheduler.RetryScheduleHandler sRetryScheduleHandler;
    public ConnectivityManager mConnectivityManager;
    public final Context mContext;
    public final Handler mHandler;
    public final boolean mIsDownloaderProcess;
    public long mLastHandleAllTaskTime;
    public final SparseArray<RetryInfo> mRetryInfoList;
    public int mWaitingRetryTasksCount;

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        try {
            StackCarrier.replay(message);
            return com_ss_android_socialbase_downloader_impls_RetrySchedulerImpl_fork_by_async_handleMessage(message);
        } finally {
            StackCarrier.restore();
        }
    }

    public static class RetryInfo {
        public final int[] allowErrorCode;
        public final int id;
        public final int intervalMs;
        public final int intervalMsAcceleration;
        public final int level;
        public AtomicInteger mCurrentIntervalMs;
        public boolean mIsWaitingRetry;
        public AtomicLong mLastRetryTime;
        public boolean mNeedWifi;
        public AtomicInteger mRetryCount;
        public final int maxCount;
        public final boolean useJobScheduler;

        public int getCurrentRetryIntervalMs() {
            return this.mCurrentIntervalMs.get();
        }

        public void increaseRetryCount() {
            this.mRetryCount.incrementAndGet();
        }

        public void increaseRetryInterval() {
            this.mCurrentIntervalMs.addAndGet(this.intervalMsAcceleration);
        }

        public void resetRetryInterval() {
            this.mCurrentIntervalMs.set(this.intervalMs);
        }

        public void updateRetryTimeStamp(long j) {
            this.mLastRetryTime.set(j);
        }

        public boolean canRetry(long j, int i, int i2, boolean z) {
            if (!this.mIsWaitingRetry) {
                if (Logger.debug()) {
                    Logger.taskDebug("RetryScheduler", this.id, "canRetry", "IsWaitingRetry is false, return false");
                }
                return false;
            }
            if (this.level < i || this.mRetryCount.get() >= this.maxCount) {
                return false;
            }
            if (this.mNeedWifi && i2 != 2) {
                return false;
            }
            if (!z && j - this.mLastRetryTime.get() < this.intervalMs) {
                return false;
            }
            return true;
        }

        public RetryInfo(int i, int i2, int i3, int i4, int i5, boolean z, int[] iArr) {
            i4 = i4 < 3000 ? 3000 : i4;
            i5 = i5 < 5000 ? 5000 : i5;
            this.id = i;
            this.level = i2;
            this.maxCount = i3;
            this.intervalMs = i4;
            this.intervalMsAcceleration = i5;
            this.useJobScheduler = z;
            this.allowErrorCode = iArr;
            this.mCurrentIntervalMs = new AtomicInteger(i4);
            this.mLastRetryTime = new AtomicLong(0L);
            this.mRetryCount = new AtomicInteger(0);
        }
    }

    @Override // com.ss.android.socialbase.downloader.common.AppStatusManager.AppStatusChangeListener
    public void onAppBackground() {
        scheduleAllTaskRetry(3, false);
    }

    @Override // com.ss.android.socialbase.downloader.common.AppStatusManager.AppStatusChangeListener
    public void onAppForeground() {
        scheduleAllTaskRetry(4, false);
    }

    public void scheduleRetryWhenHasTaskConnected() {
        scheduleAllTaskRetry(5, false);
    }

    public void scheduleRetryWhenHasTaskSucceed() {
        scheduleAllTaskRetry(2, true);
    }

    public static RetrySchedulerImpl getInstance() {
        if (sInstance == null) {
            synchronized (RetrySchedulerImpl.class) {
                if (sInstance == null) {
                    sInstance = new RetrySchedulerImpl();
                }
            }
        }
        return sInstance;
    }

    private void registerNetworkCallback() {
        if (DownloadSetting.obtainGlobal().optInt("use_network_callback", 0) != 1) {
            return;
        }
        DownloadComponentManager.getCPUThreadExecutor().execute(new Runnable() { // from class: com.ss.android.socialbase.downloader.impls.RetrySchedulerImpl.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                try {
                    RetrySchedulerImpl retrySchedulerImpl = RetrySchedulerImpl.this;
                    Context context = retrySchedulerImpl.mContext;
                    if (context != null) {
                        retrySchedulerImpl.mConnectivityManager = (ConnectivityManager) context.getApplicationContext().getSystemService("connectivity");
                        RetrySchedulerImpl.this.mConnectivityManager.registerNetworkCallback(new NetworkRequest.Builder().build(), new ConnectivityManager.NetworkCallback() { // from class: com.ss.android.socialbase.downloader.impls.RetrySchedulerImpl.1.1
                            public AsyncContext _async_context;

                            @Override // android.net.ConnectivityManager.NetworkCallback
                            public void onAvailable(Network network) {
                                boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                                try {
                                    com_ss_android_socialbase_downloader_impls_RetrySchedulerImpl$1$1_fork_by_transmit_onAvailable(network);
                                } finally {
                                    CallbackContextCarrier.restore(zReplay);
                                }
                            }

                            public void com_ss_android_socialbase_downloader_impls_RetrySchedulerImpl$1$1_fork_by_transmit_onAvailable(Network network) {
                                if (Logger.debug()) {
                                    Logger.globalDebug("RetryScheduler", "onAvailable", "network onAvailable");
                                }
                                RetrySchedulerImpl.this.scheduleAllTaskRetry(1, true);
                            }
                        });
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.soc26.dow.imp3.RetrySchedulerImpl$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
        });
    }

    public RetrySchedulerImpl() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), this);
        QmiHandler.setName2(transmitHandler, "RetrySchedulerImpl_<init>_mHandler");
        this.mHandler = transmitHandler;
        this.mRetryInfoList = new SparseArray<>();
        this.mWaitingRetryTasksCount = 0;
        this.mContext = DownloadComponentManager.getAppContext();
        registerNetworkCallback();
        this.mIsDownloaderProcess = DownloadHelper.isDownloaderProcess();
        AppStatusManager.getInstance().registerAppSwitchListener(this);
    }

    public int getNetWorkType() {
        try {
            if (this.mConnectivityManager == null) {
                this.mConnectivityManager = (ConnectivityManager) this.mContext.getApplicationContext().getSystemService("connectivity");
            }
            NetworkInfo networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo(this.mConnectivityManager);
            if (networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo == null || !networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo.isConnected()) {
                return 0;
            }
            if (networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo.getType() != 1) {
                return 1;
            }
            return 2;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.soc26.dow.imp3.RetrySchedulerImpl", "gnet1worty", "java/lang/Exception", ProfileManager.VERSION);
            return 0;
        }
    }

    public static void setRetryScheduleHandler(RetryScheduler.RetryScheduleHandler retryScheduleHandler) {
        sRetryScheduleHandler = retryScheduleHandler;
    }

    private void removeRetryInfo(int i) {
        synchronized (this.mRetryInfoList) {
            this.mRetryInfoList.remove(i);
        }
    }

    public void doSchedulerRetry(final int i) {
        DownloadComponentManager.getCPUThreadExecutor().execute(new Runnable() { // from class: com.ss.android.socialbase.downloader.impls.RetrySchedulerImpl.3
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                try {
                    RetrySchedulerImpl retrySchedulerImpl = RetrySchedulerImpl.this;
                    retrySchedulerImpl.doSchedulerRetryInSubThread(i, retrySchedulerImpl.getNetWorkType(), true);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.soc26.dow.imp3.RetrySchedulerImpl$3", "ru", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
        });
    }

    private RetryInfo obtainRetryInfo(int i) {
        RetryInfo retryInfoCreateRetryInfo;
        RetryInfo retryInfo = this.mRetryInfoList.get(i);
        if (retryInfo == null) {
            synchronized (this.mRetryInfoList) {
                retryInfoCreateRetryInfo = this.mRetryInfoList.get(i);
                if (retryInfoCreateRetryInfo == null) {
                    retryInfoCreateRetryInfo = createRetryInfo(i);
                }
                this.mRetryInfoList.put(i, retryInfoCreateRetryInfo);
            }
            return retryInfoCreateRetryInfo;
        }
        return retryInfo;
    }

    private int[] parserAllowErrorCode(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            String[] strArrSplit = str.split(Constants.ACCEPT_TIME_SEPARATOR_SP);
            if (strArrSplit.length <= 0) {
                return null;
            }
            int[] iArr = new int[strArrSplit.length];
            for (int i = 0; i < strArrSplit.length; i++) {
                iArr[i] = Integer.parseInt(strArrSplit[i]);
            }
            return iArr;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.soc26.dow.imp3.RetrySchedulerImpl", "parserAllowErrorCode", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }

    public boolean com_ss_android_socialbase_downloader_impls_RetrySchedulerImpl_fork_by_async_handleMessage(Message message) {
        boolean z;
        if (message.what == 0) {
            int i = message.arg1;
            if (message.arg2 == 1) {
                z = true;
            } else {
                z = false;
            }
            doScheduleAllTaskRetry(i, z);
            return true;
        }
        if (Logger.debug()) {
            Logger.taskDebug("RetryScheduler", message.what, "handleMessage", "DoSchedulerRetry");
        }
        doSchedulerRetry(message.what);
        return true;
    }

    public void tryCancelScheduleRetry(int i) {
        synchronized (this.mRetryInfoList) {
            RetryInfo retryInfo = this.mRetryInfoList.get(i);
            if (retryInfo == null) {
                return;
            }
            if (retryInfo.mIsWaitingRetry) {
                retryInfo.mIsWaitingRetry = false;
                int i2 = this.mWaitingRetryTasksCount - 1;
                this.mWaitingRetryTasksCount = i2;
                if (i2 < 0) {
                    this.mWaitingRetryTasksCount = 0;
                }
            }
            if (retryInfo.useJobScheduler) {
                RetryScheduler.RetryScheduleHandler retryScheduleHandler = sRetryScheduleHandler;
                if (retryScheduleHandler != null) {
                    retryScheduleHandler.cancelRetry(i);
                    return;
                }
                return;
            }
            QmiHandler.removeMessages2(this.mHandler, i);
        }
    }

    public void tryStartScheduleRetry(DownloadInfo downloadInfo) {
        boolean z;
        if (downloadInfo != null && !TextUtils.isEmpty(DownloadConstants.MIME_APK) && DownloadConstants.MIME_APK.equals(downloadInfo.getMimeType())) {
            if (!downloadInfo.isOnlyWifi() && !downloadInfo.isPauseReserveOnWifi()) {
                z = false;
            } else {
                z = true;
            }
            tryStartScheduleRetry(downloadInfo, z, getNetWorkType());
        }
    }

    private RetryInfo createRetryInfo(int i) {
        int[] iArr;
        int iOptInt;
        int iOptInt2;
        DownloadSetting downloadSettingObtain = DownloadSetting.obtain(i);
        boolean z = false;
        int iOptInt3 = downloadSettingObtain.optInt("retry_schedule", 0);
        JSONObject jSONObjectOptJSONObject = downloadSettingObtain.optJSONObject("retry_schedule_config");
        int i2 = 60;
        if (jSONObjectOptJSONObject != null) {
            iOptInt2 = jSONObjectOptJSONObject.optInt("max_count", 60);
            int iOptInt4 = jSONObjectOptJSONObject.optInt("interval_sec", 60);
            iOptInt = jSONObjectOptJSONObject.optInt("interval_sec_acceleration", 60);
            if (sRetryScheduleHandler != null && jSONObjectOptJSONObject.optInt("use_job_scheduler", 0) == 1) {
                z = true;
            }
            iArr = parserAllowErrorCode(jSONObjectOptJSONObject.optString("allow_error_code"));
            i2 = iOptInt4;
        } else {
            iArr = null;
            iOptInt = 60;
            iOptInt2 = 60;
            z = false;
        }
        return new RetryInfo(i, iOptInt3, iOptInt2, i2 * 1000, iOptInt * 1000, z, iArr);
    }

    private void doScheduleAllTaskRetry(final int i, final boolean z) {
        DownloadComponentManager.getCPUThreadExecutor().execute(new Runnable() { // from class: com.ss.android.socialbase.downloader.impls.RetrySchedulerImpl.2
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                int netWorkType;
                try {
                    RetrySchedulerImpl retrySchedulerImpl = RetrySchedulerImpl.this;
                    if (retrySchedulerImpl.mWaitingRetryTasksCount <= 0 || (netWorkType = retrySchedulerImpl.getNetWorkType()) == 0) {
                        return;
                    }
                    if (Logger.debug()) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("WaitingRetryTasksCount = ");
                        sb.append(RetrySchedulerImpl.this.mWaitingRetryTasksCount);
                        Logger.globalDebug("RetryScheduler", "doScheduleAllTaskRetry", StringBuilderCache.release(sb));
                    }
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    ArrayList arrayList = new ArrayList();
                    synchronized (RetrySchedulerImpl.this.mRetryInfoList) {
                        for (int i2 = 0; i2 < RetrySchedulerImpl.this.mRetryInfoList.size(); i2++) {
                            RetryInfo retryInfoValueAt = RetrySchedulerImpl.this.mRetryInfoList.valueAt(i2);
                            if (retryInfoValueAt != null && retryInfoValueAt.canRetry(jCurrentTimeMillis, i, netWorkType, z)) {
                                if (z) {
                                    retryInfoValueAt.resetRetryInterval();
                                }
                                arrayList.add(retryInfoValueAt);
                            }
                        }
                    }
                    if (arrayList.size() > 0) {
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            RetrySchedulerImpl.this.doSchedulerRetryInSubThread(((RetryInfo) it.next()).id, netWorkType, false);
                        }
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.soc26.dow.imp3.RetrySchedulerImpl$2", "ru", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
    }

    private boolean canRetryForAllowErrorCode(RetryInfo retryInfo, int i) {
        int[] iArr = retryInfo.allowErrorCode;
        if (iArr != null && iArr.length != 0) {
            for (int i2 : iArr) {
                if (i2 == i) {
                    return true;
                }
            }
        }
        return false;
    }

    public void scheduleAllTaskRetry(int i, boolean z) {
        if (this.mWaitingRetryTasksCount <= 0) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        synchronized (this) {
            if (!z) {
                if (jCurrentTimeMillis - this.mLastHandleAllTaskTime < ImSdkSlowDbOpCostLimitSettings.DEFAULT) {
                    return;
                }
            }
            this.mLastHandleAllTaskTime = jCurrentTimeMillis;
            if (Logger.debug()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("level = [");
                sb.append(i);
                sb.append("], force = [");
                sb.append(z);
                sb.append("]");
                Logger.globalDebug("RetryScheduler", "scheduleAllTaskRetry", StringBuilderCache.release(sb));
            }
            if (z) {
                QmiHandler.removeMessages2(this.mHandler, 0);
            }
            Message messageObtain = Message.obtain();
            messageObtain.what = 0;
            messageObtain.arg1 = i;
            messageObtain.arg2 = z ? 1 : 0;
            this.mHandler.sendMessageDelayed(messageObtain, 2000L);
        }
    }

    private boolean canRetryWhenInsufficientSpace(DownloadInfo downloadInfo, BaseException baseException) {
        long availableSpaceBytes;
        long totalBytes;
        boolean z;
        try {
            availableSpaceBytes = DownloadUtils.getAvailableSpaceBytes(downloadInfo.getTempPath());
        } catch (BaseException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.soc26.dow.imp3.RetrySchedulerImpl", "canRetryWhenInsufficientSpace", "com/ss/android/socialbase/downloader/exception/BaseException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            availableSpaceBytes = 0;
        }
        if (baseException instanceof DownloadOutOfSpaceException) {
            totalBytes = ((DownloadOutOfSpaceException) baseException).getRequiredSpaceBytes();
        } else {
            totalBytes = downloadInfo.getTotalBytes() - downloadInfo.getCurBytes();
        }
        if (availableSpaceBytes < totalBytes) {
            DownloadSetting downloadSettingObtain = DownloadSetting.obtain(downloadInfo.getId());
            if (downloadSettingObtain.optInt("space_fill_part_download", 0) == 1) {
                if (availableSpaceBytes > 0) {
                    int iOptInt = downloadSettingObtain.optInt("space_fill_min_keep_mb", 100);
                    if (iOptInt > 0) {
                        long j = availableSpaceBytes - (iOptInt * Config.DEFAULT_MAX_FILE_LENGTH);
                        if (Logger.debugScene(downloadInfo)) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("Retry schedule: available = ");
                            sb.append(true);
                            sb.append(", minKeep = ");
                            sb.append(iOptInt);
                            sb.append("MB, canDownload = ");
                            if (j > 0) {
                                z = true;
                            } else {
                                z = false;
                            }
                            sb.append(z);
                            Logger.taskDebug("RetryScheduler", downloadInfo, "canRetryWhenInsufficientSpace", StringBuilderCache.release(sb));
                        }
                        if (j <= 0) {
                            if (Logger.debugScene(downloadInfo)) {
                                Logger.taskDebug("RetryScheduler", downloadInfo, "canRetryWhenInsufficientSpace", "CanDownload <= 0 , canRetry = false");
                            }
                            return false;
                        }
                    }
                } else if (downloadSettingObtain.optInt("download_when_space_negative", 0) != 1) {
                }
            }
            return false;
        }
        return true;
    }

    private void tryStartScheduleRetry(DownloadInfo downloadInfo, boolean z, int i) {
        BaseException failedException = downloadInfo.getFailedException();
        if (failedException == null) {
            return;
        }
        RetryInfo retryInfoObtainRetryInfo = obtainRetryInfo(downloadInfo.getId());
        if (retryInfoObtainRetryInfo.mRetryCount.get() > retryInfoObtainRetryInfo.maxCount) {
            if (Logger.debugScene(downloadInfo)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Id = ");
                sb.append(retryInfoObtainRetryInfo.id);
                sb.append(", mRetryCount = ");
                sb.append(retryInfoObtainRetryInfo.mRetryCount);
                sb.append(", maxCount = ");
                sb.append(retryInfoObtainRetryInfo.maxCount);
                Logger.taskDebug("RetryScheduler", downloadInfo, "tryStartScheduleRetry", StringBuilderCache.release(sb));
                return;
            }
            return;
        }
        int errorCode = failedException.getErrorCode();
        if (!DownloadUtils.isInsufficientSpaceError(failedException) && !DownloadUtils.isNetworkError(failedException) && (!downloadInfo.statusInPause() || !downloadInfo.isPauseReserveOnWifi())) {
            if (!canRetryForAllowErrorCode(retryInfoObtainRetryInfo, errorCode)) {
                return;
            }
            if (Logger.debugScene(downloadInfo)) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("Allow error code, id = ");
                sb2.append(retryInfoObtainRetryInfo.id);
                sb2.append(", error code = ");
                sb2.append(errorCode);
                Logger.taskDebug("RetryScheduler", downloadInfo, "tryStartScheduleRetry", StringBuilderCache.release(sb2));
            }
        }
        retryInfoObtainRetryInfo.mNeedWifi = z;
        synchronized (this.mRetryInfoList) {
            if (!retryInfoObtainRetryInfo.mIsWaitingRetry) {
                retryInfoObtainRetryInfo.mIsWaitingRetry = true;
                this.mWaitingRetryTasksCount++;
            }
        }
        int currentRetryIntervalMs = retryInfoObtainRetryInfo.getCurrentRetryIntervalMs();
        if (Logger.debugScene(downloadInfo)) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("Id = ");
            sb3.append(retryInfoObtainRetryInfo.id);
            sb3.append(", delayTimeMills = ");
            sb3.append(currentRetryIntervalMs);
            sb3.append(", mWaitingRetryTasks = ");
            sb3.append(this.mWaitingRetryTasksCount);
            Logger.taskDebug("RetryScheduler", downloadInfo, "tryStartScheduleRetry", StringBuilderCache.release(sb3));
        }
        if (retryInfoObtainRetryInfo.useJobScheduler) {
            if (i == 0) {
                retryInfoObtainRetryInfo.resetRetryInterval();
            }
            RetryScheduler.RetryScheduleHandler retryScheduleHandler = sRetryScheduleHandler;
            if (retryScheduleHandler != null) {
                retryScheduleHandler.scheduleRetry(downloadInfo, currentRetryIntervalMs, z, i);
            }
            if (this.mIsDownloaderProcess) {
                retryInfoObtainRetryInfo.updateRetryTimeStamp(System.currentTimeMillis());
                retryInfoObtainRetryInfo.increaseRetryCount();
                retryInfoObtainRetryInfo.increaseRetryInterval();
                return;
            }
            return;
        }
        if (z) {
            return;
        }
        QmiHandler.removeMessages2(this.mHandler, downloadInfo.getId());
        this.mHandler.sendEmptyMessageDelayed(downloadInfo.getId(), currentRetryIntervalMs);
    }

    public void doSchedulerRetryInSubThread(int i, int i2, boolean z) {
        IReserveWifiStatusListener reserveWifiStatusListener;
        boolean zCanRetryWhenInsufficientSpace;
        Context context = this.mContext;
        if (context == null) {
            return;
        }
        synchronized (this.mRetryInfoList) {
            RetryInfo retryInfo = this.mRetryInfoList.get(i);
            if (retryInfo == null) {
                return;
            }
            boolean z2 = true;
            if (retryInfo.mIsWaitingRetry) {
                retryInfo.mIsWaitingRetry = false;
                int i3 = this.mWaitingRetryTasksCount - 1;
                this.mWaitingRetryTasksCount = i3;
                if (i3 < 0) {
                    this.mWaitingRetryTasksCount = 0;
                }
            }
            if (Logger.debug()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("RetryCount = ");
                sb.append(retryInfo.mRetryCount);
                sb.append(", mWaitingRetryTasksCount = ");
                sb.append(this.mWaitingRetryTasksCount);
                Logger.taskDebug("RetryScheduler", i, "doSchedulerRetryInSubThread", StringBuilderCache.release(sb));
            }
            DownloadInfo downloadInfo = Downloader.getInstance(context).getDownloadInfo(i);
            if (downloadInfo == null) {
                removeRetryInfo(i);
                return;
            }
            int realStatus = downloadInfo.getRealStatus();
            if (realStatus != -3 && realStatus != -4) {
                if (realStatus != -5) {
                    if (realStatus == -2) {
                        if (!downloadInfo.isPauseReserveOnWifi()) {
                            return;
                        }
                    } else {
                        if (realStatus == -1) {
                            if (i2 == 0) {
                                if (retryInfo.useJobScheduler) {
                                    zCanRetryWhenInsufficientSpace = false;
                                } else {
                                    return;
                                }
                            } else {
                                zCanRetryWhenInsufficientSpace = true;
                            }
                            BaseException failedException = downloadInfo.getFailedException();
                            if (zCanRetryWhenInsufficientSpace && DownloadUtils.isInsufficientSpaceError(failedException)) {
                                zCanRetryWhenInsufficientSpace = canRetryWhenInsufficientSpace(downloadInfo, failedException);
                            }
                            retryInfo.increaseRetryCount();
                            if (zCanRetryWhenInsufficientSpace) {
                                if (Logger.debug()) {
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("doSchedulerRetry: restart task, ****** id = ");
                                    sb2.append(retryInfo.id);
                                    Logger.taskDebug("RetryScheduler", i, "doSchedulerRetryInSubThread", StringBuilderCache.release(sb2));
                                }
                                retryInfo.updateRetryTimeStamp(System.currentTimeMillis());
                                if (z) {
                                    retryInfo.increaseRetryInterval();
                                }
                                downloadInfo.setRetryScheduleCount(retryInfo.mRetryCount.get());
                                if (downloadInfo.getStatus() == -1) {
                                    Downloader.getInstance(context).restart(downloadInfo.getId());
                                    return;
                                }
                                return;
                            }
                            if (z) {
                                retryInfo.increaseRetryInterval();
                            }
                            if (!downloadInfo.isOnlyWifi() && !downloadInfo.isPauseReserveOnWifi()) {
                                z2 = false;
                            }
                            tryStartScheduleRetry(downloadInfo, z2, i2);
                            return;
                        }
                        return;
                    }
                }
                if (realStatus == -2 && (reserveWifiStatusListener = Downloader.getInstance(DownloadComponentManager.getAppContext()).getReserveWifiStatusListener()) != null) {
                    reserveWifiStatusListener.onStatusChanged(downloadInfo, 4, 3);
                }
                IDownloadLaunchHandler downloadLaunchHandler = DownloadComponentManager.getDownloadLaunchHandler();
                if (downloadLaunchHandler != null) {
                    downloadLaunchHandler.onLaunchResume(Collections.singletonList(downloadInfo), 3);
                }
                removeRetryInfo(i);
                return;
            }
            removeRetryInfo(i);
        }
    }
}
