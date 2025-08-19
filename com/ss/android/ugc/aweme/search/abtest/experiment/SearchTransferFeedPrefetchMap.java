package com.ss.android.ugc.aweme.search.abtest.experiment;

import X.C855730Xaq;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.google.gson.internal.LinkedTreeMap;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;

@ABKey("search_transfer_feed_prefetch_map")
/* loaded from: classes20.dex */
public final class SearchTransferFeedPrefetchMap {
    public static final SearchTransferFeedPrefetchMap INSTANCE = new SearchTransferFeedPrefetchMap();

    @Group(isDefault = true)
    public static final Map<String, String> LIZ = MapsKt__MapsKt.emptyMap();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(567));

    public final Map<String, LinkedTreeMap<String, Object>> getMap() {
        return (Map) LIZIZ.getValue();
    }

    public final boolean LIZ() {
        boolean zBooleanValue;
        Boolean bool;
        LinkedTreeMap<String, Object> linkedTreeMap;
        if (!AccountProxyService.userService().isLogin()) {
            return false;
        }
        Map<String, LinkedTreeMap<String, Object>> map = getMap();
        Object obj = null;
        if (map != null && (linkedTreeMap = map.get("guessYouWantSeeInfo")) != null) {
            obj = linkedTreeMap.get("prefetch_only_if_default_landing");
        }
        if ((obj instanceof Boolean) && (bool = (Boolean) obj) != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        int iLIZ = C855730Xaq.LIZJ.LIZ(0, "show_search_feed");
        if (!zBooleanValue || iLIZ == 1) {
            return false;
        }
        return true;
    }
}
