package com.ss.avframework.livestreamv2.core.audiorecord;

/* loaded from: classes8.dex */
public interface IAudioRecordManager {

    public interface RecordStateCallback {
        void onError(int i, String str);
    }

    void release();

    void setRecordPath(String str);

    void startAudioRecord();
}
