package com.ss.android.ugc.aweme.global.config.settings.pojo;

import com.bytedance.ies.NullValueException;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes17.dex */
public class LinkPlan {

    @SerializedName("info")
    public String info;

    @SerializedName("publish")
    public String publish;

    @SerializedName("settings")
    public String settings;

    public String getInfo() throws NullValueException {
        String str = this.info;
        if (str != null) {
            return str;
        }
        throw new NullValueException();
    }

    public String getPublish() throws NullValueException {
        String str = this.publish;
        if (str != null) {
            return str;
        }
        throw new NullValueException();
    }

    public String getSettings() throws NullValueException {
        String str = this.settings;
        if (str != null) {
            return str;
        }
        throw new NullValueException();
    }
}
