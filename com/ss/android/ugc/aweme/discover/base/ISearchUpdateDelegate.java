package com.ss.android.ugc.aweme.discover.base;

import com.ss.android.ugc.aweme.discover.helper.SearchUpdateItemEvent;

/* loaded from: classes.dex */
public interface ISearchUpdateDelegate<T> {
    boolean onUpdateSearchEcommerceItem(T t2, SearchUpdateItemEvent searchUpdateItemEvent);
}
