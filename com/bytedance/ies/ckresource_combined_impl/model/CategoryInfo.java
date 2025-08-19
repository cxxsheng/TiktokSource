package com.bytedance.ies.ckresource_combined_impl.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.ies.ckresource_combined_impl.model.CategoryInfo;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes2.dex */
public final class CategoryInfo implements Serializable, Parcelable {
    public static final Parcelable.Creator CREATOR = new Parcelable.Creator() { // from class: X.0Fga
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            Boolean boolValueOf;
            long j = parcel.readLong();
            String string = parcel.readString();
            String string2 = parcel.readString();
            if (parcel.readInt() != 0) {
                boolValueOf = Boolean.valueOf(parcel.readInt() != 0);
            } else {
                boolValueOf = null;
            }
            return new CategoryInfo(j, string, string2, boolValueOf, parcel.readInt() != 0 ? Long.valueOf(parcel.readLong()) : null);
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i) {
            return new CategoryInfo[i];
        }
    };
    public String icon_url;
    public long id;
    public Boolean is_default;
    public Long is_enterprise;
    public String name;

    private Object[] getObjects() {
        return new Object[]{Long.valueOf(this.id), this.name, this.icon_url, this.is_default, this.is_enterprise};
    }

    public final CategoryInfo copy(long j, String str, String str2, Boolean bool, Long l) {
        return new CategoryInfo(j, str, str2, bool, l);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof CategoryInfo) {
            return CheckNpe.checkEqual(((CategoryInfo) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("CategoryInfo:%s,%s,%s,%s,%s", getObjects());
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.id);
        parcel.writeString(this.name);
        parcel.writeString(this.icon_url);
        Boolean bool = this.is_default;
        if (bool != null) {
            parcel.writeInt(1);
            parcel.writeInt(bool.booleanValue() ? 1 : 0);
        } else {
            parcel.writeInt(0);
        }
        Long l = this.is_enterprise;
        if (l == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeLong(l.longValue());
        }
    }

    public final String getIcon_url() {
        return this.icon_url;
    }

    public final long getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public final Boolean is_default() {
        return this.is_default;
    }

    public final Long is_enterprise() {
        return this.is_enterprise;
    }

    public final void setIcon_url(String str) {
        this.icon_url = str;
    }

    public final void setId(long j) {
        this.id = j;
    }

    public final void setName(String str) {
        this.name = str;
    }

    public final void set_default(Boolean bool) {
        this.is_default = bool;
    }

    public final void set_enterprise(Long l) {
        this.is_enterprise = l;
    }

    public CategoryInfo(long j, String str, String str2, Boolean bool, Long l) {
        this.id = j;
        this.name = str;
        this.icon_url = str2;
        this.is_default = bool;
        this.is_enterprise = l;
    }
}
