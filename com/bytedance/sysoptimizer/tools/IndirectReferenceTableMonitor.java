package com.bytedance.sysoptimizer.tools;

import X.C1278600jGh;
import android.content.Context;
import android.os.Build;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.shadowhook.ShadowHook;
import com.bytedance.sysoptimizer.SysOptimizer;

/* loaded from: classes21.dex */
public class IndirectReferenceTableMonitor {
    public static boolean sOptimized;

    /* loaded from: classes50.dex */
    public static class Config {
        public int cap;
        public RefConfig globalConfig;
        public RefConfig weakGlobalConfig;

        public static final class Builder {
            public final Config config = new Config();

            public Config getConfig() {
                return this.config;
            }

            public Builder setCapability(int i) {
                this.config.cap = i;
                return this;
            }

            public Builder setGlobalConfig(RefConfig refConfig) {
                this.config.globalConfig = refConfig;
                return this;
            }

            public Builder setWeakGlobalConfig(RefConfig refConfig) {
                this.config.weakGlobalConfig = refConfig;
                return this;
            }
        }

        public Config() {
        }

        public boolean isValid() {
            int i = this.cap;
            if ((i & 1) != 0) {
                if (this.globalConfig == null) {
                    return false;
                }
                return true;
            }
            if ((i & 2) == 0 || this.weakGlobalConfig == null) {
                return false;
            }
            return true;
        }

        public static class RefConfig {
            public final int crashCount;
            public final int crawlStackCount;
            public final int maxStackDump;

            public RefConfig(int i, int i2, int i3) {
                this.crashCount = i;
                this.crawlStackCount = i2;
                this.maxStackDump = i3;
            }
        }
    }

    public static native void changeConfig0(Config config);

    public static native int dump2file(String str);

    public static native int getReferenceCount(int i);

    public static native void mockLeak();

    public static native void monitor(Config config, int i);

    public static native boolean startMonitor(int i, int i2);

    public static void ThrowCustomException() {
        throw new RuntimeException("Leak IndirectReferenceTable");
    }

    public static String getJavaStackTrace() {
        StackTraceElement[] stackTrace = new Throwable().getStackTrace();
        if (stackTrace.length > 1) {
            StringBuilder sb = new StringBuilder();
            for (int i = 1; i < stackTrace.length; i++) {
                sb.append(stackTrace[i].toString());
                sb.append("\n");
            }
            return sb.toString();
        }
        return "";
    }

    public static void changeConfig(Config config) {
        if (config != null && config.isValid()) {
            changeConfig0(config);
        }
    }

    public static void e(String str, String str2) {
        if (str2.length() <= 3072) {
            return;
        }
        while (str2.length() > 3072) {
            str2 = str2.replace(str2.substring(0, 3072), "");
        }
    }

    public static synchronized void monitor(Context context, Config config) {
        if (!sOptimized && config != null && config.isValid()) {
            if (SysOptimizer.loadOptimizerLibrary(context)) {
                C1278600jGh c1278600jGh = new C1278600jGh();
                c1278600jGh.LIZIZ(ShadowHook.Mode.SHARED);
                c1278600jGh.LIZIZ = true;
                ShadowHook.init(c1278600jGh.LIZ());
                try {
                    monitor(config, Build.VERSION.SDK_INT);
                    sOptimized = true;
                } catch (NoSuchMethodError e) {
                    CatcherTrace.reportThrowable(e, "c.b.sys2.t.IndirectReferenceTableMonitor", "mo", "java/lang/NoSuchMethodError", ProfileManager.VERSION);
                } catch (UnsatisfiedLinkError e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.sys2.t.IndirectReferenceTableMonitor", "mo", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
                }
            }
        }
    }
}
