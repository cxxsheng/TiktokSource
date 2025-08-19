package com.ss.android.socialbase.downloader.downloader;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.logger.Logger;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.socialbase.downloader.setting.DownloadSetting;
import com.ss.android.socialbase.downloader.utils.DownloadUtils;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public class NetworkRetryStrategy {
    public int mCurrentPeriodRetryCount;
    public int mCurrentRetryCount;
    public int mCurrentRetryResetCount;
    public long mCurrentRetryTime;
    public boolean mEnabled;
    public int mPeriodRetryCountLimit;
    public int mRetryCountLimit;
    public long mRetryPeriodTime;
    public int mRetryResetCountLimit;
    public int mTotalRetryCount;
    public List<Long> delayIntervalMs = new ArrayList();
    public int mDownloadId = 0;

    public int getTotalRetryCount() {
        return this.mTotalRetryCount;
    }

    private boolean resetLimit() {
        int i = this.mRetryResetCountLimit;
        if (i <= 0 || this.mCurrentRetryResetCount < i) {
            return false;
        }
        if (Logger.debug()) {
            int i2 = this.mDownloadId;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("CurrentRetryResetCount:");
            sb.append(this.mCurrentRetryResetCount);
            sb.append(" retryResetCountLimit:");
            sb.append(this.mRetryResetCountLimit);
            Logger.taskDebug("NetworkRetryStrategy", i2, "resetLimit", StringBuilderCache.release(sb));
            return true;
        }
        return true;
    }

    public void reset() {
        if (resetLimit()) {
            this.mEnabled = false;
            return;
        }
        if (Logger.debug()) {
            Logger.taskDebug("NetworkRetryStrategy", this.mDownloadId, "reset", "Reset currentRetryResetCount");
        }
        this.mCurrentRetryResetCount++;
        this.mCurrentRetryCount = 0;
    }

    private void delay() {
        long jLongValue;
        if (this.delayIntervalMs.isEmpty()) {
            return;
        }
        try {
            if (this.mCurrentRetryCount >= this.delayIntervalMs.size()) {
                jLongValue = this.delayIntervalMs.get(r1.size() - 1).longValue();
            } else {
                jLongValue = this.delayIntervalMs.get(this.mCurrentRetryCount).longValue();
            }
            if (Logger.debug()) {
                int i = this.mDownloadId;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Sleep:");
                sb.append(jLongValue);
                Logger.taskDebug("NetworkRetryStrategy", i, "delay", StringBuilderCache.release(sb));
            }
            Thread.sleep(jLongValue);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.soc26.dow.dow.NetworkRetryStrategy", "delay", "java/lang/Throwable", ProfileManager.VERSION);
            int i2 = this.mDownloadId;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Error:");
            sb2.append(th.toString());
            Logger.taskError("NetworkRetryStrategy", i2, "delay", StringBuilderCache.release(sb2));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    private boolean retryLimit() {
        if (this.mRetryPeriodTime > 0 && this.mPeriodRetryCountLimit > 0) {
            if (this.mCurrentRetryTime == 0) {
                this.mCurrentRetryTime = System.currentTimeMillis();
                return false;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis - this.mCurrentRetryTime < this.mRetryPeriodTime) {
                if (this.mCurrentPeriodRetryCount <= this.mPeriodRetryCountLimit) {
                    return false;
                }
                if (Logger.debug()) {
                    int i = this.mDownloadId;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("CurrentPeriodRetryCount:");
                    sb.append(this.mCurrentPeriodRetryCount);
                    sb.append(" periodRetryCountLimit:");
                    sb.append(this.mPeriodRetryCountLimit);
                    sb.append(" currentRetryPeriodTime:");
                    sb.append(jCurrentTimeMillis - this.mCurrentRetryTime);
                    sb.append(" retryPeriodTime:");
                    sb.append(this.mRetryPeriodTime);
                    Logger.taskDebug("NetworkRetryStrategy", i, "retryLimit", StringBuilderCache.release(sb));
                    return true;
                }
                return true;
            }
            this.mCurrentRetryTime = System.currentTimeMillis();
            this.mCurrentPeriodRetryCount = 0;
        }
        return false;
    }

    public void doRetry() {
        if (!this.mEnabled) {
            return;
        }
        delay();
        this.mCurrentRetryCount++;
        this.mCurrentPeriodRetryCount++;
        this.mTotalRetryCount++;
        if (Logger.debug()) {
            int i = this.mDownloadId;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("CurrentRetryCount:");
            sb.append(this.mCurrentRetryCount);
            sb.append(" currentPeriodRetryCount:");
            sb.append(this.mCurrentPeriodRetryCount);
            sb.append(" totalRetryCount:");
            sb.append(this.mTotalRetryCount);
            Logger.taskDebug("NetworkRetryStrategy", i, "doRetry", StringBuilderCache.release(sb));
        }
    }

    private void initInternal(DownloadInfo downloadInfo) {
        JSONObject jSONObjectOptJSONObject;
        if (downloadInfo != null) {
            int id = downloadInfo.getId();
            this.mDownloadId = id;
            jSONObjectOptJSONObject = DownloadSetting.obtain(id).optJSONObject("retry_strategy");
        } else {
            jSONObjectOptJSONObject = DownloadSetting.obtainGlobal().optJSONObject("retry_strategy");
        }
        if (jSONObjectOptJSONObject == null) {
            return;
        }
        int iOptInt = jSONObjectOptJSONObject.optInt("retry_count");
        if (iOptInt > 0) {
            this.mRetryCountLimit = iOptInt;
        }
        JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("delay_interval_ms");
        if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                long jOptLong = jSONArrayOptJSONArray.optLong(i);
                if (jOptLong > 0) {
                    this.delayIntervalMs.add(Long.valueOf(jOptLong));
                }
            }
        }
        long jOptLong2 = jSONObjectOptJSONObject.optLong("retry_period_ms");
        if (jOptLong2 > 0) {
            this.mRetryPeriodTime = jOptLong2;
        }
        int iOptInt2 = jSONObjectOptJSONObject.optInt("retry_count_limit_period");
        if (iOptInt2 > 0) {
            this.mPeriodRetryCountLimit = iOptInt2;
        }
        int iOptInt3 = jSONObjectOptJSONObject.optInt("retry_reset_count_limit");
        if (iOptInt3 > 0) {
            this.mRetryResetCountLimit = iOptInt3;
        }
        if (this.mRetryCountLimit > 0 && this.mRetryResetCountLimit > 0) {
            this.mEnabled = true;
        }
    }

    public boolean canRetry(BaseException baseException) {
        if (baseException != null && this.mEnabled) {
            if (Logger.debug()) {
                int i = this.mDownloadId;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("CurrentRetryCount:");
                sb.append(this.mCurrentRetryCount);
                sb.append(" retryCountLimit:");
                sb.append(this.mRetryCountLimit);
                sb.append(" error:");
                sb.append(baseException.getErrorCode());
                Logger.taskDebug("NetworkRetryStrategy", i, "canRetry", StringBuilderCache.release(sb));
            }
            if (retryLimit()) {
                this.mEnabled = false;
                return false;
            }
            if (this.mCurrentRetryCount >= this.mRetryCountLimit || !DownloadUtils.isNetworkError(baseException)) {
                return false;
            }
            return true;
        }
        if (Logger.debug()) {
            int i2 = this.mDownloadId;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Enabled: ");
            sb2.append(this.mEnabled);
            Logger.taskDebug("NetworkRetryStrategy", i2, "canRetry", StringBuilderCache.release(sb2));
        }
        return false;
    }

    public NetworkRetryStrategy(DownloadInfo downloadInfo) {
        try {
            initInternal(downloadInfo);
        } catch (Throwable th) {
            try {
                CatcherTrace.reportThrowable(th, "c.s.a.soc26.dow.dow.NetworkRetryStrategy", "<i", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                int i = this.mDownloadId;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Init Error");
                sb.append(th.toString());
                Logger.taskError("NetworkRetryStrategy", i, "NetworkRetryStrategy", StringBuilderCache.release(sb));
                if (!Logger.debugScene(downloadInfo)) {
                }
            } finally {
                if (Logger.debugScene(downloadInfo)) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("Init retryCountLimit:");
                    sb2.append(this.mRetryCountLimit);
                    sb2.append(" delayIntervalMs:");
                    sb2.append(this.delayIntervalMs.toString());
                    sb2.append(" retryPeriodTime:");
                    sb2.append(this.mRetryPeriodTime);
                    sb2.append(" periodRetryCountLimit:");
                    sb2.append(this.mPeriodRetryCountLimit);
                    sb2.append(" retryResetCountLimit:");
                    sb2.append(this.mRetryResetCountLimit);
                    Logger.taskDebug("NetworkRetryStrategy", downloadInfo, "NetworkRetryStrategy", StringBuilderCache.release(sb2));
                }
            }
        }
    }
}
