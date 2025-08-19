package com.bytedance.locallife.model.poi.resp;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.poi.model.PoiImageUrlModel;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class PoiUgcBottomBarIconStruct implements Serializable {

    @SerializedName("icon_image_url")
    public final PoiImageUrlModel iconImageUrl;

    @SerializedName("redirect_url")
    public final String jumpUrl;

    @SerializedName("text")
    public final String text;

    @SerializedName("type")
    public final int type;

    public final PoiUgcBottomBarIconStruct copy(int i, String str, PoiImageUrlModel poiImageUrlModel, String str2) {
        return new PoiUgcBottomBarIconStruct(i, str, poiImageUrlModel, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PoiUgcBottomBarIconStruct)) {
            return false;
        }
        PoiUgcBottomBarIconStruct poiUgcBottomBarIconStruct = (PoiUgcBottomBarIconStruct) obj;
        return this.type == poiUgcBottomBarIconStruct.type && Intrinsics.areEqual(this.text, poiUgcBottomBarIconStruct.text) && Intrinsics.areEqual(this.iconImageUrl, poiUgcBottomBarIconStruct.iconImageUrl) && Intrinsics.areEqual(this.jumpUrl, poiUgcBottomBarIconStruct.jumpUrl);
    }

    public int hashCode() {
        int i = this.type * 31;
        String str = this.text;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        PoiImageUrlModel poiImageUrlModel = this.iconImageUrl;
        int iHashCode2 = (iHashCode + (poiImageUrlModel == null ? 0 : poiImageUrlModel.hashCode())) * 31;
        String str2 = this.jumpUrl;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PoiUgcBottomBarIconStruct(type=");
        sb.append(this.type);
        sb.append(", text=");
        sb.append(this.text);
        sb.append(", iconImageUrl=");
        sb.append(this.iconImageUrl);
        sb.append(", jumpUrl=");
        sb.append(this.jumpUrl);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final PoiImageUrlModel getIconImageUrl() {
        return this.iconImageUrl;
    }

    public final String getJumpUrl() {
        return this.jumpUrl;
    }

    public final String getText() {
        return this.text;
    }

    public final int getType() {
        return this.type;
    }

    public PoiUgcBottomBarIconStruct() {
        this(0, null, null, null);
    }

    public PoiUgcBottomBarIconStruct(int i, String str, PoiImageUrlModel poiImageUrlModel, String str2) {
        this.type = i;
        this.text = str;
        this.iconImageUrl = poiImageUrlModel;
        this.jumpUrl = str2;
    }
}
