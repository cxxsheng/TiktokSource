package com.bytedance.android.shopping.api.anchorv3;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class WireFrameSchemaInfo implements Serializable {

    @SerializedName("category")
    public final List<Integer> category;

    @SerializedName("guide_pic_34_url")
    public final String guidePic34Url;

    @SerializedName("half_pdp_optimize_style")
    public int halPdpOptimizeStyle;

    @SerializedName("insert_pic_scale")
    public final Float insertPicScale;

    @SerializedName("insert_pic_uri")
    public final String insertPicUri;

    @SerializedName("insert_pic_url")
    public final String insertPicUrl;

    @SerializedName("is_ab_match")
    public int isAbMatch;

    @SerializedName("main_pic_11_url")
    public final String mainPic11Url;

    @SerializedName("main_pic_34_count")
    public final int mainPic34Count;

    @SerializedName("main_pic_34_url")
    public final String mainPic34Url;

    @SerializedName("main_pic_scale")
    public final Float mainPicScale;

    @SerializedName("main_pic_url")
    public final String mainPicUrl;

    public final WireFrameSchemaInfo copy(Float f, List<Integer> list, String str, String str2, String str3, String str4, int i, int i2, int i3, String str5, Float f2, String str6) {
        return new WireFrameSchemaInfo(f, list, str, str2, str3, str4, i, i2, i3, str5, f2, str6);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof WireFrameSchemaInfo)) {
            return false;
        }
        WireFrameSchemaInfo wireFrameSchemaInfo = (WireFrameSchemaInfo) obj;
        return Intrinsics.areEqual((Object) this.mainPicScale, (Object) wireFrameSchemaInfo.mainPicScale) && Intrinsics.areEqual(this.category, wireFrameSchemaInfo.category) && Intrinsics.areEqual(this.mainPicUrl, wireFrameSchemaInfo.mainPicUrl) && Intrinsics.areEqual(this.mainPic11Url, wireFrameSchemaInfo.mainPic11Url) && Intrinsics.areEqual(this.mainPic34Url, wireFrameSchemaInfo.mainPic34Url) && Intrinsics.areEqual(this.guidePic34Url, wireFrameSchemaInfo.guidePic34Url) && this.mainPic34Count == wireFrameSchemaInfo.mainPic34Count && this.isAbMatch == wireFrameSchemaInfo.isAbMatch && this.halPdpOptimizeStyle == wireFrameSchemaInfo.halPdpOptimizeStyle && Intrinsics.areEqual(this.insertPicUrl, wireFrameSchemaInfo.insertPicUrl) && Intrinsics.areEqual((Object) this.insertPicScale, (Object) wireFrameSchemaInfo.insertPicScale) && Intrinsics.areEqual(this.insertPicUri, wireFrameSchemaInfo.insertPicUri);
    }

    public int hashCode() {
        Float f = this.mainPicScale;
        int iHashCode = (f == null ? 0 : f.hashCode()) * 31;
        List<Integer> list = this.category;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        String str = this.mainPicUrl;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.mainPic11Url;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.mainPic34Url;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.guidePic34Url;
        int iHashCode6 = (((((((iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31) + this.mainPic34Count) * 31) + this.isAbMatch) * 31) + this.halPdpOptimizeStyle) * 31;
        String str5 = this.insertPicUrl;
        int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Float f2 = this.insertPicScale;
        int iHashCode8 = (iHashCode7 + (f2 == null ? 0 : f2.hashCode())) * 31;
        String str6 = this.insertPicUri;
        return iHashCode8 + (str6 != null ? str6.hashCode() : 0);
    }

    public String toString() {
        return "WireFrameSchemaInfo(mainPicScale=" + this.mainPicScale + ", category=" + this.category + ", mainPicUrl=" + this.mainPicUrl + ", mainPic11Url=" + this.mainPic11Url + ", mainPic34Url=" + this.mainPic34Url + ", guidePic34Url=" + this.guidePic34Url + ", mainPic34Count=" + this.mainPic34Count + ", isAbMatch=" + this.isAbMatch + ", halPdpOptimizeStyle=" + this.halPdpOptimizeStyle + ", insertPicUrl=" + this.insertPicUrl + ", insertPicScale=" + this.insertPicScale + ", insertPicUri=" + this.insertPicUri + ')';
    }

    public final List<Integer> getCategory() {
        return this.category;
    }

    public final String getGuidePic34Url() {
        return this.guidePic34Url;
    }

    public final int getHalPdpOptimizeStyle() {
        return this.halPdpOptimizeStyle;
    }

    public final Float getInsertPicScale() {
        return this.insertPicScale;
    }

    public final String getInsertPicUri() {
        return this.insertPicUri;
    }

    public final String getInsertPicUrl() {
        return this.insertPicUrl;
    }

    public final String getMainPic11Url() {
        return this.mainPic11Url;
    }

    public final int getMainPic34Count() {
        return this.mainPic34Count;
    }

    public final String getMainPic34Url() {
        return this.mainPic34Url;
    }

    public final Float getMainPicScale() {
        return this.mainPicScale;
    }

    public final String getMainPicUrl() {
        return this.mainPicUrl;
    }

    public final int isAbMatch() {
        return this.isAbMatch;
    }

    public final String getPreferMainPicUrl() {
        String str = this.mainPic11Url;
        if (str == null) {
            return this.mainPicUrl;
        }
        return str;
    }

    public WireFrameSchemaInfo() {
        this(null, null, null, null, null, null, 0, 0, 0, null, null, null);
    }

    public final void setAbMatch(int i) {
        this.isAbMatch = i;
    }

    public final void setHalPdpOptimizeStyle(int i) {
        this.halPdpOptimizeStyle = i;
    }

    public WireFrameSchemaInfo(Float f, List<Integer> list, String str, String str2, String str3, String str4, int i, int i2, int i3, String str5, Float f2, String str6) {
        this.mainPicScale = f;
        this.category = list;
        this.mainPicUrl = str;
        this.mainPic11Url = str2;
        this.mainPic34Url = str3;
        this.guidePic34Url = str4;
        this.mainPic34Count = i;
        this.isAbMatch = i2;
        this.halPdpOptimizeStyle = i3;
        this.insertPicUrl = str5;
        this.insertPicScale = f2;
        this.insertPicUri = str6;
    }
}
