package org.android.spdy;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import java.util.Map;

/* loaded from: classes3.dex */
public final class SpdySessionCallBack implements Intenalcb {
    @Override // org.android.spdy.Intenalcb
    public byte[] getSSLMeta(SpdySession spdySession) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[SpdySessionCallBack.getSSLMeta] - ");
        sb.append(spdySession);
        spduLog.Logi("tnet-jni", StringBuilderCache.release(sb));
        SessionCb sessionCb = spdySession.sessionCallBack;
        if (sessionCb != null) {
            return sessionCb.getSSLMeta(spdySession);
        }
        spduLog.Loge("tnet-jni", "[SpdySessionCallBack.getSSLMeta] - no sessionCallBack.");
        return null;
    }

    @Override // org.android.spdy.Intenalcb
    public void bioPingRecvCallback(SpdySession spdySession, int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[SpdySessionCallBack.bioPingRecvCallback] - ");
        sb.append(spdySession);
        spduLog.Logi("tnet-jni", StringBuilderCache.release(sb));
        SessionCb sessionCb = spdySession.sessionCallBack;
        if (sessionCb != null) {
            sessionCb.bioPingRecvCallback(spdySession, i);
        } else {
            spduLog.Loge("tnet-jni", "[SpdySessionCallBack.bioPingRecvCallback] - no sessionCallBack.");
        }
    }

    @Override // org.android.spdy.Intenalcb
    public int putSSLMeta(SpdySession spdySession, byte[] bArr) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[SpdySessionCallBack.putSSLMeta] - ");
        sb.append(spdySession);
        spduLog.Logi("tnet-jni", StringBuilderCache.release(sb));
        SessionCb sessionCb = spdySession.sessionCallBack;
        if (sessionCb != null) {
            return sessionCb.putSSLMeta(spdySession, bArr);
        }
        spduLog.Loge("tnet-jni", "[SpdySessionCallBack.putSSLMeta] - no sessionCallBack.");
        return -1;
    }

    @Override // org.android.spdy.Intenalcb
    public void spdySessionConnectCB(SpdySession spdySession, SuperviseConnectInfo superviseConnectInfo) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[SpdySessionCallBack.spdySessionConnectCB] - ");
        sb.append(spdySession);
        spduLog.Logi("tnet-jni", StringBuilderCache.release(sb));
        NetTimeGaurd.start(0);
        if (spdySession.sessionCallBack != null) {
            long jBegin = NetTimeGaurd.begin();
            spdySession.sessionCallBack.spdySessionConnectCB(spdySession, superviseConnectInfo);
            NetTimeGaurd.end("spdySessionConnectCB", 0, jBegin);
        } else {
            spduLog.Loge("tnet-jni", "[SpdySessionCallBack.spdySessionConnectCB] - no sessionCallBack.");
        }
        NetTimeGaurd.finish(0);
    }

    @Override // org.android.spdy.Intenalcb
    public void spdyPingRecvCallback(SpdySession spdySession, long j, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[SpdySessionCallBack.spdyPingRecvCallback] - ");
        sb.append(spdySession);
        spduLog.Logi("tnet-jni", StringBuilderCache.release(sb));
        NetTimeGaurd.start(1);
        if (spdySession.sessionCallBack != null) {
            long jBegin = NetTimeGaurd.begin();
            spdySession.sessionCallBack.spdyPingRecvCallback(spdySession, j, obj);
            NetTimeGaurd.end("spdyPingRecvCallback", 1, jBegin);
        } else {
            spduLog.Loge("tnet-jni", "[SpdySessionCallBack.spdyPingRecvCallback] - no sessionCallBack.");
        }
        NetTimeGaurd.finish(1);
    }

    @Override // org.android.spdy.Intenalcb
    public void spdyRequestRecvCallback(SpdySession spdySession, long j, int i) {
        Spdycb spdycb;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[SpdySessionCallBack.spdyOnStreamResponse] - ");
        sb.append(spdySession);
        spduLog.Logd("tnet-jni", StringBuilderCache.release(sb));
        long jBegin = NetTimeGaurd.begin();
        SpdyStreamContext spdyStream = spdySession.getSpdyStream(i);
        if (spdyStream != null && (spdycb = spdyStream.callBack) != null) {
            spdycb.spdyRequestRecvCallback(spdySession, j, spdyStream.streamContext);
        } else {
            spduLog.Loge("tnet-jni", "[SpdySessionCallBack.spdyRequestRecvCallback] - no sessionCallBack.");
        }
        NetTimeGaurd.end("spdyPingRecvCallback", 3, jBegin);
    }

    @Override // org.android.spdy.Intenalcb
    public void spdySessionFailedError(SpdySession spdySession, int i, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[SpdySessionCallBack.spdySessionFailedError] - ");
        sb.append(spdySession);
        spduLog.Logi("tnet-jni", StringBuilderCache.release(sb));
        NetTimeGaurd.start(2);
        if (spdySession.sessionCallBack != null) {
            long jBegin = NetTimeGaurd.begin();
            spdySession.sessionCallBack.spdySessionFailedError(spdySession, i, obj);
            spdySession.clearAllStreamCb();
            NetTimeGaurd.end("spdySessionFailedError", 2, jBegin);
        } else {
            spduLog.Loge("tnet-jni", "[SpdySessionCallBack.spdySessionFailedError] - no sessionCallBack.");
        }
        NetTimeGaurd.finish(2);
    }

    @Override // org.android.spdy.Intenalcb
    public void spdySessionOnWritable(SpdySession spdySession, Object obj, int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[SpdySessionCallBack.spdySessionOnWritable] - ");
        sb.append(spdySession);
        spduLog.Logi("tnet-jni", StringBuilderCache.release(sb));
        NetTimeGaurd.start(2);
        SessionCb sessionCb = spdySession.sessionCallBack;
        if (sessionCb != null && (sessionCb instanceof SessionExtraCb)) {
            long jBegin = NetTimeGaurd.begin();
            ((SessionExtraCb) spdySession.sessionCallBack).spdySessionOnWritable(spdySession, obj, i);
            NetTimeGaurd.end("spdySessionOnWritable", 2, jBegin);
        } else {
            spduLog.Loge("tnet-jni", "[SpdySessionCallBack.spdySessionOnWritable] - no sessionCallBack.");
        }
        NetTimeGaurd.finish(2);
    }

    @Override // org.android.spdy.Intenalcb
    public void spdyCustomControlFrameFailCallback(SpdySession spdySession, Object obj, int i, int i2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[SpdySessionCallBack.spdyCustomControlFrameFailCallback] - ");
        sb.append(spdySession);
        spduLog.Logi("tnet-jni", StringBuilderCache.release(sb));
        SessionCb sessionCb = spdySession.sessionCallBack;
        if (sessionCb != null) {
            sessionCb.spdyCustomControlFrameFailCallback(spdySession, obj, i, i2);
        } else {
            spduLog.Loge("tnet-jni", "[SpdySessionCallBack.spdyCustomControlFrameFailCallback] - no sessionCallBack.");
        }
    }

    @Override // org.android.spdy.Intenalcb
    public void spdyOnStreamResponse(SpdySession spdySession, long j, Map<String, List<String>> map, int i) {
        Spdycb spdycb;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[SpdySessionCallBack.spdyOnStreamResponse] - ");
        sb.append(spdySession);
        spduLog.Logi("tnet-jni", StringBuilderCache.release(sb));
        NetTimeGaurd.start(3);
        long jBegin = NetTimeGaurd.begin();
        SpdyStreamContext spdyStream = spdySession.getSpdyStream(i);
        if (spdyStream != null && (spdycb = spdyStream.callBack) != null) {
            spdycb.spdyOnStreamResponse(spdySession, j, map, spdyStream.streamContext);
        } else {
            spduLog.Loge("tnet-jni", "[SpdySessionCallBack.spdyOnStreamResponse] - no sessionCallBack.");
        }
        NetTimeGaurd.end("spdyOnStreamResponse", 3, jBegin);
    }

    @Override // org.android.spdy.Intenalcb
    public void spdySessionCloseCallback(SpdySession spdySession, Object obj, SuperviseConnectInfo superviseConnectInfo, int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[SpdySessionCallBack.spdySessionCloseCallback] - ");
        sb.append(spdySession);
        spduLog.Logi("tnet-jni", StringBuilderCache.release(sb));
        SessionCb sessionCb = spdySession.sessionCallBack;
        if (sessionCb != null) {
            sessionCb.spdySessionCloseCallback(spdySession, obj, superviseConnectInfo, i);
        } else {
            spduLog.Loge("tnet-jni", "[SpdySessionCallBack.spdySessionCloseCallback] - no sessionCallBack.");
        }
    }

    @Override // org.android.spdy.Intenalcb
    public void spdyDataChunkRecvCB(SpdySession spdySession, boolean z, long j, SpdyByteArray spdyByteArray, int i) {
        Spdycb spdycb;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[SpdySessionCallBack.spdyDataChunkRecvCB] - ");
        sb.append(spdySession);
        spduLog.Logi("tnet-jni", StringBuilderCache.release(sb));
        long jBegin = NetTimeGaurd.begin();
        SpdyStreamContext spdyStream = spdySession.getSpdyStream(i);
        if (spdyStream != null && (spdycb = spdyStream.callBack) != null) {
            spdycb.spdyDataChunkRecvCB(spdySession, z, j, spdyByteArray, spdyStream.streamContext);
        } else {
            spduLog.Loge("tnet-jni", "[SpdySessionCallBack.spdyDataChunkRecvCB] - no sessionCallBack.");
        }
        NetTimeGaurd.end("spdyDataChunkRecvCB", 3, jBegin);
    }

    @Override // org.android.spdy.Intenalcb
    public void spdyDataRecvCallback(SpdySession spdySession, boolean z, long j, int i, int i2) {
        Spdycb spdycb;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[SpdySessionCallBack.spdyDataRecvCallback] - ");
        sb.append(spdySession);
        spduLog.Logi("tnet-jni", StringBuilderCache.release(sb));
        long jBegin = NetTimeGaurd.begin();
        SpdyStreamContext spdyStream = spdySession.getSpdyStream(i2);
        if (spdyStream != null && (spdycb = spdyStream.callBack) != null) {
            spdycb.spdyDataRecvCallback(spdySession, z, j, i, spdyStream.streamContext);
        } else {
            spduLog.Loge("tnet-jni", "[SpdySessionCallBack.spdyDataRecvCallback] - no sessionCallBack.");
        }
        NetTimeGaurd.end("spdyDataRecvCallback", 3, jBegin);
    }

    @Override // org.android.spdy.Intenalcb
    public void spdyDataSendCallback(SpdySession spdySession, boolean z, long j, int i, int i2) {
        Spdycb spdycb;
        spduLog.Logi("tnet-jni", "[SpdySessionCallBack.spdyDataSendCallback] - ");
        SpdyStreamContext spdyStream = spdySession.getSpdyStream(i2);
        if (spdyStream != null && (spdycb = spdyStream.callBack) != null) {
            spdycb.spdyDataSendCallback(spdySession, z, j, i, spdyStream.streamContext);
        } else {
            spduLog.Loge("tnet-jni", "[SpdySessionCallBack.spdyDataSendCallback] - no sessionCallBack.");
        }
    }

    @Override // org.android.spdy.Intenalcb
    public void spdyStreamCloseCallback(SpdySession spdySession, long j, int i, int i2, SuperviseData superviseData) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[SpdySessionCallBack.spdyStreamCloseCallback] - ");
        sb.append(spdySession);
        spduLog.Logi("tnet-jni", StringBuilderCache.release(sb));
        long jBegin = NetTimeGaurd.begin();
        SpdyStreamContext spdyStream = spdySession.getSpdyStream(i2);
        if (spdyStream != null && spdyStream.callBack != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("index=");
            sb2.append(i2);
            sb2.append("    ");
            sb2.append("endtime=");
            sb2.append(System.currentTimeMillis());
            spduLog.Logi("tnet-jni", StringBuilderCache.release(sb2));
            spdyStream.callBack.spdyStreamCloseCallback(spdySession, j, i, spdyStream.streamContext, superviseData);
            spdySession.removeSpdyStream(i2);
        } else {
            spduLog.Loge("tnet-jni", "[SpdySessionCallBack.spdyStreamCloseCallback] - no sessionCallBack.");
        }
        NetTimeGaurd.end("spdyStreamCloseCallback", 3, jBegin);
        NetTimeGaurd.finish(3);
    }

    @Override // org.android.spdy.Intenalcb
    public void spdyCustomControlFrameRecvCallback(SpdySession spdySession, Object obj, int i, int i2, int i3, int i4, byte[] bArr) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[SpdySessionCallBack.spdyCustomControlFrameRecvCallback] - ");
        sb.append(spdySession);
        spduLog.Logi("tnet-jni", StringBuilderCache.release(sb));
        SessionCb sessionCb = spdySession.sessionCallBack;
        if (sessionCb != null) {
            sessionCb.spdyCustomControlFrameRecvCallback(spdySession, obj, i, i2, i3, i4, bArr);
        } else {
            spduLog.Loge("tnet-jni", "[SpdySessionCallBack.spdyCustomControlFrameRecvCallback] - no sessionCallBack.");
        }
    }
}
