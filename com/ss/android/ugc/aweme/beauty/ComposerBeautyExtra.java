package com.ss.android.ugc.aweme.beauty;

import X.C1394090mGy;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class ComposerBeautyExtra {
    public static final C1394090mGy Companion = new Object() { // from class: X.0mGy
    };

    @SerializedName("ab_group")
    public final int abGroup;

    @SerializedName("beautify")
    public String beautify;

    @SerializedName("beautyConfig")
    public String beautyConfig;

    @SerializedName("blush_default")
    public final Float blushDefault;

    @SerializedName("blush_max")
    public final Float blushMax;

    /* renamed from: default, reason: not valid java name */
    @SerializedName("default")
    public final boolean f26default;

    @SerializedName("disable_cache")
    public boolean disableCache;

    @SerializedName("eye_default")
    public final Float eyeDefault;

    @SerializedName("eye_max")
    public final Float eyeMax;

    @SerializedName("face_default")
    public final Float faceDefault;

    @SerializedName("face_max")
    public final Float faceMax;
    public final String gender;

    @SerializedName("is_none")
    public boolean isNone;

    @SerializedName("lipstick_default")
    public final Float lipstickDefault;

    @SerializedName("lipstick_max")
    public final Float lipstickMax;

    @SerializedName("liveeffectid")
    public String liveEffectId;

    @SerializedName("MakeupType")
    public int makeupType;
    public String resourceType;

    @SerializedName("sharp_default")
    public final Float sharpDefault;

    @SerializedName("sharp_max")
    public final Float sharpMax;

    @SerializedName("skin_default")
    public final Float skinDefault;

    @SerializedName("skin_max")
    public final Float skinMax;

    @SerializedName("testliveeffectid")
    public String testLiveEffectId;

    @SerializedName("video_tag")
    public String videoTag;

    public final int getAbGroup() {
        return this.abGroup;
    }

    public final String getBeautify() {
        return this.beautify;
    }

    public final String getBeautyConfig() {
        return this.beautyConfig;
    }

    public final Float getBlushDefault() {
        return this.blushDefault;
    }

    public final Float getBlushMax() {
        return this.blushMax;
    }

    public final boolean getDefault() {
        return this.f26default;
    }

    public final boolean getDisableCache() {
        return this.disableCache;
    }

    public final Float getEyeDefault() {
        return this.eyeDefault;
    }

    public final Float getEyeMax() {
        return this.eyeMax;
    }

    public final Float getFaceDefault() {
        return this.faceDefault;
    }

    public final Float getFaceMax() {
        return this.faceMax;
    }

    public final String getGender() {
        return this.gender;
    }

    public final Float getLipstickDefault() {
        return this.lipstickDefault;
    }

    public final Float getLipstickMax() {
        return this.lipstickMax;
    }

    public final String getLiveEffectId() {
        return this.liveEffectId;
    }

    public final int getMakeupType() {
        return this.makeupType;
    }

    public final String getResourceType() {
        return this.resourceType;
    }

    public final Float getSharpDefault() {
        return this.sharpDefault;
    }

    public final Float getSharpMax() {
        return this.sharpMax;
    }

    public final Float getSkinDefault() {
        return this.skinDefault;
    }

    public final Float getSkinMax() {
        return this.skinMax;
    }

    public final String getTestLiveEffectId() {
        return this.testLiveEffectId;
    }

    public final String getVideoTag() {
        return this.videoTag;
    }

    public final boolean isNone() {
        return this.isNone;
    }

    public ComposerBeautyExtra() {
        this("0", "0", null, null, null, null, null, null, null, null, null, null, null, null, 0, false, null, null, false, false, 0, null, null, null);
    }

    public final void setBeautify(String str) {
        this.beautify = str;
    }

    public final void setBeautyConfig(String str) {
        this.beautyConfig = str;
    }

    public final void setDisableCache(boolean z) {
        this.disableCache = z;
    }

    public final void setLiveEffectId(String str) {
        this.liveEffectId = str;
    }

    public final void setMakeupType(int i) {
        this.makeupType = i;
    }

    public final void setNone(boolean z) {
        this.isNone = z;
    }

    public final void setTestLiveEffectId(String str) {
        this.testLiveEffectId = str;
    }

    public final void setVideoTag(String str) {
        this.videoTag = str;
    }

    public final void setResourceType(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.resourceType = str;
    }

    public ComposerBeautyExtra(String resourceType, String gender, Float f, Float f2, Float f3, Float f4, Float f5, Float f6, Float f7, Float f8, Float f9, Float f10, Float f11, Float f12, int i, boolean z, String str, String str2, boolean z2, boolean z3, int i2, String str3, String str4, String str5) {
        Intrinsics.checkNotNullParameter(resourceType, "resourceType");
        Intrinsics.checkNotNullParameter(gender, "gender");
        this.resourceType = resourceType;
        this.gender = gender;
        this.lipstickDefault = f;
        this.lipstickMax = f2;
        this.blushDefault = f3;
        this.blushMax = f4;
        this.eyeDefault = f5;
        this.eyeMax = f6;
        this.faceDefault = f7;
        this.faceMax = f8;
        this.skinDefault = f9;
        this.skinMax = f10;
        this.sharpDefault = f11;
        this.sharpMax = f12;
        this.abGroup = i;
        this.f26default = z;
        this.beautify = str;
        this.beautyConfig = str2;
        this.isNone = z2;
        this.disableCache = z3;
        this.makeupType = i2;
        this.videoTag = str3;
        this.liveEffectId = str4;
        this.testLiveEffectId = str5;
    }
}
