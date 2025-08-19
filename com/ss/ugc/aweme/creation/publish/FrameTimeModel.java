package com.ss.ugc.aweme.creation.publish;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.creation.publish.FrameTimeModel;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public class FrameTimeModel implements Parcelable, Serializable {
    public static final Parcelable.Creator<FrameTimeModel> CREATOR = new Parcelable.Creator<FrameTimeModel>() { // from class: X.0FgN
        @Override // android.os.Parcelable.Creator
        public final FrameTimeModel[] newArray(int i) {
            return new FrameTimeModel[i];
        }

        @Override // android.os.Parcelable.Creator
        public final FrameTimeModel createFromParcel(Parcel parcel) {
            Integer numValueOf;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            Long lValueOf = null;
            if (parcel.readInt() == 0) {
                numValueOf = null;
            } else {
                numValueOf = Integer.valueOf(parcel.readInt());
            }
            if (parcel.readInt() != 0) {
                lValueOf = Long.valueOf(parcel.readLong());
            }
            return new FrameTimeModel(numValueOf, lValueOf);
        }
    };

    @SerializedName("index")
    public Integer index;

    @SerializedName("time_in_video")
    public Long timeInVideo;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        Integer num = this.index;
        if (num == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num.intValue());
        }
        Long l = this.timeInVideo;
        if (l == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeLong(l.longValue());
        }
    }

    public final Integer getIndex() {
        return this.index;
    }

    public final Long getTimeInVideo() {
        return this.timeInVideo;
    }

    public FrameTimeModel() {
        this(null, null);
    }

    public final void setIndex(Integer num) {
        this.index = num;
    }

    public final void setTimeInVideo(Long l) {
        this.timeInVideo = l;
    }

    public FrameTimeModel(Integer num, Long l) {
        this.index = num;
        this.timeInVideo = l;
    }
}
