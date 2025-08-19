package com.ss.ugc.aweme.creation;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.creation.AIGCConfig;
import com.ss.ugc.aweme.creation.DataConfig;
import com.ss.ugc.aweme.creation.MVDataConfig;
import com.ss.ugc.aweme.creation.NoteConfig;
import com.ss.ugc.aweme.creation.OneClickFilmConfig;
import com.ss.ugc.aweme.creation.TextConfig;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public class DataConfig implements Parcelable, Serializable {
    public static final Parcelable.Creator<DataConfig> CREATOR = new Parcelable.Creator<DataConfig>() { // from class: X.0Glf
        @Override // android.os.Parcelable.Creator
        public final DataConfig[] newArray(int i) {
            return new DataConfig[i];
        }

        @Override // android.os.Parcelable.Creator
        public final DataConfig createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new DataConfig((MVDataConfig) parcel.readParcelable(DataConfig.class.getClassLoader()), (NoteConfig) parcel.readParcelable(DataConfig.class.getClassLoader()), (OneClickFilmConfig) parcel.readParcelable(DataConfig.class.getClassLoader()), (TextConfig) parcel.readParcelable(DataConfig.class.getClassLoader()), (AIGCConfig) parcel.readParcelable(DataConfig.class.getClassLoader()));
        }
    };

    @SerializedName("aigc_config")
    public AIGCConfig aigcConfig;

    @SerializedName("mv_data")
    public MVDataConfig mvData;

    @SerializedName("note_config")
    public NoteConfig noteConfig;

    @SerializedName("one_click_film_config")
    public OneClickFilmConfig oneClickFilmConfig;

    @SerializedName("text_config")
    public TextConfig textConfig;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeParcelable(this.mvData, i);
        dest.writeParcelable(this.noteConfig, i);
        dest.writeParcelable(this.oneClickFilmConfig, i);
        dest.writeParcelable(this.textConfig, i);
        dest.writeParcelable(this.aigcConfig, i);
    }

    public final AIGCConfig getAigcConfig() {
        return this.aigcConfig;
    }

    public final MVDataConfig getMvData() {
        return this.mvData;
    }

    public final NoteConfig getNoteConfig() {
        return this.noteConfig;
    }

    public final OneClickFilmConfig getOneClickFilmConfig() {
        return this.oneClickFilmConfig;
    }

    public final TextConfig getTextConfig() {
        return this.textConfig;
    }

    public DataConfig() {
        this(null, null, null, null, null);
    }

    public final void setAigcConfig(AIGCConfig aIGCConfig) {
        this.aigcConfig = aIGCConfig;
    }

    public final void setMvData(MVDataConfig mVDataConfig) {
        this.mvData = mVDataConfig;
    }

    public final void setNoteConfig(NoteConfig noteConfig) {
        this.noteConfig = noteConfig;
    }

    public final void setOneClickFilmConfig(OneClickFilmConfig oneClickFilmConfig) {
        this.oneClickFilmConfig = oneClickFilmConfig;
    }

    public final void setTextConfig(TextConfig textConfig) {
        this.textConfig = textConfig;
    }

    public DataConfig(MVDataConfig mVDataConfig, NoteConfig noteConfig, OneClickFilmConfig oneClickFilmConfig, TextConfig textConfig, AIGCConfig aIGCConfig) {
        this.mvData = mVDataConfig;
        this.noteConfig = noteConfig;
        this.oneClickFilmConfig = oneClickFilmConfig;
        this.textConfig = textConfig;
        this.aigcConfig = aIGCConfig;
    }
}
