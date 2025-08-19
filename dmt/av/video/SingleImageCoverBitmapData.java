package dmt.av.video;

import X.C0RLD;
import X.C0S1H;
import X.C519800KJz;
import X.C715310Ruw;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.tools.utils.FileUtils;
import dmt.av.video.SingleImageCoverBitmapData;
import java.io.Serializable;
import java.util.concurrent.CountDownLatch;
import kotlin.jvm.internal.ALambdaS491S0200000_18;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class SingleImageCoverBitmapData implements Parcelable, Serializable {
    public final long date;
    public final int id;
    public final int itemCoverWidth;
    public final int mediaType;
    public String packUUID;
    public final String previewBitmapUri;
    public final String shootBy;
    public final String sourcePath;
    public final int srcHeight;
    public final int srcWidth;
    public static final C0RLD Companion = new C0RLD();
    public static final Parcelable.Creator<SingleImageCoverBitmapData> CREATOR = new Parcelable.Creator<SingleImageCoverBitmapData>() { // from class: X.0RIq
        @Override // android.os.Parcelable.Creator
        public final SingleImageCoverBitmapData[] newArray(int i) {
            return new SingleImageCoverBitmapData[i];
        }

        @Override // android.os.Parcelable.Creator
        public final SingleImageCoverBitmapData createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new SingleImageCoverBitmapData(parcel.readString(), parcel.readInt(), parcel.readInt(), parcel.readLong(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readString(), parcel.readString(), parcel.readString());
        }
    };

    public final SingleImageCoverBitmapData copy(String sourcePath, int i, int i2, long j, int i3, int i4, int i5, String str, String shootBy, String str2) {
        Intrinsics.checkNotNullParameter(sourcePath, "sourcePath");
        Intrinsics.checkNotNullParameter(shootBy, "shootBy");
        return new SingleImageCoverBitmapData(sourcePath, i, i2, j, i3, i4, i5, str, shootBy, str2);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SingleImageCoverBitmapData)) {
            return false;
        }
        SingleImageCoverBitmapData singleImageCoverBitmapData = (SingleImageCoverBitmapData) obj;
        return Intrinsics.areEqual(this.sourcePath, singleImageCoverBitmapData.sourcePath) && this.itemCoverWidth == singleImageCoverBitmapData.itemCoverWidth && this.id == singleImageCoverBitmapData.id && this.date == singleImageCoverBitmapData.date && this.mediaType == singleImageCoverBitmapData.mediaType && this.srcWidth == singleImageCoverBitmapData.srcWidth && this.srcHeight == singleImageCoverBitmapData.srcHeight && Intrinsics.areEqual(this.previewBitmapUri, singleImageCoverBitmapData.previewBitmapUri) && Intrinsics.areEqual(this.shootBy, singleImageCoverBitmapData.shootBy) && Intrinsics.areEqual(this.packUUID, singleImageCoverBitmapData.packUUID);
    }

    public int hashCode() {
        int iHashCode = ((((this.sourcePath.hashCode() * 31) + this.itemCoverWidth) * 31) + this.id) * 31;
        long j = this.date;
        int i = (((((((iHashCode + ((int) (j ^ (j >>> 32)))) * 31) + this.mediaType) * 31) + this.srcWidth) * 31) + this.srcHeight) * 31;
        String str = this.previewBitmapUri;
        int iHashCode2 = (((i + (str == null ? 0 : str.hashCode())) * 31) + this.shootBy.hashCode()) * 31;
        String str2 = this.packUUID;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SingleImageCoverBitmapData(sourcePath=");
        sb.append(this.sourcePath);
        sb.append(", itemCoverWidth=");
        sb.append(this.itemCoverWidth);
        sb.append(", id=");
        sb.append(this.id);
        sb.append(", date=");
        sb.append(this.date);
        sb.append(", mediaType=");
        sb.append(this.mediaType);
        sb.append(", srcWidth=");
        sb.append(this.srcWidth);
        sb.append(", srcHeight=");
        sb.append(this.srcHeight);
        sb.append(", previewBitmapUri=");
        sb.append(this.previewBitmapUri);
        sb.append(", shootBy=");
        sb.append(this.shootBy);
        sb.append(", packUUID=");
        sb.append(this.packUUID);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.sourcePath);
        dest.writeInt(this.itemCoverWidth);
        dest.writeInt(this.id);
        dest.writeLong(this.date);
        dest.writeInt(this.mediaType);
        dest.writeInt(this.srcWidth);
        dest.writeInt(this.srcHeight);
        dest.writeString(this.previewBitmapUri);
        dest.writeString(this.shootBy);
        dest.writeString(this.packUUID);
    }

    public final long getDate() {
        return this.date;
    }

    public final int getId() {
        return this.id;
    }

    public final int getItemCoverWidth() {
        return this.itemCoverWidth;
    }

    public final int getMediaType() {
        return this.mediaType;
    }

    public final String getPackUUID() {
        return this.packUUID;
    }

    public final String getPreviewBitmapUri() {
        return this.previewBitmapUri;
    }

    public final String getShootBy() {
        return this.shootBy;
    }

    public final String getSourcePath() {
        return this.sourcePath;
    }

    public final int getSrcHeight() {
        return this.srcHeight;
    }

    public final int getSrcWidth() {
        return this.srcWidth;
    }

    public final boolean fromGLCache() {
        return Intrinsics.areEqual(this.shootBy, "gl_cache");
    }

    public final void setPackUUID(String str) {
        this.packUUID = str;
    }

    public final void exportOriginBitmapToLocal(C0S1H editor) throws InterruptedException {
        String str;
        Intrinsics.checkNotNullParameter(editor, "editor");
        if (fromGLCache() && (str = this.sourcePath) != null && str.length() != 0) {
            if (FileUtils.LIZJ(this.sourcePath)) {
                C0RLD c0rld = Companion;
                String str2 = this.sourcePath;
                c0rld.getClass();
                C0RLD.LIZ(str2, true, "", true, 0L, false);
                C519800KJz.LIZ("gl_cache", "origin file exist, skip export origin bitmap");
                return;
            }
            CountDownLatch countDownLatch = new CountDownLatch(1);
            C715310Ruw.LIZLLL("exportOriginBitmapToLocal", editor, new ALambdaS491S0200000_18(this, countDownLatch, 285));
            countDownLatch.await();
        }
    }

    public SingleImageCoverBitmapData(String sourcePath, int i, int i2, long j, int i3, int i4, int i5, String str, String shootBy, String str2) {
        Intrinsics.checkNotNullParameter(sourcePath, "sourcePath");
        Intrinsics.checkNotNullParameter(shootBy, "shootBy");
        this.sourcePath = sourcePath;
        this.itemCoverWidth = i;
        this.id = i2;
        this.date = j;
        this.mediaType = i3;
        this.srcWidth = i4;
        this.srcHeight = i5;
        this.previewBitmapUri = str;
        this.shootBy = shootBy;
        this.packUUID = str2;
    }
}
