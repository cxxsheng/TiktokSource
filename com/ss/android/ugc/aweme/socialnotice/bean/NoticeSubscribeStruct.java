package com.ss.android.ugc.aweme.socialnotice.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.socialnotice.bean.NoticeSubscribeStruct;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class NoticeSubscribeStruct implements Parcelable {
    public static final Parcelable.Creator<NoticeSubscribeStruct> CREATOR = new Parcelable.Creator<NoticeSubscribeStruct>() { // from class: X.0zxt
        @Override // android.os.Parcelable.Creator
        public final NoticeSubscribeStruct[] newArray(int i) {
            return new NoticeSubscribeStruct[i];
        }

        @Override // android.os.Parcelable.Creator
        public final NoticeSubscribeStruct createFromParcel(Parcel parcel) {
            Integer numValueOf;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            int i = parcel.readInt();
            int i2 = parcel.readInt();
            if (parcel.readInt() == 0) {
                numValueOf = null;
            } else {
                numValueOf = Integer.valueOf(parcel.readInt());
            }
            return new NoticeSubscribeStruct(string, i, i2, numValueOf);
        }
    };

    @SerializedName("name")
    public final String a;

    @SerializedName("type")
    public final int b;

    @SerializedName("unsubscribe")
    public int c;
    public Integer d;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NoticeSubscribeStruct)) {
            return false;
        }
        NoticeSubscribeStruct noticeSubscribeStruct = (NoticeSubscribeStruct) obj;
        return Intrinsics.areEqual(this.a, noticeSubscribeStruct.a) && this.b == noticeSubscribeStruct.b && this.c == noticeSubscribeStruct.c && Intrinsics.areEqual(this.d, noticeSubscribeStruct.d);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (((((str == null ? 0 : str.hashCode()) * 31) + this.b) * 31) + this.c) * 31;
        Integer num = this.d;
        return iHashCode + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NoticeSubscribeStruct(name=");
        sb.append(this.a);
        sb.append(", type=");
        sb.append(this.b);
        sb.append(", unsubscribed=");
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
        dest.writeInt(this.c);
        Integer num = this.d;
        if (num == null) {
            iIntValue = 0;
        } else {
            dest.writeInt(1);
            iIntValue = num.intValue();
        }
        dest.writeInt(iIntValue);
    }

    public final int LIZ() {
        return this.b;
    }

    public final int LIZIZ() {
        return this.c;
    }

    public final String getName() {
        return this.a;
    }

    public NoticeSubscribeStruct() {
        this(null, 0, 0, null);
    }

    public final void LIZJ(int i) {
        this.c = i;
    }

    public NoticeSubscribeStruct(String str, int i, int i2, Integer num) {
        this.a = str;
        this.b = i;
        this.c = i2;
        this.d = num;
    }
}
