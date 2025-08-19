package com.ss.android.ugc.aweme.im.sdk.abtest;

import X.C1754050vdY;
import com.bytedance.ies.abmock.annotations.ABKey;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;

@ABKey("im_edit_save_opt_key")
/* loaded from: classes29.dex */
public final class ImEditSaveOptExperiment {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(549));

    public static boolean LIZIZ() {
        if (((Number) LIZ.getValue()).intValue() != 0) {
            return true;
        }
        return false;
    }

    public static boolean LIZ(String str) {
        Set set;
        if (LIZIZ() && C1754050vdY.LJ().LJI("key_enable_save_to_album")) {
            if (str == null) {
                Set<String> set2 = ImMediaSendShootWayWhiteList.LIZ;
            } else {
                Lazy lazy = ImMediaSendShootWayWhiteList.LIZIZ;
                Set set3 = (Set) lazy.getValue();
                if (set3 != null && !set3.isEmpty() && (set = (Set) lazy.getValue()) != null && set.contains(str)) {
                    return true;
                }
            }
        }
        return false;
    }
}
