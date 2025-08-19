package com.bytedance.ies.ckresource_combined_impl.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.ies.ckresource_combined_impl.model.FilterReason;
import com.bytedance.ies.ckresource_combined_impl.model.FilterReasonResult;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes2.dex */
public final class FilterReasonResult implements Serializable, Parcelable {
    public static final Parcelable.Creator CREATOR = new Parcelable.Creator() { // from class: X.0FgW
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            return new FilterReasonResult(parcel.readInt() != 0 ? Long.valueOf(parcel.readLong()) : null, parcel.readInt() != 0 ? (FilterReason) FilterReason.CREATOR.createFromParcel(parcel) : null);
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i) {
            return new FilterReasonResult[i];
        }
    };
    public FilterReason filter_reason;
    public Long t_id;

    private Object[] getObjects() {
        return new Object[]{this.t_id, this.filter_reason};
    }

    public final FilterReasonResult copy(Long l, FilterReason filterReason) {
        return new FilterReasonResult(l, filterReason);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof FilterReasonResult) {
            return CheckNpe.checkEqual(((FilterReasonResult) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("FilterReasonResult:%s,%s", getObjects());
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        Long l = this.t_id;
        if (l != null) {
            parcel.writeInt(1);
            parcel.writeLong(l.longValue());
        } else {
            parcel.writeInt(0);
        }
        FilterReason filterReason = this.filter_reason;
        if (filterReason == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            filterReason.writeToParcel(parcel, 0);
        }
    }

    public final FilterReason getFilter_reason() {
        return this.filter_reason;
    }

    public final Long getT_id() {
        return this.t_id;
    }

    public FilterReasonResult() {
        this(null, null);
    }

    public final void setFilter_reason(FilterReason filterReason) {
        this.filter_reason = filterReason;
    }

    public final void setT_id(Long l) {
        this.t_id = l;
    }

    public FilterReasonResult(Long l, FilterReason filterReason) {
        this.t_id = l;
        this.filter_reason = filterReason;
    }
}
