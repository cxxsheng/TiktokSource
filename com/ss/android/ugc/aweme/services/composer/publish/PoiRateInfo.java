package com.ss.android.ugc.aweme.services.composer.publish;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public class PoiRateInfo implements Parcelable, Serializable {
    public static final Parcelable.Creator<PoiRateInfo> CREATOR = new Creator();

    @SerializedName("disable_sync")
    public Long disableSync;

    @SerializedName("poi_rating_desc")
    public String poiRatingDesc;

    @SerializedName("poi_tab_id")
    public long poiTabId;

    @SerializedName("poi_video_type")
    public Integer poiVideoType;

    @SerializedName("rating_grade")
    public Long ratingGrade;

    @SerializedName("rating_id")
    public String ratingId;

    public static final class Creator implements Parcelable.Creator<PoiRateInfo> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final PoiRateInfo createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new PoiRateInfo(parcel.readString(), parcel.readInt() == 0 ? null : Long.valueOf(parcel.readLong()), parcel.readString(), parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()), parcel.readLong(), parcel.readInt() != 0 ? Long.valueOf(parcel.readLong()) : null);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final PoiRateInfo[] newArray(int i) {
            return new PoiRateInfo[i];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.ratingId);
        Long l = this.ratingGrade;
        if (l == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeLong(l.longValue());
        }
        dest.writeString(this.poiRatingDesc);
        Integer num = this.poiVideoType;
        if (num == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num.intValue());
        }
        dest.writeLong(this.poiTabId);
        Long l2 = this.disableSync;
        if (l2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeLong(l2.longValue());
        }
    }

    public final Long getDisableSync() {
        return this.disableSync;
    }

    public final String getPoiRatingDesc() {
        return this.poiRatingDesc;
    }

    public final long getPoiTabId() {
        return this.poiTabId;
    }

    public final Integer getPoiVideoType() {
        return this.poiVideoType;
    }

    public final Long getRatingGrade() {
        return this.ratingGrade;
    }

    public final String getRatingId() {
        return this.ratingId;
    }

    public PoiRateInfo() {
        this(null, null, null, null, 0L, null);
    }

    public final void setDisableSync(Long l) {
        this.disableSync = l;
    }

    public final void setPoiRatingDesc(String str) {
        this.poiRatingDesc = str;
    }

    public final void setPoiTabId(long j) {
        this.poiTabId = j;
    }

    public final void setPoiVideoType(Integer num) {
        this.poiVideoType = num;
    }

    public final void setRatingGrade(Long l) {
        this.ratingGrade = l;
    }

    public final void setRatingId(String str) {
        this.ratingId = str;
    }

    public PoiRateInfo(String str, Long l, String str2, Integer num, long j, Long l2) {
        this.ratingId = str;
        this.ratingGrade = l;
        this.poiRatingDesc = str2;
        this.poiVideoType = num;
        this.poiTabId = j;
        this.disableSync = l2;
    }
}
