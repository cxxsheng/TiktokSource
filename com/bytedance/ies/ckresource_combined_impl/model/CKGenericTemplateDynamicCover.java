package com.bytedance.ies.ckresource_combined_impl.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateDynamicCover;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes2.dex */
public final class CKGenericTemplateDynamicCover implements Parcelable, Serializable {
    public static final Parcelable.Creator CREATOR = new Parcelable.Creator() { // from class: X.0Gqm
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            return new CKGenericTemplateDynamicCover(parcel.readString());
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i) {
            return new CKGenericTemplateDynamicCover[i];
        }
    };
    public String url;

    private Object[] getObjects() {
        return new Object[]{this.url};
    }

    public final CKGenericTemplateDynamicCover copy(String str) {
        return new CKGenericTemplateDynamicCover(str);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof CKGenericTemplateDynamicCover) {
            return CheckNpe.checkEqual(((CKGenericTemplateDynamicCover) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("CKGenericTemplateDynamicCover:%s", getObjects());
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.url);
    }

    public final String getUrl() {
        return this.url;
    }

    public CKGenericTemplateDynamicCover() {
        this(null);
    }

    public final void setUrl(String str) {
        this.url = str;
    }

    public CKGenericTemplateDynamicCover(String str) {
        this.url = str;
    }
}
