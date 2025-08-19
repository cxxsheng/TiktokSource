package com.ss.android.ugc.aweme.o.c2feed.core.data;

/* loaded from: classes42.dex */
public interface ILoadListener {

    /* loaded from: classes17.dex */
    public static final class DefaultImpls {
        public static void onLoadMoreFooterShow(ILoadListener iLoadListener) {
        }
    }

    void onLoadMore();

    void onLoadMoreFooterShow();

    void onRefresh();
}
