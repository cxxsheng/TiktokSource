package com.ss.android.ugc.aweme.poi.model.feed;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class HighlightVideoReviewStruct implements Serializable {

    @SerializedName("avatar_thumb")
    public final UrlModel avatarThumb;

    @SerializedName("highlight_review")
    public final String highlightReview;

    public final HighlightVideoReviewStruct copy(UrlModel urlModel, String str) {
        return new HighlightVideoReviewStruct(urlModel, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HighlightVideoReviewStruct)) {
            return false;
        }
        HighlightVideoReviewStruct highlightVideoReviewStruct = (HighlightVideoReviewStruct) obj;
        return Intrinsics.areEqual(this.avatarThumb, highlightVideoReviewStruct.avatarThumb) && Intrinsics.areEqual(this.highlightReview, highlightVideoReviewStruct.highlightReview);
    }

    public int hashCode() {
        UrlModel urlModel = this.avatarThumb;
        int iHashCode = (urlModel == null ? 0 : urlModel.hashCode()) * 31;
        String str = this.highlightReview;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HighlightVideoReviewStruct(avatarThumb=");
        sb.append(this.avatarThumb);
        sb.append(", highlightReview=");
        sb.append(this.highlightReview);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final UrlModel getAvatarThumb() {
        return this.avatarThumb;
    }

    public final String getHighlightReview() {
        return this.highlightReview;
    }

    public HighlightVideoReviewStruct() {
        this(null, null);
    }

    public HighlightVideoReviewStruct(UrlModel urlModel, String str) {
        this.avatarThumb = urlModel;
        this.highlightReview = str;
    }
}
