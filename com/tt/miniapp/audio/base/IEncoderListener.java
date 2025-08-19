package com.tt.miniapp.audio.base;

import com.tt.miniapp.audio.RecordError;

/* loaded from: classes30.dex */
public interface IEncoderListener {
    void onFail(RecordError recordError);

    void onFrameRecorded(byte[] bArr, boolean z);

    void onSuccess(String str, long j, long j2);
}
