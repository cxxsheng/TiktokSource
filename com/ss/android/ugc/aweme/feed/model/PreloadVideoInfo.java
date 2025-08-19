package com.ss.android.ugc.aweme.feed.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class PreloadVideoInfo implements Parcelable {
    public static final Parcelable.Creator<PreloadVideoInfo> CREATOR = new C445510HSg(PreloadVideoInfo.class);

    @SerializedName("src")
    public final String src;

    @SerializedName("videoId")
    public final String videoId;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PreloadVideoInfo)) {
            return false;
        }
        PreloadVideoInfo preloadVideoInfo = (PreloadVideoInfo) obj;
        return Intrinsics.areEqual(this.videoId, preloadVideoInfo.videoId) && Intrinsics.areEqual(this.src, preloadVideoInfo.src);
    }

    public final int hashCode() {
        String str = this.videoId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.src;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PreloadVideoInfo(videoId=");
        sb.append(this.videoId);
        sb.append(", src=");
        sb.append(this.src);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.videoId);
        parcel.writeString(this.src);
    }

    public final String LIZ() {
        return this.src;
    }

    public final String LIZIZ() {
        return this.videoId;
    }

    public PreloadVideoInfo() {
        this(null, null);
    }

    public PreloadVideoInfo(Parcel parcel) {
        this(null, null);
        this.videoId = parcel.readString();
        this.src = parcel.readString();
    }

    public PreloadVideoInfo(String str, String str2) {
        this.videoId = str;
        this.src = str2;
    }
}
