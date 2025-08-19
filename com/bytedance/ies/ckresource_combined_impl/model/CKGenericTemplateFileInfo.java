package com.bytedance.ies.ckresource_combined_impl.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateFileInfo;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.List;
import java.util.Objects;

/* loaded from: classes2.dex */
public final class CKGenericTemplateFileInfo implements Parcelable, Serializable {
    public static final Parcelable.Creator CREATOR = new Parcelable.Creator() { // from class: X.0Gqp
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            return new CKGenericTemplateFileInfo(parcel.createStringArrayList());
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i) {
            return new CKGenericTemplateFileInfo[i];
        }
    };
    public List<String> dependency;

    private Object[] getObjects() {
        return new Object[]{this.dependency};
    }

    public final CKGenericTemplateFileInfo copy(List<String> list) {
        return new CKGenericTemplateFileInfo(list);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof CKGenericTemplateFileInfo) {
            return CheckNpe.checkEqual(((CKGenericTemplateFileInfo) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("CKGenericTemplateFileInfo:%s", getObjects());
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeStringList(this.dependency);
    }

    public final List<String> getDependency() {
        return this.dependency;
    }

    public CKGenericTemplateFileInfo() {
        this(null);
    }

    public final void setDependency(List<String> list) {
        this.dependency = list;
    }

    public CKGenericTemplateFileInfo(List<String> list) {
        this.dependency = list;
    }
}
