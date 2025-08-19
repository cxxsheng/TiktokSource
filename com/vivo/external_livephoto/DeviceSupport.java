package com.vivo.external_livephoto;

import X.C0H5K;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes41.dex */
public class DeviceSupport {
    public static final String PRODUCT;
    public static final int SUPPORT;
    public static final Set<String> SUPPORT_SET;

    public static boolean deviceSupportLivePhoto() {
        System.currentTimeMillis();
        int i = SUPPORT;
        if (i == 1) {
            return true;
        }
        if (i == 2) {
            return false;
        }
        return SUPPORT_SET.contains(PRODUCT);
    }

    static {
        HashSet hashSet = new HashSet();
        SUPPORT_SET = hashSet;
        SUPPORT = C0H5K.LIZIZ("ro.vivo.camera.livephoto.support", 0);
        PRODUCT = C0H5K.LIZ("ro.product.model.bbk", "").toUpperCase();
        hashSet.add("PD2203");
        hashSet.add("PD2190");
        hashSet.add("PD2207");
        hashSet.add("PD2244");
        hashSet.add("PD2239");
        hashSet.add("PD2245");
        hashSet.add("PD2282");
        hashSet.add("PD2283");
        hashSet.add("PD2285");
        hashSet.add("PD2284");
        hashSet.add("PD2323");
        hashSet.add("PD2334");
        hashSet.add("PD2344");
        hashSet.add("PD2241");
        hashSet.add("PD2242");
        hashSet.add("PD2227");
        hashSet.add("PD2309");
        hashSet.add("PD2324");
        hashSet.add("PD2324HA");
        hashSet.add("PD2359");
        hashSet.add("PD2366");
        hashSet.add("PD2303");
        hashSet.add("PD2337");
        hashSet.add("PD2307");
        hashSet.add("PD2329");
        hashSet.add("PD2362");
        hashSet.add("PD2364");
        hashSet.add("PD2406");
        hashSet.add("PD2405");
        hashSet.add("PD2415");
        hashSet.add("PD2419");
        hashSet.add("PD2266");
        hashSet.add("PD2338");
        hashSet.add("PD2339");
        hashSet.add("PD2339FA");
        hashSet.add("PD2403");
    }
}
