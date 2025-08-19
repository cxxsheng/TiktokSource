package com.ss.android.ugc.aweme.shortvideo.model;

import android.os.Parcel;
import android.os.Parcelable;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class StoryFestivalModel implements Serializable, Parcelable {
    public static final CREATOR CREATOR = new CREATOR();
    public int transResult;
    public boolean useActivityEffect;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public final int getTransResult() {
        return this.transResult;
    }

    public final boolean getUseActivityEffect() {
        return this.useActivityEffect;
    }

    public StoryFestivalModel() {
        this.transResult = -1;
    }

    public static final class CREATOR implements Parcelable.Creator<StoryFestivalModel> {
        @Override // android.os.Parcelable.Creator
        public final StoryFestivalModel[] newArray(int i) {
            return new StoryFestivalModel[i];
        }

        @Override // android.os.Parcelable.Creator
        public final StoryFestivalModel createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new StoryFestivalModel(parcel);
        }
    }

    public final void setTransResult(int i) {
        this.transResult = i;
    }

    public final void setUseActivityEffect(boolean z) {
        this.useActivityEffect = z;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public StoryFestivalModel(Parcel parcel) {
        boolean z;
        this();
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        this.transResult = parcel.readInt();
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.useActivityEffect = z;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeInt(this.transResult);
        parcel.writeByte(this.useActivityEffect ? (byte) 1 : (byte) 0);
    }
}
