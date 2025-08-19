package com.ss.avframework.engine;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.velivepusher.engine.NativeObject;
import com.ss.avframework.statics.StaticsReport;
import com.ss.avframework.utils.AVLog;
import com.ss.avframework.utils.TEBundle;

/* loaded from: classes8.dex */
public class MediaEncodeStream extends MediaEditorStream implements StaticsReport.StaticReportInterface {
    public InternalObserver mInternalObserver;
    public volatile long mNativeObj;
    public VsyncModule mVsyncModule;

    public interface Observer {
        void onMediaEncodeStreamEvent(int i, int i2, long j, String str);
    }

    private native void nativeCreateAudioDecodeStream(long j, AudioDecoderFactory audioDecoderFactory, TEBundle tEBundle);

    public static native long nativeCreateVeLivePusherObserver();

    public static native long nativeCreateVeLivePusherStatisticsObserver();

    private native int nativeGetAudioBitrate(long j);

    private native TEBundle nativeGetParameter(long j);

    private native double nativeGetStaticsInfoWithKey(long j, String str);

    private native boolean nativeGetStaticsReport(long j, StaticsReport staticsReport);

    private native String nativeGetVideoEncodeTrackId(long j);

    private native void nativeRegisterObserver(long j, Object obj);

    private native void nativeRelease(long j);

    private native void nativeRequestIDRFrame(long j);

    private native int nativeSetAudioBitrate(int i, long j);

    private native int nativeSetAudioBitrateAndProfile(int i, int i2, boolean z, boolean z2, long j);

    private native void nativeSetAudioDecoderDataListener(long j, Object obj);

    private native void nativeSetEstimateTimeInterval(long j, int i);

    private native void nativeSetParameter(long j, TEBundle tEBundle);

    private native void nativeSetSITICaculator(long j, SITICalculator sITICalculator);

    private native void nativeSetVideoEncoderFactory(long j, VideoEncoderFactory videoEncoderFactory);

    private native void nativeSetupTransport(long j, Transport transport);

    private native void nativeStart(long j);

    private native void nativeStartRecord(long j, String str);

    private native void nativeStop(long j);

    private native void nativeStopRecord(long j);

    public static native long nativeToEditorStream(long j);

    private native void nativeUnRegisterObserver(long j, Object obj);

    public native long nativeGetVsyncModule(long j);

    public VsyncModule getVsyncModule() {
        return this.mVsyncModule;
    }

    public static long createNativeVeLivePusherObserver() {
        return nativeCreateVeLivePusherObserver();
    }

    public static long createNativeVeLivePusherStatisticsObserver() {
        return nativeCreateVeLivePusherStatisticsObserver();
    }

    public String getVideoEncodeTrackId() {
        return nativeGetVideoEncodeTrackId(this.mNativeObj);
    }

    public void start() {
        nativeStart(this.mNativeObj);
    }

    public void stop() {
        nativeStop(this.mNativeObj);
    }

    public void stopRecord() {
        nativeStopRecord(this.mNativeObj);
    }

    private boolean onRelease() {
        if (this.mNativeObj == 0) {
            return true;
        }
        return false;
    }

    public void requestIDRFrame() {
        if (onRelease()) {
            return;
        }
        nativeRequestIDRFrame(this.mNativeObj);
    }

    public TEBundle getParameter() {
        if (onRelease()) {
            return new TEBundle();
        }
        return nativeGetParameter(this.mNativeObj);
    }

    public int getAudioBitrate() {
        if (onRelease()) {
            return -1;
        }
        int iNativeGetAudioBitrate = nativeGetAudioBitrate(this.mNativeObj);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getAudioBitrate: ");
        sb.append(iNativeGetAudioBitrate);
        AVLog.iod("MediaEncodeStream", StringBuilderCache.release(sb));
        return iNativeGetAudioBitrate;
    }

    @Override // com.ss.avframework.engine.MediaEditorStream
    public synchronized void release() {
        long j = this.mNativeObj;
        this.mNativeObj = 0L;
        if (j == 0) {
            return;
        }
        nativeStop(j);
        nativeSetVideoEncoderFactory(j, null);
        VsyncModule vsyncModule = this.mVsyncModule;
        if (vsyncModule != null) {
            vsyncModule.release();
            this.mVsyncModule = null;
        }
        nativeUnRegisterObserver(j, this.mInternalObserver);
        this.mInternalObserver.release();
        this.mInternalObserver = null;
        super.release();
        nativeRelease(j);
    }

    public static class InternalObserver extends NativeObject implements Observer {
        public Observer mObserver;

        public void onChanged() {
        }

        public void registerObserver(Observer observer) {
            this.mObserver = observer;
        }

        @Override // com.ss.avframework.engine.MediaEncodeStream.Observer
        public void onMediaEncodeStreamEvent(int i, int i2, long j, String str) {
            Observer observer = this.mObserver;
            if (observer != null) {
                observer.onMediaEncodeStreamEvent(i, i2, j, str);
            }
        }
    }

    public void registerObserver(Observer observer) {
        this.mInternalObserver.registerObserver(observer);
    }

    public void setAudioDecodeDataListener(AudioSink audioSink) {
        nativeSetAudioDecoderDataListener(this.mNativeObj, audioSink);
    }

    public void setEstimateTimeInterval(int i) {
        nativeSetEstimateTimeInterval(this.mNativeObj, i);
    }

    public void setSITICaculator(SITICalculator sITICalculator) {
        nativeSetSITICaculator(this.mNativeObj, sITICalculator);
    }

    public void startRecord(String str) {
        nativeStartRecord(this.mNativeObj, str);
    }

    public double getStaticsInfoWithKey(String str) {
        if (onRelease()) {
            return 0.0d;
        }
        return nativeGetStaticsInfoWithKey(this.mNativeObj, str);
    }

    @Override // com.ss.avframework.statics.StaticsReport.StaticReportInterface
    public boolean getStaticsReport(StaticsReport staticsReport) {
        if (onRelease()) {
            return false;
        }
        return nativeGetStaticsReport(this.mNativeObj, staticsReport);
    }

    public void setParameter(TEBundle tEBundle) {
        if (onRelease()) {
            return;
        }
        nativeSetParameter(this.mNativeObj, tEBundle);
    }

    public void setupTransport(Transport transport) {
        if (transport != null) {
            transport.setVysncModule(new VsyncModule(nativeGetVsyncModule(this.mNativeObj)));
            nativeSetupTransport(this.mNativeObj, transport);
        }
    }

    public MediaEncodeStream(long j) {
        super(nativeToEditorStream(j));
        this.isSharedNativeObj = true;
        this.mNativeObj = j;
        this.mVsyncModule = new VsyncModule(nativeGetVsyncModule(this.mNativeObj));
        this.mInternalObserver = new InternalObserver();
        nativeRegisterObserver(this.mNativeObj, this.mInternalObserver);
    }

    public int setAudioBitrate(int i) {
        if (onRelease()) {
            return -1;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setAudioBitrate: ");
        sb.append(i);
        AVLog.iod("MediaEncodeStream", StringBuilderCache.release(sb));
        return nativeSetAudioBitrate(i, this.mNativeObj);
    }

    public void createAudioDecodeStream(AudioDecoderFactory audioDecoderFactory, TEBundle tEBundle) {
        nativeCreateAudioDecodeStream(this.mNativeObj, audioDecoderFactory, tEBundle);
    }

    public int setAudioBitrateAndProfile(int i, int i2, boolean z, boolean z2) {
        String[] strArr = {"", "LC", "HE", "HEv2"};
        int[] iArr = {0, 1, 3, 4};
        if (onRelease()) {
            return -1;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("set audiobitrate: ");
        sb.append(i);
        sb.append(", set audioprofile:");
        sb.append(strArr[i2]);
        AVLog.iod("MediaEncodeStream", StringBuilderCache.release(sb));
        return nativeSetAudioBitrateAndProfile(i, iArr[i2], z, z2, this.mNativeObj);
    }
}
