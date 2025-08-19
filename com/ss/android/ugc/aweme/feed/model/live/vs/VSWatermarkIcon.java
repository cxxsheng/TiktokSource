package com.ss.android.ugc.aweme.feed.model.live.vs;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.model.live.LiveImageModel;
import java.io.Serializable;

/* loaded from: classes51.dex */
public final class VSWatermarkIcon implements Serializable, Parcelable {
    public static final Parcelable.Creator<VSWatermarkIcon> CREATOR = new C445510HSg(VSWatermarkIcon.class);

    @SerializedName("icon")
    public LiveImageModel icon;

    @SerializedName("icon_type")
    public Long iconType;

    @SerializedName("icon_width")
    public Long iconWidth;

    @SerializedName("landscape_dis")
    public Long landscapeMargin;

    @SerializedName("vertical_dis")
    public Long portraitMargin;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.icon, i);
        if (this.iconWidth == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeLong(this.iconWidth.longValue());
        }
        if (this.iconType == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeLong(this.iconType.longValue());
        }
        if (this.landscapeMargin == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeLong(this.landscapeMargin.longValue());
        }
        if (this.portraitMargin == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeLong(this.portraitMargin.longValue());
        }
    }

    public VSWatermarkIcon() {
    }

    public final LiveImageModel getIcon() {
        return this.icon;
    }

    public final Long getIconType() {
        return this.iconType;
    }

    /* renamed from: getIconWidth, reason: collision with other method in class */
    public final Long m844getIconWidth() {
        return this.iconWidth;
    }

    /* renamed from: getLandscapeMargin, reason: collision with other method in class */
    public final Long m845getLandscapeMargin() {
        return this.landscapeMargin;
    }

    /* renamed from: getPortraitMargin, reason: collision with other method in class */
    public final Long m846getPortraitMargin() {
        return this.portraitMargin;
    }

    public final Integer getIconWidth() {
        Long l = this.iconWidth;
        if (l != null) {
            return Integer.valueOf((int) l.longValue());
        }
        return null;
    }

    public final Integer getLandscapeMargin() {
        Long l = this.landscapeMargin;
        if (l != null) {
            return Integer.valueOf((int) l.longValue());
        }
        return null;
    }

    public final Integer getPortraitMargin() {
        Long l = this.portraitMargin;
        if (l != null) {
            return Integer.valueOf((int) l.longValue());
        }
        return null;
    }

    public final void setIcon(LiveImageModel liveImageModel) {
        this.icon = liveImageModel;
    }

    public final void setIconType(Long l) {
        this.iconType = l;
    }

    public final void setIconWidth(Long l) {
        this.iconWidth = l;
    }

    public final void setLandscapeMargin(Long l) {
        this.landscapeMargin = l;
    }

    public final void setPortraitMargin(Long l) {
        this.portraitMargin = l;
    }

    public VSWatermarkIcon(Parcel parcel) {
        this.icon = (LiveImageModel) parcel.readParcelable(LiveImageModel.class.getClassLoader());
        if (parcel.readByte() == 0) {
            this.iconWidth = null;
        } else {
            this.iconWidth = Long.valueOf(parcel.readLong());
        }
        if (parcel.readByte() == 0) {
            this.iconType = null;
        } else {
            this.iconType = Long.valueOf(parcel.readLong());
        }
        if (parcel.readByte() == 0) {
            this.landscapeMargin = null;
        } else {
            this.landscapeMargin = Long.valueOf(parcel.readLong());
        }
        if (parcel.readByte() == 0) {
            this.portraitMargin = null;
        } else {
            this.portraitMargin = Long.valueOf(parcel.readLong());
        }
    }
}
