package com.ss.android.socialbase.downloader.core.module.pcdn;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.socialbase.downloader.core.DownloadSingleResponseHandler;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.socialbase.downloader.network.AbsDownloadHttpConnection;
import com.ss.android.socialbase.downloader.network.IDownloadHttpConnection;
import java.util.LinkedHashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public class PCDNStats {
    public long mCdnDur;
    public long mCdnSize;
    public long mCdnStartTime;
    public int mChunkRetryCount;
    public DownloadInfo mDownloadInfo;
    public long mPcdnDur;
    public long mPcdnSize;
    public long mPcdnStartTime;
    public Map<String, UrlStats> mUrlStats = new LinkedHashMap();
    public int mCdnConcurrentCount = 0;
    public int mPcdnConcurrentCount = 0;

    public void collectPCDNStats() {
        synchronized (this) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("bus_id", this.mDownloadInfo.getMonitorScene());
                jSONObject.put("pcdn_size", this.mPcdnSize);
                jSONObject.put("pcdn_dur", this.mPcdnDur);
                jSONObject.put("cdn_size", this.mCdnSize);
                jSONObject.put("cdn_dur", this.mCdnDur);
                jSONObject.put("retry_times_max", this.mChunkRetryCount);
                JSONArray jSONArray = new JSONArray();
                for (Map.Entry<String, UrlStats> entry : this.mUrlStats.entrySet()) {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("url", entry.getKey());
                    UrlStats value = entry.getValue();
                    jSONObject2.put("is_pcdn", value.mIsPcdn);
                    jSONObject2.put("code", value.mCode);
                    jSONObject2.put("size", value.mSize);
                    jSONObject2.put("duration", value.mDuration);
                    jSONObject2.put("protocol", value.mProtocol);
                    jSONObject2.put("ttfb", value.mTtfb);
                    jSONObject2.put("err", value.mErr);
                    jSONArray.put(jSONObject2);
                }
                jSONObject.put("urls", jSONArray);
                this.mDownloadInfo.setPcdnStats(jSONObject);
            } finally {
            }
        }
    }

    public class UrlStats {
        public int mCode;
        public int mConcurrentCount;
        public long mDuration;
        public String mErr;
        public boolean mIsPcdn;
        public int mProtocol;
        public long mSize;
        public long mStartTime;
        public int mTtfb;

        public UrlStats() {
        }
    }

    private void afterTotalStats(boolean z) {
        if (z) {
            if (this.mPcdnStartTime <= 0) {
                this.mPcdnStartTime = System.currentTimeMillis();
            }
            this.mPcdnConcurrentCount++;
        } else {
            if (this.mCdnStartTime <= 0) {
                this.mCdnStartTime = System.currentTimeMillis();
            }
            this.mCdnConcurrentCount++;
        }
    }

    public void beforeDownload(String str, boolean z) {
        synchronized (this) {
            beforeUrlStats(str, z);
            afterTotalStats(z);
        }
    }

    public PCDNStats(DownloadInfo downloadInfo, int i) {
        this.mDownloadInfo = downloadInfo;
        downloadInfo.setPcdnStats(null);
        this.mChunkRetryCount = i;
    }

    private void beforeUrlStats(String str, boolean z) {
        UrlStats urlStats = this.mUrlStats.get(str);
        if (urlStats == null) {
            urlStats = new UrlStats();
            urlStats.mIsPcdn = z;
        }
        if (urlStats.mStartTime <= 0) {
            urlStats.mStartTime = System.currentTimeMillis();
        }
        urlStats.mConcurrentCount++;
        this.mUrlStats.put(str, urlStats);
    }

    private void afterTotalStats(long j, boolean z, long j2) {
        if (z) {
            int i = this.mPcdnConcurrentCount - 1;
            this.mPcdnConcurrentCount = i;
            this.mPcdnSize += j2;
            this.mPcdnDur += j - this.mPcdnStartTime;
            if (i == 0) {
                this.mPcdnStartTime = 0L;
                return;
            } else {
                this.mPcdnStartTime = j;
                return;
            }
        }
        int i2 = this.mCdnConcurrentCount - 1;
        this.mCdnConcurrentCount = i2;
        this.mCdnSize += j2;
        this.mCdnDur += j - this.mCdnStartTime;
        if (i2 == 0) {
            this.mCdnStartTime = 0L;
        } else {
            this.mCdnStartTime = j;
        }
    }

    private void afterUrlStats(long j, String str, IDownloadHttpConnection iDownloadHttpConnection, Throwable th, boolean z, long j2) {
        UrlStats urlStats = this.mUrlStats.get(str);
        if (urlStats.mProtocol == 0 && iDownloadHttpConnection != null && (iDownloadHttpConnection instanceof AbsDownloadHttpConnection)) {
            AbsDownloadHttpConnection absDownloadHttpConnection = (AbsDownloadHttpConnection) iDownloadHttpConnection;
            if (!absDownloadHttpConnection.isOkhttp()) {
                urlStats.mProtocol = 4;
                String requestLog = absDownloadHttpConnection.getRequestLog();
                if (!TextUtils.isEmpty(requestLog)) {
                    try {
                        JSONObject jSONObject = new JSONObject(requestLog);
                        urlStats.mProtocol = jSONObject.optJSONObject("response").optInt("connection_info");
                        urlStats.mTtfb = jSONObject.optJSONObject("timing").optJSONObject("detailed_duration").optInt("ttfb");
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.s.a.soc26.dow.co.mod.pcdn.PCDNStats", "afterUrlStats", "java/lang/Throwable", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th2);
                    }
                }
            } else {
                urlStats.mProtocol = 1;
            }
        }
        if (th != null && !z) {
            if (th instanceof BaseException) {
                urlStats.mCode = ((BaseException) th).getErrorCode();
            } else {
                urlStats.mCode = 1000;
            }
            urlStats.mErr = th.toString();
        } else if (iDownloadHttpConnection != null) {
            try {
                urlStats.mCode = iDownloadHttpConnection.getResponseCode();
                urlStats.mErr = "";
            } catch (Throwable th3) {
                CatcherTrace.reportThrowable(th3, "c.s.a.soc26.dow.co.mod.pcdn.PCDNStats", "afterUrlStats", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th3);
            }
        }
        int i = urlStats.mConcurrentCount - 1;
        urlStats.mConcurrentCount = i;
        urlStats.mDuration += j - urlStats.mStartTime;
        if (i == 0) {
            urlStats.mStartTime = 0L;
        } else {
            urlStats.mStartTime = j;
        }
        urlStats.mSize += j2;
        this.mUrlStats.put(str, urlStats);
    }

    public void afterDownload(String str, long j, boolean z, boolean z2, IDownloadHttpConnection iDownloadHttpConnection, DownloadSingleResponseHandler downloadSingleResponseHandler, Throwable th) {
        long curOffset;
        synchronized (this) {
            if (downloadSingleResponseHandler == null) {
                curOffset = 0;
            } else {
                curOffset = downloadSingleResponseHandler.getCurOffset() - j;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            afterUrlStats(jCurrentTimeMillis, str, iDownloadHttpConnection, th, z2, curOffset);
            afterTotalStats(jCurrentTimeMillis, z, curOffset);
        }
    }
}
