package com.ss.avframework.transport;

import android.content.Context;
import android.text.TextUtils;
import android.util.AndroidRuntimeException;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.avframework.engine.Transport;
import com.ss.avframework.engine.VsyncModule;
import com.ss.avframework.statics.StaticsReport;
import com.ss.avframework.utils.AVLog;
import com.ss.avframework.utils.LibraryLoader;
import com.ss.avframework.utils.TEBundle;
import com.ss.avframework.utils.TransportContextUtils;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class LibRTMPTransport extends NativeTransport {
    public static boolean sRtsLibraryLoaded;
    public final Object mReleasedFense = new Object();
    public VsyncModule mVsyncModule;

    private native void nativeAbortRequest();

    private native int nativeAddSeiField(String str, Object obj, int i, long j, boolean z, boolean z2, int i2, long j2);

    private native void nativeAddUserMetaData(String str, String str2, int i);

    private native void nativeClearNetInfoInt64Value();

    private native void nativeCreateNative(boolean z, boolean z2, boolean z3, String str, long j);

    private native long nativeGetInt64Value(int i);

    private native boolean nativeGetStaticsReport(StaticsReport staticsReport);

    private native String nativeGetString(int i);

    private native void nativeInitRtsJniEnv(Context context);

    public static native boolean nativeRtsLibraryLoaded();

    private native void nativeSetABRManager(ABRManager aBRManager);

    private native void nativeSetBandwidthCoordinator(BandwidthCoordinator bandwidthCoordinator);

    private native void nativeSetPushStreamStallRecorder(PushStreamStallRecorder pushStreamStallRecorder);

    private native boolean nativeSetupUrl(String str);

    private native void nativeTransReconnectProc();

    private native void nativeTransReconnectStart(String str);

    private native void nativeTransReconnectStop();

    private native void nativeUpdateAudioBitrate(long j);

    private native void nativeUpdateRealxBitrateRangeForABR(long j, long j2);

    private native void nativeUpdateVideoBitrate(long j, long j2, long j3);

    @Override // com.ss.avframework.engine.Transport
    public VsyncModule getVsyncModule() {
        return this.mVsyncModule;
    }

    @Override // com.ss.avframework.engine.Transport
    public void transReconnectProc() {
        nativeTransReconnectProc();
    }

    @Override // com.ss.avframework.engine.Transport
    public void transReconnectStop() {
        nativeTransReconnectStop();
    }

    @Override // com.ss.avframework.engine.Transport
    public void abortRequest() {
        synchronized (this.mReleasedFense) {
            nativeAbortRequest();
        }
    }

    @Override // com.ss.avframework.engine.Transport
    public void clearNetInfoInt64Value() {
        synchronized (this.mReleasedFense) {
            nativeClearNetInfoInt64Value();
        }
    }

    @Override // com.ss.avframework.transport.NativeTransport, com.bytedance.velivepusher.engine.NativeObject
    public synchronized void release() {
        VsyncModule vsyncModule = this.mVsyncModule;
        if (vsyncModule != null) {
            vsyncModule.release();
            this.mVsyncModule = null;
        }
        synchronized (this.mReleasedFense) {
            super.release();
        }
    }

    public static boolean TryLoadRtsLibrary() {
        if (sRtsLibraryLoaded) {
            return true;
        }
        String str = "volcenginertc";
        try {
            AVLog.ioi("LibRTMPTransport", "RtcNativeLibraryLoader load(volcenginertc): " + LibraryLoader.loadLibrary("volcenginertc"));
            str = "byterts";
            AVLog.ioi("LibRTMPTransport", "RtcNativeLibraryLoader load(byterts): " + LibraryLoader.loadLibrary("byterts"));
            boolean zNativeRtsLibraryLoaded = nativeRtsLibraryLoaded();
            sRtsLibraryLoaded = zNativeRtsLibraryLoaded;
            return zNativeRtsLibraryLoaded;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.av.transport.LibRTMPTransport", "TryLoadRtsLibrary", "java/lang/Exception", ProfileManager.VERSION);
            AVLog.logToIODevice(6, "LibRTMPTransport", "RtcNativeLibraryLoader load(" + str + ") error", e);
            return false;
        } catch (UnsatisfiedLinkError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.av.transport.LibRTMPTransport", "TryLoadRtsLibrary", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
            AVLog.logToIODevice(6, "LibRTMPTransport", "RtcNativeLibraryLoader load(" + str + ") UnsatisfiedLinkError ", e2);
            return false;
        }
    }

    @Override // com.ss.avframework.transport.NativeTransport, com.ss.avframework.engine.Transport
    public /* bridge */ /* synthetic */ void registerFeedbackObserber(Transport.FeedbackObserver feedbackObserver) {
        super.registerFeedbackObserber(feedbackObserver);
    }

    @Override // com.ss.avframework.engine.Transport
    public void setABRManager(ABRManager aBRManager) {
        nativeSetABRManager(aBRManager);
    }

    @Override // com.ss.avframework.engine.Transport
    public void setBandwidthCoordinator(BandwidthCoordinator bandwidthCoordinator) {
        nativeSetBandwidthCoordinator(bandwidthCoordinator);
    }

    @Override // com.ss.avframework.engine.Transport
    public void setPushStreamStallRecorder(PushStreamStallRecorder pushStreamStallRecorder) {
        nativeSetPushStreamStallRecorder(pushStreamStallRecorder);
    }

    @Override // com.ss.avframework.engine.Transport
    public void transReconnectStart(String str) {
        nativeTransReconnectStart(str);
    }

    @Override // com.ss.avframework.transport.NativeTransport, com.ss.avframework.engine.Transport
    public /* bridge */ /* synthetic */ void unRegisterFeedbackObserber(Transport.FeedbackObserver feedbackObserver) {
        super.unRegisterFeedbackObserber(feedbackObserver);
    }

    @Override // com.ss.avframework.engine.Transport, com.ss.avframework.statics.StaticsReport.StaticReportInterface
    public boolean getStaticsReport(StaticsReport staticsReport) {
        super.getStaticsReport(staticsReport);
        return nativeGetStaticsReport(staticsReport);
    }

    @Override // com.ss.avframework.engine.Transport
    public String getString(int i) {
        return nativeGetString(i);
    }

    @Override // com.ss.avframework.engine.Transport
    public long getInt64Value(int i) {
        long jNativeGetInt64Value;
        synchronized (this.mReleasedFense) {
            jNativeGetInt64Value = nativeGetInt64Value(i);
        }
        return jNativeGetInt64Value;
    }

    @Override // com.ss.avframework.engine.Transport
    public synchronized void setVysncModule(VsyncModule vsyncModule) {
        VsyncModule vsyncModule2 = this.mVsyncModule;
        if (vsyncModule2 != null) {
            vsyncModule2.release();
        }
        this.mVsyncModule = vsyncModule;
    }

    @Override // com.ss.avframework.engine.Transport
    public void updateAudioBitrate(long j) {
        synchronized (this.mReleasedFense) {
            nativeUpdateAudioBitrate(j);
        }
    }

    @Override // com.ss.avframework.engine.Transport
    public boolean setupUrl(String str) {
        boolean zNativeSetupUrl;
        String string;
        if (str != null) {
            zNativeSetupUrl = nativeSetupUrl(str);
        } else {
            zNativeSetupUrl = false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Setup url ");
        sb.append(str);
        AVLog.iod("LibRTMPTransport", StringBuilderCache.release(sb));
        TEBundle parameter = getParameter();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("config:");
        if (parameter != null) {
            string = parameter.toString();
        } else {
            string = "null";
        }
        sb2.append(string);
        AVLog.iod("LibRTMPTransport", StringBuilderCache.release(sb2));
        return zNativeSetupUrl;
    }

    @Override // com.ss.avframework.transport.NativeTransport, com.ss.avframework.engine.Transport
    public /* bridge */ /* synthetic */ void sendPacket(Buffer buffer, int i) {
        super.sendPacket(buffer, i);
    }

    @Override // com.ss.avframework.engine.Transport
    public void UpdateRealxBitrateRangeForABR(long j, long j2) {
        synchronized (this.mReleasedFense) {
            nativeUpdateRealxBitrateRangeForABR(j, j2);
        }
    }

    @Override // com.ss.avframework.engine.Transport
    public void addUserMetaData(String str, String str2, int i) {
        nativeAddUserMetaData(str, str2, i);
    }

    @Override // com.ss.avframework.engine.Transport
    public void UpdateVideoBitrate(long j, long j2, long j3) {
        synchronized (this.mReleasedFense) {
            nativeUpdateVideoBitrate(j, j2, j3);
        }
    }

    @Override // com.ss.avframework.engine.Transport
    public int addSeiField(String str, Object obj, int i) {
        return addSeiField(str, obj, i, 0L, true, true);
    }

    @Override // com.ss.avframework.engine.Transport
    public int addSeiField(String str, Object obj, int i, long j, boolean z, boolean z2) {
        return addSeiField(str, obj, i, j, z, z2, 0);
    }

    public LibRTMPTransport(boolean z, boolean z2, boolean z3, String str, int i, long j) {
        if (!TextUtils.equals(str, "LibRTMPTransport") && !TextUtils.equals(str, "RtmpPluginTransport") && !TextUtils.equals(str, "RTSV2Transport") && !TextUtils.equals(str, "RtmPluginTransport")) {
            throw new AndroidRuntimeException("Unsupported transport name");
        }
        if ((TextUtils.equals(str, "RTSV2Transport") || TextUtils.equals(str, "RtmPluginTransport")) && TryLoadRtsLibrary()) {
            nativeInitRtsJniEnv(TransportContextUtils.getContext());
        }
        nativeCreateNative(z, z2, z3, str, j);
    }

    @Override // com.ss.avframework.engine.Transport
    public int addSeiField(String str, Object obj, int i, long j, boolean z, boolean z2, int i2) {
        return addSeiField(str, obj, i, j, z, z2, i2, 0L);
    }

    @Override // com.ss.avframework.engine.Transport
    public int addSeiField(String str, Object obj, int i, long j, boolean z, boolean z2, int i2, long j2) {
        if (obj instanceof ByteBuffer) {
            ByteBuffer byteBuffer = (ByteBuffer) obj;
            if (!byteBuffer.isDirect() || byteBuffer.remaining() != byteBuffer.capacity()) {
                AVLog.ioe("LibRTMPTransport", "A DirectByteBuffer is needed and its remaining size should equals to its capacity.");
                return -11;
            }
        } else if (str != null && !str.isEmpty()) {
            if (obj != null && !(obj instanceof Boolean) && !(obj instanceof Integer) && !(obj instanceof Long) && !(obj instanceof Float) && !(obj instanceof Double) && !(obj instanceof String) && !(obj instanceof JSONObject) && !(obj instanceof JSONArray)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Unsupported value type: ");
                sb.append(obj.getClass().getName());
                AVLog.ioe("LibRTMPTransport", StringBuilderCache.release(sb));
                return -13;
            }
            if ((i2 & 1 & 1) > 0 && !(obj instanceof JSONObject)) {
                AVLog.ioe("LibRTMPTransport", "value type must be JSONObject when seiFlag is:1");
                return -14;
            }
        } else {
            AVLog.logToIODevice2(6, "LibRTMPTransport", "When value is not a ByteBuffer, a valid key should be specified.", (Throwable) null, "LibRTMPTransport.java::addSeiField", 10000);
            return -12;
        }
        return nativeAddSeiField(str, obj, i, j, z, z2, i2, j2);
    }
}
