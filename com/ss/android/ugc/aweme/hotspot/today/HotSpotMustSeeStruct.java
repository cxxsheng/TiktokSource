package com.ss.android.ugc.aweme.hotspot.today;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.discover.model.IntervenedItemInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.io.Serializable;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public final class HotSpotMustSeeStruct extends BaseResponse implements Serializable {

    @SerializedName("aweme_list")
    public List<? extends Aweme> awemeList;

    @SerializedName("extra_info")
    public HotSpotExtra hotspotExtra;

    @SerializedName("intervened_info")
    public Map<String, IntervenedItemInfo> intervenedInfo;

    @SerializedName("has_more")
    public Boolean hasMore = Boolean.FALSE;

    @SerializedName("total")
    public Integer total = 0;

    @SerializedName("cursor")
    public Integer cursor = 0;

    public final List<Aweme> getAwemeList() {
        return this.awemeList;
    }

    public final Integer getCursor() {
        return this.cursor;
    }

    public final Boolean getHasMore() {
        return this.hasMore;
    }

    public final HotSpotExtra getHotspotExtra() {
        return this.hotspotExtra;
    }

    public final Map<String, IntervenedItemInfo> getIntervenedInfo() {
        return this.intervenedInfo;
    }

    public final Integer getTotal() {
        return this.total;
    }

    public final void setAwemeList(List<? extends Aweme> list) {
        this.awemeList = list;
    }

    public final void setCursor(Integer num) {
        this.cursor = num;
    }

    public final void setHasMore(Boolean bool) {
        this.hasMore = bool;
    }

    public final void setHotspotExtra(HotSpotExtra hotSpotExtra) {
        this.hotspotExtra = hotSpotExtra;
    }

    public final void setIntervenedInfo(Map<String, IntervenedItemInfo> map) {
        this.intervenedInfo = map;
    }

    public final void setTotal(Integer num) {
        this.total = num;
    }
}
