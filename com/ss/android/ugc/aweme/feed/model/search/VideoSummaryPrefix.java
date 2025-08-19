package com.ss.android.ugc.aweme.feed.model.search;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;

/* loaded from: classes15.dex */
public final class VideoSummaryPrefix implements Serializable, Parcelable {
    public static final Parcelable.Creator<VideoSummaryPrefix> CREATOR = new C445510HSg(VideoSummaryPrefix.class);

    @SerializedName("icon_url")
    public String buttonIcon;

    @SerializedName("desc_icon")
    public String descIcon;

    @SerializedName("desc_icon_dark")
    public String descIconDark;

    @SerializedName("desc_icon_height")
    public Integer descIconHeight;

    @SerializedName("desc_icon_width")
    public Integer descIconWidth;

    @SerializedName("panel_icon_url")
    public String panelIcon;

    @SerializedName("panel_icon_url_dark")
    public String panelIconDark;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.descIcon);
        parcel.writeString(this.descIconDark);
        parcel.writeString(this.panelIcon);
        parcel.writeString(this.panelIconDark);
        parcel.writeString(this.buttonIcon);
        parcel.writeString(this.title);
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

    public VideoSummaryPrefix() {
    }

    public final String getButtonIcon() {
        return this.buttonIcon;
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

    public final String getPanelIcon() {
        return this.panelIcon;
    }

    public final String getPanelIconDark() {
        return this.panelIconDark;
    }

    public final String getTitle() {
        return this.title;
    }

    public final void setButtonIcon(String str) {
        this.buttonIcon = str;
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

    public final void setPanelIcon(String str) {
        this.panelIcon = str;
    }

    public final void setPanelIconDark(String str) {
        this.panelIconDark = str;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    public VideoSummaryPrefix(Parcel parcel) {
        this.descIcon = parcel.readString();
        this.descIconDark = parcel.readString();
        this.panelIcon = parcel.readString();
        this.panelIconDark = parcel.readString();
        this.buttonIcon = parcel.readString();
        this.title = parcel.readString();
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
