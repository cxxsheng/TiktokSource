package com.bytedance.ies.ckresource_combined_impl.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateDynamicCover;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateDynamicCoverMap;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes2.dex */
public final class CKGenericTemplateDynamicCoverMap implements Parcelable, Serializable {
    public static final Parcelable.Creator CREATOR = new Parcelable.Creator() { // from class: X.0Gql
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            return new CKGenericTemplateDynamicCoverMap(parcel.readInt() != 0 ? (CKGenericTemplateDynamicCover) CKGenericTemplateDynamicCover.CREATOR.createFromParcel(parcel) : null);
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i) {
            return new CKGenericTemplateDynamicCoverMap[i];
        }
    };
    public CKGenericTemplateDynamicCover dynamic_cover;

    private Object[] getObjects() {
        return new Object[]{this.dynamic_cover};
    }

    public final CKGenericTemplateDynamicCoverMap copy(CKGenericTemplateDynamicCover cKGenericTemplateDynamicCover) {
        return new CKGenericTemplateDynamicCoverMap(cKGenericTemplateDynamicCover);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof CKGenericTemplateDynamicCoverMap) {
            return CheckNpe.checkEqual(((CKGenericTemplateDynamicCoverMap) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("CKGenericTemplateDynamicCoverMap:%s", getObjects());
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        CKGenericTemplateDynamicCover cKGenericTemplateDynamicCover = this.dynamic_cover;
        if (cKGenericTemplateDynamicCover == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            cKGenericTemplateDynamicCover.writeToParcel(parcel, 0);
        }
    }

    public final CKGenericTemplateDynamicCover getDynamic_cover() {
        return this.dynamic_cover;
    }

    public CKGenericTemplateDynamicCoverMap() {
        this(null);
    }

    public final void setDynamic_cover(CKGenericTemplateDynamicCover cKGenericTemplateDynamicCover) {
        this.dynamic_cover = cKGenericTemplateDynamicCover;
    }

    public CKGenericTemplateDynamicCoverMap(CKGenericTemplateDynamicCover cKGenericTemplateDynamicCover) {
        this.dynamic_cover = cKGenericTemplateDynamicCover;
    }
}
