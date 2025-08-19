package com.ss.android.ugc.aweme.search.abtest.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;

@ABKey("search_transfer_feed_prefetch_config")
/* loaded from: classes20.dex */
public final class SearchTransferFeedPrefetchConfigExp {
    public static final SearchTransferFeedPrefetchConfigExp INSTANCE = new SearchTransferFeedPrefetchConfigExp();

    @Group(isDefault = true)
    public static final ArrayList<String> LIZ = new ArrayList<>();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(566));

    public final List<String> getConfig() {
        return (List) LIZIZ.getValue();
    }

    public final boolean enable() {
        if (getConfig() == null || !(!r0.isEmpty())) {
            return false;
        }
        return true;
    }
}
