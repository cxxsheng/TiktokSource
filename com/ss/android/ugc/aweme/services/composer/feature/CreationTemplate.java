package com.ss.android.ugc.aweme.services.composer.feature;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.creation.DataConfig;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public class CreationTemplate implements Parcelable, Serializable {
    public static final Parcelable.Creator<CreationTemplate> CREATOR = new Creator();

    @SerializedName("data_config")
    public DataConfig dataConfig;

    @SerializedName("feature_config")
    public FeatureConfig featureConfig;

    public static final class Creator implements Parcelable.Creator<CreationTemplate> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final CreationTemplate createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new CreationTemplate((DataConfig) parcel.readParcelable(CreationTemplate.class.getClassLoader()), (FeatureConfig) parcel.readParcelable(CreationTemplate.class.getClassLoader()));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final CreationTemplate[] newArray(int i) {
            return new CreationTemplate[i];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeParcelable(this.dataConfig, i);
        dest.writeParcelable(this.featureConfig, i);
    }

    public final DataConfig getDataConfig() {
        return this.dataConfig;
    }

    public final FeatureConfig getFeatureConfig() {
        return this.featureConfig;
    }

    public CreationTemplate() {
        this(null, null);
    }

    public final void setDataConfig(DataConfig dataConfig) {
        this.dataConfig = dataConfig;
    }

    public final void setFeatureConfig(FeatureConfig featureConfig) {
        this.featureConfig = featureConfig;
    }

    public CreationTemplate(DataConfig dataConfig, FeatureConfig featureConfig) {
        this.dataConfig = dataConfig;
        this.featureConfig = featureConfig;
    }
}
