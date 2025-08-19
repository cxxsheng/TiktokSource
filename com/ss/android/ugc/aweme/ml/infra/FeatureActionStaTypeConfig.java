package com.ss.android.ugc.aweme.ml.infra;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.Constants;

/* loaded from: classes36.dex */
public final class FeatureActionStaTypeConfig extends FeatureTypeConfig {
    public static final Parcelable.Creator<FeatureActionStaTypeConfig> CREATOR = new C445510HSg(FeatureActionStaTypeConfig.class);

    @SerializedName("time_limit")
    public long timeLimit;

    @Override // com.ss.android.ugc.aweme.ml.infra.FeatureTypeConfig, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.ss.android.ugc.aweme.ml.infra.FeatureTypeConfig, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeLong(this.timeLimit);
    }

    public final long getTimeLimit() {
        return this.timeLimit;
    }

    public FeatureActionStaTypeConfig() {
        this.timeLimit = Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL;
    }

    @Override // com.ss.android.ugc.aweme.ml.infra.FeatureTypeConfig
    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ActionStaType{time_limit=");
        sb.append(this.timeLimit);
        sb.append(", super=");
        sb.append(super.toString());
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public final void setTimeLimit(long j) {
        this.timeLimit = j;
    }

    public FeatureActionStaTypeConfig(Parcel parcel) {
        super(parcel);
        this.timeLimit = Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL;
        this.timeLimit = parcel.readLong();
    }
}
