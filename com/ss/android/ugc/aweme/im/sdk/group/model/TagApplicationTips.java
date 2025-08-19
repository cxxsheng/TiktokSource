package com.ss.android.ugc.aweme.im.sdk.group.model;

import com.bd.im.model.group.tag.TagImage;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes29.dex */
public final class TagApplicationTips implements Serializable {

    @SerializedName("icon")
    public final TagImage icon;

    @SerializedName("text")
    public final String text;

    public final TagImage getIcon() {
        return this.icon;
    }

    public final String getText() {
        return this.text;
    }
}
