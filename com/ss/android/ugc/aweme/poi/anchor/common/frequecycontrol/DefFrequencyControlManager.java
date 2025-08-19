package com.ss.android.ugc.aweme.poi.anchor.common.frequecycontrol;

import X.C1759170vlo;
import X.C1759410vmC;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class DefFrequencyControlManager {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(450));

    public final C1759410vmC LIZ(String uid, C1759170vlo frequencyControlDetail) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(frequencyControlDetail, "frequencyControlDetail");
        int i = frequencyControlDetail.LIZ;
        if (i == -1) {
            return new C1759410vmC(true, null, true);
        }
        if (i != 1) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("UnknownType:");
            sb.append(frequencyControlDetail.LIZ);
            return new C1759410vmC(false, new IllegalStateException(StringBuilderCache.release(sb)), false);
        }
        if (frequencyControlDetail.LIZIZ != 1) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("UnknownDimension:");
            sb2.append(frequencyControlDetail.LIZIZ);
            return new C1759410vmC(false, new IllegalStateException(StringBuilderCache.release(sb2)), false);
        }
        if (frequencyControlDetail.LIZJ <= 0) {
            return new C1759410vmC(false, null, true);
        }
        Keva keva = (Keva) this.LIZ.getValue();
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("scene_");
        sb3.append("poi_pop_up_view_fq");
        sb3.append('_');
        sb3.append(uid);
        if (keva.getInt(StringBuilderCache.release(sb3), -1) < frequencyControlDetail.LIZJ) {
            return new C1759410vmC(true, null, true);
        }
        return new C1759410vmC(false, null, true);
    }
}
