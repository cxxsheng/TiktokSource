package com.bytedance.ies.ugc.aweme.book.book.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class BookInfo {

    @SerializedName("author")
    public final String book;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String title;

    public final BookInfo copy(String str, String str2) {
        return new BookInfo(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BookInfo)) {
            return false;
        }
        BookInfo bookInfo = (BookInfo) obj;
        return Intrinsics.areEqual(this.book, bookInfo.book) && Intrinsics.areEqual(this.title, bookInfo.title);
    }

    public int hashCode() {
        String str = this.book;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.title;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BookInfo(book=");
        sb.append(this.book);
        sb.append(", title=");
        sb.append(this.title);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getBook() {
        return this.book;
    }

    public final String getTitle() {
        return this.title;
    }

    public BookInfo() {
        this(null, null);
    }

    public BookInfo(String str, String str2) {
        this.book = str;
        this.title = str2;
    }
}
