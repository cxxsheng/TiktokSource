package com.ss.android.ugc.aweme.feed.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;

/* loaded from: classes2.dex */
public class UserPreferVideo {

    @SerializedName("cover")
    public UrlModel cover;

    @SerializedName("dynamic_cover")
    public UrlModel dynamicCover;

    @SerializedName("gid")
    public String gid;

    @SerializedName("play_addr")
    public UrlModel video;

    public UrlModel getCover() {
        return this.cover;
    }

    public UrlModel getDynamicCover() {
        return this.dynamicCover;
    }

    public String getGid() {
        return this.gid;
    }

    public UrlModel getVideo() {
        return this.video;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UserPreferVideo{gid='");
        sb.append(this.gid);
        sb.append('\'');
        sb.append(", video=");
        sb.append(this.video);
        sb.append(", cover=");
        sb.append(this.cover);
        sb.append(", dynamicCover=");
        sb.append(this.dynamicCover);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
