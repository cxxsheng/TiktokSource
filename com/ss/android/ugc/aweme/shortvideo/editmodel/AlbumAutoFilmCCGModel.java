package com.ss.android.ugc.aweme.shortvideo.editmodel;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AlbumAutoFilmCCGModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.MvSizeCCG;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class AlbumAutoFilmCCGModel implements Parcelable, Serializable {
    public static final Parcelable.Creator<AlbumAutoFilmCCGModel> CREATOR = new Parcelable.Creator<AlbumAutoFilmCCGModel>() { // from class: X.0TlD
        @Override // android.os.Parcelable.Creator
        public final AlbumAutoFilmCCGModel[] newArray(int i) {
            return new AlbumAutoFilmCCGModel[i];
        }

        @Override // android.os.Parcelable.Creator
        public final AlbumAutoFilmCCGModel createFromParcel(Parcel parcel) {
            boolean z;
            MvSizeCCG mvSizeCCGCreateFromParcel;
            boolean z2;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            if (parcel.readInt() != 0) {
                z = true;
            } else {
                z = false;
            }
            String string = parcel.readString();
            if (parcel.readInt() == 0) {
                mvSizeCCGCreateFromParcel = null;
            } else {
                mvSizeCCGCreateFromParcel = MvSizeCCG.CREATOR.createFromParcel(parcel);
            }
            MvSizeCCG mvSizeCCG = mvSizeCCGCreateFromParcel;
            String string2 = parcel.readString();
            if (parcel.readInt() != 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            return new AlbumAutoFilmCCGModel(z, string, mvSizeCCG, string2, z2);
        }
    };

    @SerializedName("from_music_id")
    public String insertBeatMusicId;

    @SerializedName("is_album_auto_film")
    public boolean isAlbumAutoFilm;

    @SerializedName("is_music_auto_film")
    public boolean isMusicAutoFilm;

    @SerializedName("mv_size")
    public MvSizeCCG mvSize;

    @SerializedName("mv_source")
    public String mvSource;

    public final AlbumAutoFilmCCGModel copy(boolean z, String mvSource, MvSizeCCG mvSizeCCG, String str, boolean z2) {
        Intrinsics.checkNotNullParameter(mvSource, "mvSource");
        return new AlbumAutoFilmCCGModel(z, mvSource, mvSizeCCG, str, z2);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AlbumAutoFilmCCGModel)) {
            return false;
        }
        AlbumAutoFilmCCGModel albumAutoFilmCCGModel = (AlbumAutoFilmCCGModel) obj;
        return this.isAlbumAutoFilm == albumAutoFilmCCGModel.isAlbumAutoFilm && Intrinsics.areEqual(this.mvSource, albumAutoFilmCCGModel.mvSource) && Intrinsics.areEqual(this.mvSize, albumAutoFilmCCGModel.mvSize) && Intrinsics.areEqual(this.insertBeatMusicId, albumAutoFilmCCGModel.insertBeatMusicId) && this.isMusicAutoFilm == albumAutoFilmCCGModel.isMusicAutoFilm;
    }

    public int hashCode() {
        int iHashCode = (((this.isAlbumAutoFilm ? 1231 : 1237) * 31) + this.mvSource.hashCode()) * 31;
        MvSizeCCG mvSizeCCG = this.mvSize;
        int iHashCode2 = (iHashCode + (mvSizeCCG == null ? 0 : mvSizeCCG.hashCode())) * 31;
        String str = this.insertBeatMusicId;
        return ((iHashCode2 + (str != null ? str.hashCode() : 0)) * 31) + (this.isMusicAutoFilm ? 1231 : 1237);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AlbumAutoFilmCCGModel(isAlbumAutoFilm=");
        sb.append(this.isAlbumAutoFilm);
        sb.append(", mvSource=");
        sb.append(this.mvSource);
        sb.append(", mvSize=");
        sb.append(this.mvSize);
        sb.append(", insertBeatMusicId=");
        sb.append(this.insertBeatMusicId);
        sb.append(", isMusicAutoFilm=");
        sb.append(this.isMusicAutoFilm);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.isAlbumAutoFilm ? 1 : 0);
        dest.writeString(this.mvSource);
        MvSizeCCG mvSizeCCG = this.mvSize;
        if (mvSizeCCG == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            mvSizeCCG.writeToParcel(dest, i);
        }
        dest.writeString(this.insertBeatMusicId);
        dest.writeInt(this.isMusicAutoFilm ? 1 : 0);
    }

    public final String getInsertBeatMusicId() {
        return this.insertBeatMusicId;
    }

    public final MvSizeCCG getMvSize() {
        return this.mvSize;
    }

    public final String getMvSource() {
        return this.mvSource;
    }

    public final boolean isAlbumAutoFilm() {
        return this.isAlbumAutoFilm;
    }

    public final boolean isMusicAutoFilm() {
        return this.isMusicAutoFilm;
    }

    public AlbumAutoFilmCCGModel() {
        this(false, "", null, null, false);
    }

    public final void setAlbumAutoFilm(boolean z) {
        this.isAlbumAutoFilm = z;
    }

    public final void setInsertBeatMusicId(String str) {
        this.insertBeatMusicId = str;
    }

    public final void setMusicAutoFilm(boolean z) {
        this.isMusicAutoFilm = z;
    }

    public final void setMvSize(MvSizeCCG mvSizeCCG) {
        this.mvSize = mvSizeCCG;
    }

    public final void setMvSource(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.mvSource = str;
    }

    public AlbumAutoFilmCCGModel(boolean z, String mvSource, MvSizeCCG mvSizeCCG, String str, boolean z2) {
        Intrinsics.checkNotNullParameter(mvSource, "mvSource");
        this.isAlbumAutoFilm = z;
        this.mvSource = mvSource;
        this.mvSize = mvSizeCCG;
        this.insertBeatMusicId = str;
        this.isMusicAutoFilm = z2;
    }
}
