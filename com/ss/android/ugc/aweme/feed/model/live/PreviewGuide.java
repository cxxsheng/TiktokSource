package com.ss.android.ugc.aweme.feed.model.live;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes51.dex */
public final class PreviewGuide implements Serializable, Parcelable {
    public static final Parcelable.Creator<PreviewGuide> CREATOR = new C445510HSg(PreviewGuide.class);

    @SerializedName("coupon_mate_id")
    public long couponMateId;
    public boolean hasGuideShown;

    @SerializedName("icon")
    public LiveImageModel icon;

    @SerializedName("roll_tips")
    public List<String> rollTips;

    @SerializedName("tip")
    public String tip;

    @SerializedName("type")
    public long type;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.icon, i);
        parcel.writeString(this.tip);
        parcel.writeLong(this.type);
        parcel.writeStringList(this.rollTips);
        parcel.writeByte(this.hasGuideShown ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.couponMateId);
    }

    public PreviewGuide() {
    }

    public final long getCouponMateId() {
        return this.couponMateId;
    }

    public final boolean getHasGuideShown() {
        return this.hasGuideShown;
    }

    public final LiveImageModel getIcon() {
        return this.icon;
    }

    public final List<String> getRollTips() {
        return this.rollTips;
    }

    public final String getTip() {
        return this.tip;
    }

    public final long getType() {
        return this.type;
    }

    public final void setCouponMateId(long j) {
        this.couponMateId = j;
    }

    public final void setHasGuideShown(boolean z) {
        this.hasGuideShown = z;
    }

    public final void setIcon(LiveImageModel liveImageModel) {
        this.icon = liveImageModel;
    }

    public final void setRollTips(List<String> list) {
        this.rollTips = list;
    }

    public final void setTip(String str) {
        this.tip = str;
    }

    public final void setType(long j) {
        this.type = j;
    }

    public PreviewGuide(Parcel parcel) {
        boolean z;
        this.icon = (LiveImageModel) parcel.readParcelable(LiveImageModel.class.getClassLoader());
        this.tip = parcel.readString();
        this.type = parcel.readLong();
        this.rollTips = parcel.createStringArrayList();
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.hasGuideShown = z;
        this.couponMateId = parcel.readLong();
    }
}
