package com.ss.android.ugc.aweme.lab.empty.history;

import X.C2414751JYg;
import com.ss.android.ugc.aweme.lab.inner.service.IHistoryService;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class HistoryServiceImpl implements IHistoryService {
    @Override // com.ss.android.ugc.aweme.lab.inner.service.IHistoryService
    public final void LIZIZ(String awemeId) {
        Intrinsics.checkNotNullParameter(awemeId, "awemeId");
    }

    @Override // com.ss.android.ugc.aweme.lab.inner.service.IHistoryService
    public final List<C2414751JYg> LIZ(String date) {
        Intrinsics.checkNotNullParameter(date, "date");
        return CollectionsKt__CollectionsKt.emptyList();
    }
}
