package com.ss.android.ugc.aweme.ml.infra;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes36.dex */
public final class FeatureCrowdTypeConfig extends FeatureTypeConfig {
    public static final Parcelable.Creator<FeatureCrowdTypeConfig> CREATOR = new C445510HSg(FeatureCrowdTypeConfig.class);

    @SerializedName("duration_threshold")
    public long durationThreshold;

    @Override // com.ss.android.ugc.aweme.ml.infra.FeatureTypeConfig, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.ss.android.ugc.aweme.ml.infra.FeatureTypeConfig, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeLong(this.durationThreshold);
    }

    public final long getDurationThreshold() {
        return this.durationThreshold;
    }

    public FeatureCrowdTypeConfig() {
        this.durationThreshold = 5000L;
    }

    @Override // com.ss.android.ugc.aweme.ml.infra.FeatureTypeConfig
    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fTypeCrowdType{, duration_threshold=");
        sb.append(this.durationThreshold);
        sb.append(", super=");
        sb.append(super.toString());
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public final void setDurationThreshold(long j) {
        this.durationThreshold = j;
    }

    public FeatureCrowdTypeConfig(Parcel parcel) {
        super(parcel);
        this.durationThreshold = 5000L;
        this.durationThreshold = parcel.readLong();
    }
}
