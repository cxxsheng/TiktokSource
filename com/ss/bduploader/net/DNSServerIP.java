package com.ss.bduploader.net;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import java.net.InetAddress;
import java.net.UnknownHostException;

/* loaded from: classes3.dex */
public class DNSServerIP {
    public static volatile String mServerIP;
    public static volatile long mServerIPTime;

    public static String getDNSServerIP() {
        updateDNSServerIP();
        return mServerIP;
    }

    public static void updateDNSServerIP() {
        if (System.currentTimeMillis() - mServerIPTime < Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL) {
            return;
        }
        BDUploadThreadPool.addExecuteTask(new Runnable() { // from class: com.ss.bduploader.net.DNSServerIP.1
            public CallbackRunnable _d_p;

            /* renamed from: com_ss_bduploader_net_DNSServerIP$1_-1357674032_java_net_InetAddress_getHostAddress, reason: not valid java name */
            public static String m1007x13d2e453(InetAddress inetAddress) {
                if (HeliosOptimize.shouldSkip(102400, inetAddress)) {
                    return inetAddress.getHostAddress();
                }
                Object[] objArr = new Object[0];
                if (HeliosOptimize.shouldSkip(102400, inetAddress, objArr)) {
                    return inetAddress.getHostAddress();
                }
                HeliosApiHook heliosApiHook = new HeliosApiHook();
                ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/lang/String;");
                extraInfo.setHashTokenValue(-1357674032);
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

            @Override // java.lang.Runnable
            public void run() throws UnknownHostException {
                try {
                    InetAddress byName = InetAddress.getByName("whoami.akamai.net");
                    if (byName != null) {
                        DNSServerIP.mServerIP = m1007x13d2e453(byName);
                        DNSServerIP.mServerIPTime = System.currentTimeMillis();
                    }
                } catch (UnknownHostException e) {
                    CatcherTrace.reportThrowable(e, "c.s.bdu.ne.DNSServerIP$1", "ru", "java/net/UnknownHostException", ProfileManager.VERSION);
                }
            }
        });
    }
}
