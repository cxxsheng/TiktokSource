package com.ss.ugc.aweme.creative;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.creative.ImageBeatModel;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public class ImageBeatModel implements Parcelable, Serializable {
    public static final Parcelable.Creator<ImageBeatModel> CREATOR = new Parcelable.Creator<ImageBeatModel>() { // from class: X.0Rsf
        @Override // android.os.Parcelable.Creator
        public final ImageBeatModel[] newArray(int i) {
            return new ImageBeatModel[i];
        }

        @Override // android.os.Parcelable.Creator
        public final ImageBeatModel createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new ImageBeatModel(parcel.readInt());
        }
    };

    @SerializedName("image_beat_state")
    public int imageBeatState;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.imageBeatState);
    }

    public final int getImageBeatState() {
        return this.imageBeatState;
    }

    public ImageBeatModel() {
        this(0);
    }

    public final void setImageBeatState(int i) {
        this.imageBeatState = i;
    }

    public ImageBeatModel(int i) {
        this.imageBeatState = i;
    }
}
