package com.ss.android.ugc.aweme.bizmodule.common.commonresource.model;

import X.C984190bbq;
import com.bytedance.locallife.aweme.groupon.struct.FrequencyInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.bizmodule.common.commonresource.ICommonResourceAbility;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class CommonDataStruct {
    public static final C984190bbq Companion = new Object() { // from class: X.0bbq
    };

    @SerializedName("bg_img")
    public final UrlModel bgImg;

    @SerializedName("bottom_frequency_data")
    public final FrequencyInfo bottomFrequencyInfo;

    @SerializedName("extra_map")
    public final String extraMap;

    @SerializedName("frequency_data")
    public final FrequencyInfo frequencyInfo;

    @SerializedName("load_type")
    public final Integer loadType;

    @SerializedName("mall_track_params")
    public final String mallTrackParam;

    @SerializedName("mall_pop_avoid_type")
    public final Integer popAvoidType;

    @SerializedName("raw_expose_data")
    public final String rawExposeData;

    @SerializedName(Scene.SCENE_SERVICE)
    public final String scene;

    @SerializedName("scene_schema")
    public final String sceneSchema;

    public final CommonDataStruct copy(String str, Integer num, String str2, String str3, String str4, FrequencyInfo frequencyInfo, FrequencyInfo frequencyInfo2, String str5, Integer num2, UrlModel urlModel) {
        return new CommonDataStruct(str, num, str2, str3, str4, frequencyInfo, frequencyInfo2, str5, num2, urlModel);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CommonDataStruct)) {
            return false;
        }
        CommonDataStruct commonDataStruct = (CommonDataStruct) obj;
        return Intrinsics.areEqual(this.scene, commonDataStruct.scene) && Intrinsics.areEqual(this.loadType, commonDataStruct.loadType) && Intrinsics.areEqual(this.sceneSchema, commonDataStruct.sceneSchema) && Intrinsics.areEqual(this.rawExposeData, commonDataStruct.rawExposeData) && Intrinsics.areEqual(this.extraMap, commonDataStruct.extraMap) && Intrinsics.areEqual(this.frequencyInfo, commonDataStruct.frequencyInfo) && Intrinsics.areEqual(this.bottomFrequencyInfo, commonDataStruct.bottomFrequencyInfo) && Intrinsics.areEqual(this.mallTrackParam, commonDataStruct.mallTrackParam) && Intrinsics.areEqual(this.popAvoidType, commonDataStruct.popAvoidType) && Intrinsics.areEqual(this.bgImg, commonDataStruct.bgImg);
    }

    public int hashCode() {
        String str = this.scene;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.loadType;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.sceneSchema;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.rawExposeData;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.extraMap;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        FrequencyInfo frequencyInfo = this.frequencyInfo;
        int iHashCode6 = (iHashCode5 + (frequencyInfo == null ? 0 : frequencyInfo.hashCode())) * 31;
        FrequencyInfo frequencyInfo2 = this.bottomFrequencyInfo;
        int iHashCode7 = (iHashCode6 + (frequencyInfo2 == null ? 0 : frequencyInfo2.hashCode())) * 31;
        String str5 = this.mallTrackParam;
        int iHashCode8 = (iHashCode7 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Integer num2 = this.popAvoidType;
        int iHashCode9 = (iHashCode8 + (num2 == null ? 0 : num2.hashCode())) * 31;
        UrlModel urlModel = this.bgImg;
        return iHashCode9 + (urlModel != null ? urlModel.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommonDataStruct(scene=");
        sb.append(this.scene);
        sb.append(", loadType=");
        sb.append(this.loadType);
        sb.append(", sceneSchema=");
        sb.append(this.sceneSchema);
        sb.append(", rawExposeData=");
        sb.append(this.rawExposeData);
        sb.append(", extraMap=");
        sb.append(this.extraMap);
        sb.append(", frequencyInfo=");
        sb.append(this.frequencyInfo);
        sb.append(", bottomFrequencyInfo=");
        sb.append(this.bottomFrequencyInfo);
        sb.append(", mallTrackParam=");
        sb.append(this.mallTrackParam);
        sb.append(", popAvoidType=");
        sb.append(this.popAvoidType);
        sb.append(", bgImg=");
        sb.append(this.bgImg);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final UrlModel getBgImg() {
        return this.bgImg;
    }

    public final FrequencyInfo getBottomFrequencyInfo() {
        return this.bottomFrequencyInfo;
    }

    public final String getExtraMap() {
        return this.extraMap;
    }

    public final FrequencyInfo getFrequencyInfo() {
        return this.frequencyInfo;
    }

    public final Integer getLoadType() {
        return this.loadType;
    }

    public final String getMallTrackParam() {
        return this.mallTrackParam;
    }

    public final Integer getPopAvoidType() {
        return this.popAvoidType;
    }

    public final String getRawExposeData() {
        return this.rawExposeData;
    }

    public final String getScene() {
        return this.scene;
    }

    public final String getSceneSchema() {
        return this.sceneSchema;
    }

    public CommonDataStruct() {
        this(null, null, null, null, null, null, null, "", Integer.valueOf(ICommonResourceAbility.DialogVoidType.COLD_START.getCode()), null);
    }

    public CommonDataStruct(String str, Integer num, String str2, String str3, String str4, FrequencyInfo frequencyInfo, FrequencyInfo frequencyInfo2, String str5, Integer num2, UrlModel urlModel) {
        this.scene = str;
        this.loadType = num;
        this.sceneSchema = str2;
        this.rawExposeData = str3;
        this.extraMap = str4;
        this.frequencyInfo = frequencyInfo;
        this.bottomFrequencyInfo = frequencyInfo2;
        this.mallTrackParam = str5;
        this.popAvoidType = num2;
        this.bgImg = urlModel;
    }
}
