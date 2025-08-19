package com.ss.android.ugc.aweme.search.helper;

import com.ss.android.ugc.aweme.search.model.SearchEnterParam;

/* loaded from: classes15.dex */
public final class SearchPartShowCheckHelper {
    public static final SearchPartShowCheckHelper INSTANCE = new SearchPartShowCheckHelper();

    public final boolean fromLife7Page(SearchEnterParam searchEnterParam) {
        if (searchEnterParam == null || searchEnterParam.isLife7Page() != 1) {
            return false;
        }
        return true;
    }
}
