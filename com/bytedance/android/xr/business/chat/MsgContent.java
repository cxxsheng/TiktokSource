package com.bytedance.android.xr.business.chat;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.android.xr.business.chat.MsgContent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class MsgContent implements Parcelable {
    public static final Parcelable.Creator<MsgContent> CREATOR = new Parcelable.Creator<MsgContent>() { // from class: X.0xZM
        @Override // android.os.Parcelable.Creator
        public final MsgContent[] newArray(int i) {
            return new MsgContent[i];
        }

        @Override // android.os.Parcelable.Creator
        public final MsgContent createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new MsgContent(parcel.readLong(), parcel.readString(), parcel.readString(), parcel.readInt());
        }
    };
    public final long a;
    public final String b;
    public final String c;
    public final int d;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeLong(this.a);
        dest.writeString(this.b);
        dest.writeString(this.c);
        dest.writeInt(this.d);
    }

    public MsgContent(long j, String str, String content, int i) {
        Intrinsics.checkNotNullParameter(content, "content");
        this.a = j;
        this.b = str;
        this.c = content;
        this.d = i;
    }
}
