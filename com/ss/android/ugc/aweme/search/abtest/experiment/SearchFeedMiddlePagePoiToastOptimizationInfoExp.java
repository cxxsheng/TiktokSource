package com.ss.android.ugc.aweme.search.abtest.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.google.gson.annotations.SerializedName;
import com.vivo.push.BuildConfig;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;

@ABKey("search_feed_middle_page_poi_toast_optimization_info")
/* loaded from: classes20.dex */
public final class SearchFeedMiddlePagePoiToastOptimizationInfoExp {
    public static final SearchFeedMiddlePagePoiToastOptimizationInfoExp INSTANCE = new SearchFeedMiddlePagePoiToastOptimizationInfoExp();

    @Group(isDefault = true, value = "线上对照")
    public static final PoiToastExpConfig LIZ = new PoiToastExpConfig();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(BuildConfig.VERSION_CODE));

    public static final class PoiToastExpConfig {

        @SerializedName("enable")
        public boolean LIZ;

        @SerializedName("last_locate_succeed_to_fetch_poi_toast_interval")
        public int LIZIZ;

        @SerializedName("feed_middle_page_disappear_fetch_poi_toast_interval")
        public int LIZJ;

        @SerializedName("feed_middle_page_appear_fetch_poi_toast_interval")
        public int LIZLLL;

        @SerializedName("feed_middle_page_poi_toast_valid_interval")
        public int LJ;

        public final boolean getEnable() {
            return this.LIZ;
        }

        public final int getFeedMiddlePageAppearFetchPoiToastInterval() {
            return this.LIZLLL;
        }

        public final int getFeedMiddlePageDisappearFetchPoiToastInterval() {
            return this.LIZJ;
        }

        public final int getFeedMiddlePagePoiToastValidInterval() {
            return this.LJ;
        }

        public final int getLastLocateSucceedToFetchPoiToastInterval() {
            return this.LIZIZ;
        }
    }

    public final PoiToastExpConfig getConfig() {
        return (PoiToastExpConfig) LIZIZ.getValue();
    }
}
