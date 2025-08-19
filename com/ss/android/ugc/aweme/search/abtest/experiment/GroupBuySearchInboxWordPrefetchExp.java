package com.ss.android.ugc.aweme.search.abtest.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;
import kotlin.jvm.internal.Intrinsics;

@ABKey("group_buy_search_inbox_word_prefetch")
/* loaded from: classes17.dex */
public final class GroupBuySearchInboxWordPrefetchExp {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(811));

    public static boolean LIZ(NearbyPageType pageType) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        if (((Boolean) LIZ.getValue()).booleanValue()) {
            if (pageType == NearbyPageType.PAGE_GROUP_BUY || pageType == NearbyPageType.TAB_GROUP_BUY) {
                return true;
            }
            return false;
        }
        return false;
    }
}
