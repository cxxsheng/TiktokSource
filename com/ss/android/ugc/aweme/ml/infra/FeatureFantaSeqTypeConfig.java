package com.ss.android.ugc.aweme.ml.infra;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes36.dex */
public final class FeatureFantaSeqTypeConfig extends FeatureTypeConfig {
    public static final Parcelable.Creator<FeatureFantaSeqTypeConfig> CREATOR = new C445510HSg(FeatureFantaSeqTypeConfig.class);

    @SerializedName("create_mode")
    public boolean createMode;

    @Override // com.ss.android.ugc.aweme.ml.infra.FeatureTypeConfig, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.ss.android.ugc.aweme.ml.infra.FeatureTypeConfig, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeByte(this.createMode ? (byte) 1 : (byte) 0);
    }

    public FeatureFantaSeqTypeConfig() {
    }

    public final boolean getCreateMode() {
        return this.createMode;
    }

    @Override // com.ss.android.ugc.aweme.ml.infra.FeatureTypeConfig
    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FantaSeqType{super=");
        sb.append(super.toString());
        sb.append(", createMode=");
        sb.append(this.createMode);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public final void setCreateMode(boolean z) {
        this.createMode = z;
    }

    public FeatureFantaSeqTypeConfig(Parcel parcel) {
        boolean z;
        super(parcel);
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.createMode = z;
    }
}
