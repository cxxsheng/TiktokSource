package com.ss.android.ugc.aweme.feed.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes16.dex */
public final class AvatarPendant implements Serializable, Parcelable {
    public static final Parcelable.Creator<AvatarPendant> CREATOR = new C445510HSg(AvatarPendant.class);
    public int balanceCNY;
    public int clickPosition;
    public boolean isVisible;

    @SerializedName("pendant_background")
    public String pendantBackground;

    @SerializedName("pendant_icon")
    public String pendantIcon;

    @SerializedName("pendant_text")
    public String pendantText;

    @SerializedName("qpon_info")
    public QponInfo qponInfo;

    @SerializedName("show_seconds")
    public long showSeconds;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.pendantText);
        parcel.writeString(this.pendantIcon);
        parcel.writeString(this.pendantBackground);
        parcel.writeLong(this.showSeconds);
        parcel.writeParcelable(this.qponInfo, i);
        parcel.writeByte(this.isVisible ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.clickPosition);
        parcel.writeInt(this.balanceCNY);
    }

    public AvatarPendant() {
    }

    public final int getBalanceCNY() {
        return this.balanceCNY;
    }

    public final int getClickPosition() {
        return this.clickPosition;
    }

    public final String getPendantBackground() {
        return this.pendantBackground;
    }

    public final String getPendantIcon() {
        return this.pendantIcon;
    }

    public final String getPendantText() {
        return this.pendantText;
    }

    public final QponInfo getQponInfo() {
        return this.qponInfo;
    }

    public final long getShowSeconds() {
        return this.showSeconds;
    }

    public final boolean isVisible() {
        return this.isVisible;
    }

    public final void setBalanceCNY(int i) {
        this.balanceCNY = i;
    }

    public final void setClickPosition(int i) {
        this.clickPosition = i;
    }

    public final void setPendantBackground(String str) {
        this.pendantBackground = str;
    }

    public final void setPendantIcon(String str) {
        this.pendantIcon = str;
    }

    public final void setPendantText(String str) {
        this.pendantText = str;
    }

    public final void setQponInfo(QponInfo qponInfo) {
        this.qponInfo = qponInfo;
    }

    public final void setShowSeconds(long j) {
        this.showSeconds = j;
    }

    public final void setVisible(boolean z) {
        this.isVisible = z;
    }

    public AvatarPendant(Parcel parcel) {
        boolean z;
        this.pendantText = parcel.readString();
        this.pendantIcon = parcel.readString();
        this.pendantBackground = parcel.readString();
        this.showSeconds = parcel.readLong();
        this.qponInfo = (QponInfo) parcel.readParcelable(QponInfo.class.getClassLoader());
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.isVisible = z;
        this.clickPosition = parcel.readInt();
        this.balanceCNY = parcel.readInt();
    }
}
