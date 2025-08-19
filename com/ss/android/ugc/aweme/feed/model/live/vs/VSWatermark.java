package com.ss.android.ugc.aweme.feed.model.live.vs;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes51.dex */
public final class VSWatermark implements Serializable, Parcelable {
    public static final Parcelable.Creator<VSWatermark> CREATOR = new C445510HSg(VSWatermark.class);

    @SerializedName("position")
    public Long position;

    @SerializedName("watermark_icon")
    public List<VSWatermarkIcon> vsWatermarkIcon;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        if (this.position == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeLong(this.position.longValue());
        }
        parcel.writeTypedList(this.vsWatermarkIcon);
    }

    public VSWatermark() {
    }

    public final Long getPosition() {
        return this.position;
    }

    public final List<VSWatermarkIcon> getVsWatermarkIcon() {
        return this.vsWatermarkIcon;
    }

    public final void setPosition(Long l) {
        this.position = l;
    }

    public final void setVsWatermarkIcon(List<VSWatermarkIcon> list) {
        this.vsWatermarkIcon = list;
    }

    public VSWatermark(Parcel parcel) {
        Long lValueOf;
        if (parcel.readByte() == 0) {
            lValueOf = null;
        } else {
            lValueOf = Long.valueOf(parcel.readLong());
        }
        this.position = lValueOf;
        this.vsWatermarkIcon = parcel.createTypedArrayList(VSWatermarkIcon.CREATOR);
    }
}
