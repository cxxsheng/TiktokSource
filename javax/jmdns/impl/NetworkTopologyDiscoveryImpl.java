package javax.jmdns.impl;

import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.net.SocketException;
import java.util.Enumeration;
import java.util.HashSet;
import javax.jmdns.NetworkTopologyDiscovery;
import javax.jmdns.logger.JmdnsLogger;

/* loaded from: classes3.dex */
public class NetworkTopologyDiscoveryImpl implements NetworkTopologyDiscovery {
    public static final String TAG = "NetworkTopologyDiscoveryImpl";

    /* renamed from: javax_jmdns_impl_NetworkTopologyDiscoveryImpl_-80590688_java_net_NetworkInterface_getInetAddresses, reason: not valid java name */
    public static Enumeration m1856x77f4548c(NetworkInterface networkInterface) {
        if (HeliosOptimize.shouldSkip(100031, networkInterface)) {
            return networkInterface.getInetAddresses();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(100031, networkInterface, objArr)) {
            return networkInterface.getInetAddresses();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/util/Enumeration;");
        extraInfo.setHashTokenValue(-80590688);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100031, "java/net/NetworkInterface", "getInetAddresses", networkInterface, objArr, "java.util.Enumeration", extraInfo);
        return resultPreInvoke.isIntercept() ? (Enumeration) resultPreInvoke.getReturnValue() : networkInterface.getInetAddresses();
    }

    /* renamed from: javax_jmdns_impl_NetworkTopologyDiscoveryImpl_-80590688_java_net_NetworkInterface_getNetworkInterfaces, reason: not valid java name */
    public static Enumeration m1857x9d1b8746() {
        if (HeliosOptimize.shouldSkip(100016, NetworkInterface.class)) {
            return NetworkInterface.getNetworkInterfaces();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(100016, NetworkInterface.class, objArr)) {
            return NetworkInterface.getNetworkInterfaces();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/util/Enumeration;");
        extraInfo.setHashTokenValue(-80590688);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100016, "java/net/NetworkInterface", "getNetworkInterfaces", NetworkInterface.class, objArr, "java.util.Enumeration", extraInfo);
        return resultPreInvoke.isIntercept() ? (Enumeration) resultPreInvoke.getReturnValue() : NetworkInterface.getNetworkInterfaces();
    }

    @Override // javax.jmdns.NetworkTopologyDiscovery
    public void lockInetAddress(InetAddress inetAddress) {
    }

    @Override // javax.jmdns.NetworkTopologyDiscovery
    public void unlockInetAddress(InetAddress inetAddress) {
    }

    @Override // javax.jmdns.NetworkTopologyDiscovery
    public InetAddress[] getInetAddresses() {
        HashSet hashSet = new HashSet();
        try {
            Enumeration enumerationM1857x9d1b8746 = m1857x9d1b8746();
            while (enumerationM1857x9d1b8746.hasMoreElements()) {
                NetworkInterface networkInterface = (NetworkInterface) enumerationM1857x9d1b8746.nextElement();
                Enumeration enumerationM1856x77f4548c = m1856x77f4548c(networkInterface);
                while (enumerationM1856x77f4548c.hasMoreElements()) {
                    InetAddress inetAddress = (InetAddress) enumerationM1856x77f4548c.nextElement();
                    String str = TAG;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Found NetworkInterface/InetAddress: ");
                    sb.append(networkInterface);
                    sb.append(" -- ");
                    sb.append(inetAddress);
                    JmdnsLogger.verbose(str, StringBuilderCache.release(sb));
                    if (useInetAddress(networkInterface, inetAddress)) {
                        hashSet.add(inetAddress);
                    }
                }
            }
        } catch (SocketException e) {
            String str2 = TAG;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Error while fetching network interfaces addresses: ");
            sb2.append(e);
            JmdnsLogger.warn(str2, StringBuilderCache.release(sb2));
        }
        return (InetAddress[]) hashSet.toArray(new InetAddress[hashSet.size()]);
    }

    @Override // javax.jmdns.NetworkTopologyDiscovery
    public boolean useInetAddress(NetworkInterface networkInterface, InetAddress inetAddress) {
        try {
            if (!networkInterface.isUp() || !networkInterface.supportsMulticast()) {
                return false;
            }
            if (networkInterface.isLoopback()) {
                return false;
            }
            return true;
        } catch (Exception unused) {
            return false;
        }
    }
}
