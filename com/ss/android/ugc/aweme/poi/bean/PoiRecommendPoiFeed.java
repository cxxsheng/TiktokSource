package com.ss.android.ugc.aweme.poi.bean;

import com.ss.android.ugc.aweme.newfollow.model.BaseFlowFeed;
import com.ss.android.ugc.aweme.poi.model.PoiRecommendPoiList;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes50.dex */
public final class PoiRecommendPoiFeed extends BaseFlowFeed implements Serializable {
    public boolean hideDivider;
    public boolean hideTopDivider;
    public final PoiRecommendPoiList recommendPoi;
    public final Integer recommendType;
    public static final Companion Companion = new Companion();
    public static final int TYPE_NEARBY = 1;
    public static final int TYPE_EXPLORE = 2;
    public static final int TYPE_FOOD = 3;
    public static final int TYPE_SCENE = 4;
    public static final int TYPE_HOTEL = 5;

    @Override // com.ss.android.ugc.aweme.newfollow.model.BaseFlowFeed
    public int getFeedType() {
        return 65451;
    }

    @Override // com.ss.android.ugc.aweme.newfollow.model.BaseFlowFeed
    public void setFeedType(int i) {
    }

    public static final class Companion implements Serializable {
        public final int getTYPE_EXPLORE() {
            return PoiRecommendPoiFeed.TYPE_EXPLORE;
        }

        public final int getTYPE_FOOD() {
            return PoiRecommendPoiFeed.TYPE_FOOD;
        }

        public final int getTYPE_HOTEL() {
            return PoiRecommendPoiFeed.TYPE_HOTEL;
        }

        public final int getTYPE_NEARBY() {
            return PoiRecommendPoiFeed.TYPE_NEARBY;
        }

        public final int getTYPE_SCENE() {
            return PoiRecommendPoiFeed.TYPE_SCENE;
        }
    }

    public final boolean getHideDivider() {
        return this.hideDivider;
    }

    public final boolean getHideTopDivider() {
        return this.hideTopDivider;
    }

    public final Integer getRecommendType() {
        return this.recommendType;
    }

    public final void setHideDivider(boolean z) {
        this.hideDivider = z;
    }

    public final void setHideTopDivider(boolean z) {
        this.hideTopDivider = z;
    }

    public PoiRecommendPoiFeed(Integer recommendType, PoiRecommendPoiList recommendPoi) {
        Intrinsics.checkNotNullParameter(recommendType, "recommendType");
        Intrinsics.checkNotNullParameter(recommendPoi, "recommendPoi");
        this.recommendType = recommendType;
        this.recommendPoi = recommendPoi;
        this.hideTopDivider = true;
    }
}
