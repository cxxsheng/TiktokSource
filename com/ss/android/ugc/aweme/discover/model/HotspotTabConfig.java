package com.ss.android.ugc.aweme.discover.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes15.dex */
public final class HotspotTabConfig implements Serializable, Parcelable {
    public static final Parcelable.Creator<HotspotTabConfig> CREATOR = new C445510HSg(HotspotTabConfig.class);

    @SerializedName("is_auto_fill")
    public int isAutoFill;

    @SerializedName("sub_channel")
    public String subChannel;

    @SerializedName("tab_name")
    public String tabName;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.tabName);
        parcel.writeString(this.subChannel);
        parcel.writeInt(this.isAutoFill);
    }

    public HotspotTabConfig() {
    }

    public final String getSubChannel() {
        return this.subChannel;
    }

    public final String getTabName() {
        return this.tabName;
    }

    public final int isAutoFill() {
        return this.isAutoFill;
    }

    public final void setAutoFill(int i) {
        this.isAutoFill = i;
    }

    public final void setSubChannel(String str) {
        this.subChannel = str;
    }

    public final void setTabName(String str) {
        this.tabName = str;
    }

    public HotspotTabConfig(Parcel parcel) {
        this.tabName = parcel.readString();
        this.subChannel = parcel.readString();
        this.isAutoFill = parcel.readInt();
    }
}
