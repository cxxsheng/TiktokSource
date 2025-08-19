package com.ss.android.ugc.aweme.ml.infra;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes36.dex */
public final class FeatureSessionTypeConfig extends FeatureTypeConfig {
    public static final Parcelable.Creator<FeatureSessionTypeConfig> CREATOR = new C445510HSg(FeatureSessionTypeConfig.class);

    public FeatureSessionTypeConfig(Parcel parcel) {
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

    public FeatureSessionTypeConfig() {
    }

    @Override // com.ss.android.ugc.aweme.ml.infra.FeatureTypeConfig
    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SessionType{super=");
        sb.append(super.toString());
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
