package javax.jmdns.impl;

import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import com.tt.miniapphost.AppbrandHostConstants;
import com.xiaomi.mipush.sdk.Constants;
import java.io.IOException;
import java.net.Inet4Address;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.Vector;
import javax.jmdns.ServiceInfo;
import javax.jmdns.impl.DNSRecord;
import javax.jmdns.impl.DNSStatefulObject;
import javax.jmdns.impl.constants.DNSRecordClass;
import javax.jmdns.impl.constants.DNSRecordType;
import javax.jmdns.impl.constants.DNSState;
import javax.jmdns.impl.tasks.DNSTask;
import javax.jmdns.impl.util.ByteWrangler;
import javax.jmdns.logger.JmdnsLogger;

/* loaded from: classes43.dex */
public class ServiceInfoImpl extends ServiceInfo implements DNSListener, DNSStatefulObject {
    public static final String TAG = "ServiceInfoImpl";
    public String _application;
    public Delegate _delegate;
    public String _domain;
    public final Set<Inet4Address> _ipv4Addresses;
    public final Set<Inet6Address> _ipv6Addresses;
    public transient String _key;
    public String _name;
    public boolean _needTextAnnouncing;
    public boolean _persistent;
    public int _port;
    public int _priority;
    public Map<String, byte[]> _props;
    public String _protocol;
    public String _server;
    public final ServiceInfoState _state;
    public String _subtype;
    public byte[] _text;
    public int _weight;

    public interface Delegate {
        void textValueUpdated(ServiceInfo serviceInfo, byte[] bArr);
    }

    /* renamed from: javax_jmdns_impl_ServiceInfoImpl_-1598801506_java_net_InetAddress_getHostAddress, reason: not valid java name */
    public static String m1859x6e257d8e(InetAddress inetAddress) {
        if (HeliosOptimize.shouldSkip(102400, inetAddress)) {
            return inetAddress.getHostAddress();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(102400, inetAddress, objArr)) {
            return inetAddress.getHostAddress();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/lang/String;");
        extraInfo.setHashTokenValue(-1598801506);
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

    /* renamed from: javax_jmdns_impl_ServiceInfoImpl_-1626121378_java_net_Inet4Address_getHostAddress, reason: not valid java name */
    public static String m1860xd9bb2360(Inet4Address inet4Address) {
        if (HeliosOptimize.shouldSkip(100027, inet4Address)) {
            return inet4Address.getHostAddress();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(100027, inet4Address, objArr)) {
            return inet4Address.getHostAddress();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/lang/String;");
        extraInfo.setHashTokenValue(-1626121378);
        extraInfo.psm = 1;
        Result resultPreInvoke = heliosApiHook.preInvoke(100027, "java/net/Inet4Address", "getHostAddress", inet4Address, objArr, "java.lang.String", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(100027, "java/net/Inet4Address", "getHostAddress", inet4Address, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return (String) resultPreInvoke.getReturnValue();
        }
        String hostAddress = inet4Address.getHostAddress();
        heliosApiHook.postInvoke(100027, "java/net/Inet4Address", "getHostAddress", inet4Address, objArr, hostAddress, extraInfo, true);
        return hostAddress;
    }

    /* renamed from: javax_jmdns_impl_ServiceInfoImpl_-1626121378_java_net_Inet6Address_getHostAddress, reason: not valid java name */
    public static String m1861x6e1e55e2(Inet6Address inet6Address) {
        if (HeliosOptimize.shouldSkip(100028, inet6Address)) {
            return inet6Address.getHostAddress();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(100028, inet6Address, objArr)) {
            return inet6Address.getHostAddress();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/lang/String;");
        extraInfo.setHashTokenValue(-1626121378);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100028, "java/net/Inet6Address", "getHostAddress", inet6Address, objArr, "java.lang.String", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(100028, "java/net/Inet6Address", "getHostAddress", inet6Address, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return (String) resultPreInvoke.getReturnValue();
        }
        String hostAddress = inet6Address.getHostAddress();
        heliosApiHook.postInvoke(100028, "java/net/Inet6Address", "getHostAddress", inet6Address, objArr, hostAddress, extraInfo, true);
        return hostAddress;
    }

    public Delegate getDelegate() {
        return this._delegate;
    }

    @Override // javax.jmdns.ServiceInfo
    public int getPort() {
        return this._port;
    }

    @Override // javax.jmdns.ServiceInfo
    public int getPriority() {
        return this._priority;
    }

    @Override // javax.jmdns.ServiceInfo
    public int getWeight() {
        return this._weight;
    }

    @Override // javax.jmdns.ServiceInfo
    public boolean isPersistent() {
        return this._persistent;
    }

    public boolean needTextAnnouncing() {
        return this._needTextAnnouncing;
    }

    @Override // javax.jmdns.impl.DNSStatefulObject
    public boolean cancelState() {
        return this._state.cancelState();
    }

    @Override // javax.jmdns.impl.DNSStatefulObject
    public boolean closeState() {
        return this._state.closeState();
    }

    @Override // javax.jmdns.ServiceInfo
    public InetAddress getAddress() {
        return getInetAddress();
    }

    @Override // javax.jmdns.ServiceInfo
    public String getApplication() {
        String str = this._application;
        if (str == null) {
            return "";
        }
        return str;
    }

    @Override // javax.jmdns.impl.DNSStatefulObject
    public JmDNSImpl getDns() {
        return this._state.getDns();
    }

    @Override // javax.jmdns.ServiceInfo
    public String getDomain() {
        String str = this._domain;
        if (str == null) {
            return "local";
        }
        return str;
    }

    @Override // javax.jmdns.ServiceInfo
    public String getName() {
        String str = this._name;
        if (str == null) {
            return "";
        }
        return str;
    }

    @Override // javax.jmdns.ServiceInfo
    public String getProtocol() {
        String str = this._protocol;
        if (str == null) {
            return "tcp";
        }
        return str;
    }

    @Override // javax.jmdns.ServiceInfo
    public String getServer() {
        String str = this._server;
        if (str == null) {
            return "";
        }
        return str;
    }

    @Override // javax.jmdns.ServiceInfo
    public String getSubtype() {
        String str = this._subtype;
        if (str == null) {
            return "";
        }
        return str;
    }

    @Override // javax.jmdns.ServiceInfo
    public String getURL() {
        return getURL("http");
    }

    @Override // javax.jmdns.ServiceInfo
    public String[] getURLs() {
        return getURLs("http");
    }

    @Override // javax.jmdns.ServiceInfo
    public boolean hasServer() {
        if (this._server != null) {
            return true;
        }
        return false;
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

    @Override // javax.jmdns.ServiceInfo
    public String getHostAddress() {
        String[] hostAddresses = getHostAddresses();
        if (hostAddresses.length > 0) {
            return hostAddresses[0];
        }
        return "";
    }

    @Override // javax.jmdns.ServiceInfo
    public Inet4Address getInet4Address() {
        Inet4Address[] inet4Addresses = getInet4Addresses();
        if (inet4Addresses.length > 0) {
            return inet4Addresses[0];
        }
        return null;
    }

    @Override // javax.jmdns.ServiceInfo
    public Inet4Address[] getInet4Addresses() {
        Set<Inet4Address> set = this._ipv4Addresses;
        return (Inet4Address[]) set.toArray(new Inet4Address[set.size()]);
    }

    @Override // javax.jmdns.ServiceInfo
    public Inet6Address getInet6Address() {
        Inet6Address[] inet6Addresses = getInet6Addresses();
        if (inet6Addresses.length > 0) {
            return inet6Addresses[0];
        }
        return null;
    }

    @Override // javax.jmdns.ServiceInfo
    public Inet6Address[] getInet6Addresses() {
        Set<Inet6Address> set = this._ipv6Addresses;
        return (Inet6Address[]) set.toArray(new Inet6Address[set.size()]);
    }

    @Override // javax.jmdns.ServiceInfo
    public InetAddress getInetAddress() {
        InetAddress[] inetAddresses = getInetAddresses();
        if (inetAddresses.length > 0) {
            return inetAddresses[0];
        }
        return null;
    }

    @Override // javax.jmdns.ServiceInfo
    public byte[] getTextBytes() {
        byte[] bArr = this._text;
        if (bArr != null && bArr.length > 0) {
            return bArr;
        }
        return ByteWrangler.EMPTY_TXT;
    }

    public int hashCode() {
        return getQualifiedName().hashCode();
    }

    private final boolean hasInetAddress() {
        if (this._ipv4Addresses.size() <= 0 && this._ipv6Addresses.size() <= 0) {
            return false;
        }
        return true;
    }

    @Override // javax.jmdns.ServiceInfo
    public String getKey() {
        if (this._key == null) {
            this._key = getQualifiedName().toLowerCase(Locale.getDefault());
        }
        return this._key;
    }

    @Override // javax.jmdns.ServiceInfo
    public Enumeration<String> getPropertyNames() {
        Set<String> setEmptySet;
        Map<String, byte[]> properties = getProperties();
        if (properties != null) {
            setEmptySet = properties.keySet();
        } else {
            setEmptySet = Collections.emptySet();
        }
        return new Vector(setEmptySet).elements();
    }

    /* renamed from: javax.jmdns.impl.ServiceInfoImpl$1, reason: invalid class name */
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
                $SwitchMap$javax$jmdns$impl$constants$DNSRecordType[DNSRecordType.TYPE_AAAA.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$javax$jmdns$impl$constants$DNSRecordType[DNSRecordType.TYPE_SRV.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$javax$jmdns$impl$constants$DNSRecordType[DNSRecordType.TYPE_TXT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$javax$jmdns$impl$constants$DNSRecordType[DNSRecordType.TYPE_PTR.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    @Override // javax.jmdns.ServiceInfo
    public ServiceInfoImpl clone() {
        ServiceInfoImpl serviceInfoImpl = new ServiceInfoImpl(getQualifiedNameMap(), this._port, this._weight, this._priority, this._persistent, this._text);
        serviceInfoImpl.setServer(this._server);
        for (Inet6Address inet6Address : getInet6Addresses()) {
            serviceInfoImpl._ipv6Addresses.add(inet6Address);
        }
        for (Inet4Address inet4Address : getInet4Addresses()) {
            serviceInfoImpl._ipv4Addresses.add(inet4Address);
        }
        return serviceInfoImpl;
    }

    @Override // javax.jmdns.ServiceInfo
    public InetAddress[] getInetAddresses() {
        ArrayList arrayList = new ArrayList(this._ipv4Addresses.size() + this._ipv6Addresses.size());
        arrayList.addAll(this._ipv4Addresses);
        arrayList.addAll(this._ipv6Addresses);
        return (InetAddress[]) arrayList.toArray(new InetAddress[arrayList.size()]);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0026 A[Catch: all -> 0x002c, TRY_LEAVE, TryCatch #1 {, blocks: (B:3:0x0001, B:5:0x0005, B:7:0x000b, B:8:0x0010, B:11:0x0020, B:10:0x0019, B:12:0x0022, B:14:0x0026), top: B:22:0x0001, inners: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public synchronized java.util.Map<java.lang.String, byte[]> getProperties() {
        /*
            r4 = this;
            monitor-enter(r4)
            java.util.Map<java.lang.String, byte[]> r0 = r4._props     // Catch: java.lang.Throwable -> L2c
            if (r0 != 0) goto L22
            byte[] r0 = r4.getTextBytes()     // Catch: java.lang.Throwable -> L2c
            if (r0 == 0) goto L22
            java.util.Hashtable r3 = new java.util.Hashtable     // Catch: java.lang.Throwable -> L2c
            r3.<init>()     // Catch: java.lang.Throwable -> L2c
            byte[] r0 = r4.getTextBytes()     // Catch: java.lang.Exception -> L18 java.lang.Throwable -> L2c
            javax.jmdns.impl.util.ByteWrangler.readProperties(r3, r0)     // Catch: java.lang.Exception -> L18 java.lang.Throwable -> L2c
            goto L20
        L18:
            r2 = move-exception
            java.lang.String r1 = javax.jmdns.impl.ServiceInfoImpl.TAG     // Catch: java.lang.Throwable -> L2c
            java.lang.String r0 = "Malformed TXT Field "
            javax.jmdns.logger.JmdnsLogger.warn(r1, r0, r2)     // Catch: java.lang.Throwable -> L2c
        L20:
            r4._props = r3     // Catch: java.lang.Throwable -> L2c
        L22:
            java.util.Map<java.lang.String, byte[]> r0 = r4._props     // Catch: java.lang.Throwable -> L2c
            if (r0 != 0) goto L2a
            java.util.Map r0 = java.util.Collections.emptyMap()     // Catch: java.lang.Throwable -> L2c
        L2a:
            monitor-exit(r4)
            return r0
        L2c:
            r0 = move-exception
            monitor-exit(r4)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: javax.jmdns.impl.ServiceInfoImpl.getProperties():java.util.Map");
    }

    @Override // javax.jmdns.ServiceInfo
    public Map<ServiceInfo.Fields, String> getQualifiedNameMap() {
        HashMap map = new HashMap(5);
        map.put(ServiceInfo.Fields.Domain, getDomain());
        map.put(ServiceInfo.Fields.Protocol, getProtocol());
        map.put(ServiceInfo.Fields.Application, getApplication());
        map.put(ServiceInfo.Fields.Instance, getName());
        map.put(ServiceInfo.Fields.Subtype, getSubtype());
        return map;
    }

    @Override // javax.jmdns.ServiceInfo
    public String getTypeWithSubtype() {
        String strRelease;
        String subtype = getSubtype();
        StringBuilder sb = StringBuilderCache.get();
        if (subtype.length() > 0) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("_");
            sb2.append(subtype);
            sb2.append("._sub.");
            strRelease = StringBuilderCache.release(sb2);
        } else {
            strRelease = "";
        }
        sb.append(strRelease);
        sb.append(getType());
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x001c  */
    @Override // javax.jmdns.ServiceInfo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public synchronized boolean hasData() {
        /*
            r1 = this;
            monitor-enter(r1)
            boolean r0 = r1.hasServer()     // Catch: java.lang.Throwable -> L1f
            if (r0 == 0) goto L1c
            boolean r0 = r1.hasInetAddress()     // Catch: java.lang.Throwable -> L1f
            if (r0 == 0) goto L1c
            byte[] r0 = r1.getTextBytes()     // Catch: java.lang.Throwable -> L1f
            if (r0 == 0) goto L1c
            byte[] r0 = r1.getTextBytes()     // Catch: java.lang.Throwable -> L1f
            int r0 = r0.length     // Catch: java.lang.Throwable -> L1f
            if (r0 <= 0) goto L1c
            r0 = 1
            goto L1d
        L1c:
            r0 = 0
        L1d:
            monitor-exit(r1)
            return r0
        L1f:
            r0 = move-exception
            monitor-exit(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: javax.jmdns.impl.ServiceInfoImpl.hasData():boolean");
    }

    @Override // javax.jmdns.ServiceInfo
    public String[] getHostAddresses() {
        Inet4Address[] inet4Addresses = getInet4Addresses();
        Inet6Address[] inet6Addresses = getInet6Addresses();
        String[] strArr = new String[inet4Addresses.length + inet6Addresses.length];
        for (int i = 0; i < inet4Addresses.length; i++) {
            strArr[i] = m1860xd9bb2360(inet4Addresses[i]);
        }
        for (int i2 = 0; i2 < inet6Addresses.length; i2++) {
            int length = inet4Addresses.length + i2;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[");
            sb.append(m1861x6e1e55e2(inet6Addresses[i2]));
            sb.append("]");
            strArr[length] = StringBuilderCache.release(sb);
        }
        return strArr;
    }

    @Override // javax.jmdns.ServiceInfo
    public String getNiceTextString() {
        StringBuilder sb = new StringBuilder();
        int length = getTextBytes().length;
        int i = 0;
        while (true) {
            if (i >= length) {
                break;
            }
            if (i >= 200) {
                sb.append("...");
                break;
            }
            int i2 = getTextBytes()[i] & 255;
            if (i2 >= 32 && i2 <= 127) {
                sb.append((char) i2);
            } else {
                sb.append("\\0");
                sb.append(Integer.toString(i2, 8));
            }
            i++;
        }
        return sb.toString();
    }

    @Override // javax.jmdns.ServiceInfo
    public String getQualifiedName() {
        String strRelease;
        String strRelease2;
        String domain = getDomain();
        String protocol = getProtocol();
        String application = getApplication();
        String name = getName();
        StringBuilder sb = StringBuilderCache.get();
        String strRelease3 = "";
        if (name.length() <= 0) {
            strRelease = "";
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(name);
            sb2.append(".");
            strRelease = StringBuilderCache.release(sb2);
        }
        sb.append(strRelease);
        if (application.length() <= 0) {
            strRelease2 = "";
        } else {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("_");
            sb3.append(application);
            sb3.append(".");
            strRelease2 = StringBuilderCache.release(sb3);
        }
        sb.append(strRelease2);
        if (protocol.length() > 0) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("_");
            sb4.append(protocol);
            sb4.append(".");
            strRelease3 = StringBuilderCache.release(sb4);
        }
        sb.append(strRelease3);
        sb.append(domain);
        sb.append(".");
        return StringBuilderCache.release(sb);
    }

    @Override // javax.jmdns.ServiceInfo
    public String getTextString() {
        Iterator<Map.Entry<String, byte[]>> it = getProperties().entrySet().iterator();
        if (it.hasNext()) {
            Map.Entry<String, byte[]> next = it.next();
            byte[] value = next.getValue();
            if (value != null && value.length > 0) {
                String utf = ByteWrangler.readUTF(value);
                StringBuilder sb = StringBuilderCache.get();
                sb.append(next.getKey());
                sb.append("=");
                sb.append(utf);
                return StringBuilderCache.release(sb);
            }
            return next.getKey();
        }
        return "";
    }

    @Override // javax.jmdns.ServiceInfo
    public String getType() {
        String strRelease;
        String domain = getDomain();
        String protocol = getProtocol();
        String application = getApplication();
        StringBuilder sb = StringBuilderCache.get();
        String strRelease2 = "";
        if (application.length() <= 0) {
            strRelease = "";
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("_");
            sb2.append(application);
            sb2.append(".");
            strRelease = StringBuilderCache.release(sb2);
        }
        sb.append(strRelease);
        if (protocol.length() > 0) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("_");
            sb3.append(protocol);
            sb3.append(".");
            strRelease2 = StringBuilderCache.release(sb3);
        }
        sb.append(strRelease2);
        sb.append(domain);
        sb.append(".");
        return StringBuilderCache.release(sb);
    }

    public String toString() {
        String str;
        StringBuilder sb = new StringBuilder("[");
        sb.append(getClass().getSimpleName());
        sb.append('@');
        sb.append(System.identityHashCode(this));
        sb.append(" name: '");
        if (getName().length() > 0) {
            sb.append(getName());
            sb.append('.');
        }
        sb.append(getTypeWithSubtype());
        sb.append("' address: '");
        InetAddress[] inetAddresses = getInetAddresses();
        if (inetAddresses.length > 0) {
            for (InetAddress inetAddress : inetAddresses) {
                sb.append(inetAddress);
                sb.append(':');
                sb.append(getPort());
                sb.append(' ');
            }
        } else {
            sb.append("(null):");
            sb.append(getPort());
        }
        sb.append("' status: '");
        sb.append(this._state.toString());
        if (isPersistent()) {
            str = "' is persistent,";
        } else {
            str = "',";
        }
        sb.append(str);
        if (hasData()) {
            sb.append(" has data");
        } else {
            sb.append(" has NO data");
        }
        if (getTextBytes().length > 0) {
            Map<String, byte[]> properties = getProperties();
            if (!properties.isEmpty()) {
                for (Map.Entry<String, byte[]> entry : properties.entrySet()) {
                    String utf = ByteWrangler.readUTF(entry.getValue());
                    sb.append("\n\t");
                    sb.append(entry.getKey());
                    sb.append(": ");
                    sb.append(utf);
                }
            } else {
                sb.append(", empty");
            }
        }
        sb.append(']');
        return sb.toString();
    }

    public static final class ServiceInfoState extends DNSStatefulObject.DefaultImplementation {
        public static final long serialVersionUID = 1104131034952196820L;
        public final ServiceInfoImpl _info;

        @Override // javax.jmdns.impl.DNSStatefulObject.DefaultImplementation
        public void setDns(JmDNSImpl jmDNSImpl) {
            super.setDns(jmDNSImpl);
        }

        public ServiceInfoState(ServiceInfoImpl serviceInfoImpl) {
            this._info = serviceInfoImpl;
        }

        @Override // javax.jmdns.impl.DNSStatefulObject.DefaultImplementation
        public void setTask(DNSTask dNSTask) {
            super.setTask(dNSTask);
            if (this._task == null && this._info.needTextAnnouncing()) {
                lock();
                try {
                    if (this._task == null && this._info.needTextAnnouncing()) {
                        if (this._state.isAnnounced()) {
                            setState(DNSState.ANNOUNCING_1);
                            if (getDns() != null) {
                                getDns().startAnnouncer();
                            }
                        }
                        this._info.setNeedTextAnnouncing(false);
                    }
                } finally {
                    unlock();
                }
            }
        }
    }

    public void setDelegate(Delegate delegate) {
        this._delegate = delegate;
    }

    public void setServer(String str) {
        this._server = str;
    }

    public void _setText(byte[] bArr) {
        this._text = bArr;
        this._props = null;
    }

    public void addAddress(Inet4Address inet4Address) {
        this._ipv4Addresses.add(inet4Address);
    }

    @Override // javax.jmdns.impl.DNSStatefulObject
    public boolean advanceState(DNSTask dNSTask) {
        return this._state.advanceState(dNSTask);
    }

    @Override // javax.jmdns.impl.DNSStatefulObject
    public void removeAssociationWithTask(DNSTask dNSTask) {
        this._state.removeAssociationWithTask(dNSTask);
    }

    public void setDns(JmDNSImpl jmDNSImpl) {
        this._state.setDns(jmDNSImpl);
    }

    public void setName(String str) {
        this._name = str;
        this._key = null;
    }

    @Override // javax.jmdns.ServiceInfo
    public void setText(Map<String, ?> map) {
        setText(ByteWrangler.textFromProperties(map));
    }

    @Override // javax.jmdns.impl.DNSStatefulObject
    public boolean waitForAnnounced(long j) {
        return this._state.waitForAnnounced(j);
    }

    @Override // javax.jmdns.impl.DNSStatefulObject
    public boolean waitForCanceled(long j) {
        return this._state.waitForCanceled(j);
    }

    public void addAddress(Inet6Address inet6Address) {
        this._ipv6Addresses.add(inet6Address);
    }

    @Override // javax.jmdns.ServiceInfo
    public synchronized byte[] getPropertyBytes(String str) {
        return getProperties().get(str);
    }

    public void setNeedTextAnnouncing(boolean z) {
        this._needTextAnnouncing = z;
        if (z) {
            this._state.setTask(null);
        }
    }

    @Override // javax.jmdns.ServiceInfo
    public void setText(byte[] bArr) {
        synchronized (this) {
            this._text = bArr;
            this._props = null;
            setNeedTextAnnouncing(true);
        }
    }

    public boolean equals(Object obj) {
        if ((obj instanceof ServiceInfoImpl) && getQualifiedName().equals(((ServiceInfo) obj).getQualifiedName())) {
            return true;
        }
        return false;
    }

    public static String removeSeparators(String str) {
        if (str == null) {
            return "";
        }
        String strTrim = str.trim();
        if (strTrim.startsWith(".")) {
            strTrim = strTrim.substring(1);
        }
        if (strTrim.startsWith("_")) {
            strTrim = strTrim.substring(1);
        }
        if (strTrim.endsWith(".")) {
            return strTrim.substring(0, strTrim.length() - 1);
        }
        return strTrim;
    }

    @Override // javax.jmdns.ServiceInfo
    public synchronized String getPropertyString(String str) {
        byte[] bArr = getProperties().get(str);
        if (bArr == null) {
            return null;
        }
        if (bArr == ByteWrangler.NO_VALUE) {
            return "true";
        }
        return ByteWrangler.readUTF(bArr, 0, bArr.length);
    }

    @Override // javax.jmdns.ServiceInfo
    public String getURL(String str) {
        String[] uRLs = getURLs(str);
        if (uRLs.length > 0) {
            return uRLs[0];
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append("://null:");
        sb.append(getPort());
        return StringBuilderCache.release(sb);
    }

    @Override // javax.jmdns.ServiceInfo
    public boolean hasSameAddresses(ServiceInfo serviceInfo) {
        if (serviceInfo == null) {
            return false;
        }
        if (serviceInfo instanceof ServiceInfoImpl) {
            ServiceInfoImpl serviceInfoImpl = (ServiceInfoImpl) serviceInfo;
            if (this._ipv4Addresses.size() != serviceInfoImpl._ipv4Addresses.size() || this._ipv6Addresses.size() != serviceInfoImpl._ipv6Addresses.size() || !this._ipv4Addresses.equals(serviceInfoImpl._ipv4Addresses) || !this._ipv6Addresses.equals(serviceInfoImpl._ipv6Addresses)) {
                return false;
            }
            return true;
        }
        InetAddress[] inetAddresses = getInetAddresses();
        InetAddress[] inetAddresses2 = serviceInfo.getInetAddresses();
        if (inetAddresses.length != inetAddresses2.length || !new HashSet(Arrays.asList(inetAddresses)).equals(new HashSet(Arrays.asList(inetAddresses2)))) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00a9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.Map<javax.jmdns.ServiceInfo.Fields, java.lang.String> checkQualifiedNameMap(java.util.Map<javax.jmdns.ServiceInfo.Fields, java.lang.String> r5) {
        /*
            java.util.HashMap r4 = new java.util.HashMap
            r0 = 5
            r4.<init>(r0)
            javax.jmdns.ServiceInfo$Fields r3 = javax.jmdns.ServiceInfo.Fields.Domain
            boolean r0 = r5.containsKey(r3)
            java.lang.String r2 = "local"
            if (r0 == 0) goto Lab
            java.lang.Object r1 = r5.get(r3)
            java.lang.String r1 = (java.lang.String) r1
            if (r1 == 0) goto L1f
        L18:
            int r0 = r1.length()
            if (r0 == 0) goto L1f
            r2 = r1
        L1f:
            java.lang.String r0 = removeSeparators(r2)
            r4.put(r3, r0)
            javax.jmdns.ServiceInfo$Fields r3 = javax.jmdns.ServiceInfo.Fields.Protocol
            boolean r0 = r5.containsKey(r3)
            java.lang.String r2 = "tcp"
            if (r0 == 0) goto La9
            java.lang.Object r1 = r5.get(r3)
            java.lang.String r1 = (java.lang.String) r1
            if (r1 == 0) goto L3f
        L38:
            int r0 = r1.length()
            if (r0 == 0) goto L3f
            r2 = r1
        L3f:
            java.lang.String r0 = removeSeparators(r2)
            r4.put(r3, r0)
            javax.jmdns.ServiceInfo$Fields r2 = javax.jmdns.ServiceInfo.Fields.Application
            boolean r0 = r5.containsKey(r2)
            java.lang.String r3 = ""
            if (r0 == 0) goto La7
            java.lang.Object r1 = r5.get(r2)
            java.lang.String r1 = (java.lang.String) r1
            if (r1 == 0) goto L5e
        L58:
            int r0 = r1.length()
            if (r0 != 0) goto L5f
        L5e:
            r1 = r3
        L5f:
            java.lang.String r0 = removeSeparators(r1)
            r4.put(r2, r0)
            javax.jmdns.ServiceInfo$Fields r2 = javax.jmdns.ServiceInfo.Fields.Instance
            boolean r0 = r5.containsKey(r2)
            if (r0 == 0) goto La5
            java.lang.Object r1 = r5.get(r2)
            java.lang.String r1 = (java.lang.String) r1
            if (r1 == 0) goto L7c
        L76:
            int r0 = r1.length()
            if (r0 != 0) goto L7d
        L7c:
            r1 = r3
        L7d:
            java.lang.String r0 = removeSeparators(r1)
            r4.put(r2, r0)
            javax.jmdns.ServiceInfo$Fields r2 = javax.jmdns.ServiceInfo.Fields.Subtype
            boolean r0 = r5.containsKey(r2)
            if (r0 == 0) goto La3
            java.lang.Object r1 = r5.get(r2)
            java.lang.String r1 = (java.lang.String) r1
            if (r1 == 0) goto L9b
        L94:
            int r0 = r1.length()
            if (r0 == 0) goto L9b
            r3 = r1
        L9b:
            java.lang.String r0 = removeSeparators(r3)
            r4.put(r2, r0)
            return r4
        La3:
            r1 = r3
            goto L94
        La5:
            r1 = r3
            goto L76
        La7:
            r1 = r3
            goto L58
        La9:
            r1 = r2
            goto L38
        Lab:
            r1 = r2
            goto L18
        */
        throw new UnsupportedOperationException("Method not decompiled: javax.jmdns.impl.ServiceInfoImpl.checkQualifiedNameMap(java.util.Map):java.util.Map");
    }

    private boolean handleExpiredRecord(DNSRecord dNSRecord) {
        int i = AnonymousClass1.$SwitchMap$javax$jmdns$impl$constants$DNSRecordType[dNSRecord.getRecordType().ordinal()];
        if (i != 1 && i != 2) {
            String str = TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Unhandled expired record: ");
            sb.append(dNSRecord);
            JmdnsLogger.verbose(str, StringBuilderCache.release(sb));
            return false;
        }
        if (!dNSRecord.getName().equalsIgnoreCase(getServer())) {
            return false;
        }
        DNSRecord.Address address = (DNSRecord.Address) dNSRecord;
        if (DNSRecordType.TYPE_A.equals(dNSRecord.getRecordType())) {
            InetAddress address2 = address.getAddress();
            if (this._ipv4Addresses.remove(address2)) {
                String str2 = TAG;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("Removed expired IPv4: ");
                sb2.append(address2);
                JmdnsLogger.debug(str2, StringBuilderCache.release(sb2));
                return true;
            }
            String str3 = TAG;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("Expired IPv4 not in this service: ");
            sb3.append(address2);
            JmdnsLogger.debug(str3, StringBuilderCache.release(sb3));
            return false;
        }
        InetAddress address3 = address.getAddress();
        if (this._ipv6Addresses.remove(address3)) {
            String str4 = TAG;
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("Removed expired IPv6: ");
            sb4.append(address3);
            JmdnsLogger.debug(str4, StringBuilderCache.release(sb4));
            return true;
        }
        String str5 = TAG;
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("Expired IPv6 not in this service: ");
        sb5.append(address3);
        JmdnsLogger.debug(str5, StringBuilderCache.release(sb5));
        return false;
    }

    @Override // javax.jmdns.ServiceInfo
    public String[] getURLs(String str) {
        InetAddress[] inetAddresses = getInetAddresses();
        ArrayList arrayList = new ArrayList(inetAddresses.length);
        for (InetAddress inetAddress : inetAddresses) {
            String strM1859x6e257d8e = m1859x6e257d8e(inetAddress);
            if (inetAddress instanceof Inet6Address) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[");
                sb.append(strM1859x6e257d8e);
                sb.append("]");
                strM1859x6e257d8e = StringBuilderCache.release(sb);
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(str);
            sb2.append("://");
            sb2.append(strM1859x6e257d8e);
            sb2.append(Constants.COLON_SEPARATOR);
            sb2.append(getPort());
            String strRelease = StringBuilderCache.release(sb2);
            String propertyString = getPropertyString(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH);
            if (propertyString != null) {
                if (propertyString.indexOf("://") >= 0) {
                    strRelease = propertyString;
                } else {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(strRelease);
                    if (!propertyString.startsWith("/")) {
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("/");
                        sb4.append(propertyString);
                        propertyString = StringBuilderCache.release(sb4);
                    }
                    sb3.append(propertyString);
                    strRelease = StringBuilderCache.release(sb3);
                }
            }
            arrayList.add(strRelease);
        }
        return (String[]) arrayList.toArray(new String[arrayList.size()]);
    }

    public ServiceInfoImpl(ServiceInfo serviceInfo) {
        this._ipv4Addresses = Collections.synchronizedSet(new LinkedHashSet());
        this._ipv6Addresses = Collections.synchronizedSet(new LinkedHashSet());
        if (serviceInfo != null) {
            this._domain = serviceInfo.getDomain();
            this._protocol = serviceInfo.getProtocol();
            this._application = serviceInfo.getApplication();
            this._name = serviceInfo.getName();
            this._subtype = serviceInfo.getSubtype();
            this._port = serviceInfo.getPort();
            this._weight = serviceInfo.getWeight();
            this._priority = serviceInfo.getPriority();
            this._text = serviceInfo.getTextBytes();
            this._persistent = serviceInfo.isPersistent();
            for (Inet6Address inet6Address : serviceInfo.getInet6Addresses()) {
                this._ipv6Addresses.add(inet6Address);
            }
            for (Inet4Address inet4Address : serviceInfo.getInet4Addresses()) {
                this._ipv4Addresses.add(inet4Address);
            }
        }
        this._state = new ServiceInfoState(this);
    }

    @Override // javax.jmdns.impl.DNSStatefulObject
    public void associateWithTask(DNSTask dNSTask, DNSState dNSState) {
        this._state.associateWithTask(dNSTask, dNSState);
    }

    @Override // javax.jmdns.impl.DNSStatefulObject
    public boolean isAssociatedWithTask(DNSTask dNSTask, DNSState dNSState) {
        return this._state.isAssociatedWithTask(dNSTask, dNSState);
    }

    @Override // javax.jmdns.impl.DNSListener
    public void updateRecord(DNSCache dNSCache, long j, DNSEntry dNSEntry) {
        boolean zHandleUpdateRecord;
        String simpleName;
        if (!(dNSEntry instanceof DNSRecord)) {
            String str = TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("DNSEntry is not of type 'DNSRecord' but of type ");
            if (dNSEntry == null) {
                simpleName = "null";
            } else {
                simpleName = dNSEntry.getClass().getSimpleName();
            }
            sb.append(simpleName);
            JmdnsLogger.verbose(str, StringBuilderCache.release(sb));
            return;
        }
        DNSRecord dNSRecord = (DNSRecord) dNSEntry;
        if (dNSRecord.isExpired(j)) {
            zHandleUpdateRecord = handleExpiredRecord(dNSRecord);
        } else {
            zHandleUpdateRecord = handleUpdateRecord(dNSCache, j, dNSRecord);
        }
        if (zHandleUpdateRecord) {
            JmDNSImpl dns = getDns();
            if (dns != null) {
                if (hasData()) {
                    dns.handleServiceResolved(new ServiceEventImpl(dns, getType(), getName(), clone()));
                }
                synchronized (this) {
                    notifyAll();
                }
                return;
            }
            JmdnsLogger.debug(TAG, "JmDNS not available.");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private boolean handleUpdateRecord(DNSCache dNSCache, long j, DNSRecord dNSRecord) {
        boolean z;
        int i = AnonymousClass1.$SwitchMap$javax$jmdns$impl$constants$DNSRecordType[dNSRecord.getRecordType().ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i == 5 && getSubtype().length() == 0 && dNSRecord.getSubtype().length() != 0) {
                            this._subtype = dNSRecord.getSubtype();
                        } else {
                            return false;
                        }
                    } else {
                        if (dNSRecord.getName().equalsIgnoreCase(getQualifiedName())) {
                            this._text = ((DNSRecord.Text) dNSRecord).getText();
                            this._props = null;
                            return true;
                        }
                        return false;
                    }
                } else if (dNSRecord.getName().equalsIgnoreCase(getQualifiedName())) {
                    DNSRecord.Service service = (DNSRecord.Service) dNSRecord;
                    String str = this._server;
                    if (str != null && str.equalsIgnoreCase(service.getServer())) {
                        z = false;
                    } else {
                        z = true;
                    }
                    this._server = service.getServer();
                    this._port = service.getPort();
                    this._weight = service.getWeight();
                    this._priority = service.getPriority();
                    if (z) {
                        this._ipv4Addresses.clear();
                        this._ipv6Addresses.clear();
                        Iterator<? extends DNSEntry> it = dNSCache.getDNSEntryList(this._server, DNSRecordType.TYPE_A, DNSRecordClass.CLASS_IN).iterator();
                        while (it.hasNext()) {
                            updateRecord(dNSCache, j, it.next());
                        }
                        Iterator<? extends DNSEntry> it2 = dNSCache.getDNSEntryList(this._server, DNSRecordType.TYPE_AAAA, DNSRecordClass.CLASS_IN).iterator();
                        while (it2.hasNext()) {
                            updateRecord(dNSCache, j, it2.next());
                        }
                        return false;
                    }
                } else {
                    return false;
                }
                return true;
            }
            if (dNSRecord.getName().equalsIgnoreCase(getServer())) {
                DNSRecord.Address address = (DNSRecord.Address) dNSRecord;
                if (address.getAddress() instanceof Inet6Address) {
                    if (this._ipv6Addresses.add(address.getAddress())) {
                        return true;
                    }
                    return false;
                }
                return false;
            }
            return false;
        }
        if (dNSRecord.getName().equalsIgnoreCase(getServer())) {
            DNSRecord.Address address2 = (DNSRecord.Address) dNSRecord;
            if (address2.getAddress() instanceof Inet4Address) {
                if (this._ipv4Addresses.add(address2.getAddress())) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public Collection<DNSRecord> answers(DNSRecordClass dNSRecordClass, boolean z, int i, HostInfo hostInfo) {
        ArrayList arrayList = new ArrayList();
        if (dNSRecordClass == DNSRecordClass.CLASS_ANY || dNSRecordClass == DNSRecordClass.CLASS_IN) {
            int i2 = i;
            if (getSubtype().length() > 0) {
                i2 = i2;
                arrayList.add(new DNSRecord.Pointer(getTypeWithSubtype(), DNSRecordClass.CLASS_IN, false, i2, getQualifiedName()));
            }
            String type = getType();
            DNSRecordClass dNSRecordClass2 = DNSRecordClass.CLASS_IN;
            int i3 = i2;
            arrayList.add(new DNSRecord.Pointer(type, dNSRecordClass2, false, i3, getQualifiedName()));
            arrayList.add(new DNSRecord.Service(getQualifiedName(), dNSRecordClass2, z, i3, this._priority, this._weight, this._port, hostInfo.getName()));
            arrayList.add(new DNSRecord.Text(getQualifiedName(), dNSRecordClass2, z, i3, getTextBytes()));
        }
        return arrayList;
    }

    public static Map<ServiceInfo.Fields, String> createQualifiedMap(String str, String str2, String str3, String str4, String str5) {
        HashMap map = new HashMap(5);
        map.put(ServiceInfo.Fields.Instance, str);
        map.put(ServiceInfo.Fields.Application, str2);
        map.put(ServiceInfo.Fields.Protocol, str3);
        map.put(ServiceInfo.Fields.Domain, str4);
        map.put(ServiceInfo.Fields.Subtype, str5);
        return map;
    }

    public ServiceInfoImpl(Map<ServiceInfo.Fields, String> map, int i, int i2, int i3, boolean z, Map<String, ?> map2) {
        this(map, i, i2, i3, z, ByteWrangler.textFromProperties(map2));
    }

    public ServiceInfoImpl(Map<ServiceInfo.Fields, String> map, int i, int i2, int i3, boolean z, byte[] bArr) {
        Map<ServiceInfo.Fields, String> mapCheckQualifiedNameMap = checkQualifiedNameMap(map);
        this._domain = mapCheckQualifiedNameMap.get(ServiceInfo.Fields.Domain);
        this._protocol = mapCheckQualifiedNameMap.get(ServiceInfo.Fields.Protocol);
        this._application = mapCheckQualifiedNameMap.get(ServiceInfo.Fields.Application);
        this._name = mapCheckQualifiedNameMap.get(ServiceInfo.Fields.Instance);
        this._subtype = mapCheckQualifiedNameMap.get(ServiceInfo.Fields.Subtype);
        this._port = i;
        this._weight = i2;
        this._priority = i3;
        this._text = bArr;
        setNeedTextAnnouncing(false);
        this._state = new ServiceInfoState(this);
        this._persistent = z;
        this._ipv4Addresses = Collections.synchronizedSet(new LinkedHashSet());
        this._ipv6Addresses = Collections.synchronizedSet(new LinkedHashSet());
    }

    public ServiceInfoImpl(Map<ServiceInfo.Fields, String> map, int i, int i2, int i3, boolean z, String str) {
        this(map, i, i2, i3, z, (byte[]) null);
        try {
            this._text = ByteWrangler.encodeText(str);
            this._server = str;
        } catch (IOException e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Unexpected exception: ");
            sb.append(e);
            throw new RuntimeException(StringBuilderCache.release(sb));
        }
    }

    public ServiceInfoImpl(String str, String str2, String str3, int i, int i2, int i3, boolean z, byte[] bArr) {
        this(ServiceTypeDecoder.decodeQualifiedNameMap(str, str2, str3), i, i2, i3, z, bArr);
    }

    public ServiceInfoImpl(String str, String str2, String str3, int i, int i2, int i3, boolean z, Map<String, ?> map) {
        this(ServiceTypeDecoder.decodeQualifiedNameMap(str, str2, str3), i, i2, i3, z, ByteWrangler.textFromProperties(map));
    }

    public ServiceInfoImpl(String str, String str2, String str3, int i, int i2, int i3, boolean z, String str4) {
        this(ServiceTypeDecoder.decodeQualifiedNameMap(str, str2, str3), i, i2, i3, z, (byte[]) null);
        try {
            this._text = ByteWrangler.encodeText(str4);
            this._server = str4;
        } catch (IOException e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Unexpected exception: ");
            sb.append(e);
            throw new RuntimeException(StringBuilderCache.release(sb));
        }
    }
}
