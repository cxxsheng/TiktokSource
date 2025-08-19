package com.ss.android.ugc.aweme.global.config.settings.pojo;

import com.bytedance.ies.NullValueException;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes.dex */
public class ShareChannelSettings {

    @SerializedName("id")
    public String id;

    public String getId() throws NullValueException {
        String str = this.id;
        if (str != null) {
            return str;
        }
        throw new NullValueException();
    }
}
