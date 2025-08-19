package com.bytedance.ies.ckresource_combined_impl.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateVideoInfo;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateVideoMap;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes2.dex */
public final class CKGenericTemplateVideoMap implements Parcelable, Serializable {
    public static final Parcelable.Creator CREATOR = new Parcelable.Creator() { // from class: X.0FlD
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            return new CKGenericTemplateVideoMap(parcel.readInt() != 0 ? (CKGenericTemplateVideoInfo) CKGenericTemplateVideoInfo.CREATOR.createFromParcel(parcel) : null);
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i) {
            return new CKGenericTemplateVideoMap[i];
        }
    };
    public CKGenericTemplateVideoInfo video_info;

    private Object[] getObjects() {
        return new Object[]{this.video_info};
    }

    public final CKGenericTemplateVideoMap copy(CKGenericTemplateVideoInfo cKGenericTemplateVideoInfo) {
        return new CKGenericTemplateVideoMap(cKGenericTemplateVideoInfo);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof CKGenericTemplateVideoMap) {
            return CheckNpe.checkEqual(((CKGenericTemplateVideoMap) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("CKGenericTemplateVideoMap:%s", getObjects());
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        CKGenericTemplateVideoInfo cKGenericTemplateVideoInfo = this.video_info;
        if (cKGenericTemplateVideoInfo == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            cKGenericTemplateVideoInfo.writeToParcel(parcel, 0);
        }
    }

    public final CKGenericTemplateVideoInfo getVideo_info() {
        return this.video_info;
    }

    public CKGenericTemplateVideoMap() {
        this(null);
    }

    public final void setVideo_info(CKGenericTemplateVideoInfo cKGenericTemplateVideoInfo) {
        this.video_info = cKGenericTemplateVideoInfo;
    }

    public CKGenericTemplateVideoMap(CKGenericTemplateVideoInfo cKGenericTemplateVideoInfo) {
        this.video_info = cKGenericTemplateVideoInfo;
    }
}
