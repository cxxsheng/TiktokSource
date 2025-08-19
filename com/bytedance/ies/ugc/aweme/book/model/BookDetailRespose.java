package com.bytedance.ies.ugc.aweme.book.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class BookDetailRespose extends CommonResponse {

    @SerializedName("aweme_list")
    public final List<BookAweme> a;

    @SerializedName("watch_book_id")
    public final String b;

    @SerializedName("watch_offset")
    public final int c;

    @SerializedName("book_offset")
    public final int d;

    @SerializedName("has_more")
    public final boolean e;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BookDetailRespose)) {
            return false;
        }
        BookDetailRespose bookDetailRespose = (BookDetailRespose) obj;
        return Intrinsics.areEqual(this.a, bookDetailRespose.a) && Intrinsics.areEqual(this.b, bookDetailRespose.b) && this.c == bookDetailRespose.c && this.d == bookDetailRespose.d && this.e == bookDetailRespose.e;
    }

    public final int hashCode() {
        List<BookAweme> list = this.a;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        String str = this.b;
        return ((((((iHashCode + (str != null ? str.hashCode() : 0)) * 31) + this.c) * 31) + this.d) * 31) + (this.e ? 1231 : 1237);
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BookDetailRespose(bookAweme=");
        sb.append(this.a);
        sb.append(", watchBookId=");
        sb.append(this.b);
        sb.append(", watchOffset=");
        sb.append(this.c);
        sb.append(", bookOffset=");
        sb.append(this.d);
        sb.append(", hasMore=");
        sb.append(this.e);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<BookAweme> LJJLIIIJLJLI() {
        return this.a;
    }

    public final int LJJLIIIJLLLLLLLZ() {
        return this.d;
    }

    public final String LJJLIIJ() {
        return this.b;
    }

    public final int LJJLJ() {
        return this.c;
    }

    public final boolean getHasMore() {
        return this.e;
    }

    public BookDetailRespose() {
        this(null, "", 0, 0, false);
    }

    public BookDetailRespose(List<BookAweme> list, String str, int i, int i2, boolean z) {
        this.a = list;
        this.b = str;
        this.c = i;
        this.d = i2;
        this.e = z;
    }
}
