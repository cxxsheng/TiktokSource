package com.ss.ugc.aweme;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.share.command.UrlStruct;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class SubTitleInfoStruct implements Serializable, Parcelable {
    public static final Parcelable.Creator<SubTitleInfoStruct> CREATOR = new C445510HSg(SubTitleInfoStruct.class);

    @SerializedName("first_icon")
    public final UrlStruct firstIcon;

    @SerializedName("first_tag")
    public final String firstTag;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String title;

    public final SubTitleInfoStruct copy(UrlStruct urlStruct, String str, String str2) {
        return new SubTitleInfoStruct(urlStruct, str, str2);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SubTitleInfoStruct)) {
            return false;
        }
        SubTitleInfoStruct subTitleInfoStruct = (SubTitleInfoStruct) obj;
        return Intrinsics.areEqual(this.firstIcon, subTitleInfoStruct.firstIcon) && Intrinsics.areEqual(this.firstTag, subTitleInfoStruct.firstTag) && Intrinsics.areEqual(this.title, subTitleInfoStruct.title);
    }

    public int hashCode() {
        UrlStruct urlStruct = this.firstIcon;
        int iHashCode = (urlStruct == null ? 0 : urlStruct.hashCode()) * 31;
        String str = this.firstTag;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.title;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SubTitleInfoStruct(firstIcon=");
        sb.append(this.firstIcon);
        sb.append(", firstTag=");
        sb.append(this.firstTag);
        sb.append(", title=");
        sb.append(this.title);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.firstIcon, i);
        parcel.writeString(this.firstTag);
        parcel.writeString(this.title);
    }

    public final UrlStruct getFirstIcon() {
        return this.firstIcon;
    }

    public final String getFirstTag() {
        return this.firstTag;
    }

    public final String getTitle() {
        return this.title;
    }

    public SubTitleInfoStruct() {
        this(null, null, null);
    }

    public SubTitleInfoStruct(Parcel parcel) {
        this(null, null, null);
        this.firstIcon = (UrlStruct) parcel.readParcelable(UrlStruct.class.getClassLoader());
        this.firstTag = parcel.readString();
        this.title = parcel.readString();
    }

    public SubTitleInfoStruct(UrlStruct urlStruct, String str, String str2) {
        this.firstIcon = urlStruct;
        this.firstTag = str;
        this.title = str2;
    }
}
