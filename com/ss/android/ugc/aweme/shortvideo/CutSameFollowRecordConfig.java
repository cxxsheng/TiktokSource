package com.ss.android.ugc.aweme.shortvideo;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("tool_generic_template_shoot_same_use_preset")
/* loaded from: classes.dex */
public final class CutSameFollowRecordConfig {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((CutSameFollowRecordConfig$value$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.shortvideo.CutSameFollowRecordConfig$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "tool_generic_template_shoot_same_use_preset", 31744, false));
        }
    });

    public static boolean LIZ(String str) {
        if (!((Boolean) LIZ.getValue()).booleanValue()) {
            return false;
        }
        Lazy lazy = CutSameFollowRecordBlockList.LIZ;
        if (str == null || str.length() == 0 || !(!((List) CutSameFollowRecordBlockList.LIZ.getValue()).contains(str))) {
            return false;
        }
        return true;
    }
}
