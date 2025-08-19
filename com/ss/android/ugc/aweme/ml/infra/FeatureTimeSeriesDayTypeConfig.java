package com.ss.android.ugc.aweme.ml.infra;

import X.C445510HSg;
import X.C967340bAf;
import X.C967350bAg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* loaded from: classes36.dex */
public final class FeatureTimeSeriesDayTypeConfig extends FeatureTypeConfig {
    public static final Parcelable.Creator<FeatureTimeSeriesDayTypeConfig> CREATOR = new C445510HSg(FeatureTimeSeriesDayTypeConfig.class);

    @SerializedName("filter")
    public final List<Integer> filter;

    @SerializedName("user_obj_mode")
    public boolean useObjMode;

    @Override // com.ss.android.ugc.aweme.ml.infra.FeatureTypeConfig, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.ss.android.ugc.aweme.ml.infra.FeatureTypeConfig, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeByte(this.useObjMode ? (byte) 1 : (byte) 0);
        parcel.writeList(this.filter);
    }

    public final List<Integer> getFilter() {
        return this.filter;
    }

    public final boolean getUseObjMode() {
        return this.useObjMode;
    }

    public FeatureTimeSeriesDayTypeConfig() {
        C967340bAf c967340bAf = C967350bAg.LIZIZ;
        this.filter = C967350bAg.LIZJ;
    }

    @Override // com.ss.android.ugc.aweme.ml.infra.FeatureTypeConfig
    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TimeSeriesDayType{, user_obj_mode=");
        sb.append(this.useObjMode);
        sb.append(", filter=");
        sb.append(this.filter);
        sb.append(", super=");
        sb.append(super.toString());
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public final void setUseObjMode(boolean z) {
        this.useObjMode = z;
    }

    public FeatureTimeSeriesDayTypeConfig(Parcel parcel) {
        boolean z;
        super(parcel);
        C967340bAf c967340bAf = C967350bAg.LIZIZ;
        this.filter = C967350bAg.LIZJ;
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.useObjMode = z;
        this.filter = parcel.readArrayList(FeatureTimeSeriesDayTypeConfig.class.getClassLoader());
    }
}
