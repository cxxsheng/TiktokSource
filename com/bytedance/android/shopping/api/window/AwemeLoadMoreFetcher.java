package com.bytedance.android.shopping.api.window;

import java.util.List;

/* loaded from: classes7.dex */
public interface AwemeLoadMoreFetcher {
    List<AwemeInfo> currentList();

    boolean hasMore();

    List<AwemeInfo> loadMore();
}
