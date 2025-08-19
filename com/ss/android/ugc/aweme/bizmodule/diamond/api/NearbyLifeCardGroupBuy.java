package com.ss.android.ugc.aweme.bizmodule.diamond.api;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class NearbyLifeCardGroupBuy {

    @SerializedName("items")
    public final List<Object> items;

    @SerializedName("non_fixed_element_title")
    public final String nonFixedElementTitle;

    @SerializedName("non_fixed_element_title_bgcolor")
    public final String nonFixedElementTitleBgColor;

    @SerializedName("schema")
    public final String schema;

    @SerializedName("show_name")
    public final String showName;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String title;

    public final NearbyLifeCardGroupBuy copy(String str, String str2, String str3, String str4, List<Object> list, String str5) {
        return new NearbyLifeCardGroupBuy(str, str2, str3, str4, list, str5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NearbyLifeCardGroupBuy)) {
            return false;
        }
        NearbyLifeCardGroupBuy nearbyLifeCardGroupBuy = (NearbyLifeCardGroupBuy) obj;
        return Intrinsics.areEqual(this.title, nearbyLifeCardGroupBuy.title) && Intrinsics.areEqual(this.schema, nearbyLifeCardGroupBuy.schema) && Intrinsics.areEqual(this.nonFixedElementTitle, nearbyLifeCardGroupBuy.nonFixedElementTitle) && Intrinsics.areEqual(this.nonFixedElementTitleBgColor, nearbyLifeCardGroupBuy.nonFixedElementTitleBgColor) && Intrinsics.areEqual(this.items, nearbyLifeCardGroupBuy.items) && Intrinsics.areEqual(this.showName, nearbyLifeCardGroupBuy.showName);
    }

    public int hashCode() {
        String str = this.title;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.schema;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.nonFixedElementTitle;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.nonFixedElementTitleBgColor;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        List<Object> list = this.items;
        int iHashCode5 = (iHashCode4 + (list == null ? 0 : list.hashCode())) * 31;
        String str5 = this.showName;
        return iHashCode5 + (str5 != null ? str5.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NearbyLifeCardGroupBuy(title=");
        sb.append(this.title);
        sb.append(", schema=");
        sb.append(this.schema);
        sb.append(", nonFixedElementTitle=");
        sb.append(this.nonFixedElementTitle);
        sb.append(", nonFixedElementTitleBgColor=");
        sb.append(this.nonFixedElementTitleBgColor);
        sb.append(", items=");
        sb.append(this.items);
        sb.append(", showName=");
        sb.append(this.showName);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<Object> getItems() {
        return this.items;
    }

    public final String getNonFixedElementTitle() {
        return this.nonFixedElementTitle;
    }

    public final String getNonFixedElementTitleBgColor() {
        return this.nonFixedElementTitleBgColor;
    }

    public final String getSchema() {
        return this.schema;
    }

    public final String getShowName() {
        return this.showName;
    }

    public final String getTitle() {
        return this.title;
    }

    public NearbyLifeCardGroupBuy() {
        this(null, null, null, null, null, "");
    }

    public NearbyLifeCardGroupBuy(String str, String str2, String str3, String str4, List<Object> list, String str5) {
        this.title = str;
        this.schema = str2;
        this.nonFixedElementTitle = str3;
        this.nonFixedElementTitleBgColor = str4;
        this.items = list;
        this.showName = str5;
    }
}
