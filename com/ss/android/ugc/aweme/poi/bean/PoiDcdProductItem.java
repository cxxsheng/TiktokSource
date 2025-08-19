package com.ss.android.ugc.aweme.poi.bean;

import com.ss.android.ugc.aweme.newfollow.model.BaseFlowFeed;
import com.ss.android.ugc.aweme.poi.model.PoiProductInfo;
import java.io.Serializable;

/* loaded from: classes38.dex */
public class PoiDcdProductItem extends BaseFlowFeed implements Serializable {
    public String poiId;
    public PoiProductInfo productInfo;

    @Override // com.ss.android.ugc.aweme.newfollow.model.BaseFlowFeed
    public int getFeedType() {
        return 65448;
    }

    @Override // com.ss.android.ugc.aweme.newfollow.model.BaseFlowFeed
    public void setFeedType(int i) {
    }

    public String getSpSource() {
        PoiProductInfo poiProductInfo = this.productInfo;
        if (poiProductInfo == null) {
            return "";
        }
        return poiProductInfo.supplierSource;
    }

    public PoiDcdProductItem(PoiProductInfo poiProductInfo, String str) {
        this.productInfo = poiProductInfo;
        this.poiId = str;
    }
}
