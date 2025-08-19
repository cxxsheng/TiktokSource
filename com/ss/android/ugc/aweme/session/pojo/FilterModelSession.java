package com.ss.android.ugc.aweme.session.pojo;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.session.pojo.FilterModelSession;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes49.dex */
public final class FilterModelSession implements Parcelable, Serializable {
    public static final Parcelable.Creator<FilterModelSession> CREATOR = new Parcelable.Creator<FilterModelSession>() { // from class: X.0FtO
        @Override // android.os.Parcelable.Creator
        public final FilterModelSession[] newArray(int i) {
            return new FilterModelSession[i];
        }

        @Override // android.os.Parcelable.Creator
        public final FilterModelSession createFromParcel(Parcel parcel) {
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
            return new FilterModelSession(string, boolValueOf, fValueOf, parcel.readString(), parcel.readInt(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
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

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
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

    public FilterModelSession() {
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

    public FilterModelSession(String str, Boolean bool, Float f, String str2, int i, String str3, String str4, String str5, String str6) {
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
