package com.bytedance.ies.ugc.aweme.novelapi.appwidget;

import android.graphics.Bitmap;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class Book {
    public final String actionDesc;
    public final transient Bitmap bookCoverBitmap;
    public final String bookCoverUrl;
    public final String bookName;
    public final String iconTitle;
    public final String intro;
    public final String schema;
    public final String tag;

    public final Book copy(String str, Bitmap bitmap, String str2, String str3, String str4, String str5, String str6, String str7) {
        return new Book(str, bitmap, str2, str3, str4, str5, str6, str7);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Book)) {
            return false;
        }
        Book book = (Book) obj;
        return Intrinsics.areEqual(this.bookCoverUrl, book.bookCoverUrl) && Intrinsics.areEqual(this.bookCoverBitmap, book.bookCoverBitmap) && Intrinsics.areEqual(this.tag, book.tag) && Intrinsics.areEqual(this.bookName, book.bookName) && Intrinsics.areEqual(this.iconTitle, book.iconTitle) && Intrinsics.areEqual(this.intro, book.intro) && Intrinsics.areEqual(this.schema, book.schema) && Intrinsics.areEqual(this.actionDesc, book.actionDesc);
    }

    public int hashCode() {
        String str = this.bookCoverUrl;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Bitmap bitmap = this.bookCoverBitmap;
        int iHashCode2 = (iHashCode + (bitmap == null ? 0 : bitmap.hashCode())) * 31;
        String str2 = this.tag;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.bookName;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.iconTitle;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.intro;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.schema;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.actionDesc;
        return iHashCode7 + (str7 != null ? str7.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Book(bookCoverUrl=");
        sb.append(this.bookCoverUrl);
        sb.append(", bookCoverBitmap=");
        sb.append(this.bookCoverBitmap);
        sb.append(", tag=");
        sb.append(this.tag);
        sb.append(", bookName=");
        sb.append(this.bookName);
        sb.append(", iconTitle=");
        sb.append(this.iconTitle);
        sb.append(", intro=");
        sb.append(this.intro);
        sb.append(", schema=");
        sb.append(this.schema);
        sb.append(", actionDesc=");
        sb.append(this.actionDesc);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getActionDesc() {
        return this.actionDesc;
    }

    public final Bitmap getBookCoverBitmap() {
        return this.bookCoverBitmap;
    }

    public final String getBookCoverUrl() {
        return this.bookCoverUrl;
    }

    public final String getBookName() {
        return this.bookName;
    }

    public final String getIconTitle() {
        return this.iconTitle;
    }

    public final String getIntro() {
        return this.intro;
    }

    public final String getSchema() {
        return this.schema;
    }

    public final String getTag() {
        return this.tag;
    }

    public Book(String str, Bitmap bitmap, String str2, String str3, String str4, String str5, String str6, String str7) {
        this.bookCoverUrl = str;
        this.bookCoverBitmap = bitmap;
        this.tag = str2;
        this.bookName = str3;
        this.iconTitle = str4;
        this.intro = str5;
        this.schema = str6;
        this.actionDesc = str7;
    }
}
