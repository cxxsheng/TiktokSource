package com.bytedance.ies.ckresource_combined_impl.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.ies.ckresource_combined_impl.model.FilterReason;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes2.dex */
public final class FilterReason implements Serializable, Parcelable {
    public static final Parcelable.Creator CREATOR = new Parcelable.Creator() { // from class: X.0FgX
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            return new FilterReason(parcel.readInt() != 0 ? Integer.valueOf(parcel.readInt()) : null, parcel.readString());
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i) {
            return new FilterReason[i];
        }
    };
    public String filter_reason;
    public Integer filter_type;

    private Object[] getObjects() {
        return new Object[]{this.filter_type, this.filter_reason};
    }

    public final FilterReason copy(Integer num, String str) {
        return new FilterReason(num, str);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof FilterReason) {
            return CheckNpe.checkEqual(((FilterReason) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("FilterReason:%s,%s", getObjects());
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int iIntValue;
        Integer num = this.filter_type;
        if (num != null) {
            parcel.writeInt(1);
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        parcel.writeInt(iIntValue);
        parcel.writeString(this.filter_reason);
    }

    public final String getFilter_reason() {
        return this.filter_reason;
    }

    public final Integer getFilter_type() {
        return this.filter_type;
    }

    public FilterReason() {
        this(null, null);
    }

    public final void setFilter_reason(String str) {
        this.filter_reason = str;
    }

    public final void setFilter_type(Integer num) {
        this.filter_type = num;
    }

    public FilterReason(Integer num, String str) {
        this.filter_type = num;
        this.filter_reason = str;
    }
}
