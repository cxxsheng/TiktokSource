package com.ss.android.ugc.aweme.discover.model.request;

import com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeedList;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes20.dex */
public final class SearchMixFeedInnerRequest extends SearchBaseMixFeedListRequest<SearchMixFeedList> {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final ReadWriteProperty doubleColumnSearchQuery$delegate;
    public final ReadWriteProperty ugcChallengeScene$delegate;

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(SearchMixFeedInnerRequest.class, "ugcChallengeScene", "getUgcChallengeScene()Ljava/lang/Integer;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl);
        MutablePropertyReference1Impl mutablePropertyReference1Impl2 = new MutablePropertyReference1Impl(SearchMixFeedInnerRequest.class, "doubleColumnSearchQuery", "getDoubleColumnSearchQuery()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl2);
        $$delegatedProperties = new KProperty[]{mutablePropertyReference1Impl, mutablePropertyReference1Impl2};
    }

    public final void LLIL(Integer num) {
        this.ugcChallengeScene$delegate.setValue(this, $$delegatedProperties[0], num);
    }

    public SearchMixFeedInnerRequest(String str) {
        super(str);
        this.ugcChallengeScene$delegate = LIZLLL(null, "ugc_challenge_scene");
        this.doubleColumnSearchQuery$delegate = LIZLLL(null, "double_column_search_query");
    }
}
