package com.bytedance.locallife.host.poi.view.tempo.widget;

import X.C1878350ys2;
import X.C1878360ys3;
import X.C1878440ysB;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class PoiHonorTag extends C1878440ysB implements Serializable {

    @SerializedName("background_color")
    public final List<String> backgroundColor;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public final String content;

    @SerializedName("content_color")
    public final List<String> contentColor;

    @SerializedName("icon_info")
    public final C1878350ys2 iconInfo;

    @SerializedName("image_url")
    public final String imageUrl;

    @SerializedName("suffix_image")
    public final C1878360ys3 suffixImage;

    @SerializedName("tag_id")
    public final Integer tagId;

    @SerializedName("tag_num")
    public final Integer tagNum;

    @SerializedName("tag_type")
    public final String tagType;

    @SerializedName("type")
    public final Integer type;

    @SerializedName("url")
    public final String url;

    public final PoiHonorTag copy(String str, Integer num, String str2, Integer num2, Integer num3, String str3, List<String> list, List<String> list2, C1878350ys2 c1878350ys2, C1878360ys3 c1878360ys3, String str4) {
        return new PoiHonorTag(str, num, str2, num2, num3, str3, list, list2, c1878350ys2, c1878360ys3, str4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PoiHonorTag)) {
            return false;
        }
        PoiHonorTag poiHonorTag = (PoiHonorTag) obj;
        return Intrinsics.areEqual(this.url, poiHonorTag.url) && Intrinsics.areEqual(this.tagNum, poiHonorTag.tagNum) && Intrinsics.areEqual(this.tagType, poiHonorTag.tagType) && Intrinsics.areEqual(this.tagId, poiHonorTag.tagId) && Intrinsics.areEqual(this.type, poiHonorTag.type) && Intrinsics.areEqual(this.content, poiHonorTag.content) && Intrinsics.areEqual(this.contentColor, poiHonorTag.contentColor) && Intrinsics.areEqual(this.backgroundColor, poiHonorTag.backgroundColor) && Intrinsics.areEqual(this.iconInfo, poiHonorTag.iconInfo) && Intrinsics.areEqual(this.suffixImage, poiHonorTag.suffixImage) && Intrinsics.areEqual(this.imageUrl, poiHonorTag.imageUrl);
    }

    public int hashCode() {
        String str = this.url;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.tagNum;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.tagType;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num2 = this.tagId;
        int iHashCode4 = (iHashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.type;
        int iHashCode5 = (iHashCode4 + (num3 == null ? 0 : num3.hashCode())) * 31;
        String str3 = this.content;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        List<String> list = this.contentColor;
        int iHashCode7 = (iHashCode6 + (list == null ? 0 : list.hashCode())) * 31;
        List<String> list2 = this.backgroundColor;
        int iHashCode8 = (iHashCode7 + (list2 == null ? 0 : list2.hashCode())) * 31;
        C1878350ys2 c1878350ys2 = this.iconInfo;
        int iHashCode9 = (iHashCode8 + (c1878350ys2 == null ? 0 : c1878350ys2.hashCode())) * 31;
        C1878360ys3 c1878360ys3 = this.suffixImage;
        int iHashCode10 = (iHashCode9 + (c1878360ys3 == null ? 0 : c1878360ys3.hashCode())) * 31;
        String str4 = this.imageUrl;
        return iHashCode10 + (str4 != null ? str4.hashCode() : 0);
    }

    public String toString() {
        return "PoiHonorTag(url=" + this.url + ", tagNum=" + this.tagNum + ", tagType=" + this.tagType + ", tagId=" + this.tagId + ", type=" + this.type + ", content=" + this.content + ", contentColor=" + this.contentColor + ", backgroundColor=" + this.backgroundColor + ", iconInfo=" + this.iconInfo + ", suffixImage=" + this.suffixImage + ", imageUrl=" + this.imageUrl + ')';
    }

    public final List<String> getBackgroundColor() {
        return this.backgroundColor;
    }

    public final String getContent() {
        return this.content;
    }

    public final List<String> getContentColor() {
        return this.contentColor;
    }

    public final C1878350ys2 getIconInfo() {
        return this.iconInfo;
    }

    public final String getImageUrl() {
        return this.imageUrl;
    }

    public final C1878360ys3 getSuffixImage() {
        return this.suffixImage;
    }

    public final Integer getTagId() {
        return this.tagId;
    }

    public final Integer getTagNum() {
        return this.tagNum;
    }

    public final String getTagType() {
        return this.tagType;
    }

    public final Integer getType() {
        return this.type;
    }

    public final String getUrl() {
        return this.url;
    }

    public PoiHonorTag(String str, Integer num, String str2, Integer num2, Integer num3, String str3, List<String> list, List<String> list2, C1878350ys2 c1878350ys2, C1878360ys3 c1878360ys3, String str4) {
        super(0, -1);
        this.url = str;
        this.tagNum = num;
        this.tagType = str2;
        this.tagId = num2;
        this.type = num3;
        this.content = str3;
        this.contentColor = list;
        this.backgroundColor = list2;
        this.iconInfo = c1878350ys2;
        this.suffixImage = c1878360ys3;
        this.imageUrl = str4;
    }
}
