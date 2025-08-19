package com.bytedance.keva;

import android.content.Context;
import java.io.File;
import java.util.concurrent.Executor;

/* loaded from: classes21.dex */
public class KevaBuilder {
    public static KevaBuilder mInstance = new KevaBuilder();
    public Context mContext;
    public Executor mExecutor;
    public KevaMonitor mMonitor;
    public String mPortedRepoName;
    public File mWorkDir;

    public static void clearInstance() {
        mInstance = null;
    }

    public static KevaBuilder getInstance() {
        KevaBuilder kevaBuilder = mInstance;
        if (kevaBuilder != null) {
            return kevaBuilder;
        }
        return new KevaBuilder();
    }

    public KevaBuilder setContext(Context context) {
        this.mContext = context;
        return this;
    }

    public KevaBuilder setExecutor(Executor executor) {
        this.mExecutor = executor;
        return this;
    }

    public KevaBuilder setMonitor(KevaMonitor kevaMonitor) {
        this.mMonitor = kevaMonitor;
        return this;
    }

    public KevaBuilder setPortedRepoName(String str) {
        this.mPortedRepoName = str;
        return this;
    }

    public KevaBuilder setWorkDir(File file) {
        if (!file.exists() && !file.mkdirs()) {
            return this;
        }
        this.mWorkDir = file;
        return this;
    }
}
