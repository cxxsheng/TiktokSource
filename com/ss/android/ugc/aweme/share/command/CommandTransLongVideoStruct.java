package com.ss.android.ugc.aweme.share.command;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class CommandTransLongVideoStruct implements Serializable {

    @SerializedName("episode_number")
    public final String episodeNumber;

    @SerializedName("label")
    public final String label;

    @SerializedName("reward")
    public List<String> reward;

    @SerializedName("score")
    public final String score;

    @SerializedName("tag")
    public final List<String> tag;

    @SerializedName("type")
    public final String type;

    @SerializedName("video_cover")
    public final UrlStruct videoCover;

    @SerializedName("video_title")
    public final String videoTitle;

    public final CommandTransLongVideoStruct copy(UrlStruct urlStruct, String str, String str2, String str3, String str4, String str5, List<String> list, List<String> list2) {
        return new CommandTransLongVideoStruct(urlStruct, str, str2, str3, str4, str5, list, list2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CommandTransLongVideoStruct)) {
            return false;
        }
        CommandTransLongVideoStruct commandTransLongVideoStruct = (CommandTransLongVideoStruct) obj;
        return Intrinsics.areEqual(this.videoCover, commandTransLongVideoStruct.videoCover) && Intrinsics.areEqual(this.videoTitle, commandTransLongVideoStruct.videoTitle) && Intrinsics.areEqual(this.episodeNumber, commandTransLongVideoStruct.episodeNumber) && Intrinsics.areEqual(this.score, commandTransLongVideoStruct.score) && Intrinsics.areEqual(this.label, commandTransLongVideoStruct.label) && Intrinsics.areEqual(this.type, commandTransLongVideoStruct.type) && Intrinsics.areEqual(this.tag, commandTransLongVideoStruct.tag) && Intrinsics.areEqual(this.reward, commandTransLongVideoStruct.reward);
    }

    public int hashCode() {
        UrlStruct urlStruct = this.videoCover;
        int iHashCode = (urlStruct == null ? 0 : urlStruct.hashCode()) * 31;
        String str = this.videoTitle;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.episodeNumber;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.score;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.label;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.type;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        List<String> list = this.tag;
        int iHashCode7 = (iHashCode6 + (list == null ? 0 : list.hashCode())) * 31;
        List<String> list2 = this.reward;
        return iHashCode7 + (list2 != null ? list2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommandTransLongVideoStruct(videoCover=");
        sb.append(this.videoCover);
        sb.append(", videoTitle=");
        sb.append(this.videoTitle);
        sb.append(", episodeNumber=");
        sb.append(this.episodeNumber);
        sb.append(", score=");
        sb.append(this.score);
        sb.append(", label=");
        sb.append(this.label);
        sb.append(", type=");
        sb.append(this.type);
        sb.append(", tag=");
        sb.append(this.tag);
        sb.append(", reward=");
        sb.append(this.reward);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getEpisodeNumber() {
        return this.episodeNumber;
    }

    public final String getLabel() {
        return this.label;
    }

    public final List<String> getReward() {
        return this.reward;
    }

    public final String getScore() {
        return this.score;
    }

    public final List<String> getTag() {
        return this.tag;
    }

    public final String getType() {
        return this.type;
    }

    public final UrlStruct getVideoCover() {
        return this.videoCover;
    }

    public final String getVideoTitle() {
        return this.videoTitle;
    }

    public CommandTransLongVideoStruct() {
        this(null, "", "", "", "", "", null, null);
    }

    public final void setReward(List<String> list) {
        this.reward = list;
    }

    public CommandTransLongVideoStruct(UrlStruct urlStruct, String str, String str2, String str3, String str4, String str5, List<String> list, List<String> list2) {
        this.videoCover = urlStruct;
        this.videoTitle = str;
        this.episodeNumber = str2;
        this.score = str3;
        this.label = str4;
        this.type = str5;
        this.tag = list;
        this.reward = list2;
    }
}
