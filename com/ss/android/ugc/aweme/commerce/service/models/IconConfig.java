package com.ss.android.ugc.aweme.commerce.service.models;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes7.dex */
public final class IconConfig implements Serializable, Parcelable {
    public static final Parcelable.Creator<IconConfig> CREATOR = new C445510HSg(IconConfig.class);

    @SerializedName("end_time")
    public Long endTime;

    @SerializedName("ios_image_height")
    public int height;

    @SerializedName("icon_type")
    public String iconType;

    @SerializedName("indicator_color_dark")
    public String indicatorColorDark;

    @SerializedName("indicator_color_light")
    public String indicatorColorLight;
    public boolean isExpired;

    @SerializedName("inner_left_margin")
    public Integer leftPadding;

    @SerializedName("lottie_id")
    public String lottieId;

    @SerializedName("inner_right_margin")
    public Integer rightPadding;

    @SerializedName("select_icon_url_dark")
    public String selectIconUrlDark;

    @SerializedName("select_icon_url_light")
    public String selectIconUrlLight;

    @SerializedName("start_time")
    public Long startTime;

    @SerializedName("unselect_icon_url_dark")
    public String unselectIconUrlDark;

    @SerializedName("unselect_icon_url_light")
    public String unselectIconUrlLight;

    @SerializedName("ios_image_width")
    public Integer width;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeByte(this.isExpired ? (byte) 1 : (byte) 0);
        parcel.writeString(this.iconType);
        parcel.writeString(this.selectIconUrlDark);
        parcel.writeString(this.selectIconUrlLight);
        parcel.writeString(this.unselectIconUrlDark);
        parcel.writeString(this.unselectIconUrlLight);
        parcel.writeString(this.indicatorColorDark);
        parcel.writeString(this.indicatorColorLight);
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
        parcel.writeInt(this.height);
        if (this.width == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.width.intValue());
        }
        if (this.leftPadding == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.leftPadding.intValue());
        }
        if (this.rightPadding == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.rightPadding.intValue());
        }
        parcel.writeString(this.lottieId);
    }

    public final Long getEndTime() {
        return this.endTime;
    }

    public final int getHeight() {
        return this.height;
    }

    public final String getIconType() {
        return this.iconType;
    }

    public final String getIndicatorColorDark() {
        return this.indicatorColorDark;
    }

    public final String getIndicatorColorLight() {
        return this.indicatorColorLight;
    }

    public final Integer getLeftPadding() {
        return this.leftPadding;
    }

    public final String getLottieId() {
        return this.lottieId;
    }

    public final Integer getRightPadding() {
        return this.rightPadding;
    }

    public final String getSelectIconUrlDark() {
        return this.selectIconUrlDark;
    }

    public final String getSelectIconUrlLight() {
        return this.selectIconUrlLight;
    }

    public final Long getStartTime() {
        return this.startTime;
    }

    public final String getUnselectIconUrlDark() {
        return this.unselectIconUrlDark;
    }

    public final String getUnselectIconUrlLight() {
        return this.unselectIconUrlLight;
    }

    public final Integer getWidth() {
        return this.width;
    }

    public final boolean isExpired() {
        return this.isExpired;
    }

    public IconConfig() {
        this.height = 44;
        this.width = 52;
    }

    public final void setEndTime(Long l) {
        this.endTime = l;
    }

    public final void setExpired(boolean z) {
        this.isExpired = z;
    }

    public final void setHeight(int i) {
        this.height = i;
    }

    public final void setIconType(String str) {
        this.iconType = str;
    }

    public final void setIndicatorColorDark(String str) {
        this.indicatorColorDark = str;
    }

    public final void setIndicatorColorLight(String str) {
        this.indicatorColorLight = str;
    }

    public final void setLeftPadding(Integer num) {
        this.leftPadding = num;
    }

    public final void setLottieId(String str) {
        this.lottieId = str;
    }

    public final void setRightPadding(Integer num) {
        this.rightPadding = num;
    }

    public final void setSelectIconUrlDark(String str) {
        this.selectIconUrlDark = str;
    }

    public final void setSelectIconUrlLight(String str) {
        this.selectIconUrlLight = str;
    }

    public final void setStartTime(Long l) {
        this.startTime = l;
    }

    public final void setUnselectIconUrlDark(String str) {
        this.unselectIconUrlDark = str;
    }

    public final void setUnselectIconUrlLight(String str) {
        this.unselectIconUrlLight = str;
    }

    public final void setWidth(Integer num) {
        this.width = num;
    }

    public IconConfig(Parcel parcel) {
        boolean z;
        this.height = 44;
        this.width = 52;
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.isExpired = z;
        this.iconType = parcel.readString();
        this.selectIconUrlDark = parcel.readString();
        this.selectIconUrlLight = parcel.readString();
        this.unselectIconUrlDark = parcel.readString();
        this.unselectIconUrlLight = parcel.readString();
        this.indicatorColorDark = parcel.readString();
        this.indicatorColorLight = parcel.readString();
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
        this.height = parcel.readInt();
        if (parcel.readByte() == 0) {
            this.width = null;
        } else {
            this.width = Integer.valueOf(parcel.readInt());
        }
        if (parcel.readByte() == 0) {
            this.leftPadding = null;
        } else {
            this.leftPadding = Integer.valueOf(parcel.readInt());
        }
        if (parcel.readByte() == 0) {
            this.rightPadding = null;
        } else {
            this.rightPadding = Integer.valueOf(parcel.readInt());
        }
        this.lottieId = parcel.readString();
    }
}
