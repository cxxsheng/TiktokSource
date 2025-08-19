package com.bytedance.android.shopping.store.moments.vo;

import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes7.dex */
public final class Aweme implements Serializable {

    @SerializedName("author")
    public final Author author;

    @SerializedName("aweme_id")
    public final String awemeId;

    @SerializedName(UGCMonitor.TYPE_VIDEO)
    public final Video video;

    public final Author getAuthor() {
        return this.author;
    }

    public final String getAwemeId() {
        return this.awemeId;
    }

    public final Video getVideo() {
        return this.video;
    }
}
