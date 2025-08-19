package com.ss.android.ugc.aweme.live.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class ShelfPopWindow implements Serializable {

    @SerializedName("discount_price")
    public final String discountPrice;

    @SerializedName("text")
    public final String text;

    public final ShelfPopWindow copy(String str, String str2) {
        return new ShelfPopWindow(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ShelfPopWindow)) {
            return false;
        }
        ShelfPopWindow shelfPopWindow = (ShelfPopWindow) obj;
        return Intrinsics.areEqual(this.text, shelfPopWindow.text) && Intrinsics.areEqual(this.discountPrice, shelfPopWindow.discountPrice);
    }

    public int hashCode() {
        String str = this.text;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.discountPrice;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShelfPopWindow(text=");
        sb.append(this.text);
        sb.append(", discountPrice=");
        sb.append(this.discountPrice);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getDiscountPrice() {
        return this.discountPrice;
    }

    public final String getText() {
        return this.text;
    }

    public ShelfPopWindow() {
        this(null, null);
    }

    public ShelfPopWindow(String str, String str2) {
        this.text = str;
        this.discountPrice = str2;
    }
}
