package com.ss.android.ugc.aweme.im.sdk.chat.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes29.dex */
public final class EncryptedVideoContent implements Serializable {

    @SerializedName("caption_status")
    public int captionStatus;

    @SerializedName("is_new_encrypt")
    public Integer isNewEncrypt;

    @SerializedName("skey")
    public String secretKey;

    @SerializedName("md5")
    public String sourceMD5;

    @SerializedName("tkey")
    public String tosKey;

    @SerializedName("vid")
    public String vid;

    public final int getCaptionStatus() {
        return this.captionStatus;
    }

    public final String getSecretKey() {
        return this.secretKey;
    }

    public final String getSourceMD5() {
        return this.sourceMD5;
    }

    public final String getTosKey() {
        return this.tosKey;
    }

    public final String getVid() {
        return this.vid;
    }

    public final Integer isNewEncrypt() {
        return this.isNewEncrypt;
    }

    public final void setCaptionStatus(int i) {
        this.captionStatus = i;
    }

    public final void setNewEncrypt(Integer num) {
        this.isNewEncrypt = num;
    }

    public final void setSecretKey(String str) {
        this.secretKey = str;
    }

    public final void setSourceMD5(String str) {
        this.sourceMD5 = str;
    }

    public final void setTosKey(String str) {
        this.tosKey = str;
    }

    public final void setVid(String str) {
        this.vid = str;
    }
}
