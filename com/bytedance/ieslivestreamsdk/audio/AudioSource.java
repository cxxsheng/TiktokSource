package com.bytedance.ieslivestreamsdk.audio;

import X.AbstractC626540Ob3;
import com.ss.avframework.statics.StaticsReport;
import java.nio.Buffer;

/* loaded from: classes8.dex */
public abstract class AudioSource extends AbstractC626540Ob3 {
    @Override // com.ss.avframework.statics.StaticsReport.StaticReportInterface
    public final boolean getStaticsReport(StaticsReport staticsReport) {
        return false;
    }

    public native void nativeAdaptedOutputFormat(int i, int i2, int i3);

    public native void nativeOnData(Buffer buffer, int i, int i2, int i3, long j);

    public native void nativeSetAudioQuantizeGapPeriod(long j);

    public native void nativeSetMute(boolean z);

    public native void nativeSetVolume(double d);

    @Override // com.bytedance.velivepusher.engine.NativeObject
    public final synchronized void release() {
        super.release();
    }
}
