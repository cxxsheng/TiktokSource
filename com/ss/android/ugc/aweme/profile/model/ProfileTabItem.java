package com.ss.android.ugc.aweme.profile.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class ProfileTabItem implements Serializable, Parcelable {
    public static final Parcelable.Creator<ProfileTabItem> CREATOR = new C445510HSg(ProfileTabItem.class);

    @SerializedName("id")
    public int id;

    @SerializedName("name")
    public String name;

    @SerializedName("name_en")
    public String nameEn;

    @SerializedName("tab_component_type")
    public String tabComponentType;

    @SerializedName("lock_icon_visible")
    public Boolean tabLockVisible;

    @SerializedName("tab_merged_guidance")
    public TabMergedGuidance tabMergedGuidance;

    @SerializedName("mob_params")
    public String tabMobParams;

    @SerializedName("tab_show_name")
    public String tabShowName;

    @SerializedName("url")
    public String url;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        byte b;
        parcel.writeInt(this.id);
        parcel.writeString(this.name);
        parcel.writeString(this.tabShowName);
        parcel.writeString(this.tabComponentType);
        parcel.writeString(this.nameEn);
        parcel.writeString(this.url);
        if (this.tabLockVisible == null) {
            b = 0;
        } else {
            parcel.writeByte((byte) 1);
            b = this.tabLockVisible.booleanValue() ? (byte) 1 : (byte) 0;
        }
        parcel.writeByte(b);
        parcel.writeString(this.tabMobParams);
        parcel.writeParcelable(this.tabMergedGuidance, i);
    }

    public final int getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public final String getNameEn() {
        return this.nameEn;
    }

    public final String getTabComponentType() {
        return this.tabComponentType;
    }

    public final Boolean getTabLockVisible() {
        return this.tabLockVisible;
    }

    public final TabMergedGuidance getTabMergedGuidance() {
        return this.tabMergedGuidance;
    }

    public final String getTabMobParams() {
        return this.tabMobParams;
    }

    public final String getTabShowName() {
        return this.tabShowName;
    }

    public final String getUrl() {
        return this.url;
    }

    public ProfileTabItem() {
        this.tabComponentType = "";
    }

    public final void setId(int i) {
        this.id = i;
    }

    public final void setName(String str) {
        this.name = str;
    }

    public final void setNameEn(String str) {
        this.nameEn = str;
    }

    public final void setTabLockVisible(Boolean bool) {
        this.tabLockVisible = bool;
    }

    public final void setTabMergedGuidance(TabMergedGuidance tabMergedGuidance) {
        this.tabMergedGuidance = tabMergedGuidance;
    }

    public final void setTabMobParams(String str) {
        this.tabMobParams = str;
    }

    public final void setTabShowName(String str) {
        this.tabShowName = str;
    }

    public final void setUrl(String str) {
        this.url = str;
    }

    public final void setTabComponentType(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.tabComponentType = str;
    }

    public ProfileTabItem(Parcel parcel) {
        boolean z;
        Boolean boolValueOf;
        this.tabComponentType = "";
        this.id = parcel.readInt();
        this.name = parcel.readString();
        this.tabShowName = parcel.readString();
        this.tabComponentType = parcel.readString();
        this.nameEn = parcel.readString();
        this.url = parcel.readString();
        if (parcel.readByte() == 0) {
            boolValueOf = null;
        } else {
            if (parcel.readByte() != 0) {
                z = true;
            } else {
                z = false;
            }
            boolValueOf = Boolean.valueOf(z);
        }
        this.tabLockVisible = boolValueOf;
        this.tabMobParams = parcel.readString();
        this.tabMergedGuidance = (TabMergedGuidance) parcel.readParcelable(TabMergedGuidance.class.getClassLoader());
    }
}
