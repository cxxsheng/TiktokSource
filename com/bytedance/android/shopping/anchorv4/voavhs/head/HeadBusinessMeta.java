package com.bytedance.android.shopping.anchorv4.voavhs.head;

import X.C319250CWq;
import com.bytedance.android.shopping.anchorv4.dto.base.ImageModel;
import com.bytedance.android.shopping.anchorv4.dto.base.Link;
import com.bytedance.android.shopping.anchorv4.dto.base.VideoModel;
import com.bytedance.android.shopping.anchorv4.voavhs.kolevaluation.AnchorV4KolEvaluationBusinessMeta;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class HeadBusinessMeta implements Serializable {

    @SerializedName("access_label")
    public final Map<String, String> accessLabel;

    @SerializedName("combination_meta")
    public final C319250CWq combinationMeta;

    @SerializedName("image_list")
    public final List<ImageModel> imageList;

    @SerializedName("kol_meta_struct")
    public final AnchorV4KolEvaluationBusinessMeta kolMeta;

    @SerializedName("entry_3d_link")
    public final Link link3D;

    @SerializedName("entry_ar_link")
    public final Link linkAR;

    @SerializedName("live_link")
    public final Link liveLink;

    @SerializedName("replay_link")
    public final Link replayLink;

    @SerializedName("spec_id_list")
    public final List<String> specIdList;

    @SerializedName(UGCMonitor.TYPE_VIDEO)
    public final VideoModel video;

    public final HeadBusinessMeta copy(VideoModel videoModel, Link link, Link link2, Link link3, Link link4, List<ImageModel> list, C319250CWq c319250CWq, Map<String, String> map, List<String> list2, AnchorV4KolEvaluationBusinessMeta anchorV4KolEvaluationBusinessMeta) {
        return new HeadBusinessMeta(videoModel, link, link2, link3, link4, list, c319250CWq, map, list2, anchorV4KolEvaluationBusinessMeta);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HeadBusinessMeta)) {
            return false;
        }
        HeadBusinessMeta headBusinessMeta = (HeadBusinessMeta) obj;
        return Intrinsics.areEqual(this.video, headBusinessMeta.video) && Intrinsics.areEqual(this.link3D, headBusinessMeta.link3D) && Intrinsics.areEqual(this.linkAR, headBusinessMeta.linkAR) && Intrinsics.areEqual(this.replayLink, headBusinessMeta.replayLink) && Intrinsics.areEqual(this.liveLink, headBusinessMeta.liveLink) && Intrinsics.areEqual(this.imageList, headBusinessMeta.imageList) && Intrinsics.areEqual(this.combinationMeta, headBusinessMeta.combinationMeta) && Intrinsics.areEqual(this.accessLabel, headBusinessMeta.accessLabel) && Intrinsics.areEqual(this.specIdList, headBusinessMeta.specIdList) && Intrinsics.areEqual(this.kolMeta, headBusinessMeta.kolMeta);
    }

    public int hashCode() {
        VideoModel videoModel = this.video;
        int iHashCode = (videoModel == null ? 0 : videoModel.hashCode()) * 31;
        Link link = this.link3D;
        int iHashCode2 = (iHashCode + (link == null ? 0 : link.hashCode())) * 31;
        Link link2 = this.linkAR;
        int iHashCode3 = (iHashCode2 + (link2 == null ? 0 : link2.hashCode())) * 31;
        Link link3 = this.replayLink;
        int iHashCode4 = (iHashCode3 + (link3 == null ? 0 : link3.hashCode())) * 31;
        Link link4 = this.liveLink;
        int iHashCode5 = (iHashCode4 + (link4 == null ? 0 : link4.hashCode())) * 31;
        List<ImageModel> list = this.imageList;
        int iHashCode6 = (iHashCode5 + (list == null ? 0 : list.hashCode())) * 31;
        C319250CWq c319250CWq = this.combinationMeta;
        int iHashCode7 = (iHashCode6 + (c319250CWq == null ? 0 : c319250CWq.hashCode())) * 31;
        Map<String, String> map = this.accessLabel;
        int iHashCode8 = (iHashCode7 + (map == null ? 0 : map.hashCode())) * 31;
        List<String> list2 = this.specIdList;
        int iHashCode9 = (iHashCode8 + (list2 == null ? 0 : list2.hashCode())) * 31;
        AnchorV4KolEvaluationBusinessMeta anchorV4KolEvaluationBusinessMeta = this.kolMeta;
        return iHashCode9 + (anchorV4KolEvaluationBusinessMeta != null ? anchorV4KolEvaluationBusinessMeta.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HeadBusinessMeta(video=");
        sb.append(this.video);
        sb.append(", link3D=");
        sb.append(this.link3D);
        sb.append(", linkAR=");
        sb.append(this.linkAR);
        sb.append(", replayLink=");
        sb.append(this.replayLink);
        sb.append(", liveLink=");
        sb.append(this.liveLink);
        sb.append(", imageList=");
        sb.append(this.imageList);
        sb.append(", combinationMeta=");
        sb.append(this.combinationMeta);
        sb.append(", accessLabel=");
        sb.append(this.accessLabel);
        sb.append(", specIdList=");
        sb.append(this.specIdList);
        sb.append(", kolMeta=");
        sb.append(this.kolMeta);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Map<String, String> getAccessLabel() {
        return this.accessLabel;
    }

    public final C319250CWq getCombinationMeta() {
        return this.combinationMeta;
    }

    public final List<ImageModel> getImageList() {
        return this.imageList;
    }

    public final AnchorV4KolEvaluationBusinessMeta getKolMeta() {
        return this.kolMeta;
    }

    public final Link getLink3D() {
        return this.link3D;
    }

    public final Link getLinkAR() {
        return this.linkAR;
    }

    public final Link getLiveLink() {
        return this.liveLink;
    }

    public final Link getReplayLink() {
        return this.replayLink;
    }

    public final List<String> getSpecIdList() {
        return this.specIdList;
    }

    public final VideoModel getVideo() {
        return this.video;
    }

    public HeadBusinessMeta() {
        this(null, null, null, null, null, null, null, null, null, null);
    }

    public HeadBusinessMeta(VideoModel videoModel, Link link, Link link2, Link link3, Link link4, List<ImageModel> list, C319250CWq c319250CWq, Map<String, String> map, List<String> list2, AnchorV4KolEvaluationBusinessMeta anchorV4KolEvaluationBusinessMeta) {
        this.video = videoModel;
        this.link3D = link;
        this.linkAR = link2;
        this.replayLink = link3;
        this.liveLink = link4;
        this.imageList = list;
        this.combinationMeta = c319250CWq;
        this.accessLabel = map;
        this.specIdList = list2;
        this.kolMeta = anchorV4KolEvaluationBusinessMeta;
    }
}
