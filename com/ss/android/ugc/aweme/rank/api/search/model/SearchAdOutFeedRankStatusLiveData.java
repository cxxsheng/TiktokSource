package com.ss.android.ugc.aweme.rank.api.search.model;

import com.ss.android.ugc.aweme.compat.nullable.Observer;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class SearchAdOutFeedRankStatusLiveData {
    public static final SearchAdOutFeedRankStatusLiveData INSTANCE = new SearchAdOutFeedRankStatusLiveData();
    public static final CopyOnWriteArrayList<Observer<SearchAdOutFeedRankStatusEnum>> LIZ = new CopyOnWriteArrayList<>();
    public static SearchAdOutFeedRankStatusEnum LIZIZ = SearchAdOutFeedRankStatusEnum.NO_TRIGGER;

    public final SearchAdOutFeedRankStatusEnum getValue() {
        return LIZIZ;
    }

    public static void LIZ(SearchAdOutFeedRankStatusEnum value) {
        Intrinsics.checkNotNullParameter(value, "value");
        LIZIZ = value;
        Iterator<Observer<SearchAdOutFeedRankStatusEnum>> it = LIZ.iterator();
        while (it.hasNext()) {
            it.next().onChanged(value);
        }
    }
}
