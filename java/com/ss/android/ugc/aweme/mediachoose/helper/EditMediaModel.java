package java.com.ss.android.ugc.aweme.mediachoose.helper;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import java.com.ss.android.ugc.aweme.mediachoose.helper.EditMediaModel;
import java.com.ss.android.ugc.aweme.mediachoose.helper.LivePhotoExportModel;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class EditMediaModel implements Parcelable, Serializable {
    public static final Parcelable.Creator<EditMediaModel> CREATOR = new Parcelable.Creator<EditMediaModel>() { // from class: X.0QVi
        @Override // android.os.Parcelable.Creator
        public final EditMediaModel[] newArray(int i) {
            return new EditMediaModel[i];
        }

        @Override // android.os.Parcelable.Creator
        public final EditMediaModel createFromParcel(Parcel parcel) {
            LivePhotoExportModel livePhotoExportModelCreateFromParcel;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            int i = parcel.readInt();
            int i2 = parcel.readInt();
            Integer numValueOf = null;
            if (parcel.readInt() == 0) {
                livePhotoExportModelCreateFromParcel = null;
            } else {
                livePhotoExportModelCreateFromParcel = LivePhotoExportModel.CREATOR.createFromParcel(parcel);
            }
            LivePhotoExportModel livePhotoExportModel = livePhotoExportModelCreateFromParcel;
            if (parcel.readInt() != 0) {
                numValueOf = Integer.valueOf(parcel.readInt());
            }
            return new EditMediaModel(string, i, i2, livePhotoExportModel, numValueOf, parcel.readLong());
        }
    };
    public long duration;
    public String fileLocalUriPath;
    public LivePhotoExportModel livePhotoExportModel;
    public Integer livePhotoState;
    public int subtype;
    public int type;

    public final EditMediaModel copy(String fileLocalUriPath, int i, int i2, LivePhotoExportModel livePhotoExportModel, Integer num, long j) {
        Intrinsics.checkNotNullParameter(fileLocalUriPath, "fileLocalUriPath");
        return new EditMediaModel(fileLocalUriPath, i, i2, livePhotoExportModel, num, j);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EditMediaModel)) {
            return false;
        }
        EditMediaModel editMediaModel = (EditMediaModel) obj;
        return Intrinsics.areEqual(this.fileLocalUriPath, editMediaModel.fileLocalUriPath) && this.type == editMediaModel.type && this.subtype == editMediaModel.subtype && Intrinsics.areEqual(this.livePhotoExportModel, editMediaModel.livePhotoExportModel) && Intrinsics.areEqual(this.livePhotoState, editMediaModel.livePhotoState) && this.duration == editMediaModel.duration;
    }

    public int hashCode() {
        int iHashCode = ((((this.fileLocalUriPath.hashCode() * 31) + this.type) * 31) + this.subtype) * 31;
        LivePhotoExportModel livePhotoExportModel = this.livePhotoExportModel;
        int iHashCode2 = (iHashCode + (livePhotoExportModel == null ? 0 : livePhotoExportModel.hashCode())) * 31;
        Integer num = this.livePhotoState;
        int iHashCode3 = (iHashCode2 + (num != null ? num.hashCode() : 0)) * 31;
        long j = this.duration;
        return iHashCode3 + ((int) (j ^ (j >>> 32)));
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EditMediaModel(fileLocalUriPath=");
        sb.append(this.fileLocalUriPath);
        sb.append(", type=");
        sb.append(this.type);
        sb.append(", subtype=");
        sb.append(this.subtype);
        sb.append(", livePhotoExportModel=");
        sb.append(this.livePhotoExportModel);
        sb.append(", livePhotoState=");
        sb.append(this.livePhotoState);
        sb.append(", duration=");
        sb.append(this.duration);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.fileLocalUriPath);
        dest.writeInt(this.type);
        dest.writeInt(this.subtype);
        LivePhotoExportModel livePhotoExportModel = this.livePhotoExportModel;
        if (livePhotoExportModel == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            livePhotoExportModel.writeToParcel(dest, i);
        }
        Integer num = this.livePhotoState;
        if (num == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num.intValue());
        }
        dest.writeLong(this.duration);
    }

    public final long getDuration() {
        return this.duration;
    }

    public final String getFileLocalUriPath() {
        return this.fileLocalUriPath;
    }

    public final LivePhotoExportModel getLivePhotoExportModel() {
        return this.livePhotoExportModel;
    }

    public final Integer getLivePhotoState() {
        return this.livePhotoState;
    }

    public final int getSubtype() {
        return this.subtype;
    }

    public final int getType() {
        return this.type;
    }

    public final void setDuration(long j) {
        this.duration = j;
    }

    public final void setLivePhotoExportModel(LivePhotoExportModel livePhotoExportModel) {
        this.livePhotoExportModel = livePhotoExportModel;
    }

    public final void setLivePhotoState(Integer num) {
        this.livePhotoState = num;
    }

    public final void setSubtype(int i) {
        this.subtype = i;
    }

    public final void setType(int i) {
        this.type = i;
    }

    public final void setFileLocalUriPath(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.fileLocalUriPath = str;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public EditMediaModel(String fileLocalUriPath) {
        this(fileLocalUriPath, 0, 0, null, 0, 0L);
        Intrinsics.checkNotNullParameter(fileLocalUriPath, "fileLocalUriPath");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public EditMediaModel(String fileLocalUriPath, int i) {
        this(fileLocalUriPath, i, 0, null, 0, 0L);
        Intrinsics.checkNotNullParameter(fileLocalUriPath, "fileLocalUriPath");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public EditMediaModel(String fileLocalUriPath, int i, int i2) {
        this(fileLocalUriPath, i, i2, null, 0, 0L);
        Intrinsics.checkNotNullParameter(fileLocalUriPath, "fileLocalUriPath");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public EditMediaModel(String fileLocalUriPath, int i, int i2, LivePhotoExportModel livePhotoExportModel) {
        this(fileLocalUriPath, i, i2, livePhotoExportModel, 0, 0L);
        Intrinsics.checkNotNullParameter(fileLocalUriPath, "fileLocalUriPath");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public EditMediaModel(String fileLocalUriPath, int i, int i2, LivePhotoExportModel livePhotoExportModel, Integer num) {
        this(fileLocalUriPath, i, i2, livePhotoExportModel, num, 0L);
        Intrinsics.checkNotNullParameter(fileLocalUriPath, "fileLocalUriPath");
    }

    public EditMediaModel(String fileLocalUriPath, int i, int i2, LivePhotoExportModel livePhotoExportModel, Integer num, long j) {
        Intrinsics.checkNotNullParameter(fileLocalUriPath, "fileLocalUriPath");
        this.fileLocalUriPath = fileLocalUriPath;
        this.type = i;
        this.subtype = i2;
        this.livePhotoExportModel = livePhotoExportModel;
        this.livePhotoState = num;
        this.duration = j;
    }
}
