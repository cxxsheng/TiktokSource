package com.ss.cast.discovery.ssdp;

import com.byted.cast.common.ContextManager;
import com.byted.cast.common.Logger;
import com.byted.cast.linkcommon.cybergarage.cast.CastSSDPPacket;
import com.byted.cast.linkcommon.cybergarage.net.HostInterface;
import com.byted.cast.linkcommon.cybergarage.upnp.device.SearchListener;
import com.byted.cast.linkcommon.cybergarage.upnp.ssdp.HTTPMUSocket;
import com.byted.cast.linkcommon.cybergarage.upnp.ssdp.SSDP;
import com.byted.cast.linkcommon.cybergarage.util.ListenerList;
import com.byted.cast.linkcommon.cybergarage.util.TimerUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.io.IOException;
import java.net.Inet4Address;
import java.net.Inet6Address;

/* loaded from: classes43.dex */
public class CastSSDPSearchSocket extends HTTPMUSocket implements Runnable {
    public static final String TAG = "CastSSDPSearchSocket";
    public CallbackRunnable _d_p;
    public ListenerList deviceSearchListenerList;
    public Thread deviceSearchThread;
    public boolean useIPv6Address;

    public void stop() throws IOException {
        Logger.d(TAG, "stop");
        close();
        this.deviceSearchThread = null;
    }

    @Override // java.lang.Runnable
    public void run() throws InterruptedException {
        Thread threadCurrentThread = ThreadMethodProxy.currentThread();
        while (this.deviceSearchThread == threadCurrentThread) {
            Thread.yield();
            try {
                CastSSDPPacket castSSDPPacketReceiveBDLink = receiveBDLink();
                if (castSSDPPacketReceiveBDLink != null) {
                    TimerUtil.waitTime(5);
                    if (castSSDPPacketReceiveBDLink.isDiscover()) {
                        performSearchListener(castSSDPPacketReceiveBDLink);
                    }
                }
            } catch (IOException e) {
                CatcherTrace.reportThrowable(e, "c.s.cas.dis.ssdp.CastSSDPSearchSocket", "ru", "java/io/IOException", ProfileManager.VERSION);
                return;
            }
        }
    }

    public void start() {
        StringBuffer stringBuffer = new StringBuffer("BDLinkSSDPSearchSocket/");
        String localAddress = getLocalAddress();
        if (localAddress != null && localAddress.length() > 0) {
            stringBuffer.append(getLocalAddress());
            stringBuffer.append(':');
            stringBuffer.append(getLocalPort());
            stringBuffer.append(" -> ");
            stringBuffer.append(getMulticastAddress());
            stringBuffer.append(':');
            stringBuffer.append(getMulticastPort());
        }
        String str = TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("will start thread:");
        sb.append(stringBuffer.toString());
        Logger.d(str, StringBuilderCache.release(sb));
        TransmitThread transmitThread = new TransmitThread(this, stringBuffer.toString());
        this.deviceSearchThread = transmitThread;
        ThreadMethodProxy.start(transmitThread);
    }

    public void addSearchListener(SearchListener searchListener) {
        this.deviceSearchListenerList.add(searchListener);
    }

    public void removeSearchListener(SearchListener searchListener) {
        this.deviceSearchListenerList.remove(searchListener);
    }

    public boolean open(Inet4Address inet4Address) {
        this.useIPv6Address = false;
        return open("239.255.255.250", 1900, inet4Address);
    }

    public boolean open(Inet6Address inet6Address) {
        this.useIPv6Address = true;
        return open(SSDP.getIPv6Address(), 1900, inet6Address);
    }

    public void performSearchListener(CastSSDPPacket castSSDPPacket) {
        int size = this.deviceSearchListenerList.size();
        for (int i = 0; i < size; i++) {
            ((SearchListener) this.deviceSearchListenerList.get(i)).bdlinkDeviceSearchReceived(castSSDPPacket);
        }
    }

    public boolean open(String str) {
        String iPv6Address;
        this.useIPv6Address = false;
        if (HostInterface.isIPv6Address(str)) {
            iPv6Address = SSDP.getIPv6Address();
            this.useIPv6Address = true;
        } else {
            iPv6Address = "239.255.255.250";
        }
        return open(iPv6Address, 1900, str);
    }

    public boolean open(String str, String str2) {
        if (HostInterface.isIPv6Address(str) && HostInterface.isIPv6Address(str2)) {
            this.useIPv6Address = true;
        } else if (HostInterface.isIPv4Address(str) && HostInterface.isIPv4Address(str2)) {
            this.useIPv6Address = false;
        } else {
            throw new IllegalArgumentException("Cannot open a UDP Socket for IPv6 address on IPv4 interface or viceversa");
        }
        return open(str2, 1900, str);
    }

    public CastSSDPSearchSocket(ContextManager.CastContext castContext, String str, int i, String str2) {
        super(castContext);
        this.deviceSearchListenerList = new ListenerList();
        this.deviceSearchThread = null;
        open(str, str2);
    }
}
