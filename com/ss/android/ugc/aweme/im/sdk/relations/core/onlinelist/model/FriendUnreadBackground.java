package com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class FriendUnreadBackground implements Serializable, Parcelable {
    public static final Parcelable.Creator<FriendUnreadBackground> CREATOR = new C445510HSg(FriendUnreadBackground.class);

    @SerializedName("cover")
    public final Cover cover;

    @SerializedName("item_id")
    public final String item_id;

    public final FriendUnreadBackground copy(String str, Cover cover) {
        return new FriendUnreadBackground(str, cover);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FriendUnreadBackground)) {
            return false;
        }
        FriendUnreadBackground friendUnreadBackground = (FriendUnreadBackground) obj;
        return Intrinsics.areEqual(this.item_id, friendUnreadBackground.item_id) && Intrinsics.areEqual(this.cover, friendUnreadBackground.cover);
    }

    public int hashCode() {
        String str = this.item_id;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Cover cover = this.cover;
        return iHashCode + (cover != null ? cover.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FriendUnreadBackground(item_id=");
        sb.append(this.item_id);
        sb.append(", cover=");
        sb.append(this.cover);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.item_id);
        parcel.writeParcelable(this.cover, i);
    }

    public final Cover getCover() {
        return this.cover;
    }

    public final String getItem_id() {
        return this.item_id;
    }

    public FriendUnreadBackground() {
        this(null, null);
    }

    public FriendUnreadBackground(Parcel parcel) {
        this(null, null);
        this.item_id = parcel.readString();
        this.cover = (Cover) parcel.readParcelable(Cover.class.getClassLoader());
    }

    public FriendUnreadBackground(String str, Cover cover) {
        this.item_id = str;
        this.cover = cover;
    }
}
