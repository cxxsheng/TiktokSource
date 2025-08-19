package com.tt.miniapp.audio;

/* loaded from: classes30.dex */
public interface IRecorderCallback {
    void onFrameRecorded(byte[] bArr, boolean z);

    void onRecorderStateChange(String str, String str2);
}
