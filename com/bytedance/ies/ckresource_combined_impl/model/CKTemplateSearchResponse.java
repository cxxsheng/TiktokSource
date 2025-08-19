package com.bytedance.ies.ckresource_combined_impl.model;

import X.AbstractC2317351FgY;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.ies.ckresource_combined_impl.model.CKSearchData;
import com.bytedance.ies.ckresource_combined_impl.model.CKTemplateSearchResponse;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class CKTemplateSearchResponse extends AbstractC2317351FgY<CKSearchData> implements Serializable, Parcelable {
    public static final Parcelable.Creator CREATOR = new Parcelable.Creator() { // from class: X.0FgK
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            return new CKTemplateSearchResponse(parcel.readInt(), parcel.readString(), parcel.readInt() != 0 ? (CKSearchData) CKSearchData.CREATOR.createFromParcel(parcel) : null);
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i) {
            return new CKTemplateSearchResponse[i];
        }
    };
    public CKSearchData data;
    public String message;
    public int status_code;

    public final CKTemplateSearchResponse copy(int i, String str, CKSearchData cKSearchData) {
        return new CKTemplateSearchResponse(i, str, cKSearchData);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CKTemplateSearchResponse)) {
            return false;
        }
        CKTemplateSearchResponse cKTemplateSearchResponse = (CKTemplateSearchResponse) obj;
        return this.status_code == cKTemplateSearchResponse.status_code && Intrinsics.areEqual(this.message, cKTemplateSearchResponse.message) && Intrinsics.areEqual(this.data, cKTemplateSearchResponse.data);
    }

    public int hashCode() {
        int i = this.status_code * 31;
        String str = this.message;
        int iHashCode = (i + (str != null ? str.hashCode() : 0)) * 31;
        CKSearchData cKSearchData = this.data;
        return iHashCode + (cKSearchData != null ? cKSearchData.hashCode() : 0);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.status_code);
        parcel.writeString(this.message);
        CKSearchData cKSearchData = this.data;
        if (cKSearchData == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            cKSearchData.writeToParcel(parcel, 0);
        }
    }

    public final CKSearchData getData() {
        return this.data;
    }

    public final String getMessage() {
        return this.message;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // X.AbstractC2317351FgY
    public CKSearchData getResponseData() {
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

    public final void setData(CKSearchData cKSearchData) {
        this.data = cKSearchData;
    }

    public final void setMessage(String str) {
        this.message = str;
    }

    public final void setStatus_code(int i) {
        this.status_code = i;
    }

    public CKTemplateSearchResponse(int i, String str, CKSearchData cKSearchData) {
        this.status_code = i;
        this.message = str;
        this.data = cKSearchData;
    }
}
