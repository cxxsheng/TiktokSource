package com.ss.android.ugc.aweme.kiwi.viewpager;

import com.ss.android.ugc.aweme.kiwi.model.QModel;
import java.util.List;
import kotlin.coroutines.Continuation;

/* loaded from: classes14.dex */
public interface QListDataSource {
    AsyncQListDataSource getAsyncQListDataSource();

    Object getKey();

    boolean hasMore();

    boolean hasPre();

    Object loadLatest(Continuation<? super List<? extends QModel>> continuation);

    Object loadMore(Continuation<? super List<? extends QModel>> continuation);

    Object refresh(Continuation<? super List<? extends QModel>> continuation);
}
