package com.ss.android.ugc.aweme.socialnotice.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.socialnotice.bean.NoticeFoldStruct;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class NoticeFoldStruct implements Parcelable {
    public static final Parcelable.Creator<NoticeFoldStruct> CREATOR = new Parcelable.Creator<NoticeFoldStruct>() { // from class: X.0FrB
        @Override // android.os.Parcelable.Creator
        public final NoticeFoldStruct[] newArray(int i) {
            return new NoticeFoldStruct[i];
        }

        @Override // android.os.Parcelable.Creator
        public final NoticeFoldStruct createFromParcel(Parcel parcel) {
            boolean z;
            Integer numValueOf;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            int i = parcel.readInt();
            int i2 = parcel.readInt();
            long j = parcel.readLong();
            UrlModel urlModel = (UrlModel) parcel.readSerializable();
            if (parcel.readInt() != 0) {
                z = true;
            } else {
                z = false;
            }
            Integer numValueOf2 = null;
            if (parcel.readInt() == 0) {
                numValueOf = null;
            } else {
                numValueOf = Integer.valueOf(parcel.readInt());
            }
            if (parcel.readInt() != 0) {
                numValueOf2 = Integer.valueOf(parcel.readInt());
            }
            return new NoticeFoldStruct(string, i, i2, j, urlModel, z, numValueOf, numValueOf2);
        }
    };

    @SerializedName("name")
    public String a;

    @SerializedName("group")
    public int b;

    @SerializedName("fold_status")
    public int c;

    @SerializedName("last_msg_time")
    public long d;

    @SerializedName("image_url")
    public UrlModel e;

    @SerializedName("has_unread")
    public boolean f;

    @SerializedName("unread_count")
    public Integer g;

    @SerializedName("demote_state")
    public Integer h;

    public final void LJIIIIZZ() {
        this.f = false;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.a);
        dest.writeInt(this.b);
        dest.writeInt(this.c);
        dest.writeLong(this.d);
        dest.writeSerializable(this.e);
        dest.writeInt(this.f ? 1 : 0);
        Integer num = this.g;
        if (num == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num.intValue());
        }
        Integer num2 = this.h;
        if (num2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num2.intValue());
        }
    }

    public final Integer LIZ() {
        return this.h;
    }

    public final int LIZIZ() {
        return this.c;
    }

    public final int LIZJ() {
        return this.b;
    }

    public final boolean LIZLLL() {
        return this.f;
    }

    public final UrlModel LJ() {
        return this.e;
    }

    public final long LJFF() {
        return this.d;
    }

    public final Integer LJI() {
        return this.g;
    }

    public final String getName() {
        return this.a;
    }

    public NoticeFoldStruct() {
        this(null, 0, 0, 0L, null, false, 0, 0);
    }

    public final void LJII(int i) {
        this.c = i;
    }

    public final void LJIIIZ(Integer num) {
        this.g = num;
    }

    public NoticeFoldStruct(String str, int i, int i2, long j, UrlModel urlModel, boolean z, Integer num, Integer num2) {
        this.a = str;
        this.b = i;
        this.c = i2;
        this.d = j;
        this.e = urlModel;
        this.f = z;
        this.g = num;
        this.h = num2;
    }
}
