package com.huawei.hms.framework.common.hianalytics;

import android.content.Context;
import android.provider.Settings;
import com.huawei.hianalytics.process.HiAnalyticsInstance;
import com.huawei.hianalytics.process.HiAnalyticsManager;
import com.huawei.hms.framework.common.ContextHolder;
import com.huawei.hms.framework.common.ExecutorsUtils;
import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.framework.common.StringUtils;
import com.huawei.hms.support.hianalytics.HiAnalyticsUtils;
import com.huawei.hms.utils.HMSBIInitializer;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;

/* loaded from: classes3.dex */
public class HianalyticsHelper {
    public static volatile HianalyticsHelper instance;
    public HiAnalyticsInstance defaultInstance;
    public HiAnalyticsInstance hInstance;
    public boolean hasHMSBI;
    public boolean hasHianalytics;
    public boolean isEnablePrivacyPolicy;
    public String haTag = "hms_hwid";
    public ExecutorService reportExecutor = ExecutorsUtils.newSingleThreadExecutor("report_ha");

    public ExecutorService getReportExecutor() {
        return this.reportExecutor;
    }

    public static class HianalyticsRunnable implements Runnable {
        public CallbackRunnable _d_p;
        public final HianalyticsBaseData data;
        public final String event;

        @Override // java.lang.Runnable
        public void run() {
            HianalyticsHelper.getInstance().onEvent(this.data.get(), this.event);
        }

        public HianalyticsRunnable(HianalyticsBaseData hianalyticsBaseData, String str) {
            this.data = hianalyticsBaseData;
            this.event = str;
        }
    }

    public static HianalyticsHelper getInstance() {
        if (instance == null) {
            synchronized (HianalyticsHelper.class) {
                if (instance == null) {
                    instance = new HianalyticsHelper();
                }
            }
        }
        return instance;
    }

    private boolean isHianalyticsOk() {
        if (HiAnalyticsManager.getInitFlag("_default_config_tag")) {
            if (this.defaultInstance == null) {
                this.defaultInstance = HiAnalyticsManager.getInstanceByTag("_default_config_tag");
            }
            if (this.defaultInstance != null) {
                return true;
            }
            return false;
        }
        if (this.hInstance == null) {
            this.hInstance = HiAnalyticsManager.getInstanceByTag(this.haTag);
        }
        if (this.hInstance != null) {
            return true;
        }
        return false;
    }

    public HianalyticsHelper() {
        try {
            HiAnalyticsManager.getInitFlag("_default_config_tag");
            this.hasHianalytics = true;
        } catch (Throwable unused) {
            Logger.i("HianalyticsHelper", "Hianalytics sdk not found");
            this.hasHianalytics = false;
        }
        if (!this.hasHianalytics) {
            tryHMSBIInit(ContextHolder.getAppContext());
        }
        Logger.v("HianalyticsHelper", "this time the ha %s, mini %s", Boolean.valueOf(this.hasHianalytics), Boolean.valueOf(this.hasHMSBI));
    }

    public void enablePrivacyPolicy(boolean z) {
        this.isEnablePrivacyPolicy = z;
    }

    public void setHaTag(String str) {
        this.haTag = str;
    }

    public void onEvent(LinkedHashMap<String, String> linkedHashMap) {
        onEvent(linkedHashMap, "url_request");
    }

    public boolean isEnableReport(Context context) {
        if (this.hasHMSBI) {
            return true;
        }
        if (!this.hasHianalytics) {
            return false;
        }
        return isEnableReportNoSeed(context);
    }

    private void tryHMSBIInit(Context context) {
        if (context == null) {
            Logger.i("HianalyticsHelper", "the appContext hasn't init");
            return;
        }
        try {
            HMSBIInitializer.getInstance(context).initBI();
            this.hasHMSBI = true;
        } catch (NoClassDefFoundError unused) {
            Logger.w("HianalyticsHelper", "maybe you need add base sdk!");
        } catch (Throwable unused2) {
            Logger.w("HianalyticsHelper", "the hms base has other error!");
        }
    }

    public boolean isEnableReportNoSeed(Context context) {
        if (this.hasHMSBI) {
            return true;
        }
        if (!this.hasHianalytics) {
            Logger.i("HianalyticsHelper", "Hianalytics sdk need to be initialized");
            return false;
        }
        if (context == null) {
            Logger.i("HianalyticsHelper", "HianalyticsHelper context can't be null");
            return false;
        }
        if (this.isEnablePrivacyPolicy) {
            return isHianalyticsOk();
        }
        try {
            if (Settings.Secure.getInt(context.getContentResolver(), "user_experience_involved", -1) == 1) {
                return isHianalyticsOk();
            }
        } catch (IllegalStateException unused) {
            Logger.w("HianalyticsHelper", "the setting has illegalStateException");
        } catch (Throwable unused2) {
            Logger.w("HianalyticsHelper", "the setting has other error");
        }
        Logger.i("HianalyticsHelper", "user experience involved needs to be opened");
        return false;
    }

    public void onEvent(LinkedHashMap<String, String> linkedHashMap, String str) {
        onEvent(linkedHashMap, str, 1);
    }

    public void executeReportHa(HianalyticsBaseData hianalyticsBaseData, String str) {
        getReportExecutor().execute(new HianalyticsRunnable(hianalyticsBaseData, str));
    }

    public void reportException(final Throwable th, final String str) {
        if (!getInstance().isEnableReport(ContextHolder.getAppContext())) {
            return;
        }
        final String name = Thread.currentThread().getName();
        try {
            this.reportExecutor.submit(new Runnable() { // from class: com.huawei.hms.framework.common.hianalytics.HianalyticsHelper.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    CrashHianalyticsData crashHianalyticsData = new CrashHianalyticsData();
                    crashHianalyticsData.put("sdk_version", "5.0.10.302");
                    crashHianalyticsData.put("crash_type", BgAudioManagerClient.API_CALLBACK_EXCEPTION);
                    crashHianalyticsData.put("thread_name", name);
                    crashHianalyticsData.put("exception_name", th.getClass().getName());
                    crashHianalyticsData.put("message", StringUtils.anonymizeMessage(th.getMessage()));
                    crashHianalyticsData.put("stack_trace", StringUtils.getTraceInfo(th));
                    HianalyticsHelper.getInstance().onEvent(crashHianalyticsData.get(), str);
                }
            });
        } catch (RejectedExecutionException unused) {
            Logger.i("HianalyticsHelper", "reportException error RejectedExecutionException");
        } catch (Exception unused2) {
            Logger.i("HianalyticsHelper", "reportException error!", th);
        }
    }

    public void onEvent(LinkedHashMap<String, String> linkedHashMap, String str, int i) {
        HiAnalyticsInstance hiAnalyticsInstance;
        if (this.hasHMSBI) {
            onNewEvent(ContextHolder.getAppContext(), str, linkedHashMap, i);
        } else if (i == 0) {
            Logger.v("HianalyticsHelper", "the base sdk isn't exsit, and reportType is %s", Integer.valueOf(i));
            return;
        }
        if (!this.hasHianalytics || linkedHashMap == null) {
            return;
        }
        Logger.v("HianalyticsHelper", "data = %s", linkedHashMap);
        if (HiAnalyticsManager.getInitFlag("_default_config_tag") && (hiAnalyticsInstance = this.defaultInstance) != null) {
            hiAnalyticsInstance.onEvent(1, str, linkedHashMap);
            return;
        }
        HiAnalyticsInstance hiAnalyticsInstance2 = this.hInstance;
        if (hiAnalyticsInstance2 != null) {
            hiAnalyticsInstance2.onEvent(1, str, linkedHashMap);
        } else {
            Logger.e("HianalyticsHelper", "the ha has error,has init but is null!");
        }
    }

    public void reportData(Context context, LinkedHashMap<String, String> linkedHashMap, String str, int i) {
        if (!isEnableReportNoSeed(context)) {
            return;
        }
        onEvent(linkedHashMap, str, i);
    }

    private void onNewEvent(Context context, String str, Map map, int i) {
        if (context != null && map != null) {
            Logger.v("HianalyticsHelper", "data = %s", map);
            try {
                HiAnalyticsUtils.getInstance().onNewEvent(context, str, map, i);
            } catch (NoSuchMethodError unused) {
                Logger.w("HianalyticsHelper", "may be you need upgrade stats sdk");
            } catch (Throwable unused2) {
                Logger.i("HianalyticsHelper", "the stats has other error,pls check it");
            }
        }
    }
}
