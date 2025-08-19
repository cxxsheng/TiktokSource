package com.bytedance.android.xrsdk.api.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.android.xrsdk.api.model.SecurityCallInfo;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class SecurityCallInfo implements Parcelable {
    public static final Parcelable.Creator<SecurityCallInfo> CREATOR = new Parcelable.Creator<SecurityCallInfo>() { // from class: X.0k4O
        @Override // android.os.Parcelable.Creator
        public final SecurityCallInfo[] newArray(int i) {
            return new SecurityCallInfo[i];
        }

        @Override // android.os.Parcelable.Creator
        public final SecurityCallInfo createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new SecurityCallInfo(parcel.readString(), parcel.readString());
        }
    };
    public final String roomId;
    public final String schema;

    public final SecurityCallInfo copy(String str, String str2) {
        return new SecurityCallInfo(str, str2);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SecurityCallInfo)) {
            return false;
        }
        SecurityCallInfo securityCallInfo = (SecurityCallInfo) obj;
        return Intrinsics.areEqual(this.roomId, securityCallInfo.roomId) && Intrinsics.areEqual(this.schema, securityCallInfo.schema);
    }

    public int hashCode() {
        String str = this.roomId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.schema;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SecurityCallInfo(roomId=");
        sb.append(this.roomId);
        sb.append(", schema=");
        sb.append(this.schema);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.roomId);
        dest.writeString(this.schema);
    }

    public final String getRoomId() {
        return this.roomId;
    }

    public final String getSchema() {
        return this.schema;
    }

    public SecurityCallInfo(String str, String str2) {
        this.roomId = str;
        this.schema = str2;
    }
}
