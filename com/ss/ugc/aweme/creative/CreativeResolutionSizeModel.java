package com.ss.ugc.aweme.creative;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.creative.CreativeResolutionSizeModel;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public class CreativeResolutionSizeModel implements Parcelable, Serializable {
    public static final Parcelable.Creator<CreativeResolutionSizeModel> CREATOR = new Parcelable.Creator<CreativeResolutionSizeModel>() { // from class: X.0Fr5
        @Override // android.os.Parcelable.Creator
        public final CreativeResolutionSizeModel[] newArray(int i) {
            return new CreativeResolutionSizeModel[i];
        }

        @Override // android.os.Parcelable.Creator
        public final CreativeResolutionSizeModel createFromParcel(Parcel parcel) {
            Integer numValueOf;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            Integer numValueOf2 = null;
            if (parcel.readInt() == 0) {
                numValueOf = null;
            } else {
                numValueOf = Integer.valueOf(parcel.readInt());
            }
            if (parcel.readInt() != 0) {
                numValueOf2 = Integer.valueOf(parcel.readInt());
            }
            return new CreativeResolutionSizeModel(numValueOf, numValueOf2);
        }
    };

    @SerializedName("height")
    public Integer height;

    @SerializedName("width")
    public Integer width;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        Integer num = this.width;
        if (num == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num.intValue());
        }
        Integer num2 = this.height;
        if (num2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num2.intValue());
        }
    }

    public final Integer getHeight() {
        return this.height;
    }

    public final Integer getWidth() {
        return this.width;
    }

    public CreativeResolutionSizeModel() {
        this(null, null);
    }

    public final void setHeight(Integer num) {
        this.height = num;
    }

    public final void setWidth(Integer num) {
        this.width = num;
    }

    public CreativeResolutionSizeModel(Integer num, Integer num2) {
        this.width = num;
        this.height = num2;
    }
}
