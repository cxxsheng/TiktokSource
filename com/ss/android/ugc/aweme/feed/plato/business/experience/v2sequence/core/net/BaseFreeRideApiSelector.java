package com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.net;

import X.C8185031o;
import X.InterfaceC887203Rz;
import com.bytedance.frameworks.baselib.netx.partner.mutable.MutableRequest;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;

/* loaded from: classes12.dex */
public abstract class BaseFreeRideApiSelector implements InterfaceC887203Rz {
    public static final Lazy<Set<FeatureFreeRideListener>> LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(487));

    /* JADX WARN: Removed duplicated region for block: B:217:0x01f9 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:232:0x0041 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:251:0x0122 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:263:0x00f9 A[SYNTHETIC] */
    @Override // X.InterfaceC887203Rz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(X.C887103Ry r30) throws org.json.JSONException, java.io.IOException {
        /*
            Method dump skipped, instructions count: 1114
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.net.BaseFreeRideApiSelector.LIZJ(X.03Ry):void");
    }

    public static boolean LIZLLL(int i, MutableRequest mutableRequest, FilterConfig filterConfig) {
        Set<Integer> indexFilter = filterConfig.getIndexFilter();
        if (indexFilter != null && !indexFilter.isEmpty() && !indexFilter.contains(Integer.valueOf(i))) {
            return true;
        }
        Map<String, Set<String>> headerFilter = filterConfig.getHeaderFilter();
        if (headerFilter != null) {
            for (Map.Entry<String, Set<String>> entry : headerFilter.entrySet()) {
                String strLIZJ = mutableRequest.LIZJ.LIZJ(entry.getKey());
                if (strLIZJ == null) {
                    strLIZJ = "";
                }
                if (!entry.getValue().contains(strLIZJ)) {
                    return true;
                }
            }
        }
        Map<String, Set<String>> queryFilter = filterConfig.getQueryFilter();
        if (queryFilter != null) {
            for (Map.Entry<String, Set<String>> entry2 : queryFilter.entrySet()) {
                String strLIZJ2 = mutableRequest.LIZIZ.LJI.LIZJ(entry2.getKey());
                if (strLIZJ2 == null) {
                    strLIZJ2 = "";
                }
                if (!entry2.getValue().contains(strLIZJ2)) {
                    return true;
                }
            }
        }
        Set<String> customFilter = filterConfig.getCustomFilter();
        if (customFilter != null) {
            Iterator<T> it = customFilter.iterator();
            while (it.hasNext()) {
                CustomFreeRideFilter customFreeRideFilter = (CustomFreeRideFilter) ((Map) CustomFreeRideFilterCenter.LIZ.getValue()).get(it.next());
                if (customFreeRideFilter != null && !customFreeRideFilter.LIZ(new C8185031o(mutableRequest))) {
                    return true;
                }
            }
        }
        return false;
    }
}
