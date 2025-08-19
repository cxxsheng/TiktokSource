package com.ss.android.ugc.aweme.comment.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes18.dex */
public final class FeedMedia implements Serializable {

    @SerializedName("lynxData")
    public String lynxData;

    @SerializedName("lynxSchema")
    public String lynxSchema;

    @SerializedName("media")
    public List<MediaItem> media;

    public final String getLynxData() {
        return this.lynxData;
    }

    public final String getLynxSchema() {
        return this.lynxSchema;
    }

    public final List<MediaItem> getMedia() {
        return this.media;
    }

    public final void setLynxData(String str) {
        this.lynxData = str;
    }

    public final void setLynxSchema(String str) {
        this.lynxSchema = str;
    }

    public final void setMedia(List<MediaItem> list) {
        this.media = list;
    }
}
