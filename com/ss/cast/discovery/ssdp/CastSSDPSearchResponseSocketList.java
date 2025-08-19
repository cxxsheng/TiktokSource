package com.ss.cast.discovery.ssdp;

import com.byted.cast.common.ContextManager;
import com.byted.cast.linkcommon.cybergarage.net.HostInterface;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.net.InetAddress;
import java.util.ArrayList;
import java.util.Vector;

/* loaded from: classes43.dex */
public class CastSSDPSearchResponseSocketList extends Vector {
    public static final String TAG = "CastSSDPSearchResponseSocketList";
    public InetAddress[] binds;
    public ContextManager.CastContext mCastContext;

    public static String com_ss_cast_discovery_ssdp_CastSSDPSearchResponseSocketList_1656397974_java_net_InetAddress_getHostAddress(InetAddress inetAddress) {
        if (HeliosOptimize.shouldSkip(102400, inetAddress)) {
            return inetAddress.getHostAddress();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(102400, inetAddress, objArr)) {
            return inetAddress.getHostAddress();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/lang/String;");
        extraInfo.setHashTokenValue(1656397974);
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

    public boolean open() {
        return open(1900);
    }

    public void close() {
        int size = size();
        for (int i = 0; i < size; i++) {
            getSSDPSearchResponseSocket(i).close();
        }
        clear();
    }

    public void start() {
        int size = size();
        for (int i = 0; i < size; i++) {
            getSSDPSearchResponseSocket(i).start();
        }
    }

    public void stop() {
        int size = size();
        for (int i = 0; i < size; i++) {
            getSSDPSearchResponseSocket(i).stop();
        }
    }

    public CastSSDPSearchResponseSocket getSSDPSearchResponseSocket(int i) {
        return (CastSSDPSearchResponseSocket) get(i);
    }

    public void setControlPoint(CastControlPoint castControlPoint) {
        int size = size();
        for (int i = 0; i < size; i++) {
            getSSDPSearchResponseSocket(i).setControlPoint(castControlPoint);
        }
    }

    public boolean open(int i) {
        String[] strArr;
        InetAddress[] inetAddressArr = this.binds;
        if (inetAddressArr != null) {
            strArr = new String[inetAddressArr.length];
            for (int i2 = 0; i2 < inetAddressArr.length; i2++) {
                strArr[i2] = com_ss_cast_discovery_ssdp_CastSSDPSearchResponseSocketList_1656397974_java_net_InetAddress_getHostAddress(inetAddressArr[i2]);
            }
        } else {
            ArrayList<String> hostAddresses = HostInterface.getHostAddresses();
            int size = hostAddresses.size();
            strArr = new String[size];
            for (int i3 = 0; i3 < size; i3++) {
                strArr[i3] = hostAddresses.get(i3);
            }
        }
        if (strArr.length == 0) {
            return false;
        }
        for (String str : strArr) {
            try {
                CastSSDPSearchResponseSocket castSSDPSearchResponseSocket = new CastSSDPSearchResponseSocket(this.mCastContext);
                castSSDPSearchResponseSocket.open(str, i);
                add(castSSDPSearchResponseSocket);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.cas.dis.ssdp.CastSSDPSearchResponseSocketList", "op", "java/lang/Exception", ProfileManager.VERSION);
                stop();
                close();
                clear();
                return false;
            }
        }
        return true;
    }

    public CastSSDPSearchResponseSocketList(ContextManager.CastContext castContext, InetAddress[] inetAddressArr) {
        this.mCastContext = castContext;
        this.binds = inetAddressArr;
    }

    public boolean post(CastSSDPSearchRequest castSSDPSearchRequest, boolean z) {
        int size = size();
        boolean z2 = true;
        for (int i = 0; i < size; i++) {
            if (i < size()) {
                CastSSDPSearchResponseSocket sSDPSearchResponseSocket = getSSDPSearchResponseSocket(i);
                String localAddress = sSDPSearchResponseSocket.getLocalAddress();
                castSSDPSearchRequest.setLocalAddress(localAddress);
                if (!HostInterface.isIPv6Address(localAddress)) {
                    if (!sSDPSearchResponseSocket.post("239.250.250.250", 1900, castSSDPSearchRequest)) {
                        z2 = false;
                    }
                    if (z && !sSDPSearchResponseSocket.post("255.255.255.255", 1900, castSSDPSearchRequest)) {
                        z2 = false;
                    }
                }
            }
        }
        return z2;
    }
}
