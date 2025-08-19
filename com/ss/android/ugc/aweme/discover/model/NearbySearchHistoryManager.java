package com.ss.android.ugc.aweme.discover.model;

/* loaded from: classes20.dex */
public final class NearbySearchHistoryManager extends AbstractSearchHistoryManager {
    public static final NearbySearchHistoryManager INSTANCE = new NearbySearchHistoryManager();
    public static String KEY_RECENT_HISTORY_NEARBY = "recent_history_nearby";

    @Override // com.ss.android.ugc.aweme.discover.model.AbstractSearchHistoryManager, com.ss.android.ugc.aweme.discover.model.ISearchHistoryManager
    public final String getKey() {
        return KEY_RECENT_HISTORY_NEARBY;
    }
}
