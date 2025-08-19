package com.ss.android.ugc.aweme.search.abtest.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.Intrinsics;

@ABKey("group_buy_search_inbox_word_cache")
/* loaded from: classes20.dex */
public final class GroupBuySearchInboxWordCacheExp {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(483));

    public static boolean LIZ() {
        return !Intrinsics.areEqual(LIZ.getValue(), (Object) null);
    }
}
