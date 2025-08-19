package com.ss.android.ugc.aweme.dylite_assistant.exp;

import X.C016Y;
import X.C1137860fbh;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;

@ABKey("dylite_assistant_pitaya_exp_v2")
/* loaded from: classes19.dex */
public final class DyliteAssistantPitayaExpV2 {

    @Group(isDefault = true, value = "线上")
    public static final C1137860fbh LIZ = new C1137860fbh(0, 120, 300, 300, 5, 0.0f, CollectionsKt__CollectionsKt.emptyList());
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(214));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(215));

    public static C1137860fbh LIZ() {
        if (C016Y.LIZ()) {
            return (C1137860fbh) LIZIZ.getValue();
        }
        return (C1137860fbh) LIZJ.getValue();
    }
}
