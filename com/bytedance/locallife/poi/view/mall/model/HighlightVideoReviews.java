package com.bytedance.locallife.poi.view.mall.model;

import com.bytedance.locallife.dito.common.data.UrlModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class HighlightVideoReviews implements Serializable {

    @SerializedName("avatar_thumb")
    public final UrlModel avatarThumb;

    @SerializedName("highlight_review")
    public final String highlightReview;

    public final HighlightVideoReviews copy(UrlModel urlModel, String str) {
        return new HighlightVideoReviews(urlModel, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HighlightVideoReviews)) {
            return false;
        }
        HighlightVideoReviews highlightVideoReviews = (HighlightVideoReviews) obj;
        return Intrinsics.areEqual(this.avatarThumb, highlightVideoReviews.avatarThumb) && Intrinsics.areEqual(this.highlightReview, highlightVideoReviews.highlightReview);
    }

    public int hashCode() {
        UrlModel urlModel = this.avatarThumb;
        int iHashCode = (urlModel == null ? 0 : urlModel.hashCode()) * 31;
        String str = this.highlightReview;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HighlightVideoReviews(avatarThumb=");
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

    public HighlightVideoReviews() {
        this(null, "");
    }

    public HighlightVideoReviews(UrlModel urlModel, String str) {
        this.avatarThumb = urlModel;
        this.highlightReview = str;
    }
}
