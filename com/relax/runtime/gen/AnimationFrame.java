package com.relax.runtime.gen;

/* loaded from: classes16.dex */
public class AnimationFrame {
    private native long nativeCreate(long j);

    private native void nativeDestroy(long j);

    private native void nativecancelAnimationFrame(long j, long j2);

    private native long nativerequestAnimationFrame(long j, RAFCallback rAFCallback);

    private native long nativerequestFrameCommitCallback(long j, RFCCallback rFCCallback);

    public AnimationFrame() {
    }

    public AnimationFrame(long j) {
        nativeCreate(j);
    }
}
