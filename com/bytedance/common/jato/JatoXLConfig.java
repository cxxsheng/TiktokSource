package com.bytedance.common.jato;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.jato.JatoFeatureReporter;
import com.bytedance.common.jato.logcut.LogCut;
import java.io.File;
import java.util.concurrent.ExecutorService;

/* loaded from: classes21.dex */
public class JatoXLConfig {
    public long mBlockInterval;
    public Context mContext;
    public boolean mEnabledThreadPrioProtect;
    public ExecutorService mExecuteService;
    public boolean mIsAddref;
    public boolean mIsDebug;
    public boolean mIsEnabledDalvikGcBlocker;
    public boolean mIsSupportApex;
    public int mLogCutType;
    public JatoListener mMonitor;
    public int mPriority;
    public JatoFeatureReporter mReporter;
    public boolean mResetForNewThread;
    public boolean mUseByteHook;
    public boolean mUseInterpreterBridge;
    public boolean mUseJitBlock;
    public boolean mUseLogCut;
    public boolean mUseSoLoad;
    public static int LOGCUT_NATIVE_LOG = LogCut.LOGCUT_NATIVE_LOG;
    public static int LOGCUT_JNI_LOG = LogCut.LOGCUT_JNI_LOG;
    public static int LOGCUT_ALL_LOG = LogCut.LOGCUT_ALL_LOG;
    public int mPrioVersion = 1;
    public boolean mIsEnabledArtGcBlocker = true;
    public int mMaxGcBlockTime = 3000;
    public int mGcHeapLimit = -1;
    public boolean isEnabledCpuSetFeature = true;

    public int getGcHeapLimit() {
        return this.mGcHeapLimit;
    }

    public boolean getIsSupportApex() {
        return this.mIsSupportApex;
    }

    public int getMaxGcBlockTimeout() {
        return this.mMaxGcBlockTime;
    }

    public JatoFeatureReporter getReporter() {
        return this.mReporter;
    }

    public boolean isDebug() {
        return this.mIsDebug;
    }

    public boolean isEnabledArtGcBlocker() {
        return this.mIsEnabledArtGcBlocker;
    }

    public boolean isEnabledDalvikGcBlocker() {
        return this.mIsEnabledDalvikGcBlocker;
    }

    public File getCacheDir() {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(this.mContext);
    }

    public static class Builder {
        public final JatoXLConfig mJatoXLConfig = new JatoXLConfig();

        private boolean checkInit() {
            JatoXLConfig jatoXLConfig = this.mJatoXLConfig;
            if (jatoXLConfig.mExecuteService == null || jatoXLConfig.mContext == null) {
                return false;
            }
            return true;
        }

        public JatoXLConfig build() {
            if (checkInit()) {
                return this.mJatoXLConfig;
            }
            return null;
        }

        public Builder setContext(Context context) {
            this.mJatoXLConfig.mContext = context;
            return this;
        }

        public Builder setExecutor(ExecutorService executorService) {
            this.mJatoXLConfig.mExecuteService = executorService;
            return this;
        }

        public Builder setGcHeapLimit(int i) {
            if (i > 0) {
                this.mJatoXLConfig.mGcHeapLimit = i;
            }
            return this;
        }

        public Builder setIsCpusetEnabled(boolean z) {
            this.mJatoXLConfig.isEnabledCpuSetFeature = z;
            return this;
        }

        public Builder setIsDebug(boolean z) {
            this.mJatoXLConfig.mIsDebug = z;
            return this;
        }

        public Builder setIsSupportApex(boolean z) {
            this.mJatoXLConfig.mIsSupportApex = z;
            return this;
        }

        public Builder setJitBlockInterval(long j) {
            this.mJatoXLConfig.mBlockInterval = j;
            return this;
        }

        public Builder setJitThreadPriority(int i) {
            this.mJatoXLConfig.mPriority = i;
            return this;
        }

        public Builder setLogCutType(int i) {
            this.mJatoXLConfig.mLogCutType = i;
            return this;
        }

        public Builder setMaxGcBlockTimeout(int i) {
            if (i >= 0) {
                this.mJatoXLConfig.mMaxGcBlockTime = i;
            }
            return this;
        }

        public Builder setMonitor(JatoListener jatoListener) {
            this.mJatoXLConfig.mMonitor = jatoListener;
            return this;
        }

        public Builder setUseInterpreterBridge(boolean z) {
            this.mJatoXLConfig.mUseInterpreterBridge = z;
            return this;
        }

        public Builder setUseJitBlock(boolean z) {
            this.mJatoXLConfig.mUseJitBlock = z;
            return this;
        }

        public Builder setUseJitBlockAddGlobalRef(boolean z) {
            this.mJatoXLConfig.mIsAddref = z;
            return this;
        }

        public Builder setUseLogCut(boolean z) {
            this.mJatoXLConfig.mUseLogCut = z;
            return this;
        }

        public Builder setUseSoLoad(boolean z) {
            this.mJatoXLConfig.mUseSoLoad = z;
            return this;
        }

        public Builder setIsGcBlockerEnabled(boolean z, boolean z2) {
            JatoXLConfig jatoXLConfig = this.mJatoXLConfig;
            jatoXLConfig.mIsEnabledDalvikGcBlocker = z;
            jatoXLConfig.mIsEnabledArtGcBlocker = z2;
            return this;
        }

        public Builder setEnabledJatoReporter(boolean z, JatoFeatureReporter.ReportCallback reportCallback) {
            if (z) {
                JatoXLConfig jatoXLConfig = this.mJatoXLConfig;
                jatoXLConfig.mReporter = new JatoFeatureReporter(jatoXLConfig.mExecuteService, reportCallback);
            }
            return this;
        }

        public Builder setPrioManagerVersion(int i, boolean z, boolean z2) {
            JatoXLConfig jatoXLConfig = this.mJatoXLConfig;
            jatoXLConfig.mPrioVersion = i;
            jatoXLConfig.mResetForNewThread = z;
            jatoXLConfig.mEnabledThreadPrioProtect = z2;
            return this;
        }
    }

    public boolean isLargeHeapApp() {
        if ((this.mContext.getApplicationInfo().flags & 1048576) != 0) {
            return true;
        }
        return false;
    }
}
