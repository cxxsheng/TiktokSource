package com.ss.android.ugc.aweme.discover.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes15.dex */
public final class UserService implements Serializable {

    @SerializedName("button_type")
    public final String buttonType;

    @SerializedName("text_tag")
    public final TextTag textTag;

    @SerializedName("url")
    public final String url;

    public final String getButtonType() {
        return this.buttonType;
    }

    public final TextTag getTextTag() {
        return this.textTag;
    }

    public final String getUrl() {
        return this.url;
    }
}
