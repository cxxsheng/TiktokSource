package com.ss.android.ugc.aweme.profile.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;

/* loaded from: classes54.dex */
public class BrandTab implements Serializable, Parcelable {
    public static final Parcelable.Creator<BrandTab> CREATOR = new C445510HSg(BrandTab.class);

    @SerializedName("industry_type")
    public int industryType;

    @SerializedName("show_brand_tab")
    public boolean showBrandTab;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.title);
        parcel.writeByte(this.showBrandTab ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.industryType);
    }

    public BrandTab() {
    }

    public int getIndustryType() {
        return this.industryType;
    }

    public String getTitle() {
        return this.title;
    }

    public boolean isShowBrandTab() {
        return this.showBrandTab;
    }

    public void setIndustryType(int i) {
        this.industryType = i;
    }

    public void setShowBrandTab(boolean z) {
        this.showBrandTab = z;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public BrandTab(Parcel parcel) {
        boolean z;
        this.title = parcel.readString();
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.showBrandTab = z;
        this.industryType = parcel.readInt();
    }
}
