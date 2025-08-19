package com.ss.android.ugc.aweme.feed.alien_card.template.ab;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS331S0000000_33;
import kotlin.jvm.internal.Intrinsics;

@ABKey("feed_card_bytelink_enable")
/* loaded from: classes28.dex */
public final class AlienCardTemplateByteLinkExp {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS331S0000000_33.get$arr$(236));

    public static boolean LIZ(String str) {
        if (Intrinsics.areEqual(str, "homepage_hot") && ((Boolean) LIZ.getValue()).booleanValue()) {
            return true;
        }
        return false;
    }
}
