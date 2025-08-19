package com.ss.byteaudiokit;

/* loaded from: classes49.dex */
public class BAudioKitAudioAuxStreamObserver {
    public BAudioKitAudioAuxStream mAudiokitAuxStream;
    public IBAudioKitAudioAuxStreamObserver mObserver;

    public void onAuxMixingBegin() {
        IBAudioKitAudioAuxStreamObserver iBAudioKitAudioAuxStreamObserver = this.mObserver;
        if (iBAudioKitAudioAuxStreamObserver != null) {
            iBAudioKitAudioAuxStreamObserver.onAuxMixingBegin(this.mAudiokitAuxStream);
        }
    }

    public void onAuxMixingEnd() {
        IBAudioKitAudioAuxStreamObserver iBAudioKitAudioAuxStreamObserver = this.mObserver;
        if (iBAudioKitAudioAuxStreamObserver != null) {
            iBAudioKitAudioAuxStreamObserver.onAuxMixingEnd(this.mAudiokitAuxStream);
        }
    }

    public void onAuxMixingStartResult(int i) {
        IBAudioKitAudioAuxStreamObserver iBAudioKitAudioAuxStreamObserver = this.mObserver;
        if (iBAudioKitAudioAuxStreamObserver != null) {
            iBAudioKitAudioAuxStreamObserver.onAuxMixingStartResult(this.mAudiokitAuxStream, i);
        }
    }

    public void setBAudioKitAudioAuxStreamObserver(IBAudioKitAudioAuxStreamObserver iBAudioKitAudioAuxStreamObserver, BAudioKitAudioAuxStream bAudioKitAudioAuxStream) {
        this.mObserver = iBAudioKitAudioAuxStreamObserver;
        this.mAudiokitAuxStream = bAudioKitAudioAuxStream;
    }

    public void onAuxMixingProgress(long j, int i) {
        IBAudioKitAudioAuxStreamObserver iBAudioKitAudioAuxStreamObserver = this.mObserver;
        if (iBAudioKitAudioAuxStreamObserver != null) {
            iBAudioKitAudioAuxStreamObserver.onAuxMixingProgress(this.mAudiokitAuxStream, j, i);
        }
    }
}
