package com.ss.android.ugc.aweme.im.sdk.chat.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes29.dex */
public final class TickleResource implements Parcelable {
    public static final Parcelable.Creator<TickleResource> CREATOR = new C445510HSg(TickleResource.class);
    public static final Companion Companion = new Companion();

    @SerializedName("animation_canvas")
    public int animationCanvas;

    @SerializedName("random_weight")
    public int randomWeight;

    @SerializedName("resource_id")
    public String resourceId;

    public static final class Companion {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.resourceId);
        parcel.writeInt(this.randomWeight);
        parcel.writeInt(this.animationCanvas);
    }

    public TickleResource() {
    }

    public final int getAnimationCanvas() {
        return this.animationCanvas;
    }

    public final int getRandomWeight() {
        return this.randomWeight;
    }

    public final String getResourceId() {
        return this.resourceId;
    }

    public final void setAnimationCanvas(int i) {
        this.animationCanvas = i;
    }

    public final void setRandomWeight(int i) {
        this.randomWeight = i;
    }

    public final void setResourceId(String str) {
        this.resourceId = str;
    }

    public TickleResource(Parcel parcel) {
        this.resourceId = parcel.readString();
        this.randomWeight = parcel.readInt();
        this.animationCanvas = parcel.readInt();
    }
}
