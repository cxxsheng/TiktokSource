package com.bytedance.ies.ckresource_combined_impl.model;

import X.AbstractC2317351FgY;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.ies.ckresource_combined_impl.model.CKSearchTipsData;
import com.bytedance.ies.ckresource_combined_impl.model.CKTemplateSearchTipsResponse;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class CKTemplateSearchTipsResponse extends AbstractC2317351FgY<CKSearchTipsData> implements Serializable, Parcelable {
    public static final Parcelable.Creator CREATOR = new Parcelable.Creator() { // from class: X.0FgL
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            return new CKTemplateSearchTipsResponse(parcel.readInt(), parcel.readString(), parcel.readInt() != 0 ? (CKSearchTipsData) CKSearchTipsData.CREATOR.createFromParcel(parcel) : null);
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i) {
            return new CKTemplateSearchTipsResponse[i];
        }
    };
    public CKSearchTipsData data;
    public String message;
    public int status_code;

    public final CKTemplateSearchTipsResponse copy(int i, String str, CKSearchTipsData cKSearchTipsData) {
        return new CKTemplateSearchTipsResponse(i, str, cKSearchTipsData);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CKTemplateSearchTipsResponse)) {
            return false;
        }
        CKTemplateSearchTipsResponse cKTemplateSearchTipsResponse = (CKTemplateSearchTipsResponse) obj;
        return this.status_code == cKTemplateSearchTipsResponse.status_code && Intrinsics.areEqual(this.message, cKTemplateSearchTipsResponse.message) && Intrinsics.areEqual(this.data, cKTemplateSearchTipsResponse.data);
    }

    public int hashCode() {
        int i = this.status_code * 31;
        String str = this.message;
        int iHashCode = (i + (str != null ? str.hashCode() : 0)) * 31;
        CKSearchTipsData cKSearchTipsData = this.data;
        return iHashCode + (cKSearchTipsData != null ? cKSearchTipsData.hashCode() : 0);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.status_code);
        parcel.writeString(this.message);
        CKSearchTipsData cKSearchTipsData = this.data;
        if (cKSearchTipsData == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            cKSearchTipsData.writeToParcel(parcel, 0);
        }
    }

    public final CKSearchTipsData getData() {
        return this.data;
    }

    public final String getMessage() {
        return this.message;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // X.AbstractC2317351FgY
    public CKSearchTipsData getResponseData() {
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

    public final void setData(CKSearchTipsData cKSearchTipsData) {
        this.data = cKSearchTipsData;
    }

    public final void setMessage(String str) {
        this.message = str;
    }

    public final void setStatus_code(int i) {
        this.status_code = i;
    }

    public CKTemplateSearchTipsResponse(int i, String str, CKSearchTipsData cKSearchTipsData) {
        this.status_code = i;
        this.message = str;
        this.data = cKSearchTipsData;
    }
}
