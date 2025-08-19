package com.bytedance.ies.ckresource_combined_impl.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateRecommendCategory;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.List;
import java.util.Objects;

/* loaded from: classes2.dex */
public final class CKGenericTemplateRecommendCategory implements Parcelable, Serializable {
    public static final Parcelable.Creator CREATOR = new Parcelable.Creator() { // from class: X.0Fgc
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            return new CKGenericTemplateRecommendCategory(parcel.readInt(), parcel.readString(), parcel.readString(), parcel.readInt() != 0, parcel.readInt(), parcel.createStringArrayList());
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i) {
            return new CKGenericTemplateRecommendCategory[i];
        }
    };
    public String icon_uri;
    public int id;
    public List<String> insert_ids;
    public boolean is_default;
    public int is_enterprise;
    public String name;

    private Object[] getObjects() {
        return new Object[]{Integer.valueOf(this.id), this.name, this.icon_uri, Boolean.valueOf(this.is_default), Integer.valueOf(this.is_enterprise), this.insert_ids};
    }

    public final CKGenericTemplateRecommendCategory copy(int i, String str, String str2, boolean z, int i2, List<String> list) {
        return new CKGenericTemplateRecommendCategory(i, str, str2, z, i2, list);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof CKGenericTemplateRecommendCategory) {
            return CheckNpe.checkEqual(((CKGenericTemplateRecommendCategory) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("CKGenericTemplateRecommendCategory:%s,%s,%s,%s,%s,%s", getObjects());
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.id);
        parcel.writeString(this.name);
        parcel.writeString(this.icon_uri);
        parcel.writeInt(this.is_default ? 1 : 0);
        parcel.writeInt(this.is_enterprise);
        parcel.writeStringList(this.insert_ids);
    }

    public final String getIcon_uri() {
        return this.icon_uri;
    }

    public final int getId() {
        return this.id;
    }

    public final List<String> getInsert_ids() {
        return this.insert_ids;
    }

    public final String getName() {
        return this.name;
    }

    public final boolean is_default() {
        return this.is_default;
    }

    public final int is_enterprise() {
        return this.is_enterprise;
    }

    public CKGenericTemplateRecommendCategory() {
        this(0, null, null, true, 0, null);
    }

    public final void setIcon_uri(String str) {
        this.icon_uri = str;
    }

    public final void setId(int i) {
        this.id = i;
    }

    public final void setInsert_ids(List<String> list) {
        this.insert_ids = list;
    }

    public final void setName(String str) {
        this.name = str;
    }

    public final void set_default(boolean z) {
        this.is_default = z;
    }

    public final void set_enterprise(int i) {
        this.is_enterprise = i;
    }

    public CKGenericTemplateRecommendCategory(int i, String str, String str2, boolean z, int i2, List<String> list) {
        this.id = i;
        this.name = str;
        this.icon_uri = str2;
        this.is_default = z;
        this.is_enterprise = i2;
        this.insert_ids = list;
    }
}
