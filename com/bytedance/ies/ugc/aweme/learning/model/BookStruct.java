package com.bytedance.ies.ugc.aweme.learning.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class BookStruct implements Serializable {

    @SerializedName("book_id")
    public final String bookId;

    @SerializedName("cover_url")
    public final String coverUrl;

    @SerializedName("douban_score")
    public final Float doubanScore;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String title;

    public final BookStruct copy(String str, String str2, String str3, Float f) {
        return new BookStruct(str, str2, str3, f);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BookStruct)) {
            return false;
        }
        BookStruct bookStruct = (BookStruct) obj;
        return Intrinsics.areEqual(this.bookId, bookStruct.bookId) && Intrinsics.areEqual(this.title, bookStruct.title) && Intrinsics.areEqual(this.coverUrl, bookStruct.coverUrl) && Intrinsics.areEqual((Object) this.doubanScore, (Object) bookStruct.doubanScore);
    }

    public int hashCode() {
        String str = this.bookId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.title;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.coverUrl;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Float f = this.doubanScore;
        return iHashCode3 + (f != null ? f.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BookStruct(bookId=");
        sb.append(this.bookId);
        sb.append(", title=");
        sb.append(this.title);
        sb.append(", coverUrl=");
        sb.append(this.coverUrl);
        sb.append(", doubanScore=");
        sb.append(this.doubanScore);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getBookId() {
        return this.bookId;
    }

    public final String getCoverUrl() {
        return this.coverUrl;
    }

    public final Float getDoubanScore() {
        return this.doubanScore;
    }

    public final String getTitle() {
        return this.title;
    }

    public BookStruct() {
        this(null, null, null, null);
    }

    public BookStruct(String str, String str2, String str3, Float f) {
        this.bookId = str;
        this.title = str2;
        this.coverUrl = str3;
        this.doubanScore = f;
    }
}
