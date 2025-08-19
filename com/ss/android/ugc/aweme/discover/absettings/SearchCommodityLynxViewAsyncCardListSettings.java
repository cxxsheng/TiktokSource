package com.ss.android.ugc.aweme.discover.absettings;

import com.bytedance.ies.abmock.annotations.ABKey;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

@ABKey("ecom_search_list_lynx_async_card_list")
/* loaded from: classes15.dex */
public final class SearchCommodityLynxViewAsyncCardListSettings {
    public static final Lazy LIZ;

    static {
        new SearchCommodityLynxViewAsyncConfig().setAsyncCardBlacklist(new ArrayList<>());
        LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(114));
    }

    public static boolean LIZ(String str) {
        ArrayList<String> asyncCardBlacklist;
        SearchCommodityLynxViewAsyncConfig searchCommodityLynxViewAsyncConfig = (SearchCommodityLynxViewAsyncConfig) LIZ.getValue();
        if (searchCommodityLynxViewAsyncConfig == null || (asyncCardBlacklist = searchCommodityLynxViewAsyncConfig.getAsyncCardBlacklist()) == null) {
            return false;
        }
        Iterator<String> it = asyncCardBlacklist.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        boolean z = false;
        while (it.hasNext()) {
            String next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            String str2 = next;
            if (str != null && StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) str2, false, 2, (Object) null)) {
                z = true;
            }
        }
        return z;
    }
}
