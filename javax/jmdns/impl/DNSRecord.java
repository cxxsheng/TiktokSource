package javax.jmdns.impl;

import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.Inet4Address;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.Random;
import javax.jmdns.ServiceEvent;
import javax.jmdns.ServiceInfo;
import javax.jmdns.impl.DNSOutgoing;
import javax.jmdns.impl.NameRegister;
import javax.jmdns.impl.constants.DNSConstants;
import javax.jmdns.impl.constants.DNSRecordClass;
import javax.jmdns.impl.constants.DNSRecordType;
import javax.jmdns.impl.util.ByteWrangler;
import javax.jmdns.logger.JmdnsLogger;

/* loaded from: classes43.dex */
public abstract class DNSRecord extends DNSEntry {
    public static final String TAG = "DNSRecord";
    public long _created;
    public int _isStaleAndShouldBeRefreshedPercentage;
    public final int _randomStaleRefreshOffset;
    public InetAddress _source;
    public int _ttl;

    public abstract DNSOutgoing addAnswer(JmDNSImpl jmDNSImpl, DNSIncoming dNSIncoming, InetAddress inetAddress, int i, DNSOutgoing dNSOutgoing);

    public abstract ServiceEvent getServiceEvent(JmDNSImpl jmDNSImpl);

    public abstract ServiceInfo getServiceInfo(boolean z);

    public abstract boolean handleQuery(JmDNSImpl jmDNSImpl, long j);

    public abstract boolean handleResponse(JmDNSImpl jmDNSImpl);

    public abstract boolean isSingleValued();

    public abstract boolean sameValue(DNSRecord dNSRecord);

    public abstract void write(DNSOutgoing.MessageOutputStream messageOutputStream);

    public static abstract class Address extends DNSRecord {
        public static final String TAG = Address.class.getSimpleName();
        public InetAddress _addr;

        /* renamed from: javax_jmdns_impl_DNSRecord$Address_-1209539969_java_net_InetAddress_getHostAddress, reason: not valid java name */
        public static String m1850xff43bbdb(InetAddress inetAddress) {
            if (HeliosOptimize.shouldSkip(102400, inetAddress)) {
                return inetAddress.getHostAddress();
            }
            Object[] objArr = new Object[0];
            if (HeliosOptimize.shouldSkip(102400, inetAddress, objArr)) {
                return inetAddress.getHostAddress();
            }
            HeliosApiHook heliosApiHook = new HeliosApiHook();
            ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/lang/String;");
            extraInfo.setHashTokenValue(-1209539969);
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

        public static byte[] javax_jmdns_impl_DNSRecord$Address_466344528_java_net_InetAddress_getAddress(InetAddress inetAddress) {
            if (HeliosOptimize.shouldSkip(100029, inetAddress)) {
                return inetAddress.getAddress();
            }
            Object[] objArr = new Object[0];
            if (HeliosOptimize.shouldSkip(100029, inetAddress, objArr)) {
                return inetAddress.getAddress();
            }
            HeliosApiHook heliosApiHook = new HeliosApiHook();
            ExtraInfo extraInfo = new ExtraInfo(false, "()[B");
            extraInfo.setHashTokenValue(466344528);
            extraInfo.psm = 0;
            Result resultPreInvoke = heliosApiHook.preInvoke(100029, "java/net/InetAddress", "getAddress", inetAddress, objArr, "byte[]", extraInfo);
            if (resultPreInvoke.isIntercept()) {
                heliosApiHook.postInvoke(100029, "java/net/InetAddress", "getAddress", inetAddress, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
                return (byte[]) resultPreInvoke.getReturnValue();
            }
            byte[] address = inetAddress.getAddress();
            heliosApiHook.postInvoke(100029, "java/net/InetAddress", "getAddress", inetAddress, objArr, address, extraInfo, true);
            return address;
        }

        @Override // javax.jmdns.impl.DNSRecord
        public DNSOutgoing addAnswer(JmDNSImpl jmDNSImpl, DNSIncoming dNSIncoming, InetAddress inetAddress, int i, DNSOutgoing dNSOutgoing) {
            return dNSOutgoing;
        }

        @Override // javax.jmdns.impl.DNSRecord
        public boolean isSingleValued() {
            return false;
        }

        public InetAddress getAddress() {
            return this._addr;
        }

        @Override // javax.jmdns.impl.DNSRecord
        public ServiceInfo getServiceInfo(boolean z) {
            return new ServiceInfoImpl(getQualifiedNameMap(), 0, 0, 0, z, (byte[]) null);
        }

        public boolean sameName(DNSRecord dNSRecord) {
            return getName().equalsIgnoreCase(dNSRecord.getName());
        }

        @Override // javax.jmdns.impl.DNSRecord
        public ServiceEvent getServiceEvent(JmDNSImpl jmDNSImpl) {
            ServiceInfo serviceInfo = getServiceInfo(false);
            ((ServiceInfoImpl) serviceInfo).setDns(jmDNSImpl);
            return new ServiceEventImpl(jmDNSImpl, serviceInfo.getType(), serviceInfo.getName(), serviceInfo);
        }

        public boolean same(DNSRecord dNSRecord) {
            if (!(dNSRecord instanceof Address) || !sameName(dNSRecord) || !sameValue(dNSRecord)) {
                return false;
            }
            return true;
        }

        @Override // javax.jmdns.impl.DNSEntry
        public void toByteArray(DataOutputStream dataOutputStream) throws IOException {
            super.toByteArray(dataOutputStream);
            for (byte b : javax_jmdns_impl_DNSRecord$Address_466344528_java_net_InetAddress_getAddress(getAddress())) {
                dataOutputStream.writeByte(b);
            }
        }

        @Override // javax.jmdns.impl.DNSRecord
        public boolean sameValue(DNSRecord dNSRecord) {
            try {
                if (!(dNSRecord instanceof Address)) {
                    return false;
                }
                Address address = (Address) dNSRecord;
                if (getAddress() == null && address.getAddress() != null) {
                    return false;
                }
                return getAddress().equals(address.getAddress());
            } catch (Exception e) {
                String str = TAG;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Failed to compare addresses of DNSRecords:");
                sb.append(e);
                JmdnsLogger.info(str, StringBuilderCache.release(sb));
                return false;
            }
        }

        @Override // javax.jmdns.impl.DNSRecord, javax.jmdns.impl.DNSEntry
        public void toString(StringBuilder sb) {
            String strM1850xff43bbdb;
            super.toString(sb);
            sb.append(" address: '");
            if (getAddress() != null) {
                strM1850xff43bbdb = m1850xff43bbdb(getAddress());
            } else {
                strM1850xff43bbdb = "null";
            }
            sb.append(strM1850xff43bbdb);
            sb.append('\'');
        }

        @Override // javax.jmdns.impl.DNSRecord
        public boolean handleResponse(JmDNSImpl jmDNSImpl) {
            if (jmDNSImpl.getLocalHost().conflictWithRecord(this)) {
                JmdnsLogger.debug(TAG, "handleResponse() Denial detected");
                if (jmDNSImpl.isProbing()) {
                    jmDNSImpl.getLocalHost().incrementHostName();
                    jmDNSImpl.getCache().clear();
                    Iterator<ServiceInfo> it = jmDNSImpl.getServices().values().iterator();
                    while (it.hasNext()) {
                        ((ServiceInfoImpl) it.next()).revertState();
                    }
                }
                jmDNSImpl.revertState();
                return true;
            }
            return false;
        }

        @Override // javax.jmdns.impl.DNSRecord
        public boolean handleQuery(JmDNSImpl jmDNSImpl, long j) throws IOException {
            Address dNSAddressRecord;
            if (!jmDNSImpl.getLocalHost().conflictWithRecord(this) || (dNSAddressRecord = jmDNSImpl.getLocalHost().getDNSAddressRecord(getRecordType(), isUnique(), DNSConstants.DNS_TTL)) == null) {
                return false;
            }
            int iCompareTo = compareTo(dNSAddressRecord);
            if (iCompareTo == 0) {
                JmdnsLogger.debug(TAG, "handleQuery() Ignoring an identical address query");
                return false;
            }
            JmdnsLogger.debug(TAG, "handleQuery() Conflicting query detected.");
            if (jmDNSImpl.isProbing() && iCompareTo > 0) {
                jmDNSImpl.getLocalHost().incrementHostName();
                jmDNSImpl.getCache().clear();
                Iterator<ServiceInfo> it = jmDNSImpl.getServices().values().iterator();
                while (it.hasNext()) {
                    ((ServiceInfoImpl) it.next()).revertState();
                }
            }
            jmDNSImpl.revertState();
            return true;
        }

        public Address(String str, DNSRecordType dNSRecordType, DNSRecordClass dNSRecordClass, boolean z, int i, InetAddress inetAddress) {
            super(str, dNSRecordType, dNSRecordClass, z, i);
            this._addr = inetAddress;
        }

        public Address(String str, DNSRecordType dNSRecordType, DNSRecordClass dNSRecordClass, boolean z, int i, byte[] bArr) {
            super(str, dNSRecordType, dNSRecordClass, z, i);
            try {
                this._addr = InetAddress.getByAddress(bArr);
            } catch (UnknownHostException e) {
                JmdnsLogger.warn(TAG, "Address() exception ", e);
            }
        }
    }

    public static class Pointer extends DNSRecord {
        public static final String TAG = Pointer.class.getSimpleName();
        public final String _alias;

        @Override // javax.jmdns.impl.DNSRecord
        public DNSOutgoing addAnswer(JmDNSImpl jmDNSImpl, DNSIncoming dNSIncoming, InetAddress inetAddress, int i, DNSOutgoing dNSOutgoing) {
            return dNSOutgoing;
        }

        @Override // javax.jmdns.impl.DNSRecord
        public boolean handleQuery(JmDNSImpl jmDNSImpl, long j) {
            return false;
        }

        @Override // javax.jmdns.impl.DNSRecord
        public boolean handleResponse(JmDNSImpl jmDNSImpl) {
            return false;
        }

        @Override // javax.jmdns.impl.DNSRecord
        public boolean isSingleValued() {
            return false;
        }

        public String getAlias() {
            return this._alias;
        }

        @Override // javax.jmdns.impl.DNSRecord
        public void write(DNSOutgoing.MessageOutputStream messageOutputStream) {
            messageOutputStream.writeName(this._alias);
        }

        @Override // javax.jmdns.impl.DNSRecord
        public ServiceEvent getServiceEvent(JmDNSImpl jmDNSImpl) {
            ServiceInfo serviceInfo = getServiceInfo(false);
            ((ServiceInfoImpl) serviceInfo).setDns(jmDNSImpl);
            String type = serviceInfo.getType();
            return new ServiceEventImpl(jmDNSImpl, type, JmDNSImpl.toUnqualifiedName(type, getAlias()), serviceInfo);
        }

        @Override // javax.jmdns.impl.DNSEntry
        public boolean isSameEntry(DNSEntry dNSEntry) {
            if (super.isSameEntry(dNSEntry) && (dNSEntry instanceof Pointer) && sameValue((DNSRecord) dNSEntry)) {
                return true;
            }
            return false;
        }

        @Override // javax.jmdns.impl.DNSRecord
        public boolean sameValue(DNSRecord dNSRecord) {
            if (!(dNSRecord instanceof Pointer)) {
                return false;
            }
            Pointer pointer = (Pointer) dNSRecord;
            String str = this._alias;
            if (str == null && pointer._alias != null) {
                return false;
            }
            return str.equals(pointer._alias);
        }

        @Override // javax.jmdns.impl.DNSRecord, javax.jmdns.impl.DNSEntry
        public void toString(StringBuilder sb) {
            super.toString(sb);
            sb.append(" alias: '");
            String str = this._alias;
            if (str != null) {
                str.toString();
            } else {
                str = "null";
            }
            sb.append(str);
            sb.append('\'');
        }

        @Override // javax.jmdns.impl.DNSRecord
        public ServiceInfo getServiceInfo(boolean z) {
            if (isServicesDiscoveryMetaQuery()) {
                return new ServiceInfoImpl(ServiceTypeDecoder.decodeQualifiedNameMapForType(getAlias()), 0, 0, 0, z, (byte[]) null);
            }
            if (isReverseLookup()) {
                return new ServiceInfoImpl(getQualifiedNameMap(), 0, 0, 0, z, (byte[]) null);
            }
            if (isDomainDiscoveryQuery()) {
                return new ServiceInfoImpl(getQualifiedNameMap(), 0, 0, 0, z, (byte[]) null);
            }
            Map<ServiceInfo.Fields, String> mapDecodeQualifiedNameMapForType = ServiceTypeDecoder.decodeQualifiedNameMapForType(getAlias());
            ServiceInfo.Fields fields = ServiceInfo.Fields.Subtype;
            mapDecodeQualifiedNameMapForType.put(fields, getQualifiedNameMap().get(fields));
            return new ServiceInfoImpl(mapDecodeQualifiedNameMapForType, 0, 0, 0, z, getAlias());
        }

        public Pointer(String str, DNSRecordClass dNSRecordClass, boolean z, int i, String str2) {
            super(str, DNSRecordType.TYPE_PTR, dNSRecordClass, z, i);
            this._alias = str2;
        }
    }

    public static class Service extends DNSRecord {
        public static final String TAG = Service.class.getSimpleName();
        public final int _port;
        public final int _priority;
        public final String _server;
        public final int _weight;

        @Override // javax.jmdns.impl.DNSRecord
        public boolean isSingleValued() {
            return true;
        }

        public int getPort() {
            return this._port;
        }

        public int getPriority() {
            return this._priority;
        }

        public String getServer() {
            return this._server;
        }

        public int getWeight() {
            return this._weight;
        }

        @Override // javax.jmdns.impl.DNSRecord
        public ServiceEvent getServiceEvent(JmDNSImpl jmDNSImpl) {
            ServiceInfo serviceInfo = getServiceInfo(false);
            ((ServiceInfoImpl) serviceInfo).setDns(jmDNSImpl);
            return new ServiceEventImpl(jmDNSImpl, serviceInfo.getType(), serviceInfo.getName(), serviceInfo);
        }

        @Override // javax.jmdns.impl.DNSRecord
        public ServiceInfo getServiceInfo(boolean z) {
            return new ServiceInfoImpl(getQualifiedNameMap(), this._port, this._weight, this._priority, z, (byte[]) null);
        }

        @Override // javax.jmdns.impl.DNSEntry
        public void toByteArray(DataOutputStream dataOutputStream) throws IOException {
            super.toByteArray(dataOutputStream);
            dataOutputStream.writeShort(this._priority);
            dataOutputStream.writeShort(this._weight);
            dataOutputStream.writeShort(this._port);
            try {
                dataOutputStream.write(this._server.getBytes("UTF-8"));
            } catch (UnsupportedEncodingException unused) {
            }
        }

        @Override // javax.jmdns.impl.DNSRecord, javax.jmdns.impl.DNSEntry
        public void toString(StringBuilder sb) {
            super.toString(sb);
            sb.append(" server: '");
            sb.append(this._server);
            sb.append(':');
            sb.append(this._port);
            sb.append('\'');
        }

        @Override // javax.jmdns.impl.DNSRecord
        public boolean sameValue(DNSRecord dNSRecord) {
            if (!(dNSRecord instanceof Service)) {
                return false;
            }
            Service service = (Service) dNSRecord;
            if (this._priority != service._priority || this._weight != service._weight || this._port != service._port || !this._server.equals(service._server)) {
                return false;
            }
            return true;
        }

        @Override // javax.jmdns.impl.DNSRecord
        public void write(DNSOutgoing.MessageOutputStream messageOutputStream) {
            messageOutputStream.writeShort(this._priority);
            messageOutputStream.writeShort(this._weight);
            messageOutputStream.writeShort(this._port);
            if (DNSIncoming.USE_DOMAIN_NAME_FORMAT_FOR_SRV_TARGET) {
                messageOutputStream.writeName(this._server);
                return;
            }
            String str = this._server;
            messageOutputStream.writeUTF(str, 0, str.length());
            messageOutputStream.writeByte(0);
        }

        @Override // javax.jmdns.impl.DNSRecord
        public boolean handleResponse(JmDNSImpl jmDNSImpl) {
            ServiceInfoImpl serviceInfoImpl = (ServiceInfoImpl) jmDNSImpl.getServices().get(getKey());
            if (serviceInfoImpl != null) {
                if (this._port != serviceInfoImpl.getPort() || !this._server.equalsIgnoreCase(jmDNSImpl.getLocalHost().getName())) {
                    String str = TAG;
                    JmdnsLogger.debug(str, "handleResponse() Denial detected");
                    if (serviceInfoImpl.isProbing()) {
                        String lowerCase = serviceInfoImpl.getQualifiedName().toLowerCase(Locale.getDefault());
                        serviceInfoImpl.setName(NameRegister.Factory.getRegistry().incrementName(jmDNSImpl.getLocalHost().getInetAddress(), serviceInfoImpl.getName(), NameRegister.NameType.SERVICE));
                        jmDNSImpl.getServices().remove(lowerCase);
                        jmDNSImpl.getServices().put(serviceInfoImpl.getQualifiedName().toLowerCase(Locale.getDefault()), serviceInfoImpl);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("handleResponse() New unique name chose:");
                        sb.append(serviceInfoImpl.getName());
                        JmdnsLogger.debug(str, StringBuilderCache.release(sb));
                    }
                    serviceInfoImpl.revertState();
                    return true;
                }
                return false;
            }
            return false;
        }

        @Override // javax.jmdns.impl.DNSRecord
        public boolean handleQuery(JmDNSImpl jmDNSImpl, long j) throws IOException {
            ServiceInfoImpl serviceInfoImpl = (ServiceInfoImpl) jmDNSImpl.getServices().get(getKey());
            if (serviceInfoImpl != null && ((serviceInfoImpl.isAnnouncing() || serviceInfoImpl.isAnnounced()) && (this._port != serviceInfoImpl.getPort() || !this._server.equalsIgnoreCase(jmDNSImpl.getLocalHost().getName())))) {
                String str = TAG;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("handleQuery() Conflicting probe detected from: ");
                sb.append(getRecordSource());
                JmdnsLogger.debug(str, StringBuilderCache.release(sb));
                Service service = new Service(serviceInfoImpl.getQualifiedName(), DNSRecordClass.CLASS_IN, true, DNSConstants.DNS_TTL, serviceInfoImpl.getPriority(), serviceInfoImpl.getWeight(), serviceInfoImpl.getPort(), jmDNSImpl.getLocalHost().getName());
                try {
                    if (jmDNSImpl.getInetAddress().equals(getRecordSource())) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("Got conflicting probe from ourselves\nincoming: ");
                        sb2.append(toString());
                        sb2.append("\nlocal   : ");
                        sb2.append(service.toString());
                        JmdnsLogger.warn(str, StringBuilderCache.release(sb2));
                    }
                } catch (IOException e) {
                    JmdnsLogger.warn(TAG, "IOException", e);
                }
                int iCompareTo = compareTo(service);
                if (iCompareTo == 0) {
                    JmdnsLogger.debug(TAG, "handleQuery() Ignoring a identical service query");
                    return false;
                }
                if (serviceInfoImpl.isProbing() && iCompareTo > 0) {
                    String lowerCase = serviceInfoImpl.getQualifiedName().toLowerCase(Locale.getDefault());
                    serviceInfoImpl.setName(NameRegister.Factory.getRegistry().incrementName(jmDNSImpl.getLocalHost().getInetAddress(), serviceInfoImpl.getName(), NameRegister.NameType.SERVICE));
                    jmDNSImpl.getServices().remove(lowerCase);
                    jmDNSImpl.getServices().put(serviceInfoImpl.getQualifiedName().toLowerCase(Locale.getDefault()), serviceInfoImpl);
                    String str2 = TAG;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("handleQuery() Lost tie break: new unique name chosen:");
                    sb3.append(serviceInfoImpl.getName());
                    JmdnsLogger.debug(str2, StringBuilderCache.release(sb3));
                    serviceInfoImpl.revertState();
                    return true;
                }
            }
            return false;
        }

        @Override // javax.jmdns.impl.DNSRecord
        public DNSOutgoing addAnswer(JmDNSImpl jmDNSImpl, DNSIncoming dNSIncoming, InetAddress inetAddress, int i, DNSOutgoing dNSOutgoing) {
            boolean z;
            ServiceInfo serviceInfo = jmDNSImpl.getServices().get(getKey());
            if (serviceInfo != null) {
                if (this._port == serviceInfo.getPort()) {
                    z = true;
                } else {
                    z = false;
                }
                if (z != this._server.equals(jmDNSImpl.getLocalHost().getName())) {
                    return jmDNSImpl.addAnswer(dNSIncoming, inetAddress, i, dNSOutgoing, new Service(serviceInfo.getQualifiedName(), DNSRecordClass.CLASS_IN, true, DNSConstants.DNS_TTL, serviceInfo.getPriority(), serviceInfo.getWeight(), serviceInfo.getPort(), jmDNSImpl.getLocalHost().getName()));
                }
            }
            return dNSOutgoing;
        }

        public Service(String str, DNSRecordClass dNSRecordClass, boolean z, int i, int i2, int i3, int i4, String str2) {
            super(str, DNSRecordType.TYPE_SRV, dNSRecordClass, z, i);
            this._priority = i2;
            this._weight = i3;
            this._port = i4;
            this._server = str2;
        }
    }

    public static class Text extends DNSRecord {
        public static final String TAG = Text.class.getSimpleName();
        public final byte[] _text;

        @Override // javax.jmdns.impl.DNSRecord
        public DNSOutgoing addAnswer(JmDNSImpl jmDNSImpl, DNSIncoming dNSIncoming, InetAddress inetAddress, int i, DNSOutgoing dNSOutgoing) {
            return dNSOutgoing;
        }

        @Override // javax.jmdns.impl.DNSRecord
        public boolean handleQuery(JmDNSImpl jmDNSImpl, long j) {
            return false;
        }

        @Override // javax.jmdns.impl.DNSRecord
        public boolean handleResponse(JmDNSImpl jmDNSImpl) {
            return false;
        }

        @Override // javax.jmdns.impl.DNSRecord
        public boolean isSingleValued() {
            return true;
        }

        public byte[] getText() {
            return this._text;
        }

        @Override // javax.jmdns.impl.DNSRecord
        public void write(DNSOutgoing.MessageOutputStream messageOutputStream) {
            byte[] bArr = this._text;
            messageOutputStream.writeBytes(bArr, 0, bArr.length);
        }

        @Override // javax.jmdns.impl.DNSRecord
        public ServiceInfo getServiceInfo(boolean z) {
            return new ServiceInfoImpl(getQualifiedNameMap(), 0, 0, 0, z, this._text);
        }

        @Override // javax.jmdns.impl.DNSRecord
        public ServiceEvent getServiceEvent(JmDNSImpl jmDNSImpl) {
            ServiceInfo serviceInfo = getServiceInfo(false);
            ((ServiceInfoImpl) serviceInfo).setDns(jmDNSImpl);
            return new ServiceEventImpl(jmDNSImpl, serviceInfo.getType(), serviceInfo.getName(), serviceInfo);
        }

        @Override // javax.jmdns.impl.DNSRecord
        public boolean sameValue(DNSRecord dNSRecord) {
            if (!(dNSRecord instanceof Text)) {
                return false;
            }
            Text text = (Text) dNSRecord;
            byte[] bArr = this._text;
            if ((bArr == null && text._text != null) || text._text.length != bArr.length) {
                return false;
            }
            int length = bArr.length;
            while (true) {
                int i = length - 1;
                if (length > 0) {
                    if (text._text[i] != this._text[i]) {
                        return false;
                    }
                    length = i;
                } else {
                    return true;
                }
            }
        }

        @Override // javax.jmdns.impl.DNSRecord, javax.jmdns.impl.DNSEntry
        public void toString(StringBuilder sb) {
            super.toString(sb);
            sb.append(" text: '");
            String utf = ByteWrangler.readUTF(this._text);
            if (utf != null) {
                if (20 < utf.length()) {
                    sb.append((CharSequence) utf, 0, 17);
                    sb.append("...");
                } else {
                    sb.append(utf);
                }
            }
            sb.append('\'');
        }

        public Text(String str, DNSRecordClass dNSRecordClass, boolean z, int i, byte[] bArr) {
            super(str, DNSRecordType.TYPE_TXT, dNSRecordClass, z, i);
            this._text = (bArr == null || bArr.length <= 0) ? ByteWrangler.EMPTY_TXT : bArr;
        }
    }

    public long getCreated() {
        return this._created;
    }

    public InetAddress getRecordSource() {
        return this._source;
    }

    public int getTTL() {
        return this._ttl;
    }

    public ServiceInfo getServiceInfo() {
        return getServiceInfo(false);
    }

    @Override // javax.jmdns.impl.DNSEntry
    public int hashCode() {
        return super.hashCode();
    }

    public void incrementRefreshPercentage() {
        int i = this._isStaleAndShouldBeRefreshedPercentage + 5;
        this._isStaleAndShouldBeRefreshedPercentage = i;
        if (i > 100) {
            this._isStaleAndShouldBeRefreshedPercentage = 100;
        }
    }

    public void setRecordSource(InetAddress inetAddress) {
        this._source = inetAddress;
    }

    public void setTTL(int i) {
        this._ttl = i;
    }

    public void setWillExpireSoon(long j) {
        this._created = j;
        this._ttl = 1;
    }

    public static class IPv4Address extends Address {
        public static byte[] javax_jmdns_impl_DNSRecord$IPv4Address_747111631_java_net_InetAddress_getAddress(InetAddress inetAddress) {
            if (HeliosOptimize.shouldSkip(100029, inetAddress)) {
                return inetAddress.getAddress();
            }
            Object[] objArr = new Object[0];
            if (HeliosOptimize.shouldSkip(100029, inetAddress, objArr)) {
                return inetAddress.getAddress();
            }
            HeliosApiHook heliosApiHook = new HeliosApiHook();
            ExtraInfo extraInfo = new ExtraInfo(false, "()[B");
            extraInfo.setHashTokenValue(747111631);
            extraInfo.psm = 0;
            Result resultPreInvoke = heliosApiHook.preInvoke(100029, "java/net/InetAddress", "getAddress", inetAddress, objArr, "byte[]", extraInfo);
            if (resultPreInvoke.isIntercept()) {
                heliosApiHook.postInvoke(100029, "java/net/InetAddress", "getAddress", inetAddress, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
                return (byte[]) resultPreInvoke.getReturnValue();
            }
            byte[] address = inetAddress.getAddress();
            heliosApiHook.postInvoke(100029, "java/net/InetAddress", "getAddress", inetAddress, objArr, address, extraInfo, true);
            return address;
        }

        @Override // javax.jmdns.impl.DNSRecord.Address, javax.jmdns.impl.DNSRecord
        public ServiceInfo getServiceInfo(boolean z) {
            ServiceInfoImpl serviceInfoImpl = (ServiceInfoImpl) super.getServiceInfo(z);
            serviceInfoImpl.addAddress((Inet4Address) this._addr);
            return serviceInfoImpl;
        }

        @Override // javax.jmdns.impl.DNSRecord
        public void write(DNSOutgoing.MessageOutputStream messageOutputStream) {
            InetAddress inetAddress = this._addr;
            if (inetAddress != null) {
                byte[] bArrJavax_jmdns_impl_DNSRecord$IPv4Address_747111631_java_net_InetAddress_getAddress = javax_jmdns_impl_DNSRecord$IPv4Address_747111631_java_net_InetAddress_getAddress(inetAddress);
                if (!(this._addr instanceof Inet4Address)) {
                    byte[] bArr = new byte[4];
                    System.arraycopy(bArrJavax_jmdns_impl_DNSRecord$IPv4Address_747111631_java_net_InetAddress_getAddress, 12, bArr, 0, 4);
                    bArrJavax_jmdns_impl_DNSRecord$IPv4Address_747111631_java_net_InetAddress_getAddress = bArr;
                }
                messageOutputStream.writeBytes(bArrJavax_jmdns_impl_DNSRecord$IPv4Address_747111631_java_net_InetAddress_getAddress, 0, bArrJavax_jmdns_impl_DNSRecord$IPv4Address_747111631_java_net_InetAddress_getAddress.length);
            }
        }

        public IPv4Address(String str, DNSRecordClass dNSRecordClass, boolean z, int i, InetAddress inetAddress) {
            super(str, DNSRecordType.TYPE_A, dNSRecordClass, z, i, inetAddress);
        }

        public IPv4Address(String str, DNSRecordClass dNSRecordClass, boolean z, int i, byte[] bArr) {
            super(str, DNSRecordType.TYPE_A, dNSRecordClass, z, i, bArr);
        }
    }

    public static class IPv6Address extends Address {
        /* renamed from: javax_jmdns_impl_DNSRecord$IPv6Address_-62234995_java_net_InetAddress_getAddress, reason: not valid java name */
        public static byte[] m1851xb278274f(InetAddress inetAddress) {
            if (HeliosOptimize.shouldSkip(100029, inetAddress)) {
                return inetAddress.getAddress();
            }
            Object[] objArr = new Object[0];
            if (HeliosOptimize.shouldSkip(100029, inetAddress, objArr)) {
                return inetAddress.getAddress();
            }
            HeliosApiHook heliosApiHook = new HeliosApiHook();
            ExtraInfo extraInfo = new ExtraInfo(false, "()[B");
            extraInfo.setHashTokenValue(-62234995);
            extraInfo.psm = 0;
            Result resultPreInvoke = heliosApiHook.preInvoke(100029, "java/net/InetAddress", "getAddress", inetAddress, objArr, "byte[]", extraInfo);
            if (resultPreInvoke.isIntercept()) {
                heliosApiHook.postInvoke(100029, "java/net/InetAddress", "getAddress", inetAddress, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
                return (byte[]) resultPreInvoke.getReturnValue();
            }
            byte[] address = inetAddress.getAddress();
            heliosApiHook.postInvoke(100029, "java/net/InetAddress", "getAddress", inetAddress, objArr, address, extraInfo, true);
            return address;
        }

        @Override // javax.jmdns.impl.DNSRecord.Address, javax.jmdns.impl.DNSRecord
        public ServiceInfo getServiceInfo(boolean z) {
            ServiceInfoImpl serviceInfoImpl = (ServiceInfoImpl) super.getServiceInfo(z);
            serviceInfoImpl.addAddress((Inet6Address) this._addr);
            return serviceInfoImpl;
        }

        @Override // javax.jmdns.impl.DNSRecord
        public void write(DNSOutgoing.MessageOutputStream messageOutputStream) {
            InetAddress inetAddress = this._addr;
            if (inetAddress != null) {
                byte[] bArrM1851xb278274f = m1851xb278274f(inetAddress);
                if (this._addr instanceof Inet4Address) {
                    byte[] bArr = new byte[16];
                    int i = 0;
                    loop0: while (true) {
                        bArr[i] = bArrM1851xb278274f[i - 12];
                        while (true) {
                            i++;
                            if (i >= 16) {
                                break loop0;
                            } else if (i >= 11) {
                                bArr[i] = 0;
                            }
                        }
                    }
                    bArrM1851xb278274f = bArr;
                }
                messageOutputStream.writeBytes(bArrM1851xb278274f, 0, bArrM1851xb278274f.length);
            }
        }

        public IPv6Address(String str, DNSRecordClass dNSRecordClass, boolean z, int i, InetAddress inetAddress) {
            super(str, DNSRecordType.TYPE_AAAA, dNSRecordClass, z, i, inetAddress);
        }

        public IPv6Address(String str, DNSRecordClass dNSRecordClass, boolean z, int i, byte[] bArr) {
            super(str, DNSRecordType.TYPE_AAAA, dNSRecordClass, z, i, bArr);
        }
    }

    public long getExpirationTime(int i) {
        return this._created + (i * this._ttl * 10);
    }

    @Override // javax.jmdns.impl.DNSEntry
    public boolean isExpired(long j) {
        if (getExpirationTime(100) <= j) {
            return true;
        }
        return false;
    }

    @Override // javax.jmdns.impl.DNSEntry
    public boolean isStale(long j) {
        if (getExpirationTime(50) <= j) {
            return true;
        }
        return false;
    }

    public boolean isStaleAndShouldBeRefreshed(long j) {
        if (getExpirationTime(this._isStaleAndShouldBeRefreshedPercentage) <= j) {
            return true;
        }
        return false;
    }

    public void resetTTL(DNSRecord dNSRecord) {
        this._created = dNSRecord._created;
        this._ttl = dNSRecord._ttl;
        this._isStaleAndShouldBeRefreshedPercentage = this._randomStaleRefreshOffset + 80;
    }

    public boolean sameType(DNSRecord dNSRecord) {
        if (getRecordType() == dNSRecord.getRecordType()) {
            return true;
        }
        return false;
    }

    public static class HostInformation extends DNSRecord {
        public String _cpu;
        public String _os;

        @Override // javax.jmdns.impl.DNSRecord
        public DNSOutgoing addAnswer(JmDNSImpl jmDNSImpl, DNSIncoming dNSIncoming, InetAddress inetAddress, int i, DNSOutgoing dNSOutgoing) {
            return dNSOutgoing;
        }

        @Override // javax.jmdns.impl.DNSRecord
        public boolean handleQuery(JmDNSImpl jmDNSImpl, long j) {
            return false;
        }

        @Override // javax.jmdns.impl.DNSRecord
        public boolean handleResponse(JmDNSImpl jmDNSImpl) {
            return false;
        }

        @Override // javax.jmdns.impl.DNSRecord
        public boolean isSingleValued() {
            return true;
        }

        @Override // javax.jmdns.impl.DNSRecord
        public ServiceEvent getServiceEvent(JmDNSImpl jmDNSImpl) {
            ServiceInfo serviceInfo = getServiceInfo(false);
            ((ServiceInfoImpl) serviceInfo).setDns(jmDNSImpl);
            return new ServiceEventImpl(jmDNSImpl, serviceInfo.getType(), serviceInfo.getName(), serviceInfo);
        }

        @Override // javax.jmdns.impl.DNSRecord, javax.jmdns.impl.DNSEntry
        public void toString(StringBuilder sb) {
            super.toString(sb);
            sb.append(" cpu: '");
            sb.append(this._cpu);
            sb.append("' os: '");
            sb.append(this._os);
            sb.append('\'');
        }

        @Override // javax.jmdns.impl.DNSRecord
        public void write(DNSOutgoing.MessageOutputStream messageOutputStream) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this._cpu);
            sb.append(" ");
            sb.append(this._os);
            String strRelease = StringBuilderCache.release(sb);
            messageOutputStream.writeUTF(strRelease, 0, strRelease.length());
        }

        @Override // javax.jmdns.impl.DNSRecord
        public ServiceInfo getServiceInfo(boolean z) {
            HashMap map = new HashMap(2);
            map.put("cpu", this._cpu);
            map.put("os", this._os);
            return new ServiceInfoImpl(getQualifiedNameMap(), 0, 0, 0, z, map);
        }

        @Override // javax.jmdns.impl.DNSRecord
        public boolean sameValue(DNSRecord dNSRecord) {
            if (!(dNSRecord instanceof HostInformation)) {
                return false;
            }
            HostInformation hostInformation = (HostInformation) dNSRecord;
            String str = this._cpu;
            if (str == null && hostInformation._cpu != null) {
                return false;
            }
            if ((this._os == null && hostInformation._os != null) || !str.equals(hostInformation._cpu) || !this._os.equals(hostInformation._os)) {
                return false;
            }
            return true;
        }

        public HostInformation(String str, DNSRecordClass dNSRecordClass, boolean z, int i, String str2, String str3) {
            super(str, DNSRecordType.TYPE_HINFO, dNSRecordClass, z, i);
            this._cpu = str2;
            this._os = str3;
        }
    }

    @Override // javax.jmdns.impl.DNSEntry
    public boolean equals(Object obj) {
        if ((obj instanceof DNSRecord) && super.equals(obj) && sameValue((DNSRecord) obj)) {
            return true;
        }
        return false;
    }

    public int getRemainingTTL(long j) {
        return (int) Math.max(0L, (getExpirationTime(100) - j) / 1000);
    }

    public boolean suppressedBy(DNSRecord dNSRecord) {
        if (equals(dNSRecord) && dNSRecord._ttl > this._ttl / 2) {
            return true;
        }
        return false;
    }

    public boolean suppressedBy(DNSIncoming dNSIncoming) {
        try {
            Iterator<DNSRecord> it = dNSIncoming.getAllAnswers().iterator();
            while (it.hasNext()) {
                if (suppressedBy(it.next())) {
                    return true;
                }
            }
            return false;
        } catch (ArrayIndexOutOfBoundsException e) {
            String str = TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("suppressedBy() message ");
            sb.append(dNSIncoming);
            sb.append(" exception ");
            JmdnsLogger.warn(str, StringBuilderCache.release(sb), e);
            return false;
        }
    }

    @Override // javax.jmdns.impl.DNSEntry
    public void toString(StringBuilder sb) {
        super.toString(sb);
        int remainingTTL = getRemainingTTL(System.currentTimeMillis());
        sb.append(" ttl: '");
        sb.append(remainingTTL);
        sb.append('/');
        sb.append(this._ttl);
        sb.append('\'');
    }

    public DNSRecord(String str, DNSRecordType dNSRecordType, DNSRecordClass dNSRecordClass, boolean z, int i) {
        super(str, dNSRecordType, dNSRecordClass, z);
        this._ttl = i;
        this._created = System.currentTimeMillis();
        int iNextInt = new Random().nextInt(3);
        this._randomStaleRefreshOffset = iNextInt;
        this._isStaleAndShouldBeRefreshedPercentage = iNextInt + 80;
    }
}
