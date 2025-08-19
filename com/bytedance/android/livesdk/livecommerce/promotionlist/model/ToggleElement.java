package com.bytedance.android.livesdk.livecommerce.promotionlist.model;

import com.bytedance.android.ec.model.ECUrlModel;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes7.dex */
public final class ToggleElement implements Serializable {

    @SerializedName("author")
    public final ToggleAuthor author;

    @SerializedName("icon")
    public final ECUrlModel icon;

    @SerializedName("text")
    public final String text;

    public final ToggleAuthor getAuthor() {
        return this.author;
    }

    public final ECUrlModel getIcon() {
        return this.icon;
    }

    public final String getText() {
        return this.text;
    }
}
