package com.ss.android.ugc.aweme.socialnotice.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.socialnotice.bean.NoticeBusinessTabStruct;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class NoticeBusinessTabStruct implements Parcelable {
    public static final Parcelable.Creator<NoticeBusinessTabStruct> CREATOR = new Parcelable.Creator<NoticeBusinessTabStruct>() { // from class: X.15AR
        @Override // android.os.Parcelable.Creator
        public final NoticeBusinessTabStruct[] newArray(int i) {
            return new NoticeBusinessTabStruct[i];
        }

        @Override // android.os.Parcelable.Creator
        public final NoticeBusinessTabStruct createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new NoticeBusinessTabStruct(parcel.readInt(), parcel.readString());
        }
    };

    @SerializedName("id")
    public int a;

    @SerializedName("name")
    public String b;

    @SerializedName("trace_param")
    public final String c;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.a);
        dest.writeString(this.b);
    }

    public final int LIZ() {
        return this.a;
    }

    public final String LIZIZ() {
        return this.b;
    }

    public final String LIZJ() {
        return this.c;
    }

    public NoticeBusinessTabStruct() {
        this(0, null);
    }

    public NoticeBusinessTabStruct(int i, String str) {
        this.a = i;
        this.b = str;
    }
}
