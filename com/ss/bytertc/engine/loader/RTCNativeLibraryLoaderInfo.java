package com.ss.bytertc.engine.loader;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes45.dex */
public class RTCNativeLibraryLoaderInfo {
    public String mSdkVersion = "";
    public Long mLoadTimeStampMs = 0L;
    public String mLoaderClassName = "";
    public int mLoadTimes = 0;
    public boolean mIsLoadSuccess = false;

    public String getLoaderClassName() {
        return this.mLoaderClassName;
    }

    public String getSdkVersion() {
        return this.mSdkVersion;
    }

    public boolean isLoadSuccess() {
        return this.mIsLoadSuccess;
    }

    public long getLoadTimeStamp() {
        return this.mLoadTimeStampMs.longValue();
    }

    public void loadLibrary() {
        this.mLoadTimes++;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RTCNativeLibraryLoaderInfo{SdkVersion='");
        sb.append(this.mSdkVersion);
        sb.append('\'');
        sb.append(", LoadTimeStamp=");
        sb.append(this.mLoadTimeStampMs);
        sb.append(", LoaderClassName='");
        sb.append(this.mLoaderClassName);
        sb.append('\'');
        sb.append(", LoadTimes=");
        sb.append(this.mLoadTimes);
        sb.append(", IsLoadSuccess=");
        sb.append(this.mIsLoadSuccess);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public void setLoadResult(boolean z) {
        this.mIsLoadSuccess = z;
    }

    public void setLoaderClassName(String str) {
        this.mLoaderClassName = str;
    }

    public void setSdkVersion(String str) {
        this.mSdkVersion = str;
    }

    public void setLoadTimeStampMs(long j) {
        this.mLoadTimeStampMs = Long.valueOf(j);
    }
}
