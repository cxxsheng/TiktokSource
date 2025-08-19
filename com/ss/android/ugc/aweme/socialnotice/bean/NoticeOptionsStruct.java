package com.ss.android.ugc.aweme.socialnotice.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.socialnotice.bean.NoticeOptionsStruct;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class NoticeOptionsStruct implements Parcelable {
    public static final Parcelable.Creator<NoticeOptionsStruct> CREATOR = new Parcelable.Creator<NoticeOptionsStruct>() { // from class: X.0zyO
        @Override // android.os.Parcelable.Creator
        public final NoticeOptionsStruct[] newArray(int i) {
            return new NoticeOptionsStruct[i];
        }

        @Override // android.os.Parcelable.Creator
        public final NoticeOptionsStruct createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new NoticeOptionsStruct(parcel.readString(), parcel.readString(), parcel.readInt());
        }
    };

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String a;

    @SerializedName("sub_title")
    public String b;

    @SerializedName("value")
    public int c;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.a);
        dest.writeString(this.b);
        dest.writeInt(this.c);
    }

    public final String LIZ() {
        return this.b;
    }

    public final String LIZIZ() {
        return this.a;
    }

    public final int LIZJ() {
        return this.c;
    }

    public NoticeOptionsStruct() {
        this(null, null, 0);
    }

    public NoticeOptionsStruct(String str, String str2, int i) {
        this.a = str;
        this.b = str2;
        this.c = i;
    }
}
