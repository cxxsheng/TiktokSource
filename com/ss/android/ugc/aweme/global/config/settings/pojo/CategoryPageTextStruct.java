package com.ss.android.ugc.aweme.global.config.settings.pojo;

import com.bytedance.ies.NullValueException;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* loaded from: classes.dex */
public class CategoryPageTextStruct {

    @SerializedName(MiPushMessage.KEY_DESC)
    public String description;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title;

    public String getDescription() throws NullValueException {
        String str = this.description;
        if (str != null) {
            return str;
        }
        throw new NullValueException();
    }

    public String getTitle() throws NullValueException {
        String str = this.title;
        if (str != null) {
            return str;
        }
        throw new NullValueException();
    }
}
