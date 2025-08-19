package com.ss.android.ugc.aweme.socialnotice.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.socialnotice.bean.NoticeDisturbStruct;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class NoticeDisturbStruct implements Parcelable {
    public static final Parcelable.Creator<NoticeDisturbStruct> CREATOR = new Parcelable.Creator<NoticeDisturbStruct>() { // from class: X.0Fft
        @Override // android.os.Parcelable.Creator
        public final NoticeDisturbStruct[] newArray(int i) {
            return new NoticeDisturbStruct[i];
        }

        @Override // android.os.Parcelable.Creator
        public final NoticeDisturbStruct createFromParcel(Parcel parcel) {
            boolean z;
            Integer numValueOf;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            int i = parcel.readInt();
            if (parcel.readInt() != 0) {
                z = true;
            } else {
                z = false;
            }
            if (parcel.readInt() == 0) {
                numValueOf = null;
            } else {
                numValueOf = Integer.valueOf(parcel.readInt());
            }
            return new NoticeDisturbStruct(string, i, z, numValueOf);
        }
    };

    @SerializedName("name")
    public final String a;

    @SerializedName("type")
    public final int b;

    @SerializedName("disturb")
    public boolean c;
    public final Integer d;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NoticeDisturbStruct)) {
            return false;
        }
        NoticeDisturbStruct noticeDisturbStruct = (NoticeDisturbStruct) obj;
        return Intrinsics.areEqual(this.a, noticeDisturbStruct.a) && this.b == noticeDisturbStruct.b && this.c == noticeDisturbStruct.c && Intrinsics.areEqual(this.d, noticeDisturbStruct.d);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (((((str == null ? 0 : str.hashCode()) * 31) + this.b) * 31) + (this.c ? 1231 : 1237)) * 31;
        Integer num = this.d;
        return iHashCode + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NoticeDisturbStruct(name=");
        sb.append(this.a);
        sb.append(", type=");
        sb.append(this.b);
        sb.append(", disturb=");
        sb.append(this.c);
        sb.append(", group=");
        sb.append(this.d);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        int iIntValue;
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.a);
        dest.writeInt(this.b);
        dest.writeInt(this.c ? 1 : 0);
        Integer num = this.d;
        if (num == null) {
            iIntValue = 0;
        } else {
            dest.writeInt(1);
            iIntValue = num.intValue();
        }
        dest.writeInt(iIntValue);
    }

    public NoticeDisturbStruct() {
        this(null, 0, false, null);
    }

    public NoticeDisturbStruct(String str, int i, boolean z, Integer num) {
        this.a = str;
        this.b = i;
        this.c = z;
        this.d = num;
    }
}
