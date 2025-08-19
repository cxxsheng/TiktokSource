package com.ss.android.ugc.aweme.global.config.settings.pojo;

import com.bytedance.ies.NullValueException;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes.dex */
public class Sp {

    @SerializedName("estr")
    public String estr;

    public String getEstr() throws NullValueException {
        String str = this.estr;
        if (str != null) {
            return str;
        }
        throw new NullValueException();
    }
}
