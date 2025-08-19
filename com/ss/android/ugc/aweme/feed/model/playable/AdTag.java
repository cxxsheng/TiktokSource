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
public final class AdTag implements Serializable, Parcelable {
    public static final Parcelable.Creator<AdTag> CREATOR = new C445510HSg(AdTag.class);

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String title;

    public final AdTag copy(String str) {
        return new AdTag(str);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof AdTag) && Intrinsics.areEqual(this.title, ((AdTag) obj).title);
    }

    public int hashCode() {
        String str = this.title;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AdTag(title=");
        sb.append(this.title);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.title);
    }

    public final String getTitle() {
        return this.title;
    }

    public AdTag() {
        this((String) null);
    }

    public AdTag(String str) {
        this.title = str;
    }

    public AdTag(Parcel parcel) {
        this((String) null);
        this.title = parcel.readString();
    }
}
