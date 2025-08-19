package com.ss.ugc.aweme;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class HintBar implements Serializable, Parcelable {
    public static final Parcelable.Creator<HintBar> CREATOR = new C445510HSg(HintBar.class);

    @SerializedName("remind_type")
    public final String remindType;

    @SerializedName("text")
    public final String text;

    @SerializedName("url")
    public final String url;

    public final HintBar copy(String str, String str2, String str3) {
        return new HintBar(str, str2, str3);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HintBar)) {
            return false;
        }
        HintBar hintBar = (HintBar) obj;
        return Intrinsics.areEqual(this.text, hintBar.text) && Intrinsics.areEqual(this.url, hintBar.url) && Intrinsics.areEqual(this.remindType, hintBar.remindType);
    }

    public int hashCode() {
        String str = this.text;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.url;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.remindType;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HintBar(text=");
        sb.append(this.text);
        sb.append(", url=");
        sb.append(this.url);
        sb.append(", remindType=");
        sb.append(this.remindType);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.text);
        parcel.writeString(this.url);
        parcel.writeString(this.remindType);
    }

    public final String getRemindType() {
        return this.remindType;
    }

    public final String getText() {
        return this.text;
    }

    public final String getUrl() {
        return this.url;
    }

    public HintBar() {
        this(null, null, null);
    }

    public HintBar(Parcel parcel) {
        this(null, null, null);
        this.text = parcel.readString();
        this.url = parcel.readString();
        this.remindType = parcel.readString();
    }

    public HintBar(String str, String str2, String str3) {
        this.text = str;
        this.url = str2;
        this.remindType = str3;
    }
}
