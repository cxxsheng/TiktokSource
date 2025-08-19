package com.ss.android.ugc.aweme.feed.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;

/* loaded from: classes12.dex */
public class SimilarProductEntranceInfo implements Serializable, Parcelable {
    public static final Parcelable.Creator<SimilarProductEntranceInfo> CREATOR = new C445510HSg(SimilarProductEntranceInfo.class);

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public String content;

    @SerializedName("entrance_text_type")
    public Integer entranceTextType;
    public Boolean hasClickedBottomBar;

    @SerializedName("icon")
    public String icon;

    @SerializedName("icon_night")
    public String iconNight;

    @SerializedName("link")
    public String link;

    @SerializedName("tag_level")
    public Integer tagLevel;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.icon);
        parcel.writeString(this.iconNight);
        parcel.writeString(this.title);
        parcel.writeString(this.content);
        parcel.writeString(this.link);
        if (this.entranceTextType == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.entranceTextType.intValue());
        }
        if (this.tagLevel == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.tagLevel.intValue());
        }
        if (this.hasClickedBottomBar == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeByte(this.hasClickedBottomBar.booleanValue() ? (byte) 1 : (byte) 0);
        }
    }

    public String getContent() {
        return this.content;
    }

    public Integer getEntranceTextType() {
        return this.entranceTextType;
    }

    public Boolean getHasClickedBottomBar() {
        return this.hasClickedBottomBar;
    }

    public String getIcon() {
        return this.icon;
    }

    public String getIconNight() {
        return this.iconNight;
    }

    public String getLink() {
        return this.link;
    }

    public Integer getTagLevel() {
        return this.tagLevel;
    }

    public String getTitle() {
        return this.title;
    }

    public SimilarProductEntranceInfo() {
        this.hasClickedBottomBar = Boolean.FALSE;
    }

    public void setContent(String str) {
        this.content = str;
    }

    public void setEntranceTextType(Integer num) {
        this.entranceTextType = num;
    }

    public void setHasClickedBottomBar(Boolean bool) {
        this.hasClickedBottomBar = bool;
    }

    public void setIcon(String str) {
        this.icon = str;
    }

    public void setIconNight(String str) {
        this.iconNight = str;
    }

    public void setLink(String str) {
        this.link = str;
    }

    public void setTagLevel(Integer num) {
        this.tagLevel = num;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public SimilarProductEntranceInfo(Parcel parcel) {
        boolean z;
        this.hasClickedBottomBar = Boolean.FALSE;
        this.icon = parcel.readString();
        this.iconNight = parcel.readString();
        this.title = parcel.readString();
        this.content = parcel.readString();
        this.link = parcel.readString();
        if (parcel.readByte() == 0) {
            this.entranceTextType = null;
        } else {
            this.entranceTextType = Integer.valueOf(parcel.readInt());
        }
        if (parcel.readByte() == 0) {
            this.tagLevel = null;
        } else {
            this.tagLevel = Integer.valueOf(parcel.readInt());
        }
        if (parcel.readByte() == 0) {
            this.hasClickedBottomBar = null;
            return;
        }
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.hasClickedBottomBar = Boolean.valueOf(z);
    }
}
