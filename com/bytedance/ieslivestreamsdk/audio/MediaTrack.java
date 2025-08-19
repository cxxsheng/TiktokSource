package com.bytedance.ieslivestreamsdk.audio;

import com.ss.avframework.engine.VideoSink;
import com.ss.avframework.statics.StaticsReport;

/* loaded from: classes8.dex */
public abstract class MediaTrack implements StaticsReport.StaticReportInterface {
    private native boolean nativeEnable(long j);

    private native String nativeId(long j);

    private native String nativeKind(long j);

    private native void nativeSetEnable(long j, boolean z);

    public native void nativeAddAudioSink(long j, AudioSink audioSink);

    public native void nativeAddVideoSink(long j, VideoSink videoSink);

    public native boolean nativeGetStaticsReport(long j, StaticsReport staticsReport);

    public native void nativeRemoveAudioSink(long j, AudioSink audioSink);

    public native void nativeRemoveVideoSink(long j, VideoSink videoSink);

    @Override // com.ss.avframework.statics.StaticsReport.StaticReportInterface
    public final boolean getStaticsReport(StaticsReport staticsReport) {
        return nativeGetStaticsReport(0L, staticsReport);
    }
}
