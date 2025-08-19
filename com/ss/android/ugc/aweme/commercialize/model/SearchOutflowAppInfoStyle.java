package com.ss.android.ugc.aweme.commercialize.model;

import X.C0YUN;
import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class SearchOutflowAppInfoStyle implements Serializable, Parcelable {
    public static final Parcelable.Creator<SearchOutflowAppInfoStyle> CREATOR = new C445510HSg(SearchOutflowAppInfoStyle.class);
    public static final C0YUN Companion = new Object() { // from class: X.0YUN
    };

    @SerializedName("background_color")
    public final String backgroundColor;

    @SerializedName("font_color")
    public final String fontColor;

    @SerializedName("show_app_name")
    public final Boolean showAppName;

    @SerializedName("show_style")
    public final int showStyle;

    public final SearchOutflowAppInfoStyle copy(String str, String str2, int i, Boolean bool) {
        return new SearchOutflowAppInfoStyle(str, str2, i, bool);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SearchOutflowAppInfoStyle)) {
            return false;
        }
        SearchOutflowAppInfoStyle searchOutflowAppInfoStyle = (SearchOutflowAppInfoStyle) obj;
        return Intrinsics.areEqual(this.backgroundColor, searchOutflowAppInfoStyle.backgroundColor) && Intrinsics.areEqual(this.fontColor, searchOutflowAppInfoStyle.fontColor) && this.showStyle == searchOutflowAppInfoStyle.showStyle && Intrinsics.areEqual(this.showAppName, searchOutflowAppInfoStyle.showAppName);
    }

    public int hashCode() {
        String str = this.backgroundColor;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.fontColor;
        int iHashCode2 = (((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + this.showStyle) * 31;
        Boolean bool = this.showAppName;
        return iHashCode2 + (bool != null ? bool.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SearchOutflowAppInfoStyle(backgroundColor=");
        sb.append(this.backgroundColor);
        sb.append(", fontColor=");
        sb.append(this.fontColor);
        sb.append(", showStyle=");
        sb.append(this.showStyle);
        sb.append(", showAppName=");
        sb.append(this.showAppName);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        byte b;
        parcel.writeString(this.backgroundColor);
        parcel.writeString(this.fontColor);
        parcel.writeInt(this.showStyle);
        if (this.showAppName == null) {
            b = 0;
        } else {
            parcel.writeByte((byte) 1);
            b = this.showAppName.booleanValue() ? (byte) 1 : (byte) 0;
        }
        parcel.writeByte(b);
    }

    public final String getBackgroundColor() {
        return this.backgroundColor;
    }

    public final String getFontColor() {
        return this.fontColor;
    }

    public final Boolean getShowAppName() {
        return this.showAppName;
    }

    public final int getShowStyle() {
        return this.showStyle;
    }

    public SearchOutflowAppInfoStyle() {
        this(null, null, 0, null);
    }

    public SearchOutflowAppInfoStyle(Parcel parcel) {
        boolean z;
        Boolean boolValueOf;
        this(null, null, 0, null);
        this.backgroundColor = parcel.readString();
        this.fontColor = parcel.readString();
        this.showStyle = parcel.readInt();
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
        this.showAppName = boolValueOf;
    }

    public SearchOutflowAppInfoStyle(String str, String str2, int i, Boolean bool) {
        this.backgroundColor = str;
        this.fontColor = str2;
        this.showStyle = i;
        this.showAppName = bool;
    }
}
