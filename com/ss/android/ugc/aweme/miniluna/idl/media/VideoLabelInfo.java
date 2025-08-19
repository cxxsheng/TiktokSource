package com.ss.android.ugc.aweme.miniluna.idl.media;

import X.C2199751AwM;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.miniluna.idl.media.VideoLabelInfo;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class VideoLabelInfo implements Parcelable {
    public static final C2199751AwM CREATOR = new Parcelable.Creator<VideoLabelInfo>() { // from class: X.1AwM
        @Override // android.os.Parcelable.Creator
        public final VideoLabelInfo[] newArray(int i) {
            return new VideoLabelInfo[i];
        }

        @Override // android.os.Parcelable.Creator
        public final VideoLabelInfo createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new VideoLabelInfo(parcel);
        }
    };

    @SerializedName("background_play")
    public boolean backgroundPlay;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public VideoLabelInfo() {
    }

    public final boolean getBackgroundPlay() {
        return this.backgroundPlay;
    }

    public final void setBackgroundPlay(boolean z) {
        this.backgroundPlay = z;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public VideoLabelInfo(Parcel parcel) {
        boolean z;
        this();
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.backgroundPlay = z;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeByte(this.backgroundPlay ? (byte) 1 : (byte) 0);
    }
}
