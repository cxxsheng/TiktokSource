package com.bytedance.ies.ugc.aweme.book.book.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class HeaderInfo {

    @SerializedName("book")
    public final BookInfo book;

    public final HeaderInfo copy(BookInfo bookInfo) {
        return new HeaderInfo(bookInfo);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof HeaderInfo) && Intrinsics.areEqual(this.book, ((HeaderInfo) obj).book);
    }

    public int hashCode() {
        BookInfo bookInfo = this.book;
        if (bookInfo == null) {
            return 0;
        }
        return bookInfo.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HeaderInfo(book=");
        sb.append(this.book);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final BookInfo getBook() {
        return this.book;
    }

    public HeaderInfo() {
        this(null);
    }

    public HeaderInfo(BookInfo bookInfo) {
        this.book = bookInfo;
    }
}
