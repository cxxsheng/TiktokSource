package com.ss.android.ugc.aweme.feed.model.search;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;

/* loaded from: classes51.dex */
public final class VideoKeySegment implements Serializable, Parcelable {
    public static final Parcelable.Creator<VideoKeySegment> CREATOR = new C445510HSg(VideoKeySegment.class);

    @SerializedName("desc")
    public String desc;

    @SerializedName("display_style")
    public Integer displayStyle;

    @SerializedName("icon")
    public String icon;

    @SerializedName("start_time")
    public Long startTime;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        if (this.startTime == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeLong(this.startTime.longValue());
        }
        parcel.writeString(this.desc);
        if (this.displayStyle == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.displayStyle.intValue());
        }
        parcel.writeString(this.title);
        parcel.writeString(this.icon);
    }

    public VideoKeySegment() {
    }

    public final String getDesc() {
        return this.desc;
    }

    public final Integer getDisplayStyle() {
        return this.displayStyle;
    }

    public final String getIcon() {
        return this.icon;
    }

    public final Long getStartTime() {
        return this.startTime;
    }

    public final String getTitle() {
        return this.title;
    }

    public final void setDesc(String str) {
        this.desc = str;
    }

    public final void setDisplayStyle(Integer num) {
        this.displayStyle = num;
    }

    public final void setIcon(String str) {
        this.icon = str;
    }

    public final void setStartTime(Long l) {
        this.startTime = l;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    public VideoKeySegment(Parcel parcel) {
        if (parcel.readByte() == 0) {
            this.startTime = null;
        } else {
            this.startTime = Long.valueOf(parcel.readLong());
        }
        this.desc = parcel.readString();
        if (parcel.readByte() == 0) {
            this.displayStyle = null;
        } else {
            this.displayStyle = Integer.valueOf(parcel.readInt());
        }
        this.title = parcel.readString();
        this.icon = parcel.readString();
    }
}
