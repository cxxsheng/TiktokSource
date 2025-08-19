package com.ss.android.ugc.aweme.profile.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes33.dex */
public class ProfileTabInfoStruct implements Serializable, Parcelable {
    public static final Parcelable.Creator<ProfileTabInfoStruct> CREATOR = new C445510HSg(ProfileTabInfoStruct.class);

    @SerializedName("landing_switch_edit_info")
    public LandingSwitchEditInfo landingSwitchEditInfo;

    @SerializedName("profile_landing_tab")
    public int profileLandingTab;

    @SerializedName("profile_tab_list_v2")
    public List<ProfileTabItem> profileTabList;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeTypedList(this.profileTabList);
        parcel.writeInt(this.profileLandingTab);
        parcel.writeParcelable(this.landingSwitchEditInfo, i);
    }

    public ProfileTabInfoStruct() {
    }

    public LandingSwitchEditInfo getLandingSwitchEditInfo() {
        return this.landingSwitchEditInfo;
    }

    public int getProfileLandingTab() {
        return this.profileLandingTab;
    }

    public List<ProfileTabItem> getProfileTabList() {
        return this.profileTabList;
    }

    public void setProfileLandingTab(int i) {
        this.profileLandingTab = i;
    }

    public ProfileTabInfoStruct(Parcel parcel) {
        this.profileTabList = parcel.createTypedArrayList(ProfileTabItem.CREATOR);
        this.profileLandingTab = parcel.readInt();
        this.landingSwitchEditInfo = (LandingSwitchEditInfo) parcel.readParcelable(LandingSwitchEditInfo.class.getClassLoader());
    }
}
