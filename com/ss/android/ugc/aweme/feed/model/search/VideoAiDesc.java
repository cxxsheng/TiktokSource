package com.ss.android.ugc.aweme.feed.model.search;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class VideoAiDesc implements Serializable, Parcelable {
    public static final Parcelable.Creator<VideoAiDesc> CREATOR = new C445510HSg(VideoAiDesc.class);

    @SerializedName("desc")
    public final String desc;

    @SerializedName("prefix")
    public final BasicPrefixStruct prefix;

    @SerializedName("source")
    public final String source;

    public final VideoAiDesc copy(String str, String str2, BasicPrefixStruct basicPrefixStruct) {
        return new VideoAiDesc(str, str2, basicPrefixStruct);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VideoAiDesc)) {
            return false;
        }
        VideoAiDesc videoAiDesc = (VideoAiDesc) obj;
        return Intrinsics.areEqual(this.desc, videoAiDesc.desc) && Intrinsics.areEqual(this.source, videoAiDesc.source) && Intrinsics.areEqual(this.prefix, videoAiDesc.prefix);
    }

    public int hashCode() {
        String str = this.desc;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.source;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        BasicPrefixStruct basicPrefixStruct = this.prefix;
        return iHashCode2 + (basicPrefixStruct != null ? basicPrefixStruct.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VideoAiDesc(desc=");
        sb.append(this.desc);
        sb.append(", source=");
        sb.append(this.source);
        sb.append(", prefix=");
        sb.append(this.prefix);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.desc);
        parcel.writeString(this.source);
        parcel.writeParcelable(this.prefix, i);
    }

    public final String getDesc() {
        return this.desc;
    }

    public final BasicPrefixStruct getPrefix() {
        return this.prefix;
    }

    public final String getSource() {
        return this.source;
    }

    public VideoAiDesc() {
        this(null, null, null);
    }

    public VideoAiDesc(Parcel parcel) {
        this(null, null, null);
        this.desc = parcel.readString();
        this.source = parcel.readString();
        this.prefix = (BasicPrefixStruct) parcel.readParcelable(BasicPrefixStruct.class.getClassLoader());
    }

    public VideoAiDesc(String str, String str2, BasicPrefixStruct basicPrefixStruct) {
        this.desc = str;
        this.source = str2;
        this.prefix = basicPrefixStruct;
    }
}
