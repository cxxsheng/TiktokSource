package com.bytedance.ies.ckresource_combined_impl.model;

import X.AbstractC2317351FgY;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateIdResponse;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateList;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class CKGenericTemplateIdResponse extends AbstractC2317351FgY<CKGenericTemplateList> implements Parcelable, Serializable {
    public static final Parcelable.Creator CREATOR = new Parcelable.Creator() { // from class: X.0Fgn
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            return new CKGenericTemplateIdResponse(parcel.readInt() != 0 ? (CKGenericTemplateList) CKGenericTemplateList.CREATOR.createFromParcel(parcel) : null, parcel.readString(), parcel.readInt());
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i) {
            return new CKGenericTemplateIdResponse[i];
        }
    };
    public CKGenericTemplateList data;
    public String message;
    public int status_code;

    public final CKGenericTemplateIdResponse copy(CKGenericTemplateList cKGenericTemplateList, String str, int i) {
        return new CKGenericTemplateIdResponse(cKGenericTemplateList, str, i);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CKGenericTemplateIdResponse)) {
            return false;
        }
        CKGenericTemplateIdResponse cKGenericTemplateIdResponse = (CKGenericTemplateIdResponse) obj;
        return Intrinsics.areEqual(this.data, cKGenericTemplateIdResponse.data) && Intrinsics.areEqual(this.message, cKGenericTemplateIdResponse.message) && this.status_code == cKGenericTemplateIdResponse.status_code;
    }

    public int hashCode() {
        CKGenericTemplateList cKGenericTemplateList = this.data;
        int iHashCode = (cKGenericTemplateList != null ? cKGenericTemplateList.hashCode() : 0) * 31;
        String str = this.message;
        return ((iHashCode + (str != null ? str.hashCode() : 0)) * 31) + this.status_code;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        CKGenericTemplateList cKGenericTemplateList = this.data;
        if (cKGenericTemplateList != null) {
            parcel.writeInt(1);
            cKGenericTemplateList.writeToParcel(parcel, 0);
        } else {
            parcel.writeInt(0);
        }
        parcel.writeString(this.message);
        parcel.writeInt(this.status_code);
    }

    public final CKGenericTemplateList getData() {
        return this.data;
    }

    public final String getMessage() {
        return this.message;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // X.AbstractC2317351FgY
    public CKGenericTemplateList getResponseData() {
        return this.data;
    }

    @Override // X.AbstractC2317351FgY
    public String getResponseMessage() {
        return this.message;
    }

    @Override // X.AbstractC2317351FgY
    public int getStatusCode() {
        return this.status_code;
    }

    public final int getStatus_code() {
        return this.status_code;
    }

    public CKGenericTemplateIdResponse() {
        this(null, null, 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("(status_code: ");
        sb.append(this.status_code);
        sb.append(", message: ");
        sb.append(this.message);
        sb.append(", data: ");
        sb.append(this.data);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final void setData(CKGenericTemplateList cKGenericTemplateList) {
        this.data = cKGenericTemplateList;
    }

    public final void setMessage(String str) {
        this.message = str;
    }

    public final void setStatus_code(int i) {
        this.status_code = i;
    }

    public CKGenericTemplateIdResponse(CKGenericTemplateList cKGenericTemplateList, String str, int i) {
        this.data = cKGenericTemplateList;
        this.message = str;
        this.status_code = i;
    }
}
