package com.ss.android.ugc.aweme.feed.model.search;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class VideoNoteItem implements Serializable, Parcelable {
    public static final Parcelable.Creator<VideoNoteItem> CREATOR = new C445510HSg(VideoNoteItem.class);

    @SerializedName("desc")
    public final String desc;

    @SerializedName("desc_for_search")
    public final String descForSearch;

    @SerializedName("end_time")
    public final Long endTime;

    @SerializedName("timestamp")
    public final Long timestamp;

    public final VideoNoteItem copy(Long l, Long l2, String str, String str2) {
        return new VideoNoteItem(l, l2, str, str2);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VideoNoteItem)) {
            return false;
        }
        VideoNoteItem videoNoteItem = (VideoNoteItem) obj;
        return Intrinsics.areEqual(this.timestamp, videoNoteItem.timestamp) && Intrinsics.areEqual(this.endTime, videoNoteItem.endTime) && Intrinsics.areEqual(this.desc, videoNoteItem.desc) && Intrinsics.areEqual(this.descForSearch, videoNoteItem.descForSearch);
    }

    public int hashCode() {
        Long l = this.timestamp;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        Long l2 = this.endTime;
        int iHashCode2 = (iHashCode + (l2 == null ? 0 : l2.hashCode())) * 31;
        String str = this.desc;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.descForSearch;
        return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VideoNoteItem(timestamp=");
        sb.append(this.timestamp);
        sb.append(", endTime=");
        sb.append(this.endTime);
        sb.append(", desc=");
        sb.append(this.desc);
        sb.append(", descForSearch=");
        sb.append(this.descForSearch);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        if (this.timestamp == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeLong(this.timestamp.longValue());
        }
        if (this.endTime == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeLong(this.endTime.longValue());
        }
        parcel.writeString(this.desc);
        parcel.writeString(this.descForSearch);
    }

    public final String getDesc() {
        return this.desc;
    }

    public final String getDescForSearch() {
        return this.descForSearch;
    }

    public final Long getEndTime() {
        return this.endTime;
    }

    public final Long getTimestamp() {
        return this.timestamp;
    }

    public VideoNoteItem() {
        this(null, null, null, null);
    }

    public VideoNoteItem(Parcel parcel) {
        this(null, null, null, null);
        if (parcel.readByte() == 0) {
            this.timestamp = null;
        } else {
            this.timestamp = Long.valueOf(parcel.readLong());
        }
        if (parcel.readByte() == 0) {
            this.endTime = null;
        } else {
            this.endTime = Long.valueOf(parcel.readLong());
        }
        this.desc = parcel.readString();
        this.descForSearch = parcel.readString();
    }

    public VideoNoteItem(Long l, Long l2, String str, String str2) {
        this.timestamp = l;
        this.endTime = l2;
        this.desc = str;
        this.descForSearch = str2;
    }
}
