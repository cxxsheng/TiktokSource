package com.ss.android.ugc.aweme.ml.infra;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes36.dex */
public final class FeatureServiceTabTypeConfig extends FeatureTypeConfig {
    public static final Parcelable.Creator<FeatureServiceTabTypeConfig> CREATOR = new C445510HSg(FeatureServiceTabTypeConfig.class);

    @SerializedName("sub_tab_id")
    public String subTabId;

    @Override // com.ss.android.ugc.aweme.ml.infra.FeatureTypeConfig, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.ss.android.ugc.aweme.ml.infra.FeatureTypeConfig, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.subTabId);
    }

    public final String getSubTabId() {
        return this.subTabId;
    }

    public FeatureServiceTabTypeConfig() {
        this.subTabId = "29";
    }

    @Override // com.ss.android.ugc.aweme.ml.infra.FeatureTypeConfig
    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ServiceTabType{super=");
        sb.append(super.toString());
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public final void setSubTabId(String str) {
        this.subTabId = str;
    }

    public FeatureServiceTabTypeConfig(Parcel parcel) {
        super(parcel);
        this.subTabId = "29";
        this.subTabId = parcel.readString();
    }
}
