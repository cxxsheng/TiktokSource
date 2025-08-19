package com.ss.android.ugc.aweme.notice.api.bean;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.io.Serializable;

/* loaded from: classes44.dex */
public class FollowLiveActivityInfo implements Serializable {

    @SerializedName("background_color")
    public String background;

    @SerializedName("image")
    public UrlModel image;

    @SerializedName("text")
    public String text;

    @SerializedName("text_color")
    public String textColor;

    @SerializedName("text_size")
    public int textSize;

    @SerializedName("type")
    public String type;

    public String getBackground() {
        return this.background;
    }

    public UrlModel getImage() {
        return this.image;
    }

    public String getText() {
        return this.text;
    }

    public String getTextColor() {
        return this.textColor;
    }

    public int getTextSize() {
        return this.textSize;
    }

    public String getType() {
        return this.type;
    }
}
