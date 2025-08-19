package com.ss.android.ugc.aweme.ml.infra;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes36.dex */
public final class FeatureDDPFConfig extends FeatureTypeConfig {
    public static final Parcelable.Creator<FeatureDDPFConfig> CREATOR = new C445510HSg(FeatureDDPFConfig.class);

    public FeatureDDPFConfig(Parcel parcel) {
        super(parcel);
    }

    @Override // com.ss.android.ugc.aweme.ml.infra.FeatureTypeConfig, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.ss.android.ugc.aweme.ml.infra.FeatureTypeConfig, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
    }

    public FeatureDDPFConfig() {
    }

    @Override // com.ss.android.ugc.aweme.ml.infra.FeatureTypeConfig
    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fTypeDDPF{, super=");
        sb.append(super.toString());
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
