package com.ss.android.ugc.aweme.poi.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class HeadVideoStrict implements Serializable {

    @SerializedName("avatar_icon_list")
    public final List<String> avatarList;

    @SerializedName("entry_desc")
    public final String entryDesc;

    @SerializedName("has_video")
    public final Boolean hasVideo;

    @SerializedName("user_cnt")
    public final Integer userCnt;

    public final HeadVideoStrict copy(Boolean bool, String str, List<String> list, Integer num) {
        return new HeadVideoStrict(bool, str, list, num);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HeadVideoStrict)) {
            return false;
        }
        HeadVideoStrict headVideoStrict = (HeadVideoStrict) obj;
        return Intrinsics.areEqual(this.hasVideo, headVideoStrict.hasVideo) && Intrinsics.areEqual(this.entryDesc, headVideoStrict.entryDesc) && Intrinsics.areEqual(this.avatarList, headVideoStrict.avatarList) && Intrinsics.areEqual(this.userCnt, headVideoStrict.userCnt);
    }

    public int hashCode() {
        Boolean bool = this.hasVideo;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        String str = this.entryDesc;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        List<String> list = this.avatarList;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        Integer num = this.userCnt;
        return iHashCode3 + (num != null ? num.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HeadVideoStrict(hasVideo=");
        sb.append(this.hasVideo);
        sb.append(", entryDesc=");
        sb.append(this.entryDesc);
        sb.append(", avatarList=");
        sb.append(this.avatarList);
        sb.append(", userCnt=");
        sb.append(this.userCnt);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<String> getAvatarList() {
        return this.avatarList;
    }

    public final String getEntryDesc() {
        return this.entryDesc;
    }

    public final Boolean getHasVideo() {
        return this.hasVideo;
    }

    public final Integer getUserCnt() {
        return this.userCnt;
    }

    public HeadVideoStrict() {
        this(Boolean.FALSE, "", null, null);
    }

    public HeadVideoStrict(Boolean bool, String str, List<String> list, Integer num) {
        this.hasVideo = bool;
        this.entryDesc = str;
        this.avatarList = list;
        this.userCnt = num;
    }
}
