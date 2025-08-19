package com.ss.android.ugc.aweme.im.sdk.chat.messagecard.birthdaywishes;

import X.C2245541Co1;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.innerpush.api.banner.BannerInfo;
import com.ss.android.ugc.aweme.innerpush.api.model.InnerPushMessage;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* loaded from: classes44.dex */
public final class BirthDayWishPushContent extends BannerInfo {
    public static final C2245541Co1 Companion = new Object() { // from class: X.1Co1
    };
    public transient IMUser a;
    public transient InnerPushMessage b;

    @SerializedName("sec_uid")
    public String fromSecUid = "";

    @SerializedName("image_url")
    public String imageUrl = "";

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title = "";

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public String content = "";

    @SerializedName("ext_image_url")
    public String birthdayUrl = "";

    @SerializedName("ext_button_text")
    public String extButtonText = "";

    @SerializedName("ext_tag")
    public String relationTag = "";

    public final String getBirthdayUrl() {
        return this.birthdayUrl;
    }

    public final String getContent() {
        return this.content;
    }

    public final String getExtButtonText() {
        return this.extButtonText;
    }

    public final String getFromSecUid() {
        return this.fromSecUid;
    }

    public final String getImageUrl() {
        return this.imageUrl;
    }

    public final InnerPushMessage getInnerPushMessage() {
        return this.b;
    }

    public final String getRelationTag() {
        return this.relationTag;
    }

    public final String getTitle() {
        return this.title;
    }

    public final IMUser getUser() {
        return this.a;
    }

    public final void setBirthdayUrl(String str) {
        this.birthdayUrl = str;
    }

    public final void setContent(String str) {
        this.content = str;
    }

    public final void setExtButtonText(String str) {
        this.extButtonText = str;
    }

    public final void setFromSecUid(String str) {
        this.fromSecUid = str;
    }

    public final void setImageUrl(String str) {
        this.imageUrl = str;
    }

    public final void setInnerPushMessage(InnerPushMessage innerPushMessage) {
        this.b = innerPushMessage;
    }

    public final void setRelationTag(String str) {
        this.relationTag = str;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    public final void setUser(IMUser iMUser) {
        this.a = iMUser;
    }
}
