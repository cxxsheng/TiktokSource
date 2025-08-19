package com.ss.android.ugc.aweme.miniluna.share;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class ShareDouyinInfo {

    @SerializedName("hash_tag_list")
    public final ArrayList<String> hashTagList;

    @SerializedName("open_anchor_share_id")
    public final String openAnchorShareId;

    @SerializedName("story_music_id")
    public final String storyMusicId;

    public final ShareDouyinInfo copy(String str, ArrayList<String> arrayList, String str2) {
        return new ShareDouyinInfo(str, arrayList, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ShareDouyinInfo)) {
            return false;
        }
        ShareDouyinInfo shareDouyinInfo = (ShareDouyinInfo) obj;
        return Intrinsics.areEqual(this.storyMusicId, shareDouyinInfo.storyMusicId) && Intrinsics.areEqual(this.hashTagList, shareDouyinInfo.hashTagList) && Intrinsics.areEqual(this.openAnchorShareId, shareDouyinInfo.openAnchorShareId);
    }

    public int hashCode() {
        String str = this.storyMusicId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        ArrayList<String> arrayList = this.hashTagList;
        int iHashCode2 = (iHashCode + (arrayList == null ? 0 : arrayList.hashCode())) * 31;
        String str2 = this.openAnchorShareId;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShareDouyinInfo(storyMusicId=");
        sb.append(this.storyMusicId);
        sb.append(", hashTagList=");
        sb.append(this.hashTagList);
        sb.append(", openAnchorShareId=");
        sb.append(this.openAnchorShareId);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final ArrayList<String> getHashTagList() {
        return this.hashTagList;
    }

    public final String getOpenAnchorShareId() {
        return this.openAnchorShareId;
    }

    public final String getStoryMusicId() {
        return this.storyMusicId;
    }

    public ShareDouyinInfo() {
        this(null, null, null);
    }

    public ShareDouyinInfo(String str, ArrayList<String> arrayList, String str2) {
        this.storyMusicId = str;
        this.hashTagList = arrayList;
        this.openAnchorShareId = str2;
    }
}
