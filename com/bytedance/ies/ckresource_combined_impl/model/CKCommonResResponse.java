package com.bytedance.ies.ckresource_combined_impl.model;

import X.AbstractC2317351FgY;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.ies.ckresource_combined_impl.model.CKCommonResResponse;
import com.bytedance.ies.ckresource_combined_impl.model.CommonResourceData;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class CKCommonResResponse extends AbstractC2317351FgY<CommonResourceData> implements Parcelable, Serializable {
    public static final Parcelable.Creator CREATOR = new Parcelable.Creator() { // from class: X.0FgP
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            return new CKCommonResResponse(parcel.readInt() != 0 ? (CommonResourceData) CommonResourceData.CREATOR.createFromParcel(parcel) : null, parcel.readString(), parcel.readInt());
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i) {
            return new CKCommonResResponse[i];
        }
    };
    public CommonResourceData data;
    public String message;
    public int status_code;

    public final CKCommonResResponse copy(CommonResourceData commonResourceData, String str, int i) {
        return new CKCommonResResponse(commonResourceData, str, i);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CKCommonResResponse)) {
            return false;
        }
        CKCommonResResponse cKCommonResResponse = (CKCommonResResponse) obj;
        return Intrinsics.areEqual(this.data, cKCommonResResponse.data) && Intrinsics.areEqual(this.message, cKCommonResResponse.message) && this.status_code == cKCommonResResponse.status_code;
    }

    public int hashCode() {
        CommonResourceData commonResourceData = this.data;
        int iHashCode = (commonResourceData != null ? commonResourceData.hashCode() : 0) * 31;
        String str = this.message;
        return ((iHashCode + (str != null ? str.hashCode() : 0)) * 31) + this.status_code;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        CommonResourceData commonResourceData = this.data;
        if (commonResourceData != null) {
            parcel.writeInt(1);
            commonResourceData.writeToParcel(parcel, 0);
        } else {
            parcel.writeInt(0);
        }
        parcel.writeString(this.message);
        parcel.writeInt(this.status_code);
    }

    public final CommonResourceData getData() {
        return this.data;
    }

    public final String getMessage() {
        return this.message;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // X.AbstractC2317351FgY
    public CommonResourceData getResponseData() {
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

    public CKCommonResResponse() {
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

    public final void setData(CommonResourceData commonResourceData) {
        this.data = commonResourceData;
    }

    public final void setMessage(String str) {
        this.message = str;
    }

    public final void setStatus_code(int i) {
        this.status_code = i;
    }

    public CKCommonResResponse(CommonResourceData commonResourceData, String str, int i) {
        this.data = commonResourceData;
        this.message = str;
        this.status_code = i;
    }
}
