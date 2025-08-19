package com.ss.ugc.aweme.creative;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.creative.AudioAlgorithmModel;
import com.ss.ugc.aweme.creative.LoudnessEqualizationModel;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public class AudioAlgorithmModel implements Parcelable, Serializable {
    public static final Parcelable.Creator<AudioAlgorithmModel> CREATOR = new Parcelable.Creator<AudioAlgorithmModel>() { // from class: X.0RYZ
        @Override // android.os.Parcelable.Creator
        public final AudioAlgorithmModel[] newArray(int i) {
            return new AudioAlgorithmModel[i];
        }

        @Override // android.os.Parcelable.Creator
        public final AudioAlgorithmModel createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new AudioAlgorithmModel((LoudnessEqualizationModel) parcel.readParcelable(AudioAlgorithmModel.class.getClassLoader()), (LoudnessEqualizationModel) parcel.readParcelable(AudioAlgorithmModel.class.getClassLoader()), parcel.readInt());
        }
    };

    @SerializedName("bgmLEModel")
    public LoudnessEqualizationModel bgmlemodel;

    @SerializedName("record_bgm_delay")
    public int recordBgmDelay;

    @SerializedName("voiceLEModel")
    public LoudnessEqualizationModel voicelemodel;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeParcelable(this.voicelemodel, i);
        dest.writeParcelable(this.bgmlemodel, i);
        dest.writeInt(this.recordBgmDelay);
    }

    public final LoudnessEqualizationModel getBgmlemodel() {
        return this.bgmlemodel;
    }

    public final int getRecordBgmDelay() {
        return this.recordBgmDelay;
    }

    public final LoudnessEqualizationModel getVoicelemodel() {
        return this.voicelemodel;
    }

    public AudioAlgorithmModel() {
        this(null, null, 0);
    }

    public final void setBgmlemodel(LoudnessEqualizationModel loudnessEqualizationModel) {
        this.bgmlemodel = loudnessEqualizationModel;
    }

    public final void setRecordBgmDelay(int i) {
        this.recordBgmDelay = i;
    }

    public final void setVoicelemodel(LoudnessEqualizationModel loudnessEqualizationModel) {
        this.voicelemodel = loudnessEqualizationModel;
    }

    public AudioAlgorithmModel(LoudnessEqualizationModel loudnessEqualizationModel, LoudnessEqualizationModel loudnessEqualizationModel2, int i) {
        this.voicelemodel = loudnessEqualizationModel;
        this.bgmlemodel = loudnessEqualizationModel2;
        this.recordBgmDelay = i;
    }
}
