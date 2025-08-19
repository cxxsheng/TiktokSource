package com.lynx.canvas;

/* loaded from: classes30.dex */
public abstract class KryptonFrameService extends KryptonService {

    public interface FrameCallback {
        void doFrame(long j);
    }

    public abstract void registerBeforeVSyncEndListener(FrameCallback frameCallback);

    public abstract void requestVSync(FrameCallback frameCallback);

    public abstract void setPreferredFramesPerSecond(long j);
}
