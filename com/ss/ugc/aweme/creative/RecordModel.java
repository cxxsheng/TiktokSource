package com.ss.ugc.aweme.creative;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.creative.RecordModel;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public class RecordModel implements Parcelable, Serializable {
    public static final Parcelable.Creator<RecordModel> CREATOR = new Parcelable.Creator<RecordModel>() { // from class: X.0RYP
        @Override // android.os.Parcelable.Creator
        public final RecordModel[] newArray(int i) {
            return new RecordModel[i];
        }

        @Override // android.os.Parcelable.Creator
        public final RecordModel createFromParcel(Parcel parcel) {
            boolean z;
            Boolean boolValueOf;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            boolean z2 = true;
            Boolean boolValueOf2 = null;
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
                if (parcel.readInt() == 0) {
                    z2 = false;
                }
                boolValueOf2 = Boolean.valueOf(z2);
            }
            return new RecordModel(boolValueOf, boolValueOf2, parcel.readString());
        }
    };

    @SerializedName("creation_source_from")
    public String creationSourceFrom;

    @SerializedName("is_from_fragment_record_page")
    public Boolean isFromFragmentRecordPage;

    @SerializedName("is_time_changed_by_hands_free")
    public Boolean isTimeChangedByHandsFree;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        Boolean bool = this.isTimeChangedByHandsFree;
        if (bool == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool.booleanValue() ? 1 : 0);
        }
        Boolean bool2 = this.isFromFragmentRecordPage;
        if (bool2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool2.booleanValue() ? 1 : 0);
        }
        dest.writeString(this.creationSourceFrom);
    }

    public final String getCreationSourceFrom() {
        return this.creationSourceFrom;
    }

    public final Boolean isFromFragmentRecordPage() {
        return this.isFromFragmentRecordPage;
    }

    public final Boolean isTimeChangedByHandsFree() {
        return this.isTimeChangedByHandsFree;
    }

    public RecordModel() {
        this(null, null, null);
    }

    public final void setCreationSourceFrom(String str) {
        this.creationSourceFrom = str;
    }

    public final void setFromFragmentRecordPage(Boolean bool) {
        this.isFromFragmentRecordPage = bool;
    }

    public final void setTimeChangedByHandsFree(Boolean bool) {
        this.isTimeChangedByHandsFree = bool;
    }

    public RecordModel(Boolean bool, Boolean bool2, String str) {
        this.isTimeChangedByHandsFree = bool;
        this.isFromFragmentRecordPage = bool2;
        this.creationSourceFrom = str;
    }
}
