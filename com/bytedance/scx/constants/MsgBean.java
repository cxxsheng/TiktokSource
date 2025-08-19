package com.bytedance.scx.constants;

import X.C1920460zxx;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scx.constants.MsgBean;
import com.bytedance.scx.constants.SCXError;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class MsgBean implements Parcelable {
    public static final C1920460zxx CREATOR = new Parcelable.Creator<MsgBean>() { // from class: X.0zxx
        @Override // android.os.Parcelable.Creator
        public final MsgBean[] newArray(int i) {
            return new MsgBean[i];
        }

        @Override // android.os.Parcelable.Creator
        public final MsgBean createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            String str = "";
            if (string == null) {
                string = "";
            }
            int i = parcel.readInt();
            String string2 = parcel.readString();
            if (string2 != null) {
                str = string2;
            }
            return new MsgBean(string, i, str, (SCXError) parcel.readParcelable(SCXError.class.getClassLoader()));
        }
    };
    public final String a;
    public final int b;
    public final String c;
    public final SCXError d;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MsgBean)) {
            return false;
        }
        MsgBean msgBean = (MsgBean) obj;
        return Intrinsics.areEqual(this.a, msgBean.a) && this.b == msgBean.b && Intrinsics.areEqual(this.c, msgBean.c) && Intrinsics.areEqual(this.d, msgBean.d);
    }

    public final int hashCode() {
        int iHashCode = ((((this.a.hashCode() * 31) + this.b) * 31) + this.c.hashCode()) * 31;
        SCXError sCXError = this.d;
        return iHashCode + (sCXError == null ? 0 : sCXError.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MsgBean(unionId=");
        sb.append(this.a);
        sb.append(", msgType=");
        sb.append(this.b);
        sb.append(", status=");
        sb.append(this.c);
        sb.append(", error=");
        sb.append(this.d);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeString(this.a);
        parcel.writeInt(this.b);
        parcel.writeString(this.c);
        parcel.writeParcelable(this.d, i);
    }

    public MsgBean(String unionId, int i, String status, SCXError sCXError) {
        Intrinsics.checkNotNullParameter(unionId, "unionId");
        Intrinsics.checkNotNullParameter(status, "status");
        this.a = unionId;
        this.b = i;
        this.c = status;
        this.d = sCXError;
    }
}
