package com.ss.android.ugc.aweme.im.business.group.groupchains.data;

import X.C1731270v2o;
import X.InterfaceC1724130urI;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class GroupChainsMemoryCache implements InterfaceC1724130urI {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(427));

    @Override // X.InterfaceC1724130urI
    public final void clearAll() {
        ((ConcurrentHashMap) this.LIZ.getValue()).clear();
    }

    public final ConcurrentHashMap<String, C1731270v2o> LIZ(String str) {
        Object objPutIfAbsent;
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.LIZ.getValue();
        Object concurrentHashMap2 = concurrentHashMap.get(str);
        if (concurrentHashMap2 == null && (objPutIfAbsent = concurrentHashMap.putIfAbsent(str, (concurrentHashMap2 = new ConcurrentHashMap()))) != null) {
            concurrentHashMap2 = objPutIfAbsent;
        }
        return (ConcurrentHashMap) concurrentHashMap2;
    }

    @Override // X.InterfaceC1724130urI
    public final void LL(String convId) {
        Intrinsics.checkNotNullParameter(convId, "convId");
        IMModuleTag iMModuleTag = IMModuleTag.GROUP_CHAINS;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("memory clear success convId:");
        sb.append(convId);
        sb.append(" size: ");
        sb.append(LIZ(convId).size());
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        LIZ(convId).clear();
    }

    @Override // X.InterfaceC1724130urI
    public final C1731270v2o LIZIZ(String convId, String chainsId) {
        Intrinsics.checkNotNullParameter(convId, "convId");
        Intrinsics.checkNotNullParameter(chainsId, "chainsId");
        return LIZ(convId).get(chainsId);
    }

    @Override // X.InterfaceC1724130urI
    public final void LIZJ(String convId, C1731270v2o groupChains) {
        Intrinsics.checkNotNullParameter(convId, "convId");
        Intrinsics.checkNotNullParameter(groupChains, "groupChains");
        String strLIZIZ = groupChains.LIZIZ();
        if (strLIZIZ != null) {
            LIZ(convId).put(strLIZIZ, groupChains);
        }
    }
}
