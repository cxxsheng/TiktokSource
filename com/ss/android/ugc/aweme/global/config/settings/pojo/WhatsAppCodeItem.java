package com.ss.android.ugc.aweme.global.config.settings.pojo;

import com.bytedance.ies.NullValueException;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes.dex */
public class WhatsAppCodeItem {

    @SerializedName("calling_code")
    public String callingCode;

    @SerializedName("whatsapp_first")
    public Boolean whatsappFirst;

    public String getCallingCode() throws NullValueException {
        String str = this.callingCode;
        if (str != null) {
            return str;
        }
        throw new NullValueException();
    }

    public Boolean getWhatsappFirst() throws NullValueException {
        Boolean bool = this.whatsappFirst;
        if (bool != null) {
            return bool;
        }
        throw new NullValueException();
    }
}
