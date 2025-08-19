package com.ss.android.ugc.aweme.discover.model.request;

import X.C2397761Imx;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.discover.mixfeed.abtest.DoubleColumnExperienceOptimize;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchVideoCachalotEnableAB;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes20.dex */
public final class SearchCachalotVideoListRequest extends DefaultCachalotSearchRequest {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final ReadWriteProperty backtrace$delegate;
    public final ReadWriteProperty bcmChain$delegate;
    public final ReadWriteProperty debug$delegate;
    public final ReadWriteProperty doubleColumnExperienceOptimize$delegate;
    public final ReadWriteProperty enableHistory$delegate;
    public final ReadWriteProperty filterDuration$delegate;
    public final ReadWriteProperty filterSelected$delegate;
    public final ReadWriteProperty hitCachalot$delegate;
    public final ReadWriteProperty hotSearch$delegate;
    public final ReadWriteProperty isFilterSearch$delegate;
    public final ReadWriteProperty locationPermission$delegate;
    public final ReadWriteProperty needFilterSettings$delegate;
    public final ReadWriteProperty publishTime$delegate;
    public final ReadWriteProperty queryCorrectType$delegate;
    public final ReadWriteProperty relatedSearchWordCount$delegate;
    public final ReadWriteProperty searchRange$delegate;
    public final ReadWriteProperty sortType$delegate;
    public final ReadWriteProperty userAvatarShrink$delegate;
    public final ReadWriteProperty videoCoverShrink$delegate;
    public final ReadWriteProperty videoKeywordEmptyReason$delegate;
    public final ReadWriteProperty videoTabType$delegate;
    public final ReadWriteProperty videoTabWaterFall$delegate;

    @Override // com.ss.android.ugc.aweme.discover.model.request.DefaultCachalotSearchRequest
    public final String LJJIL() {
        return UGCMonitor.TYPE_VIDEO;
    }

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(SearchCachalotVideoListRequest.class, "queryCorrectType", "getQueryCorrectType()Ljava/lang/Integer;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl);
        MutablePropertyReference1Impl mutablePropertyReference1Impl2 = new MutablePropertyReference1Impl(SearchCachalotVideoListRequest.class, "needFilterSettings", "getNeedFilterSettings()Ljava/lang/Integer;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl2);
        MutablePropertyReference1Impl mutablePropertyReference1Impl3 = new MutablePropertyReference1Impl(SearchCachalotVideoListRequest.class, "isFilterSearch", "isFilterSearch()Ljava/lang/Integer;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl3);
        MutablePropertyReference1Impl mutablePropertyReference1Impl4 = new MutablePropertyReference1Impl(SearchCachalotVideoListRequest.class, "filterSelected", "getFilterSelected()Lorg/json/JSONObject;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl4);
        MutablePropertyReference1Impl mutablePropertyReference1Impl5 = new MutablePropertyReference1Impl(SearchCachalotVideoListRequest.class, "backtrace", "getBacktrace()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl5);
        MutablePropertyReference1Impl mutablePropertyReference1Impl6 = new MutablePropertyReference1Impl(SearchCachalotVideoListRequest.class, "videoCoverShrink", "getVideoCoverShrink()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl6);
        MutablePropertyReference1Impl mutablePropertyReference1Impl7 = new MutablePropertyReference1Impl(SearchCachalotVideoListRequest.class, "relatedSearchWordCount", "getRelatedSearchWordCount()I", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl7);
        MutablePropertyReference1Impl mutablePropertyReference1Impl8 = new MutablePropertyReference1Impl(SearchCachalotVideoListRequest.class, "publishTime", "getPublishTime()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl8);
        MutablePropertyReference1Impl mutablePropertyReference1Impl9 = new MutablePropertyReference1Impl(SearchCachalotVideoListRequest.class, "debug", "getDebug()I", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl9);
        MutablePropertyReference1Impl mutablePropertyReference1Impl10 = new MutablePropertyReference1Impl(SearchCachalotVideoListRequest.class, "searchRange", "getSearchRange()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl10);
        MutablePropertyReference1Impl mutablePropertyReference1Impl11 = new MutablePropertyReference1Impl(SearchCachalotVideoListRequest.class, "userAvatarShrink", "getUserAvatarShrink()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl11);
        MutablePropertyReference1Impl mutablePropertyReference1Impl12 = new MutablePropertyReference1Impl(SearchCachalotVideoListRequest.class, "enableHistory", "getEnableHistory()I", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl12);
        MutablePropertyReference1Impl mutablePropertyReference1Impl13 = new MutablePropertyReference1Impl(SearchCachalotVideoListRequest.class, "hotSearch", "getHotSearch()I", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl13);
        MutablePropertyReference1Impl mutablePropertyReference1Impl14 = new MutablePropertyReference1Impl(SearchCachalotVideoListRequest.class, "sortType", "getSortType()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl14);
        MutablePropertyReference1Impl mutablePropertyReference1Impl15 = new MutablePropertyReference1Impl(SearchCachalotVideoListRequest.class, "filterDuration", "getFilterDuration()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl15);
        MutablePropertyReference1Impl mutablePropertyReference1Impl16 = new MutablePropertyReference1Impl(SearchCachalotVideoListRequest.class, "locationPermission", "getLocationPermission()I", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl16);
        MutablePropertyReference1Impl mutablePropertyReference1Impl17 = new MutablePropertyReference1Impl(SearchCachalotVideoListRequest.class, "bcmChain", "getBcmChain()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl17);
        MutablePropertyReference1Impl mutablePropertyReference1Impl18 = new MutablePropertyReference1Impl(SearchCachalotVideoListRequest.class, "videoKeywordEmptyReason", "getVideoKeywordEmptyReason()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl18);
        MutablePropertyReference1Impl mutablePropertyReference1Impl19 = new MutablePropertyReference1Impl(SearchCachalotVideoListRequest.class, "videoTabWaterFall", "getVideoTabWaterFall()Z", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl19);
        MutablePropertyReference1Impl mutablePropertyReference1Impl20 = new MutablePropertyReference1Impl(SearchCachalotVideoListRequest.class, "hitCachalot", "getHitCachalot()Ljava/lang/Integer;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl20);
        MutablePropertyReference1Impl mutablePropertyReference1Impl21 = new MutablePropertyReference1Impl(SearchCachalotVideoListRequest.class, "videoTabType", "getVideoTabType()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl21);
        MutablePropertyReference1Impl mutablePropertyReference1Impl22 = new MutablePropertyReference1Impl(SearchCachalotVideoListRequest.class, "doubleColumnExperienceOptimize", "getDoubleColumnExperienceOptimize()I", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl22);
        $$delegatedProperties = new KProperty[]{mutablePropertyReference1Impl, mutablePropertyReference1Impl2, mutablePropertyReference1Impl3, mutablePropertyReference1Impl4, mutablePropertyReference1Impl5, mutablePropertyReference1Impl6, mutablePropertyReference1Impl7, mutablePropertyReference1Impl8, mutablePropertyReference1Impl9, mutablePropertyReference1Impl10, mutablePropertyReference1Impl11, mutablePropertyReference1Impl12, mutablePropertyReference1Impl13, mutablePropertyReference1Impl14, mutablePropertyReference1Impl15, mutablePropertyReference1Impl16, mutablePropertyReference1Impl17, mutablePropertyReference1Impl18, mutablePropertyReference1Impl19, mutablePropertyReference1Impl20, mutablePropertyReference1Impl21, mutablePropertyReference1Impl22};
    }

    public final void LJJJI(String str) {
        this.backtrace$delegate.setValue(this, $$delegatedProperties[4], str);
    }

    public final void LJJJIL(String str) {
        this.bcmChain$delegate.setValue(this, $$delegatedProperties[16], str);
    }

    public final void LJJJJ(String str) {
        this.filterDuration$delegate.setValue(this, $$delegatedProperties[14], str);
    }

    public final void LJJJJI(Integer num) {
        this.isFilterSearch$delegate.setValue(this, $$delegatedProperties[2], num);
    }

    public final void LJJJJIZL(int i) {
        this.hotSearch$delegate.setValue(this, $$delegatedProperties[12], Integer.valueOf(i));
    }

    public final void LJJJJJ(Integer num) {
        this.needFilterSettings$delegate.setValue(this, $$delegatedProperties[1], num);
    }

    public final void LJJJJJL(String str) {
        this.publishTime$delegate.setValue(this, $$delegatedProperties[7], str);
    }

    public final void LJJJJL(Integer num) {
        this.queryCorrectType$delegate.setValue(this, $$delegatedProperties[0], num);
    }

    public final void LJJJJLI(int i) {
        this.relatedSearchWordCount$delegate.setValue(this, $$delegatedProperties[6], Integer.valueOf(i));
    }

    public final void LJJJJLL(String str) {
        this.searchRange$delegate.setValue(this, $$delegatedProperties[9], str);
    }

    public final void LJJJJZ(String str) {
        this.sortType$delegate.setValue(this, $$delegatedProperties[13], str);
    }

    public final void LJJJJZI(String str) {
        this.userAvatarShrink$delegate.setValue(this, $$delegatedProperties[10], str);
    }

    public final void LJJJLIIL(String str) {
        this.videoCoverShrink$delegate.setValue(this, $$delegatedProperties[5], str);
    }

    public final void LJJJLL(String str) {
        this.videoKeywordEmptyReason$delegate.setValue(this, $$delegatedProperties[17], str);
    }

    public final void LJJJLZIJ(boolean z) {
        this.videoTabWaterFall$delegate.setValue(this, $$delegatedProperties[18], Boolean.valueOf(z));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchCachalotVideoListRequest(String keyword) {
        super(keyword);
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        this.queryCorrectType$delegate = LIZLLL(num, "query_correct_type");
        this.needFilterSettings$delegate = LIZLLL(0, "need_filter_settings");
        this.isFilterSearch$delegate = LIZLLL(0, "is_filter_search");
        this.filterSelected$delegate = LIZLLL(null, "filter_selected");
        this.backtrace$delegate = LIZLLL(null, "backtrace");
        this.videoCoverShrink$delegate = LIZLLL(null, "video_cover_shrink");
        this.relatedSearchWordCount$delegate = LIZJ(0, "rs_word_count");
        this.publishTime$delegate = LIZLLL("0", "publish_time");
        this.debug$delegate = LIZJ(0, "debug");
        this.searchRange$delegate = LIZLLL("0", "search_range");
        this.userAvatarShrink$delegate = LIZLLL("", "user_avatar_shrink");
        this.enableHistory$delegate = LIZJ(Integer.valueOf(C2397761Imx.LIZIZ.hasViewHistoryPermission() ? 1 : 0), "enable_history");
        this.hotSearch$delegate = LIZJ(0, "hot_search");
        this.sortType$delegate = LIZLLL("0", "sort_type");
        this.filterDuration$delegate = LIZLLL(null, "filter_duration");
        this.locationPermission$delegate = LIZJ(Integer.valueOf(SimpleLocationHelper.Companion.isLocationEnabled() ? 1 : 0), "location_permission");
        this.bcmChain$delegate = LIZLLL(null, "bcm_chain");
        this.videoKeywordEmptyReason$delegate = LIZLLL(null, "video_keyword_empty_reason");
        this.videoTabWaterFall$delegate = LIZJ(Boolean.FALSE, "video_tab_waterfall");
        SearchVideoCachalotEnableAB searchVideoCachalotEnableAB = SearchVideoCachalotEnableAB.INSTANCE;
        this.hitCachalot$delegate = LIZLLL(searchVideoCachalotEnableAB.getCachalotType() <= 0 ? null : 1, "hit_cachalot");
        this.videoTabType$delegate = LIZLLL(searchVideoCachalotEnableAB.getCachalotType() == 2 ? "cachalot" : null, "video_tab_type");
        this.doubleColumnExperienceOptimize$delegate = LIZJ(Integer.valueOf(DoubleColumnExperienceOptimize.LIZ()), "double_column_experience_optimize");
    }
}
