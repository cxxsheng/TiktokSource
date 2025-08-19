package com.ss.android.ugc.aweme.bizlogic.diffusion.sharepanel;

import X.C19381410lN;
import X.C20958082v;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;

@ABKey("wechat_position_in_share_panel")
/* loaded from: classes33.dex */
public final class SharePanelAddWeChatFriendExperiment {

    @Group(isDefault = true, value = "默认值")
    public static final Object LIZ = new C20958082v().LIZ(null);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(98));

    public static int[] LIZ() {
        return (int[]) LIZIZ.getValue();
    }

    public static int LIZIZ() {
        int iIntValue;
        Integer orNull;
        if (C19381410lN.LIZ(LIZ())) {
            int[] iArrLIZ = LIZ();
            if (iArrLIZ != null && (orNull = ArraysKt___ArraysKt.getOrNull(iArrLIZ, 1)) != null) {
                iIntValue = orNull.intValue();
            } else {
                iIntValue = 0;
            }
            return iIntValue - 1;
        }
        return -1;
    }
}
