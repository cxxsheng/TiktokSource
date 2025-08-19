package com.ss.android.ugc.aweme.commerce.sdk.videoexpandcontent.videodoublefeeddetail.model;

import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ec.model.response.anchorv3.CategoryInfo;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes46.dex */
public final class TrendCardWrapper implements Serializable {

    @SerializedName("background_url")
    public final ECUrlModel backgroundImage;

    @SerializedName("btn")
    public final ButtonStruct btn;

    @SerializedName("category_info")
    public final CategoryInfo categoryInfo;

    @SerializedName("desc")
    public final String desc;

    @SerializedName("desc_color")
    public final String descColor;

    @SerializedName("icon")
    public final ECUrlModel icon;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String title;

    @SerializedName("trends")
    public final List<TrendCardStruct> trendList = new ArrayList();

    public final ECUrlModel getBackgroundImage() {
        return this.backgroundImage;
    }

    public final ButtonStruct getBtn() {
        return this.btn;
    }

    public final CategoryInfo getCategoryInfo() {
        return this.categoryInfo;
    }

    public final String getDesc() {
        return this.desc;
    }

    public final String getDescColor() {
        return this.descColor;
    }

    public final ECUrlModel getIcon() {
        return this.icon;
    }

    public final String getTitle() {
        return this.title;
    }

    public final List<TrendCardStruct> getTrendList() {
        return this.trendList;
    }
}
