package com.ss.android.ugc.aweme.basic.experiment.manage;

import X.AnonymousClass0115;
import X.C01V9;
import X.C01VA;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

/* loaded from: classes.dex */
public final class NearbyABManager {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((NearbyABManager$reverseGroup$2) new Function0<Set<NearbyReverseGroup>>() { // from class: com.ss.android.ugc.aweme.basic.experiment.manage.NearbyABManager$reverseGroup$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Set<NearbyReverseGroup> invoke() {
            Lazy lazy = NearbyABManager.LIZ;
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            if (C01VA.LIZ) {
                linkedHashSet.add(NearbyReverseGroup.nearby_container_reverse);
            }
            if (C01V9.LIZIZ) {
                linkedHashSet.add(NearbyReverseGroup.nearby_tab_reverse);
            }
            if (AnonymousClass0115.LIZ) {
                linkedHashSet.add(NearbyReverseGroup.nearby_remove_reverse);
            }
            return linkedHashSet;
        }
    });
}
