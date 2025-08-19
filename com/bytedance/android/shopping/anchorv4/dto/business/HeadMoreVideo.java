package com.bytedance.android.shopping.anchorv4.dto.business;

import com.bytedance.android.shopping.anchorv4.dto.base.VideoModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class HeadMoreVideo implements Serializable {

    @SerializedName("anchor_index")
    public final int anchorIndex;

    @SerializedName("anchor_video")
    public final VideoModel anchorVideo;

    @SerializedName("track")
    public final Map<String, Object> track;

    @SerializedName("video_list")
    public final List<VideoHolderItem> videoHolderList;

    public final HeadMoreVideo copy(VideoModel videoModel, int i, List<VideoHolderItem> list, Map<String, ? extends Object> map) {
        return new HeadMoreVideo(videoModel, i, list, map);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HeadMoreVideo)) {
            return false;
        }
        HeadMoreVideo headMoreVideo = (HeadMoreVideo) obj;
        return Intrinsics.areEqual(this.anchorVideo, headMoreVideo.anchorVideo) && this.anchorIndex == headMoreVideo.anchorIndex && Intrinsics.areEqual(this.videoHolderList, headMoreVideo.videoHolderList) && Intrinsics.areEqual(this.track, headMoreVideo.track);
    }

    public int hashCode() {
        VideoModel videoModel = this.anchorVideo;
        int iHashCode = (((videoModel == null ? 0 : videoModel.hashCode()) * 31) + this.anchorIndex) * 31;
        List<VideoHolderItem> list = this.videoHolderList;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        Map<String, Object> map = this.track;
        return iHashCode2 + (map != null ? map.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HeadMoreVideo(anchorVideo=");
        sb.append(this.anchorVideo);
        sb.append(", anchorIndex=");
        sb.append(this.anchorIndex);
        sb.append(", videoHolderList=");
        sb.append(this.videoHolderList);
        sb.append(", track=");
        sb.append(this.track);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int getAnchorIndex() {
        return this.anchorIndex;
    }

    public final VideoModel getAnchorVideo() {
        return this.anchorVideo;
    }

    public final Map<String, Object> getTrack() {
        return this.track;
    }

    public final List<VideoHolderItem> getVideoHolderList() {
        return this.videoHolderList;
    }

    public HeadMoreVideo(VideoModel videoModel, int i, List<VideoHolderItem> list, Map<String, ? extends Object> map) {
        this.anchorVideo = videoModel;
        this.anchorIndex = i;
        this.videoHolderList = list;
        this.track = map;
    }
}
