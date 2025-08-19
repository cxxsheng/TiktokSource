package org.android.netutil;

/* loaded from: classes3.dex */
public class UdpConnectType {
    public static native int nativeTestUdpConnectIpv4();

    public static native int nativeTestUdpConnectIpv6();

    public static boolean testUdpConnectIpv4() {
        if (nativeTestUdpConnectIpv4() != 0) {
            return true;
        }
        return false;
    }

    public static boolean testUdpConnectIpv6() {
        if (nativeTestUdpConnectIpv6() != 0) {
            return true;
        }
        return false;
    }
}
