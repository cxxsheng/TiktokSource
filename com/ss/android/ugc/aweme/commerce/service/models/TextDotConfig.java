package com.ss.android.ugc.aweme.commerce.service.models;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes51.dex */
public final class TextDotConfig implements Serializable, Parcelable {
    public static final Parcelable.Creator<TextDotConfig> CREATOR = new C445510HSg(TextDotConfig.class);

    @SerializedName("background")
    public String background;

    @SerializedName("end_time")
    public Long endTime;
    public boolean isExpired;

    @SerializedName("start_time")
    public Long startTime;

    @SerializedName("stay_duration")
    public Long stayDuration;

    @SerializedName("text")
    public String text;

    @SerializedName("text_color")
    public String textColor;

    @SerializedName("text_size")
    public Integer textSize;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeByte(this.isExpired ? (byte) 1 : (byte) 0);
        parcel.writeString(this.text);
        parcel.writeString(this.background);
        if (this.textSize == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.textSize.intValue());
        }
        parcel.writeString(this.textColor);
        if (this.startTime == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeLong(this.startTime.longValue());
        }
        if (this.endTime == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeLong(this.endTime.longValue());
        }
        if (this.stayDuration == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeLong(this.stayDuration.longValue());
        }
    }

    public TextDotConfig() {
    }

    public final String getBackground() {
        return this.background;
    }

    public final Long getEndTime() {
        return this.endTime;
    }

    public final Long getStartTime() {
        return this.startTime;
    }

    public final Long getStayDuration() {
        return this.stayDuration;
    }

    public final String getText() {
        return this.text;
    }

    public final String getTextColor() {
        return this.textColor;
    }

    public final Integer getTextSize() {
        return this.textSize;
    }

    public final boolean isExpired() {
        return this.isExpired;
    }

    public final void setBackground(String str) {
        this.background = str;
    }

    public final void setEndTime(Long l) {
        this.endTime = l;
    }

    public final void setExpired(boolean z) {
        this.isExpired = z;
    }

    public final void setStartTime(Long l) {
        this.startTime = l;
    }

    public final void setStayDuration(Long l) {
        this.stayDuration = l;
    }

    public final void setText(String str) {
        this.text = str;
    }

    public final void setTextColor(String str) {
        this.textColor = str;
    }

    public final void setTextSize(Integer num) {
        this.textSize = num;
    }

    public TextDotConfig(Parcel parcel) {
        boolean z;
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.isExpired = z;
        this.text = parcel.readString();
        this.background = parcel.readString();
        if (parcel.readByte() == 0) {
            this.textSize = null;
        } else {
            this.textSize = Integer.valueOf(parcel.readInt());
        }
        this.textColor = parcel.readString();
        if (parcel.readByte() == 0) {
            this.startTime = null;
        } else {
            this.startTime = Long.valueOf(parcel.readLong());
        }
        if (parcel.readByte() == 0) {
            this.endTime = null;
        } else {
            this.endTime = Long.valueOf(parcel.readLong());
        }
        if (parcel.readByte() == 0) {
            this.stayDuration = null;
        } else {
            this.stayDuration = Long.valueOf(parcel.readLong());
        }
    }
}
