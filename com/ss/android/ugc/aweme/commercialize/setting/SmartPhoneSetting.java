package com.ss.android.ugc.aweme.commercialize.setting;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes45.dex */
public final class SmartPhoneSetting implements Serializable {

    @SerializedName("ac_smart_phone_key")
    public final String acSmartPhoneKey;

    @SerializedName("se_smart_phone_key")
    public final String seSmartPhoneKey;

    public final String getAcSmartPhoneKey() {
        return this.acSmartPhoneKey;
    }

    public final String getSeSmartPhoneKey() {
        return this.seSmartPhoneKey;
    }
}
