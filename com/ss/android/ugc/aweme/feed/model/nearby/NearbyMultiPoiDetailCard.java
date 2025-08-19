package com.ss.android.ugc.aweme.feed.model.nearby;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.model.poi.SimplePoiInfoStruct;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class NearbyMultiPoiDetailCard implements Serializable {

    @SerializedName("first_title")
    public final String firstTitle;

    @SerializedName("jump_url")
    public final String jumpUrl;

    @SerializedName("poi_card_id")
    public final String poiCardId;

    @SerializedName("second_title")
    public final String secondTitle;

    @SerializedName("simple_poi_info")
    public final List<SimplePoiInfoStruct> simplePoiInfos;

    @SerializedName("subtitle")
    public final String subtitle;

    @SerializedName("ui_style")
    public final int uiStyle;

    @SerializedName("ui_style_bg")
    public final int uiStyleBgAB;

    public final NearbyMultiPoiDetailCard copy(List<? extends SimplePoiInfoStruct> list, String str, String str2, String str3, String str4, int i, String str5, int i2) {
        return new NearbyMultiPoiDetailCard(list, str, str2, str3, str4, i, str5, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NearbyMultiPoiDetailCard)) {
            return false;
        }
        NearbyMultiPoiDetailCard nearbyMultiPoiDetailCard = (NearbyMultiPoiDetailCard) obj;
        return Intrinsics.areEqual(this.simplePoiInfos, nearbyMultiPoiDetailCard.simplePoiInfos) && Intrinsics.areEqual(this.firstTitle, nearbyMultiPoiDetailCard.firstTitle) && Intrinsics.areEqual(this.secondTitle, nearbyMultiPoiDetailCard.secondTitle) && Intrinsics.areEqual(this.subtitle, nearbyMultiPoiDetailCard.subtitle) && Intrinsics.areEqual(this.jumpUrl, nearbyMultiPoiDetailCard.jumpUrl) && this.uiStyle == nearbyMultiPoiDetailCard.uiStyle && Intrinsics.areEqual(this.poiCardId, nearbyMultiPoiDetailCard.poiCardId) && this.uiStyleBgAB == nearbyMultiPoiDetailCard.uiStyleBgAB;
    }

    public int hashCode() {
        List<SimplePoiInfoStruct> list = this.simplePoiInfos;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        String str = this.firstTitle;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.secondTitle;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.subtitle;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.jumpUrl;
        int iHashCode5 = (((iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31) + this.uiStyle) * 31;
        String str5 = this.poiCardId;
        return ((iHashCode5 + (str5 != null ? str5.hashCode() : 0)) * 31) + this.uiStyleBgAB;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NearbyMultiPoiDetailCard(simplePoiInfos=");
        sb.append(this.simplePoiInfos);
        sb.append(", firstTitle=");
        sb.append(this.firstTitle);
        sb.append(", secondTitle=");
        sb.append(this.secondTitle);
        sb.append(", subtitle=");
        sb.append(this.subtitle);
        sb.append(", jumpUrl=");
        sb.append(this.jumpUrl);
        sb.append(", uiStyle=");
        sb.append(this.uiStyle);
        sb.append(", poiCardId=");
        sb.append(this.poiCardId);
        sb.append(", uiStyleBgAB=");
        sb.append(this.uiStyleBgAB);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getFirstTitle() {
        return this.firstTitle;
    }

    public final String getJumpUrl() {
        return this.jumpUrl;
    }

    public final String getPoiCardId() {
        return this.poiCardId;
    }

    public final String getSecondTitle() {
        return this.secondTitle;
    }

    public final List<SimplePoiInfoStruct> getSimplePoiInfos() {
        return this.simplePoiInfos;
    }

    public final String getSubtitle() {
        return this.subtitle;
    }

    public final int getUiStyle() {
        return this.uiStyle;
    }

    public final int getUiStyleBgAB() {
        return this.uiStyleBgAB;
    }

    public NearbyMultiPoiDetailCard() {
        this(null, null, null, null, null, UiStyle.NORMAL.getValue(), null, UiStyleBgAB.NORMAL.getValue());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public NearbyMultiPoiDetailCard(List<? extends SimplePoiInfoStruct> list, String str, String str2, String str3, String str4, int i, String str5, int i2) {
        this.simplePoiInfos = list;
        this.firstTitle = str;
        this.secondTitle = str2;
        this.subtitle = str3;
        this.jumpUrl = str4;
        this.uiStyle = i;
        this.poiCardId = str5;
        this.uiStyleBgAB = i2;
    }
}
