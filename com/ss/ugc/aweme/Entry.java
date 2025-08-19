package com.ss.ugc.aweme;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class Entry implements Serializable, Parcelable {
    public static final Parcelable.Creator<Entry> CREATOR = new C445510HSg(Entry.class);

    @SerializedName("badge")
    public Badge badge;

    @SerializedName("extra_param")
    public String extraParam;

    @SerializedName("icon_dark")
    public UrlModel iconDark;

    @SerializedName("icon_light")
    public UrlModel iconLight;

    @SerializedName("id")
    public Integer id;

    @SerializedName("mob_param")
    public String mobParam;

    @SerializedName("schema")
    public String scheme;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title;

    public final Entry copy(UrlModel urlModel, UrlModel urlModel2, String str, Integer num, String str2, Badge badge, String str3, String str4) {
        return new Entry(urlModel, urlModel2, str, num, str2, badge, str3, str4);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Entry)) {
            return false;
        }
        Entry entry = (Entry) obj;
        return Intrinsics.areEqual(this.iconLight, entry.iconLight) && Intrinsics.areEqual(this.iconDark, entry.iconDark) && Intrinsics.areEqual(this.title, entry.title) && Intrinsics.areEqual(this.id, entry.id) && Intrinsics.areEqual(this.scheme, entry.scheme) && Intrinsics.areEqual(this.badge, entry.badge) && Intrinsics.areEqual(this.extraParam, entry.extraParam) && Intrinsics.areEqual(this.mobParam, entry.mobParam);
    }

    public int hashCode() {
        UrlModel urlModel = this.iconLight;
        int iHashCode = (urlModel == null ? 0 : urlModel.hashCode()) * 31;
        UrlModel urlModel2 = this.iconDark;
        int iHashCode2 = (iHashCode + (urlModel2 == null ? 0 : urlModel2.hashCode())) * 31;
        String str = this.title;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.id;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.scheme;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Badge badge = this.badge;
        int iHashCode6 = (iHashCode5 + (badge == null ? 0 : badge.hashCode())) * 31;
        String str3 = this.extraParam;
        int iHashCode7 = (iHashCode6 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.mobParam;
        return iHashCode7 + (str4 != null ? str4.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Entry(iconLight=");
        sb.append(this.iconLight);
        sb.append(", iconDark=");
        sb.append(this.iconDark);
        sb.append(", title=");
        sb.append(this.title);
        sb.append(", id=");
        sb.append(this.id);
        sb.append(", scheme=");
        sb.append(this.scheme);
        sb.append(", badge=");
        sb.append(this.badge);
        sb.append(", extraParam=");
        sb.append(this.extraParam);
        sb.append(", mobParam=");
        sb.append(this.mobParam);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.iconLight, i);
        parcel.writeParcelable(this.iconDark, i);
        parcel.writeString(this.title);
        if (this.id == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.id.intValue());
        }
        parcel.writeString(this.scheme);
        parcel.writeParcelable(this.badge, i);
        parcel.writeString(this.extraParam);
        parcel.writeString(this.mobParam);
    }

    public final Badge getBadge() {
        return this.badge;
    }

    public final String getExtraParam() {
        return this.extraParam;
    }

    public final UrlModel getIconDark() {
        return this.iconDark;
    }

    public final UrlModel getIconLight() {
        return this.iconLight;
    }

    public final Integer getId() {
        return this.id;
    }

    public final String getMobParam() {
        return this.mobParam;
    }

    public final String getScheme() {
        return this.scheme;
    }

    public final String getTitle() {
        return this.title;
    }

    public Entry() {
        this(null, null, null, null, null, null, null, null);
    }

    public final void setBadge(Badge badge) {
        this.badge = badge;
    }

    public final void setExtraParam(String str) {
        this.extraParam = str;
    }

    public final void setIconDark(UrlModel urlModel) {
        this.iconDark = urlModel;
    }

    public final void setIconLight(UrlModel urlModel) {
        this.iconLight = urlModel;
    }

    public final void setId(Integer num) {
        this.id = num;
    }

    public final void setMobParam(String str) {
        this.mobParam = str;
    }

    public final void setScheme(String str) {
        this.scheme = str;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    public Entry(Parcel parcel) {
        Integer numValueOf;
        this(null, null, null, null, null, null, null, null);
        this.iconLight = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.iconDark = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.title = parcel.readString();
        if (parcel.readByte() == 0) {
            numValueOf = null;
        } else {
            numValueOf = Integer.valueOf(parcel.readInt());
        }
        this.id = numValueOf;
        this.scheme = parcel.readString();
        this.badge = (Badge) parcel.readParcelable(Badge.class.getClassLoader());
        this.extraParam = parcel.readString();
        this.mobParam = parcel.readString();
    }

    public Entry(UrlModel urlModel, UrlModel urlModel2, String str, Integer num, String str2, Badge badge, String str3, String str4) {
        this.iconLight = urlModel;
        this.iconDark = urlModel2;
        this.title = str;
        this.id = num;
        this.scheme = str2;
        this.badge = badge;
        this.extraParam = str3;
        this.mobParam = str4;
    }
}
