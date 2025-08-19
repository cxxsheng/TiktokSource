package com.bytedance.ies.ugc.aweme.book.book.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class BookUserCommentStruct {

    @SerializedName("cid")
    public String cid;

    @SerializedName("default_text")
    public Integer defaultText;

    @SerializedName("rating")
    public Float rating;

    @SerializedName("text")
    public String text;

    public final BookUserCommentStruct copy(String str, String str2, Float f, Integer num) {
        return new BookUserCommentStruct(str, str2, f, num);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BookUserCommentStruct)) {
            return false;
        }
        BookUserCommentStruct bookUserCommentStruct = (BookUserCommentStruct) obj;
        return Intrinsics.areEqual(this.cid, bookUserCommentStruct.cid) && Intrinsics.areEqual(this.text, bookUserCommentStruct.text) && Intrinsics.areEqual((Object) this.rating, (Object) bookUserCommentStruct.rating) && Intrinsics.areEqual(this.defaultText, bookUserCommentStruct.defaultText);
    }

    public int hashCode() {
        String str = this.cid;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.text;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Float f = this.rating;
        int iHashCode3 = (iHashCode2 + (f == null ? 0 : f.hashCode())) * 31;
        Integer num = this.defaultText;
        return iHashCode3 + (num != null ? num.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BookUserCommentStruct(cid=");
        sb.append(this.cid);
        sb.append(", text=");
        sb.append(this.text);
        sb.append(", rating=");
        sb.append(this.rating);
        sb.append(", defaultText=");
        sb.append(this.defaultText);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getCid() {
        return this.cid;
    }

    public final Integer getDefaultText() {
        return this.defaultText;
    }

    public final Float getRating() {
        return this.rating;
    }

    public final String getText() {
        return this.text;
    }

    public BookUserCommentStruct() {
        this(null, null, null, null);
    }

    public final void setCid(String str) {
        this.cid = str;
    }

    public final void setDefaultText(Integer num) {
        this.defaultText = num;
    }

    public final void setRating(Float f) {
        this.rating = f;
    }

    public final void setText(String str) {
        this.text = str;
    }

    public BookUserCommentStruct(String str, String str2, Float f, Integer num) {
        this.cid = str;
        this.text = str2;
        this.rating = f;
        this.defaultText = num;
    }
}
