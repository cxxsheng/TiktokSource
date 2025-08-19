package com.ss.android.ugc.aweme.socialnotice.expriment;

import X.C205160159n;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS339S0000000_41;

@ABKey("high_fans_more_tabs_notice_page")
/* loaded from: classes37.dex */
public final class HighFansMultiTabsNoticePageExp {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(618));

    public static boolean LIZ() {
        if (((Boolean) LIZ.getValue()).booleanValue() && HighFansReceiveRecommendNoticeExp.LIZ() && C205160159n.LIZLLL()) {
            return true;
        }
        return false;
    }
}
