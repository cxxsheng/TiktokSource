package com.ss.ugc.aweme.creative;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.creative.NonCompileShareInfo;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public class NonCompileShareInfo implements Parcelable, Serializable {
    public static final Parcelable.Creator<NonCompileShareInfo> CREATOR = new Parcelable.Creator<NonCompileShareInfo>() { // from class: X.0L8N
        @Override // android.os.Parcelable.Creator
        public final NonCompileShareInfo[] newArray(int i) {
            return new NonCompileShareInfo[i];
        }

        @Override // android.os.Parcelable.Creator
        public final NonCompileShareInfo createFromParcel(Parcel parcel) {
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
            return new NonCompileShareInfo(string, numValueOf, numValueOf2, parcel.readString());
        }
    };

    @SerializedName("cover_height")
    public Integer coverHeight;

    @SerializedName("cover_tos")
    public String coverTos;

    @SerializedName("cover_width")
    public Integer coverWidth;

    @SerializedName("valid_reused_vid")
    public String validReusedVid;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.coverTos);
        Integer num = this.coverWidth;
        if (num == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num.intValue());
        }
        Integer num2 = this.coverHeight;
        if (num2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num2.intValue());
        }
        dest.writeString(this.validReusedVid);
    }

    public final Integer getCoverHeight() {
        return this.coverHeight;
    }

    public final String getCoverTos() {
        return this.coverTos;
    }

    public final Integer getCoverWidth() {
        return this.coverWidth;
    }

    public final String getValidReusedVid() {
        return this.validReusedVid;
    }

    public NonCompileShareInfo() {
        this(null, null, null, null);
    }

    public final void setCoverHeight(Integer num) {
        this.coverHeight = num;
    }

    public final void setCoverTos(String str) {
        this.coverTos = str;
    }

    public final void setCoverWidth(Integer num) {
        this.coverWidth = num;
    }

    public final void setValidReusedVid(String str) {
        this.validReusedVid = str;
    }

    public NonCompileShareInfo(String str, Integer num, Integer num2, String str2) {
        this.coverTos = str;
        this.coverWidth = num;
        this.coverHeight = num2;
        this.validReusedVid = str2;
    }
}
