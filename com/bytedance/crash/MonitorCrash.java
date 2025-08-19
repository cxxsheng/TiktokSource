package com.bytedance.crash;

import X.C1264410ito;
import X.C1264590iu6;
import X.C1265510iva;
import android.content.Context;
import com.bytedance.crash.monitor.MonitorManager;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public class MonitorCrash {
    public final Config mConfig = new Config(this);
    public final C1265510iva mCrashListener;

    public Config config() {
        return this.mConfig;
    }

    public C1264590iu6 getUserDataCenter() {
        return this.mCrashListener.getUserDataCenter();
    }

    public class Config {
        public final MonitorCrash mMonitorCrash;

        public Config setChannel(String str) {
            this.mMonitorCrash.setChannel(str);
            return this;
        }

        public Config setDeviceId(String str) {
            this.mMonitorCrash.setDeviceId(str);
            return this;
        }

        public Config setPackageName(String str) {
            this.mMonitorCrash.setPackageName(str);
            return this;
        }

        public Config setSoList(String[] strArr) {
            this.mMonitorCrash.setSoList(strArr);
            return this;
        }

        public Config setUID(long j) {
            this.mMonitorCrash.setUserId(j);
            return this;
        }

        public Config(MonitorCrash monitorCrash) {
            this.mMonitorCrash = monitorCrash;
        }
    }

    public void setChannel(String str) {
        this.mCrashListener.setChannel(str);
    }

    public void setDeviceId(String str) {
        this.mCrashListener.setDeviceId(str);
    }

    public void setUserId(long j) {
        this.mCrashListener.setUserId(j);
    }

    public MonitorCrash(C1265510iva c1265510iva) {
        this.mCrashListener = c1265510iva;
    }

    public void setPackageName(String str) {
        C1265510iva c1265510iva = this.mCrashListener;
        if (c1265510iva instanceof C1264410ito) {
            c1265510iva.getClass();
        }
    }

    public void setSoList(String[] strArr) {
        C1265510iva c1265510iva = this.mCrashListener;
        if (c1265510iva instanceof C1264410ito) {
            c1265510iva.getClass();
        }
    }

    public void reportCustomErr(String str, Throwable th) {
        this.mCrashListener.reportEnsure(str, th);
    }

    public void reportCustomErr(String str, String str2, Throwable th) {
        this.mCrashListener.reportEnsure(str, th);
    }

    public static MonitorCrash init(Context context, String str, long j, String str2) {
        return initApp(context, str, j, str2);
    }

    public void reportEvent(String str, int i, JSONObject jSONObject, JSONObject jSONObject2) {
        this.mCrashListener.reportEvent(str, i, jSONObject, jSONObject2);
    }

    public static MonitorCrash initApp(Context context, String str, long j, String str2) {
        return new MonitorCrash(MonitorManager.createAppMonitor(context, str, str2, j));
    }

    public static MonitorCrash initSDK(Context context, String str, long j, String str2, String str3) {
        return initSDK(context, str, j, str2, str3, null);
    }

    public static MonitorCrash initSDK(Context context, String str, long j, String str2, String str3, String[] strArr) {
        return new MonitorCrash(MonitorManager.createSdkMonitor(context, str, str2, j, new String[]{str3}, strArr));
    }
}
