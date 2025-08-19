package com.ss.android.ugc.gamora.editor.effectsticker.business;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.sticker.panel.guide.ExtraParams;

/* loaded from: classes49.dex */
public class EditInteractExtra {

    @SerializedName("clickable_open_url")
    public String clickableOpenUrl;

    @SerializedName("clickable_web_url")
    public String clickableWebUrl;

    @SerializedName("interaction_type")
    public int interactionType;

    @SerializedName("prop_offline_toast")
    public String offlineToast;

    @SerializedName("interaction_icon")
    public String popIcon;

    @SerializedName("interaction_text")
    public String popText;

    @SerializedName("interaction_url")
    public String schemeUrl;

    @SerializedName("sticker_id")
    public String stickerId;

    public String getStickerId() {
        return this.stickerId;
    }

    public ExtraParams toExtraParams() {
        ExtraParams extraParams = new ExtraParams();
        extraParams.setInteractionIcon(this.popIcon);
        extraParams.setInteractionText(this.popText);
        extraParams.setInteractionType(this.interactionType);
        extraParams.setInteractionUrl(this.schemeUrl);
        extraParams.setClickableOpenUrl(this.clickableOpenUrl);
        extraParams.setClickableWebUrl(this.clickableWebUrl);
        extraParams.setOfflineToast(this.offlineToast);
        return extraParams;
    }

    public void setStickerId(String str) {
        this.stickerId = str;
    }

    public void formatFromExtraParams(ExtraParams extraParams, String str) {
        if (extraParams != null) {
            this.stickerId = str;
            this.interactionType = extraParams.getInteractionType();
            this.popIcon = extraParams.getInteractionIcon();
            this.popText = extraParams.getInteractionText();
            this.schemeUrl = extraParams.getInteractionUrl();
            this.clickableOpenUrl = extraParams.getClickableOpenUrl();
            this.clickableWebUrl = extraParams.getClickableWebUrl();
            this.offlineToast = extraParams.getOfflineToast();
        }
    }
}
