package com.ss.android.ugc.aweme.im.business.chat.feature.b2c.reservation.net;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes38.dex */
public final class PhoneBody implements Serializable {

    @SerializedName("encrypted_phone")
    public String encryptedPhone;

    @SerializedName("masked_mobile_number")
    public String maskedPhone;

    @SerializedName("original_mobile_number")
    public String originalPhone;

    public final String getEncryptedPhone() {
        return this.encryptedPhone;
    }

    public final String getMaskedPhone() {
        return this.maskedPhone;
    }

    public final String getOriginalPhone() {
        return this.originalPhone;
    }

    public PhoneBody() {
        this(null, null, null);
    }

    public final void setEncryptedPhone(String str) {
        this.encryptedPhone = str;
    }

    public final void setMaskedPhone(String str) {
        this.maskedPhone = str;
    }

    public final void setOriginalPhone(String str) {
        this.originalPhone = str;
    }

    public PhoneBody(String str, String str2, String str3) {
        this.maskedPhone = str;
        this.originalPhone = str2;
        this.encryptedPhone = str3;
    }
}
