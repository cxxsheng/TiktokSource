package com.ss.android.ugc.aweme.search.tag.network.repo;

import bolts.Task;
import com.ss.android.ugc.aweme.search.tag.network.api.SearchVTagApi;
import com.ss.android.ugc.aweme.search.tag.network.model.request.SearchVTagRequest;
import com.ss.android.ugc.aweme.search.tag.network.model.response.SearchVTagResponse;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class SearchVTagRepository {
    public static final SearchVTagRepository INSTANCE = new SearchVTagRepository();

    public final Task<SearchVTagResponse> fetchSearchVTag(SearchVTagRequest request) {
        Intrinsics.checkNotNullParameter(request, "request");
        Lazy lazy = SearchVTagApi.LIZ;
        Object value = SearchVTagApi.LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return ((SearchVTagApi.RealApi) value).fetchSearchVTag(request.awemeId, request.authorId, request.extraInfo);
    }
}
