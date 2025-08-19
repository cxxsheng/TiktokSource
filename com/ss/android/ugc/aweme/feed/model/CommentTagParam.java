package com.ss.android.ugc.aweme.feed.model;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class CommentTagParam {
    public final Aweme aweme;
    public final RelationDynamicLabel commentTagLabel;
    public final int tagType;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CommentTagParam)) {
            return false;
        }
        CommentTagParam commentTagParam = (CommentTagParam) obj;
        return Intrinsics.areEqual(this.aweme, commentTagParam.aweme) && this.tagType == commentTagParam.tagType && Intrinsics.areEqual(this.commentTagLabel, commentTagParam.commentTagLabel);
    }

    public final int hashCode() {
        int iHashCode = ((this.aweme.hashCode() * 31) + this.tagType) * 31;
        RelationDynamicLabel relationDynamicLabel = this.commentTagLabel;
        return iHashCode + (relationDynamicLabel == null ? 0 : relationDynamicLabel.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommentTagParam(aweme=");
        sb.append(this.aweme);
        sb.append(", tagType=");
        sb.append(this.tagType);
        sb.append(", commentTagLabel=");
        sb.append(this.commentTagLabel);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }
}
