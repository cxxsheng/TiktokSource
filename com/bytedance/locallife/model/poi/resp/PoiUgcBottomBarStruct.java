package com.bytedance.locallife.model.poi.resp;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.poi.model.PoiImageUrlModel;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class PoiUgcBottomBarStruct implements Serializable {

    @SerializedName("background_image_dark_theme_url")
    public final PoiImageUrlModel backgroundDarkImageUrl;

    @SerializedName("background_image_url")
    public final PoiImageUrlModel backgroundImageUrl;

    @SerializedName("has_user_rated")
    public final boolean hasUserRated;

    @SerializedName("icons")
    public final List<PoiUgcBottomBarIconStruct> iconList;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String title;

    public final PoiUgcBottomBarStruct copy(List<PoiUgcBottomBarIconStruct> list, PoiImageUrlModel poiImageUrlModel, PoiImageUrlModel poiImageUrlModel2, String str, boolean z) {
        return new PoiUgcBottomBarStruct(list, poiImageUrlModel, poiImageUrlModel2, str, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PoiUgcBottomBarStruct)) {
            return false;
        }
        PoiUgcBottomBarStruct poiUgcBottomBarStruct = (PoiUgcBottomBarStruct) obj;
        return Intrinsics.areEqual(this.iconList, poiUgcBottomBarStruct.iconList) && Intrinsics.areEqual(this.backgroundImageUrl, poiUgcBottomBarStruct.backgroundImageUrl) && Intrinsics.areEqual(this.backgroundDarkImageUrl, poiUgcBottomBarStruct.backgroundDarkImageUrl) && Intrinsics.areEqual(this.title, poiUgcBottomBarStruct.title) && this.hasUserRated == poiUgcBottomBarStruct.hasUserRated;
    }

    public int hashCode() {
        List<PoiUgcBottomBarIconStruct> list = this.iconList;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        PoiImageUrlModel poiImageUrlModel = this.backgroundImageUrl;
        int iHashCode2 = (iHashCode + (poiImageUrlModel == null ? 0 : poiImageUrlModel.hashCode())) * 31;
        PoiImageUrlModel poiImageUrlModel2 = this.backgroundDarkImageUrl;
        int iHashCode3 = (iHashCode2 + (poiImageUrlModel2 == null ? 0 : poiImageUrlModel2.hashCode())) * 31;
        String str = this.title;
        return ((iHashCode3 + (str != null ? str.hashCode() : 0)) * 31) + (this.hasUserRated ? 1231 : 1237);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PoiUgcBottomBarStruct(iconList=");
        sb.append(this.iconList);
        sb.append(", backgroundImageUrl=");
        sb.append(this.backgroundImageUrl);
        sb.append(", backgroundDarkImageUrl=");
        sb.append(this.backgroundDarkImageUrl);
        sb.append(", title=");
        sb.append(this.title);
        sb.append(", hasUserRated=");
        sb.append(this.hasUserRated);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final PoiImageUrlModel getBackgroundDarkImageUrl() {
        return this.backgroundDarkImageUrl;
    }

    public final PoiImageUrlModel getBackgroundImageUrl() {
        return this.backgroundImageUrl;
    }

    public final boolean getHasUserRated() {
        return this.hasUserRated;
    }

    public final List<PoiUgcBottomBarIconStruct> getIconList() {
        return this.iconList;
    }

    public final String getTitle() {
        return this.title;
    }

    public PoiUgcBottomBarStruct() {
        this(null, null, null, null, false);
    }

    public PoiUgcBottomBarStruct(List<PoiUgcBottomBarIconStruct> list, PoiImageUrlModel poiImageUrlModel, PoiImageUrlModel poiImageUrlModel2, String str, boolean z) {
        this.iconList = list;
        this.backgroundImageUrl = poiImageUrlModel;
        this.backgroundDarkImageUrl = poiImageUrlModel2;
        this.title = str;
        this.hasUserRated = z;
    }
}
