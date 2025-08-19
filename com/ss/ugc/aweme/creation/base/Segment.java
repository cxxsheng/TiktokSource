package com.ss.ugc.aweme.creation.base;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.creation.base.Segment;
import com.tt.miniapphost.AppbrandHostConstants;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public class Segment implements Parcelable, Serializable {
    public static final Parcelable.Creator<Segment> CREATOR = new Parcelable.Creator<Segment>() { // from class: X.0L7i
        @Override // android.os.Parcelable.Creator
        public final Segment[] newArray(int i) {
            return new Segment[i];
        }

        @Override // android.os.Parcelable.Creator
        public final Segment createFromParcel(Parcel parcel) {
            Integer numValueOf;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            Integer numValueOf2 = null;
            if (parcel.readInt() == 0) {
                numValueOf = null;
            } else {
                numValueOf = Integer.valueOf(parcel.readInt());
            }
            if (parcel.readInt() != 0) {
                numValueOf2 = Integer.valueOf(parcel.readInt());
            }
            return new Segment(string, numValueOf, numValueOf2);
        }
    };

    @SerializedName(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH)
    public String path;

    @SerializedName("time_from")
    public Integer timeFrom;

    @SerializedName("time_to")
    public Integer timeTo;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.path);
        Integer num = this.timeFrom;
        if (num == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num.intValue());
        }
        Integer num2 = this.timeTo;
        if (num2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num2.intValue());
        }
    }

    public final String getPath() {
        return this.path;
    }

    public final Integer getTimeFrom() {
        return this.timeFrom;
    }

    public final Integer getTimeTo() {
        return this.timeTo;
    }

    public Segment() {
        this("", null, null);
    }

    public final void setTimeFrom(Integer num) {
        this.timeFrom = num;
    }

    public final void setTimeTo(Integer num) {
        this.timeTo = num;
    }

    public final void setPath(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.path = str;
    }

    public Segment(String path, Integer num, Integer num2) {
        Intrinsics.checkNotNullParameter(path, "path");
        this.path = path;
        this.timeFrom = num;
        this.timeTo = num2;
    }
}
