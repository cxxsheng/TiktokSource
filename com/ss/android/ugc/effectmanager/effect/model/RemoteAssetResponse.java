package com.ss.android.ugc.effectmanager.effect.model;

import X.AbstractC2317351FgY;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class RemoteAssetResponse extends AbstractC2317351FgY<RemoteAssetData> implements Parcelable, Serializable {
    public static final Parcelable.Creator<RemoteAssetResponse> CREATOR = new Creator();
    public RemoteAssetData data;
    public String message;
    public int status_code;
    public Boolean updated;

    public static final class Creator implements Parcelable.Creator<RemoteAssetResponse> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final RemoteAssetResponse createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            Boolean boolValueOf = null;
            RemoteAssetData remoteAssetDataCreateFromParcel = parcel.readInt() == 0 ? null : RemoteAssetData.CREATOR.createFromParcel(parcel);
            String string = parcel.readString();
            if (parcel.readInt() != 0) {
                boolValueOf = Boolean.valueOf(parcel.readInt() != 0);
            }
            return new RemoteAssetResponse(remoteAssetDataCreateFromParcel, string, boolValueOf, parcel.readInt());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final RemoteAssetResponse[] newArray(int i) {
            return new RemoteAssetResponse[i];
        }
    }

    @Override // X.AbstractC2317351FgY
    public boolean checkValue() {
        return true;
    }

    public final RemoteAssetResponse copy(RemoteAssetData remoteAssetData, String str, Boolean bool, int i) {
        return new RemoteAssetResponse(remoteAssetData, str, bool, i);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RemoteAssetResponse)) {
            return false;
        }
        RemoteAssetResponse remoteAssetResponse = (RemoteAssetResponse) obj;
        return Intrinsics.areEqual(this.data, remoteAssetResponse.data) && Intrinsics.areEqual(this.message, remoteAssetResponse.message) && Intrinsics.areEqual(this.updated, remoteAssetResponse.updated) && this.status_code == remoteAssetResponse.status_code;
    }

    public int hashCode() {
        RemoteAssetData remoteAssetData = this.data;
        int iHashCode = (remoteAssetData == null ? 0 : remoteAssetData.hashCode()) * 31;
        String str = this.message;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Boolean bool = this.updated;
        return ((iHashCode2 + (bool != null ? bool.hashCode() : 0)) * 31) + this.status_code;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i) {
        Intrinsics.checkNotNullParameter(out, "out");
        RemoteAssetData remoteAssetData = this.data;
        if (remoteAssetData == null) {
            out.writeInt(0);
        } else {
            out.writeInt(1);
            remoteAssetData.writeToParcel(out, i);
        }
        out.writeString(this.message);
        Boolean bool = this.updated;
        if (bool == null) {
            out.writeInt(0);
        } else {
            out.writeInt(1);
            out.writeInt(bool.booleanValue() ? 1 : 0);
        }
        out.writeInt(this.status_code);
    }

    public final RemoteAssetData getData() {
        return this.data;
    }

    public final String getMessage() {
        return this.message;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // X.AbstractC2317351FgY
    public RemoteAssetData getResponseData() {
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

    public final Boolean getUpdated() {
        return this.updated;
    }

    public RemoteAssetResponse() {
        this(null, null, null, 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("(status_code: ");
        sb.append(this.status_code);
        sb.append(", message: ");
        sb.append((Object) this.message);
        sb.append(", data: ");
        sb.append(this.data);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final void setData(RemoteAssetData remoteAssetData) {
        this.data = remoteAssetData;
    }

    public final void setMessage(String str) {
        this.message = str;
    }

    public final void setStatus_code(int i) {
        this.status_code = i;
    }

    public final void setUpdated(Boolean bool) {
        this.updated = bool;
    }

    public RemoteAssetResponse(RemoteAssetData remoteAssetData, String str, Boolean bool, int i) {
        this.data = remoteAssetData;
        this.message = str;
        this.updated = bool;
        this.status_code = i;
    }
}
