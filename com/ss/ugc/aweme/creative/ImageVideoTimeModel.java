package com.ss.ugc.aweme.creative;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.creative.ImageVideoTimeModel;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public class ImageVideoTimeModel implements Parcelable, Serializable {
    public static final Parcelable.Creator<ImageVideoTimeModel> CREATOR = new Parcelable.Creator<ImageVideoTimeModel>() { // from class: X.0FgO
        @Override // android.os.Parcelable.Creator
        public final ImageVideoTimeModel[] newArray(int i) {
            return new ImageVideoTimeModel[i];
        }

        @Override // android.os.Parcelable.Creator
        public final ImageVideoTimeModel createFromParcel(Parcel parcel) {
            Long lValueOf;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            if (parcel.readInt() == 0) {
                lValueOf = null;
            } else {
                lValueOf = Long.valueOf(parcel.readLong());
            }
            return new ImageVideoTimeModel(lValueOf);
        }
    };

    @SerializedName("time_in_video")
    public Long timeInVideo;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        Long l = this.timeInVideo;
        if (l == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeLong(l.longValue());
        }
    }

    public final Long getTimeInVideo() {
        return this.timeInVideo;
    }

    public ImageVideoTimeModel() {
        this(null);
    }

    public final void setTimeInVideo(Long l) {
        this.timeInVideo = l;
    }

    public ImageVideoTimeModel(Long l) {
        this.timeInVideo = l;
    }
}
