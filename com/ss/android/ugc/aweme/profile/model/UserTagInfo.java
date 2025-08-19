package com.ss.android.ugc.aweme.profile.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes12.dex */
public final class UserTagInfo implements Serializable, Parcelable {
    public static final Parcelable.Creator<UserTagInfo> CREATOR = new C445510HSg(UserTagInfo.class);

    @SerializedName("background")
    public String background;

    @SerializedName("icon")
    public String icon;

    @SerializedName("animation")
    public boolean isShowingAnimation;

    @SerializedName("schema")
    public String schema;

    @SerializedName("text")
    public String tagMsg;

    @SerializedName("type")
    public int tagType;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.tagType);
        parcel.writeString(this.tagMsg);
        parcel.writeString(this.schema);
        parcel.writeString(this.icon);
        parcel.writeString(this.background);
        parcel.writeByte(this.isShowingAnimation ? (byte) 1 : (byte) 0);
    }

    public UserTagInfo() {
    }

    public final String getBackground() {
        return this.background;
    }

    public final String getIcon() {
        return this.icon;
    }

    public final String getSchema() {
        return this.schema;
    }

    public final String getTagMsg() {
        return this.tagMsg;
    }

    public final int getTagType() {
        return this.tagType;
    }

    public final boolean isShowingAnimation() {
        return this.isShowingAnimation;
    }

    public final void setBackground(String str) {
        this.background = str;
    }

    public final void setIcon(String str) {
        this.icon = str;
    }

    public final void setSchema(String str) {
        this.schema = str;
    }

    public final void setShowingAnimation(boolean z) {
        this.isShowingAnimation = z;
    }

    public final void setTagMsg(String str) {
        this.tagMsg = str;
    }

    public final void setTagType(int i) {
        this.tagType = i;
    }

    public UserTagInfo(Parcel parcel) {
        boolean z;
        this.tagType = parcel.readInt();
        this.tagMsg = parcel.readString();
        this.schema = parcel.readString();
        this.icon = parcel.readString();
        this.background = parcel.readString();
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.isShowingAnimation = z;
    }
}
