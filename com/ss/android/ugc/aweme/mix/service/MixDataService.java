package com.ss.android.ugc.aweme.mix.service;

import X.C554320Lhr;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import com.ss.android.ugc.aweme.mix.api.CompilationFlow;
import com.ss.android.ugc.aweme.mix.datasource.MixLandscapeDataSource;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class MixDataService implements IMixDataService {
    public static volatile MixDataService LIZ;

    public static MixDataService LIZLLL() {
        if (LIZ == null) {
            synchronized (MixDataService.class) {
                if (LIZ == null) {
                    LIZ = new MixDataService();
                }
            }
        }
        return LIZ;
    }

    public static IMixDataService LIZJ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IMixDataService.class, false);
        if (serviceFromMap != null) {
            return (IMixDataService) serviceFromMap;
        }
        return LIZLLL();
    }

    @Override // com.ss.android.ugc.aweme.mix.service.IMixDataService
    public final MixLandscapeDataSource LIZ(String mixId, MixStruct mixStruct, long j, List list, Function1 function1) {
        Intrinsics.checkNotNullParameter(mixId, "mixId");
        return new MixLandscapeDataSource(mixId, mixStruct, j, list, function1);
    }

    @Override // com.ss.android.ugc.aweme.mix.service.IMixDataService
    public final CompilationFlow LIZIZ(String mixId, MixStruct mixStruct, long j, List<? extends Aweme> list, C554320Lhr c554320Lhr) {
        C554320Lhr c554320Lhr2 = c554320Lhr;
        Intrinsics.checkNotNullParameter(mixId, "mixId");
        if (c554320Lhr2 == null) {
            c554320Lhr2 = new C554320Lhr(false, false, false, false, 31);
        }
        return new CompilationFlow(mixId, mixStruct, j, list, null, c554320Lhr2);
    }
}
