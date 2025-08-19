package com.bytedance.vmsdk.worker;

import com.bytedance.vmsdk.jsbridge.JSModuleManager;
import com.bytedance.vmsdk.worker.JsWorker;

/* loaded from: classes32.dex */
public class InitParams {
    public final String mBizName;
    public final String mCodeCachePath;
    public final boolean mEnableInspector;
    public final boolean mEnableLogcatConsole;
    public final boolean mEnableMultiThread;
    public final boolean mEnableWorkerThread;
    public final JsWorker.EngineType mEngineType;
    public final boolean mIcuEnabled;
    public final boolean mInitWasm;
    public final JSModuleManager mJSModuleManager;
    public final String mSnapshotPath;

    public String bizName() {
        return this.mBizName;
    }

    public String codeCachePath() {
        return this.mCodeCachePath;
    }

    public boolean enableIcu() {
        return this.mIcuEnabled;
    }

    public boolean enableInspector() {
        return this.mEnableInspector;
    }

    public boolean enableLogcatConsole() {
        return this.mEnableLogcatConsole;
    }

    public boolean enableMultiThread() {
        return this.mEnableMultiThread;
    }

    public boolean enableWorkerThread() {
        return this.mEnableWorkerThread;
    }

    public JsWorker.EngineType engineType() {
        return this.mEngineType;
    }

    public boolean initWasm() {
        return this.mInitWasm;
    }

    public JSModuleManager jsModuleManager() {
        return this.mJSModuleManager;
    }

    public String snapshotPath() {
        return this.mSnapshotPath;
    }

    public static final class Builder {
        public String mCodeCachePath;
        public boolean mEnableInspector;
        public boolean mEnableLogcatConsole;
        public boolean mEnableMultiThread;
        public boolean mEnableWorkerThread;
        public boolean mIcuEnabled;
        public boolean mInitWasm;
        public JSModuleManager mJSModuleManager;
        public JsWorker.EngineType mEngineType = JsWorker.EngineType.QUICKJS;
        public String mBizName = "unknown_android";
        public String mSnapshotPath = "";
        public String mTimeZone = "";

        public InitParams build() {
            return new InitParams(this);
        }

        public Builder withBizName(String str) {
            this.mBizName = str;
            return this;
        }

        public Builder withCodeCachePath(String str) {
            this.mCodeCachePath = str;
            return this;
        }

        public Builder withEnableInspector(boolean z) {
            this.mEnableInspector = z;
            return this;
        }

        public Builder withEnableLogcatConsole(boolean z) {
            this.mEnableLogcatConsole = z;
            return this;
        }

        public Builder withEnableMultiThread(boolean z) {
            this.mEnableMultiThread = z;
            return this;
        }

        public Builder withEnableWorkerThread(boolean z) {
            this.mEnableWorkerThread = z;
            return this;
        }

        public Builder withEngineType(JsWorker.EngineType engineType) {
            this.mEngineType = engineType;
            return this;
        }

        public Builder withIcuEnabled(boolean z) {
            this.mIcuEnabled = z;
            return this;
        }

        public Builder withInitWasm(boolean z) {
            this.mInitWasm = z;
            return this;
        }

        public Builder withJSModuleManager(JSModuleManager jSModuleManager) {
            this.mJSModuleManager = jSModuleManager;
            return this;
        }

        public Builder withSnapshotPath(String str) {
            this.mSnapshotPath = str;
            return this;
        }
    }

    public InitParams(Builder builder) {
        this.mEngineType = builder.mEngineType;
        this.mBizName = builder.mBizName;
        this.mSnapshotPath = builder.mSnapshotPath;
        this.mCodeCachePath = builder.mCodeCachePath;
        this.mEnableWorkerThread = builder.mEnableWorkerThread;
        this.mEnableInspector = builder.mEnableInspector;
        this.mEnableLogcatConsole = builder.mEnableLogcatConsole;
        this.mEnableMultiThread = builder.mEnableMultiThread;
        this.mJSModuleManager = builder.mJSModuleManager;
        this.mIcuEnabled = builder.mIcuEnabled;
        this.mInitWasm = builder.mInitWasm;
    }
}
