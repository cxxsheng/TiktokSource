package com.ss.ugc.aweme;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class Badge implements Serializable, Parcelable {
    public static final Parcelable.Creator<Badge> CREATOR = new C445510HSg(Badge.class);

    @SerializedName("bg_color_dark")
    public String bgColorDark;

    @SerializedName("bg_color_light")
    public String bgColorLight;

    @SerializedName("text_color_dark")
    public String textColorDark;

    @SerializedName("text_color_light")
    public String textColorLight;

    @SerializedName("text")
    public String title;

    public final Badge copy(String str, String str2, String str3, String str4, String str5) {
        return new Badge(str, str2, str3, str4, str5);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Badge)) {
            return false;
        }
        Badge badge = (Badge) obj;
        return Intrinsics.areEqual(this.title, badge.title) && Intrinsics.areEqual(this.textColorLight, badge.textColorLight) && Intrinsics.areEqual(this.textColorDark, badge.textColorDark) && Intrinsics.areEqual(this.bgColorLight, badge.bgColorLight) && Intrinsics.areEqual(this.bgColorDark, badge.bgColorDark);
    }

    public int hashCode() {
        String str = this.title;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.textColorLight;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.textColorDark;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.bgColorLight;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.bgColorDark;
        return iHashCode4 + (str5 != null ? str5.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Badge(title=");
        sb.append(this.title);
        sb.append(", textColorLight=");
        sb.append(this.textColorLight);
        sb.append(", textColorDark=");
        sb.append(this.textColorDark);
        sb.append(", bgColorLight=");
        sb.append(this.bgColorLight);
        sb.append(", bgColorDark=");
        sb.append(this.bgColorDark);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.title);
        parcel.writeString(this.textColorLight);
        parcel.writeString(this.textColorDark);
        parcel.writeString(this.bgColorLight);
        parcel.writeString(this.bgColorDark);
    }

    public final String getBgColorDark() {
        return this.bgColorDark;
    }

    public final String getBgColorLight() {
        return this.bgColorLight;
    }

    public final String getTextColorDark() {
        return this.textColorDark;
    }

    public final String getTextColorLight() {
        return this.textColorLight;
    }

    public final String getTitle() {
        return this.title;
    }

    public Badge() {
        this(null, null, null, null, null);
    }

    public final void setBgColorDark(String str) {
        this.bgColorDark = str;
    }

    public final void setBgColorLight(String str) {
        this.bgColorLight = str;
    }

    public final void setTextColorDark(String str) {
        this.textColorDark = str;
    }

    public final void setTextColorLight(String str) {
        this.textColorLight = str;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    public Badge(Parcel parcel) {
        this(null, null, null, null, null);
        this.title = parcel.readString();
        this.textColorLight = parcel.readString();
        this.textColorDark = parcel.readString();
        this.bgColorLight = parcel.readString();
        this.bgColorDark = parcel.readString();
    }

    public Badge(String str, String str2, String str3, String str4, String str5) {
        this.title = str;
        this.textColorLight = str2;
        this.textColorDark = str3;
        this.bgColorLight = str4;
        this.bgColorDark = str5;
    }
}
