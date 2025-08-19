package com.bytedance.ies.ugc.aweme.learning.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class BookAweme implements Serializable {

    @SerializedName("book_msg")
    public final BookStruct bookMsg;

    @SerializedName("detail_schema")
    public final String detailSchema;

    @SerializedName("item")
    public final Aweme item;

    @SerializedName("shoot_schema")
    public final String shootSchema;

    public final BookAweme copy(Aweme aweme, BookStruct bookStruct, String str, String str2) {
        return new BookAweme(aweme, bookStruct, str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BookAweme)) {
            return false;
        }
        BookAweme bookAweme = (BookAweme) obj;
        return Intrinsics.areEqual(this.item, bookAweme.item) && Intrinsics.areEqual(this.bookMsg, bookAweme.bookMsg) && Intrinsics.areEqual(this.detailSchema, bookAweme.detailSchema) && Intrinsics.areEqual(this.shootSchema, bookAweme.shootSchema);
    }

    public int hashCode() {
        Aweme aweme = this.item;
        int iHashCode = (aweme == null ? 0 : aweme.hashCode()) * 31;
        BookStruct bookStruct = this.bookMsg;
        int iHashCode2 = (iHashCode + (bookStruct == null ? 0 : bookStruct.hashCode())) * 31;
        String str = this.detailSchema;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.shootSchema;
        return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BookAweme(item=");
        sb.append(this.item);
        sb.append(", bookMsg=");
        sb.append(this.bookMsg);
        sb.append(", detailSchema=");
        sb.append(this.detailSchema);
        sb.append(", shootSchema=");
        sb.append(this.shootSchema);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final BookStruct getBookMsg() {
        return this.bookMsg;
    }

    public final String getDetailSchema() {
        return this.detailSchema;
    }

    public final Aweme getItem() {
        return this.item;
    }

    public final String getShootSchema() {
        return this.shootSchema;
    }

    public BookAweme() {
        this(null, null, null, null);
    }

    public BookAweme(Aweme aweme, BookStruct bookStruct, String str, String str2) {
        this.item = aweme;
        this.bookMsg = bookStruct;
        this.detailSchema = str;
        this.shootSchema = str2;
    }
}
