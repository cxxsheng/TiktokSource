package com.bytedance.apm.entity;

/* loaded from: classes50.dex */
public class UploadInfo {
    public String mKey;
    public long mLastSendTime;
    public boolean mUploading;

    public void setUploading(boolean z) {
        this.mUploading = z;
    }

    public UploadInfo(String str, long j) {
        this.mKey = str;
        this.mLastSendTime = j;
    }
}
