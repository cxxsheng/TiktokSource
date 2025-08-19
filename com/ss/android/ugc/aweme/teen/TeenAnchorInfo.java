package com.ss.android.ugc.aweme.teen;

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
public final class TeenAnchorInfo implements Serializable, Parcelable {
    public static final Parcelable.Creator<TeenAnchorInfo> CREATOR = new C445510HSg(TeenAnchorInfo.class);

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final String extra;

    @SerializedName("icon")
    public final UrlModel icon;

    @SerializedName("id")
    public final String id;

    @SerializedName("open_url")
    public final String open_url;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String title;

    @SerializedName("title_tag")
    public final String titleTag;

    @SerializedName("type")
    public final Integer type;

    public final TeenAnchorInfo copy(String str, String str2, String str3, Integer num, String str4, String str5, UrlModel urlModel) {
        return new TeenAnchorInfo(str, str2, str3, num, str4, str5, urlModel);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TeenAnchorInfo)) {
            return false;
        }
        TeenAnchorInfo teenAnchorInfo = (TeenAnchorInfo) obj;
        return Intrinsics.areEqual(this.id, teenAnchorInfo.id) && Intrinsics.areEqual(this.titleTag, teenAnchorInfo.titleTag) && Intrinsics.areEqual(this.title, teenAnchorInfo.title) && Intrinsics.areEqual(this.type, teenAnchorInfo.type) && Intrinsics.areEqual(this.open_url, teenAnchorInfo.open_url) && Intrinsics.areEqual(this.extra, teenAnchorInfo.extra) && Intrinsics.areEqual(this.icon, teenAnchorInfo.icon);
    }

    public int hashCode() {
        String str = this.id;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.titleTag;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.title;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num = this.type;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        String str4 = this.open_url;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.extra;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        UrlModel urlModel = this.icon;
        return iHashCode6 + (urlModel != null ? urlModel.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TeenAnchorInfo(id=");
        sb.append(this.id);
        sb.append(", titleTag=");
        sb.append(this.titleTag);
        sb.append(", title=");
        sb.append(this.title);
        sb.append(", type=");
        sb.append(this.type);
        sb.append(", open_url=");
        sb.append(this.open_url);
        sb.append(", extra=");
        sb.append(this.extra);
        sb.append(", icon=");
        sb.append(this.icon);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.id);
        parcel.writeString(this.titleTag);
        parcel.writeString(this.title);
        if (this.type == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.type.intValue());
        }
        parcel.writeString(this.open_url);
        parcel.writeString(this.extra);
        parcel.writeParcelable(this.icon, i);
    }

    public final String getExtra() {
        return this.extra;
    }

    public final UrlModel getIcon() {
        return this.icon;
    }

    public final String getId() {
        return this.id;
    }

    public final String getOpen_url() {
        return this.open_url;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getTitleTag() {
        return this.titleTag;
    }

    public final Integer getType() {
        return this.type;
    }

    public TeenAnchorInfo() {
        this("", "", "", 0, "", "", null);
    }

    public TeenAnchorInfo(Parcel parcel) {
        Integer numValueOf;
        this("", "", "", 0, "", "", null);
        this.id = parcel.readString();
        this.titleTag = parcel.readString();
        this.title = parcel.readString();
        if (parcel.readByte() == 0) {
            numValueOf = null;
        } else {
            numValueOf = Integer.valueOf(parcel.readInt());
        }
        this.type = numValueOf;
        this.open_url = parcel.readString();
        this.extra = parcel.readString();
        this.icon = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
    }

    public TeenAnchorInfo(String str, String str2, String str3, Integer num, String str4, String str5, UrlModel urlModel) {
        this.id = str;
        this.titleTag = str2;
        this.title = str3;
        this.type = num;
        this.open_url = str4;
        this.extra = str5;
        this.icon = urlModel;
    }
}
