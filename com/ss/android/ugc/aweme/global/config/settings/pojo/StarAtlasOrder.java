package com.ss.android.ugc.aweme.global.config.settings.pojo;

import com.bytedance.ies.NullValueException;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes22.dex */
public class StarAtlasOrder {

    @SerializedName("publish")
    public String publish;

    public String getPublish() throws NullValueException {
        String str = this.publish;
        if (str != null) {
            return str;
        }
        throw new NullValueException();
    }
}
