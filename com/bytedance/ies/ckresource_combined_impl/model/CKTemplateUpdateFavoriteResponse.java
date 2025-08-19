package com.bytedance.ies.ckresource_combined_impl.model;

import X.AbstractC2317351FgY;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.ies.ckresource_combined_impl.model.CKTemplateUpdateFavoriteResponse;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class CKTemplateUpdateFavoriteResponse extends AbstractC2317351FgY<CKTemplateUpdateFavoriteData> implements Serializable, Parcelable {
    public static final Parcelable.Creator CREATOR = new Parcelable.Creator() { // from class: X.0Fgl
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            return new CKTemplateUpdateFavoriteResponse(parcel.readInt(), parcel.readString());
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i) {
            return new CKTemplateUpdateFavoriteResponse[i];
        }
    };
    public String message;
    public int status_code;

    @Override // X.AbstractC2317351FgY
    public boolean checkValue() {
        return true;
    }

    public final CKTemplateUpdateFavoriteResponse copy(int i, String str) {
        return new CKTemplateUpdateFavoriteResponse(i, str);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CKTemplateUpdateFavoriteResponse)) {
            return false;
        }
        CKTemplateUpdateFavoriteResponse cKTemplateUpdateFavoriteResponse = (CKTemplateUpdateFavoriteResponse) obj;
        return this.status_code == cKTemplateUpdateFavoriteResponse.status_code && Intrinsics.areEqual(this.message, cKTemplateUpdateFavoriteResponse.message);
    }

    public int hashCode() {
        int i = this.status_code * 31;
        String str = this.message;
        return i + (str != null ? str.hashCode() : 0);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.status_code);
        parcel.writeString(this.message);
    }

    public final String getMessage() {
        return this.message;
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

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // X.AbstractC2317351FgY
    public CKTemplateUpdateFavoriteData getResponseData() {
        return new CKTemplateUpdateFavoriteData();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("(status_code: ");
        sb.append(this.status_code);
        sb.append(", message: ");
        sb.append(this.message);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final void setMessage(String str) {
        this.message = str;
    }

    public final void setStatus_code(int i) {
        this.status_code = i;
    }

    public CKTemplateUpdateFavoriteResponse(int i, String str) {
        this.status_code = i;
        this.message = str;
    }
}
