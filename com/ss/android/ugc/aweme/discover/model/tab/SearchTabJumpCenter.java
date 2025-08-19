package com.ss.android.ugc.aweme.discover.model.tab;

/* loaded from: classes20.dex */
public final class SearchTabJumpCenter {
    public static final SearchTabJumpCenter INSTANCE = new SearchTabJumpCenter();
    public static SearchTabViewModel searchTabViewModel;

    public static SearchTabViewModel LIZ() {
        return searchTabViewModel;
    }

    public static void LIZIZ(SearchTabViewModel searchTabViewModel2) {
        searchTabViewModel = searchTabViewModel2;
    }
}
