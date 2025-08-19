package com.ss.android.ugc.aweme.discover.model.request;

import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes20.dex */
public final class SearchCachalotUserListRequest extends DefaultCachalotSearchRequest {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final ReadWriteProperty bcmChain$delegate;
    public final ReadWriteProperty hotSearch$delegate;
    public final ReadWriteProperty isFilterSearch$delegate;
    public final ReadWriteProperty queryCorrectType$delegate;
    public final ReadWriteProperty searchFilterValue$delegate;
    public final ReadWriteProperty type$delegate;

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(SearchCachalotUserListRequest.class, "type", "getType()I", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl);
        MutablePropertyReference1Impl mutablePropertyReference1Impl2 = new MutablePropertyReference1Impl(SearchCachalotUserListRequest.class, "hotSearch", "getHotSearch()I", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl2);
        MutablePropertyReference1Impl mutablePropertyReference1Impl3 = new MutablePropertyReference1Impl(SearchCachalotUserListRequest.class, "queryCorrectType", "getQueryCorrectType()I", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl3);
        MutablePropertyReference1Impl mutablePropertyReference1Impl4 = new MutablePropertyReference1Impl(SearchCachalotUserListRequest.class, "isFilterSearch", "isFilterSearch()I", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl4);
        MutablePropertyReference1Impl mutablePropertyReference1Impl5 = new MutablePropertyReference1Impl(SearchCachalotUserListRequest.class, "bcmChain", "getBcmChain()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl5);
        MutablePropertyReference1Impl mutablePropertyReference1Impl6 = new MutablePropertyReference1Impl(SearchCachalotUserListRequest.class, "searchFilterValue", "getSearchFilterValue()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl6);
        $$delegatedProperties = new KProperty[]{mutablePropertyReference1Impl, mutablePropertyReference1Impl2, mutablePropertyReference1Impl3, mutablePropertyReference1Impl4, mutablePropertyReference1Impl5, mutablePropertyReference1Impl6};
    }

    public final void LJJJI(String str) {
        this.bcmChain$delegate.setValue(this, $$delegatedProperties[4], str);
    }

    public final void LJJJIL(int i) {
        this.isFilterSearch$delegate.setValue(this, $$delegatedProperties[3], Integer.valueOf(i));
    }

    public final void LJJJJ(int i) {
        this.hotSearch$delegate.setValue(this, $$delegatedProperties[1], Integer.valueOf(i));
    }

    public final void LJJJJI(int i) {
        this.queryCorrectType$delegate.setValue(this, $$delegatedProperties[2], Integer.valueOf(i));
    }

    public final void LJJJJIZL(String str) {
        this.searchFilterValue$delegate.setValue(this, $$delegatedProperties[5], str);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchCachalotUserListRequest(String keyword) {
        super(keyword);
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        this.type$delegate = LIZJ(1, "type");
        this.hotSearch$delegate = LIZJ(0, "hot_search");
        this.queryCorrectType$delegate = LIZJ(0, "query_correct_type");
        this.isFilterSearch$delegate = LIZJ(0, "is_filter_search");
        this.bcmChain$delegate = LIZLLL(null, "bcm_chain");
        this.searchFilterValue$delegate = LIZLLL(null, "search_filter_value");
    }
}
