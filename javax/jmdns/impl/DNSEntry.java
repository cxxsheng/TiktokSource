package javax.jmdns.impl;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.xiaomi.mipush.sdk.Constants;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.util.Collections;
import java.util.Locale;
import java.util.Map;
import javax.jmdns.ServiceInfo;
import javax.jmdns.impl.constants.DNSRecordClass;
import javax.jmdns.impl.constants.DNSRecordType;

/* loaded from: classes43.dex */
public abstract class DNSEntry {
    public final DNSRecordClass _dnsClass;
    public final String _key;
    public final String _name;
    public final Map<ServiceInfo.Fields, String> _qualifiedNameMap;
    public final DNSRecordType _recordType;
    public final String _type;
    public final boolean _unique;

    public abstract boolean isExpired(long j);

    public abstract boolean isStale(long j);

    public void toString(StringBuilder sb) {
    }

    public boolean isUnique() {
        return this._unique;
    }

    public String getKey() {
        String str = this._key;
        if (str == null) {
            return "";
        }
        return str;
    }

    public String getName() {
        String str = this._name;
        if (str == null) {
            return "";
        }
        return str;
    }

    public Map<ServiceInfo.Fields, String> getQualifiedNameMap() {
        return Collections.unmodifiableMap(this._qualifiedNameMap);
    }

    public DNSRecordClass getRecordClass() {
        DNSRecordClass dNSRecordClass = this._dnsClass;
        if (dNSRecordClass == null) {
            return DNSRecordClass.CLASS_UNKNOWN;
        }
        return dNSRecordClass;
    }

    public DNSRecordType getRecordType() {
        DNSRecordType dNSRecordType = this._recordType;
        if (dNSRecordType == null) {
            return DNSRecordType.TYPE_IGNORE;
        }
        return dNSRecordType;
    }

    public String getType() {
        String str = this._type;
        if (str == null) {
            return "";
        }
        return str;
    }

    public boolean isReverseLookup() {
        if (!isV4ReverseLookup() && !isV6ReverseLookup()) {
            return false;
        }
        return true;
    }

    public String getSubtype() {
        String str = getQualifiedNameMap().get(ServiceInfo.Fields.Subtype);
        if (str == null) {
            return "";
        }
        return str;
    }

    public int hashCode() {
        return getKey().hashCode() + getRecordType().indexValue() + getRecordClass().indexValue();
    }

    public boolean isV4ReverseLookup() {
        return this._qualifiedNameMap.get(ServiceInfo.Fields.Domain).endsWith("in-addr.arpa");
    }

    public boolean isV6ReverseLookup() {
        return this._qualifiedNameMap.get(ServiceInfo.Fields.Domain).endsWith("ip6.arpa");
    }

    public byte[] toByteArray() throws IOException {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
            toByteArray(dataOutputStream);
            dataOutputStream.close();
            return byteArrayOutputStream.toByteArray();
        } catch (IOException unused) {
            throw new InternalError();
        }
    }

    public boolean isServicesDiscoveryMetaQuery() {
        if (this._qualifiedNameMap.get(ServiceInfo.Fields.Application).equals("dns-sd") && this._qualifiedNameMap.get(ServiceInfo.Fields.Instance).equals("_services")) {
            return true;
        }
        return false;
    }

    public boolean isDomainDiscoveryQuery() {
        if (!this._qualifiedNameMap.get(ServiceInfo.Fields.Application).equals("dns-sd")) {
            return false;
        }
        String str = this._qualifiedNameMap.get(ServiceInfo.Fields.Instance);
        if (!"b".equals(str) && !"db".equals(str) && !"r".equals(str) && !"dr".equals(str) && !"lb".equals(str)) {
            return false;
        }
        return true;
    }

    public String toString() {
        String str;
        StringBuilder sb = new StringBuilder(CameraPositionSearchWaitTime.DEFAULT);
        sb.append('[');
        sb.append(getClass().getSimpleName());
        sb.append('@');
        sb.append(System.identityHashCode(this));
        sb.append(" type: ");
        sb.append(getRecordType());
        sb.append(", class: ");
        sb.append(getRecordClass());
        if (this._unique) {
            str = "-unique,";
        } else {
            str = Constants.ACCEPT_TIME_SEPARATOR_SP;
        }
        sb.append(str);
        sb.append(" name: ");
        sb.append(this._name);
        toString(sb);
        sb.append(']');
        return sb.toString();
    }

    public boolean isSameRecordClass(DNSEntry dNSEntry) {
        if (dNSEntry != null && dNSEntry.getRecordClass() == getRecordClass()) {
            return true;
        }
        return false;
    }

    public boolean isSameType(DNSEntry dNSEntry) {
        if (dNSEntry != null && dNSEntry.getRecordType() == getRecordType()) {
            return true;
        }
        return false;
    }

    public boolean matchRecordType(DNSRecordType dNSRecordType) {
        return getRecordType().equals(dNSRecordType);
    }

    public boolean sameSubtype(DNSEntry dNSEntry) {
        return getSubtype().equals(dNSEntry.getSubtype());
    }

    public boolean matchRecordClass(DNSRecordClass dNSRecordClass) {
        DNSRecordClass dNSRecordClass2 = DNSRecordClass.CLASS_ANY;
        if (dNSRecordClass2 != dNSRecordClass && dNSRecordClass2 != getRecordClass() && !getRecordClass().equals(dNSRecordClass)) {
            return false;
        }
        return true;
    }

    public int compareTo(DNSEntry dNSEntry) throws IOException {
        byte[] byteArray = toByteArray();
        byte[] byteArray2 = dNSEntry.toByteArray();
        int iMin = Math.min(byteArray.length, byteArray2.length);
        for (int i = 0; i < iMin; i++) {
            byte b = byteArray[i];
            byte b2 = byteArray2[i];
            if (b > b2) {
                return 1;
            }
            if (b < b2) {
                return -1;
            }
        }
        return byteArray.length - byteArray2.length;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof DNSEntry)) {
            return false;
        }
        DNSEntry dNSEntry = (DNSEntry) obj;
        if (!getKey().equals(dNSEntry.getKey()) || !getRecordType().equals(dNSEntry.getRecordType()) || getRecordClass() != dNSEntry.getRecordClass()) {
            return false;
        }
        return true;
    }

    public boolean isSameEntry(DNSEntry dNSEntry) {
        if (getKey().equals(dNSEntry.getKey()) && matchRecordType(dNSEntry.getRecordType()) && matchRecordClass(dNSEntry.getRecordClass())) {
            return true;
        }
        return false;
    }

    public void toByteArray(DataOutputStream dataOutputStream) throws IOException {
        dataOutputStream.write(getName().getBytes("utf-8"));
        dataOutputStream.writeShort(getRecordType().indexValue());
        dataOutputStream.writeShort(getRecordClass().indexValue());
    }

    public DNSEntry(String str, DNSRecordType dNSRecordType, DNSRecordClass dNSRecordClass, boolean z) {
        String strRelease;
        String strRelease2;
        this._name = str;
        this._recordType = dNSRecordType;
        this._dnsClass = dNSRecordClass;
        this._unique = z;
        Map<ServiceInfo.Fields, String> mapDecodeQualifiedNameMapForType = ServiceTypeDecoder.decodeQualifiedNameMapForType(getName());
        this._qualifiedNameMap = mapDecodeQualifiedNameMapForType;
        String str2 = mapDecodeQualifiedNameMapForType.get(ServiceInfo.Fields.Domain);
        String str3 = mapDecodeQualifiedNameMapForType.get(ServiceInfo.Fields.Protocol);
        String str4 = mapDecodeQualifiedNameMapForType.get(ServiceInfo.Fields.Application);
        String lowerCase = mapDecodeQualifiedNameMapForType.get(ServiceInfo.Fields.Instance).toLowerCase(Locale.getDefault());
        StringBuilder sb = StringBuilderCache.get();
        String strRelease3 = "";
        if (str4.length() <= 0) {
            strRelease = "";
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("_");
            sb2.append(str4);
            sb2.append(".");
            strRelease = StringBuilderCache.release(sb2);
        }
        sb.append(strRelease);
        if (str3.length() <= 0) {
            strRelease2 = "";
        } else {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("_");
            sb3.append(str3);
            sb3.append(".");
            strRelease2 = StringBuilderCache.release(sb3);
        }
        sb.append(strRelease2);
        sb.append(str2);
        sb.append(".");
        String strRelease4 = StringBuilderCache.release(sb);
        this._type = strRelease4;
        StringBuilder sb4 = StringBuilderCache.get();
        if (lowerCase.length() > 0) {
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append(lowerCase);
            sb5.append(".");
            strRelease3 = StringBuilderCache.release(sb5);
        }
        sb4.append(strRelease3);
        sb4.append(strRelease4);
        this._key = StringBuilderCache.release(sb4).toLowerCase(Locale.getDefault());
    }
}
