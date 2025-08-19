package com.bytedance.ies.ckresource_combined_impl.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateCover;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes19.dex */
public final class CKGenericTemplateCover implements Parcelable, Serializable {
    public static final Parcelable.Creator CREATOR = new Parcelable.Creator() { // from class: X.0eXu
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            return new CKGenericTemplateCover(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i) {
            return new CKGenericTemplateCover[i];
        }
    };
    public String icon_size;
    public String icon_type;
    public String md5;
    public String url;

    private Object[] getObjects() {
        return new Object[]{this.md5, this.icon_size, this.icon_type, this.url};
    }

    public final CKGenericTemplateCover copy(String str, String str2, String str3, String str4) {
        return new CKGenericTemplateCover(str, str2, str3, str4);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof CKGenericTemplateCover) {
            return CheckNpe.checkEqual(((CKGenericTemplateCover) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("CKGenericTemplateCover:%s,%s,%s,%s", getObjects());
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.md5);
        parcel.writeString(this.icon_size);
        parcel.writeString(this.icon_type);
        parcel.writeString(this.url);
    }

    public final String getIcon_size() {
        return this.icon_size;
    }

    public final String getIcon_type() {
        return this.icon_type;
    }

    public final String getMd5() {
        return this.md5;
    }

    public final String getUrl() {
        return this.url;
    }

    public CKGenericTemplateCover() {
        this(null, null, null, null);
    }

    public final void setIcon_size(String str) {
        this.icon_size = str;
    }

    public final void setIcon_type(String str) {
        this.icon_type = str;
    }

    public final void setMd5(String str) {
        this.md5 = str;
    }

    public final void setUrl(String str) {
        this.url = str;
    }

    public CKGenericTemplateCover(String str, String str2, String str3, String str4) {
        this.md5 = str;
        this.icon_size = str2;
        this.icon_type = str3;
        this.url = str4;
    }
}
