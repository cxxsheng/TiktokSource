package com.ss.android.ugc.aweme.discover.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes15.dex */
public class SearchCommodity implements Serializable {
    public static final long serialVersionUID = 1;

    @SerializedName("aweme_info")
    public Aweme aweme;
    public SearchCommodityAwemeExtra awemeExtra;

    @SerializedName("goods_info")
    public Commodity commodity;

    @SerializedName("position")
    public List<Position> positions;

    public Aweme getAweme() {
        return this.aweme;
    }

    public SearchCommodityAwemeExtra getAwemeExtra() {
        return this.awemeExtra;
    }

    public Commodity getCommodity() {
        return this.commodity;
    }

    public List<Position> getPositions() {
        return this.positions;
    }

    public int hashCode() {
        return this.commodity.hashCode();
    }

    public void setAweme(Aweme aweme) {
        this.aweme = aweme;
    }

    public void setAwemeExtra(SearchCommodityAwemeExtra searchCommodityAwemeExtra) {
        this.awemeExtra = searchCommodityAwemeExtra;
    }

    public void setCommodity(Commodity commodity) {
        this.commodity = commodity;
    }

    public void setPositions(List<Position> list) {
        this.positions = list;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SearchCommodity)) {
            return false;
        }
        SearchCommodity searchCommodity = (SearchCommodity) obj;
        Aweme aweme = this.aweme;
        if (aweme != null) {
            return aweme.equals(searchCommodity.aweme);
        }
        Commodity commodity = this.commodity;
        if (commodity == null) {
            return false;
        }
        return commodity.equals(searchCommodity.commodity);
    }
}
