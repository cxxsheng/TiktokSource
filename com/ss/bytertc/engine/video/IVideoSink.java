package com.ss.bytertc.engine.video;

/* loaded from: classes8.dex */
public interface IVideoSink {
    int getRenderElapse();

    void onFrame(IVideoFrame iVideoFrame);
}
