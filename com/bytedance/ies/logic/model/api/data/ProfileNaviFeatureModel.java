package com.bytedance.ies.logic.model.api.data;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class ProfileNaviFeatureModel implements Serializable {

    @SerializedName("features")
    public List<ProfileNaviFeatureDataModel> features;

    public final ProfileNaviFeatureModel copy(List<ProfileNaviFeatureDataModel> list) {
        return new ProfileNaviFeatureModel(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ProfileNaviFeatureModel) && Intrinsics.areEqual(this.features, ((ProfileNaviFeatureModel) obj).features);
    }

    public int hashCode() {
        List<ProfileNaviFeatureDataModel> list = this.features;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ProfileNaviFeatureModel(features=");
        sb.append(this.features);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<ProfileNaviFeatureDataModel> getFeatures() {
        return this.features;
    }

    public ProfileNaviFeatureModel() {
        this(null);
    }

    public final void setFeatures(List<ProfileNaviFeatureDataModel> list) {
        this.features = list;
    }

    public ProfileNaviFeatureModel(List<ProfileNaviFeatureDataModel> list) {
        this.features = list;
    }
}
