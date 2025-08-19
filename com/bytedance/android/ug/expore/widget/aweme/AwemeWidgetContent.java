package com.bytedance.android.ug.expore.widget.aweme;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;

/* loaded from: classes19.dex */
public final class AwemeWidgetContent implements Serializable {

    @SerializedName("author")
    public final String author;

    @SerializedName("last_frame_url")
    public final String lastFrameUrl;

    @SerializedName("material_url")
    public final String materialUrl;

    @SerializedName("schema")
    public final String schema;

    @SerializedName("tag")
    public final String tag;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String title;

    @SerializedName("type")
    public final Integer type;

    public final String getAuthor() {
        return this.author;
    }

    public final String getLastFrameUrl() {
        return this.lastFrameUrl;
    }

    public final String getMaterialUrl() {
        return this.materialUrl;
    }

    public final String getSchema() {
        return this.schema;
    }

    public final String getTag() {
        return this.tag;
    }

    public final String getTitle() {
        return this.title;
    }

    public final Integer getType() {
        return this.type;
    }
}
