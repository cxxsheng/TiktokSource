package com.ss.android.ugc.aweme.feed.model.live.vs;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes51.dex */
public class EpisodePaidInfo implements Serializable, Parcelable {
    public static final Parcelable.Creator<EpisodePaidInfo> CREATOR = new C445510HSg(EpisodePaidInfo.class);

    @SerializedName("feed_duration")
    public long feedFreeDuration;

    @SerializedName("duration")
    public long freeDuration;

    @SerializedName("free_view_ranges")
    public List<VSFreeViewRange> freeViewRanges;

    @SerializedName("IsDelivery")
    public boolean isDelivery;

    @SerializedName("goods_infos_v2")
    public List<ItemDetail> itemsDetail;

    @SerializedName("paid_type")
    public int paidType;

    @SerializedName("video_info")
    public EpisodeVideo videoInfo;

    @SerializedName("view_right")
    public int viewRight;

    public static class PaidType {
    }

    public static class ViewRight {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.paidType);
        parcel.writeInt(this.viewRight);
        parcel.writeLong(this.freeDuration);
        parcel.writeLong(this.feedFreeDuration);
        parcel.writeParcelable(this.videoInfo, i);
        parcel.writeByte(this.isDelivery ? (byte) 1 : (byte) 0);
        parcel.writeTypedList(this.itemsDetail);
        parcel.writeTypedList(this.freeViewRanges);
    }

    public EpisodePaidInfo() {
    }

    public Boolean isPaidEpisode() {
        boolean z = true;
        if (this.paidType != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public Boolean isViewRight() {
        boolean z = true;
        if (this.viewRight != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public String getPaidStatus() {
        if (this.paidType == 1) {
            if (this.viewRight == 1) {
                return "paid";
            }
            return "unpaid";
        }
        return null;
    }

    public void mockViewRight(boolean z) {
        this.viewRight = z ? 1 : 0;
    }

    public EpisodePaidInfo(Parcel parcel) {
        boolean z;
        this.paidType = parcel.readInt();
        this.viewRight = parcel.readInt();
        this.freeDuration = parcel.readLong();
        this.feedFreeDuration = parcel.readLong();
        this.videoInfo = (EpisodeVideo) parcel.readParcelable(EpisodeVideo.class.getClassLoader());
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.isDelivery = z;
        this.itemsDetail = parcel.createTypedArrayList(ItemDetail.CREATOR);
        this.freeViewRanges = parcel.createTypedArrayList(VSFreeViewRange.CREATOR);
    }
}
