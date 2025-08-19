package com.ss.android.ugc.aweme.pad_impl.feed.interest_channel;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class PadInterestTag {

    @SerializedName("tag_id")
    public final Integer tagId;

    @SerializedName("tag_name")
    public final String tagName;

    public final PadInterestTag copy(Integer num, String str) {
        return new PadInterestTag(num, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PadInterestTag)) {
            return false;
        }
        PadInterestTag padInterestTag = (PadInterestTag) obj;
        return Intrinsics.areEqual(this.tagId, padInterestTag.tagId) && Intrinsics.areEqual(this.tagName, padInterestTag.tagName);
    }

    public int hashCode() {
        Integer num = this.tagId;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.tagName;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PadInterestTag(tagId=");
        sb.append(this.tagId);
        sb.append(", tagName=");
        sb.append(this.tagName);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer getTagId() {
        return this.tagId;
    }

    public final String getTagName() {
        return this.tagName;
    }

    public PadInterestTag() {
        this(null, null);
    }

    public PadInterestTag(Integer num, String str) {
        this.tagId = num;
        this.tagName = str;
    }
}
