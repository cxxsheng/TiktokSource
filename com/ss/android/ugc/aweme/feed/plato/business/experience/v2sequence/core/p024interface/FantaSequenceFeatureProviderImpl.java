package com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.p024interface;

import X.C03RW;
import X.C8152030h;
import X.C885903Rm;
import X.C886203Rp;
import X.InterfaceC8321036u;
import X.InterfaceC885603Rj;
import com.ss.android.ugc.MonsterSingleTon;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class FantaSequenceFeatureProviderImpl implements FantaSequenceFeatureProvider {
    public static volatile FantaSequenceFeatureProviderImpl LIZIZ;
    public final C8152030h LIZ = new InterfaceC885603Rj() { // from class: X.030h
        @Override // X.InterfaceC885603Rj
        public final List<String> getScenes() {
            C886203Rp c886203Rp = C886203Rp.LIZ;
            return CollectionsKt__CollectionsJVMKt.listOf("global");
        }
    };

    public static FantaSequenceFeatureProviderImpl LJ() {
        if (LIZIZ == null) {
            synchronized (FantaSequenceFeatureProviderImpl.class) {
                if (LIZIZ == null) {
                    LIZIZ = new FantaSequenceFeatureProviderImpl();
                }
            }
        }
        return LIZIZ;
    }

    public static FantaSequenceFeatureProvider LIZLLL() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(FantaSequenceFeatureProvider.class, false);
        if (serviceFromMap != null) {
            return (FantaSequenceFeatureProvider) serviceFromMap;
        }
        return LJ();
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.p024interface.FantaSequenceFeatureProvider
    public final C885903Rm LIZ(String featureKey) {
        Intrinsics.checkNotNullParameter(featureKey, "featureKey");
        return C886203Rp.LIZ.LIZLLL(this.LIZ, featureKey);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.p024interface.FantaSequenceFeatureProvider
    public final Object LIZJ(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        Map<String, InterfaceC8321036u> map = C03RW.LIZ;
        return C03RW.LIZIZ.get(key);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.p024interface.FantaSequenceFeatureProvider
    public final Object LIZIZ(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        Map<String, InterfaceC8321036u> map = C03RW.LIZ;
        InterfaceC8321036u interfaceC8321036u = (InterfaceC8321036u) ((LinkedHashMap) C03RW.LIZ).get(key);
        if (interfaceC8321036u != null) {
            return interfaceC8321036u.LIZ();
        }
        return null;
    }
}
