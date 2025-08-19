package com.ss.android.ugc.aweme.global.config.settings.pojo;

import com.bytedance.ies.NullValueException;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes.dex */
public class UserAntiAddiction {

    @SerializedName("aweme_id")
    public String awemeId;

    @SerializedName("popup_text")
    public String popupText;

    public String getAwemeId() throws NullValueException {
        String str = this.awemeId;
        if (str != null) {
            return str;
        }
        throw new NullValueException();
    }

    public String getPopupText() throws NullValueException {
        String str = this.popupText;
        if (str != null) {
            return str;
        }
        throw new NullValueException();
    }
}
