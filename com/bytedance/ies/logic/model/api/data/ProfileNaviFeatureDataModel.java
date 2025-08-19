package com.bytedance.ies.logic.model.api.data;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class ProfileNaviFeatureDataModel implements Serializable {

    @SerializedName("category_key")
    public String categoryKey;

    @SerializedName("info")
    public ProfileNaviFeatureInfoModel info;

    public final ProfileNaviFeatureDataModel copy(String str, ProfileNaviFeatureInfoModel profileNaviFeatureInfoModel) {
        return new ProfileNaviFeatureDataModel(str, profileNaviFeatureInfoModel);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProfileNaviFeatureDataModel)) {
            return false;
        }
        ProfileNaviFeatureDataModel profileNaviFeatureDataModel = (ProfileNaviFeatureDataModel) obj;
        return Intrinsics.areEqual(this.categoryKey, profileNaviFeatureDataModel.categoryKey) && Intrinsics.areEqual(this.info, profileNaviFeatureDataModel.info);
    }

    public int hashCode() {
        String str = this.categoryKey;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        ProfileNaviFeatureInfoModel profileNaviFeatureInfoModel = this.info;
        return iHashCode + (profileNaviFeatureInfoModel != null ? profileNaviFeatureInfoModel.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ProfileNaviFeatureDataModel(categoryKey=");
        sb.append(this.categoryKey);
        sb.append(", info=");
        sb.append(this.info);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getCategoryKey() {
        return this.categoryKey;
    }

    public final ProfileNaviFeatureInfoModel getInfo() {
        return this.info;
    }

    public ProfileNaviFeatureDataModel() {
        this(null, null);
    }

    public final void setCategoryKey(String str) {
        this.categoryKey = str;
    }

    public final void setInfo(ProfileNaviFeatureInfoModel profileNaviFeatureInfoModel) {
        this.info = profileNaviFeatureInfoModel;
    }

    public ProfileNaviFeatureDataModel(String str, ProfileNaviFeatureInfoModel profileNaviFeatureInfoModel) {
        this.categoryKey = str;
        this.info = profileNaviFeatureInfoModel;
    }
}
