package com.ss.android.ugc.aweme.ml.infra;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes36.dex */
public final class FeatureFeedAwemeConfig extends FeatureTypeConfig {
    public static final Parcelable.Creator<FeatureFeedAwemeConfig> CREATOR = new C445510HSg(FeatureFeedAwemeConfig.class);
    public List<String> _targetList;

    @SerializedName("targets")
    public String targets;

    @Override // com.ss.android.ugc.aweme.ml.infra.FeatureTypeConfig, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.ss.android.ugc.aweme.ml.infra.FeatureTypeConfig, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.targets);
        parcel.writeStringList(this._targetList);
    }

    public FeatureFeedAwemeConfig() {
    }

    public final String getTargets() {
        return this.targets;
    }

    public final List<String> getTargetList() {
        String str;
        if (this._targetList == null && (str = this.targets) != null) {
            this._targetList = StringsKt__StringsKt.split$default((CharSequence) str, new String[]{"|"}, false, 0, 6, (Object) null);
        }
        return this._targetList;
    }

    @Override // com.ss.android.ugc.aweme.ml.infra.FeatureTypeConfig
    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fTypeFeedAweme{, targets=");
        sb.append(this.targets);
        sb.append(", super=");
        sb.append(super.toString());
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public final void setTargets(String str) {
        this.targets = str;
    }

    public FeatureFeedAwemeConfig(Parcel parcel) {
        super(parcel);
        this.targets = parcel.readString();
        this._targetList = parcel.createStringArrayList();
    }
}
