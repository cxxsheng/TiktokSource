package org.android.spdy;

import android.os.Handler;
import android.os.HandlerThread;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.concurrent.atomic.AtomicBoolean;
import org.android.spdy.ProtectedPointer;

/* loaded from: classes3.dex */
public final class SpdySession {
    public static volatile int count;
    public SpdyAgent agent;
    public String authority;
    public String domain;
    public Handler handler;
    public Intenalcb intenalcb;
    public int mode;
    public ProtectedPointer pptr4sessionNativePtr;
    public int pubkey_seqnum;
    public SessionCb sessionCallBack;
    public volatile long sessionNativePtr;
    public NetSparseArray<SpdyStreamContext> spdyStream;
    public HandlerThread thread;
    public Object userData;
    public AtomicBoolean closed = new AtomicBoolean();
    public boolean sessionClearedFromSessionMgr = false;
    public Object lock = new Object();
    public int streamcount = 1;
    public volatile int refcount = 1;

    private native int sendCustomControlFrameN(long j, int i, int i2, int i3, int i4, byte[] bArr);

    private native int sendHeadersN(long j, int i, String[] strArr, boolean z);

    private native int setOptionN(long j, int i, int i2);

    private native int streamCloseN(long j, int i, int i2);

    private native int streamSendDataN(long j, int i, byte[] bArr, int i2, int i3, boolean z);

    private native int submitBioPingN(long j);

    private native int submitPingN(long j);

    private native int submitRequestN(long j, String str, byte b, String[] strArr, byte[] bArr, boolean z, int i, int i2, int i3);

    public native int NotifyNotInvokeAnyMoreN(long j);

    private String getAuthority() {
        return this.authority;
    }

    public String getDomain() {
        return this.domain;
    }

    public Handler getMsgHandler() {
        return this.handler;
    }

    public int getRefCount() {
        return this.refcount;
    }

    public long getSessionNativePtr() {
        return this.sessionNativePtr;
    }

    public SpdyAgent getSpdyAgent() {
        return this.agent;
    }

    public Object getUserData() {
        return this.userData;
    }

    public void increRefCount() {
        this.refcount++;
    }

    public void releasePptr() {
        this.pptr4sessionNativePtr.release();
    }

    public int closeInternal() {
        if (!this.closed.getAndSet(true)) {
            return closeprivate();
        }
        return 0;
    }

    public int cleanUp() {
        spduLog.Logd("tnet-jni", "[SpdySession.cleanUp] - ");
        if (!this.closed.getAndSet(true)) {
            this.agent.removeSession(this);
            return closeprivate();
        }
        return 0;
    }

    public void clearAllStreamCb() {
        spduLog.Logd("tnet-jni", "[SpdySession.clearAllStreamCb] - ");
        synchronized (this.lock) {
            this.spdyStream.clear();
        }
    }

    public SpdyStreamContext[] getAllStreamCb() {
        SpdyStreamContext[] spdyStreamContextArr;
        synchronized (this.lock) {
            int size = this.spdyStream.size();
            if (size > 0) {
                spdyStreamContextArr = new SpdyStreamContext[size];
                this.spdyStream.toArray(spdyStreamContextArr);
            } else {
                spdyStreamContextArr = null;
            }
        }
        return spdyStreamContextArr;
    }

    public void sessionIsOpen() {
        if (!this.closed.get()) {
        } else {
            throw new SpdyErrorException("session is already closed: -1104", -1104);
        }
    }

    public int submitBioPing() {
        int iSubmitBioPingN;
        sessionIsOpen();
        if (this.pptr4sessionNativePtr.enter()) {
            iSubmitBioPingN = submitBioPingN(this.sessionNativePtr);
            this.pptr4sessionNativePtr.exit();
            if (iSubmitBioPingN == 0) {
                return iSubmitBioPingN;
            }
        } else {
            iSubmitBioPingN = -2001;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("submitBioPing error: ");
        sb.append(iSubmitBioPingN);
        throw new SpdyErrorException(StringBuilderCache.release(sb), iSubmitBioPingN);
    }

    public int submitPing() {
        int iSubmitPingN;
        sessionIsOpen();
        if (this.pptr4sessionNativePtr.enter()) {
            iSubmitPingN = submitPingN(this.sessionNativePtr);
            this.pptr4sessionNativePtr.exit();
            if (iSubmitPingN == 0) {
                return iSubmitPingN;
            }
        } else {
            iSubmitPingN = -2001;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("submitPing error: ");
        sb.append(iSubmitPingN);
        throw new SpdyErrorException(StringBuilderCache.release(sb), iSubmitPingN);
    }

    private int closeprivate() {
        synchronized (this.lock) {
            if (!this.sessionClearedFromSessionMgr) {
                this.agent.clearSpdySession(this.authority, this.domain, this.mode);
                this.sessionClearedFromSessionMgr = true;
            }
        }
        synchronized (this.lock) {
            SpdyStreamContext[] allStreamCb = getAllStreamCb();
            if (allStreamCb != null) {
                for (SpdyStreamContext spdyStreamContext : allStreamCb) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("[SpdySessionCallBack.spdyStreamCloseCallback] unfinished stm=");
                    sb.append(spdyStreamContext.streamId);
                    spduLog.Logi("tnet-jni", StringBuilderCache.release(sb));
                    spdyStreamContext.callBack.spdyStreamCloseCallback(this, spdyStreamContext.streamId, -2001, spdyStreamContext.streamContext, null);
                }
            }
            this.spdyStream.clear();
        }
        return 0;
    }

    public int closeSession() {
        int iCloseSession;
        spduLog.Logd("tnet-jni", "[SpdySession.closeSession] - ");
        synchronized (this.lock) {
            iCloseSession = 0;
            if (!this.sessionClearedFromSessionMgr) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[SpdySession.closeSession] - ");
                sb.append(this.authority);
                spduLog.Logd("tnet-jni", StringBuilderCache.release(sb));
                this.agent.clearSpdySession(this.authority, this.domain, this.mode);
                this.sessionClearedFromSessionMgr = true;
                try {
                    if (this.pptr4sessionNativePtr.enter()) {
                        try {
                            iCloseSession = this.agent.closeSession(this.sessionNativePtr);
                            this.pptr4sessionNativePtr.exit();
                        } catch (UnsatisfiedLinkError e) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                            this.pptr4sessionNativePtr.exit();
                        }
                    } else {
                        iCloseSession = -2001;
                    }
                } catch (Throwable th) {
                    this.pptr4sessionNativePtr.exit();
                    throw th;
                }
            }
        }
        return iCloseSession;
    }

    public void setSessionNativePtr(long j) {
        this.sessionNativePtr = j;
    }

    public void removeSpdyStream(int i) {
        if (i > 0) {
            synchronized (this.lock) {
                this.spdyStream.remove(i);
            }
        }
    }

    public SpdyStreamContext getSpdyStream(int i) {
        SpdyStreamContext spdyStreamContext;
        if (i > 0) {
            synchronized (this.lock) {
                spdyStreamContext = this.spdyStream.get(i);
            }
            return spdyStreamContext;
        }
        return null;
    }

    public int putSpdyStreamCtx(SpdyStreamContext spdyStreamContext) {
        int i;
        synchronized (this.lock) {
            i = this.streamcount;
            this.streamcount = i + 1;
            this.spdyStream.put(i, spdyStreamContext);
        }
        return i;
    }

    public int setOption(int i, int i2) {
        int optionN;
        sessionIsOpen();
        if (this.pptr4sessionNativePtr.enter()) {
            optionN = setOptionN(this.sessionNativePtr, i, i2);
            this.pptr4sessionNativePtr.exit();
            if (optionN == 0) {
                return optionN;
            }
        } else {
            optionN = -2001;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setOption error: ");
        sb.append(optionN);
        throw new SpdyErrorException(StringBuilderCache.release(sb), optionN);
    }

    public int streamReset(long j, int i) {
        int iStreamCloseN;
        sessionIsOpen();
        spduLog.Logd("tnet-jni", "[SpdySession.streamReset] - ");
        if (this.pptr4sessionNativePtr.enter()) {
            iStreamCloseN = streamCloseN(this.sessionNativePtr, (int) j, i);
            this.pptr4sessionNativePtr.exit();
            if (iStreamCloseN == 0) {
                return iStreamCloseN;
            }
        } else {
            iStreamCloseN = -2001;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("streamReset error: ");
        sb.append(iStreamCloseN);
        throw new SpdyErrorException(StringBuilderCache.release(sb), iStreamCloseN);
    }

    public int submitRequest(SpdyRequest spdyRequest, SpdyDataProvider spdyDataProvider, Object obj, Spdycb spdycb) {
        boolean z;
        int iSubmitRequestN;
        if (spdyRequest != null && obj != null && spdyRequest.getAuthority() != null) {
            sessionIsOpen();
            byte[] bArrDataproviderToByteArray = SpdyAgent.dataproviderToByteArray(spdyRequest, spdyDataProvider);
            if (bArrDataproviderToByteArray != null && bArrDataproviderToByteArray.length <= 0) {
                bArrDataproviderToByteArray = null;
            }
            if (spdyDataProvider != null) {
                z = spdyDataProvider.finished;
            } else {
                z = true;
            }
            SpdyStreamContext spdyStreamContext = new SpdyStreamContext(obj, spdycb);
            int iPutSpdyStreamCtx = putSpdyStreamCtx(spdyStreamContext);
            String[] strArrMapToByteArray = SpdyAgent.mapToByteArray(spdyRequest.getHeaders());
            StringBuilder sb = StringBuilderCache.get();
            sb.append("index=");
            sb.append(iPutSpdyStreamCtx);
            sb.append("  ");
            sb.append("starttime=");
            sb.append(System.currentTimeMillis());
            spduLog.Logi("tnet-jni", StringBuilderCache.release(sb));
            if (this.pptr4sessionNativePtr.enter()) {
                iSubmitRequestN = submitRequestN(this.sessionNativePtr, spdyRequest.getUrlPath(), (byte) spdyRequest.getPriority(), strArrMapToByteArray, bArrDataproviderToByteArray, z, iPutSpdyStreamCtx, spdyRequest.getRequestTimeoutMs(), spdyRequest.getRequestRdTimeoutMs());
                this.pptr4sessionNativePtr.exit();
            } else {
                iSubmitRequestN = -2001;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("index=");
            sb2.append(iPutSpdyStreamCtx);
            sb2.append("  ");
            sb2.append(" calltime=");
            sb2.append(System.currentTimeMillis());
            spduLog.Logi("tnet-jni", StringBuilderCache.release(sb2));
            if (iSubmitRequestN >= 0) {
                spdyStreamContext.streamId = iSubmitRequestN;
                return iSubmitRequestN;
            }
            removeSpdyStream(iPutSpdyStreamCtx);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("submitRequest error: ");
            sb3.append(iSubmitRequestN);
            throw new SpdyErrorException(StringBuilderCache.release(sb3), iSubmitRequestN);
        }
        throw new SpdyErrorException("submitRequest error: -1102", -1102);
    }

    public int sendCustomControlFrame(int i, int i2, int i3, int i4, byte[] bArr) {
        int iSendCustomControlFrameN;
        byte[] bArr2 = bArr;
        sessionIsOpen();
        if (bArr2 != null && bArr2.length <= 0) {
            bArr2 = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[sendCustomControlFrame] - type: ");
        sb.append(i2);
        spduLog.Logi("tnet-jni", StringBuilderCache.release(sb));
        if (this.pptr4sessionNativePtr.enter()) {
            iSendCustomControlFrameN = sendCustomControlFrameN(this.sessionNativePtr, i, i2, i3, i4, bArr2);
            this.pptr4sessionNativePtr.exit();
            if (iSendCustomControlFrameN == 0) {
                return iSendCustomControlFrameN;
            }
        } else {
            iSendCustomControlFrameN = -2001;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("sendCustomControlFrame error: ");
        sb2.append(iSendCustomControlFrameN);
        throw new SpdyErrorException(StringBuilderCache.release(sb2), iSendCustomControlFrameN);
    }

    public SpdySession(long j, SpdyAgent spdyAgent, String str, String str2, SessionCb sessionCb, int i, int i2, Object obj) {
        this.spdyStream = null;
        this.sessionCallBack = null;
        this.pubkey_seqnum = 0;
        this.userData = null;
        this.sessionNativePtr = j;
        ProtectedPointer protectedPointer = new ProtectedPointer(this);
        this.pptr4sessionNativePtr = protectedPointer;
        protectedPointer.setHow2close(new ProtectedPointer.ProtectedPointerOnClose() { // from class: org.android.spdy.SpdySession.1
            @Override // org.android.spdy.ProtectedPointer.ProtectedPointerOnClose
            public void close(Object obj2) {
                SpdySession spdySession = (SpdySession) obj2;
                spdySession.NotifyNotInvokeAnyMoreN(spdySession.sessionNativePtr);
                spdySession.setSessionNativePtr(0L);
            }
        });
        this.agent = spdyAgent;
        this.authority = str;
        this.intenalcb = new SpdySessionCallBack();
        this.domain = str2;
        this.spdyStream = new NetSparseArray<>(5);
        this.sessionCallBack = sessionCb;
        this.pubkey_seqnum = i2;
        this.mode = i;
        this.userData = obj;
        this.closed.set(false);
    }
}
