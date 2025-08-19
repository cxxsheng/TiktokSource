package com.ss.android.ugc.aweme.feed.model.playable;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class ButtonInfo implements Serializable, Parcelable {
    public static final Parcelable.Creator<ButtonInfo> CREATOR = new C445510HSg(ButtonInfo.class);

    @SerializedName("background_color")
    public final String backgroundColor;

    @SerializedName("land_page_title")
    public final String landPageTitle;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String title;

    public final ButtonInfo copy(String str, String str2, String str3) {
        return new ButtonInfo(str, str2, str3);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ButtonInfo)) {
            return false;
        }
        ButtonInfo buttonInfo = (ButtonInfo) obj;
        return Intrinsics.areEqual(this.title, buttonInfo.title) && Intrinsics.areEqual(this.landPageTitle, buttonInfo.landPageTitle) && Intrinsics.areEqual(this.backgroundColor, buttonInfo.backgroundColor);
    }

    public int hashCode() {
        String str = this.title;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.landPageTitle;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.backgroundColor;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ButtonInfo(title=");
        sb.append(this.title);
        sb.append(", landPageTitle=");
        sb.append(this.landPageTitle);
        sb.append(", backgroundColor=");
        sb.append(this.backgroundColor);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.title);
        parcel.writeString(this.landPageTitle);
        parcel.writeString(this.backgroundColor);
    }

    public final String getBackgroundColor() {
        return this.backgroundColor;
    }

    public final String getLandPageTitle() {
        return this.landPageTitle;
    }

    public final String getTitle() {
        return this.title;
    }

    public ButtonInfo() {
        this(null, null, null);
    }

    public ButtonInfo(Parcel parcel) {
        this(null, null, null);
        this.title = parcel.readString();
        this.landPageTitle = parcel.readString();
        this.backgroundColor = parcel.readString();
    }

    public ButtonInfo(String str, String str2, String str3) {
        this.title = str;
        this.landPageTitle = str2;
        this.backgroundColor = str3;
    }
}
