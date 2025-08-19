package com.ss.android.ugc.aweme.im.sdk.videofileplay.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.im.sdk.videofileplay.model.VideoReqInfoItem;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class VideoReqInfoItem implements Parcelable {
    public static final Parcelable.Creator<VideoReqInfoItem> CREATOR = new Parcelable.Creator<VideoReqInfoItem>() { // from class: X.0cWk
        @Override // android.os.Parcelable.Creator
        public final VideoReqInfoItem[] newArray(int i) {
            return new VideoReqInfoItem[i];
        }

        @Override // android.os.Parcelable.Creator
        public final VideoReqInfoItem createFromParcel(Parcel parcel) {
            Long lValueOf;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            if (parcel.readInt() == 0) {
                lValueOf = null;
            } else {
                lValueOf = Long.valueOf(parcel.readLong());
            }
            return new VideoReqInfoItem(lValueOf, parcel.readString(), parcel.readInt());
        }
    };

    @SerializedName("item_id")
    public Long a;

    @SerializedName("tos_key")
    public String b;

    @SerializedName("type")
    public int c;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VideoReqInfoItem)) {
            return false;
        }
        VideoReqInfoItem videoReqInfoItem = (VideoReqInfoItem) obj;
        return Intrinsics.areEqual(this.a, videoReqInfoItem.a) && Intrinsics.areEqual(this.b, videoReqInfoItem.b) && this.c == videoReqInfoItem.c;
    }

    public final int hashCode() {
        Long l = this.a;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        String str = this.b;
        return ((iHashCode + (str != null ? str.hashCode() : 0)) * 31) + this.c;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VideoReqInfoItem(itemId=");
        sb.append(this.a);
        sb.append(", tosKey=");
        sb.append(this.b);
        sb.append(", type=");
        sb.append(this.c);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        Long l = this.a;
        if (l == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeLong(l.longValue());
        }
        dest.writeString(this.b);
        dest.writeInt(this.c);
    }

    public VideoReqInfoItem() {
        this(null, null, 2);
    }

    public VideoReqInfoItem(Long l, String str, int i) {
        this.a = l;
        this.b = str;
        this.c = i;
    }
}
