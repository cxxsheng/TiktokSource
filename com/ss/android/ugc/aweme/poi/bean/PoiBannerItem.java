package com.ss.android.ugc.aweme.poi.bean;

import com.ss.android.ugc.aweme.newfollow.model.BaseFlowFeed;
import com.ss.android.ugc.aweme.poi.model.feed.PoiClassRankBannerStruct;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes2.dex */
public class PoiBannerItem extends BaseFlowFeed implements Serializable {
    public List<PoiClassRankBannerStruct> poiClassRankBannerStructList;
    public String poiId;

    @Override // com.ss.android.ugc.aweme.newfollow.model.BaseFlowFeed
    public int getFeedType() {
        return 65449;
    }

    @Override // com.ss.android.ugc.aweme.newfollow.model.BaseFlowFeed
    public void setFeedType(int i) {
    }

    public List<PoiClassRankBannerStruct> getBanners() {
        return this.poiClassRankBannerStructList;
    }

    public String getPoiId() {
        return this.poiId;
    }

    public int size() {
        List<PoiClassRankBannerStruct> list = this.poiClassRankBannerStructList;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    public PoiBannerItem setPoiId(String str) {
        this.poiId = str;
        return this;
    }

    public PoiBannerItem(List<PoiClassRankBannerStruct> list) {
        this.poiClassRankBannerStructList = list;
    }
}
