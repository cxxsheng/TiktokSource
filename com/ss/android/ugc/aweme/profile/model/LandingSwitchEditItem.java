package com.ss.android.ugc.aweme.profile.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes54.dex */
public final class LandingSwitchEditItem implements Serializable, Parcelable {
    public static final Parcelable.Creator<LandingSwitchEditItem> CREATOR = new C445510HSg(LandingSwitchEditItem.class);

    @SerializedName("biz_id")
    public Integer bizId;

    @SerializedName("name")
    public String name;

    @SerializedName("name_en")
    public String nameEn;

    @SerializedName("tab_id")
    public Integer tabId;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        if (this.bizId == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.bizId.intValue());
        }
        if (this.tabId == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.tabId.intValue());
        }
        parcel.writeString(this.name);
        parcel.writeString(this.nameEn);
    }

    public LandingSwitchEditItem() {
    }

    public final Integer getBizId() {
        return this.bizId;
    }

    public final String getName() {
        return this.name;
    }

    public final String getNameEn() {
        return this.nameEn;
    }

    public final Integer getTabId() {
        return this.tabId;
    }

    public final void setBizId(Integer num) {
        this.bizId = num;
    }

    public final void setName(String str) {
        this.name = str;
    }

    public final void setNameEn(String str) {
        this.nameEn = str;
    }

    public final void setTabId(Integer num) {
        this.tabId = num;
    }

    public LandingSwitchEditItem(Parcel parcel) {
        if (parcel.readByte() == 0) {
            this.bizId = null;
        } else {
            this.bizId = Integer.valueOf(parcel.readInt());
        }
        if (parcel.readByte() == 0) {
            this.tabId = null;
        } else {
            this.tabId = Integer.valueOf(parcel.readInt());
        }
        this.name = parcel.readString();
        this.nameEn = parcel.readString();
    }
}
