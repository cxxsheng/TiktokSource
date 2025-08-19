package com.ss.android.ugc.aweme.enterprise.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class RawCommentData implements Serializable {

    @SerializedName("comment_tag_name")
    public final String commentTagName;

    @SerializedName("component_count")
    public final long componentCount;

    @SerializedName("component_id")
    public final long componentId;

    @SerializedName("show_comment_tag")
    public final boolean showCommentTag;

    @SerializedName("type")
    public final int type;

    public final RawCommentData copy(boolean z, String str, int i, long j, long j2) {
        return new RawCommentData(z, str, i, j, j2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RawCommentData)) {
            return false;
        }
        RawCommentData rawCommentData = (RawCommentData) obj;
        return this.showCommentTag == rawCommentData.showCommentTag && Intrinsics.areEqual(this.commentTagName, rawCommentData.commentTagName) && this.type == rawCommentData.type && this.componentId == rawCommentData.componentId && this.componentCount == rawCommentData.componentCount;
    }

    public int hashCode() {
        int i = (this.showCommentTag ? 1231 : 1237) * 31;
        String str = this.commentTagName;
        int iHashCode = (((i + (str == null ? 0 : str.hashCode())) * 31) + this.type) * 31;
        long j = this.componentId;
        int i2 = (iHashCode + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.componentCount;
        return i2 + ((int) (j2 ^ (j2 >>> 32)));
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RawCommentData(showCommentTag=");
        sb.append(this.showCommentTag);
        sb.append(", commentTagName=");
        sb.append(this.commentTagName);
        sb.append(", type=");
        sb.append(this.type);
        sb.append(", componentId=");
        sb.append(this.componentId);
        sb.append(", componentCount=");
        sb.append(this.componentCount);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getCommentTagName() {
        return this.commentTagName;
    }

    public final long getComponentCount() {
        return this.componentCount;
    }

    public final long getComponentId() {
        return this.componentId;
    }

    public final boolean getShowCommentTag() {
        return this.showCommentTag;
    }

    public final int getType() {
        return this.type;
    }

    public RawCommentData() {
        this(false, null, 0, 0L, 0L);
    }

    public RawCommentData(boolean z, String str, int i, long j, long j2) {
        this.showCommentTag = z;
        this.commentTagName = str;
        this.type = i;
        this.componentId = j;
        this.componentCount = j2;
    }
}
