package com.ss.android.ugc.aweme.search.op.standard;

import X.C1183900gnx;
import X.C1183910gny;
import X.C2397761Imx;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.discover.model.SearchAwemeFeedList;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchVideoCachalotEnableAB;
import com.ss.ugc.aweme.large_font_mode_api.service.ILargeFontModeService;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes20.dex */
public final class SearchVideoListRequest extends AbstractSearchRequest<SearchAwemeFeedList> {
    public static final /* synthetic */ KProperty<Object>[] LJIJ;
    public final C1183900gnx LIZLLL;
    public final C1183910gny LJ;
    public final C1183900gnx LJFF;
    public final C1183900gnx LJI;
    public final C1183900gnx LJII;
    public final C1183910gny LJIIIIZZ;
    public final C1183910gny LJIIIZ;
    public final C1183910gny LJIIJ;
    public final C1183910gny LJIIJJI;
    public final C1183910gny LJIIL;
    public final C1183910gny LJIILIIL;
    public final C1183910gny LJIILJJIL;
    public final C1183900gnx LJIILL;
    public final C1183900gnx LJIILLIIL;
    public final C1183910gny LJIIZILJ;

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(SearchVideoListRequest.class, "offset", "getOffset()I", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl);
        MutablePropertyReference1Impl mutablePropertyReference1Impl2 = new MutablePropertyReference1Impl(SearchVideoListRequest.class, "source", "getSource()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl2);
        MutablePropertyReference1Impl mutablePropertyReference1Impl3 = new MutablePropertyReference1Impl(SearchVideoListRequest.class, "fromUser", "getFromUser()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl3);
        MutablePropertyReference1Impl mutablePropertyReference1Impl4 = new MutablePropertyReference1Impl(SearchVideoListRequest.class, "hotSearch", "getHotSearch()I", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl4);
        MutablePropertyReference1Impl mutablePropertyReference1Impl5 = new MutablePropertyReference1Impl(SearchVideoListRequest.class, "correctType", "getCorrectType()I", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl5);
        MutablePropertyReference1Impl mutablePropertyReference1Impl6 = new MutablePropertyReference1Impl(SearchVideoListRequest.class, "isFilterSearch", "isFilterSearch()I", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl6);
        MutablePropertyReference1Impl mutablePropertyReference1Impl7 = new MutablePropertyReference1Impl(SearchVideoListRequest.class, "sortType", "getSortType()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl7);
        MutablePropertyReference1Impl mutablePropertyReference1Impl8 = new MutablePropertyReference1Impl(SearchVideoListRequest.class, "publishTime", "getPublishTime()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl8);
        MutablePropertyReference1Impl mutablePropertyReference1Impl9 = new MutablePropertyReference1Impl(SearchVideoListRequest.class, "searchRange", "getSearchRange()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl9);
        MutablePropertyReference1Impl mutablePropertyReference1Impl10 = new MutablePropertyReference1Impl(SearchVideoListRequest.class, "filterDuration", "getFilterDuration()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl10);
        MutablePropertyReference1Impl mutablePropertyReference1Impl11 = new MutablePropertyReference1Impl(SearchVideoListRequest.class, "backtrace", "getBacktrace()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl11);
        MutablePropertyReference1Impl mutablePropertyReference1Impl12 = new MutablePropertyReference1Impl(SearchVideoListRequest.class, "userAvatarShrink", "getUserAvatarShrink()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl12);
        MutablePropertyReference1Impl mutablePropertyReference1Impl13 = new MutablePropertyReference1Impl(SearchVideoListRequest.class, "videoCoverShrink", "getVideoCoverShrink()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl13);
        MutablePropertyReference1Impl mutablePropertyReference1Impl14 = new MutablePropertyReference1Impl(SearchVideoListRequest.class, "relatedSearchWordCount", "getRelatedSearchWordCount()I", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl14);
        MutablePropertyReference1Impl mutablePropertyReference1Impl15 = new MutablePropertyReference1Impl(SearchVideoListRequest.class, "locationPermission", "getLocationPermission()I", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl15);
        MutablePropertyReference1Impl mutablePropertyReference1Impl16 = new MutablePropertyReference1Impl(SearchVideoListRequest.class, "needFilterSettings", "getNeedFilterSettings()I", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl16);
        MutablePropertyReference1Impl mutablePropertyReference1Impl17 = new MutablePropertyReference1Impl(SearchVideoListRequest.class, "enableHistory", "getEnableHistory()I", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl17);
        MutablePropertyReference1Impl mutablePropertyReference1Impl18 = new MutablePropertyReference1Impl(SearchVideoListRequest.class, "debug", "getDebug()I", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl18);
        MutablePropertyReference1Impl mutablePropertyReference1Impl19 = new MutablePropertyReference1Impl(SearchVideoListRequest.class, "isLargeFontMode", "isLargeFontMode()I", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl19);
        MutablePropertyReference1Impl mutablePropertyReference1Impl20 = new MutablePropertyReference1Impl(SearchVideoListRequest.class, "bcmChain", "getBcmChain()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl20);
        MutablePropertyReference1Impl mutablePropertyReference1Impl21 = new MutablePropertyReference1Impl(SearchVideoListRequest.class, "hitCachalot", "getHitCachalot()Ljava/lang/Integer;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl21);
        MutablePropertyReference1Impl mutablePropertyReference1Impl22 = new MutablePropertyReference1Impl(SearchVideoListRequest.class, "videoTabType", "getVideoTabType()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl22);
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(SearchVideoListRequest.class, "searchReRankInfo", "getSearchReRankInfo()Ljava/lang/String;", 0);
        Reflection.property1(propertyReference1Impl);
        LJIJ = new KProperty[]{mutablePropertyReference1Impl, mutablePropertyReference1Impl2, mutablePropertyReference1Impl3, mutablePropertyReference1Impl4, mutablePropertyReference1Impl5, mutablePropertyReference1Impl6, mutablePropertyReference1Impl7, mutablePropertyReference1Impl8, mutablePropertyReference1Impl9, mutablePropertyReference1Impl10, mutablePropertyReference1Impl11, mutablePropertyReference1Impl12, mutablePropertyReference1Impl13, mutablePropertyReference1Impl14, mutablePropertyReference1Impl15, mutablePropertyReference1Impl16, mutablePropertyReference1Impl17, mutablePropertyReference1Impl18, mutablePropertyReference1Impl19, mutablePropertyReference1Impl20, mutablePropertyReference1Impl21, mutablePropertyReference1Impl22, propertyReference1Impl};
    }

    public final void LJJIL(int i) {
        this.LIZLLL.setValue(this, LJIJ[0], Integer.valueOf(i));
    }

    public SearchVideoListRequest(String str) {
        Integer num;
        super(str);
        int i = 0;
        this.LIZLLL = LIZJ(0, "offset");
        this.LJ = LIZLLL(null, "source");
        LIZLLL(null, "from_user");
        this.LJFF = LIZJ(0, "hot_search");
        this.LJI = LIZJ(0, "query_correct_type");
        this.LJII = LIZJ(0, "is_filter_search");
        this.LJIIIIZZ = LIZLLL("0", "sort_type");
        this.LJIIIZ = LIZLLL("0", "publish_time");
        this.LJIIJ = LIZLLL("0", "search_range");
        this.LJIIJJI = LIZLLL(null, "filter_duration");
        this.LJIIL = LIZLLL(null, "backtrace");
        this.LJIILIIL = LIZLLL("", "user_avatar_shrink");
        this.LJIILJJIL = LIZLLL("", "video_cover_shrink");
        this.LJIILL = LIZJ(0, "rs_word_count");
        LIZJ(Integer.valueOf(SimpleLocationHelper.Companion.isLocationEnabled() ? 1 : 0), "location_permission");
        this.LJIILLIIL = LIZJ(0, "need_filter_settings");
        LIZJ(Integer.valueOf(C2397761Imx.LIZIZ.hasViewHistoryPermission() ? 1 : 0), "enable_history");
        LIZJ(0, "debug");
        ILargeFontModeService iLargeFontModeServiceLIZ = LargeFontModeService.LIZ();
        if (iLargeFontModeServiceLIZ != null && iLargeFontModeServiceLIZ.isLargeFontMode()) {
            i = 1;
        }
        LIZJ(Integer.valueOf(i), "large_font_mode");
        this.LJIIZILJ = LIZLLL(null, "bcm_chain");
        SearchVideoCachalotEnableAB searchVideoCachalotEnableAB = SearchVideoCachalotEnableAB.INSTANCE;
        if (searchVideoCachalotEnableAB.getCachalotType() > 0) {
            num = 1;
        } else {
            num = null;
        }
        LIZLLL(num, "hit_cachalot");
        LIZLLL(searchVideoCachalotEnableAB.getCachalotType() == 1 ? LiveAudienceAvatarConfig.DEFAULT : null, "video_tab_type");
        LIZIZ(new ALambdaS857S0100000_26(this, 944));
        LJJII(UGCMonitor.TYPE_VIDEO);
    }
}
