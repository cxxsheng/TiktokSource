package com.ss.android.ugc.aweme.im.sdk.chat.model;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* loaded from: classes29.dex */
public final class FlamePetSynopsisContent extends BaseContent {

    @SerializedName("pet_id")
    public int petId;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title = "";

    @SerializedName("title_receiver")
    public String titleReceiver = "";

    @SerializedName("sub_title")
    public String subTitle = "";

    @SerializedName("head_url")
    public String headUrl = "";

    public final String getHeadUrl() {
        return this.headUrl;
    }

    public final int getPetId() {
        return this.petId;
    }

    public final String getSubTitle() {
        return this.subTitle;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getTitleReceiver() {
        return this.titleReceiver;
    }

    public final void setHeadUrl(String str) {
        this.headUrl = str;
    }

    public final void setPetId(int i) {
        this.petId = i;
    }

    public final void setSubTitle(String str) {
        this.subTitle = str;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    public final void setTitleReceiver(String str) {
        this.titleReceiver = str;
    }
}
