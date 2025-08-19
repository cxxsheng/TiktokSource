package com.ss.android.ugc.aweme.im.sdk.chat.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class ChapterInfo {
    public String desc;
    public String detail;

    @SerializedName("chapter_node_index")
    public final int index;

    @SerializedName("is_recommend_chapter")
    public Integer isRecommendChapter;

    @SerializedName("share_timestamp")
    public final int shareTimestamp;

    @SerializedName("timestamp")
    public final int startTime;
    public final String url;

    public final ChapterInfo copy(int i, String url, String detail, String desc, int i2, int i3, Integer num) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(detail, "detail");
        Intrinsics.checkNotNullParameter(desc, "desc");
        return new ChapterInfo(i, url, detail, desc, i2, i3, num);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ChapterInfo)) {
            return false;
        }
        ChapterInfo chapterInfo = (ChapterInfo) obj;
        return this.startTime == chapterInfo.startTime && Intrinsics.areEqual(this.url, chapterInfo.url) && Intrinsics.areEqual(this.detail, chapterInfo.detail) && Intrinsics.areEqual(this.desc, chapterInfo.desc) && this.shareTimestamp == chapterInfo.shareTimestamp && this.index == chapterInfo.index && Intrinsics.areEqual(this.isRecommendChapter, chapterInfo.isRecommendChapter);
    }

    public int hashCode() {
        int iHashCode = ((((((((((this.startTime * 31) + this.url.hashCode()) * 31) + this.detail.hashCode()) * 31) + this.desc.hashCode()) * 31) + this.shareTimestamp) * 31) + this.index) * 31;
        Integer num = this.isRecommendChapter;
        return iHashCode + (num == null ? 0 : num.hashCode());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ChapterInfo(startTime=");
        sb.append(this.startTime);
        sb.append(", url=");
        sb.append(this.url);
        sb.append(", detail=");
        sb.append(this.detail);
        sb.append(", desc=");
        sb.append(this.desc);
        sb.append(", shareTimestamp=");
        sb.append(this.shareTimestamp);
        sb.append(", index=");
        sb.append(this.index);
        sb.append(", isRecommendChapter=");
        sb.append(this.isRecommendChapter);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getDesc() {
        return this.desc;
    }

    public final String getDetail() {
        return this.detail;
    }

    public final int getIndex() {
        return this.index;
    }

    public final int getShareTimestamp() {
        return this.shareTimestamp;
    }

    public final int getStartTime() {
        return this.startTime;
    }

    public final String getUrl() {
        return this.url;
    }

    public final Integer isRecommendChapter() {
        return this.isRecommendChapter;
    }

    public ChapterInfo() {
        this(0, "", "", "", 0, -1, 0);
    }

    public final void setRecommendChapter(Integer num) {
        this.isRecommendChapter = num;
    }

    public final void setDesc(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.desc = str;
    }

    public final void setDetail(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.detail = str;
    }

    public ChapterInfo(int i, String url, String detail, String desc, int i2, int i3, Integer num) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(detail, "detail");
        Intrinsics.checkNotNullParameter(desc, "desc");
        this.startTime = i;
        this.url = url;
        this.detail = detail;
        this.desc = desc;
        this.shareTimestamp = i2;
        this.index = i3;
        this.isRecommendChapter = num;
    }
}
