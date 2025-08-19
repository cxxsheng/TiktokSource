package com.bytedance.bdp.bdpbase.core;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class BdpError implements Parcelable {
    public final int code;
    public final String msg;
    public static final Companion Companion = new Companion();
    public static final Parcelable.Creator<BdpError> CREATOR = new Parcelable.Creator<BdpError>() { // from class: com.bytedance.bdp.bdpbase.core.BdpError$Companion$CREATOR$1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public BdpError[] newArray(int i) {
            return new BdpError[i];
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public BdpError createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new BdpError(parcel);
        }
    };

    public static final class Companion {
    }

    public final BdpError copy(int i, String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        return new BdpError(i, msg);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BdpError)) {
            return false;
        }
        BdpError bdpError = (BdpError) obj;
        return this.code == bdpError.code && Intrinsics.areEqual(this.msg, bdpError.msg);
    }

    public int hashCode() {
        return (this.code * 31) + this.msg.hashCode();
    }

    public final int getCode() {
        return this.code;
    }

    public final String getMsg() {
        return this.msg;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("code:");
        sb.append(this.code);
        sb.append(", msg:");
        sb.append(this.msg);
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public BdpError(Parcel parcel) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        int i = parcel.readInt();
        String string = parcel.readString();
        this(i, string == null ? "" : string);
    }

    public BdpError(int i, String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        this.code = i;
        this.msg = msg;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeInt(this.code);
        parcel.writeString(this.msg);
    }
}
