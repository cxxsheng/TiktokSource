package com.ss.android.ugc.aweme.discover.alading;

import X.C960560azj;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;

/* loaded from: classes17.dex */
public final class VsUserInfo implements Serializable {
    public static final C960560azj Companion = new Object() { // from class: X.0azj
    };

    @SerializedName("arrow_label")
    public String arrowLabel;

    @SerializedName("avatar_thumb")
    public UrlModel avatarThumb;

    @SerializedName("cert_label")
    public String certLabel;

    @SerializedName("cert_type")
    public int certType = -1;

    @SerializedName("link_to")
    public String linkTo;

    @SerializedName("nickname")
    public String nickName;

    @SerializedName("sec_uid")
    public String secUid;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title;

    @SerializedName("uid")
    public String uid;

    public final String getArrowLabel() {
        return this.arrowLabel;
    }

    public final UrlModel getAvatarThumb() {
        return this.avatarThumb;
    }

    public final String getCertLabel() {
        return this.certLabel;
    }

    public final int getCertType() {
        return this.certType;
    }

    public final String getLinkTo() {
        return this.linkTo;
    }

    public final String getNickName() {
        return this.nickName;
    }

    public final String getSecUid() {
        return this.secUid;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getUid() {
        return this.uid;
    }

    public final void setArrowLabel(String str) {
        this.arrowLabel = str;
    }

    public final void setAvatarThumb(UrlModel urlModel) {
        this.avatarThumb = urlModel;
    }

    public final void setCertLabel(String str) {
        this.certLabel = str;
    }

    public final void setCertType(int i) {
        this.certType = i;
    }

    public final void setLinkTo(String str) {
        this.linkTo = str;
    }

    public final void setNickName(String str) {
        this.nickName = str;
    }

    public final void setSecUid(String str) {
        this.secUid = str;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    public final void setUid(String str) {
        this.uid = str;
    }
}
