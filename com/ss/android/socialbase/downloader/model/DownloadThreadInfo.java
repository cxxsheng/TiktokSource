package com.ss.android.socialbase.downloader.model;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ThreadPoolExecutor;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public class DownloadThreadInfo {
    public Map<String, ThreadExecutorInfo> beforeDownloadThreadExecutors = new ConcurrentHashMap();
    public Map<String, ThreadExecutorInfo> afterDownloadThreadExecutors = new ConcurrentHashMap();

    public static class ThreadExecutorInfo {
        public int activeCount;
        public int corePoolSize;
        public int maximumPoolSize;
        public int queueSize;
    }

    public void reset() {
        this.beforeDownloadThreadExecutors.clear();
        this.afterDownloadThreadExecutors.clear();
    }

    public JSONObject obtainStats() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("beforeDownload", translate(this.beforeDownloadThreadExecutors));
            jSONObject.put("afterDownload", translate(this.afterDownloadThreadExecutors));
            return jSONObject;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.soc26.dow.mo.DownloadThreadInfo", "obtainStats", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return jSONObject;
        }
    }

    public DownloadThreadInfo copy() {
        DownloadThreadInfo downloadThreadInfo = new DownloadThreadInfo();
        for (Map.Entry<String, ThreadExecutorInfo> entry : this.beforeDownloadThreadExecutors.entrySet()) {
            downloadThreadInfo.beforeDownloadThreadExecutors.put(entry.getKey(), entry.getValue());
        }
        for (Map.Entry<String, ThreadExecutorInfo> entry2 : this.afterDownloadThreadExecutors.entrySet()) {
            downloadThreadInfo.afterDownloadThreadExecutors.put(entry2.getKey(), entry2.getValue());
        }
        return downloadThreadInfo;
    }

    public static ThreadExecutorInfo parse(ExecutorService executorService) {
        ThreadExecutorInfo threadExecutorInfo = new ThreadExecutorInfo();
        if (executorService != null && (executorService instanceof ThreadPoolExecutor)) {
            ThreadPoolExecutor threadPoolExecutor = (ThreadPoolExecutor) executorService;
            threadExecutorInfo.activeCount = threadPoolExecutor.getActiveCount();
            threadExecutorInfo.corePoolSize = threadPoolExecutor.getCorePoolSize();
            threadExecutorInfo.maximumPoolSize = threadPoolExecutor.getMaximumPoolSize();
            threadExecutorInfo.queueSize = threadPoolExecutor.getQueue().size();
        }
        return threadExecutorInfo;
    }

    private JSONObject translate(Map<String, ThreadExecutorInfo> map) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry<String, ThreadExecutorInfo> entry : map.entrySet()) {
            ThreadExecutorInfo value = entry.getValue();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("active", value.activeCount);
            jSONObject2.put("core", value.corePoolSize);
            jSONObject2.put("max", value.maximumPoolSize);
            jSONObject2.put("queue", value.queueSize);
            jSONObject.put(entry.getKey(), jSONObject2);
        }
        return jSONObject;
    }
}
