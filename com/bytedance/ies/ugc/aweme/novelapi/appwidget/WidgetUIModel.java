package com.bytedance.ies.ugc.aweme.novelapi.appwidget;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class WidgetUIModel {
    public final Book book;
    public final Gold gold;
    public final transient int[] widgets;

    public final WidgetUIModel copy(Book book, Gold gold, int[] iArr) {
        return new WidgetUIModel(book, gold, iArr);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof WidgetUIModel)) {
            return false;
        }
        WidgetUIModel widgetUIModel = (WidgetUIModel) obj;
        return Intrinsics.areEqual(this.book, widgetUIModel.book) && Intrinsics.areEqual(this.gold, widgetUIModel.gold) && Intrinsics.areEqual(this.widgets, widgetUIModel.widgets);
    }

    public int hashCode() {
        Book book = this.book;
        int iHashCode = (book == null ? 0 : book.hashCode()) * 31;
        Gold gold = this.gold;
        int iHashCode2 = (iHashCode + (gold == null ? 0 : gold.hashCode())) * 31;
        int[] iArr = this.widgets;
        return iHashCode2 + (iArr != null ? Arrays.hashCode(iArr) : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("WidgetUIModel(book=");
        sb.append(this.book);
        sb.append(", gold=");
        sb.append(this.gold);
        sb.append(", widgets=");
        sb.append(Arrays.toString(this.widgets));
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Book getBook() {
        return this.book;
    }

    public final Gold getGold() {
        return this.gold;
    }

    public final int[] getWidgets() {
        return this.widgets;
    }

    public WidgetUIModel(Book book, Gold gold) {
        this(book, gold, null);
    }

    public WidgetUIModel(Book book, Gold gold, int[] iArr) {
        this.book = book;
        this.gold = gold;
        this.widgets = iArr;
    }
}
