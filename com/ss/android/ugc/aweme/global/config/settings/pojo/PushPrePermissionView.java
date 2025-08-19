package com.ss.android.ugc.aweme.global.config.settings.pojo;

import com.bytedance.ies.NullValueException;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes33.dex */
public class PushPrePermissionView {

    @SerializedName("toast_text")
    public String toastText;

    @SerializedName("toast_title")
    public String toastTitle;

    public String getToastText() throws NullValueException {
        String str = this.toastText;
        if (str != null) {
            return str;
        }
        throw new NullValueException();
    }

    public String getToastTitle() throws NullValueException {
        String str = this.toastTitle;
        if (str != null) {
            return str;
        }
        throw new NullValueException();
    }
}
