package javax.jmdns.impl;

import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;
import java.net.DatagramPacket;
import java.net.Inet4Address;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Collection;
import javax.jmdns.impl.DNSRecord;
import javax.jmdns.impl.DNSStatefulObject;
import javax.jmdns.impl.NameRegister;
import javax.jmdns.impl.constants.DNSConstants;
import javax.jmdns.impl.constants.DNSRecordClass;
import javax.jmdns.impl.constants.DNSRecordType;
import javax.jmdns.impl.constants.DNSState;
import javax.jmdns.impl.tasks.DNSTask;
import javax.jmdns.logger.JmdnsLogger;

/* loaded from: classes43.dex */
public class HostInfo implements DNSStatefulObject {
    public static final String TAG = "HostInfo";
    public InetAddress _address;
    public NetworkInterface _interfaze;
    public String _name;
    public final HostInfoState _state;

    /* renamed from: javax_jmdns_impl_HostInfo_-1084011230_java_net_InetAddress_getHostAddress, reason: not valid java name */
    public static String m1852xcd808490(InetAddress inetAddress) {
        if (HeliosOptimize.shouldSkip(102400, inetAddress)) {
            return inetAddress.getHostAddress();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(102400, inetAddress, objArr)) {
            return inetAddress.getHostAddress();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/lang/String;");
        extraInfo.setHashTokenValue(-1084011230);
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

    /* renamed from: javax_jmdns_impl_HostInfo_-1091191414_java_net_InetAddress_getHostAddress, reason: not valid java name */
    public static String m1853x6b0b321b(InetAddress inetAddress) {
        if (HeliosOptimize.shouldSkip(102400, inetAddress)) {
            return inetAddress.getHostAddress();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(102400, inetAddress, objArr)) {
            return inetAddress.getHostAddress();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/lang/String;");
        extraInfo.setHashTokenValue(-1091191414);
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

    /* renamed from: javax_jmdns_impl_HostInfo_-661309404_java_net_InetAddress_getHostAddress, reason: not valid java name */
    public static String m1854x7e18da41(InetAddress inetAddress) {
        if (HeliosOptimize.shouldSkip(102400, inetAddress)) {
            return inetAddress.getHostAddress();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(102400, inetAddress, objArr)) {
            return inetAddress.getHostAddress();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/lang/String;");
        extraInfo.setHashTokenValue(-661309404);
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

    public static String javax_jmdns_impl_HostInfo_1934574490_java_net_InetAddress_getHostAddress(InetAddress inetAddress) {
        if (HeliosOptimize.shouldSkip(102400, inetAddress)) {
            return inetAddress.getHostAddress();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(102400, inetAddress, objArr)) {
            return inetAddress.getHostAddress();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/lang/String;");
        extraInfo.setHashTokenValue(1934574490);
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

    public InetAddress getInetAddress() {
        return this._address;
    }

    public NetworkInterface getInterface() {
        return this._interfaze;
    }

    public String getName() {
        return this._name;
    }

    public static InetAddress loopbackAddress() {
        try {
            return InetAddress.getByName(null);
        } catch (UnknownHostException unused) {
            return null;
        }
    }

    @Override // javax.jmdns.impl.DNSStatefulObject
    public boolean cancelState() {
        return this._state.cancelState();
    }

    @Override // javax.jmdns.impl.DNSStatefulObject
    public boolean closeState() {
        return this._state.closeState();
    }

    @Override // javax.jmdns.impl.DNSStatefulObject
    public JmDNSImpl getDns() {
        return this._state.getDns();
    }

    @Override // javax.jmdns.impl.DNSStatefulObject
    public boolean isAnnounced() {
        return this._state.isAnnounced();
    }

    @Override // javax.jmdns.impl.DNSStatefulObject
    public boolean isAnnouncing() {
        return this._state.isAnnouncing();
    }

    @Override // javax.jmdns.impl.DNSStatefulObject
    public boolean isCanceled() {
        return this._state.isCanceled();
    }

    @Override // javax.jmdns.impl.DNSStatefulObject
    public boolean isCanceling() {
        return this._state.isCanceling();
    }

    @Override // javax.jmdns.impl.DNSStatefulObject
    public boolean isClosed() {
        return this._state.isClosed();
    }

    @Override // javax.jmdns.impl.DNSStatefulObject
    public boolean isClosing() {
        return this._state.isClosing();
    }

    @Override // javax.jmdns.impl.DNSStatefulObject
    public boolean isProbing() {
        return this._state.isProbing();
    }

    @Override // javax.jmdns.impl.DNSStatefulObject
    public boolean recoverState() {
        return this._state.recoverState();
    }

    @Override // javax.jmdns.impl.DNSStatefulObject
    public boolean revertState() {
        return this._state.revertState();
    }

    public Inet4Address getInet4Address() {
        if (getInetAddress() instanceof Inet4Address) {
            return (Inet4Address) this._address;
        }
        return null;
    }

    public Inet6Address getInet6Address() {
        if (getInetAddress() instanceof Inet6Address) {
            return (Inet6Address) this._address;
        }
        return null;
    }

    public synchronized String incrementHostName() {
        String strIncrementName;
        strIncrementName = NameRegister.Factory.getRegistry().incrementName(getInetAddress(), this._name, NameRegister.NameType.HOST);
        this._name = strIncrementName;
        return strIncrementName;
    }

    /* renamed from: javax.jmdns.impl.HostInfo$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] $SwitchMap$javax$jmdns$impl$constants$DNSRecordType;

        static {
            int[] iArr = new int[DNSRecordType.values().length];
            $SwitchMap$javax$jmdns$impl$constants$DNSRecordType = iArr;
            try {
                iArr[DNSRecordType.TYPE_A.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$javax$jmdns$impl$constants$DNSRecordType[DNSRecordType.TYPE_A6.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$javax$jmdns$impl$constants$DNSRecordType[DNSRecordType.TYPE_AAAA.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public String toString() {
        String name;
        String displayName;
        String strJavax_jmdns_impl_HostInfo_1934574490_java_net_InetAddress_getHostAddress;
        StringBuilder sb = new StringBuilder(1024);
        sb.append("local host info[");
        if (getName() != null) {
            name = getName();
        } else {
            name = "no name";
        }
        sb.append(name);
        sb.append(", ");
        if (getInterface() != null) {
            displayName = getInterface().getDisplayName();
        } else {
            displayName = "???";
        }
        sb.append(displayName);
        sb.append(Constants.COLON_SEPARATOR);
        if (getInetAddress() != null) {
            strJavax_jmdns_impl_HostInfo_1934574490_java_net_InetAddress_getHostAddress = javax_jmdns_impl_HostInfo_1934574490_java_net_InetAddress_getHostAddress(getInetAddress());
        } else {
            strJavax_jmdns_impl_HostInfo_1934574490_java_net_InetAddress_getHostAddress = "no address";
        }
        sb.append(strJavax_jmdns_impl_HostInfo_1934574490_java_net_InetAddress_getHostAddress);
        sb.append(", ");
        sb.append(this._state);
        sb.append("]");
        return sb.toString();
    }

    public static final class HostInfoState extends DNSStatefulObject.DefaultImplementation {
        public static final long serialVersionUID = -8191476803620402088L;

        public HostInfoState(JmDNSImpl jmDNSImpl) {
            setDns(jmDNSImpl);
        }
    }

    @Override // javax.jmdns.impl.DNSStatefulObject
    public boolean advanceState(DNSTask dNSTask) {
        return this._state.advanceState(dNSTask);
    }

    @Override // javax.jmdns.impl.DNSStatefulObject
    public void removeAssociationWithTask(DNSTask dNSTask) {
        this._state.removeAssociationWithTask(dNSTask);
    }

    @Override // javax.jmdns.impl.DNSStatefulObject
    public boolean waitForAnnounced(long j) {
        return this._state.waitForAnnounced(j);
    }

    @Override // javax.jmdns.impl.DNSStatefulObject
    public boolean waitForCanceled(long j) {
        if (this._address == null) {
            return true;
        }
        return this._state.waitForCanceled(j);
    }

    public boolean conflictWithRecord(DNSRecord.Address address) {
        DNSRecord.Address dNSAddressRecord = getDNSAddressRecord(address.getRecordType(), address.isUnique(), DNSConstants.DNS_TTL);
        if (dNSAddressRecord == null || !dNSAddressRecord.sameType(address) || !dNSAddressRecord.sameName(address) || dNSAddressRecord.sameValue(address)) {
            return false;
        }
        return true;
    }

    public boolean shouldIgnorePacket(DatagramPacket datagramPacket) {
        InetAddress address;
        boolean z = false;
        if (getInetAddress() == null || (address = datagramPacket.getAddress()) == null) {
            return false;
        }
        if ((getInetAddress().isLinkLocalAddress() || getInetAddress().isMCLinkLocal()) && !address.isLinkLocalAddress()) {
            z = true;
        }
        if (address.isLoopbackAddress() && !getInetAddress().isLoopbackAddress()) {
            return true;
        }
        return z;
    }

    @Override // javax.jmdns.impl.DNSStatefulObject
    public void associateWithTask(DNSTask dNSTask, DNSState dNSState) {
        this._state.associateWithTask(dNSTask, dNSState);
    }

    @Override // javax.jmdns.impl.DNSStatefulObject
    public boolean isAssociatedWithTask(DNSTask dNSTask, DNSState dNSState) {
        return this._state.isAssociatedWithTask(dNSTask, dNSState);
    }

    private DNSRecord.Address getDNS4AddressRecord(boolean z, int i) {
        if (getInetAddress() instanceof Inet4Address) {
            return new DNSRecord.IPv4Address(getName(), DNSRecordClass.CLASS_IN, z, i, getInetAddress());
        }
        return null;
    }

    private DNSRecord.Address getDNS6AddressRecord(boolean z, int i) {
        if (getInetAddress() instanceof Inet6Address) {
            return new DNSRecord.IPv6Address(getName(), DNSRecordClass.CLASS_IN, z, i, getInetAddress());
        }
        return null;
    }

    private DNSRecord.Pointer getDNS4ReverseAddressRecord(boolean z, int i) {
        if (getInetAddress() instanceof Inet4Address) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(m1852xcd808490(getInetAddress()));
            sb.append(".in-addr.arpa.");
            return new DNSRecord.Pointer(StringBuilderCache.release(sb), DNSRecordClass.CLASS_IN, z, i, getName());
        }
        return null;
    }

    private DNSRecord.Pointer getDNS6ReverseAddressRecord(boolean z, int i) {
        if (getInetAddress() instanceof Inet6Address) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(m1854x7e18da41(getInetAddress()));
            sb.append(".ip6.arpa.");
            return new DNSRecord.Pointer(StringBuilderCache.release(sb), DNSRecordClass.CLASS_IN, z, i, getName());
        }
        return null;
    }

    public HostInfo(InetAddress inetAddress, String str, JmDNSImpl jmDNSImpl) {
        this._state = new HostInfoState(jmDNSImpl);
        this._address = inetAddress;
        this._name = str;
        if (inetAddress != null) {
            try {
                this._interfaze = NetworkInterface.getByInetAddress(inetAddress);
            } catch (Exception e) {
                JmdnsLogger.warn(TAG, "LocalHostInfo() exception ", e);
            }
        }
    }

    public DNSRecord.Address getDNSAddressRecord(DNSRecordType dNSRecordType, boolean z, int i) {
        int i2 = AnonymousClass1.$SwitchMap$javax$jmdns$impl$constants$DNSRecordType[dNSRecordType.ordinal()];
        if (i2 != 1) {
            if (i2 != 2 && i2 != 3) {
                return null;
            }
            return getDNS6AddressRecord(z, i);
        }
        return getDNS4AddressRecord(z, i);
    }

    public DNSRecord.Pointer getDNSReverseAddressRecord(DNSRecordType dNSRecordType, boolean z, int i) {
        int i2 = AnonymousClass1.$SwitchMap$javax$jmdns$impl$constants$DNSRecordType[dNSRecordType.ordinal()];
        if (i2 != 1) {
            if (i2 != 2 && i2 != 3) {
                return null;
            }
            return getDNS6ReverseAddressRecord(z, i);
        }
        return getDNS4ReverseAddressRecord(z, i);
    }

    public Collection<DNSRecord> answers(DNSRecordClass dNSRecordClass, boolean z, int i) {
        ArrayList arrayList = new ArrayList();
        DNSRecord.Address dNS4AddressRecord = getDNS4AddressRecord(z, i);
        if (dNS4AddressRecord != null && dNS4AddressRecord.matchRecordClass(dNSRecordClass)) {
            arrayList.add(dNS4AddressRecord);
        }
        DNSRecord.Address dNS6AddressRecord = getDNS6AddressRecord(z, i);
        if (dNS6AddressRecord != null && dNS6AddressRecord.matchRecordClass(dNSRecordClass)) {
            arrayList.add(dNS6AddressRecord);
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x009f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static javax.jmdns.impl.HostInfo newHostInfo(java.net.InetAddress r5, javax.jmdns.impl.JmDNSImpl r6, java.lang.String r7) {
        /*
            if (r7 == 0) goto L7
            r3 = r7
        L3:
            r4 = 0
            if (r5 != 0) goto La
            goto Lc
        L7:
            java.lang.String r3 = ""
            goto L3
        La:
            r2 = r5
            goto L25
        Lc:
            java.lang.String r0 = "net.mdns.interface"
            java.lang.String r0 = java.lang.System.getProperty(r0)     // Catch: java.io.IOException -> L68
            if (r0 == 0) goto L42
            java.net.InetAddress r2 = java.net.InetAddress.getByName(r0)     // Catch: java.io.IOException -> L68
        L18:
            boolean r0 = r2.isLoopbackAddress()     // Catch: java.io.IOException -> L68
            if (r0 == 0) goto L25
            java.lang.String r1 = javax.jmdns.impl.HostInfo.TAG     // Catch: java.io.IOException -> L68
            java.lang.String r0 = "Could not find any address beside the loopback."
            javax.jmdns.logger.JmdnsLogger.warn(r1, r0)     // Catch: java.io.IOException -> L68
        L25:
            int r0 = r3.length()     // Catch: java.io.IOException -> L68
            if (r0 != 0) goto L2f
            java.lang.String r3 = r2.getHostName()     // Catch: java.io.IOException -> L68
        L2f:
            java.lang.String r0 = "in-addr.arpa"
            boolean r0 = r3.contains(r0)     // Catch: java.io.IOException -> L68
            if (r0 != 0) goto L5a
            java.lang.String r0 = m1853x6b0b321b(r2)     // Catch: java.io.IOException -> L68
            boolean r0 = r3.equals(r0)     // Catch: java.io.IOException -> L68
            if (r0 == 0) goto L97
            goto L5a
        L42:
            java.net.InetAddress r2 = java.net.InetAddress.getLocalHost()     // Catch: java.io.IOException -> L68
            boolean r0 = r2.isLoopbackAddress()     // Catch: java.io.IOException -> L68
            if (r0 == 0) goto L18
            javax.jmdns.NetworkTopologyDiscovery r0 = javax.jmdns.NetworkTopologyDiscovery.Factory.getInstance()     // Catch: java.io.IOException -> L68
            java.net.InetAddress[] r1 = r0.getInetAddresses()     // Catch: java.io.IOException -> L68
            int r0 = r1.length     // Catch: java.io.IOException -> L68
            if (r0 <= 0) goto L18
            r2 = r1[r4]     // Catch: java.io.IOException -> L68
            goto L18
        L5a:
            if (r7 == 0) goto L63
            int r0 = r7.length()     // Catch: java.io.IOException -> L68
            if (r0 <= 0) goto L63
            goto L96
        L63:
            java.lang.String r7 = m1853x6b0b321b(r2)     // Catch: java.io.IOException -> L68
            goto L96
        L68:
            r3 = move-exception
            java.lang.String r2 = javax.jmdns.impl.HostInfo.TAG
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "Could not initialize the host network interface on "
            r1.append(r0)
            r1.append(r5)
            java.lang.String r0 = "because of an error: "
            r1.append(r0)
            java.lang.String r0 = r3.getMessage()
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            javax.jmdns.logger.JmdnsLogger.warn(r2, r0, r3)
            java.net.InetAddress r2 = loopbackAddress()
            if (r7 == 0) goto Lc1
            int r0 = r7.length()
            if (r0 <= 0) goto Lc1
        L96:
            r3 = r7
        L97:
            java.lang.String r0 = ".local"
            int r0 = r3.indexOf(r0)
            if (r0 <= 0) goto La3
            java.lang.String r3 = r3.substring(r4, r0)
        La3:
            java.lang.String r1 = "[:%\\.]"
            java.lang.String r0 = "-"
            java.lang.String r0 = r3.replaceAll(r1, r0)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r1.append(r0)
            java.lang.String r0 = ".local."
            r1.append(r0)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            javax.jmdns.impl.HostInfo r0 = new javax.jmdns.impl.HostInfo
            r0.<init>(r2, r1, r6)
            return r0
        Lc1:
            java.lang.String r7 = "computer"
            goto L96
        */
        throw new UnsupportedOperationException("Method not decompiled: javax.jmdns.impl.HostInfo.newHostInfo(java.net.InetAddress, javax.jmdns.impl.JmDNSImpl, java.lang.String):javax.jmdns.impl.HostInfo");
    }
}
