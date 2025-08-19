package com.bytedance.ies.ckresource_combined_impl.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.ies.ckresource_combined_impl.model.SearchItem;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes2.dex */
public final class SearchItem implements Serializable, Parcelable {
    public static final Parcelable.Creator CREATOR = new Parcelable.Creator() { // from class: X.0FgS
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            return new SearchItem(parcel.readString(), parcel.readInt() != 0 ? Long.valueOf(parcel.readLong()) : null);
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i) {
            return new SearchItem[i];
        }
    };
    public Long group_id;
    public String name;

    private Object[] getObjects() {
        return new Object[]{this.name, this.group_id};
    }

    public final SearchItem copy(String str, Long l) {
        return new SearchItem(str, l);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof SearchItem) {
            return CheckNpe.checkEqual(((SearchItem) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("SearchItem:%s,%s", getObjects());
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.name);
        Long l = this.group_id;
        if (l == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeLong(l.longValue());
        }
    }

    public final Long getGroup_id() {
        return this.group_id;
    }

    public final String getName() {
        return this.name;
    }

    public SearchItem() {
        this(null, null);
    }

    public final void setGroup_id(Long l) {
        this.group_id = l;
    }

    public final void setName(String str) {
        this.name = str;
    }

    public SearchItem(String str, Long l) {
        this.name = str;
        this.group_id = l;
    }
}
