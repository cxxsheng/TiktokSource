package com.ss.byteaudiokit;

import com.ss.byteaudiokit.type.BAudioKitRecordingErrorCode;
import com.ss.byteaudiokit.type.BAudioKitRecordingState;

/* loaded from: classes49.dex */
public interface IBAudioKitAudioRecorderObserver {
    void onAudioRecordingStateUpdate(BAudioKitRecordingState bAudioKitRecordingState, BAudioKitRecordingErrorCode bAudioKitRecordingErrorCode);
}
