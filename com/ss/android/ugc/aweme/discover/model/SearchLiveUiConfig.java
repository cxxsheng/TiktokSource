package com.ss.android.ugc.aweme.discover.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes15.dex */
public final class SearchLiveUiConfig implements Serializable {

    @SerializedName("commodity_style_version")
    public Integer commodityStyleVersion;

    @SerializedName("show_follow_icon")
    public Boolean showFollowIcon;

    public final Integer getCommodityStyleVersion() {
        return this.commodityStyleVersion;
    }

    public final Boolean getShowFollowIcon() {
        return this.showFollowIcon;
    }

    public final void setCommodityStyleVersion(Integer num) {
        this.commodityStyleVersion = num;
    }

    public final void setShowFollowIcon(Boolean bool) {
        this.showFollowIcon = bool;
    }
}
