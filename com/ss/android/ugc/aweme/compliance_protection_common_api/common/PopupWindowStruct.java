package com.ss.android.ugc.aweme.compliance_protection_common_api.common;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes22.dex */
public final class PopupWindowStruct implements Serializable {

    @SerializedName("auto_close_config")
    public final AutoCloseConfig autoCloseConfig;

    @SerializedName("contents_opt")
    public final OptWindowConfigs optWindowConfigs;

    @SerializedName("popup_time")
    public final PopupTimeConfig popupTimeConfig;

    @SerializedName("window_type")
    public final int windowType;

    @SerializedName("target")
    public final int target = 1;

    @SerializedName("image")
    public final ImageInfoStruct imageInfo = new ImageInfoStruct();

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public final ContentStruct content = new ContentStruct();

    @SerializedName("contents")
    public final List<ContentStruct> contentList = new ArrayList();

    @SerializedName("btn_type")
    public final int buttonType = 1;

    @SerializedName("title_image")
    public final String titleImageUrl = "";

    @SerializedName("content_position")
    public final int contentPosition = 2;

    @SerializedName("window_visual_style")
    public final WindowVisualStyleType style = new WindowVisualStyleType();

    @SerializedName("enter_text")
    public final String enterText = "";

    @SerializedName("exit_text")
    public final String exitText = "";

    @SerializedName("promotion_text")
    public final String promotionText = "";

    @SerializedName("content_list_color")
    public final String listColor = "";

    @SerializedName("config_id")
    public final String uiid = "";

    public final AutoCloseConfig getAutoCloseConfig() {
        return this.autoCloseConfig;
    }

    public final int getButtonType() {
        return this.buttonType;
    }

    public final ContentStruct getContent() {
        return this.content;
    }

    public final List<ContentStruct> getContentList() {
        return this.contentList;
    }

    public final int getContentPosition() {
        return this.contentPosition;
    }

    public final String getEnterText() {
        return this.enterText;
    }

    public final String getExitText() {
        return this.exitText;
    }

    public final ImageInfoStruct getImageInfo() {
        return this.imageInfo;
    }

    public final String getListColor() {
        return this.listColor;
    }

    public final OptWindowConfigs getOptWindowConfigs() {
        return this.optWindowConfigs;
    }

    public final PopupTimeConfig getPopupTimeConfig() {
        return this.popupTimeConfig;
    }

    public final String getPromotionText() {
        return this.promotionText;
    }

    public final WindowVisualStyleType getStyle() {
        return this.style;
    }

    public final int getTarget() {
        return this.target;
    }

    public final String getTitleImageUrl() {
        return this.titleImageUrl;
    }

    public final String getUiid() {
        return this.uiid;
    }

    public final int getWindowType() {
        return this.windowType;
    }
}
