package com.ss.android.ugc.aweme.ml.infra;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes36.dex */
public class FeatureTypeConfig implements Parcelable {
    public static final Parcelable.Creator<FeatureTypeConfig> CREATOR = new C445510HSg(FeatureTypeConfig.class);
    public Set<String> _cloudFeatureFilterKeySet;

    @SerializedName("cloud_feature_filter_keys")
    public String cloudFeatureFilterKeys;

    @SerializedName("enable")
    public boolean enable;

    @SerializedName("enable_save")
    public boolean enableSave;

    @SerializedName("pcoc_range")
    public int pcocRange;

    @SerializedName("range")
    public int range;

    @SerializedName("exclude_this")
    public boolean rangeExcludeThis;

    @SerializedName("reflect_sub_type")
    public String reflectSubType;

    @SerializedName("sample_step")
    public int sampleStep;

    @SerializedName("strategy_name")
    public String strategyName;

    @SerializedName("sub_type")
    public String subType;
    public List<String> subTypeList;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeByte(this.enable ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.enableSave ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.range);
        parcel.writeByte(this.rangeExcludeThis ? (byte) 1 : (byte) 0);
        parcel.writeString(this.subType);
        parcel.writeString(this.reflectSubType);
        parcel.writeString(this.strategyName);
        parcel.writeInt(this.sampleStep);
        parcel.writeInt(this.pcocRange);
        parcel.writeString(this.cloudFeatureFilterKeys);
        parcel.writeStringList(this.subTypeList);
    }

    public final String getCloudFeatureFilterKeys() {
        return this.cloudFeatureFilterKeys;
    }

    public final boolean getEnable() {
        return this.enable;
    }

    public final boolean getEnableSave() {
        return this.enableSave;
    }

    public final int getPcocRange() {
        return this.pcocRange;
    }

    public final int getRange() {
        return this.range;
    }

    public final boolean getRangeExcludeThis() {
        return this.rangeExcludeThis;
    }

    public final String getReflectSubType() {
        return this.reflectSubType;
    }

    public final int getSampleStep() {
        return this.sampleStep;
    }

    public final String getStrategyName() {
        return this.strategyName;
    }

    public final String getSubType() {
        return this.subType;
    }

    public FeatureTypeConfig() {
        this.subType = "";
        this.pcocRange = 12;
    }

    public final Set<String> getCloudFeatureFilterKeySet() {
        String str;
        if (this._cloudFeatureFilterKeySet == null && (str = this.cloudFeatureFilterKeys) != null) {
            this._cloudFeatureFilterKeySet = CollectionsKt___CollectionsKt.toSet(StringsKt__StringsKt.split$default((CharSequence) str, new String[]{"|"}, false, 0, 6, (Object) null));
        }
        return this._cloudFeatureFilterKeySet;
    }

    public final List<String> getSubTypeList() {
        if (this.subTypeList == null) {
            this.subTypeList = StringsKt__StringsKt.split$default((CharSequence) this.subType, new String[]{"|"}, false, 0, 6, (Object) null);
        }
        return this.subTypeList;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("{enable=");
        sb.append(this.enable);
        sb.append(" enableSave=");
        sb.append(this.enableSave);
        sb.append(" range=");
        sb.append(this.range);
        sb.append(" excludeThis=");
        sb.append(this.rangeExcludeThis);
        sb.append(" subRangeType=");
        sb.append(this.subType);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public final void setCloudFeatureFilterKeys(String str) {
        this.cloudFeatureFilterKeys = str;
    }

    public final void setEnable(boolean z) {
        this.enable = z;
    }

    public final void setEnableSave(boolean z) {
        this.enableSave = z;
    }

    public final void setPcocRange(int i) {
        this.pcocRange = i;
    }

    public final void setRange(int i) {
        this.range = i;
    }

    public final void setRangeExcludeThis(boolean z) {
        this.rangeExcludeThis = z;
    }

    public final void setReflectSubType(String str) {
        this.reflectSubType = str;
    }

    public final void setSampleStep(int i) {
        this.sampleStep = i;
    }

    public final void setStrategyName(String str) {
        this.strategyName = str;
    }

    public final void setSubType(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.subType = str;
    }

    public final boolean containSubType(String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        if (TextUtils.isEmpty(this.subType)) {
            return false;
        }
        if (TextUtils.equals(this.subType, "all")) {
            return true;
        }
        List<String> subTypeList = getSubTypeList();
        if (subTypeList == null) {
            return false;
        }
        return subTypeList.contains(type);
    }

    public FeatureTypeConfig(Parcel parcel) {
        boolean z;
        boolean z2;
        this.subType = "";
        this.pcocRange = 12;
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.enable = z;
        if (parcel.readByte() != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.enableSave = z2;
        this.range = parcel.readInt();
        this.rangeExcludeThis = parcel.readByte() != 0;
        this.subType = parcel.readString();
        this.reflectSubType = parcel.readString();
        this.strategyName = parcel.readString();
        this.sampleStep = parcel.readInt();
        this.pcocRange = parcel.readInt();
        this.cloudFeatureFilterKeys = parcel.readString();
        this.subTypeList = parcel.createStringArrayList();
    }
}
