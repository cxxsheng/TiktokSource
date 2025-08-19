package com.bytedance.android.shopping.anchorv4.voavhs.head.vo;

import com.bytedance.android.shopping.anchorv4.dto.elements.TextWithOneIconElement;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class CommentVideoInfo implements Serializable {

    @SerializedName("author_head")
    public final TextWithOneIconElement authorHead;

    @SerializedName("author_name")
    public final TextWithOneIconElement authorName;

    @SerializedName("more_text")
    public final TextWithOneIconElement moreText;

    public final CommentVideoInfo copy(TextWithOneIconElement textWithOneIconElement, TextWithOneIconElement textWithOneIconElement2, TextWithOneIconElement textWithOneIconElement3) {
        return new CommentVideoInfo(textWithOneIconElement, textWithOneIconElement2, textWithOneIconElement3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CommentVideoInfo)) {
            return false;
        }
        CommentVideoInfo commentVideoInfo = (CommentVideoInfo) obj;
        return Intrinsics.areEqual(this.authorHead, commentVideoInfo.authorHead) && Intrinsics.areEqual(this.authorName, commentVideoInfo.authorName) && Intrinsics.areEqual(this.moreText, commentVideoInfo.moreText);
    }

    public int hashCode() {
        TextWithOneIconElement textWithOneIconElement = this.authorHead;
        int iHashCode = (textWithOneIconElement == null ? 0 : textWithOneIconElement.hashCode()) * 31;
        TextWithOneIconElement textWithOneIconElement2 = this.authorName;
        int iHashCode2 = (iHashCode + (textWithOneIconElement2 == null ? 0 : textWithOneIconElement2.hashCode())) * 31;
        TextWithOneIconElement textWithOneIconElement3 = this.moreText;
        return iHashCode2 + (textWithOneIconElement3 != null ? textWithOneIconElement3.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommentVideoInfo(authorHead=");
        sb.append(this.authorHead);
        sb.append(", authorName=");
        sb.append(this.authorName);
        sb.append(", moreText=");
        sb.append(this.moreText);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final TextWithOneIconElement getAuthorHead() {
        return this.authorHead;
    }

    public final TextWithOneIconElement getAuthorName() {
        return this.authorName;
    }

    public final TextWithOneIconElement getMoreText() {
        return this.moreText;
    }

    public CommentVideoInfo() {
        this(null, null, null);
    }

    public CommentVideoInfo(TextWithOneIconElement textWithOneIconElement, TextWithOneIconElement textWithOneIconElement2, TextWithOneIconElement textWithOneIconElement3) {
        this.authorHead = textWithOneIconElement;
        this.authorName = textWithOneIconElement2;
        this.moreText = textWithOneIconElement3;
    }
}
