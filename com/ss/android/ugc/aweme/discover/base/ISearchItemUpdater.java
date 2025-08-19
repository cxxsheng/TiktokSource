package com.ss.android.ugc.aweme.discover.base;

import com.ss.android.ugc.aweme.discover.helper.SearchUpdateItemEvent;

/* loaded from: classes.dex */
public interface ISearchItemUpdater<T> {
    T onUpdate(T t2, SearchUpdateItemEvent searchUpdateItemEvent);
}
