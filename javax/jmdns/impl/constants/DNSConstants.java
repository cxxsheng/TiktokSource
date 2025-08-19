package javax.jmdns.impl.constants;

import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;

/* loaded from: classes43.dex */
public final class DNSConstants {
    public static final int ANNOUNCED_RENEWAL_TTL_INTERVAL;
    public static final int DNS_TTL;
    public static final String MDNS_GROUP = System.getProperty("net.mdns.ipv4", "224.0.0.251");
    public static final String MDNS_GROUP_IPV6 = System.getProperty("net.mdns.ipv6", "FF02::FB");
    public static final int MDNS_PORT = Integer.getInteger("net.mdns.port", 5353).intValue();

    static {
        int iIntValue = Integer.getInteger("net.dns.ttl", 3600).intValue();
        DNS_TTL = iIntValue;
        ANNOUNCED_RENEWAL_TTL_INTERVAL = iIntValue * LivePhotoEditExperiments.DEFAULT;
    }
}
