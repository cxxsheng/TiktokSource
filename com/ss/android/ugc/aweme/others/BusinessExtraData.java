package com.ss.android.ugc.aweme.others;

import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes28.dex */
public class BusinessExtraData {

    @SerializedName("clickable_open_url")
    public String clickableOpenUrl;

    @SerializedName("clickable_web_url")
    public String clickableWebUrl;

    @SerializedName("interaction_type")
    public int interactionType;

    @SerializedName("interaction_url")
    public String interactionUrl;

    @SerializedName("prop_offline_toast")
    public String offlineToast;

    @SerializedName("interaction_icon")
    public String popIcon;

    @SerializedName("interaction_text")
    public String popText;

    @SerializedName("sticker_id")
    public String stickerId;

    public String getClickableOpenUrl() {
        return this.clickableOpenUrl;
    }

    public String getClickableWebUrl() {
        return this.clickableWebUrl;
    }

    public int getInteractionType() {
        return this.interactionType;
    }

    public String getInteractionUrl() {
        return this.interactionUrl;
    }

    public String getOfflineToast() {
        return this.offlineToast;
    }

    public String getPopIcon() {
        return this.popIcon;
    }

    public String getPopText() {
        return this.popText;
    }

    public String getStickerId() {
        return this.stickerId;
    }

    public String getSchemaUrlOpenFirst() {
        if (!TextUtils.isEmpty(this.clickableOpenUrl)) {
            return this.clickableOpenUrl;
        }
        if (!TextUtils.isEmpty(this.clickableWebUrl)) {
            return this.clickableWebUrl;
        }
        return this.interactionUrl;
    }

    public String getSchemaUrlWebFirst() {
        if (!TextUtils.isEmpty(this.clickableWebUrl)) {
            return this.clickableWebUrl;
        }
        if (!TextUtils.isEmpty(this.clickableOpenUrl)) {
            return this.clickableOpenUrl;
        }
        return this.interactionUrl;
    }

    public void setClickableOpenUrl(String str) {
        this.clickableOpenUrl = str;
    }

    public void setClickableWebUrl(String str) {
        this.clickableWebUrl = str;
    }

    public void setInteractionType(int i) {
        this.interactionType = i;
    }

    public void setInteractionUrl(String str) {
        this.interactionUrl = str;
    }

    public void setOfflineToast(String str) {
        this.offlineToast = str;
    }

    public void setPopIcon(String str) {
        this.popIcon = str;
    }

    public void setPopText(String str) {
        this.popText = str;
    }

    public void setStickerId(String str) {
        this.stickerId = str;
    }
}
