package com.ss.ugc.aweme.creative;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.audiorecord.AudioRecorderParam;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.ugc.aweme.creative.AudioModel;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public class AudioModel implements Parcelable, Serializable {
    public static final Parcelable.Creator<AudioModel> CREATOR = new Parcelable.Creator<AudioModel>() { // from class: X.0TOw
        @Override // android.os.Parcelable.Creator
        public final AudioModel[] newArray(int i) {
            return new AudioModel[i];
        }

        @Override // android.os.Parcelable.Creator
        public final AudioModel createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new AudioModel((AudioRecorderParam) parcel.readParcelable(AudioModel.class.getClassLoader()), (UrlModel) parcel.readSerializable());
        }
    };

    @SerializedName("audio_recorder_param")
    public AudioRecorderParam audioRecorderParam;

    @SerializedName("audio_track")
    public UrlModel audioTrack;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeParcelable(this.audioRecorderParam, i);
        dest.writeSerializable(this.audioTrack);
    }

    public final AudioRecorderParam getAudioRecorderParam() {
        return this.audioRecorderParam;
    }

    public final UrlModel getAudioTrack() {
        return this.audioTrack;
    }

    public AudioModel() {
        this(null, null);
    }

    public final void setAudioRecorderParam(AudioRecorderParam audioRecorderParam) {
        this.audioRecorderParam = audioRecorderParam;
    }

    public final void setAudioTrack(UrlModel urlModel) {
        this.audioTrack = urlModel;
    }

    public AudioModel(AudioRecorderParam audioRecorderParam, UrlModel urlModel) {
        this.audioRecorderParam = audioRecorderParam;
        this.audioTrack = urlModel;
    }
}
