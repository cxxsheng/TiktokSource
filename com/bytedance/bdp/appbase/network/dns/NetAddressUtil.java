package com.bytedance.bdp.appbase.network.dns;

import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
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
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.Inet4Address;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.util.Enumeration;

/* loaded from: classes3.dex */
public final class NetAddressUtil {
    public static Enumeration LIZ(NetworkInterface networkInterface) {
        if (HeliosOptimize.shouldSkip(100031, networkInterface)) {
            return networkInterface.getInetAddresses();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(100031, networkInterface, objArr)) {
            return networkInterface.getInetAddresses();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/util/Enumeration;");
        extraInfo.setHashTokenValue(105250358);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100031, "java/net/NetworkInterface", "getInetAddresses", networkInterface, objArr, "java.util.Enumeration", extraInfo);
        return resultPreInvoke.isIntercept() ? (Enumeration) resultPreInvoke.getReturnValue() : networkInterface.getInetAddresses();
    }

    public static Enumeration LIZIZ() {
        if (HeliosOptimize.shouldSkip(100016, NetworkInterface.class)) {
            return NetworkInterface.getNetworkInterfaces();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(100016, NetworkInterface.class, objArr)) {
            return NetworkInterface.getNetworkInterfaces();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/util/Enumeration;");
        extraInfo.setHashTokenValue(105250358);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100016, "java/net/NetworkInterface", "getNetworkInterfaces", NetworkInterface.class, objArr, "java.util.Enumeration", extraInfo);
        return resultPreInvoke.isIntercept() ? (Enumeration) resultPreInvoke.getReturnValue() : NetworkInterface.getNetworkInterfaces();
    }

    public static Boolean isInIPv4() {
        try {
            Enumeration enumerationLIZIZ = LIZIZ();
            while (enumerationLIZIZ.hasMoreElements()) {
                Enumeration enumerationLIZ = LIZ((NetworkInterface) enumerationLIZIZ.nextElement());
                while (enumerationLIZ.hasMoreElements()) {
                    InetAddress inetAddress = (InetAddress) enumerationLIZ.nextElement();
                    if (!inetAddress.isLoopbackAddress() && (inetAddress instanceof Inet4Address)) {
                        return Boolean.TRUE;
                    }
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.app.n.dn.net6", "isinipv4", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("NetAddressUtil", e);
        }
        return Boolean.FALSE;
    }

    public static Boolean isInLocalNetwork(String str) {
        final Process processCom_ss_android_ugc_aweme_lancet_ExecLancet_exec;
        TransmitThread transmitThread;
        if (str != null && !str.isEmpty()) {
            try {
                Runtime runtime = Runtime.getRuntime();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("ping -c 1 ");
                sb.append(str);
                processCom_ss_android_ugc_aweme_lancet_ExecLancet_exec = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ExecLancet_exec(runtime, StringBuilderCache.release(sb));
                transmitThread = new TransmitThread(new Runnable() { // from class: X.02jJ
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() throws IOException {
                        String line;
                        try {
                            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(processCom_ss_android_ugc_aweme_lancet_ExecLancet_exec.getInputStream()));
                            do {
                                line = bufferedReader.readLine();
                                if (line == null) {
                                    break;
                                }
                            } while (!line.contains("bytes from"));
                            bufferedReader.close();
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.bd.app.n.dn.NetAddressUtil$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                            BdpLogger.e("NetAddressUtil", e);
                        }
                    }
                });
                ThreadMethodProxy.start(transmitThread);
                ThreadMethodProxy.join(transmitThread, 1000L);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.bd.app.n.dn.net6", "isinlocnet", "java/lang/Exception", ProfileManager.VERSION);
                BdpLogger.e("NetAddressUtil", e);
            }
            if (!ThreadMethodProxy.isAlive(transmitThread) && processCom_ss_android_ugc_aweme_lancet_ExecLancet_exec.waitFor() == 0) {
                return Boolean.TRUE;
            }
            processCom_ss_android_ugc_aweme_lancet_ExecLancet_exec.destroy();
            return Boolean.FALSE;
        }
        return Boolean.FALSE;
    }

    public static Boolean isLanIp(String str) {
        if (str != null && !str.isEmpty()) {
            String[] strArrSplit = str.split("\\.");
            if (strArrSplit.length != 4) {
                return Boolean.FALSE;
            }
            Integer[] numArr = new Integer[4];
            boolean z = false;
            for (int i = 0; i < 4; i++) {
                try {
                    Integer numValueOf = Integer.valueOf(Integer.parseInt(strArrSplit[i]));
                    numArr[i] = numValueOf;
                    if (numValueOf.intValue() < 0 || numArr[i].intValue() > 255) {
                        return Boolean.FALSE;
                    }
                } catch (NumberFormatException e) {
                    CatcherTrace.reportThrowable(e, "c.b.bd.app.n.dn.net6", "islan5ip", "java/lang/NumberFormatException", ProfileManager.VERSION);
                    return Boolean.FALSE;
                }
            }
            if (numArr[0].intValue() == 10 || ((numArr[0].intValue() == 172 && numArr[1].intValue() >= 16 && numArr[1].intValue() <= 31) || ((numArr[0].intValue() == 192 && numArr[1].intValue() == 168) || (numArr[0].intValue() == 100 && numArr[1].intValue() >= 64 && numArr[1].intValue() <= 127)))) {
                z = true;
            }
            return Boolean.valueOf(z);
        }
        return Boolean.FALSE;
    }
}
