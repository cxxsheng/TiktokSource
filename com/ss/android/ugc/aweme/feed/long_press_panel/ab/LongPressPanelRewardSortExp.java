package com.ss.android.ugc.aweme.feed.long_press_panel.ab;

import X.C01KV;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("long_press_panel_reward_sort_plus")
/* loaded from: classes.dex */
public final class LongPressPanelRewardSortExp {

    @Group(isDefault = true, value = "默认，保持原始顺序")
    public static final C01KV LIZ = new C01KV(0, "", "");
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((LongPressPanelRewardSortExp$value$2) new Function0<C01KV>() { // from class: com.ss.android.ugc.aweme.feed.long_press_panel.ab.LongPressPanelRewardSortExp$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ C01KV invoke() {
            ABManager aBManager = ABManager.getInstance();
            C01KV c01kv = LongPressPanelRewardSortExp.LIZ;
            C01KV c01kv2 = (C01KV) aBManager.getValueSafely(true, "long_press_panel_reward_sort_plus", 31744, C01KV.class, c01kv);
            if (c01kv2 != null) {
                return c01kv2;
            }
            return c01kv;
        }
    });

    public static C01KV LIZ() {
        return (C01KV) LIZIZ.getValue();
    }

    public static boolean LIZIZ() {
        if (LIZ().LIZJ() != 0) {
            String strLIZIZ = LIZ().LIZIZ();
            if (strLIZIZ == null || strLIZIZ.length() == 0) {
                String strLIZ = LIZ().LIZ();
                if (strLIZ != null && strLIZ.length() != 0) {
                    return false;
                }
            } else {
                return false;
            }
        }
        return true;
    }
}
