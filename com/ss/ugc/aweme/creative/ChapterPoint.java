package com.ss.ugc.aweme.creative;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.creative.ChapterPoint;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public class ChapterPoint implements Parcelable, Serializable {
    public static final Parcelable.Creator<ChapterPoint> CREATOR = new Parcelable.Creator<ChapterPoint>() { // from class: X.0zNT
        @Override // android.os.Parcelable.Creator
        public final ChapterPoint[] newArray(int i) {
            return new ChapterPoint[i];
        }

        @Override // android.os.Parcelable.Creator
        public final ChapterPoint createFromParcel(Parcel parcel) {
            Integer numValueOf;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
            if (parcel.readInt() == 0) {
                numValueOf = null;
            } else {
                numValueOf = Integer.valueOf(parcel.readInt());
            }
            return new ChapterPoint(string, string2, numValueOf);
        }
    };

    @SerializedName("desc")
    public String desc;

    @SerializedName("detail")
    public String detail;

    @SerializedName("type")
    public Integer type;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        int iIntValue;
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.desc);
        dest.writeString(this.detail);
        Integer num = this.type;
        if (num == null) {
            iIntValue = 0;
        } else {
            dest.writeInt(1);
            iIntValue = num.intValue();
        }
        dest.writeInt(iIntValue);
    }

    public final String getDesc() {
        return this.desc;
    }

    public final String getDetail() {
        return this.detail;
    }

    public final Integer getType() {
        return this.type;
    }

    public ChapterPoint() {
        this(null, null, null);
    }

    public final void setDesc(String str) {
        this.desc = str;
    }

    public final void setDetail(String str) {
        this.detail = str;
    }

    public final void setType(Integer num) {
        this.type = num;
    }

    public ChapterPoint(String str, String str2, Integer num) {
        this.desc = str;
        this.detail = str2;
        this.type = num;
    }
}
