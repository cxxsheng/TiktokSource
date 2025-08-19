package com.ss.android.ugc.aweme.teen;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class TeenBottomBar implements Serializable, Parcelable {
    public static final Parcelable.Creator<TeenBottomBar> CREATOR = new C445510HSg(TeenBottomBar.class);

    @SerializedName("bar_type")
    public final int barType;

    @SerializedName("color")
    public final String color;

    @SerializedName(MiPushMessage.KEY_DESC)
    public final String description;

    @SerializedName("end_icon")
    public final BottomBarImage endIcon;

    @SerializedName("icon")
    public final BottomBarImage icon;

    @SerializedName("image")
    public final BottomBarImage image;

    @SerializedName("schema")
    public final String schema;

    @SerializedName("support_min_version_code")
    public final long supportMinVersionCode;

    @SerializedName("symbol")
    public final String symbol;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String title;

    public final TeenBottomBar copy(int i, BottomBarImage bottomBarImage, BottomBarImage bottomBarImage2, BottomBarImage bottomBarImage3, String str, String str2, String str3, String str4, String str5, long j) {
        return new TeenBottomBar(i, bottomBarImage, bottomBarImage2, bottomBarImage3, str, str2, str3, str4, str5, j);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TeenBottomBar)) {
            return false;
        }
        TeenBottomBar teenBottomBar = (TeenBottomBar) obj;
        return this.barType == teenBottomBar.barType && Intrinsics.areEqual(this.icon, teenBottomBar.icon) && Intrinsics.areEqual(this.image, teenBottomBar.image) && Intrinsics.areEqual(this.endIcon, teenBottomBar.endIcon) && Intrinsics.areEqual(this.title, teenBottomBar.title) && Intrinsics.areEqual(this.symbol, teenBottomBar.symbol) && Intrinsics.areEqual(this.description, teenBottomBar.description) && Intrinsics.areEqual(this.schema, teenBottomBar.schema) && Intrinsics.areEqual(this.color, teenBottomBar.color) && this.supportMinVersionCode == teenBottomBar.supportMinVersionCode;
    }

    public int hashCode() {
        int i = this.barType * 31;
        BottomBarImage bottomBarImage = this.icon;
        int iHashCode = (i + (bottomBarImage == null ? 0 : bottomBarImage.hashCode())) * 31;
        BottomBarImage bottomBarImage2 = this.image;
        int iHashCode2 = (iHashCode + (bottomBarImage2 == null ? 0 : bottomBarImage2.hashCode())) * 31;
        BottomBarImage bottomBarImage3 = this.endIcon;
        int iHashCode3 = (iHashCode2 + (bottomBarImage3 == null ? 0 : bottomBarImage3.hashCode())) * 31;
        String str = this.title;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.symbol;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.description;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.schema;
        int iHashCode7 = (iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.color;
        int iHashCode8 = (iHashCode7 + (str5 != null ? str5.hashCode() : 0)) * 31;
        long j = this.supportMinVersionCode;
        return iHashCode8 + ((int) (j ^ (j >>> 32)));
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TeenBottomBar(barType=");
        sb.append(this.barType);
        sb.append(", icon=");
        sb.append(this.icon);
        sb.append(", image=");
        sb.append(this.image);
        sb.append(", endIcon=");
        sb.append(this.endIcon);
        sb.append(", title=");
        sb.append(this.title);
        sb.append(", symbol=");
        sb.append(this.symbol);
        sb.append(", description=");
        sb.append(this.description);
        sb.append(", schema=");
        sb.append(this.schema);
        sb.append(", color=");
        sb.append(this.color);
        sb.append(", supportMinVersionCode=");
        sb.append(this.supportMinVersionCode);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.barType);
        parcel.writeParcelable(this.icon, i);
        parcel.writeParcelable(this.image, i);
        parcel.writeParcelable(this.endIcon, i);
        parcel.writeString(this.title);
        parcel.writeString(this.symbol);
        parcel.writeString(this.description);
        parcel.writeString(this.schema);
        parcel.writeString(this.color);
        parcel.writeLong(this.supportMinVersionCode);
    }

    public final int getBarType() {
        return this.barType;
    }

    public final String getColor() {
        return this.color;
    }

    public final String getDescription() {
        return this.description;
    }

    public final BottomBarImage getEndIcon() {
        return this.endIcon;
    }

    public final BottomBarImage getIcon() {
        return this.icon;
    }

    public final BottomBarImage getImage() {
        return this.image;
    }

    public final String getSchema() {
        return this.schema;
    }

    public final long getSupportMinVersionCode() {
        return this.supportMinVersionCode;
    }

    public final String getSymbol() {
        return this.symbol;
    }

    public final String getTitle() {
        return this.title;
    }

    public TeenBottomBar() {
        this(0, null, null, null, "", "·", "", "", "#E6FFFFFF", Long.MAX_VALUE);
    }

    public TeenBottomBar(Parcel parcel) {
        this(0, null, null, null, "", "·", "", "", "#E6FFFFFF", Long.MAX_VALUE);
        this.barType = parcel.readInt();
        this.icon = (BottomBarImage) parcel.readParcelable(BottomBarImage.class.getClassLoader());
        this.image = (BottomBarImage) parcel.readParcelable(BottomBarImage.class.getClassLoader());
        this.endIcon = (BottomBarImage) parcel.readParcelable(BottomBarImage.class.getClassLoader());
        this.title = parcel.readString();
        this.symbol = parcel.readString();
        this.description = parcel.readString();
        this.schema = parcel.readString();
        this.color = parcel.readString();
        this.supportMinVersionCode = parcel.readLong();
    }

    public TeenBottomBar(int i, BottomBarImage bottomBarImage, BottomBarImage bottomBarImage2, BottomBarImage bottomBarImage3, String str, String str2, String str3, String str4, String str5, long j) {
        this.barType = i;
        this.icon = bottomBarImage;
        this.image = bottomBarImage2;
        this.endIcon = bottomBarImage3;
        this.title = str;
        this.symbol = str2;
        this.description = str3;
        this.schema = str4;
        this.color = str5;
        this.supportMinVersionCode = j;
    }
}
