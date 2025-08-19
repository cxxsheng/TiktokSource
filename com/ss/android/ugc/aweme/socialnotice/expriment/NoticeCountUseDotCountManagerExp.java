package com.ss.android.ugc.aweme.socialnotice.expriment;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS339S0000000_41;

@ABKey("interaction_notice_downgrade_enable")
/* loaded from: classes37.dex */
public final class NoticeCountUseDotCountManagerExp {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(625));

    @JvmStatic
    public static final boolean LIZ() {
        if (((Boolean) LIZ.getValue()).booleanValue()) {
            return true;
        }
        return false;
    }
}
