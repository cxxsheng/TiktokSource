package com.ss.android.ugc.aweme.flashmob;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* loaded from: classes16.dex */
public final class FlashMobHotButtonStyle {

    @SerializedName("icon_color")
    public final String iconColor = "#161823";

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String title = "挑战榜";

    @SerializedName("title_color")
    public final String titleColor = "#161823";

    @SerializedName("bg_color")
    public final String bgColor = "#1AFE2C55";

    public final String getBgColor() {
        return this.bgColor;
    }

    public final String getIconColor() {
        return this.iconColor;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getTitleColor() {
        return this.titleColor;
    }
}
