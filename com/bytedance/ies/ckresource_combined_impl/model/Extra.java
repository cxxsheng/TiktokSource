package com.bytedance.ies.ckresource_combined_impl.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.ies.ckresource_combined_impl.model.Extra;
import com.bytedance.ies.ckresource_combined_impl.model.FilterReasonResult;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

/* loaded from: classes2.dex */
public final class Extra implements Serializable, Parcelable {
    public static final Parcelable.Creator CREATOR = new Parcelable.Creator() { // from class: X.0FgV
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            ArrayList arrayList;
            if (parcel.readInt() != 0) {
                int i = parcel.readInt();
                arrayList = new ArrayList(i);
                while (i != 0) {
                    arrayList.add(FilterReasonResult.CREATOR.createFromParcel(parcel));
                    i--;
                }
            } else {
                arrayList = null;
            }
            return new Extra(arrayList);
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i) {
            return new Extra[i];
        }
    };
    public List<FilterReasonResult> filtered_template;

    private Object[] getObjects() {
        return new Object[]{this.filtered_template};
    }

    public final Extra copy(List<FilterReasonResult> list) {
        return new Extra(list);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Extra) {
            return CheckNpe.checkEqual(((Extra) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("Extra:%s", getObjects());
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        List<FilterReasonResult> list = this.filtered_template;
        if (list == null) {
            parcel.writeInt(0);
            return;
        }
        parcel.writeInt(1);
        parcel.writeInt(list.size());
        Iterator<FilterReasonResult> it = list.iterator();
        while (it.hasNext()) {
            it.next().writeToParcel(parcel, 0);
        }
    }

    public final List<FilterReasonResult> getFiltered_template() {
        return this.filtered_template;
    }

    public Extra() {
        this(null);
    }

    public final void setFiltered_template(List<FilterReasonResult> list) {
        this.filtered_template = list;
    }

    public Extra(List<FilterReasonResult> list) {
        this.filtered_template = list;
    }
}
