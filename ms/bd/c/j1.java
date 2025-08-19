package ms.bd.c;

import android.text.TextUtils;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import java.net.Inet4Address;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.net.SocketException;
import java.util.Enumeration;

/* loaded from: classes3.dex */
public final class j1 {
    public static boolean a;
    public static String b;

    public static Enumeration ms_bd_c_j1_297054883_java_net_NetworkInterface_getInetAddresses(NetworkInterface networkInterface) {
        if (HeliosOptimize.shouldSkip(100031, networkInterface)) {
            return networkInterface.getInetAddresses();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(100031, networkInterface, objArr)) {
            return networkInterface.getInetAddresses();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/util/Enumeration;");
        extraInfo.setHashTokenValue(297054883);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100031, "java/net/NetworkInterface", "getInetAddresses", networkInterface, objArr, "java.util.Enumeration", extraInfo);
        return resultPreInvoke.isIntercept() ? (Enumeration) resultPreInvoke.getReturnValue() : networkInterface.getInetAddresses();
    }

    public static Enumeration ms_bd_c_j1_297054883_java_net_NetworkInterface_getNetworkInterfaces() {
        if (HeliosOptimize.shouldSkip(100016, NetworkInterface.class)) {
            return NetworkInterface.getNetworkInterfaces();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(100016, NetworkInterface.class, objArr)) {
            return NetworkInterface.getNetworkInterfaces();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/util/Enumeration;");
        extraInfo.setHashTokenValue(297054883);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100016, "java/net/NetworkInterface", "getNetworkInterfaces", NetworkInterface.class, objArr, "java.util.Enumeration", extraInfo);
        return resultPreInvoke.isIntercept() ? (Enumeration) resultPreInvoke.getReturnValue() : NetworkInterface.getNetworkInterfaces();
    }

    public static String a() {
        char c;
        try {
            if (!a) {
                try {
                    if (e.e() != null) {
                        c = 1;
                    } else {
                        c = 0;
                    }
                } catch (Throwable unused) {
                    c = 65535;
                }
                if (c == 1) {
                    a = true;
                    Enumeration enumerationMs_bd_c_j1_297054883_java_net_NetworkInterface_getNetworkInterfaces = ms_bd_c_j1_297054883_java_net_NetworkInterface_getNetworkInterfaces();
                    while (enumerationMs_bd_c_j1_297054883_java_net_NetworkInterface_getNetworkInterfaces.hasMoreElements()) {
                        NetworkInterface networkInterface = (NetworkInterface) enumerationMs_bd_c_j1_297054883_java_net_NetworkInterface_getNetworkInterfaces.nextElement();
                        Enumeration enumerationMs_bd_c_j1_297054883_java_net_NetworkInterface_getInetAddresses = ms_bd_c_j1_297054883_java_net_NetworkInterface_getInetAddresses(networkInterface);
                        while (enumerationMs_bd_c_j1_297054883_java_net_NetworkInterface_getInetAddresses.hasMoreElements()) {
                            InetAddress inetAddress = (InetAddress) enumerationMs_bd_c_j1_297054883_java_net_NetworkInterface_getInetAddresses.nextElement();
                            String name = networkInterface.getName();
                            if (!TextUtils.isEmpty(name) && !inetAddress.isLoopbackAddress() && (inetAddress instanceof Inet4Address) && name.startsWith("rmnet")) {
                                b = networkInterface.getName();
                                return networkInterface.getName();
                            }
                        }
                    }
                }
            }
            if (TextUtils.isEmpty(b)) {
                return "";
            }
            return b;
        } catch (SocketException e) {
            e.toString();
            return "";
        }
    }
}
