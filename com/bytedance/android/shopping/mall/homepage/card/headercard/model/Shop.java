package com.bytedance.android.shopping.mall.homepage.card.headercard.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class Shop {

    @SerializedName("link")
    public final String link;

    @SerializedName("name")
    public final String name;

    @SerializedName("rec_tags")
    public final List<Object> recTags;

    public final Shop copy(String str, String str2, List<Object> list) {
        return new Shop(str, str2, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Shop)) {
            return false;
        }
        Shop shop = (Shop) obj;
        return Intrinsics.areEqual(this.link, shop.link) && Intrinsics.areEqual(this.name, shop.name) && Intrinsics.areEqual(this.recTags, shop.recTags);
    }

    public int hashCode() {
        String str = this.link;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.name;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<Object> list = this.recTags;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Shop(link=");
        sb.append(this.link);
        sb.append(", name=");
        sb.append(this.name);
        sb.append(", recTags=");
        sb.append(this.recTags);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getLink() {
        return this.link;
    }

    public final String getName() {
        return this.name;
    }

    public final List<Object> getRecTags() {
        return this.recTags;
    }

    public Shop() {
        this(null, null, null);
    }

    public Shop(String str, String str2, List<Object> list) {
        this.link = str;
        this.name = str2;
        this.recTags = list;
    }
}
