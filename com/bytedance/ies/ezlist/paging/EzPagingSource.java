package com.bytedance.ies.ezlist.paging;

import X.C0XH1;
import kotlin.coroutines.Continuation;

/* loaded from: classes14.dex */
public interface EzPagingSource<Key, Value> {

    public static final class DefaultImpls {
        public static <Key, Value> Object getKey(EzPagingSource<Key, Value> ezPagingSource) {
            return null;
        }
    }

    Object getKey();

    Object loadLatest(C0XH1<Key> c0xh1, Continuation<? super EzPagingResult<Key, Value>> continuation);

    Object loadMore(C0XH1<Key> c0xh1, Continuation<? super EzPagingResult<Key, Value>> continuation);

    Object refresh(C0XH1<Key> c0xh1, Continuation<? super EzPagingResult<Key, Value>> continuation);
}
