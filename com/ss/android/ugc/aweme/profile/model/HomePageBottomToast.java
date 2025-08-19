package com.ss.android.ugc.aweme.profile.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.io.Serializable;

/* loaded from: classes17.dex */
public final class HomePageBottomToast implements Serializable, Parcelable {
    public static final Parcelable.Creator<HomePageBottomToast> CREATOR = new C445510HSg(HomePageBottomToast.class);

    @SerializedName("group_id")
    public Integer groupId;

    @SerializedName("icon_url")
    public UrlModel iconUrl;

    @SerializedName("interval")
    public Long interval;

    @SerializedName("jump_url")
    public String jumpUrl;

    @SerializedName("jump_url_title")
    public String jumpUrlTitle;

    @SerializedName("limit")
    public Integer limit;

    @SerializedName("toast")
    public String toast;

    @SerializedName("toast_type")
    public Integer toastType;

    @SerializedName("type_limit")
    public Integer typeLimit;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        if (this.toastType == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.toastType.intValue());
        }
        parcel.writeString(this.toast);
        parcel.writeString(this.jumpUrlTitle);
        parcel.writeString(this.jumpUrl);
        parcel.writeParcelable(this.iconUrl, i);
        if (this.groupId == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.groupId.intValue());
        }
        if (this.interval == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeLong(this.interval.longValue());
        }
        if (this.limit == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.limit.intValue());
        }
        if (this.typeLimit == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.typeLimit.intValue());
        }
    }

    public HomePageBottomToast() {
    }

    public final Integer getGroupId() {
        return this.groupId;
    }

    public final UrlModel getIconUrl() {
        return this.iconUrl;
    }

    public final Long getInterval() {
        return this.interval;
    }

    public final String getJumpUrl() {
        return this.jumpUrl;
    }

    public final String getJumpUrlTitle() {
        return this.jumpUrlTitle;
    }

    public final Integer getLimit() {
        return this.limit;
    }

    public final String getToast() {
        return this.toast;
    }

    public final Integer getToastType() {
        return this.toastType;
    }

    public final Integer getTypeLimit() {
        return this.typeLimit;
    }

    public final void setGroupId(Integer num) {
        this.groupId = num;
    }

    public final void setIconUrl(UrlModel urlModel) {
        this.iconUrl = urlModel;
    }

    public final void setInterval(Long l) {
        this.interval = l;
    }

    public final void setJumpUrl(String str) {
        this.jumpUrl = str;
    }

    public final void setJumpUrlTitle(String str) {
        this.jumpUrlTitle = str;
    }

    public final void setLimit(Integer num) {
        this.limit = num;
    }

    public final void setToast(String str) {
        this.toast = str;
    }

    public final void setToastType(Integer num) {
        this.toastType = num;
    }

    public final void setTypeLimit(Integer num) {
        this.typeLimit = num;
    }

    public HomePageBottomToast(Parcel parcel) {
        if (parcel.readByte() == 0) {
            this.toastType = null;
        } else {
            this.toastType = Integer.valueOf(parcel.readInt());
        }
        this.toast = parcel.readString();
        this.jumpUrlTitle = parcel.readString();
        this.jumpUrl = parcel.readString();
        this.iconUrl = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        if (parcel.readByte() == 0) {
            this.groupId = null;
        } else {
            this.groupId = Integer.valueOf(parcel.readInt());
        }
        if (parcel.readByte() == 0) {
            this.interval = null;
        } else {
            this.interval = Long.valueOf(parcel.readLong());
        }
        if (parcel.readByte() == 0) {
            this.limit = null;
        } else {
            this.limit = Integer.valueOf(parcel.readInt());
        }
        if (parcel.readByte() == 0) {
            this.typeLimit = null;
        } else {
            this.typeLimit = Integer.valueOf(parcel.readInt());
        }
    }
}
