package com.ss.android.ugc.aweme.c2recommend.experiment;

import X.C2207521BLf;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;

@ABKey("c2_entry_return_strong")
/* loaded from: classes42.dex */
public final class C2EntryReturnStrongExp {

    @Group(isDefault = true, value = "线上")
    public static final C2207521BLf LIZ = new C2207521BLf(0, 0, 0, CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList(), 0);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(155));

    public static boolean LIZ() {
        if (LIZIZ().LIZ() > 0) {
            return true;
        }
        return false;
    }

    public static C2207521BLf LIZIZ() {
        return (C2207521BLf) LIZIZ.getValue();
    }

    public static int LIZJ() {
        if (LIZ()) {
            return LIZIZ().LIZIZ();
        }
        return 0;
    }

    public static boolean LIZLLL() {
        if (LIZ()) {
            if (LIZIZ().LIZLLL() == 1 || LIZIZ().LIZLLL() == 3) {
                return true;
            }
            return false;
        }
        return false;
    }
}
