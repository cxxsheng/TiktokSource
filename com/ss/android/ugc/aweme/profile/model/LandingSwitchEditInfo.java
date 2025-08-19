package com.ss.android.ugc.aweme.profile.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes54.dex */
public final class LandingSwitchEditInfo implements Serializable, Parcelable {
    public static final Parcelable.Creator<LandingSwitchEditInfo> CREATOR = new C445510HSg(LandingSwitchEditInfo.class);

    @SerializedName("landing_switchs_edit")
    public List<LandingSwitchEditItem> landingItems;

    @SerializedName("switch_landing_tab_id")
    public Integer switchLandingTabId;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        if (this.switchLandingTabId == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.switchLandingTabId.intValue());
        }
        parcel.writeTypedList(this.landingItems);
    }

    public LandingSwitchEditInfo() {
    }

    public final List<LandingSwitchEditItem> getLandingItems() {
        return this.landingItems;
    }

    public final Integer getSwitchLandingTabId() {
        return this.switchLandingTabId;
    }

    public final void setLandingItems(List<LandingSwitchEditItem> list) {
        this.landingItems = list;
    }

    public final void setSwitchLandingTabId(Integer num) {
        this.switchLandingTabId = num;
    }

    public LandingSwitchEditInfo(Parcel parcel) {
        Integer numValueOf;
        if (parcel.readByte() == 0) {
            numValueOf = null;
        } else {
            numValueOf = Integer.valueOf(parcel.readInt());
        }
        this.switchLandingTabId = numValueOf;
        this.landingItems = parcel.createTypedArrayList(LandingSwitchEditItem.CREATOR);
    }
}
