package com.bytedance.android.shopping.anchorv4.voavhs.head.view;

import com.bytedance.android.shopping.anchorv4.dto.elements.TextWithOneIconElement;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class FeaturedComment implements Serializable {

    @SerializedName("feature_comment_list")
    public final List<CommentInfoVO> featuredCommentList;

    @SerializedName("featured_title")
    public final TextWithOneIconElement featuredTitle;

    @SerializedName("more_comment_title")
    public final TextWithOneIconElement moreCommentTitle;

    public final FeaturedComment copy(TextWithOneIconElement textWithOneIconElement, List<CommentInfoVO> list, TextWithOneIconElement textWithOneIconElement2) {
        return new FeaturedComment(textWithOneIconElement, list, textWithOneIconElement2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FeaturedComment)) {
            return false;
        }
        FeaturedComment featuredComment = (FeaturedComment) obj;
        return Intrinsics.areEqual(this.featuredTitle, featuredComment.featuredTitle) && Intrinsics.areEqual(this.featuredCommentList, featuredComment.featuredCommentList) && Intrinsics.areEqual(this.moreCommentTitle, featuredComment.moreCommentTitle);
    }

    public int hashCode() {
        TextWithOneIconElement textWithOneIconElement = this.featuredTitle;
        int iHashCode = (textWithOneIconElement == null ? 0 : textWithOneIconElement.hashCode()) * 31;
        List<CommentInfoVO> list = this.featuredCommentList;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        TextWithOneIconElement textWithOneIconElement2 = this.moreCommentTitle;
        return iHashCode2 + (textWithOneIconElement2 != null ? textWithOneIconElement2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FeaturedComment(featuredTitle=");
        sb.append(this.featuredTitle);
        sb.append(", featuredCommentList=");
        sb.append(this.featuredCommentList);
        sb.append(", moreCommentTitle=");
        sb.append(this.moreCommentTitle);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<CommentInfoVO> getFeaturedCommentList() {
        return this.featuredCommentList;
    }

    public final TextWithOneIconElement getFeaturedTitle() {
        return this.featuredTitle;
    }

    public final TextWithOneIconElement getMoreCommentTitle() {
        return this.moreCommentTitle;
    }

    public FeaturedComment() {
        this(null, null, null);
    }

    public FeaturedComment(TextWithOneIconElement textWithOneIconElement, List<CommentInfoVO> list, TextWithOneIconElement textWithOneIconElement2) {
        this.featuredTitle = textWithOneIconElement;
        this.featuredCommentList = list;
        this.moreCommentTitle = textWithOneIconElement2;
    }
}
