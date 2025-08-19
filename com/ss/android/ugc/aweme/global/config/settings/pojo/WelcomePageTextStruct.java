package com.ss.android.ugc.aweme.global.config.settings.pojo;

import com.bytedance.ies.NullValueException;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* loaded from: classes17.dex */
public class WelcomePageTextStruct {

    @SerializedName(MiPushMessage.KEY_DESC)
    public String description;

    @SerializedName("image_url")
    public String imageUrl;

    @SerializedName("page_num")
    public Integer pageNum;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title;

    public String getDescription() throws NullValueException {
        String str = this.description;
        if (str != null) {
            return str;
        }
        throw new NullValueException();
    }

    public String getImageUrl() throws NullValueException {
        String str = this.imageUrl;
        if (str != null) {
            return str;
        }
        throw new NullValueException();
    }

    public Integer getPageNum() throws NullValueException {
        Integer num = this.pageNum;
        if (num != null) {
            return num;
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
