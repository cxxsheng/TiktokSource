package com.ss.android.ugc.aweme.recuser.core.api.resp;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;

/* loaded from: classes33.dex */
public final class RecommendCampaignBanner implements Serializable {

    @SerializedName("activity_type")
    public final String activityType;

    @SerializedName("activity_version")
    public final String activityVersion;

    @SerializedName("icon")
    public final String iconUrl;

    @SerializedName("main_btn_text")
    public final String mainBtnText;

    @SerializedName("exit_impr_not_click_days")
    public final int maxImprDays = 7;

    @SerializedName("remove_btn_text")
    public final String removeBtnText;

    @SerializedName("schema")
    public final String schema;

    @SerializedName("subtitle")
    public final String subtitle;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String title;

    public final String getActivityType() {
        return this.activityType;
    }

    public final String getActivityVersion() {
        return this.activityVersion;
    }

    public final String getIconUrl() {
        return this.iconUrl;
    }

    public final String getMainBtnText() {
        return this.mainBtnText;
    }

    public final int getMaxImprDays() {
        return this.maxImprDays;
    }

    public final String getRemoveBtnText() {
        return this.removeBtnText;
    }

    public final String getSchema() {
        return this.schema;
    }

    public final String getSubtitle() {
        return this.subtitle;
    }

    public final String getTitle() {
        return this.title;
    }
}
