package com.ss.cast.discovery.ssdp;

import com.byted.cast.common.ContextManager;
import com.byted.cast.common.Logger;
import com.byted.cast.linkcommon.cybergarage.cast.CastSSDPPacket;
import com.byted.cast.linkcommon.cybergarage.upnp.ssdp.HTTPUSocket;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.io.IOException;
import java.net.DatagramSocket;
import java.net.InetAddress;

/* loaded from: classes43.dex */
public class CastSSDPSearchResponseSocket extends HTTPUSocket implements Runnable {
    public static final String TAG = "CastSSDPSearchResponseSocket";
    public CallbackRunnable _d_p;
    public Thread deviceSearchResponseThread;
    public CastControlPoint mControlPoint;

    public CastControlPoint getControlPoint() {
        return this.mControlPoint;
    }

    public void stop() {
        Logger.d(TAG, " stop");
        this.deviceSearchResponseThread = null;
    }

    @Override // java.lang.Runnable
    public void run() throws IOException {
        Thread threadCurrentThread = ThreadMethodProxy.currentThread();
        CastControlPoint controlPoint = getControlPoint();
        while (this.deviceSearchResponseThread == threadCurrentThread) {
            Thread.yield();
            CastSSDPPacket castSSDPPacketReceiveBDlink = receiveBDlink();
            if (castSSDPPacketReceiveBDlink != null) {
                String str = TAG;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(" receive search package ");
                sb.append(castSSDPPacketReceiveBDlink);
                Logger.d(str, StringBuilderCache.release(sb));
                if (controlPoint != null) {
                    controlPoint.searchResponseReceived(castSSDPPacketReceiveBDlink);
                }
            } else {
                return;
            }
        }
    }

    public void start() {
        InetAddress localAddress;
        StringBuffer stringBuffer = new StringBuffer("CastSSDPSearchResponseSocket/");
        DatagramSocket datagramSocket = getDatagramSocket();
        if (datagramSocket != null && (localAddress = datagramSocket.getLocalAddress()) != null) {
            stringBuffer.append(localAddress);
            stringBuffer.append(':');
            stringBuffer.append(datagramSocket.getLocalPort());
        }
        if (this.deviceSearchResponseThread != null) {
            return;
        }
        String str = TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" start:");
        sb.append((Object) stringBuffer);
        Logger.d(str, StringBuilderCache.release(sb));
        TransmitThread transmitThread = new TransmitThread(this, stringBuffer.toString());
        this.deviceSearchResponseThread = transmitThread;
        ThreadMethodProxy.start(transmitThread);
    }

    public void setControlPoint(CastControlPoint castControlPoint) {
        this.mControlPoint = castControlPoint;
    }

    public CastSSDPSearchResponseSocket(ContextManager.CastContext castContext) {
        super(castContext);
        setControlPoint(null);
    }

    public boolean post(String str, int i, CastSSDPSearchResponse castSSDPSearchResponse) {
        return post(str, i, castSSDPSearchResponse.getHeader(), "", false);
    }

    public boolean post(String str, int i, CastSSDPSearchRequest castSSDPSearchRequest) {
        String str2 = TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" post search request addr:");
        sb.append(str);
        sb.append(", port:");
        sb.append(i);
        sb.append(", req:");
        sb.append(castSSDPSearchRequest.toString());
        Logger.d(str2, StringBuilderCache.release(sb));
        return post(str, i, castSSDPSearchRequest.toString(), "", false);
    }
}
