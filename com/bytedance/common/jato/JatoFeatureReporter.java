package com.bytedance.common.jato;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.concurrent.ExecutorService;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public class JatoFeatureReporter {
    public ReportCallback mCallback;
    public ExecutorService mExecutor;

    public interface ReportCallback {
        void onReport(DataItem dataItem);
    }

    public static boolean isEnabled() {
        JatoXLConfig config = JatoXL.getConfig();
        if (config == null || config.getReporter() == null) {
            return false;
        }
        return true;
    }

    public static class DataItem {
        public long duration;
        public String extra;
        public String phrase;
        public int retCode;

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("phrase:");
            sb.append(this.phrase);
            sb.append(" retCode:");
            sb.append(this.retCode);
            sb.append(" duration:");
            sb.append(this.duration);
            sb.append(" extra:");
            sb.append(this.extra);
            return StringBuilderCache.release(sb);
        }
    }

    public JatoFeatureReporter(ExecutorService executorService, ReportCallback reportCallback) {
        this.mExecutor = executorService;
        this.mCallback = reportCallback;
    }

    public static JSONObject putExtra(JSONObject jSONObject, String str, Object obj) {
        try {
            return jSONObject.put(str, obj);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.com.jat5.JatoFeatureReporter", "puex", "org/json/JSONException", ProfileManager.VERSION);
            return jSONObject;
        }
    }

    public static void reportResult(String str, int i, long j, JSONObject jSONObject) {
        JatoFeatureReporter reporter = JatoXL.getConfig().getReporter();
        if (reporter != null) {
            reporter.report(str, i, j, jSONObject);
        }
    }

    public void report(String str, int i, long j, JSONObject jSONObject) {
        if (this.mCallback != null && this.mExecutor != null) {
            final DataItem dataItem = new DataItem();
            dataItem.phrase = str;
            dataItem.retCode = i;
            dataItem.duration = j;
            dataItem.extra = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            this.mExecutor.execute(new Runnable() { // from class: com.bytedance.common.jato.JatoFeatureReporter.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    JatoFeatureReporter.this.mCallback.onReport(dataItem);
                }
            });
        }
    }
}
