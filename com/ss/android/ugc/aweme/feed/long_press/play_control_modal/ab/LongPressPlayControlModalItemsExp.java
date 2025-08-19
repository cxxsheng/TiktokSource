package com.ss.android.ugc.aweme.feed.long_press.play_control_modal.ab;

import X.C1672580tW9;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.feed.long_press_panel.panelconfig.model.LPPConfigModuleId;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.AFLambdaS331S0000000_33;
import kotlin.jvm.internal.Intrinsics;

@ABKey("long_press_play_control_modal_quick_items")
/* loaded from: classes28.dex */
public final class LongPressPlayControlModalItemsExp {
    public static final Lazy LIZ;
    public static final Lazy LIZIZ;
    public static final Lazy LIZJ;
    public static final Lazy LIZLLL;

    static {
        LPPConfigModuleId.DISLIKE.getId();
        LPPConfigModuleId lPPConfigModuleId = LPPConfigModuleId.FAMILIAR_RECOMMEND;
        lPPConfigModuleId.getId();
        LPPConfigModuleId.TO_STORY.getId();
        lPPConfigModuleId.getId();
        LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS331S0000000_33.get$arr$(284));
        LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS331S0000000_33.get$arr$(282));
        LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS331S0000000_33.get$arr$(283));
        LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS331S0000000_33.get$arr$(285));
    }

    public static String LIZ(boolean z) {
        String str;
        String str2;
        if (z) {
            Object[] objArr = (Object[]) LIZ.getValue();
            if (objArr != null && (str2 = (String) ArraysKt___ArraysKt.getOrNull(objArr, 0)) != null) {
                return str2;
            }
        } else {
            Object[] objArr2 = (Object[]) LIZ.getValue();
            if (objArr2 != null && (str = (String) ArraysKt___ArraysKt.getOrNull(objArr2, 1)) != null) {
                return str;
            }
        }
        return "";
    }

    public static C1672580tW9 LIZIZ(boolean z) {
        String strLIZ = LIZ(z);
        if (Intrinsics.areEqual(strLIZ, LPPConfigModuleId.DISLIKE.getId())) {
            return (C1672580tW9) LIZIZ.getValue();
        }
        if (Intrinsics.areEqual(strLIZ, LPPConfigModuleId.TO_STORY.getId())) {
            return (C1672580tW9) LIZJ.getValue();
        }
        if (Intrinsics.areEqual(strLIZ, LPPConfigModuleId.FAMILIAR_RECOMMEND.getId())) {
            return (C1672580tW9) LIZLLL.getValue();
        }
        return null;
    }
}
