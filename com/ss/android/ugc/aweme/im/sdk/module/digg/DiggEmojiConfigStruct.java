package com.ss.android.ugc.aweme.im.sdk.module.digg;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class DiggEmojiConfigStruct implements Parcelable {
    public static final Parcelable.Creator<DiggEmojiConfigStruct> CREATOR = new C445510HSg(DiggEmojiConfigStruct.class);

    @SerializedName("single_msg_emoji")
    public SingleEmojiStruct a;

    @SerializedName("multi_msg_emoji")
    public MultEmojiStruct[] b;
    public volatile MultEmojiStruct c;

    @SerializedName("msg_emoji_guide_times_limit_per_day")
    public Integer d;

    @SerializedName("per_msg_emoji_inner_push_limit")
    public Long e;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.a, i);
        parcel.writeTypedArray(this.b, i);
        parcel.writeParcelable(this.c, i);
        if (this.d == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.d.intValue());
        }
        if (this.e == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeLong(this.e.longValue());
        }
    }

    public final int LIZ() {
        Integer num = this.d;
        if (num != null) {
            return num.intValue();
        }
        return 3;
    }

    public final long LIZIZ() {
        Long l = this.e;
        if (l != null) {
            return l.longValue();
        }
        return 9999999L;
    }

    public final SingleEmojiStruct LIZJ() {
        SingleEmojiStruct singleEmojiStruct = this.a;
        if (singleEmojiStruct == null) {
            return new SingleEmojiStruct();
        }
        return singleEmojiStruct;
    }

    public DiggEmojiConfigStruct() {
        this.a = new SingleEmojiStruct();
        this.d = 3;
        this.e = 9999999L;
    }

    public final MultEmojiStruct LIZLLL() {
        String key;
        String strLIZIZ;
        if (this.c == null) {
            MultEmojiStruct multEmojiStruct = new MultEmojiStruct();
            SingleEmojiStruct singleEmojiStruct = this.a;
            String strLIZ = null;
            if (singleEmojiStruct != null) {
                key = singleEmojiStruct.getKey();
            } else {
                key = null;
            }
            multEmojiStruct.LIZLLL(key);
            SingleEmojiStruct singleEmojiStruct2 = this.a;
            if (singleEmojiStruct2 != null) {
                strLIZIZ = singleEmojiStruct2.LIZIZ();
            } else {
                strLIZIZ = null;
            }
            multEmojiStruct.LJFF(strLIZIZ);
            SingleEmojiStruct singleEmojiStruct3 = this.a;
            if (singleEmojiStruct3 != null) {
                strLIZ = singleEmojiStruct3.LIZ();
            }
            multEmojiStruct.LIZJ(strLIZ);
            this.c = multEmojiStruct;
            return multEmojiStruct;
        }
        MultEmojiStruct multEmojiStruct2 = this.c;
        Intrinsics.checkNotNull(multEmojiStruct2);
        return multEmojiStruct2;
    }

    public DiggEmojiConfigStruct(Parcel parcel) {
        this.a = new SingleEmojiStruct();
        this.d = 3;
        this.e = 9999999L;
        this.a = (SingleEmojiStruct) parcel.readParcelable(SingleEmojiStruct.class.getClassLoader());
        this.b = (MultEmojiStruct[]) parcel.createTypedArray(MultEmojiStruct.CREATOR);
        this.c = (MultEmojiStruct) parcel.readParcelable(MultEmojiStruct.class.getClassLoader());
        if (parcel.readByte() == 0) {
            this.d = null;
        } else {
            this.d = Integer.valueOf(parcel.readInt());
        }
        if (parcel.readByte() == 0) {
            this.e = null;
        } else {
            this.e = Long.valueOf(parcel.readLong());
        }
    }
}
