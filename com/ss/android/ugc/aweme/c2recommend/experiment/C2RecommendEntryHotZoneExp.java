package com.ss.android.ugc.aweme.c2recommend.experiment;

import X.C817130Vum;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;

@ABKey("c2_recommend_entry_hot_zone")
/* loaded from: classes13.dex */
public final class C2RecommendEntryHotZoneExp {

    @Group(isDefault = true, value = "线上对照")
    public static final C817130Vum LIZ = new C817130Vum(0, 8, 8, 10, 0, 0, 0);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(395));

    public static C817130Vum LIZJ() {
        return (C817130Vum) LIZIZ.getValue();
    }

    public static int LIZ() {
        if (C2RecommendEntrySinglePanelEditExp.LIZ()) {
            return Math.max(3, LIZJ().LIZLLL());
        }
        return LIZJ().LIZLLL();
    }

    public static int LIZIZ() {
        if (C2RecommendEntrySinglePanelEditExp.LIZ()) {
            return Math.max(20, LIZJ().LJ());
        }
        return LIZJ().LJ();
    }
}
