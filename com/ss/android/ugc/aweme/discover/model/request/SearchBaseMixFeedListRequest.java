package com.ss.android.ugc.aweme.discover.model.request;

import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes20.dex */
public class SearchBaseMixFeedListRequest<T> extends SearchMixFeedListCommonRequest<T> {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final ReadWriteProperty debug$delegate;
    public final ReadWriteProperty frontAdFirstShowtime$delegate;
    public final ReadWriteProperty horizontalInnerSearch$delegate;
    public final ReadWriteProperty loadMoreAdInfo$delegate;
    public final ReadWriteProperty preSearchId$delegate;
    public final ReadWriteProperty recentItems$delegate;
    public final ReadWriteProperty sendBackList$delegate;

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(SearchBaseMixFeedListRequest.class, "frontAdFirstShowtime", "getFrontAdFirstShowtime()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl);
        MutablePropertyReference1Impl mutablePropertyReference1Impl2 = new MutablePropertyReference1Impl(SearchBaseMixFeedListRequest.class, "loadMoreAdInfo", "getLoadMoreAdInfo()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl2);
        MutablePropertyReference1Impl mutablePropertyReference1Impl3 = new MutablePropertyReference1Impl(SearchBaseMixFeedListRequest.class, "preSearchId", "getPreSearchId()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl3);
        MutablePropertyReference1Impl mutablePropertyReference1Impl4 = new MutablePropertyReference1Impl(SearchBaseMixFeedListRequest.class, "sendBackList", "getSendBackList()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl4);
        MutablePropertyReference1Impl mutablePropertyReference1Impl5 = new MutablePropertyReference1Impl(SearchBaseMixFeedListRequest.class, "recentItems", "getRecentItems()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl5);
        MutablePropertyReference1Impl mutablePropertyReference1Impl6 = new MutablePropertyReference1Impl(SearchBaseMixFeedListRequest.class, "debug", "getDebug()Ljava/lang/Integer;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl6);
        MutablePropertyReference1Impl mutablePropertyReference1Impl7 = new MutablePropertyReference1Impl(SearchBaseMixFeedListRequest.class, "horizontalInnerSearch", "getHorizontalInnerSearch()Ljava/lang/Integer;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl7);
        $$delegatedProperties = new KProperty[]{mutablePropertyReference1Impl, mutablePropertyReference1Impl2, mutablePropertyReference1Impl3, mutablePropertyReference1Impl4, mutablePropertyReference1Impl5, mutablePropertyReference1Impl6, mutablePropertyReference1Impl7};
    }

    public final void LLIIJI(String str) {
        this.frontAdFirstShowtime$delegate.setValue(this, $$delegatedProperties[0], str);
    }

    public final void LLIIJLIL(Integer num) {
        this.horizontalInnerSearch$delegate.setValue(this, $$delegatedProperties[6], num);
    }

    public final void LLIIL(String str) {
        this.loadMoreAdInfo$delegate.setValue(this, $$delegatedProperties[1], str);
    }

    public final void LLIILII(String str) {
        this.preSearchId$delegate.setValue(this, $$delegatedProperties[2], str);
    }

    public final void LLIILZL(String str) {
        this.recentItems$delegate.setValue(this, $$delegatedProperties[4], str);
    }

    public final void LLIIZ(String str) {
        this.sendBackList$delegate.setValue(this, $$delegatedProperties[3], str);
    }

    public SearchBaseMixFeedListRequest(String str) {
        super(str);
        this.frontAdFirstShowtime$delegate = LIZLLL(null, "front_ad_first_showtime");
        this.loadMoreAdInfo$delegate = LIZLLL(null, "load_more_ad_info");
        this.preSearchId$delegate = LIZLLL(null, "pre_search_id");
        this.sendBackList$delegate = LIZLLL(null, "send_back_list");
        this.recentItems$delegate = LIZLLL(null, "recent_items");
        this.debug$delegate = LIZLLL(0, "debug");
        this.horizontalInnerSearch$delegate = LIZLLL(0, "is_horizontal_inner_search");
    }
}
