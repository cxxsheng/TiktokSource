package com.ss.android.ugc.aweme.feed.model.search;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes54.dex */
public final class SegmentJump implements Serializable, Parcelable {
    public static final Parcelable.Creator<SegmentJump> CREATOR = new C445510HSg(SegmentJump.class);

    @SerializedName("inner_show_icon")
    public boolean isInnerShowIcon;

    @SerializedName("inner_show_start_time")
    public boolean isInnerShowStartTime;

    @SerializedName("show_icon")
    public boolean isShowIcon;

    @SerializedName("show_start_time")
    public boolean isShowStartTime;

    @SerializedName("show_delay_time")
    public int showDelayTime;

    @SerializedName("start_time")
    public int startTime;

    @SerializedName("text")
    public String text;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.startTime);
        parcel.writeByte(this.isShowStartTime ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isShowIcon ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isInnerShowStartTime ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isInnerShowIcon ? (byte) 1 : (byte) 0);
        parcel.writeString(this.text);
        parcel.writeInt(this.showDelayTime);
    }

    public SegmentJump() {
    }

    public final int getShowDelayTime() {
        return this.showDelayTime;
    }

    public final int getStartTime() {
        return this.startTime;
    }

    public final String getText() {
        return this.text;
    }

    public final boolean isInnerShowIcon() {
        return this.isInnerShowIcon;
    }

    public final boolean isInnerShowStartTime() {
        return this.isInnerShowStartTime;
    }

    public final boolean isShowIcon() {
        return this.isShowIcon;
    }

    public final boolean isShowStartTime() {
        return this.isShowStartTime;
    }

    public final void setInnerShowIcon(boolean z) {
        this.isInnerShowIcon = z;
    }

    public final void setInnerShowStartTime(boolean z) {
        this.isInnerShowStartTime = z;
    }

    public final void setShowDelayTime(int i) {
        this.showDelayTime = i;
    }

    public final void setShowIcon(boolean z) {
        this.isShowIcon = z;
    }

    public final void setShowStartTime(boolean z) {
        this.isShowStartTime = z;
    }

    public final void setStartTime(int i) {
        this.startTime = i;
    }

    public final void setText(String str) {
        this.text = str;
    }

    public SegmentJump(Parcel parcel) {
        boolean z;
        boolean z2;
        boolean z3;
        this.startTime = parcel.readInt();
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.isShowStartTime = z;
        if (parcel.readByte() != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.isShowIcon = z2;
        if (parcel.readByte() != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.isInnerShowStartTime = z3;
        this.isInnerShowIcon = parcel.readByte() != 0;
        this.text = parcel.readString();
        this.showDelayTime = parcel.readInt();
    }
}
