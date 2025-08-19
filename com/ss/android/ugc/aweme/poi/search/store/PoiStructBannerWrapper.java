package com.ss.android.ugc.aweme.poi.search.store;

import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import com.ss.android.ugc.aweme.poi.model.feed.PoiClassRankBannerStruct;

/* loaded from: classes38.dex */
public final class PoiStructBannerWrapper extends PoiStruct {
    public final PoiClassRankBannerStruct poiSearchBannerStruct;

    public final PoiClassRankBannerStruct getPoiSearchBannerStruct() {
        return this.poiSearchBannerStruct;
    }

    public PoiStructBannerWrapper() {
        this(null);
    }

    public PoiStructBannerWrapper(PoiClassRankBannerStruct poiClassRankBannerStruct) {
        this.poiSearchBannerStruct = poiClassRankBannerStruct;
    }
}
