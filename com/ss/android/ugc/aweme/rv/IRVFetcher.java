package com.ss.android.ugc.aweme.rv;

import com.ss.android.ugc.aweme.rv.ICategory;
import com.ss.android.ugc.aweme.rv.IPanel;

/* loaded from: classes2.dex */
public interface IRVFetcher<Category extends ICategory, Panel extends IPanel> {
    void LIZ(Category category, IFetcherCallback<? super Panel> iFetcherCallback, boolean z, String str, String str2);

    boolean hasMore(Category category);

    void loadMore(Category category, IFetcherCallback<? super Panel> iFetcherCallback);

    void preloadFirst(Category category);
}
