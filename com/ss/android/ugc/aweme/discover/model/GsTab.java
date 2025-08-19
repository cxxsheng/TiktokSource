package com.ss.android.ugc.aweme.discover.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class GsTab implements Serializable {

    @SerializedName("box_config")
    public BoxConfig boxConfig;

    @SerializedName("id")
    public final String id;

    @SerializedName("jump_link")
    public final GsJumpLink jumpLink;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final GsTitle title;

    @SerializedName("words")
    public final List<GuideSearchWord> wordList;

    public final GsTab copy(String str, GsTitle gsTitle, GsJumpLink gsJumpLink, BoxConfig boxConfig, List<GuideSearchWord> list) {
        return new GsTab(str, gsTitle, gsJumpLink, boxConfig, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GsTab)) {
            return false;
        }
        GsTab gsTab = (GsTab) obj;
        return Intrinsics.areEqual(this.id, gsTab.id) && Intrinsics.areEqual(this.title, gsTab.title) && Intrinsics.areEqual(this.jumpLink, gsTab.jumpLink) && Intrinsics.areEqual(this.boxConfig, gsTab.boxConfig) && Intrinsics.areEqual(this.wordList, gsTab.wordList);
    }

    public int hashCode() {
        String str = this.id;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        GsTitle gsTitle = this.title;
        int iHashCode2 = (iHashCode + (gsTitle == null ? 0 : gsTitle.hashCode())) * 31;
        GsJumpLink gsJumpLink = this.jumpLink;
        int iHashCode3 = (iHashCode2 + (gsJumpLink == null ? 0 : gsJumpLink.hashCode())) * 31;
        BoxConfig boxConfig = this.boxConfig;
        int iHashCode4 = (iHashCode3 + (boxConfig == null ? 0 : boxConfig.hashCode())) * 31;
        List<GuideSearchWord> list = this.wordList;
        return iHashCode4 + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GsTab(id=");
        sb.append(this.id);
        sb.append(", title=");
        sb.append(this.title);
        sb.append(", jumpLink=");
        sb.append(this.jumpLink);
        sb.append(", boxConfig=");
        sb.append(this.boxConfig);
        sb.append(", wordList=");
        sb.append(this.wordList);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final BoxConfig getBoxConfig() {
        return this.boxConfig;
    }

    public final String getId() {
        return this.id;
    }

    public final GsJumpLink getJumpLink() {
        return this.jumpLink;
    }

    public final GsTitle getTitle() {
        return this.title;
    }

    public final List<GuideSearchWord> getWordList() {
        return this.wordList;
    }

    public GsTab() {
        this(null, null, null, null, null);
    }

    public final void setBoxConfig(BoxConfig boxConfig) {
        this.boxConfig = boxConfig;
    }

    public GsTab(String str, GsTitle gsTitle, GsJumpLink gsJumpLink, BoxConfig boxConfig, List<GuideSearchWord> list) {
        this.id = str;
        this.title = gsTitle;
        this.jumpLink = gsJumpLink;
        this.boxConfig = boxConfig;
        this.wordList = list;
    }
}
