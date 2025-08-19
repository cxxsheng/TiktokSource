package com.ss.android.ugc.aweme.emoji.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class GifSmallEmojiInfo implements Parcelable {
    public static final Parcelable.Creator<GifSmallEmojiInfo> CREATOR = new C445510HSg(GifSmallEmojiInfo.class);

    @SerializedName("url")
    public final String a;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof GifSmallEmojiInfo) && Intrinsics.areEqual(this.a, ((GifSmallEmojiInfo) obj).a);
    }

    public final int hashCode() {
        String str = this.a;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GifSmallEmojiInfo(url=");
        sb.append(this.a);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.a);
    }

    public final String LIZ() {
        return this.a;
    }

    public GifSmallEmojiInfo() {
        this((String) null);
    }

    public GifSmallEmojiInfo(String str) {
        this.a = str;
    }

    public GifSmallEmojiInfo(Parcel parcel) {
        this((String) null);
        this.a = parcel.readString();
    }
}
