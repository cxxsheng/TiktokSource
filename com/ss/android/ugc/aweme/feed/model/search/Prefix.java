package com.ss.android.ugc.aweme.feed.model.search;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes15.dex */
public final class Prefix implements Serializable, Parcelable {
    public static final Parcelable.Creator<Prefix> CREATOR = new C445510HSg(Prefix.class);

    @SerializedName("desc_icon")
    public String descIcon;

    @SerializedName("desc_icon_dark")
    public String descIconDark;

    @SerializedName("desc_icon_height")
    public Integer descIconHeight;

    @SerializedName("desc_icon_width")
    public Integer descIconWidth;

    @SerializedName("icon_url")
    public String iconUrl;

    @SerializedName("panel_icon_url")
    public String panelIconUrl;

    @SerializedName("panel_icon_url_dark")
    public String panelIconUrlDark;

    @SerializedName("text")
    public String text;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.iconUrl);
        parcel.writeString(this.panelIconUrl);
        parcel.writeString(this.panelIconUrlDark);
        parcel.writeString(this.descIcon);
        parcel.writeString(this.descIconDark);
        parcel.writeString(this.text);
        if (this.descIconWidth == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.descIconWidth.intValue());
        }
        if (this.descIconHeight == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.descIconHeight.intValue());
        }
    }

    public Prefix() {
    }

    public final String getDescIcon() {
        return this.descIcon;
    }

    public final String getDescIconDark() {
        return this.descIconDark;
    }

    public final Integer getDescIconHeight() {
        return this.descIconHeight;
    }

    public final Integer getDescIconWidth() {
        return this.descIconWidth;
    }

    public final String getIconUrl() {
        return this.iconUrl;
    }

    public final String getPanelIconUrl() {
        return this.panelIconUrl;
    }

    public final String getPanelIconUrlDark() {
        return this.panelIconUrlDark;
    }

    public final String getText() {
        return this.text;
    }

    public final void setDescIcon(String str) {
        this.descIcon = str;
    }

    public final void setDescIconDark(String str) {
        this.descIconDark = str;
    }

    public final void setDescIconHeight(Integer num) {
        this.descIconHeight = num;
    }

    public final void setDescIconWidth(Integer num) {
        this.descIconWidth = num;
    }

    public final void setIconUrl(String str) {
        this.iconUrl = str;
    }

    public final void setPanelIconUrl(String str) {
        this.panelIconUrl = str;
    }

    public final void setPanelIconUrlDark(String str) {
        this.panelIconUrlDark = str;
    }

    public final void setText(String str) {
        this.text = str;
    }

    public Prefix(Parcel parcel) {
        this.iconUrl = parcel.readString();
        this.panelIconUrl = parcel.readString();
        this.panelIconUrlDark = parcel.readString();
        this.descIcon = parcel.readString();
        this.descIconDark = parcel.readString();
        this.text = parcel.readString();
        if (parcel.readByte() == 0) {
            this.descIconWidth = null;
        } else {
            this.descIconWidth = Integer.valueOf(parcel.readInt());
        }
        if (parcel.readByte() == 0) {
            this.descIconHeight = null;
        } else {
            this.descIconHeight = Integer.valueOf(parcel.readInt());
        }
    }
}
