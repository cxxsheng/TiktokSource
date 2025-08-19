package com.ss.android.ugc.aweme.feed.model.playlet;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class FeedAdPlayletExtraInfo implements Serializable, Parcelable {
    public static final Parcelable.Creator<FeedAdPlayletExtraInfo> CREATOR = new C445510HSg(FeedAdPlayletExtraInfo.class);
    public String nextAid;
    public Long nextEpisodeRank;
    public String prevAid;
    public Long prevEpisodeRank;
    public String seriesId;

    public final FeedAdPlayletExtraInfo copy(String str, String str2, String str3, Long l, Long l2) {
        return new FeedAdPlayletExtraInfo(str, str2, str3, l, l2);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FeedAdPlayletExtraInfo)) {
            return false;
        }
        FeedAdPlayletExtraInfo feedAdPlayletExtraInfo = (FeedAdPlayletExtraInfo) obj;
        return Intrinsics.areEqual(this.seriesId, feedAdPlayletExtraInfo.seriesId) && Intrinsics.areEqual(this.prevAid, feedAdPlayletExtraInfo.prevAid) && Intrinsics.areEqual(this.nextAid, feedAdPlayletExtraInfo.nextAid) && Intrinsics.areEqual(this.prevEpisodeRank, feedAdPlayletExtraInfo.prevEpisodeRank) && Intrinsics.areEqual(this.nextEpisodeRank, feedAdPlayletExtraInfo.nextEpisodeRank);
    }

    public int hashCode() {
        String str = this.seriesId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.prevAid;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.nextAid;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Long l = this.prevEpisodeRank;
        int iHashCode4 = (iHashCode3 + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.nextEpisodeRank;
        return iHashCode4 + (l2 != null ? l2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FeedAdPlayletExtraInfo(seriesId=");
        sb.append(this.seriesId);
        sb.append(", prevAid=");
        sb.append(this.prevAid);
        sb.append(", nextAid=");
        sb.append(this.nextAid);
        sb.append(", prevEpisodeRank=");
        sb.append(this.prevEpisodeRank);
        sb.append(", nextEpisodeRank=");
        sb.append(this.nextEpisodeRank);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.seriesId);
        parcel.writeString(this.prevAid);
        parcel.writeString(this.nextAid);
        if (this.prevEpisodeRank == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeLong(this.prevEpisodeRank.longValue());
        }
        if (this.nextEpisodeRank == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeLong(this.nextEpisodeRank.longValue());
        }
    }

    public final String getNextAid() {
        return this.nextAid;
    }

    public final Long getNextEpisodeRank() {
        return this.nextEpisodeRank;
    }

    public final String getPrevAid() {
        return this.prevAid;
    }

    public final Long getPrevEpisodeRank() {
        return this.prevEpisodeRank;
    }

    public final String getSeriesId() {
        return this.seriesId;
    }

    public FeedAdPlayletExtraInfo() {
        this(null, null, null, null, null);
    }

    public final void setNextAid(String str) {
        this.nextAid = str;
    }

    public final void setNextEpisodeRank(Long l) {
        this.nextEpisodeRank = l;
    }

    public final void setPrevAid(String str) {
        this.prevAid = str;
    }

    public final void setPrevEpisodeRank(Long l) {
        this.prevEpisodeRank = l;
    }

    public final void setSeriesId(String str) {
        this.seriesId = str;
    }

    public FeedAdPlayletExtraInfo(Parcel parcel) {
        this(null, null, null, null, null);
        this.seriesId = parcel.readString();
        this.prevAid = parcel.readString();
        this.nextAid = parcel.readString();
        if (parcel.readByte() == 0) {
            this.prevEpisodeRank = null;
        } else {
            this.prevEpisodeRank = Long.valueOf(parcel.readLong());
        }
        if (parcel.readByte() == 0) {
            this.nextEpisodeRank = null;
        } else {
            this.nextEpisodeRank = Long.valueOf(parcel.readLong());
        }
    }

    public FeedAdPlayletExtraInfo(String str, String str2, String str3, Long l, Long l2) {
        this.seriesId = str;
        this.prevAid = str2;
        this.nextAid = str3;
        this.prevEpisodeRank = l;
        this.nextEpisodeRank = l2;
    }
}
