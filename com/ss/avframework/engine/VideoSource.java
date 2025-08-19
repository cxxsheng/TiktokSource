package com.ss.avframework.engine;

import com.ss.avframework.buffer.VideoFrame;
import com.ss.avframework.statics.StaticsReport;
import com.ss.avframework.utils.TEBundle;

/* loaded from: classes8.dex */
public abstract class VideoSource extends MediaSource {
    private native VideoFrame.I420Buffer nativeGetBlackFrameBuffer(int i, int i2);

    @Override // com.ss.avframework.statics.StaticsReport.StaticReportInterface
    public boolean getStaticsReport(StaticsReport staticsReport) {
        return false;
    }

    public abstract boolean isScreenCast();

    public native void nativeAdaptedOutputFormat(int i, int i2, int i3, TEBundle tEBundle);

    public native int nativeOnFrame(VideoFrame.Buffer buffer, int i, int i2, int i3, long j);

    public VideoFrame.I420Buffer GetBlackFrameBuffer(int i, int i2) {
        return nativeGetBlackFrameBuffer(i, i2);
    }

    public void adaptOutputFormat(int i, int i2, int i3) {
        nativeAdaptedOutputFormat(i, i2, i3, null);
    }

    public void nativeAdaptedOutputFormat(int i, int i2, int i3) {
        nativeAdaptedOutputFormat(i, i2, i3, null);
    }

    public void adaptOutputFormat(int i, int i2, int i3, TEBundle tEBundle) {
        nativeAdaptedOutputFormat(i, i2, i3, tEBundle);
    }
}
