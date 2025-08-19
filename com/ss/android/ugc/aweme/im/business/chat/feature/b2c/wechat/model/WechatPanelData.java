package com.ss.android.ugc.aweme.im.business.chat.feature.b2c.wechat.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes45.dex */
public final class WechatPanelData implements Serializable {

    @SerializedName("card_avatar_url")
    public String cardAvatarUrl;

    @SerializedName("card_bottom_icon_url")
    public String cardBottomIconUrl;

    @SerializedName("card_bottom_text")
    public String cardBottomText;

    @SerializedName("card_company_name")
    public String cardCompanyName;

    @SerializedName("card_staff_name")
    public String cardStaffName;

    @SerializedName("panel_button_text")
    public String panelButtonText;

    @SerializedName("panel_sub_title")
    public String panelSubTitle;

    @SerializedName("panel_title")
    public String panelTitle;

    public final String getCardAvatarUrl() {
        return this.cardAvatarUrl;
    }

    public final String getCardBottomIconUrl() {
        return this.cardBottomIconUrl;
    }

    public final String getCardBottomText() {
        return this.cardBottomText;
    }

    public final String getCardCompanyName() {
        return this.cardCompanyName;
    }

    public final String getCardStaffName() {
        return this.cardStaffName;
    }

    public final String getPanelButtonText() {
        return this.panelButtonText;
    }

    public final String getPanelSubTitle() {
        return this.panelSubTitle;
    }

    public final String getPanelTitle() {
        return this.panelTitle;
    }

    public final void setCardAvatarUrl(String str) {
        this.cardAvatarUrl = str;
    }

    public final void setCardBottomIconUrl(String str) {
        this.cardBottomIconUrl = str;
    }

    public final void setCardBottomText(String str) {
        this.cardBottomText = str;
    }

    public final void setCardCompanyName(String str) {
        this.cardCompanyName = str;
    }

    public final void setCardStaffName(String str) {
        this.cardStaffName = str;
    }

    public final void setPanelButtonText(String str) {
        this.panelButtonText = str;
    }

    public final void setPanelSubTitle(String str) {
        this.panelSubTitle = str;
    }

    public final void setPanelTitle(String str) {
        this.panelTitle = str;
    }
}
