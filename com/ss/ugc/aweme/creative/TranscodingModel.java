package com.ss.ugc.aweme.creative;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.creative.TranscodingModel;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public class TranscodingModel implements Parcelable, Serializable {
    public static final Parcelable.Creator<TranscodingModel> CREATOR = new Parcelable.Creator<TranscodingModel>() { // from class: X.0T6D
        @Override // android.os.Parcelable.Creator
        public final TranscodingModel[] newArray(int i) {
            return new TranscodingModel[i];
        }

        @Override // android.os.Parcelable.Creator
        public final TranscodingModel createFromParcel(Parcel parcel) {
            Double dValueOf;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            if (parcel.readInt() == 0) {
                dValueOf = null;
            } else {
                dValueOf = Double.valueOf(parcel.readDouble());
            }
            return new TranscodingModel(dValueOf, parcel.readInt(), parcel.readInt());
        }
    };

    @SerializedName("bitrate")
    public Double bitrate;

    @SerializedName("output_height")
    public int outputHeight;

    @SerializedName("output_width")
    public int outputWidth;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        Double d = this.bitrate;
        if (d == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeDouble(d.doubleValue());
        }
        dest.writeInt(this.outputWidth);
        dest.writeInt(this.outputHeight);
    }

    public final Double getBitrate() {
        return this.bitrate;
    }

    public final int getOutputHeight() {
        return this.outputHeight;
    }

    public final int getOutputWidth() {
        return this.outputWidth;
    }

    public TranscodingModel() {
        this(null, 0, 0);
    }

    public final void setBitrate(Double d) {
        this.bitrate = d;
    }

    public final void setOutputHeight(int i) {
        this.outputHeight = i;
    }

    public final void setOutputWidth(int i) {
        this.outputWidth = i;
    }

    public TranscodingModel(Double d, int i, int i2) {
        this.bitrate = d;
        this.outputWidth = i;
        this.outputHeight = i2;
    }
}
