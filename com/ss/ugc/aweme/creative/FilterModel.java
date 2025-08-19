package com.ss.ugc.aweme.creative;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.creative.FilterModel;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class FilterModel implements Parcelable, Serializable {
    public static final Parcelable.Creator<FilterModel> CREATOR = new Parcelable.Creator<FilterModel>() { // from class: X.0Rto
        @Override // android.os.Parcelable.Creator
        public final FilterModel[] newArray(int i) {
            return new FilterModel[i];
        }

        @Override // android.os.Parcelable.Creator
        public final FilterModel createFromParcel(Parcel parcel) {
            boolean z;
            Boolean boolValueOf;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            Float fValueOf = null;
            if (parcel.readInt() == 0) {
                boolValueOf = null;
            } else {
                if (parcel.readInt() != 0) {
                    z = true;
                } else {
                    z = false;
                }
                boolValueOf = Boolean.valueOf(z);
            }
            if (parcel.readInt() != 0) {
                fValueOf = Float.valueOf(parcel.readFloat());
            }
            return new FilterModel(string, boolValueOf, fValueOf, parcel.readString(), parcel.readInt(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
        }
    };

    @SerializedName("edit_filter_id")
    public String editFilterId;

    @SerializedName("edit_filter_label")
    public String editFilterLabel;

    @SerializedName("edit_filter_name")
    public String editFilterName;

    @SerializedName("edited_with_lighting_filter")
    public Boolean editedWithLightingFilter;

    @SerializedName("filter")
    public int filter;

    @SerializedName("filter_intensity")
    public Float filterIntensity;

    @SerializedName("filter_local_path")
    public String filterLocalPath;

    @SerializedName("selected_filter_res_id")
    public String selectedFilterResId;

    @SerializedName("slot_id")
    public String slotId;

    public final FilterModel copy(String str, Boolean bool, Float f, String str2, int i, String str3, String str4, String str5, String str6) {
        return new FilterModel(str, bool, f, str2, i, str3, str4, str5, str6);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FilterModel)) {
            return false;
        }
        FilterModel filterModel = (FilterModel) obj;
        return Intrinsics.areEqual(this.editFilterId, filterModel.editFilterId) && Intrinsics.areEqual(this.editedWithLightingFilter, filterModel.editedWithLightingFilter) && Intrinsics.areEqual((Object) this.filterIntensity, (Object) filterModel.filterIntensity) && Intrinsics.areEqual(this.filterLocalPath, filterModel.filterLocalPath) && this.filter == filterModel.filter && Intrinsics.areEqual(this.selectedFilterResId, filterModel.selectedFilterResId) && Intrinsics.areEqual(this.editFilterLabel, filterModel.editFilterLabel) && Intrinsics.areEqual(this.editFilterName, filterModel.editFilterName) && Intrinsics.areEqual(this.slotId, filterModel.slotId);
    }

    public int hashCode() {
        String str = this.editFilterId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Boolean bool = this.editedWithLightingFilter;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        Float f = this.filterIntensity;
        int iHashCode3 = (iHashCode2 + (f == null ? 0 : f.hashCode())) * 31;
        String str2 = this.filterLocalPath;
        int iHashCode4 = (((iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.filter) * 31;
        String str3 = this.selectedFilterResId;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.editFilterLabel;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.editFilterName;
        int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.slotId;
        return iHashCode7 + (str6 != null ? str6.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FilterModel(editFilterId=");
        sb.append(this.editFilterId);
        sb.append(", editedWithLightingFilter=");
        sb.append(this.editedWithLightingFilter);
        sb.append(", filterIntensity=");
        sb.append(this.filterIntensity);
        sb.append(", filterLocalPath=");
        sb.append(this.filterLocalPath);
        sb.append(", filter=");
        sb.append(this.filter);
        sb.append(", selectedFilterResId=");
        sb.append(this.selectedFilterResId);
        sb.append(", editFilterLabel=");
        sb.append(this.editFilterLabel);
        sb.append(", editFilterName=");
        sb.append(this.editFilterName);
        sb.append(", slotId=");
        sb.append(this.slotId);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.editFilterId);
        Boolean bool = this.editedWithLightingFilter;
        if (bool == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool.booleanValue() ? 1 : 0);
        }
        Float f = this.filterIntensity;
        if (f == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeFloat(f.floatValue());
        }
        dest.writeString(this.filterLocalPath);
        dest.writeInt(this.filter);
        dest.writeString(this.selectedFilterResId);
        dest.writeString(this.editFilterLabel);
        dest.writeString(this.editFilterName);
        dest.writeString(this.slotId);
    }

    public final String getEditFilterId() {
        return this.editFilterId;
    }

    public final String getEditFilterLabel() {
        return this.editFilterLabel;
    }

    public final String getEditFilterName() {
        return this.editFilterName;
    }

    public final Boolean getEditedWithLightingFilter() {
        return this.editedWithLightingFilter;
    }

    public final int getFilter() {
        return this.filter;
    }

    public final Float getFilterIntensity() {
        return this.filterIntensity;
    }

    public final String getFilterLocalPath() {
        return this.filterLocalPath;
    }

    public final String getSelectedFilterResId() {
        return this.selectedFilterResId;
    }

    public final String getSlotId() {
        return this.slotId;
    }

    public FilterModel() {
        this(null, null, null, null, 0, null, null, null, null);
    }

    public final void setEditFilterId(String str) {
        this.editFilterId = str;
    }

    public final void setEditFilterLabel(String str) {
        this.editFilterLabel = str;
    }

    public final void setEditFilterName(String str) {
        this.editFilterName = str;
    }

    public final void setEditedWithLightingFilter(Boolean bool) {
        this.editedWithLightingFilter = bool;
    }

    public final void setFilter(int i) {
        this.filter = i;
    }

    public final void setFilterIntensity(Float f) {
        this.filterIntensity = f;
    }

    public final void setFilterLocalPath(String str) {
        this.filterLocalPath = str;
    }

    public final void setSelectedFilterResId(String str) {
        this.selectedFilterResId = str;
    }

    public final void setSlotId(String str) {
        this.slotId = str;
    }

    public FilterModel(String str, Boolean bool, Float f, String str2, int i, String str3, String str4, String str5, String str6) {
        this.editFilterId = str;
        this.editedWithLightingFilter = bool;
        this.filterIntensity = f;
        this.filterLocalPath = str2;
        this.filter = i;
        this.selectedFilterResId = str3;
        this.editFilterLabel = str4;
        this.editFilterName = str5;
        this.slotId = str6;
    }
}
