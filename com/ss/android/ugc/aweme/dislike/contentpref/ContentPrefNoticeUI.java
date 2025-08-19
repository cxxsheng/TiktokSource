package com.ss.android.ugc.aweme.dislike.contentpref;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class ContentPrefNoticeUI implements Parcelable {
    public static final Parcelable.Creator<ContentPrefNoticeUI> CREATOR = new C445510HSg(ContentPrefNoticeUI.class);

    @SerializedName("icon_url")
    public final String a;

    @SerializedName("main_title")
    public final String b;

    @SerializedName("button_title")
    public final String c;

    @SerializedName("button_schema")
    public final String d;

    @SerializedName("show_duration")
    public final int e;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ContentPrefNoticeUI)) {
            return false;
        }
        ContentPrefNoticeUI contentPrefNoticeUI = (ContentPrefNoticeUI) obj;
        return Intrinsics.areEqual(this.a, contentPrefNoticeUI.a) && Intrinsics.areEqual(this.b, contentPrefNoticeUI.b) && Intrinsics.areEqual(this.c, contentPrefNoticeUI.c) && Intrinsics.areEqual(this.d, contentPrefNoticeUI.d) && this.e == contentPrefNoticeUI.e;
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.c;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.d;
        return ((iHashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31) + this.e;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ContentPrefNoticeUI(iconUrl=");
        sb.append(this.a);
        sb.append(", mainTitle=");
        sb.append(this.b);
        sb.append(", buttonTitle=");
        sb.append(this.c);
        sb.append(", buttonScheme=");
        sb.append(this.d);
        sb.append(", showDuration=");
        sb.append(this.e);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.a);
        parcel.writeString(this.b);
        parcel.writeString(this.c);
        parcel.writeString(this.d);
        parcel.writeInt(this.e);
    }

    public ContentPrefNoticeUI() {
        this(null, null, null, null, 5);
    }

    public ContentPrefNoticeUI(Parcel parcel) {
        this(null, null, null, null, 5);
        this.a = parcel.readString();
        this.b = parcel.readString();
        this.c = parcel.readString();
        this.d = parcel.readString();
        this.e = parcel.readInt();
    }

    public ContentPrefNoticeUI(String str, String str2, String str3, String str4, int i) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = i;
    }
}
