package com.ss.android.ugc.aweme.commercialize;

import X.C13H5;
import X.C890590Ypy;
import com.ss.android.ugc.aweme.rank.api.IRankDepend;

/* loaded from: classes36.dex */
public interface ISearchRankService {
    C13H5<C890590Ypy> getSearchAsyncFetchAdDepend();

    IRankDepend<C890590Ypy, double[]> getSearchMixInFeedRankDepend();

    IRankDepend<C890590Ypy, double[]> getSearchMixOutFeedRankDepend();
}
