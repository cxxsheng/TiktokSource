package com.ss.android.ugc.aweme.feed.model;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class CommentVideoCaptionParams {
    public final Aweme aweme;
    public final boolean hideSwiftRightWithoutAnimate;
    public final int eventType = 7;
    public final String enterCommentMethod = "video_abstract_pop";

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CommentVideoCaptionParams)) {
            return false;
        }
        CommentVideoCaptionParams commentVideoCaptionParams = (CommentVideoCaptionParams) obj;
        return Intrinsics.areEqual(this.aweme, commentVideoCaptionParams.aweme) && this.eventType == commentVideoCaptionParams.eventType && Intrinsics.areEqual(this.enterCommentMethod, commentVideoCaptionParams.enterCommentMethod) && this.hideSwiftRightWithoutAnimate == commentVideoCaptionParams.hideSwiftRightWithoutAnimate;
    }

    public final int hashCode() {
        Aweme aweme = this.aweme;
        int iHashCode = (((aweme == null ? 0 : aweme.hashCode()) * 31) + this.eventType) * 31;
        String str = this.enterCommentMethod;
        return ((iHashCode + (str != null ? str.hashCode() : 0)) * 31) + (this.hideSwiftRightWithoutAnimate ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommentVideoCaptionParams(aweme=");
        sb.append(this.aweme);
        sb.append(", eventType=");
        sb.append(this.eventType);
        sb.append(", enterCommentMethod=");
        sb.append(this.enterCommentMethod);
        sb.append(", hideSwiftRightWithoutAnimate=");
        sb.append(this.hideSwiftRightWithoutAnimate);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Aweme LIZ() {
        return this.aweme;
    }

    public final String LIZIZ() {
        return this.enterCommentMethod;
    }

    public final int LIZJ() {
        return this.eventType;
    }

    public final boolean LIZLLL() {
        return this.hideSwiftRightWithoutAnimate;
    }

    public CommentVideoCaptionParams(Aweme aweme, boolean z) {
        this.aweme = aweme;
        this.hideSwiftRightWithoutAnimate = z;
    }
}
