package com.ss.android.ugc.aweme.ml.infra;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes36.dex */
public final class FeaturePosFeedbackTypeConfig extends FeatureTypeConfig {
    public static final Parcelable.Creator<FeaturePosFeedbackTypeConfig> CREATOR = new C445510HSg(FeaturePosFeedbackTypeConfig.class);

    @Override // com.ss.android.ugc.aweme.ml.infra.FeatureTypeConfig, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.ss.android.ugc.aweme.ml.infra.FeatureTypeConfig, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
    }

    public FeaturePosFeedbackTypeConfig() {
        setEnableSave(true);
    }

    @Override // com.ss.android.ugc.aweme.ml.infra.FeatureTypeConfig
    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PosFeedbackType{super=");
        sb.append(super.toString());
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public FeaturePosFeedbackTypeConfig(Parcel parcel) {
        super(parcel);
        setEnableSave(true);
    }
}
