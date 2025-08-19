package com.ss.android.ugc.aweme.discover.model;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class LifeSearchCustomKeyHistoryManager extends NormalSearchHistoryManager {
    public static final Companion Companion = new Companion();
    public static final Map<String, LifeSearchCustomKeyHistoryManager> mManagers = new LinkedHashMap();
    public final String historyKey;

    public static final class Companion {
    }

    @Override // com.ss.android.ugc.aweme.discover.model.NormalSearchHistoryManager, com.ss.android.ugc.aweme.discover.model.ISearchHistoryManager
    public final void LIZLLL(String str) {
    }

    @Override // com.ss.android.ugc.aweme.discover.model.NormalSearchHistoryManager, com.ss.android.ugc.aweme.discover.model.ISearchHistoryManager
    public final void LJIIIIZZ() {
    }

    @Override // com.ss.android.ugc.aweme.discover.model.NormalSearchHistoryManager
    public final void LJIJJ(SearchHistory searchHistory) {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LifeSearchCustomKeyHistoryManager(String historyKey) {
        super(historyKey);
        Intrinsics.checkNotNullParameter(historyKey, "historyKey");
        this.historyKey = historyKey;
    }
}
