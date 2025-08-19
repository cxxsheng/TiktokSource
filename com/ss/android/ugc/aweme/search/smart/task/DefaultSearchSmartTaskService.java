package com.ss.android.ugc.aweme.search.smart.task;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class DefaultSearchSmartTaskService implements ISearchSmartTaskService {
    @Override // com.ss.android.ugc.aweme.search.smart.task.ISearchSmartTaskService
    public final boolean isReady() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.search.smart.task.ISearchSmartTaskService
    public final void runTask(SearchSmartInData searchSmartInData, SearchSmartCallback searchSmartCallback) {
        Intrinsics.checkNotNullParameter(searchSmartInData, "searchSmartInData");
    }
}
