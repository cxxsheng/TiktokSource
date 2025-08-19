package com.ss.android.ugc.aweme.feed.model.search;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class BasicPrefixStruct implements Serializable, Parcelable {
    public static final Parcelable.Creator<BasicPrefixStruct> CREATOR = new C445510HSg(BasicPrefixStruct.class);

    @SerializedName("desc_icon")
    public final String descIcon;

    @SerializedName("desc_icon_dark")
    public final String descIconDark;

    @SerializedName("desc_icon_height")
    public final Integer descIconHeight;

    @SerializedName("desc_icon_width")
    public final Integer descIconWidth;

    @SerializedName("icon_url")
    public String iconUrl;

    @SerializedName("panel_icon_url")
    public final String panelIconUrl;

    @SerializedName("panel_icon_url_dark")
    public final String panelIconUrlDark;

    @SerializedName("text")
    public final String text;

    public final BasicPrefixStruct copy(String str, String str2, String str3, String str4, String str5, String str6, Integer num, Integer num2) {
        return new BasicPrefixStruct(str, str2, str3, str4, str5, str6, num, num2);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BasicPrefixStruct)) {
            return false;
        }
        BasicPrefixStruct basicPrefixStruct = (BasicPrefixStruct) obj;
        return Intrinsics.areEqual(this.descIcon, basicPrefixStruct.descIcon) && Intrinsics.areEqual(this.descIconDark, basicPrefixStruct.descIconDark) && Intrinsics.areEqual(this.text, basicPrefixStruct.text) && Intrinsics.areEqual(this.panelIconUrl, basicPrefixStruct.panelIconUrl) && Intrinsics.areEqual(this.panelIconUrlDark, basicPrefixStruct.panelIconUrlDark) && Intrinsics.areEqual(this.iconUrl, basicPrefixStruct.iconUrl) && Intrinsics.areEqual(this.descIconWidth, basicPrefixStruct.descIconWidth) && Intrinsics.areEqual(this.descIconHeight, basicPrefixStruct.descIconHeight);
    }

    public int hashCode() {
        String str = this.descIcon;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.descIconDark;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.text;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.panelIconUrl;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.panelIconUrlDark;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.iconUrl;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        Integer num = this.descIconWidth;
        int iHashCode7 = (iHashCode6 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.descIconHeight;
        return iHashCode7 + (num2 != null ? num2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BasicPrefixStruct(descIcon=");
        sb.append(this.descIcon);
        sb.append(", descIconDark=");
        sb.append(this.descIconDark);
        sb.append(", text=");
        sb.append(this.text);
        sb.append(", panelIconUrl=");
        sb.append(this.panelIconUrl);
        sb.append(", panelIconUrlDark=");
        sb.append(this.panelIconUrlDark);
        sb.append(", iconUrl=");
        sb.append(this.iconUrl);
        sb.append(", descIconWidth=");
        sb.append(this.descIconWidth);
        sb.append(", descIconHeight=");
        sb.append(this.descIconHeight);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.descIcon);
        parcel.writeString(this.descIconDark);
        parcel.writeString(this.text);
        parcel.writeString(this.panelIconUrl);
        parcel.writeString(this.panelIconUrlDark);
        parcel.writeString(this.iconUrl);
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

    public final String getPanelIconUrl() {
        return this.panelIconUrl;
    }

    public final String getPanelIconUrlDark() {
        return this.panelIconUrlDark;
    }

    public final String getText() {
        return this.text;
    }

    public BasicPrefixStruct() {
        this(null, null, null, null, null, null, null, null);
    }

    public final void setIconUrl(String str) {
        this.iconUrl = str;
    }

    public BasicPrefixStruct(Parcel parcel) {
        this(null, null, null, null, null, null, null, null);
        this.descIcon = parcel.readString();
        this.descIconDark = parcel.readString();
        this.text = parcel.readString();
        this.panelIconUrl = parcel.readString();
        this.panelIconUrlDark = parcel.readString();
        this.iconUrl = parcel.readString();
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

    public BasicPrefixStruct(String str, String str2, String str3, String str4, String str5, String str6, Integer num, Integer num2) {
        this.descIcon = str;
        this.descIconDark = str2;
        this.text = str3;
        this.panelIconUrl = str4;
        this.panelIconUrlDark = str5;
        this.iconUrl = str6;
        this.descIconWidth = num;
        this.descIconHeight = num2;
    }
}
