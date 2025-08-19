package com.ss.cast.discovery.ssdp;

import com.byted.cast.common.ContextManager;
import com.byted.cast.common.Logger;
import com.byted.cast.linkcommon.cybergarage.cast.CastSSDPPacket;
import com.byted.cast.linkcommon.cybergarage.http.HTTPRequest;
import com.byted.cast.linkcommon.cybergarage.upnp.ssdp.HTTPMUSocket;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.io.IOException;
import java.net.InetAddress;

/* loaded from: classes43.dex */
public class CastSSDPNotifySocket extends HTTPMUSocket implements Runnable {
    public static final String TAG = "CastSSDPNotifySocket";
    public CallbackRunnable _d_p;
    public Thread deviceNotifyThread;
    public CastControlPoint mControlPoint;
    public final boolean receiveBroadcastMessage;

    /* renamed from: com_ss_cast_discovery_ssdp_CastSSDPNotifySocket_-2052070244_java_net_InetAddress_getHostAddress, reason: not valid java name */
    public static String m1029x89671f93(InetAddress inetAddress) {
        if (HeliosOptimize.shouldSkip(102400, inetAddress)) {
            return inetAddress.getHostAddress();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(102400, inetAddress, objArr)) {
            return inetAddress.getHostAddress();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/lang/String;");
        extraInfo.setHashTokenValue(-2052070244);
        extraInfo.psm = 1;
        Result resultPreInvoke = heliosApiHook.preInvoke(102400, "java/net/InetAddress", "getHostAddress", inetAddress, objArr, "java.lang.String", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(102400, "java/net/InetAddress", "getHostAddress", inetAddress, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return (String) resultPreInvoke.getReturnValue();
        }
        String hostAddress = inetAddress.getHostAddress();
        heliosApiHook.postInvoke(102400, "java/net/InetAddress", "getHostAddress", inetAddress, objArr, hostAddress, extraInfo, true);
        return hostAddress;
    }

    public CastControlPoint getControlPoint() {
        return this.mControlPoint;
    }

    @Override // com.byted.cast.linkcommon.cybergarage.upnp.ssdp.HTTPMUSocket
    public boolean close() {
        return super.close();
    }

    public void stop() {
        Logger.d(TAG, " stop");
        this.deviceNotifyThread = null;
    }

    @Override // java.lang.Runnable
    public void run() {
        Thread threadCurrentThread = ThreadMethodProxy.currentThread();
        while (this.deviceNotifyThread == threadCurrentThread) {
            Thread.yield();
            try {
                CastSSDPPacket castSSDPPacketReceiveBDLink = receiveBDLink();
                if (castSSDPPacketReceiveBDLink != null) {
                    InetAddress multicastInetAddress = getMulticastInetAddress();
                    InetAddress hostInetAddress = castSSDPPacketReceiveBDLink.getHostInetAddress();
                    if (multicastInetAddress.equals(hostInetAddress) || (this.receiveBroadcastMessage && "255.255.255.255".equals(m1029x89671f93(hostInetAddress)))) {
                        CastControlPoint castControlPoint = this.mControlPoint;
                        if (castControlPoint != null) {
                            castControlPoint.notifyReceived(castSSDPPacketReceiveBDLink);
                        }
                    } else {
                        Logger.d(TAG, " Invalidate Multicast Received from IP " + multicastInetAddress + " on " + hostInetAddress);
                    }
                }
            } catch (IOException e) {
                CatcherTrace.reportThrowable(e, "c.s.cas.dis.ssdp.CastSSDPNotifySocket", "ru", "java/io/IOException", ProfileManager.VERSION);
                Logger.d(TAG, " receive notify exception " + e.getMessage());
                return;
            }
        }
    }

    public void start() {
        StringBuffer stringBuffer = new StringBuffer("BDLinkSSDPNotifySocket/");
        String localAddress = getLocalAddress();
        if (localAddress != null && localAddress.length() > 0) {
            stringBuffer.append(getLocalAddress());
            stringBuffer.append(':');
            stringBuffer.append(getLocalPort());
            stringBuffer.append(" -> ");
            stringBuffer.append(getMulticastAddress());
            stringBuffer.append(':');
            stringBuffer.append(getMulticastPort());
            stringBuffer.append(TAG);
        }
        String str = TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" start:");
        sb.append((Object) stringBuffer);
        Logger.d(str, StringBuilderCache.release(sb));
        TransmitThread transmitThread = new TransmitThread(this, stringBuffer.toString());
        this.deviceNotifyThread = transmitThread;
        ThreadMethodProxy.start(transmitThread);
    }

    public void setControlPoint(CastControlPoint castControlPoint) {
        this.mControlPoint = castControlPoint;
    }

    public boolean open(String str) {
        setMulticastInetAddress("239.250.250.250", 1900);
        return super.open("239.250.250.250", 1900, str);
    }

    public boolean post(CastSSDPNotifyRequest castSSDPNotifyRequest) {
        castSSDPNotifyRequest.setHost("239.250.250.250", 1900);
        setMulticastInetAddress("239.250.250.250", 1900);
        return post((HTTPRequest) castSSDPNotifyRequest);
    }

    public CastSSDPNotifySocket(ContextManager.CastContext castContext, boolean z) {
        super(castContext);
        this.receiveBroadcastMessage = z;
    }

    public boolean post(CastSSDPNotifyRequest castSSDPNotifyRequest, String str, int i) {
        castSSDPNotifyRequest.setHost("239.250.250.250", 1900);
        setMulticastInetAddress("239.250.250.250", 1900);
        return post((HTTPRequest) castSSDPNotifyRequest, str, i);
    }

    public boolean postWithBroadcast(CastSSDPNotifyRequest castSSDPNotifyRequest, String str, int i) {
        castSSDPNotifyRequest.setHost("255.255.255.255", 1900);
        setMulticastInetAddress("255.255.255.255", 1900);
        return postWithBroadcast((HTTPRequest) castSSDPNotifyRequest, str, i);
    }
}
