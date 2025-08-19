package com.ss.android.ugc.aweme.discover.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;

/* loaded from: classes45.dex */
public final class SearchMusicHeaderInfoItem implements Serializable {

    @SerializedName("icon_dark_url")
    public UrlModel iconDarkUrl;

    @SerializedName("icon_light_url")
    public UrlModel iconLightUrl;

    @SerializedName("is_selected")
    public Integer isSelected;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title;

    public final UrlModel getIconDarkUrl() {
        return this.iconDarkUrl;
    }

    public final UrlModel getIconLightUrl() {
        return this.iconLightUrl;
    }

    public final String getTitle() {
        return this.title;
    }

    public final Integer isSelected() {
        return this.isSelected;
    }

    public final SearchMusicHeaderInfoItem copy() {
        SearchMusicHeaderInfoItem searchMusicHeaderInfoItem = new SearchMusicHeaderInfoItem();
        searchMusicHeaderInfoItem.title = this.title;
        searchMusicHeaderInfoItem.isSelected = this.isSelected;
        searchMusicHeaderInfoItem.iconLightUrl = this.iconLightUrl;
        searchMusicHeaderInfoItem.iconDarkUrl = this.iconDarkUrl;
        return searchMusicHeaderInfoItem;
    }

    public final void setIconDarkUrl(UrlModel urlModel) {
        this.iconDarkUrl = urlModel;
    }

    public final void setIconLightUrl(UrlModel urlModel) {
        this.iconLightUrl = urlModel;
    }

    public final void setSelected(Integer num) {
        this.isSelected = num;
    }

    public final void setTitle(String str) {
        this.title = str;
    }
}
