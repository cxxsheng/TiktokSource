package com.ss.byteaudiokit;

/* loaded from: classes49.dex */
public interface IBAudioKitAudioAuxStreamObserver {
    void onAuxMixingBegin(BAudioKitAudioAuxStream bAudioKitAudioAuxStream);

    void onAuxMixingEnd(BAudioKitAudioAuxStream bAudioKitAudioAuxStream);

    void onAuxMixingProgress(BAudioKitAudioAuxStream bAudioKitAudioAuxStream, long j, int i);

    void onAuxMixingStartResult(BAudioKitAudioAuxStream bAudioKitAudioAuxStream, int i);
}
