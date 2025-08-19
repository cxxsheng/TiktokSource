package com.ss.android.ugc.aweme.shortvideo.editmodel;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.shortvideo.editmodel.SlideEffectMusicModel;
import com.ss.ugc.aweme.creative.MusicClipData;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class SlideEffectMusicModel implements Parcelable, Serializable {
    public static final Parcelable.Creator<SlideEffectMusicModel> CREATOR = new Parcelable.Creator<SlideEffectMusicModel>() { // from class: X.0Gm6
        @Override // android.os.Parcelable.Creator
        public final SlideEffectMusicModel[] newArray(int i) {
            return new SlideEffectMusicModel[i];
        }

        @Override // android.os.Parcelable.Creator
        public final SlideEffectMusicModel createFromParcel(Parcel parcel) {
            boolean z;
            boolean z2;
            boolean z3;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            if (parcel.readInt() != 0) {
                z = true;
            } else {
                z = false;
            }
            if (parcel.readInt() != 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
            if (parcel.readInt() != 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            return new SlideEffectMusicModel(z, z2, arrayListCreateStringArrayList, z3, parcel.readFloat(), (MusicClipData) parcel.readParcelable(SlideEffectMusicModel.class.getClassLoader()));
        }
    };

    @SerializedName("exclude_bgm")
    public boolean excludeBgm;

    @SerializedName("has_effect_music")
    public boolean hasEffectMusic;

    @SerializedName("music_ids")
    public List<String> musicIdList;

    @SerializedName("not_recommend_music")
    public boolean notRecommendMusic;

    @SerializedName("pgc_clip_data")
    public MusicClipData pgcClipData;

    @SerializedName("volume")
    public float volume;

    public final SlideEffectMusicModel copy(boolean z, boolean z2, List<String> list, boolean z3, float f, MusicClipData musicClipData) {
        return new SlideEffectMusicModel(z, z2, list, z3, f, musicClipData);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SlideEffectMusicModel)) {
            return false;
        }
        SlideEffectMusicModel slideEffectMusicModel = (SlideEffectMusicModel) obj;
        return this.notRecommendMusic == slideEffectMusicModel.notRecommendMusic && this.hasEffectMusic == slideEffectMusicModel.hasEffectMusic && Intrinsics.areEqual(this.musicIdList, slideEffectMusicModel.musicIdList) && this.excludeBgm == slideEffectMusicModel.excludeBgm && Float.compare(this.volume, slideEffectMusicModel.volume) == 0 && Intrinsics.areEqual(this.pgcClipData, slideEffectMusicModel.pgcClipData);
    }

    public int hashCode() {
        int i = (((this.notRecommendMusic ? 1231 : 1237) * 31) + (this.hasEffectMusic ? 1231 : 1237)) * 31;
        List<String> list = this.musicIdList;
        int iHashCode = (((((i + (list == null ? 0 : list.hashCode())) * 31) + (this.excludeBgm ? 1231 : 1237)) * 31) + Float.floatToIntBits(this.volume)) * 31;
        MusicClipData musicClipData = this.pgcClipData;
        return iHashCode + (musicClipData != null ? musicClipData.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SlideEffectMusicModel(notRecommendMusic=");
        sb.append(this.notRecommendMusic);
        sb.append(", hasEffectMusic=");
        sb.append(this.hasEffectMusic);
        sb.append(", musicIdList=");
        sb.append(this.musicIdList);
        sb.append(", excludeBgm=");
        sb.append(this.excludeBgm);
        sb.append(", volume=");
        sb.append(this.volume);
        sb.append(", pgcClipData=");
        sb.append(this.pgcClipData);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.notRecommendMusic ? 1 : 0);
        dest.writeInt(this.hasEffectMusic ? 1 : 0);
        dest.writeStringList(this.musicIdList);
        dest.writeInt(this.excludeBgm ? 1 : 0);
        dest.writeFloat(this.volume);
        dest.writeParcelable(this.pgcClipData, i);
    }

    public final boolean getExcludeBgm() {
        return this.excludeBgm;
    }

    public final boolean getHasEffectMusic() {
        return this.hasEffectMusic;
    }

    public final List<String> getMusicIdList() {
        return this.musicIdList;
    }

    public final boolean getNotRecommendMusic() {
        return this.notRecommendMusic;
    }

    public final MusicClipData getPgcClipData() {
        return this.pgcClipData;
    }

    public final float getVolume() {
        return this.volume;
    }

    public SlideEffectMusicModel() {
        this(false, false, null, false, 1.0f, null);
    }

    public final void setExcludeBgm(boolean z) {
        this.excludeBgm = z;
    }

    public final void setHasEffectMusic(boolean z) {
        this.hasEffectMusic = z;
    }

    public final void setMusicIdList(List<String> list) {
        this.musicIdList = list;
    }

    public final void setNotRecommendMusic(boolean z) {
        this.notRecommendMusic = z;
    }

    public final void setPgcClipData(MusicClipData musicClipData) {
        this.pgcClipData = musicClipData;
    }

    public final void setVolume(float f) {
        this.volume = f;
    }

    public SlideEffectMusicModel(boolean z, boolean z2, List<String> list, boolean z3, float f, MusicClipData musicClipData) {
        this.notRecommendMusic = z;
        this.hasEffectMusic = z2;
        this.musicIdList = list;
        this.excludeBgm = z3;
        this.volume = f;
        this.pgcClipData = musicClipData;
    }
}
