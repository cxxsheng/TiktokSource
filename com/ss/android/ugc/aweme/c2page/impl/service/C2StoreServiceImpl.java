package com.ss.android.ugc.aweme.c2page.impl.service;

import X.C534810KrU;
import X.InterfaceC2221041Bpb;
import com.ss.android.ugc.aweme.c2page.api.IC2StoreService;
import com.ss.android.ugc.aweme.c2page.common.c2_image.ab.C2ImageDiskCacheOpt;
import com.ss.android.ugc.aweme.c2page.impl.store.HomepageSquareCleanStore;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;

/* loaded from: classes5.dex */
public final class C2StoreServiceImpl implements IC2StoreService {
    public static volatile C2StoreServiceImpl LIZ;

    public static C2StoreServiceImpl LIZIZ() {
        if (LIZ == null) {
            synchronized (C2StoreServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new C2StoreServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.c2page.api.IC2StoreService
    public final List<InterfaceC2221041Bpb> LIZ() {
        C2ImageDiskCacheOpt c2ImageDiskCacheOpt = C2ImageDiskCacheOpt.LIZ;
        if (C2ImageDiskCacheOpt.LIZLLL) {
            c2ImageDiskCacheOpt.getClass();
            Integer numLIZLLL = ((C534810KrU) C2ImageDiskCacheOpt.LIZJ.getValue()).LIZLLL();
            if (numLIZLLL != null && numLIZLLL.intValue() == 1) {
                return CollectionsKt__CollectionsJVMKt.listOf(new HomepageSquareCleanStore());
            }
            return null;
        }
        c2ImageDiskCacheOpt.getClass();
        return null;
    }
}
