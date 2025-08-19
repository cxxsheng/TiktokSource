package com.ss.android.ugc.aweme.services.composer.camera;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.shortvideo.AVMusicWaveBean;
import com.ss.ugc.aweme.creation.camera.CameraMusic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public class CameraMusicCompat extends CameraMusic {
    public static final Parcelable.Creator<CameraMusicCompat> CREATOR = new Creator();

    @SerializedName("music_extra")
    public String musicExtra;

    @SerializedName("music_start")
    public Integer musicStart;

    @SerializedName("music_wave")
    public AVMusicWaveBean musicWave;

    @SerializedName("single_song_merged_music")
    public Music singleSongMergedMusic;

    @SerializedName("single_song_music")
    public Music singleSongMusic;

    public static final class Creator implements Parcelable.Creator<CameraMusicCompat> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final CameraMusicCompat createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            parcel.readInt();
            return new CameraMusicCompat();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final CameraMusicCompat[] newArray(int i) {
            return new CameraMusicCompat[i];
        }
    }

    @Override // com.ss.ugc.aweme.creation.camera.CameraMusic, android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(1);
    }

    public final String getMusicExtra() {
        return this.musicExtra;
    }

    public final Integer getMusicStart() {
        return this.musicStart;
    }

    public final AVMusicWaveBean getMusicWave() {
        return this.musicWave;
    }

    public final Music getSingleSongMergedMusic() {
        return this.singleSongMergedMusic;
    }

    public final Music getSingleSongMusic() {
        return this.singleSongMusic;
    }

    public CameraMusicCompat() {
        super(null, null, null, null, null, null, null, null, null);
    }

    public final void setMusicExtra(String str) {
        this.musicExtra = str;
    }

    public final void setMusicStart(Integer num) {
        this.musicStart = num;
    }

    public final void setMusicWave(AVMusicWaveBean aVMusicWaveBean) {
        this.musicWave = aVMusicWaveBean;
    }

    public final void setSingleSongMergedMusic(Music music) {
        this.singleSongMergedMusic = music;
    }

    public final void setSingleSongMusic(Music music) {
        this.singleSongMusic = music;
    }
}
