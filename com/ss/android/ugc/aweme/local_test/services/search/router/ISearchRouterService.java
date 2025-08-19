package com.ss.android.ugc.aweme.local_test.services.search.router;

import bolts.Task;
import com.ss.android.ugc.aweme.local_test.services.search.model.BotMessageResponse;
import com.ss.android.ugc.aweme.local_test.services.search.model.SearchRouterResponse;
import java.util.Set;

/* loaded from: classes.dex */
public interface ISearchRouterService {
    Task<SearchRouterResponse> fetchRouterKeys();

    Task<BotMessageResponse> sendParams(String str, Set<String> set, Set<String> set2);
}
