package com.ss.android.ugc.aweme.feed.model.playable;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.model.Video;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class InteractiveVideo implements Serializable, Parcelable {
    public static final Parcelable.Creator<InteractiveVideo> CREATOR = new C445510HSg(InteractiveVideo.class);

    @SerializedName("audio_info")
    public final AudioInfo audioInfo;
    public boolean isOriginalVideo;

    @SerializedName("next_group_ids")
    public final List<String> nextGroupIds;

    @SerializedName("playable_current_section")
    public final String playableCurrentSection;

    @SerializedName("playable_current_section_remark")
    public final String playableCurrentSectionRemark;

    @SerializedName(UGCMonitor.TYPE_VIDEO)
    public Video video;

    @SerializedName("video_id")
    public final String videoId;

    @SerializedName("video_type")
    public final Integer videoType;

    public final InteractiveVideo copy(String str, Integer num, Video video, AudioInfo audioInfo, List<String> list, String str2, String str3) {
        return new InteractiveVideo(str, num, video, audioInfo, list, str2, str3);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof InteractiveVideo)) {
            return false;
        }
        InteractiveVideo interactiveVideo = (InteractiveVideo) obj;
        return Intrinsics.areEqual(this.videoId, interactiveVideo.videoId) && Intrinsics.areEqual(this.videoType, interactiveVideo.videoType) && Intrinsics.areEqual(this.video, interactiveVideo.video) && Intrinsics.areEqual(this.audioInfo, interactiveVideo.audioInfo) && Intrinsics.areEqual(this.nextGroupIds, interactiveVideo.nextGroupIds) && Intrinsics.areEqual(this.playableCurrentSectionRemark, interactiveVideo.playableCurrentSectionRemark) && Intrinsics.areEqual(this.playableCurrentSection, interactiveVideo.playableCurrentSection);
    }

    public int hashCode() {
        String str = this.videoId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.videoType;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Video video = this.video;
        int iHashCode3 = (iHashCode2 + (video == null ? 0 : video.hashCode())) * 31;
        AudioInfo audioInfo = this.audioInfo;
        int iHashCode4 = (iHashCode3 + (audioInfo == null ? 0 : audioInfo.hashCode())) * 31;
        List<String> list = this.nextGroupIds;
        int iHashCode5 = (iHashCode4 + (list == null ? 0 : list.hashCode())) * 31;
        String str2 = this.playableCurrentSectionRemark;
        int iHashCode6 = (iHashCode5 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.playableCurrentSection;
        return iHashCode6 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InteractiveVideo(videoId=");
        sb.append(this.videoId);
        sb.append(", videoType=");
        sb.append(this.videoType);
        sb.append(", video=");
        sb.append(this.video);
        sb.append(", audioInfo=");
        sb.append(this.audioInfo);
        sb.append(", nextGroupIds=");
        sb.append(this.nextGroupIds);
        sb.append(", playableCurrentSectionRemark=");
        sb.append(this.playableCurrentSectionRemark);
        sb.append(", playableCurrentSection=");
        sb.append(this.playableCurrentSection);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.videoId);
        if (this.videoType == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.videoType.intValue());
        }
        parcel.writeParcelable(this.video, i);
        parcel.writeParcelable(this.audioInfo, i);
        parcel.writeStringList(this.nextGroupIds);
        parcel.writeString(this.playableCurrentSectionRemark);
        parcel.writeString(this.playableCurrentSection);
        parcel.writeByte(this.isOriginalVideo ? (byte) 1 : (byte) 0);
    }

    public final AudioInfo getAudioInfo() {
        return this.audioInfo;
    }

    public final List<String> getNextGroupIds() {
        return this.nextGroupIds;
    }

    public final String getPlayableCurrentSection() {
        return this.playableCurrentSection;
    }

    public final String getPlayableCurrentSectionRemark() {
        return this.playableCurrentSectionRemark;
    }

    public final Video getVideo() {
        return this.video;
    }

    public final String getVideoId() {
        return this.videoId;
    }

    public final Integer getVideoType() {
        return this.videoType;
    }

    public final boolean isOriginalVideo() {
        return this.isOriginalVideo;
    }

    public InteractiveVideo() {
        this(null, null, null, null, null, null, null);
    }

    public final void setOriginalVideo(boolean z) {
        this.isOriginalVideo = z;
    }

    public final void setVideo(Video video) {
        this.video = video;
    }

    public InteractiveVideo(Parcel parcel) {
        Integer numValueOf;
        boolean z;
        this(null, null, null, null, null, null, null);
        this.videoId = parcel.readString();
        if (parcel.readByte() == 0) {
            numValueOf = null;
        } else {
            numValueOf = Integer.valueOf(parcel.readInt());
        }
        this.videoType = numValueOf;
        this.video = (Video) parcel.readParcelable(Video.class.getClassLoader());
        this.audioInfo = (AudioInfo) parcel.readParcelable(AudioInfo.class.getClassLoader());
        this.nextGroupIds = parcel.createStringArrayList();
        this.playableCurrentSectionRemark = parcel.readString();
        this.playableCurrentSection = parcel.readString();
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.isOriginalVideo = z;
    }

    public InteractiveVideo(String str, Integer num, Video video, AudioInfo audioInfo, List<String> list, String str2, String str3) {
        this.videoId = str;
        this.videoType = num;
        this.video = video;
        this.audioInfo = audioInfo;
        this.nextGroupIds = list;
        this.playableCurrentSectionRemark = str2;
        this.playableCurrentSection = str3;
    }
}
