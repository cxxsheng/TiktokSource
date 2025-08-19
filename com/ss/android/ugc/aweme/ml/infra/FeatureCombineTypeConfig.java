package com.ss.android.ugc.aweme.ml.infra;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes36.dex */
public final class FeatureCombineTypeConfig extends FeatureTypeConfig {
    public static final Parcelable.Creator<FeatureCombineTypeConfig> CREATOR = new C445510HSg(FeatureCombineTypeConfig.class);

    @SerializedName("combines")
    public InputFeaturesConfig combines;

    @Override // com.ss.android.ugc.aweme.ml.infra.FeatureTypeConfig, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.ss.android.ugc.aweme.ml.infra.FeatureTypeConfig, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeParcelable(this.combines, i);
    }

    public FeatureCombineTypeConfig() {
    }

    public final InputFeaturesConfig getCombines() {
        return this.combines;
    }

    @Override // com.ss.android.ugc.aweme.ml.infra.FeatureTypeConfig
    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CombineType{combines=");
        sb.append(this.combines);
        sb.append("super=");
        sb.append(super.toString());
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public final void setCombines(InputFeaturesConfig inputFeaturesConfig) {
        this.combines = inputFeaturesConfig;
    }

    public FeatureCombineTypeConfig(Parcel parcel) {
        super(parcel);
        this.combines = (InputFeaturesConfig) parcel.readParcelable(InputFeaturesConfig.class.getClassLoader());
    }
}
