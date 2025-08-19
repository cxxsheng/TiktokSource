package com.bytedance.ies.ckresource_combined_impl.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateAuthor;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateAuthorURL;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes2.dex */
public final class CKGenericTemplateAuthor implements Parcelable, Serializable {
    public static final Parcelable.Creator CREATOR = new Parcelable.Creator() { // from class: X.0FlJ
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            return new CKGenericTemplateAuthor(parcel.readString(), parcel.readString(), (CKGenericTemplateAuthorURL) CKGenericTemplateAuthorURL.CREATOR.createFromParcel(parcel));
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i) {
            return new CKGenericTemplateAuthor[i];
        }
    };
    public String name;
    public String uid;
    public CKGenericTemplateAuthorURL url_struct;

    private Object[] getObjects() {
        return new Object[]{this.uid, this.name, this.url_struct};
    }

    public final CKGenericTemplateAuthor copy(String str, String str2, CKGenericTemplateAuthorURL cKGenericTemplateAuthorURL) {
        return new CKGenericTemplateAuthor(str, str2, cKGenericTemplateAuthorURL);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof CKGenericTemplateAuthor) {
            return CheckNpe.checkEqual(((CKGenericTemplateAuthor) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("CKGenericTemplateAuthor:%s,%s,%s", getObjects());
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.uid);
        parcel.writeString(this.name);
        this.url_struct.writeToParcel(parcel, 0);
    }

    public final String getName() {
        return this.name;
    }

    public final String getUid() {
        return this.uid;
    }

    public final CKGenericTemplateAuthorURL getUrl_struct() {
        return this.url_struct;
    }

    public final void setName(String str) {
        this.name = str;
    }

    public final void setUid(String str) {
        this.uid = str;
    }

    public final void setUrl_struct(CKGenericTemplateAuthorURL cKGenericTemplateAuthorURL) {
        this.url_struct = cKGenericTemplateAuthorURL;
    }

    public CKGenericTemplateAuthor(String str, String str2, CKGenericTemplateAuthorURL cKGenericTemplateAuthorURL) {
        this.uid = str;
        this.name = str2;
        this.url_struct = cKGenericTemplateAuthorURL;
    }
}
