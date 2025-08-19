package com.ss.android.ugc.aweme.im.business.huolongguo;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* loaded from: classes.dex */
public final class HuolongguoTaskListApi$ActionBarStaticDataEntry {

    @SerializedName("btn_id")
    public final String btnId;

    @SerializedName("force_show_on_valid")
    public final Boolean forceShowOnValid;

    @SerializedName("icon")
    public final String icon;

    @SerializedName("icon_unreward")
    public final String iconUnreward;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String title;

    @SerializedName("title_unreward")
    public final String titleUnReward;

    public final String getBtnId() {
        return this.btnId;
    }

    public final Boolean getForceShowOnValid() {
        return this.forceShowOnValid;
    }

    public final String getIcon() {
        return this.icon;
    }

    public final String getIconUnreward() {
        return this.iconUnreward;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getTitleUnReward() {
        return this.titleUnReward;
    }

    public String toString() {
        return FormatExtensionKtKt.toJSONString(this);
    }
}
