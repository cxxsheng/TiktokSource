package com.ss.android.ugc.aweme.teen;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class TeenHotSpot implements Serializable, Parcelable {
    public static final Parcelable.Creator<TeenHotSpot> CREATOR = new C445510HSg(TeenHotSpot.class);

    @SerializedName("cover")
    public final UrlModel coverUrlModel;

    @SerializedName("hot_id")
    public final String hotId;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String title;

    @SerializedName("video_count")
    public final int videoCount;

    @SerializedName("watch_count")
    public final long watchCount;

    public final TeenHotSpot copy(String str, String str2, long j, int i, UrlModel urlModel) {
        return new TeenHotSpot(str, str2, j, i, urlModel);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TeenHotSpot)) {
            return false;
        }
        TeenHotSpot teenHotSpot = (TeenHotSpot) obj;
        return Intrinsics.areEqual(this.hotId, teenHotSpot.hotId) && Intrinsics.areEqual(this.title, teenHotSpot.title) && this.watchCount == teenHotSpot.watchCount && this.videoCount == teenHotSpot.videoCount && Intrinsics.areEqual(this.coverUrlModel, teenHotSpot.coverUrlModel);
    }

    public int hashCode() {
        String str = this.hotId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.title;
        int iHashCode2 = str2 == null ? 0 : str2.hashCode();
        long j = this.watchCount;
        int i = (((((iHashCode + iHashCode2) * 31) + ((int) (j ^ (j >>> 32)))) * 31) + this.videoCount) * 31;
        UrlModel urlModel = this.coverUrlModel;
        return i + (urlModel != null ? urlModel.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TeenHotSpot(hotId=");
        sb.append(this.hotId);
        sb.append(", title=");
        sb.append(this.title);
        sb.append(", watchCount=");
        sb.append(this.watchCount);
        sb.append(", videoCount=");
        sb.append(this.videoCount);
        sb.append(", coverUrlModel=");
        sb.append(this.coverUrlModel);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.hotId);
        parcel.writeString(this.title);
        parcel.writeLong(this.watchCount);
        parcel.writeInt(this.videoCount);
        parcel.writeParcelable(this.coverUrlModel, i);
    }

    public final UrlModel getCoverUrlModel() {
        return this.coverUrlModel;
    }

    public final String getHotId() {
        return this.hotId;
    }

    public final String getTitle() {
        return this.title;
    }

    public final int getVideoCount() {
        return this.videoCount;
    }

    public final long getWatchCount() {
        return this.watchCount;
    }

    public TeenHotSpot() {
        this("", "", 0L, 0, null);
    }

    public TeenHotSpot(Parcel parcel) {
        this("", "", 0L, 0, null);
        this.hotId = parcel.readString();
        this.title = parcel.readString();
        this.watchCount = parcel.readLong();
        this.videoCount = parcel.readInt();
        this.coverUrlModel = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
    }

    public TeenHotSpot(String str, String str2, long j, int i, UrlModel urlModel) {
        this.hotId = str;
        this.title = str2;
        this.watchCount = j;
        this.videoCount = i;
        this.coverUrlModel = urlModel;
    }
}
