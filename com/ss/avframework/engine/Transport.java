package com.ss.avframework.engine;

import com.bytedance.velivepusher.engine.NativeObject;
import com.ss.avframework.statics.StaticsReport;
import com.ss.avframework.transport.ABRManager;
import com.ss.avframework.transport.BandwidthCoordinator;
import com.ss.avframework.transport.PushStreamStallRecorder;
import com.ss.avframework.utils.TEBundle;
import java.nio.Buffer;
import java.nio.ByteBuffer;

/* loaded from: classes8.dex */
public abstract class Transport extends NativeObject implements StaticsReport.StaticReportInterface {
    public EventObserver mObserver;

    public interface EventObserver {
        void onTransportEvent(int i, int i2, long j, String str);

        void onTransportSeiEventBaseTimeChanged(long j);

        void onTransportSeiEventCompose(long j, String str, Object obj, int i, boolean z, boolean z2);

        void onTransportSeiEventComposeV2(long j, long j2, boolean z, Object obj);
    }

    public static native void nativeEnableVideoFrameStatistics(boolean z);

    private native String nativeGetNetworkDetectReport();

    private native TEBundle nativeGetParameter();

    private native void nativeInitNetworkDetect(TEBundle tEBundle);

    public static native void nativeResetSeiMgr();

    private native void nativeSetParameter(TEBundle tEBundle);

    public static native void nativeSetSeiSourceAble(boolean z);

    private native int nativeStartNetworkDetect(String str);

    private native int nativeStopNetworkDetect();

    private native void nativeUpdateNetworkQuality(int i);

    public void UpdateRealxBitrateRangeForABR(long j, long j2) {
    }

    public void UpdateVideoBitrate(long j, long j2, long j3) {
    }

    public void abortRequest() {
    }

    public int addSeiField(String str, Object obj, int i) {
        return 0;
    }

    public int addSeiField(String str, Object obj, int i, long j, boolean z, boolean z2) {
        return 0;
    }

    public int addSeiField(String str, Object obj, int i, long j, boolean z, boolean z2, int i2) {
        return 0;
    }

    public int addSeiField(String str, Object obj, int i, long j, boolean z, boolean z2, int i2, long j2) {
        return 0;
    }

    public void addUserMetaData(String str, String str2, int i) {
    }

    public void clearNetInfoInt64Value() {
    }

    public long getInt64Value(int i) {
        return 0L;
    }

    @Override // com.ss.avframework.statics.StaticsReport.StaticReportInterface
    public boolean getStaticsReport(StaticsReport staticsReport) {
        return false;
    }

    public String getString(int i) {
        return null;
    }

    public VsyncModule getVsyncModule() {
        return null;
    }

    public abstract void registerFeedbackObserber(FeedbackObserver feedbackObserver);

    public void sendPacket(MediaPacket mediaPacket) {
    }

    public void sendPacket(Buffer buffer, int i) {
    }

    public void setABRManager(ABRManager aBRManager) {
    }

    public void setBandwidthCoordinator(BandwidthCoordinator bandwidthCoordinator) {
    }

    public void setPushStreamStallRecorder(PushStreamStallRecorder pushStreamStallRecorder) {
    }

    public void setVysncModule(VsyncModule vsyncModule) {
    }

    public boolean setupUrl(String str) {
        return false;
    }

    public void transReconnectProc() {
    }

    public void transReconnectStart(String str) {
    }

    public void transReconnectStop() {
    }

    public abstract void unRegisterFeedbackObserber(FeedbackObserver feedbackObserver);

    public void updateAudioBitrate(long j) {
    }

    public static void ResetSeiMgr() {
        nativeResetSeiMgr();
    }

    public String getNetworkDetectReport() {
        return nativeGetNetworkDetectReport();
    }

    public TEBundle getParameter() {
        return nativeGetParameter();
    }

    public int stopNetworkDetect() {
        return nativeStopNetworkDetect();
    }

    public static void EnableVideoFrameStatistics(boolean z) {
        nativeEnableVideoFrameStatistics(z);
    }

    public static void SetSeiSourceAble(boolean z) {
        nativeSetSeiSourceAble(z);
    }

    public void initNetworkDetect(TEBundle tEBundle) {
        nativeInitNetworkDetect(tEBundle);
    }

    public void setEventObserver(EventObserver eventObserver) {
        this.mObserver = eventObserver;
    }

    public void setParameter(TEBundle tEBundle) {
        nativeSetParameter(tEBundle);
    }

    public void updateNetworkQuality(int i) {
        nativeUpdateNetworkQuality(i);
    }

    public abstract class FeedbackObserver {
        public abstract void onFeedback(String str);

        public FeedbackObserver() {
        }
    }

    public void onSeiEventBaseTimeChanged(long j) {
        EventObserver eventObserver = this.mObserver;
        if (eventObserver != null) {
            eventObserver.onTransportSeiEventBaseTimeChanged(j);
        }
    }

    public int startNetworkDetect(String str) {
        return nativeStartNetworkDetect(str);
    }

    public void onEvent(int i, int i2, long j, String str) {
        EventObserver eventObserver = this.mObserver;
        if (eventObserver != null) {
            eventObserver.onTransportEvent(i, i2, j, str);
        }
    }

    public void onSeiEventComposeV2(long j, long j2, boolean z, Object obj) {
        EventObserver eventObserver = this.mObserver;
        if (eventObserver != null) {
            eventObserver.onTransportSeiEventComposeV2(j, j2, z, obj);
        }
    }

    public static class MediaPacket {
        public ByteBuffer buffer;
        public int flags;
        public boolean isVideo;
        public int offset;
        public long presentationTimeUs;
        public int size;

        public void set(ByteBuffer byteBuffer, boolean z, int i, int i2, long j, int i3) {
            this.buffer = byteBuffer;
            this.offset = i;
            this.size = i2;
            this.presentationTimeUs = j;
            this.flags = i3;
            this.isVideo = z;
        }
    }

    public void onSeiEventCompose(long j, String str, Object obj, int i, boolean z, boolean z2) {
        EventObserver eventObserver = this.mObserver;
        if (eventObserver != null) {
            eventObserver.onTransportSeiEventCompose(j, str, obj, i, z, z2);
        }
    }
}
