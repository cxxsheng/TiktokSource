package com.ss.android.ugc.aweme.feed.model.search;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes15.dex */
public final class ShortAnswer implements Serializable, Parcelable {
    public static final Parcelable.Creator<ShortAnswer> CREATOR = new C445510HSg(ShortAnswer.class);

    @SerializedName("answer_text")
    public final String answerText;

    @SerializedName("content_text")
    public String contentText;

    @SerializedName("display_rows")
    public final int displayRows;

    @SerializedName("display_type")
    public final int displayType;

    @SerializedName("prefix")
    public SaPrefix saPrefix;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.displayType);
        parcel.writeInt(this.displayRows);
        parcel.writeString(this.answerText);
        parcel.writeString(this.contentText);
        parcel.writeParcelable(this.saPrefix, i);
    }

    public static final class SaPrefix implements Serializable, Parcelable {
        public static final Parcelable.Creator<SaPrefix> CREATOR = new C445510HSg(SaPrefix.class);

        @SerializedName("desc_icon")
        public String descIcon;

        @SerializedName("desc_icon_dark")
        public String descIconDark;

        @SerializedName("desc_icon_height")
        public Integer descIconHeight;

        @SerializedName("desc_icon_width")
        public Integer descIconWidth;

        @SerializedName("icon_url")
        public final String iconUrl;

        @SerializedName("text")
        public final String text;

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeString(this.iconUrl);
            parcel.writeString(this.text);
            parcel.writeString(this.descIcon);
            parcel.writeString(this.descIconDark);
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

        public final String getText() {
            return this.text;
        }

        public SaPrefix() {
            this.iconUrl = "";
            this.text = "";
            this.descIcon = "";
            this.descIconDark = "";
        }

        public SaPrefix(Parcel parcel) {
            this.iconUrl = "";
            this.text = "";
            this.descIcon = "";
            this.descIconDark = "";
            this.iconUrl = parcel.readString();
            this.text = parcel.readString();
            this.descIcon = parcel.readString();
            this.descIconDark = parcel.readString();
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

        public SaPrefix(String str, String str2, Integer num, Integer num2) {
            this.iconUrl = "";
            this.text = "";
            this.descIcon = "";
            this.descIconDark = "";
            this.descIcon = str == null ? "" : str;
            this.descIconDark = str2 == null ? "" : str2;
            this.descIconWidth = num;
            this.descIconHeight = num2;
        }
    }

    public final String getAnswerText() {
        return this.answerText;
    }

    public final String getContentText() {
        return this.contentText;
    }

    public final int getDisplayRows() {
        return this.displayRows;
    }

    public final int getDisplayType() {
        return this.displayType;
    }

    public final SaPrefix getSaPrefix() {
        return this.saPrefix;
    }

    public ShortAnswer() {
        this.displayRows = 4;
        this.answerText = "";
        this.contentText = "";
    }

    public ShortAnswer(Parcel parcel) {
        this.displayRows = 4;
        this.answerText = "";
        this.contentText = "";
        this.displayType = parcel.readInt();
        this.displayRows = parcel.readInt();
        this.answerText = parcel.readString();
        this.contentText = parcel.readString();
        this.saPrefix = (SaPrefix) parcel.readParcelable(SaPrefix.class.getClassLoader());
    }

    public ShortAnswer(String str, SaPrefix saPrefix) {
        this.displayRows = 4;
        this.answerText = "";
        this.contentText = "";
        this.contentText = str == null ? "" : str;
        this.saPrefix = saPrefix;
    }
}
