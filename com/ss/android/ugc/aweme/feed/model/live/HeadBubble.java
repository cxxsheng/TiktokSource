package com.ss.android.ugc.aweme.feed.model.live;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes51.dex */
public final class HeadBubble implements Serializable, Parcelable {
    public static final Parcelable.Creator<HeadBubble> CREATOR = new C445510HSg(HeadBubble.class);
    public static final Companion Companion = new Companion();

    @SerializedName("coupon_mate_id")
    public long couponMateId;
    public boolean hasRollTipShown;

    @SerializedName("icon")
    public LiveImageModel icon;

    @SerializedName("roll_after_ms")
    public long rollAfterMs;

    @SerializedName("roll_tips")
    public List<String> rollTips;

    @SerializedName("type")
    public int type;

    public static final class Companion {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.type);
        parcel.writeStringList(this.rollTips);
        parcel.writeParcelable(this.icon, i);
        parcel.writeLong(this.rollAfterMs);
        parcel.writeByte(this.hasRollTipShown ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.couponMateId);
    }

    public HeadBubble() {
    }

    public final long getCouponMateId() {
        return this.couponMateId;
    }

    public final boolean getHasRollTipShown() {
        return this.hasRollTipShown;
    }

    public final LiveImageModel getIcon() {
        return this.icon;
    }

    public final long getRollAfterMs() {
        return this.rollAfterMs;
    }

    public final List<String> getRollTips() {
        return this.rollTips;
    }

    public final int getType() {
        return this.type;
    }

    public final void setCouponMateId(long j) {
        this.couponMateId = j;
    }

    public final void setHasRollTipShown(boolean z) {
        this.hasRollTipShown = z;
    }

    public final void setIcon(LiveImageModel liveImageModel) {
        this.icon = liveImageModel;
    }

    public final void setRollAfterMs(long j) {
        this.rollAfterMs = j;
    }

    public final void setRollTips(List<String> list) {
        this.rollTips = list;
    }

    public final void setType(int i) {
        this.type = i;
    }

    public HeadBubble(Parcel parcel) {
        boolean z;
        this.type = parcel.readInt();
        this.rollTips = parcel.createStringArrayList();
        this.icon = (LiveImageModel) parcel.readParcelable(LiveImageModel.class.getClassLoader());
        this.rollAfterMs = parcel.readLong();
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.hasRollTipShown = z;
        this.couponMateId = parcel.readLong();
    }
}
