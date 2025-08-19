package com.ss.android.ugc.aweme.shortvideo.edit;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.draft.DraftTransMark;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoImageMixFastImportData;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class VideoImageMixFastImportData implements Serializable, Parcelable {
    public static final Parcelable.Creator<VideoImageMixFastImportData> CREATOR = new Parcelable.Creator<VideoImageMixFastImportData>() { // from class: X.0TMp
        @Override // android.os.Parcelable.Creator
        public final VideoImageMixFastImportData[] newArray(int i) {
            return new VideoImageMixFastImportData[i];
        }

        @Override // android.os.Parcelable.Creator
        public final VideoImageMixFastImportData createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new VideoImageMixFastImportData(parcel.readString(), parcel.readInt());
        }
    };

    @SerializedName("mix_media_cover_path")
    @DraftTransMark(absolute2Relative = false)
    public String coverPath;

    @SerializedName("mix_media_cover_start_position")
    public int coverStartPosition;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.coverPath);
        dest.writeInt(this.coverStartPosition);
    }

    public final String getCoverPath() {
        return this.coverPath;
    }

    public final int getCoverStartPosition() {
        return this.coverStartPosition;
    }

    public final void setCoverPath(String str) {
        this.coverPath = str;
    }

    public final void setCoverStartPosition(int i) {
        this.coverStartPosition = i;
    }

    public VideoImageMixFastImportData(String str, int i) {
        this.coverPath = str;
        this.coverStartPosition = i;
    }
}
