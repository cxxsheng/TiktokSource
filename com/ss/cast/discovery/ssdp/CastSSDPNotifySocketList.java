package com.ss.cast.discovery.ssdp;

import com.byted.cast.common.ContextManager;
import com.byted.cast.linkcommon.cybergarage.net.HostInterface;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import java.io.IOException;
import java.net.InetAddress;
import java.util.ArrayList;
import java.util.Vector;

/* loaded from: classes43.dex */
public class CastSSDPNotifySocketList extends Vector {
    public InetAddress[] binds;
    public ContextManager.CastContext mCastContext;

    /* renamed from: com_ss_cast_discovery_ssdp_CastSSDPNotifySocketList_-1053249113_java_net_InetAddress_getHostAddress, reason: not valid java name */
    public static String m1030x2ae21be6(InetAddress inetAddress) {
        if (HeliosOptimize.shouldSkip(102400, inetAddress)) {
            return inetAddress.getHostAddress();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(102400, inetAddress, objArr)) {
            return inetAddress.getHostAddress();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/lang/String;");
        extraInfo.setHashTokenValue(-1053249113);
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

    public void close() throws IOException {
        int size = size();
        for (int i = 0; i < size; i++) {
            getSSDPNotifySocket(i).close();
        }
        clear();
    }

    public void start() {
        int size = size();
        for (int i = 0; i < size; i++) {
            getSSDPNotifySocket(i).start();
        }
    }

    public void stop() {
        int size = size();
        for (int i = 0; i < size; i++) {
            getSSDPNotifySocket(i).stop();
        }
    }

    public CastSSDPNotifySocket getSSDPNotifySocket(int i) {
        return (CastSSDPNotifySocket) get(i);
    }

    public void setControlPoint(CastControlPoint castControlPoint) {
        int size = size();
        for (int i = 0; i < size; i++) {
            getSSDPNotifySocket(i).setControlPoint(castControlPoint);
        }
    }

    public boolean open(boolean z) {
        String[] strArr;
        InetAddress[] inetAddressArr = this.binds;
        if (inetAddressArr != null) {
            strArr = new String[inetAddressArr.length];
            for (int i = 0; i < inetAddressArr.length; i++) {
                strArr[i] = m1030x2ae21be6(inetAddressArr[i]);
            }
        } else {
            ArrayList<String> hostAddresses = HostInterface.getHostAddresses();
            strArr = new String[hostAddresses.size()];
            for (int i2 = 0; i2 < hostAddresses.size(); i2++) {
                strArr[i2] = hostAddresses.get(i2);
            }
        }
        if (strArr.length == 0) {
            return false;
        }
        for (int i3 = 0; i3 < strArr.length; i3++) {
            if (strArr[i3] != null) {
                CastSSDPNotifySocket castSSDPNotifySocket = new CastSSDPNotifySocket(this.mCastContext, z);
                castSSDPNotifySocket.open(strArr[i3]);
                add(castSSDPNotifySocket);
            }
        }
        return true;
    }

    public CastSSDPNotifySocketList(ContextManager.CastContext castContext, InetAddress[] inetAddressArr) {
        this.mCastContext = castContext;
        this.binds = inetAddressArr;
    }
}
