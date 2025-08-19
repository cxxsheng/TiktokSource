package com.bytedance.ies.logic.model.api.data;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class ProfileNaviFeatureInfoModel implements Serializable {

    @SerializedName("collection_key")
    public String collectionKey;

    @SerializedName("color_picker")
    public ProfileNaviFeatureColorModel color;

    @SerializedName("sticker_id")
    public String effectId;

    @SerializedName("gradient_color_picker")
    public ProfileNaviFeatureColorModel gradientColor;

    @SerializedName("inspiration_key")
    public String inspirationKey;

    @SerializedName("resource_id")
    public String resourceId;

    @SerializedName("pure_color_picker")
    public ProfileNaviFeatureColorModel singleColor;

    @SerializedName("select_color_picker")
    public ProfileNaviFeatureColorModel streakColor;

    public final ProfileNaviFeatureInfoModel copy(ProfileNaviFeatureColorModel profileNaviFeatureColorModel, ProfileNaviFeatureColorModel profileNaviFeatureColorModel2, ProfileNaviFeatureColorModel profileNaviFeatureColorModel3, ProfileNaviFeatureColorModel profileNaviFeatureColorModel4, String str, String str2, String str3, String str4) {
        return new ProfileNaviFeatureInfoModel(profileNaviFeatureColorModel, profileNaviFeatureColorModel2, profileNaviFeatureColorModel3, profileNaviFeatureColorModel4, str, str2, str3, str4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProfileNaviFeatureInfoModel)) {
            return false;
        }
        ProfileNaviFeatureInfoModel profileNaviFeatureInfoModel = (ProfileNaviFeatureInfoModel) obj;
        return Intrinsics.areEqual(this.singleColor, profileNaviFeatureInfoModel.singleColor) && Intrinsics.areEqual(this.gradientColor, profileNaviFeatureInfoModel.gradientColor) && Intrinsics.areEqual(this.streakColor, profileNaviFeatureInfoModel.streakColor) && Intrinsics.areEqual(this.color, profileNaviFeatureInfoModel.color) && Intrinsics.areEqual(this.effectId, profileNaviFeatureInfoModel.effectId) && Intrinsics.areEqual(this.resourceId, profileNaviFeatureInfoModel.resourceId) && Intrinsics.areEqual(this.collectionKey, profileNaviFeatureInfoModel.collectionKey) && Intrinsics.areEqual(this.inspirationKey, profileNaviFeatureInfoModel.inspirationKey);
    }

    public int hashCode() {
        ProfileNaviFeatureColorModel profileNaviFeatureColorModel = this.singleColor;
        int iHashCode = (profileNaviFeatureColorModel == null ? 0 : profileNaviFeatureColorModel.hashCode()) * 31;
        ProfileNaviFeatureColorModel profileNaviFeatureColorModel2 = this.gradientColor;
        int iHashCode2 = (iHashCode + (profileNaviFeatureColorModel2 == null ? 0 : profileNaviFeatureColorModel2.hashCode())) * 31;
        ProfileNaviFeatureColorModel profileNaviFeatureColorModel3 = this.streakColor;
        int iHashCode3 = (iHashCode2 + (profileNaviFeatureColorModel3 == null ? 0 : profileNaviFeatureColorModel3.hashCode())) * 31;
        ProfileNaviFeatureColorModel profileNaviFeatureColorModel4 = this.color;
        int iHashCode4 = (iHashCode3 + (profileNaviFeatureColorModel4 == null ? 0 : profileNaviFeatureColorModel4.hashCode())) * 31;
        String str = this.effectId;
        int iHashCode5 = (iHashCode4 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.resourceId;
        int iHashCode6 = (iHashCode5 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.collectionKey;
        int iHashCode7 = (iHashCode6 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.inspirationKey;
        return iHashCode7 + (str4 != null ? str4.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ProfileNaviFeatureInfoModel(singleColor=");
        sb.append(this.singleColor);
        sb.append(", gradientColor=");
        sb.append(this.gradientColor);
        sb.append(", streakColor=");
        sb.append(this.streakColor);
        sb.append(", color=");
        sb.append(this.color);
        sb.append(", effectId=");
        sb.append(this.effectId);
        sb.append(", resourceId=");
        sb.append(this.resourceId);
        sb.append(", collectionKey=");
        sb.append(this.collectionKey);
        sb.append(", inspirationKey=");
        sb.append(this.inspirationKey);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getCollectionKey() {
        return this.collectionKey;
    }

    public final ProfileNaviFeatureColorModel getColor() {
        return this.color;
    }

    public final String getEffectId() {
        return this.effectId;
    }

    public final ProfileNaviFeatureColorModel getGradientColor() {
        return this.gradientColor;
    }

    public final String getInspirationKey() {
        return this.inspirationKey;
    }

    public final String getResourceId() {
        return this.resourceId;
    }

    public final ProfileNaviFeatureColorModel getSingleColor() {
        return this.singleColor;
    }

    public final ProfileNaviFeatureColorModel getStreakColor() {
        return this.streakColor;
    }

    public ProfileNaviFeatureInfoModel() {
        this(null, null, null, null, null, null, null, null);
    }

    public final void setCollectionKey(String str) {
        this.collectionKey = str;
    }

    public final void setColor(ProfileNaviFeatureColorModel profileNaviFeatureColorModel) {
        this.color = profileNaviFeatureColorModel;
    }

    public final void setEffectId(String str) {
        this.effectId = str;
    }

    public final void setGradientColor(ProfileNaviFeatureColorModel profileNaviFeatureColorModel) {
        this.gradientColor = profileNaviFeatureColorModel;
    }

    public final void setInspirationKey(String str) {
        this.inspirationKey = str;
    }

    public final void setResourceId(String str) {
        this.resourceId = str;
    }

    public final void setSingleColor(ProfileNaviFeatureColorModel profileNaviFeatureColorModel) {
        this.singleColor = profileNaviFeatureColorModel;
    }

    public final void setStreakColor(ProfileNaviFeatureColorModel profileNaviFeatureColorModel) {
        this.streakColor = profileNaviFeatureColorModel;
    }

    public ProfileNaviFeatureInfoModel(ProfileNaviFeatureColorModel profileNaviFeatureColorModel, ProfileNaviFeatureColorModel profileNaviFeatureColorModel2, ProfileNaviFeatureColorModel profileNaviFeatureColorModel3, ProfileNaviFeatureColorModel profileNaviFeatureColorModel4, String str, String str2, String str3, String str4) {
        this.singleColor = profileNaviFeatureColorModel;
        this.gradientColor = profileNaviFeatureColorModel2;
        this.streakColor = profileNaviFeatureColorModel3;
        this.color = profileNaviFeatureColorModel4;
        this.effectId = str;
        this.resourceId = str2;
        this.collectionKey = str3;
        this.inspirationKey = str4;
    }
}
