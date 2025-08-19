package com.ss.android.ugc.aweme.experiment;

import X.C1893850zH2;
import X.C1894200zHb;
import X.C1894210zHc;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.keva.Keva;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS335S0000000_37;

@ABKey("im_disk_cache_opt")
/* loaded from: classes32.dex */
public final class IMDiskCacheOpt {

    @Group(isDefault = true, value = "线上逻辑")
    public static final C1894210zHc LIZ = new C1894210zHc(false, 5.0f, 5.2f, 21600, null, null, null);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS335S0000000_37.get$arr$(461));
    public static final boolean LIZJ;
    public static final C1893850zH2 LIZLLL;
    public static final C1893850zH2 LJ;

    public static C1894210zHc LIZ() {
        return (C1894210zHc) LIZIZ.getValue();
    }

    static {
        boolean z;
        boolean z2;
        C1893850zH2 c1893850zH2LIZ = null;
        float f = 1024;
        float fLIZLLL = LIZ().LIZLLL() * f;
        float fLJ = LIZ().LJ() * f;
        long j = Keva.getRepo("im_disk_cache_opt_sp").getLong("availableInternalSize", 0L);
        long j2 = Keva.getRepo("im_disk_cache_opt_sp").getLong("appStorageSize", 0L);
        boolean z3 = true;
        if (j > 0 && j / 1048576 <= fLIZLLL) {
            z = true;
        } else {
            z = false;
        }
        if (j2 > 0 && j2 / 1048576 > fLJ) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z && !z2) {
            z3 = false;
        }
        LIZJ = z3;
        C1893850zH2 c1893850zH2LIZIZ = null;
        if (z) {
            C1894200zHb c1894200zHbLJFF = LIZ().LJFF();
            if (c1894200zHbLJFF != null) {
                c1893850zH2LIZ = c1894200zHbLJFF.LIZ();
            }
        } else if (z2) {
            C1894200zHb c1894200zHbLJI = LIZ().LJI();
            if (c1894200zHbLJI != null) {
                c1893850zH2LIZ = c1894200zHbLJI.LIZ();
            }
        } else {
            C1894200zHb c1894200zHbLIZ = LIZ().LIZ();
            if (c1894200zHbLIZ != null) {
                c1893850zH2LIZ = c1894200zHbLIZ.LIZ();
            }
        }
        LIZLLL = c1893850zH2LIZ;
        if (z) {
            C1894200zHb c1894200zHbLJFF2 = LIZ().LJFF();
            if (c1894200zHbLJFF2 != null) {
                c1893850zH2LIZIZ = c1894200zHbLJFF2.LIZIZ();
            }
        } else if (z2) {
            C1894200zHb c1894200zHbLJI2 = LIZ().LJI();
            if (c1894200zHbLJI2 != null) {
                c1893850zH2LIZIZ = c1894200zHbLJI2.LIZIZ();
            }
        } else {
            C1894200zHb c1894200zHbLIZ2 = LIZ().LIZ();
            if (c1894200zHbLIZ2 != null) {
                c1893850zH2LIZIZ = c1894200zHbLIZ2.LIZIZ();
            }
        }
        LJ = c1893850zH2LIZIZ;
    }
}
