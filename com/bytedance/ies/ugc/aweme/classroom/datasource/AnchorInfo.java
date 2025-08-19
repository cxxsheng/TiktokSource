package com.bytedance.ies.ugc.aweme.classroom.datasource;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class AnchorInfo implements Serializable {
    public final Long anchorCategoryId;
    public final Long anchorLessonId;
    public final int anchorType;

    public final AnchorInfo copy(Long l, Long l2, int i) {
        return new AnchorInfo(l, l2, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AnchorInfo)) {
            return false;
        }
        AnchorInfo anchorInfo = (AnchorInfo) obj;
        return Intrinsics.areEqual(this.anchorCategoryId, anchorInfo.anchorCategoryId) && Intrinsics.areEqual(this.anchorLessonId, anchorInfo.anchorLessonId) && this.anchorType == anchorInfo.anchorType;
    }

    public int hashCode() {
        Long l = this.anchorCategoryId;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        Long l2 = this.anchorLessonId;
        return ((iHashCode + (l2 != null ? l2.hashCode() : 0)) * 31) + this.anchorType;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AnchorInfo(anchorCategoryId=");
        sb.append(this.anchorCategoryId);
        sb.append(", anchorLessonId=");
        sb.append(this.anchorLessonId);
        sb.append(", anchorType=");
        sb.append(this.anchorType);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Long getAnchorCategoryId() {
        return this.anchorCategoryId;
    }

    public final Long getAnchorLessonId() {
        return this.anchorLessonId;
    }

    public final int getAnchorType() {
        return this.anchorType;
    }

    public AnchorInfo() {
        this(null, null, 0);
    }

    public AnchorInfo(Long l, Long l2, int i) {
        this.anchorCategoryId = l;
        this.anchorLessonId = l2;
        this.anchorType = i;
    }
}
