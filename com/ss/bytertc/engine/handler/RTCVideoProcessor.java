package com.ss.bytertc.engine.handler;

import com.ss.bytertc.engine.video.IVideoFrame;
import com.ss.bytertc.engine.video.IVideoProcessor;

/* loaded from: classes49.dex */
public class RTCVideoProcessor {
    public IVideoProcessor mProc;

    public void dispose() {
    }

    public int registerLocalVideoProcessor(IVideoProcessor iVideoProcessor) {
        synchronized (this) {
            this.mProc = iVideoProcessor;
        }
        return 0;
    }

    public IVideoFrame processVideoFrame(IVideoFrame iVideoFrame) {
        synchronized (this) {
            IVideoProcessor iVideoProcessor = this.mProc;
            if (iVideoProcessor != null) {
                return iVideoProcessor.processVideoFrame(iVideoFrame);
            }
            return null;
        }
    }
}
