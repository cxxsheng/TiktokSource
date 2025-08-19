package com.ss.android.socialbase.downloader.model;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public class DownloadTimingInfo {
    public long afterOnPrepareTime;
    public long afterOnStartTime;
    public long beforeOnEndCallbackTime;
    public long beforeOnPrepareTime;
    public long beforeOnStartTime;
    public long beforeThreadExecuteTime;
    public long buildDownloadInfoTime;
    public long callDownloadTime;
    public long doDownloadTime;
    public long endDownloadTime;
    public long threadExecuteTime;
    public long tryDownloadTime;

    public void reset() {
        this.callDownloadTime = 0L;
        this.buildDownloadInfoTime = 0L;
        this.tryDownloadTime = 0L;
        this.doDownloadTime = 0L;
        this.beforeThreadExecuteTime = 0L;
        this.threadExecuteTime = 0L;
        this.beforeOnPrepareTime = 0L;
        this.afterOnPrepareTime = 0L;
        this.beforeOnStartTime = 0L;
        this.afterOnStartTime = 0L;
        this.beforeOnEndCallbackTime = 0L;
    }

    public DownloadTimingInfo copy() {
        DownloadTimingInfo downloadTimingInfo = new DownloadTimingInfo();
        downloadTimingInfo.callDownloadTime = this.callDownloadTime;
        downloadTimingInfo.buildDownloadInfoTime = this.buildDownloadInfoTime;
        downloadTimingInfo.tryDownloadTime = this.tryDownloadTime;
        downloadTimingInfo.doDownloadTime = this.doDownloadTime;
        downloadTimingInfo.beforeThreadExecuteTime = this.beforeThreadExecuteTime;
        downloadTimingInfo.threadExecuteTime = this.threadExecuteTime;
        downloadTimingInfo.beforeOnPrepareTime = this.beforeOnPrepareTime;
        downloadTimingInfo.afterOnPrepareTime = this.afterOnPrepareTime;
        downloadTimingInfo.beforeOnStartTime = this.beforeOnStartTime;
        downloadTimingInfo.afterOnStartTime = this.afterOnStartTime;
        downloadTimingInfo.beforeOnEndCallbackTime = this.beforeOnEndCallbackTime;
        downloadTimingInfo.endDownloadTime = System.currentTimeMillis();
        return downloadTimingInfo;
    }

    public JSONObject obtainOriginStats() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("call_download", this.callDownloadTime);
            jSONObject.put("build_download_info", this.buildDownloadInfoTime);
            jSONObject.put("try_download", this.tryDownloadTime);
            jSONObject.put("do_download", this.doDownloadTime);
            jSONObject.put("before_thread_execute", this.beforeThreadExecuteTime);
            jSONObject.put("thread_execute", this.threadExecuteTime);
            jSONObject.put("before_on_prepare", this.beforeOnPrepareTime);
            jSONObject.put("after_on_prepare", this.afterOnPrepareTime);
            jSONObject.put("before_on_start", this.beforeOnStartTime);
            jSONObject.put("after_on_start", this.afterOnStartTime);
            jSONObject.put("before_on_finish", this.beforeOnEndCallbackTime);
            jSONObject.put("after_on_finish", System.currentTimeMillis());
            return jSONObject;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.soc26.dow.mo.DownloadTimingInfo", "obtainOriginStats", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return jSONObject;
        }
    }

    public JSONObject obtainDurationStats() {
        long j;
        JSONObject jSONObject = new JSONObject();
        try {
            long j2 = this.callDownloadTime;
            long j3 = 0;
            if (j2 > 0) {
                j = this.buildDownloadInfoTime - j2;
            } else {
                j = 0;
            }
            jSONObject.put("build_download_info", j);
            long j4 = this.buildDownloadInfoTime;
            if (j4 > 0) {
                j3 = this.tryDownloadTime - j4;
            }
            jSONObject.put("try_download", j3);
            jSONObject.put("do_download", this.doDownloadTime - this.tryDownloadTime);
            jSONObject.put("before_thread_execute", this.beforeThreadExecuteTime - this.doDownloadTime);
            jSONObject.put("thread_execute", this.threadExecuteTime - this.beforeThreadExecuteTime);
            jSONObject.put("before_on_prepare", this.beforeOnPrepareTime - this.threadExecuteTime);
            jSONObject.put("after_on_prepare", this.afterOnPrepareTime - this.beforeOnPrepareTime);
            jSONObject.put("before_on_start", this.beforeOnStartTime - this.afterOnPrepareTime);
            jSONObject.put("after_on_start", this.afterOnStartTime - this.beforeOnStartTime);
            jSONObject.put("before_on_finish", this.beforeOnEndCallbackTime - this.afterOnStartTime);
            jSONObject.put("after_on_finish", this.endDownloadTime - this.beforeOnEndCallbackTime);
            return jSONObject;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.soc26.dow.mo.DownloadTimingInfo", "obtainDurationStats", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return jSONObject;
        }
    }
}
