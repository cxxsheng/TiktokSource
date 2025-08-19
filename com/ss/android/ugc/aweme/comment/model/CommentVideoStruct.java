package com.ss.android.ugc.aweme.comment.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class CommentVideoStruct implements Serializable, Parcelable {
    public static final Parcelable.Creator<CommentVideoStruct> CREATOR = new C445510HSg(CommentVideoStruct.class);

    @SerializedName("alias_aweme")
    public Aweme aliasAweme;

    @SerializedName("video_type")
    public int videoType;

    public final CommentVideoStruct copy(int i, Aweme aweme) {
        return new CommentVideoStruct(i, aweme);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CommentVideoStruct)) {
            return false;
        }
        CommentVideoStruct commentVideoStruct = (CommentVideoStruct) obj;
        return this.videoType == commentVideoStruct.videoType && Intrinsics.areEqual(this.aliasAweme, commentVideoStruct.aliasAweme);
    }

    public int hashCode() {
        int i = this.videoType * 31;
        Aweme aweme = this.aliasAweme;
        return i + (aweme == null ? 0 : aweme.hashCode());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommentVideoStruct(videoType=");
        sb.append(this.videoType);
        sb.append(", aliasAweme=");
        sb.append(this.aliasAweme);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.videoType);
        parcel.writeParcelable(this.aliasAweme, i);
    }

    public final Aweme getAliasAweme() {
        return this.aliasAweme;
    }

    public final int getVideoType() {
        return this.videoType;
    }

    public CommentVideoStruct() {
        this(0, null);
    }

    public final void setAliasAweme(Aweme aweme) {
        this.aliasAweme = aweme;
    }

    public final void setVideoType(int i) {
        this.videoType = i;
    }

    public CommentVideoStruct(int i) {
        this(i, null);
    }

    public CommentVideoStruct(Parcel parcel) {
        this(0, null);
        this.videoType = parcel.readInt();
        this.aliasAweme = (Aweme) parcel.readParcelable(Aweme.class.getClassLoader());
    }

    public CommentVideoStruct(int i, Aweme aweme) {
        this.videoType = i;
        this.aliasAweme = aweme;
    }
}
