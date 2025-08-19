package com.ss.android.ugc.aweme.ml.infra;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes36.dex */
public final class FeatureMemoryConfig extends FeatureTypeConfig {
    public static final Parcelable.Creator<FeatureMemoryConfig> CREATOR = new C445510HSg(FeatureMemoryConfig.class);

    @SerializedName("collect_gap")
    public long collectGap;

    @Override // com.ss.android.ugc.aweme.ml.infra.FeatureTypeConfig, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.ss.android.ugc.aweme.ml.infra.FeatureTypeConfig, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeLong(this.collectGap);
    }

    public final long getCollectGap() {
        return this.collectGap;
    }

    public FeatureMemoryConfig() {
        this.collectGap = 15000L;
    }

    @Override // com.ss.android.ugc.aweme.ml.infra.FeatureTypeConfig
    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fTypeMemory{collect_gap=");
        sb.append(this.collectGap);
        sb.append(", super=");
        sb.append(super.toString());
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public final void setCollectGap(long j) {
        this.collectGap = j;
    }

    public FeatureMemoryConfig(Parcel parcel) {
        super(parcel);
        this.collectGap = 15000L;
        this.collectGap = parcel.readLong();
    }
}
