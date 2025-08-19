package com.bytedance.android.shopping.anchorv4.voavhs.comment;

import com.bytedance.android.shopping.anchorv4.dto.base.VideoModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class AnchorV4CommentMediaMeta implements Serializable {

    @SerializedName("image_url_list")
    public final List<String> imageUrlList;

    @SerializedName(UGCMonitor.TYPE_VIDEO)
    public final VideoModel video;

    public final AnchorV4CommentMediaMeta copy(List<String> list, VideoModel videoModel) {
        return new AnchorV4CommentMediaMeta(list, videoModel);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AnchorV4CommentMediaMeta)) {
            return false;
        }
        AnchorV4CommentMediaMeta anchorV4CommentMediaMeta = (AnchorV4CommentMediaMeta) obj;
        return Intrinsics.areEqual(this.imageUrlList, anchorV4CommentMediaMeta.imageUrlList) && Intrinsics.areEqual(this.video, anchorV4CommentMediaMeta.video);
    }

    public int hashCode() {
        List<String> list = this.imageUrlList;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        VideoModel videoModel = this.video;
        return iHashCode + (videoModel != null ? videoModel.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AnchorV4CommentMediaMeta(imageUrlList=");
        sb.append(this.imageUrlList);
        sb.append(", video=");
        sb.append(this.video);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<String> getImageUrlList() {
        return this.imageUrlList;
    }

    public final VideoModel getVideo() {
        return this.video;
    }

    public AnchorV4CommentMediaMeta() {
        this(null, null);
    }

    public AnchorV4CommentMediaMeta(List<String> list, VideoModel videoModel) {
        this.imageUrlList = list;
        this.video = videoModel;
    }
}
