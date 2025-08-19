package com.ss.android.ugc.aweme.payment.service;

import X.C648902Yi;
import X.C649402Yn;
import com.ss.android.ugc.aweme.payment.api.IADChargeReqIdMapService;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class ADChargeReqIdMapService implements IADChargeReqIdMapService {
    public static volatile ADChargeReqIdMapService LIZ;

    public static ADChargeReqIdMapService LIZJ() {
        if (LIZ == null) {
            synchronized (ADChargeReqIdMapService.class) {
                if (LIZ == null) {
                    LIZ = new ADChargeReqIdMapService();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IADChargeReqIdMapService
    public final String LIZIZ(int i, String seriesId) {
        Object next;
        String str;
        Intrinsics.checkNotNullParameter(seriesId, "seriesId");
        if (seriesId.length() != 0 && i > 0) {
            C648902Yi.LIZ();
            List<C649402Yn> list = C648902Yi.LIZIZ.get(seriesId);
            if (list != null) {
                Iterator<T> it = list.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (((C649402Yn) next).LIZIZ.contains(Integer.valueOf(i))) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                C649402Yn c649402Yn = (C649402Yn) next;
                if (c649402Yn != null && (str = c649402Yn.LIZ) != null) {
                    return str;
                }
            }
        }
        return "";
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IADChargeReqIdMapService
    public final void LIZ(String seriesId, String reqId, Set<Integer> unlockedEpisodes) {
        Intrinsics.checkNotNullParameter(seriesId, "seriesId");
        Intrinsics.checkNotNullParameter(reqId, "reqId");
        Intrinsics.checkNotNullParameter(unlockedEpisodes, "unlockedEpisodes");
        if (seriesId.length() != 0 && reqId.length() != 0 && !unlockedEpisodes.isEmpty()) {
            C648902Yi.LIZ();
            ConcurrentHashMap<String, List<C649402Yn>> concurrentHashMap = C648902Yi.LIZIZ;
            if (concurrentHashMap.containsKey(seriesId)) {
                List<C649402Yn> list = concurrentHashMap.get(seriesId);
                if (list != null) {
                    list.add(new C649402Yn(reqId, unlockedEpisodes));
                    return;
                }
                return;
            }
            concurrentHashMap.put(seriesId, CollectionsKt__CollectionsKt.mutableListOf(new C649402Yn(reqId, unlockedEpisodes)));
        }
    }
}
