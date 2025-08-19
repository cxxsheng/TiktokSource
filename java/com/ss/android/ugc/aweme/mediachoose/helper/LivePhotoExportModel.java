package java.com.ss.android.ugc.aweme.mediachoose.helper;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.com.ss.android.ugc.aweme.mediachoose.helper.LivePhotoExportModel;
import java.io.Serializable;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class LivePhotoExportModel implements Parcelable, Serializable {
    public static final Parcelable.Creator<LivePhotoExportModel> CREATOR = new Parcelable.Creator<LivePhotoExportModel>() { // from class: X.0QYK
        @Override // android.os.Parcelable.Creator
        public final LivePhotoExportModel[] newArray(int i) {
            return new LivePhotoExportModel[i];
        }

        @Override // android.os.Parcelable.Creator
        public final LivePhotoExportModel createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new LivePhotoExportModel((MediaModel) parcel.readParcelable(LivePhotoExportModel.class.getClassLoader()), (MediaModel) parcel.readParcelable(LivePhotoExportModel.class.getClassLoader()), parcel.readLong());
        }
    };
    public final long coverPresentTimestampUS;
    public final MediaModel imageModel;
    public final MediaModel videoModel;

    public final Object[] LIZ() {
        return new Object[]{this.imageModel, this.videoModel, Long.valueOf(this.coverPresentTimestampUS)};
    }

    public final LivePhotoExportModel copy(MediaModel imageModel, MediaModel videoModel, long j) {
        Intrinsics.checkNotNullParameter(imageModel, "imageModel");
        Intrinsics.checkNotNullParameter(videoModel, "videoModel");
        return new LivePhotoExportModel(imageModel, videoModel, j);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof LivePhotoExportModel) {
            return CheckNpe.checkEqual(((LivePhotoExportModel) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("LivePhotoExportModel:%s,%s,%s", LIZ());
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeParcelable(this.imageModel, i);
        dest.writeParcelable(this.videoModel, i);
        dest.writeLong(this.coverPresentTimestampUS);
    }

    public final long getCoverPresentTimestampUS() {
        return this.coverPresentTimestampUS;
    }

    public final MediaModel getImageModel() {
        return this.imageModel;
    }

    public final MediaModel getVideoModel() {
        return this.videoModel;
    }

    public LivePhotoExportModel(MediaModel imageModel, MediaModel videoModel, long j) {
        Intrinsics.checkNotNullParameter(imageModel, "imageModel");
        Intrinsics.checkNotNullParameter(videoModel, "videoModel");
        this.imageModel = imageModel;
        this.videoModel = videoModel;
        this.coverPresentTimestampUS = j;
    }
}
