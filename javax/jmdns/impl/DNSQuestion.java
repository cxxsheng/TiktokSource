package javax.jmdns.impl;

import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import java.net.InetAddress;
import java.util.Iterator;
import java.util.Locale;
import java.util.Set;
import javax.jmdns.ServiceInfo;
import javax.jmdns.impl.DNSRecord;
import javax.jmdns.impl.JmDNSImpl;
import javax.jmdns.impl.constants.DNSConstants;
import javax.jmdns.impl.constants.DNSRecordClass;
import javax.jmdns.impl.constants.DNSRecordType;
import javax.jmdns.logger.JmdnsLogger;

/* loaded from: classes43.dex */
public class DNSQuestion extends DNSEntry {
    public static final String TAG = "DNSQuestion";

    public void addAnswers(JmDNSImpl jmDNSImpl, Set<DNSRecord> set) {
    }

    public boolean iAmTheOnlyOne(JmDNSImpl jmDNSImpl) {
        return false;
    }

    @Override // javax.jmdns.impl.DNSEntry
    public boolean isExpired(long j) {
        return false;
    }

    @Override // javax.jmdns.impl.DNSEntry
    public boolean isStale(long j) {
        return false;
    }

    @Override // javax.jmdns.impl.DNSEntry
    public void toString(StringBuilder sb) {
    }

    /* renamed from: javax.jmdns.impl.DNSQuestion$1, reason: invalid class name */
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
            try {
                $SwitchMap$javax$jmdns$impl$constants$DNSRecordType[DNSRecordType.TYPE_ANY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$javax$jmdns$impl$constants$DNSRecordType[DNSRecordType.TYPE_HINFO.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$javax$jmdns$impl$constants$DNSRecordType[DNSRecordType.TYPE_PTR.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$javax$jmdns$impl$constants$DNSRecordType[DNSRecordType.TYPE_SRV.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$javax$jmdns$impl$constants$DNSRecordType[DNSRecordType.TYPE_TXT.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    public boolean answeredBy(DNSEntry dNSEntry) {
        if (isSameRecordClass(dNSEntry) && isSameType(dNSEntry) && getName().equals(dNSEntry.getName())) {
            return true;
        }
        return false;
    }

    public static class AllRecords extends DNSQuestion {
        @Override // javax.jmdns.impl.DNSEntry
        public boolean isSameType(DNSEntry dNSEntry) {
            return dNSEntry != null;
        }

        @Override // javax.jmdns.impl.DNSQuestion
        public boolean iAmTheOnlyOne(JmDNSImpl jmDNSImpl) {
            String lowerCase = getName().toLowerCase(Locale.getDefault());
            if (!jmDNSImpl.getLocalHost().getName().equals(lowerCase) && !jmDNSImpl.getServices().containsKey(lowerCase)) {
                return false;
            }
            return true;
        }

        @Override // javax.jmdns.impl.DNSQuestion
        public void addAnswers(JmDNSImpl jmDNSImpl, Set<DNSRecord> set) {
            String lowerCase = getName().toLowerCase(Locale.getDefault());
            if (jmDNSImpl.getLocalHost().getName().equalsIgnoreCase(lowerCase)) {
                set.addAll(jmDNSImpl.getLocalHost().answers(getRecordClass(), isUnique(), DNSConstants.DNS_TTL));
            } else {
                if (jmDNSImpl.getServiceTypes().containsKey(lowerCase)) {
                    new Pointer(getName(), DNSRecordType.TYPE_PTR, getRecordClass(), isUnique()).addAnswers(jmDNSImpl, set);
                    return;
                }
                Iterator<ServiceInfo> it = jmDNSImpl.getServices().values().iterator();
                while (it.hasNext()) {
                    addAnswersForServiceInfo(jmDNSImpl, set, (ServiceInfoImpl) it.next());
                }
            }
        }

        public AllRecords(String str, DNSRecordType dNSRecordType, DNSRecordClass dNSRecordClass, boolean z) {
            super(str, dNSRecordType, dNSRecordClass, z);
        }
    }

    public static class DNS4Address extends DNSQuestion {
        @Override // javax.jmdns.impl.DNSQuestion
        public boolean iAmTheOnlyOne(JmDNSImpl jmDNSImpl) {
            String lowerCase = getName().toLowerCase(Locale.getDefault());
            if (!jmDNSImpl.getLocalHost().getName().equals(lowerCase) && !jmDNSImpl.getServices().containsKey(lowerCase)) {
                return false;
            }
            return true;
        }

        @Override // javax.jmdns.impl.DNSQuestion
        public void addAnswers(JmDNSImpl jmDNSImpl, Set<DNSRecord> set) {
            DNSRecord.Address dNSAddressRecord = jmDNSImpl.getLocalHost().getDNSAddressRecord(getRecordType(), true, DNSConstants.DNS_TTL);
            if (dNSAddressRecord != null) {
                set.add(dNSAddressRecord);
            }
        }

        public DNS4Address(String str, DNSRecordType dNSRecordType, DNSRecordClass dNSRecordClass, boolean z) {
            super(str, dNSRecordType, dNSRecordClass, z);
        }
    }

    public static class DNS6Address extends DNSQuestion {
        @Override // javax.jmdns.impl.DNSQuestion
        public boolean iAmTheOnlyOne(JmDNSImpl jmDNSImpl) {
            String lowerCase = getName().toLowerCase(Locale.getDefault());
            if (!jmDNSImpl.getLocalHost().getName().equals(lowerCase) && !jmDNSImpl.getServices().containsKey(lowerCase)) {
                return false;
            }
            return true;
        }

        @Override // javax.jmdns.impl.DNSQuestion
        public void addAnswers(JmDNSImpl jmDNSImpl, Set<DNSRecord> set) {
            DNSRecord.Address dNSAddressRecord = jmDNSImpl.getLocalHost().getDNSAddressRecord(getRecordType(), true, DNSConstants.DNS_TTL);
            if (dNSAddressRecord != null) {
                set.add(dNSAddressRecord);
            }
        }

        public DNS6Address(String str, DNSRecordType dNSRecordType, DNSRecordClass dNSRecordClass, boolean z) {
            super(str, dNSRecordType, dNSRecordClass, z);
        }
    }

    public static class Service extends DNSQuestion {
        @Override // javax.jmdns.impl.DNSQuestion
        public boolean iAmTheOnlyOne(JmDNSImpl jmDNSImpl) {
            String lowerCase = getName().toLowerCase(Locale.getDefault());
            if (!jmDNSImpl.getLocalHost().getName().equals(lowerCase) && !jmDNSImpl.getServices().containsKey(lowerCase)) {
                return false;
            }
            return true;
        }

        @Override // javax.jmdns.impl.DNSQuestion
        public void addAnswers(JmDNSImpl jmDNSImpl, Set<DNSRecord> set) {
            String lowerCase = getName().toLowerCase(Locale.getDefault());
            if (jmDNSImpl.getLocalHost().getName().equalsIgnoreCase(lowerCase)) {
                set.addAll(jmDNSImpl.getLocalHost().answers(getRecordClass(), isUnique(), DNSConstants.DNS_TTL));
            } else if (jmDNSImpl.getServiceTypes().containsKey(lowerCase)) {
                new Pointer(getName(), DNSRecordType.TYPE_PTR, getRecordClass(), isUnique()).addAnswers(jmDNSImpl, set);
            } else {
                addAnswersForServiceInfo(jmDNSImpl, set, (ServiceInfoImpl) jmDNSImpl.getServices().get(lowerCase));
            }
        }

        public Service(String str, DNSRecordType dNSRecordType, DNSRecordClass dNSRecordClass, boolean z) {
            super(str, dNSRecordType, dNSRecordClass, z);
        }
    }

    public static class Text extends DNSQuestion {
        @Override // javax.jmdns.impl.DNSQuestion
        public boolean iAmTheOnlyOne(JmDNSImpl jmDNSImpl) {
            String lowerCase = getName().toLowerCase(Locale.getDefault());
            if (!jmDNSImpl.getLocalHost().getName().equals(lowerCase) && !jmDNSImpl.getServices().containsKey(lowerCase)) {
                return false;
            }
            return true;
        }

        @Override // javax.jmdns.impl.DNSQuestion
        public void addAnswers(JmDNSImpl jmDNSImpl, Set<DNSRecord> set) {
            addAnswersForServiceInfo(jmDNSImpl, set, (ServiceInfoImpl) jmDNSImpl.getServices().get(getName().toLowerCase(Locale.getDefault())));
        }

        public Text(String str, DNSRecordType dNSRecordType, DNSRecordClass dNSRecordClass, boolean z) {
            super(str, dNSRecordType, dNSRecordClass, z);
        }
    }

    public static class Pointer extends DNSQuestion {
        public static String javax_jmdns_impl_DNSQuestion$Pointer_2010758883_java_net_InetAddress_getHostAddress(InetAddress inetAddress) {
            if (HeliosOptimize.shouldSkip(102400, inetAddress)) {
                return inetAddress.getHostAddress();
            }
            Object[] objArr = new Object[0];
            if (HeliosOptimize.shouldSkip(102400, inetAddress, objArr)) {
                return inetAddress.getHostAddress();
            }
            HeliosApiHook heliosApiHook = new HeliosApiHook();
            ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/lang/String;");
            extraInfo.setHashTokenValue(2010758883);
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

        @Override // javax.jmdns.impl.DNSQuestion
        public void addAnswers(JmDNSImpl jmDNSImpl, Set<DNSRecord> set) {
            String str;
            String strJavax_jmdns_impl_DNSQuestion$Pointer_2010758883_java_net_InetAddress_getHostAddress;
            Iterator<ServiceInfo> it = jmDNSImpl.getServices().values().iterator();
            while (it.hasNext()) {
                addAnswersForServiceInfo(jmDNSImpl, set, (ServiceInfoImpl) it.next());
            }
            if (isServicesDiscoveryMetaQuery()) {
                Iterator<JmDNSImpl.ServiceTypeEntry> it2 = jmDNSImpl.getServiceTypes().values().iterator();
                while (it2.hasNext()) {
                    set.add(new DNSRecord.Pointer("_services._dns-sd._udp.local.", DNSRecordClass.CLASS_IN, false, DNSConstants.DNS_TTL, it2.next().getType()));
                }
                return;
            }
            if (isReverseLookup() && (str = getQualifiedNameMap().get(ServiceInfo.Fields.Instance)) != null && str.length() > 0) {
                InetAddress inetAddress = jmDNSImpl.getLocalHost().getInetAddress();
                if (inetAddress != null) {
                    strJavax_jmdns_impl_DNSQuestion$Pointer_2010758883_java_net_InetAddress_getHostAddress = javax_jmdns_impl_DNSQuestion$Pointer_2010758883_java_net_InetAddress_getHostAddress(inetAddress);
                } else {
                    strJavax_jmdns_impl_DNSQuestion$Pointer_2010758883_java_net_InetAddress_getHostAddress = "";
                }
                if (str.equalsIgnoreCase(strJavax_jmdns_impl_DNSQuestion$Pointer_2010758883_java_net_InetAddress_getHostAddress)) {
                    if (isV4ReverseLookup()) {
                        set.add(jmDNSImpl.getLocalHost().getDNSReverseAddressRecord(DNSRecordType.TYPE_A, false, DNSConstants.DNS_TTL));
                    }
                    if (isV6ReverseLookup()) {
                        set.add(jmDNSImpl.getLocalHost().getDNSReverseAddressRecord(DNSRecordType.TYPE_AAAA, false, DNSConstants.DNS_TTL));
                    }
                }
            }
        }

        public Pointer(String str, DNSRecordType dNSRecordType, DNSRecordClass dNSRecordClass, boolean z) {
            super(str, dNSRecordType, dNSRecordClass, z);
        }
    }

    public void addAnswersForServiceInfo(JmDNSImpl jmDNSImpl, Set<DNSRecord> set, ServiceInfoImpl serviceInfoImpl) {
        if (serviceInfoImpl != null && serviceInfoImpl.isAnnounced()) {
            if (getName().equalsIgnoreCase(serviceInfoImpl.getQualifiedName()) || getName().equalsIgnoreCase(serviceInfoImpl.getType()) || getName().equalsIgnoreCase(serviceInfoImpl.getTypeWithSubtype())) {
                HostInfo localHost = jmDNSImpl.getLocalHost();
                DNSRecordClass recordClass = getRecordClass();
                int i = DNSConstants.DNS_TTL;
                set.addAll(localHost.answers(recordClass, true, i));
                set.addAll(serviceInfoImpl.answers(getRecordClass(), true, i, jmDNSImpl.getLocalHost()));
            }
            String str = TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(jmDNSImpl.getName());
            sb.append(" DNSQuestion(");
            sb.append(getName());
            sb.append(").addAnswersForServiceInfo(): info: ");
            sb.append(serviceInfoImpl);
            sb.append("\n");
            sb.append(set);
            JmdnsLogger.debug(str, StringBuilderCache.release(sb));
        }
    }

    public static class HostInformation extends DNSQuestion {
        public HostInformation(String str, DNSRecordType dNSRecordType, DNSRecordClass dNSRecordClass, boolean z) {
            super(str, dNSRecordType, dNSRecordClass, z);
        }
    }

    public DNSQuestion(String str, DNSRecordType dNSRecordType, DNSRecordClass dNSRecordClass, boolean z) {
        super(str, dNSRecordType, dNSRecordClass, z);
    }

    public static DNSQuestion newQuestion(String str, DNSRecordType dNSRecordType, DNSRecordClass dNSRecordClass, boolean z) {
        switch (AnonymousClass1.$SwitchMap$javax$jmdns$impl$constants$DNSRecordType[dNSRecordType.ordinal()]) {
            case 1:
                return new DNS4Address(str, dNSRecordType, dNSRecordClass, z);
            case 2:
                return new DNS6Address(str, dNSRecordType, dNSRecordClass, z);
            case 3:
                return new DNS6Address(str, dNSRecordType, dNSRecordClass, z);
            case 4:
                return new AllRecords(str, dNSRecordType, dNSRecordClass, z);
            case 5:
                return new HostInformation(str, dNSRecordType, dNSRecordClass, z);
            case 6:
                return new Pointer(str, dNSRecordType, dNSRecordClass, z);
            case 7:
                return new Service(str, dNSRecordType, dNSRecordClass, z);
            case 8:
                return new Text(str, dNSRecordType, dNSRecordClass, z);
            default:
                return new DNSQuestion(str, dNSRecordType, dNSRecordClass, z);
        }
    }
}
