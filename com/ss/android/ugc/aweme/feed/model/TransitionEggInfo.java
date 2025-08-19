package com.ss.android.ugc.aweme.feed.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.io.Serializable;

/* loaded from: classes26.dex */
public final class TransitionEggInfo implements Serializable, Parcelable {
    public static final Parcelable.Creator<TransitionEggInfo> CREATOR = new C445510HSg(TransitionEggInfo.class);

    @SerializedName("ignore_lp_play")
    public boolean ignoreLPPlay;

    @SerializedName("image_url")
    public UrlModel imageUrl;

    @SerializedName("open_time")
    public int openTime;

    @SerializedName("start_frame")
    public int startFrame;

    @SerializedName("total_frame")
    public int totalFrame;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.imageUrl, i);
        parcel.writeInt(this.openTime);
        parcel.writeInt(this.startFrame);
        parcel.writeInt(this.totalFrame);
        parcel.writeByte(this.ignoreLPPlay ? (byte) 1 : (byte) 0);
    }

    public TransitionEggInfo() {
    }

    public final boolean getIgnoreLPPlay() {
        return this.ignoreLPPlay;
    }

    public final UrlModel getImageUrl() {
        return this.imageUrl;
    }

    public final int getOpenTime() {
        return this.openTime;
    }

    public final int getStartFrame() {
        return this.startFrame;
    }

    public final int getTotalFrame() {
        return this.totalFrame;
    }

    public final void setIgnoreLPPlay(boolean z) {
        this.ignoreLPPlay = z;
    }

    public final void setImageUrl(UrlModel urlModel) {
        this.imageUrl = urlModel;
    }

    public final void setOpenTime(int i) {
        this.openTime = i;
    }

    public final void setStartFrame(int i) {
        this.startFrame = i;
    }

    public final void setTotalFrame(int i) {
        this.totalFrame = i;
    }

    public TransitionEggInfo(Parcel parcel) {
        boolean z;
        this.imageUrl = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.openTime = parcel.readInt();
        this.startFrame = parcel.readInt();
        this.totalFrame = parcel.readInt();
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.ignoreLPPlay = z;
    }
}
