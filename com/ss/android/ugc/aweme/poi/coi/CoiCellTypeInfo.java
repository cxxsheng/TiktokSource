package com.ss.android.ugc.aweme.poi.coi;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.poi.model.PoiImageUrlModel;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class CoiCellTypeInfo implements Serializable {

    @SerializedName("icon_url")
    public final PoiImageUrlModel iconUrl;

    @SerializedName("style_type")
    public final String styleType;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public final String textContent;

    @SerializedName("type")
    public final String type;

    public final CoiCellTypeInfo copy(String str, String str2, String str3, PoiImageUrlModel poiImageUrlModel) {
        return new CoiCellTypeInfo(str, str2, str3, poiImageUrlModel);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CoiCellTypeInfo)) {
            return false;
        }
        CoiCellTypeInfo coiCellTypeInfo = (CoiCellTypeInfo) obj;
        return Intrinsics.areEqual(this.type, coiCellTypeInfo.type) && Intrinsics.areEqual(this.textContent, coiCellTypeInfo.textContent) && Intrinsics.areEqual(this.styleType, coiCellTypeInfo.styleType) && Intrinsics.areEqual(this.iconUrl, coiCellTypeInfo.iconUrl);
    }

    public int hashCode() {
        String str = this.type;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.textContent;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.styleType;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        PoiImageUrlModel poiImageUrlModel = this.iconUrl;
        return iHashCode3 + (poiImageUrlModel != null ? poiImageUrlModel.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CoiCellTypeInfo(type=");
        sb.append(this.type);
        sb.append(", textContent=");
        sb.append(this.textContent);
        sb.append(", styleType=");
        sb.append(this.styleType);
        sb.append(", iconUrl=");
        sb.append(this.iconUrl);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final PoiImageUrlModel getIconUrl() {
        return this.iconUrl;
    }

    public final String getStyleType() {
        return this.styleType;
    }

    public final String getTextContent() {
        return this.textContent;
    }

    public final String getType() {
        return this.type;
    }

    public CoiCellTypeInfo() {
        this(null, null, null, null);
    }

    public CoiCellTypeInfo(String str, String str2, String str3, PoiImageUrlModel poiImageUrlModel) {
        this.type = str;
        this.textContent = str2;
        this.styleType = str3;
        this.iconUrl = poiImageUrlModel;
    }
}
