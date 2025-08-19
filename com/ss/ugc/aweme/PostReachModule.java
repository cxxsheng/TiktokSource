package com.ss.ugc.aweme;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class PostReachModule implements Serializable, Parcelable {
    public static final Parcelable.Creator<PostReachModule> CREATOR = new C445510HSg(PostReachModule.class);

    @SerializedName("bottom_tool_bar")
    public final BottomToolBar bottomToolBar;

    @SerializedName("cover_top_left_corner")
    public CoverTopLeftCorner coverTopLeftCorner;

    public final PostReachModule copy(CoverTopLeftCorner coverTopLeftCorner, BottomToolBar bottomToolBar) {
        return new PostReachModule(coverTopLeftCorner, bottomToolBar);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PostReachModule)) {
            return false;
        }
        PostReachModule postReachModule = (PostReachModule) obj;
        return Intrinsics.areEqual(this.coverTopLeftCorner, postReachModule.coverTopLeftCorner) && Intrinsics.areEqual(this.bottomToolBar, postReachModule.bottomToolBar);
    }

    public int hashCode() {
        CoverTopLeftCorner coverTopLeftCorner = this.coverTopLeftCorner;
        int iHashCode = (coverTopLeftCorner == null ? 0 : coverTopLeftCorner.hashCode()) * 31;
        BottomToolBar bottomToolBar = this.bottomToolBar;
        return iHashCode + (bottomToolBar != null ? bottomToolBar.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PostReachModule(coverTopLeftCorner=");
        sb.append(this.coverTopLeftCorner);
        sb.append(", bottomToolBar=");
        sb.append(this.bottomToolBar);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.coverTopLeftCorner, i);
        parcel.writeParcelable(this.bottomToolBar, i);
    }

    public final BottomToolBar getBottomToolBar() {
        return this.bottomToolBar;
    }

    public final CoverTopLeftCorner getCoverTopLeftCorner() {
        return this.coverTopLeftCorner;
    }

    public PostReachModule() {
        this(null, null);
    }

    public final void setCoverTopLeftCorner(CoverTopLeftCorner coverTopLeftCorner) {
        this.coverTopLeftCorner = coverTopLeftCorner;
    }

    public PostReachModule(Parcel parcel) {
        this(null, null);
        this.coverTopLeftCorner = (CoverTopLeftCorner) parcel.readParcelable(CoverTopLeftCorner.class.getClassLoader());
        this.bottomToolBar = (BottomToolBar) parcel.readParcelable(BottomToolBar.class.getClassLoader());
    }

    public PostReachModule(CoverTopLeftCorner coverTopLeftCorner, BottomToolBar bottomToolBar) {
        this.coverTopLeftCorner = coverTopLeftCorner;
        this.bottomToolBar = bottomToolBar;
    }
}
