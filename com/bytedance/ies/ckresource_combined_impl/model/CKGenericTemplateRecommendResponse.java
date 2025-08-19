package com.bytedance.ies.ckresource_combined_impl.model;

import X.AbstractC2317351FgY;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateRecommendData;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateRecommendResponse;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class CKGenericTemplateRecommendResponse extends AbstractC2317351FgY<CKGenericTemplateRecommendData> implements Parcelable, Serializable {
    public static final Parcelable.Creator CREATOR = new Parcelable.Creator() { // from class: X.0Fgi
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            return new CKGenericTemplateRecommendResponse(parcel.readInt() != 0 ? (CKGenericTemplateRecommendData) CKGenericTemplateRecommendData.CREATOR.createFromParcel(parcel) : null, parcel.readString(), parcel.readInt());
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i) {
            return new CKGenericTemplateRecommendResponse[i];
        }
    };
    public CKGenericTemplateRecommendData data;
    public String message;
    public int status_code;

    public final CKGenericTemplateRecommendResponse copy(CKGenericTemplateRecommendData cKGenericTemplateRecommendData, String str, int i) {
        return new CKGenericTemplateRecommendResponse(cKGenericTemplateRecommendData, str, i);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CKGenericTemplateRecommendResponse)) {
            return false;
        }
        CKGenericTemplateRecommendResponse cKGenericTemplateRecommendResponse = (CKGenericTemplateRecommendResponse) obj;
        return Intrinsics.areEqual(this.data, cKGenericTemplateRecommendResponse.data) && Intrinsics.areEqual(this.message, cKGenericTemplateRecommendResponse.message) && this.status_code == cKGenericTemplateRecommendResponse.status_code;
    }

    public int hashCode() {
        CKGenericTemplateRecommendData cKGenericTemplateRecommendData = this.data;
        int iHashCode = (cKGenericTemplateRecommendData != null ? cKGenericTemplateRecommendData.hashCode() : 0) * 31;
        String str = this.message;
        return ((iHashCode + (str != null ? str.hashCode() : 0)) * 31) + this.status_code;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        CKGenericTemplateRecommendData cKGenericTemplateRecommendData = this.data;
        if (cKGenericTemplateRecommendData != null) {
            parcel.writeInt(1);
            cKGenericTemplateRecommendData.writeToParcel(parcel, 0);
        } else {
            parcel.writeInt(0);
        }
        parcel.writeString(this.message);
        parcel.writeInt(this.status_code);
    }

    public final CKGenericTemplateRecommendData getData() {
        return this.data;
    }

    public final String getMessage() {
        return this.message;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // X.AbstractC2317351FgY
    public CKGenericTemplateRecommendData getResponseData() {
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

    public CKGenericTemplateRecommendResponse() {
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

    public final void setData(CKGenericTemplateRecommendData cKGenericTemplateRecommendData) {
        this.data = cKGenericTemplateRecommendData;
    }

    public final void setMessage(String str) {
        this.message = str;
    }

    public final void setStatus_code(int i) {
        this.status_code = i;
    }

    public CKGenericTemplateRecommendResponse(CKGenericTemplateRecommendData cKGenericTemplateRecommendData, String str, int i) {
        this.data = cKGenericTemplateRecommendData;
        this.message = str;
        this.status_code = i;
    }
}
