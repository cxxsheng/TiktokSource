package com.ss.android.ugc.aweme.shortvideo.edit;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.shortvideo.edit.ShootStageModel;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class ShootStageModel implements Parcelable, Serializable {
    public static final Parcelable.Creator<ShootStageModel> CREATOR = new Parcelable.Creator<ShootStageModel>() { // from class: X.0RX5
        @Override // android.os.Parcelable.Creator
        public final ShootStageModel[] newArray(int i) {
            return new ShootStageModel[i];
        }

        @Override // android.os.Parcelable.Creator
        public final ShootStageModel createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new ShootStageModel(parcel.readLong(), parcel.readLong(), parcel.readLong(), parcel.readLong(), parcel.readLong(), parcel.readLong(), parcel.readLong(), parcel.readLong(), parcel.readLong(), parcel.readLong(), parcel.readLong(), parcel.readLong());
        }
    };
    public long assembleIntentEndTime;
    public long assembleIntentStartTime;
    public long extractFrameEndTime;
    public long extractFrameStartTime;
    public long postAssembleIntentEndTime;
    public long postAssembleIntentStartTime;
    public long preAssembleIntentEndTime;
    public long preAssembleIntentStartTime;
    public long saveBitmapEndTime;
    public long saveBitmapStartTime;
    public long shootScreenEndTime;
    public long shootScreenStartTime;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeLong(this.shootScreenStartTime);
        dest.writeLong(this.shootScreenEndTime);
        dest.writeLong(this.saveBitmapStartTime);
        dest.writeLong(this.saveBitmapEndTime);
        dest.writeLong(this.extractFrameStartTime);
        dest.writeLong(this.extractFrameEndTime);
        dest.writeLong(this.assembleIntentStartTime);
        dest.writeLong(this.assembleIntentEndTime);
        dest.writeLong(this.preAssembleIntentStartTime);
        dest.writeLong(this.preAssembleIntentEndTime);
        dest.writeLong(this.postAssembleIntentStartTime);
        dest.writeLong(this.postAssembleIntentEndTime);
    }

    public final long getAssembleIntentEndTime() {
        return this.assembleIntentEndTime;
    }

    public final long getAssembleIntentStartTime() {
        return this.assembleIntentStartTime;
    }

    public final long getExtractFrameEndTime() {
        return this.extractFrameEndTime;
    }

    public final long getExtractFrameStartTime() {
        return this.extractFrameStartTime;
    }

    public final long getPostAssembleIntentEndTime() {
        return this.postAssembleIntentEndTime;
    }

    public final long getPostAssembleIntentStartTime() {
        return this.postAssembleIntentStartTime;
    }

    public final long getPreAssembleIntentEndTime() {
        return this.preAssembleIntentEndTime;
    }

    public final long getPreAssembleIntentStartTime() {
        return this.preAssembleIntentStartTime;
    }

    public final long getSaveBitmapEndTime() {
        return this.saveBitmapEndTime;
    }

    public final long getSaveBitmapStartTime() {
        return this.saveBitmapStartTime;
    }

    public final long getShootScreenEndTime() {
        return this.shootScreenEndTime;
    }

    public final long getShootScreenStartTime() {
        return this.shootScreenStartTime;
    }

    public final long getAssembleIntentCostTime() {
        return this.assembleIntentEndTime - this.assembleIntentStartTime;
    }

    public final long getExtractFrameCostTime() {
        return this.extractFrameEndTime - this.extractFrameStartTime;
    }

    public final long getPostAssembleIntentCostTime() {
        return this.postAssembleIntentEndTime - this.postAssembleIntentStartTime;
    }

    public final long getPreAssembleIntentCostTime() {
        return this.preAssembleIntentEndTime - this.preAssembleIntentStartTime;
    }

    public final long getSaveBitmapCostTime() {
        return this.saveBitmapEndTime - this.saveBitmapStartTime;
    }

    public final long getShootScreenCostTime() {
        return this.shootScreenEndTime - this.shootScreenStartTime;
    }

    public ShootStageModel() {
        this(-1L, -1L, -1L, -1L, -1L, -1L, -1L, -1L, -1L, -1L, -1L, -1L);
    }

    private final boolean isOldPParamValid() {
        long j = this.assembleIntentStartTime;
        if (j > 0) {
            long j2 = this.assembleIntentEndTime;
            if (j2 > 0 && j2 > j) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean isParamValid() {
        if (isCommonParamValid()) {
            if (isOldPParamValid() || isNewParamValid()) {
                return true;
            }
            return false;
        }
        return false;
    }

    private final boolean isCommonParamValid() {
        long j = this.shootScreenStartTime;
        if (j > 0) {
            long j2 = this.shootScreenEndTime;
            if (j2 > 0 && j2 > j) {
                long j3 = this.saveBitmapStartTime;
                if (j3 > 0) {
                    long j4 = this.saveBitmapEndTime;
                    if (j4 > 0 && j4 >= j3) {
                        return true;
                    }
                    return false;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    private final boolean isNewParamValid() {
        long j = this.preAssembleIntentStartTime;
        if (j > 0) {
            long j2 = this.preAssembleIntentEndTime;
            if (j2 > 0 && j2 > j) {
                long j3 = this.postAssembleIntentStartTime;
                if (j3 > 0) {
                    long j4 = this.postAssembleIntentEndTime;
                    if (j4 > 0 && j4 > j3) {
                        return true;
                    }
                    return false;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public final void setAssembleIntentEndTime(long j) {
        this.assembleIntentEndTime = j;
    }

    public final void setAssembleIntentStartTime(long j) {
        this.assembleIntentStartTime = j;
    }

    public final void setExtractFrameEndTime(long j) {
        this.extractFrameEndTime = j;
    }

    public final void setExtractFrameStartTime(long j) {
        this.extractFrameStartTime = j;
    }

    public final void setPostAssembleIntentEndTime(long j) {
        this.postAssembleIntentEndTime = j;
    }

    public final void setPostAssembleIntentStartTime(long j) {
        this.postAssembleIntentStartTime = j;
    }

    public final void setPreAssembleIntentEndTime(long j) {
        this.preAssembleIntentEndTime = j;
    }

    public final void setPreAssembleIntentStartTime(long j) {
        this.preAssembleIntentStartTime = j;
    }

    public final void setSaveBitmapEndTime(long j) {
        this.saveBitmapEndTime = j;
    }

    public final void setSaveBitmapStartTime(long j) {
        this.saveBitmapStartTime = j;
    }

    public final void setShootScreenEndTime(long j) {
        this.shootScreenEndTime = j;
    }

    public final void setShootScreenStartTime(long j) {
        this.shootScreenStartTime = j;
    }

    public final void setExtractFrameTime(long j, long j2) {
        this.extractFrameStartTime = j;
        this.extractFrameEndTime = j2;
    }

    public final void setPostAssembleIntentTime(long j, long j2) {
        this.postAssembleIntentStartTime = j;
        this.postAssembleIntentEndTime = j2;
    }

    public final void setPreAssembleIntentTime(long j, long j2) {
        this.preAssembleIntentStartTime = j;
        this.preAssembleIntentEndTime = j2;
    }

    public final void setSaveBitmapTime(long j, long j2) {
        this.saveBitmapStartTime = j;
        this.saveBitmapEndTime = j2;
    }

    public final void setShootScreenTime(long j, long j2) {
        this.shootScreenStartTime = j;
        this.shootScreenEndTime = j2;
    }

    public ShootStageModel(long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10, long j11, long j12) {
        this.shootScreenStartTime = j;
        this.shootScreenEndTime = j2;
        this.saveBitmapStartTime = j3;
        this.saveBitmapEndTime = j4;
        this.extractFrameStartTime = j5;
        this.extractFrameEndTime = j6;
        this.assembleIntentStartTime = j7;
        this.assembleIntentEndTime = j8;
        this.preAssembleIntentStartTime = j9;
        this.preAssembleIntentEndTime = j10;
        this.postAssembleIntentStartTime = j11;
        this.postAssembleIntentEndTime = j12;
    }
}
