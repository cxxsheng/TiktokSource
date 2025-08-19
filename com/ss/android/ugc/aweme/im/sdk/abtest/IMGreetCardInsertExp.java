package com.ss.android.ugc.aweme.im.sdk.abtest;

import X.C13MD;
import X.C20958082v;
import X.C2247381Cqz;
import X.C2247401Cr1;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.annotations.NoCache;
import kotlin.text.StringsKt__StringNumberConversionsKt;

@NoCache
@ABKey("familiar_feed_im_greet_card_v1")
/* loaded from: classes33.dex */
public final class IMGreetCardInsertExp extends C13MD<C2247401Cr1> {
    public static final IMGreetCardInsertExp LIZJ = new IMGreetCardInsertExp();
    public static final C2247401Cr1 LIZLLL;

    @Group(isDefault = true, value = "默认值")
    public static final Object LJ;

    @Override // X.C13MD
    public final /* bridge */ /* synthetic */ C2247401Cr1 LIZ() {
        return LJFF();
    }

    public final boolean LJI() {
        return LIZIZ().LJIJ();
    }

    public final boolean LJII() {
        if (LJI()) {
            return true;
        }
        return C2247381Cqz.LJIIL();
    }

    public final int LJ() {
        if (LJI()) {
            return LIZIZ().LJIIIZ();
        }
        return C2247381Cqz.LJ();
    }

    static {
        C2247401Cr1 c2247401Cr1 = new C2247401Cr1(false, 0, 0, 0, 1, 1, 0, 0, 0, 3, 4, 10, 3, 3, 4, 0.5d, 1.0d, 1.0d);
        LIZLLL = c2247401Cr1;
        LJ = new C20958082v().LIZ(c2247401Cr1);
    }

    public final int LIZJ() {
        Integer intOrNull;
        if (LJI()) {
            return LIZIZ().LJ();
        }
        String str = C2247381Cqz.LIZJ.LIZIZ().get("im_greet_card_insert_count_one_day");
        if (str != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(str)) != null) {
            return intOrNull.intValue();
        }
        return 1;
    }

    public final int LIZLLL() {
        Integer intOrNull;
        if (LJI()) {
            return LIZIZ().LJII();
        }
        String str = C2247381Cqz.LIZJ.LIZIZ().get("im_greet_card_insert_count_one_feed_in_familiar");
        if (str != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(str)) != null) {
            return intOrNull.intValue();
        }
        return 1;
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:94:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C2247401Cr1 LJFF() {
        /*
            Method dump skipped, instructions count: 407
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.abtest.IMGreetCardInsertExp.LJFF():X.1Cr1");
    }
}
