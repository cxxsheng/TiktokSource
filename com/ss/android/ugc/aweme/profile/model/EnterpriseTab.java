package com.ss.android.ugc.aweme.profile.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;

/* loaded from: classes54.dex */
public class EnterpriseTab implements Serializable, Parcelable {
    public static final Parcelable.Creator<EnterpriseTab> CREATOR = new C445510HSg(EnterpriseTab.class);

    @SerializedName("show_tab_settings")
    public boolean showTabSettings;

    @SerializedName("show_tab_style")
    public int showTabStyle;

    @SerializedName("tab_link")
    public String tabLink;

    @SerializedName("tab_type")
    public int tabType;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.title);
        parcel.writeInt(this.tabType);
        parcel.writeByte(this.showTabSettings ? (byte) 1 : (byte) 0);
        parcel.writeString(this.tabLink);
        parcel.writeInt(this.showTabStyle);
    }

    public EnterpriseTab() {
    }

    public int getShowTabStyle() {
        return this.showTabStyle;
    }

    public String getTabLink() {
        return this.tabLink;
    }

    public int getTabType() {
        return this.tabType;
    }

    public String getTitle() {
        return this.title;
    }

    public boolean isShowTabSettings() {
        return this.showTabSettings;
    }

    public void setShowTabSettings(boolean z) {
        this.showTabSettings = z;
    }

    public void setShowTabStyle(int i) {
        this.showTabStyle = i;
    }

    public void setTabLink(String str) {
        this.tabLink = str;
    }

    public void setTabType(int i) {
        this.tabType = i;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public EnterpriseTab(Parcel parcel) {
        boolean z;
        this.title = parcel.readString();
        this.tabType = parcel.readInt();
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.showTabSettings = z;
        this.tabLink = parcel.readString();
        this.showTabStyle = parcel.readInt();
    }
}
