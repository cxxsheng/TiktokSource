package com.ss.android.ugc.aweme.im;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class FaceFeatureData implements Serializable {

    @SerializedName("errorCode")
    public final Integer errorCode;

    @SerializedName("errorOptionList")
    public final List<ChooseFeature> errorOptionList;

    @SerializedName("faceAlignImage")
    public final String faceAlignImage;

    @SerializedName("mergedPicPath")
    public final String mergedPicPath;

    @SerializedName("optionCollectionImage")
    public final String optionCollectionImage;

    @SerializedName("senseOptionMap")
    public final Map<String, List<FeatureStruct>> senseOptionMap;

    @SerializedName("status")
    public final String status;

    public final FaceFeatureData copy(String str, Integer num, String str2, String str3, Map<String, ? extends List<FeatureStruct>> map, List<ChooseFeature> list, String str4) {
        return new FaceFeatureData(str, num, str2, str3, map, list, str4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FaceFeatureData)) {
            return false;
        }
        FaceFeatureData faceFeatureData = (FaceFeatureData) obj;
        return Intrinsics.areEqual(this.status, faceFeatureData.status) && Intrinsics.areEqual(this.errorCode, faceFeatureData.errorCode) && Intrinsics.areEqual(this.optionCollectionImage, faceFeatureData.optionCollectionImage) && Intrinsics.areEqual(this.faceAlignImage, faceFeatureData.faceAlignImage) && Intrinsics.areEqual(this.senseOptionMap, faceFeatureData.senseOptionMap) && Intrinsics.areEqual(this.errorOptionList, faceFeatureData.errorOptionList) && Intrinsics.areEqual(this.mergedPicPath, faceFeatureData.mergedPicPath);
    }

    public int hashCode() {
        String str = this.status;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.errorCode;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.optionCollectionImage;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.faceAlignImage;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Map<String, List<FeatureStruct>> map = this.senseOptionMap;
        int iHashCode5 = (iHashCode4 + (map == null ? 0 : map.hashCode())) * 31;
        List<ChooseFeature> list = this.errorOptionList;
        int iHashCode6 = (iHashCode5 + (list == null ? 0 : list.hashCode())) * 31;
        String str4 = this.mergedPicPath;
        return iHashCode6 + (str4 != null ? str4.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FaceFeatureData(status=");
        sb.append(this.status);
        sb.append(", errorCode=");
        sb.append(this.errorCode);
        sb.append(", optionCollectionImage=");
        sb.append(this.optionCollectionImage);
        sb.append(", faceAlignImage=");
        sb.append(this.faceAlignImage);
        sb.append(", senseOptionMap=");
        sb.append(this.senseOptionMap);
        sb.append(", errorOptionList=");
        sb.append(this.errorOptionList);
        sb.append(", mergedPicPath=");
        sb.append(this.mergedPicPath);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer getErrorCode() {
        return this.errorCode;
    }

    public final List<ChooseFeature> getErrorOptionList() {
        return this.errorOptionList;
    }

    public final String getFaceAlignImage() {
        return this.faceAlignImage;
    }

    public final String getMergedPicPath() {
        return this.mergedPicPath;
    }

    public final String getOptionCollectionImage() {
        return this.optionCollectionImage;
    }

    public final Map<String, List<FeatureStruct>> getSenseOptionMap() {
        return this.senseOptionMap;
    }

    public final String getStatus() {
        return this.status;
    }

    public FaceFeatureData() {
        this("", null, "", "", null, null, "");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public FaceFeatureData(String str, Integer num, String str2, String str3, Map<String, ? extends List<FeatureStruct>> map, List<ChooseFeature> list, String str4) {
        this.status = str;
        this.errorCode = num;
        this.optionCollectionImage = str2;
        this.faceAlignImage = str3;
        this.senseOptionMap = map;
        this.errorOptionList = list;
        this.mergedPicPath = str4;
    }
}
