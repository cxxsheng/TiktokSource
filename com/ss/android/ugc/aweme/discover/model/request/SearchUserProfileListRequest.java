package com.ss.android.ugc.aweme.discover.model.request;

import X.C2397761Imx;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.discover.model.SearchUserAwemeList;
import com.ss.android.ugc.aweme.search.op.standard.AbstractSearchRequest;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes20.dex */
public final class SearchUserProfileListRequest extends AbstractSearchRequest<SearchUserAwemeList> {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final ReadWriteProperty correctType$delegate;
    public final ReadWriteProperty enableHistory$delegate;
    public final ReadWriteProperty fromUser$delegate;
    public final ReadWriteProperty hotSearch$delegate;
    public final ReadWriteProperty isFilterSearch$delegate;
    public final ReadWriteProperty offset$delegate;
    public final ReadWriteProperty publishTime$delegate;
    public final ReadWriteProperty pullRefresh$delegate;
    public final ReadWriteProperty sortType$delegate;
    public final ReadWriteProperty source$delegate;

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(SearchUserProfileListRequest.class, "offset", "getOffset()J", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl);
        MutablePropertyReference1Impl mutablePropertyReference1Impl2 = new MutablePropertyReference1Impl(SearchUserProfileListRequest.class, "hotSearch", "getHotSearch()I", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl2);
        MutablePropertyReference1Impl mutablePropertyReference1Impl3 = new MutablePropertyReference1Impl(SearchUserProfileListRequest.class, "pullRefresh", "getPullRefresh()I", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl3);
        MutablePropertyReference1Impl mutablePropertyReference1Impl4 = new MutablePropertyReference1Impl(SearchUserProfileListRequest.class, "source", "getSource()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl4);
        MutablePropertyReference1Impl mutablePropertyReference1Impl5 = new MutablePropertyReference1Impl(SearchUserProfileListRequest.class, "fromUser", "getFromUser()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl5);
        MutablePropertyReference1Impl mutablePropertyReference1Impl6 = new MutablePropertyReference1Impl(SearchUserProfileListRequest.class, "correctType", "getCorrectType()I", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl6);
        MutablePropertyReference1Impl mutablePropertyReference1Impl7 = new MutablePropertyReference1Impl(SearchUserProfileListRequest.class, "isFilterSearch", "isFilterSearch()I", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl7);
        MutablePropertyReference1Impl mutablePropertyReference1Impl8 = new MutablePropertyReference1Impl(SearchUserProfileListRequest.class, "sortType", "getSortType()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl8);
        MutablePropertyReference1Impl mutablePropertyReference1Impl9 = new MutablePropertyReference1Impl(SearchUserProfileListRequest.class, "publishTime", "getPublishTime()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl9);
        MutablePropertyReference1Impl mutablePropertyReference1Impl10 = new MutablePropertyReference1Impl(SearchUserProfileListRequest.class, "enableHistory", "getEnableHistory()I", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl10);
        $$delegatedProperties = new KProperty[]{mutablePropertyReference1Impl, mutablePropertyReference1Impl2, mutablePropertyReference1Impl3, mutablePropertyReference1Impl4, mutablePropertyReference1Impl5, mutablePropertyReference1Impl6, mutablePropertyReference1Impl7, mutablePropertyReference1Impl8, mutablePropertyReference1Impl9, mutablePropertyReference1Impl10};
    }

    public final void LJJIL(int i) {
        this.correctType$delegate.setValue(this, $$delegatedProperties[5], Integer.valueOf(i));
    }

    public final void LJJIZ(int i) {
        this.isFilterSearch$delegate.setValue(this, $$delegatedProperties[6], Integer.valueOf(i));
    }

    public final void LJJJ(String str) {
        this.fromUser$delegate.setValue(this, $$delegatedProperties[4], str);
    }

    public final void LJJJI(int i) {
        this.hotSearch$delegate.setValue(this, $$delegatedProperties[1], Integer.valueOf(i));
    }

    public final void LJJJIL(long j) {
        this.offset$delegate.setValue(this, $$delegatedProperties[0], Long.valueOf(j));
    }

    public final void LJJJJ(String str) {
        this.publishTime$delegate.setValue(this, $$delegatedProperties[8], str);
    }

    public final void LJJJJI(int i) {
        this.pullRefresh$delegate.setValue(this, $$delegatedProperties[2], Integer.valueOf(i));
    }

    public final void LJJJJIZL(String str) {
        this.sortType$delegate.setValue(this, $$delegatedProperties[7], str);
    }

    public final void LJJJJJ(String str) {
        this.source$delegate.setValue(this, $$delegatedProperties[3], UGCMonitor.TYPE_VIDEO);
    }

    public SearchUserProfileListRequest(String str) {
        super(str);
        this.offset$delegate = LIZJ(0L, "offset");
        this.hotSearch$delegate = LIZJ(0, "hot_search");
        this.pullRefresh$delegate = LIZJ(0, "is_pull_refresh");
        this.source$delegate = LIZLLL(null, "source");
        this.fromUser$delegate = LIZLLL(null, "from_user");
        this.correctType$delegate = LIZJ(0, "query_correct_type");
        this.isFilterSearch$delegate = LIZJ(0, "is_filter_search");
        this.sortType$delegate = LIZLLL(null, "sort_type");
        this.publishTime$delegate = LIZLLL(null, "publish_time");
        this.enableHistory$delegate = LIZJ(Integer.valueOf(C2397761Imx.LIZIZ.hasViewHistoryPermission() ? 1 : 0), "enable_history");
    }
}
