package com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.net;

import X.C794402wl;
import X.C796702x8;
import X.C804402yN;
import X.C885303Rg;
import X.C886903Rw;
import X.C887103Ry;
import X.C894903Uy;
import X.InterfaceC1291470jbS;
import X.InterfaceC887203Rz;
import com.bytedance.frameworks.baselib.netx.partner.NetworkChain;
import com.bytedance.frameworks.baselib.netx.partner.mutable.MutableRequest;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.net.FreeRideApiConfig;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.net.FreeRideConfig;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.pack.timing.PacKTiming;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class SequenceUploadHandler implements InterfaceC1291470jbS {
    public static final SequenceUploadHandler LIZ = new SequenceUploadHandler();
    public static final ConcurrentHashMap<String, Integer> LIZIZ = new ConcurrentHashMap<>();
    public static final HashMap<String, InterfaceC887203Rz> LIZJ = new HashMap<>();
    public static final C885303Rg LIZLLL = new PacKTiming() { // from class: X.03Rg
        public final int LIZIZ = 3;
        public final boolean LIZJ = true;

        @Override // com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.pack.timing.PacKTiming
        public final int LIZ() {
            return this.LIZIZ;
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.pack.timing.PacKTiming
        public final boolean LIZIZ() {
            return this.LIZJ;
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.pack.timing.PacKTiming
        public final void LIZLLL(String str) {
            if (str != null && ((HashSet) this.LIZ.getValue()).contains(str)) {
                C03RW.LIZ(str);
            }
        }
    };

    @Override // X.InterfaceC1292220jcf
    public final String LJIIIIZZ() {
        return C894903Uy.LIZ(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.03Rg] */
    static {
        Map<String, FreeRideConfig> freeRideConfigs;
        FreeRideApiConfig freeRideApiConfig;
        String paramsKey;
        Iterator it = ((ArrayList) C794402wl.LIZIZ).iterator();
        while (it.hasNext()) {
            FreeRideConfig freeRideConfig = (FreeRideConfig) it.next();
            String url = freeRideConfig.getUrl();
            if (url != null && (freeRideApiConfig = (FreeRideApiConfig) ((LinkedHashMap) C796702x8.LIZIZ).get(url)) != null && (paramsKey = freeRideApiConfig.getParamsKey()) != null) {
                HashMap<String, InterfaceC887203Rz> map = LIZJ;
                InterfaceC887203Rz interfaceC887203Rz = map.get(url);
                InterfaceC887203Rz interfaceC887203Rz2 = interfaceC887203Rz;
                if (interfaceC887203Rz == null) {
                    C886903Rw c886903Rw = new C886903Rw();
                    c886903Rw.LIZIZ.put(paramsKey, new ArrayList());
                    c886903Rw.LIZJ.put(paramsKey, freeRideApiConfig);
                    map.put(url, c886903Rw);
                    interfaceC887203Rz2 = c886903Rw;
                }
                List<FreeRideConfig> list = interfaceC887203Rz2.LIZIZ().get(paramsKey);
                if (list != null) {
                    list.add(freeRideConfig);
                }
            }
        }
        LIZ.getClass();
        for (Map.Entry entry : ((LinkedHashMap) C804402yN.LIZ).entrySet()) {
            HashMap<String, InterfaceC887203Rz> map2 = LIZJ;
            Object obj = map2.get(entry.getKey());
            if (obj == null) {
                obj = new BaseFreeRideApiSelector() { // from class: X.03Rx
                    public final Map<String, List<FreeRideConfig>> LIZIZ = new LinkedHashMap();
                    public final Map<String, FreeRideApiConfig> LIZJ = new LinkedHashMap();

                    @Override // X.InterfaceC887203Rz
                    public final Map<String, FreeRideApiConfig> LIZ() {
                        return this.LIZJ;
                    }

                    @Override // X.InterfaceC887203Rz
                    public final Map<String, List<FreeRideConfig>> LIZIZ() {
                        return this.LIZIZ;
                    }
                };
                map2.put(entry.getKey(), obj);
            }
            for (Map.Entry entry2 : ((Map) entry.getValue()).entrySet()) {
                for (FreeRideCombineConfig freeRideCombineConfig : (Iterable) entry2.getValue()) {
                    FreeRideApiConfig freeRideApiConfig2 = freeRideCombineConfig.getFreeRideApiConfig();
                    if (freeRideApiConfig2 != null && (freeRideConfigs = freeRideCombineConfig.getFreeRideConfigs()) != null) {
                        InterfaceC887203Rz interfaceC887203Rz3 = (InterfaceC887203Rz) obj;
                        interfaceC887203Rz3.LIZ().put(entry2.getKey(), freeRideApiConfig2);
                        Map<String, List<FreeRideConfig>> mapLIZIZ = interfaceC887203Rz3.LIZIZ();
                        Object key = entry2.getKey();
                        Object arrayList = mapLIZIZ.get(key);
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                            mapLIZIZ.put(key, arrayList);
                        }
                        ((List) arrayList).addAll(freeRideConfigs.values());
                    }
                }
            }
        }
    }

    @Override // X.InterfaceC1291470jbS
    public final void LJI(MutableRequest request, NetworkChain chain) {
        int iIntValue;
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(chain, "chain");
        String strLIZ = request.LIZIZ.LJFF.LIZ();
        HashMap<String, InterfaceC887203Rz> map = LIZJ;
        if (!map.containsKey(strLIZ)) {
            return;
        }
        ConcurrentHashMap<String, Integer> concurrentHashMap = LIZIZ;
        Integer num = concurrentHashMap.get(strLIZ);
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        int i = iIntValue + 1;
        concurrentHashMap.put(strLIZ, Integer.valueOf(i));
        InterfaceC887203Rz interfaceC887203Rz = map.get(strLIZ);
        if (interfaceC887203Rz != null) {
            interfaceC887203Rz.LIZJ(new C887103Ry(i, strLIZ, request, LIZLLL));
        }
    }
}
