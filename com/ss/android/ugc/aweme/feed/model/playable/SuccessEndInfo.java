package com.ss.android.ugc.aweme.feed.model.playable;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class SuccessEndInfo implements Serializable, Parcelable {
    public static final Parcelable.Creator<SuccessEndInfo> CREATOR = new C445510HSg(SuccessEndInfo.class);

    @SerializedName("background_color")
    public final String backgroundColor;

    public final SuccessEndInfo copy(String str) {
        return new SuccessEndInfo(str);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof SuccessEndInfo) && Intrinsics.areEqual(this.backgroundColor, ((SuccessEndInfo) obj).backgroundColor);
    }

    public int hashCode() {
        String str = this.backgroundColor;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SuccessEndInfo(backgroundColor=");
        sb.append(this.backgroundColor);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.backgroundColor);
    }

    public final String getBackgroundColor() {
        return this.backgroundColor;
    }

    public SuccessEndInfo() {
        this((String) null);
    }

    public SuccessEndInfo(String str) {
        this.backgroundColor = str;
    }

    public SuccessEndInfo(Parcel parcel) {
        this((String) null);
        this.backgroundColor = parcel.readString();
    }
}
