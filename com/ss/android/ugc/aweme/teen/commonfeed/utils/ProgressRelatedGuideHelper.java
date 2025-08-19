package com.ss.android.ugc.aweme.teen.commonfeed.utils;

import X.AbstractC1308970k3g;
import com.ss.android.ugc.aweme.teen.base.utils.UiExtKt;
import java.util.HashMap;
import java.util.HashSet;
import kotlin.Lazy;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class ProgressRelatedGuideHelper {
    public static final Lazy LIZ = UiExtKt.LJJI(AFLambdaS326S0000000_28.get$arr$(564));
    public static final HashSet<String> LIZIZ = new HashSet<>();

    public static void LIZ(String type) {
        int i;
        Intrinsics.checkNotNullParameter(type, "type");
        if (Intrinsics.areEqual(type, "share_bubble")) {
            i = 4;
        } else if (Intrinsics.areEqual(type, "share_press")) {
            i = 8;
        } else {
            return;
        }
        Lazy lazy = LIZ;
        AbstractC1308970k3g abstractC1308970k3g = (AbstractC1308970k3g) ((HashMap) lazy.getValue()).get(Integer.valueOf(i));
        if (abstractC1308970k3g != null) {
            abstractC1308970k3g.LIZ();
        }
        ((HashMap) lazy.getValue()).remove(Integer.valueOf(i));
    }
}
