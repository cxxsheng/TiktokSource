package com.ss.android.ugc.aweme.profile.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;

/* loaded from: classes33.dex */
public final class EndorsementInfo implements Serializable, Parcelable {
    public static final Parcelable.Creator<EndorsementInfo> CREATOR = new C445510HSg(EndorsementInfo.class);
    public static final Companion Companion = new Companion();

    @SerializedName("action")
    public String action;

    @SerializedName("dark_icon_url")
    public String darkIconUrl;

    @SerializedName("endorsement_type")
    public int endorsementType;

    @SerializedName("light_icon_url")
    public String lightIconUrl;

    @SerializedName("line_break_type")
    public int linkBreakType;

    @SerializedName("link_type")
    public String linkType;

    @SerializedName("subtitle")
    public SubText subText;

    @SerializedName("text")
    public String text;

    public static final class Companion {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.endorsementType);
        parcel.writeString(this.text);
        parcel.writeString(this.action);
        parcel.writeString(this.darkIconUrl);
        parcel.writeString(this.lightIconUrl);
        parcel.writeString(this.linkType);
        parcel.writeInt(this.linkBreakType);
        parcel.writeParcelable(this.subText, i);
    }

    /* loaded from: classes2.dex */
    public static final class SubText implements Serializable, Parcelable {
        public static final Parcelable.Creator<SubText> CREATOR = new C445510HSg(SubText.class);

        @SerializedName(MiPushMessage.KEY_CONTENT)
        public String content;

        @SerializedName("row")
        public Integer row;

        @SerializedName("separator")
        public String separator;

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeString(this.content);
            parcel.writeString(this.separator);
            if (this.row == null) {
                parcel.writeByte((byte) 0);
            } else {
                parcel.writeByte((byte) 1);
                parcel.writeInt(this.row.intValue());
            }
        }

        public SubText() {
        }

        public final String getContent() {
            return this.content;
        }

        public final Integer getRow() {
            return this.row;
        }

        public final String getSeparator() {
            return this.separator;
        }

        public final void setContent(String str) {
            this.content = str;
        }

        public final void setRow(Integer num) {
            this.row = num;
        }

        public final void setSeparator(String str) {
            this.separator = str;
        }

        public SubText(Parcel parcel) {
            Integer numValueOf;
            this.content = parcel.readString();
            this.separator = parcel.readString();
            if (parcel.readByte() == 0) {
                numValueOf = null;
            } else {
                numValueOf = Integer.valueOf(parcel.readInt());
            }
            this.row = numValueOf;
        }
    }

    public EndorsementInfo() {
    }

    public final String getAction() {
        return this.action;
    }

    public final String getDarkIconUrl() {
        return this.darkIconUrl;
    }

    public final int getEndorsementType() {
        return this.endorsementType;
    }

    public final String getLightIconUrl() {
        return this.lightIconUrl;
    }

    public final int getLinkBreakType() {
        return this.linkBreakType;
    }

    public final String getLinkType() {
        return this.linkType;
    }

    public final SubText getSubText() {
        return this.subText;
    }

    public final String getText() {
        return this.text;
    }

    public final void setAction(String str) {
        this.action = str;
    }

    public final void setDarkIconUrl(String str) {
        this.darkIconUrl = str;
    }

    public final void setEndorsementType(int i) {
        this.endorsementType = i;
    }

    public final void setLightIconUrl(String str) {
        this.lightIconUrl = str;
    }

    public final void setLinkBreakType(int i) {
        this.linkBreakType = i;
    }

    public final void setLinkType(String str) {
        this.linkType = str;
    }

    public final void setSubText(SubText subText) {
        this.subText = subText;
    }

    public final void setText(String str) {
        this.text = str;
    }

    public EndorsementInfo(Parcel parcel) {
        this.endorsementType = parcel.readInt();
        this.text = parcel.readString();
        this.action = parcel.readString();
        this.darkIconUrl = parcel.readString();
        this.lightIconUrl = parcel.readString();
        this.linkType = parcel.readString();
        this.linkBreakType = parcel.readInt();
        this.subText = (SubText) parcel.readParcelable(SubText.class.getClassLoader());
    }
}
