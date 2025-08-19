package com.ss.android.ugc.aweme.ml.ab;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.video.preload.model.PreloadStrategyConfig;

/* loaded from: classes2.dex */
public final class FeedLoadMorePlan implements Parcelable {
    public static final Parcelable.Creator<FeedLoadMorePlan> CREATOR = new C445510HSg(FeedLoadMorePlan.class);

    @SerializedName("delay")
    public int delay;

    @SerializedName("preload")
    public boolean preload;

    @SerializedName("preload_duration")
    public int preloadDuration;

    @SerializedName("preload_plan")
    public PreloadStrategyConfig preloadPlan;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeByte(this.preload ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.delay);
        parcel.writeInt(this.preloadDuration);
        parcel.writeParcelable(this.preloadPlan, i);
    }

    public FeedLoadMorePlan() {
    }

    public final int getDelay() {
        return this.delay;
    }

    public final boolean getPreload() {
        return this.preload;
    }

    public final int getPreloadDuration() {
        return this.preloadDuration;
    }

    public final PreloadStrategyConfig getPreloadPlan() {
        return this.preloadPlan;
    }

    public String toString() {
        return super.toString();
    }

    public final void setDelay(int i) {
        this.delay = i;
    }

    public final void setPreload(boolean z) {
        this.preload = z;
    }

    public final void setPreloadDuration(int i) {
        this.preloadDuration = i;
    }

    public final void setPreloadPlan(PreloadStrategyConfig preloadStrategyConfig) {
        this.preloadPlan = preloadStrategyConfig;
    }

    public FeedLoadMorePlan(Parcel parcel) {
        boolean z;
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.preload = z;
        this.delay = parcel.readInt();
        this.preloadDuration = parcel.readInt();
        this.preloadPlan = (PreloadStrategyConfig) parcel.readParcelable(PreloadStrategyConfig.class.getClassLoader());
    }
}
