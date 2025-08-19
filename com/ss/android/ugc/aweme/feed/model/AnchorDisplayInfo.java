package com.ss.android.ugc.aweme.feed.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.squareup.wire.ProtoAdapter;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes18.dex */
public class AnchorDisplayInfo implements Serializable, Parcelable {

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public String extra;

    @SerializedName("is_slide_back_display")
    public boolean isSlideBackDisplay;

    @SerializedName("after_play_ms")
    public Long playMillis;

    @SerializedName("after_play_times")
    public Long playTimes;

    @SerializedName("time_slices")
    public List<Integer> timeSlices;
    public static final Parcelable.Creator<AnchorDisplayInfo> CREATOR = new C445510HSg(AnchorDisplayInfo.class);
    public static final ProtoAdapter<AnchorDisplayInfo> ADAPTER = new ProtobufAwemeAnchorCustomizedDisplayV2Adapter();

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        if (this.playTimes == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeLong(this.playTimes.longValue());
        }
        if (this.playMillis == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeLong(this.playMillis.longValue());
        }
        parcel.writeList(this.timeSlices);
        parcel.writeByte(this.isSlideBackDisplay ? (byte) 1 : (byte) 0);
        parcel.writeString(this.extra);
    }

    public Long getPlayMillis() {
        return this.playMillis;
    }

    public Long getPlayTimes() {
        return this.playTimes;
    }

    public List<Integer> getTimeSlices() {
        return this.timeSlices;
    }

    public boolean isSlideBackDisplay() {
        return this.isSlideBackDisplay;
    }

    public AnchorDisplayInfo() {
        this.playTimes = 0L;
        this.playMillis = 0L;
        this.isSlideBackDisplay = false;
    }

    public void setPlayMillis(Long l) {
        this.playMillis = l;
    }

    public void setPlayTimes(Long l) {
        this.playTimes = l;
    }

    public void setSlideBackDisplay(boolean z) {
        this.isSlideBackDisplay = z;
    }

    public void setTimeSlices(List<Integer> list) {
        this.timeSlices = list;
    }

    public AnchorDisplayInfo(Parcel parcel) {
        this.playTimes = 0L;
        this.playMillis = 0L;
        this.isSlideBackDisplay = false;
        if (parcel.readByte() == 0) {
            this.playTimes = null;
        } else {
            this.playTimes = Long.valueOf(parcel.readLong());
        }
        if (parcel.readByte() == 0) {
            this.playMillis = null;
        } else {
            this.playMillis = Long.valueOf(parcel.readLong());
        }
        this.timeSlices = parcel.readArrayList(AnchorDisplayInfo.class.getClassLoader());
        this.isSlideBackDisplay = parcel.readByte() != 0;
        this.extra = parcel.readString();
    }
}
