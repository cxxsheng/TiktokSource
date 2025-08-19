package com.ss.android.ugc.aweme.feed.model.poi;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class LifeFeedSpuBackground implements Serializable, Parcelable {
    public static final Parcelable.Creator<LifeFeedSpuBackground> CREATOR = new C445510HSg(LifeFeedSpuBackground.class);

    @SerializedName("background_head_image")
    public UrlModel backgroundHeadImage;

    @SerializedName("background_image")
    public UrlModel backgroundImage;

    @SerializedName("background_lynx_url")
    public String backgroundLynxUrl;

    @SerializedName("background_middle_image")
    public UrlModel backgroundMiddleImage;

    @SerializedName("bullet_comment_colors")
    public List<String> bulletCommentColors;

    @SerializedName("default_background_colors")
    public List<String> defaultBgColors;

    @SerializedName("default_background_positions")
    public List<Float> defaultBgPositions;

    @SerializedName("hue")
    public String hue;

    @SerializedName("mid_mask_color")
    public String middleColor;

    @SerializedName("shadow_color")
    public String shadowColor;

    @SerializedName("template_type")
    public Integer templateType;

    @SerializedName("top_mask_colors")
    public List<String> topMaskColors;

    @SerializedName("top_mask_positions")
    public List<Float> topMaskPositions;

    public final LifeFeedSpuBackground copy(String str, UrlModel urlModel, UrlModel urlModel2, UrlModel urlModel3, String str2, List<String> list, List<String> list2, List<Float> list3, String str3, Integer num, List<String> list4, List<Float> list5, String str4) {
        return new LifeFeedSpuBackground(str, urlModel, urlModel2, urlModel3, str2, list, list2, list3, str3, num, list4, list5, str4);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LifeFeedSpuBackground)) {
            return false;
        }
        LifeFeedSpuBackground lifeFeedSpuBackground = (LifeFeedSpuBackground) obj;
        return Intrinsics.areEqual(this.hue, lifeFeedSpuBackground.hue) && Intrinsics.areEqual(this.backgroundImage, lifeFeedSpuBackground.backgroundImage) && Intrinsics.areEqual(this.backgroundHeadImage, lifeFeedSpuBackground.backgroundHeadImage) && Intrinsics.areEqual(this.backgroundMiddleImage, lifeFeedSpuBackground.backgroundMiddleImage) && Intrinsics.areEqual(this.backgroundLynxUrl, lifeFeedSpuBackground.backgroundLynxUrl) && Intrinsics.areEqual(this.bulletCommentColors, lifeFeedSpuBackground.bulletCommentColors) && Intrinsics.areEqual(this.defaultBgColors, lifeFeedSpuBackground.defaultBgColors) && Intrinsics.areEqual(this.defaultBgPositions, lifeFeedSpuBackground.defaultBgPositions) && Intrinsics.areEqual(this.shadowColor, lifeFeedSpuBackground.shadowColor) && Intrinsics.areEqual(this.templateType, lifeFeedSpuBackground.templateType) && Intrinsics.areEqual(this.topMaskColors, lifeFeedSpuBackground.topMaskColors) && Intrinsics.areEqual(this.topMaskPositions, lifeFeedSpuBackground.topMaskPositions) && Intrinsics.areEqual(this.middleColor, lifeFeedSpuBackground.middleColor);
    }

    public int hashCode() {
        String str = this.hue;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        UrlModel urlModel = this.backgroundImage;
        int iHashCode2 = (iHashCode + (urlModel == null ? 0 : urlModel.hashCode())) * 31;
        UrlModel urlModel2 = this.backgroundHeadImage;
        int iHashCode3 = (iHashCode2 + (urlModel2 == null ? 0 : urlModel2.hashCode())) * 31;
        UrlModel urlModel3 = this.backgroundMiddleImage;
        int iHashCode4 = (iHashCode3 + (urlModel3 == null ? 0 : urlModel3.hashCode())) * 31;
        String str2 = this.backgroundLynxUrl;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<String> list = this.bulletCommentColors;
        int iHashCode6 = (iHashCode5 + (list == null ? 0 : list.hashCode())) * 31;
        List<String> list2 = this.defaultBgColors;
        int iHashCode7 = (iHashCode6 + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<Float> list3 = this.defaultBgPositions;
        int iHashCode8 = (iHashCode7 + (list3 == null ? 0 : list3.hashCode())) * 31;
        String str3 = this.shadowColor;
        int iHashCode9 = (iHashCode8 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num = this.templateType;
        int iHashCode10 = (iHashCode9 + (num == null ? 0 : num.hashCode())) * 31;
        List<String> list4 = this.topMaskColors;
        int iHashCode11 = (iHashCode10 + (list4 == null ? 0 : list4.hashCode())) * 31;
        List<Float> list5 = this.topMaskPositions;
        int iHashCode12 = (iHashCode11 + (list5 == null ? 0 : list5.hashCode())) * 31;
        String str4 = this.middleColor;
        return iHashCode12 + (str4 != null ? str4.hashCode() : 0);
    }

    public String toString() {
        return "LifeFeedSpuBackground(hue=" + this.hue + ", backgroundImage=" + this.backgroundImage + ", backgroundHeadImage=" + this.backgroundHeadImage + ", backgroundMiddleImage=" + this.backgroundMiddleImage + ", backgroundLynxUrl=" + this.backgroundLynxUrl + ", bulletCommentColors=" + this.bulletCommentColors + ", defaultBgColors=" + this.defaultBgColors + ", defaultBgPositions=" + this.defaultBgPositions + ", shadowColor=" + this.shadowColor + ", templateType=" + this.templateType + ", topMaskColors=" + this.topMaskColors + ", topMaskPositions=" + this.topMaskPositions + ", middleColor=" + this.middleColor + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.hue);
        parcel.writeParcelable(this.backgroundImage, i);
        parcel.writeParcelable(this.backgroundHeadImage, i);
        parcel.writeParcelable(this.backgroundMiddleImage, i);
        parcel.writeString(this.backgroundLynxUrl);
        parcel.writeStringList(this.bulletCommentColors);
        parcel.writeStringList(this.defaultBgColors);
        parcel.writeList(this.defaultBgPositions);
        parcel.writeString(this.shadowColor);
        if (this.templateType == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.templateType.intValue());
        }
        parcel.writeStringList(this.topMaskColors);
        parcel.writeList(this.topMaskPositions);
        parcel.writeString(this.middleColor);
    }

    public final UrlModel getBackgroundHeadImage() {
        return this.backgroundHeadImage;
    }

    public final UrlModel getBackgroundImage() {
        return this.backgroundImage;
    }

    public final String getBackgroundLynxUrl() {
        return this.backgroundLynxUrl;
    }

    public final UrlModel getBackgroundMiddleImage() {
        return this.backgroundMiddleImage;
    }

    public final List<String> getBulletCommentColors() {
        return this.bulletCommentColors;
    }

    public final List<String> getDefaultBgColors() {
        return this.defaultBgColors;
    }

    public final List<Float> getDefaultBgPositions() {
        return this.defaultBgPositions;
    }

    public final String getHue() {
        return this.hue;
    }

    public final String getMiddleColor() {
        return this.middleColor;
    }

    public final String getShadowColor() {
        return this.shadowColor;
    }

    public final Integer getTemplateType() {
        return this.templateType;
    }

    public final List<String> getTopMaskColors() {
        return this.topMaskColors;
    }

    public final List<Float> getTopMaskPositions() {
        return this.topMaskPositions;
    }

    public LifeFeedSpuBackground() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null);
    }

    public final void setBackgroundHeadImage(UrlModel urlModel) {
        this.backgroundHeadImage = urlModel;
    }

    public final void setBackgroundImage(UrlModel urlModel) {
        this.backgroundImage = urlModel;
    }

    public final void setBackgroundLynxUrl(String str) {
        this.backgroundLynxUrl = str;
    }

    public final void setBackgroundMiddleImage(UrlModel urlModel) {
        this.backgroundMiddleImage = urlModel;
    }

    public final void setBulletCommentColors(List<String> list) {
        this.bulletCommentColors = list;
    }

    public final void setDefaultBgColors(List<String> list) {
        this.defaultBgColors = list;
    }

    public final void setDefaultBgPositions(List<Float> list) {
        this.defaultBgPositions = list;
    }

    public final void setHue(String str) {
        this.hue = str;
    }

    public final void setMiddleColor(String str) {
        this.middleColor = str;
    }

    public final void setShadowColor(String str) {
        this.shadowColor = str;
    }

    public final void setTemplateType(Integer num) {
        this.templateType = num;
    }

    public final void setTopMaskColors(List<String> list) {
        this.topMaskColors = list;
    }

    public final void setTopMaskPositions(List<Float> list) {
        this.topMaskPositions = list;
    }

    public LifeFeedSpuBackground(Parcel parcel) {
        Integer numValueOf;
        this(null, null, null, null, null, null, null, null, null, null, null, null, null);
        this.hue = parcel.readString();
        this.backgroundImage = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.backgroundHeadImage = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.backgroundMiddleImage = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.backgroundLynxUrl = parcel.readString();
        this.bulletCommentColors = parcel.createStringArrayList();
        this.defaultBgColors = parcel.createStringArrayList();
        this.defaultBgPositions = parcel.readArrayList(LifeFeedSpuBackground.class.getClassLoader());
        this.shadowColor = parcel.readString();
        if (parcel.readByte() == 0) {
            numValueOf = null;
        } else {
            numValueOf = Integer.valueOf(parcel.readInt());
        }
        this.templateType = numValueOf;
        this.topMaskColors = parcel.createStringArrayList();
        this.topMaskPositions = parcel.readArrayList(LifeFeedSpuBackground.class.getClassLoader());
        this.middleColor = parcel.readString();
    }

    public LifeFeedSpuBackground(String str, UrlModel urlModel, UrlModel urlModel2, UrlModel urlModel3, String str2, List<String> list, List<String> list2, List<Float> list3, String str3, Integer num, List<String> list4, List<Float> list5, String str4) {
        this.hue = str;
        this.backgroundImage = urlModel;
        this.backgroundHeadImage = urlModel2;
        this.backgroundMiddleImage = urlModel3;
        this.backgroundLynxUrl = str2;
        this.bulletCommentColors = list;
        this.defaultBgColors = list2;
        this.defaultBgPositions = list3;
        this.shadowColor = str3;
        this.templateType = num;
        this.topMaskColors = list4;
        this.topMaskPositions = list5;
        this.middleColor = str4;
    }
}
