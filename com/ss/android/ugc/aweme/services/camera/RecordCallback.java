package com.ss.android.ugc.aweme.services.camera;

/* loaded from: classes30.dex */
public interface RecordCallback {
    void onAudioPremissRejected();

    void onProcessMicros(long j);

    void onRecordEnd(MomentShootInfo momentShootInfo);

    void onRecordEnd(boolean z, MomentShootInfo momentShootInfo);

    void onRecordFail(int i);

    void onRecordStart();

    void onTouchDown();

    void shotScreen();
}
