package com.ss.ugc.aweme.pixelplastic;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.pixelplastic.PixelPlasticPerformanceMob;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class PixelPlasticPerformanceMob implements Parcelable, Serializable {
    public static final Parcelable.Creator<PixelPlasticPerformanceMob> CREATOR = new Parcelable.Creator<PixelPlasticPerformanceMob>() { // from class: X.0ksd
        @Override // android.os.Parcelable.Creator
        public final PixelPlasticPerformanceMob[] newArray(int i) {
            return new PixelPlasticPerformanceMob[i];
        }

        @Override // android.os.Parcelable.Creator
        public final PixelPlasticPerformanceMob createFromParcel(Parcel parcel) {
            boolean z;
            boolean z2;
            boolean z3;
            boolean z4;
            boolean z5;
            boolean z6;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            long j = parcel.readLong();
            long j2 = parcel.readLong();
            long j3 = parcel.readLong();
            long j4 = parcel.readLong();
            if (parcel.readInt() != 0) {
                z = true;
            } else {
                z = false;
            }
            long j5 = parcel.readLong();
            if (parcel.readInt() != 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            int i = parcel.readInt();
            long j6 = parcel.readLong();
            if (parcel.readInt() != 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (parcel.readInt() != 0) {
                z4 = true;
            } else {
                z4 = false;
            }
            String string = parcel.readString();
            long j7 = parcel.readLong();
            if (parcel.readInt() != 0) {
                z5 = true;
            } else {
                z5 = false;
            }
            long j8 = parcel.readLong();
            long j9 = parcel.readLong();
            String string2 = parcel.readString();
            long j10 = parcel.readLong();
            if (parcel.readInt() != 0) {
                z6 = true;
            } else {
                z6 = false;
            }
            return new PixelPlasticPerformanceMob(j, j2, j3, j4, z, j5, z2, i, j6, z3, z4, string, j7, z5, j8, j9, string2, j10, z6, parcel.readString(), parcel.readLong(), parcel.readLong(), parcel.readLong(), parcel.readLong());
        }
    };

    @SerializedName("aigc_duration")
    public long aigcDuration;

    @SerializedName("aigc_error_msg")
    public String aigcErrorMsg;

    @SerializedName("aigc_success")
    public boolean aigcSuccess;

    @SerializedName("apply_model_success")
    public long applyModelDuration;

    @SerializedName("apply_model_status")
    public int applyModelStatus;

    @SerializedName("download_end_time")
    public long downloadEndTime;

    @SerializedName("download_model_duration")
    public long downloadModelDuration;

    @SerializedName("download_model_hit_cache")
    public boolean downloadModelHitCache;

    @SerializedName("download_start_time")
    public long downloadStartTime;

    @SerializedName("album_fetch_model_duration")
    public long fetchModelInfo;

    @SerializedName("is_note_template")
    public boolean isNoteTemplate;

    @SerializedName("mv_ability")
    public String mvAbility;

    @SerializedName("prepare_error_msg")
    public String prepareErrorMsg;

    @SerializedName("prepare_for_preset_duration")
    public long prepareForPresetDuration;

    @SerializedName("prepare_need")
    public boolean prepareNeed;

    @SerializedName("prepare_success")
    public boolean prepareSuccess;

    @SerializedName("template_resource_size")
    public long resourceSize;

    @SerializedName("start_album_to_edit")
    public long startAlbumToEdit;

    @SerializedName("start_time_to_album")
    public final long startTimeToAlbum;

    @SerializedName("tarot_prepare_duration")
    public long tarotPrepareDuration;

    @SerializedName("tarot_prepare_success")
    public boolean tarotPrepareSuccess;

    @SerializedName("timestamp_apply_template_end")
    public long timestampApplyTemplateEnd;

    @SerializedName("timestamp_apply_template_start")
    public long timestampApplyTemplateStart;

    @SerializedName("timestamp_edit_first_frame")
    public long timestampEditFirstFrame;

    public final PixelPlasticPerformanceMob copy(long j, long j2, long j3, long j4, boolean z, long j5, boolean z2, int i, long j6, boolean z3, boolean z4, String prepareErrorMsg, long j7, boolean z5, long j8, long j9, String str, long j10, boolean z6, String str2, long j11, long j12, long j13, long j14) {
        Intrinsics.checkNotNullParameter(prepareErrorMsg, "prepareErrorMsg");
        return new PixelPlasticPerformanceMob(j, j2, j3, j4, z, j5, z2, i, j6, z3, z4, prepareErrorMsg, j7, z5, j8, j9, str, j10, z6, str2, j11, j12, j13, j14);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PixelPlasticPerformanceMob)) {
            return false;
        }
        PixelPlasticPerformanceMob pixelPlasticPerformanceMob = (PixelPlasticPerformanceMob) obj;
        return this.startTimeToAlbum == pixelPlasticPerformanceMob.startTimeToAlbum && this.fetchModelInfo == pixelPlasticPerformanceMob.fetchModelInfo && this.startAlbumToEdit == pixelPlasticPerformanceMob.startAlbumToEdit && this.downloadModelDuration == pixelPlasticPerformanceMob.downloadModelDuration && this.downloadModelHitCache == pixelPlasticPerformanceMob.downloadModelHitCache && this.tarotPrepareDuration == pixelPlasticPerformanceMob.tarotPrepareDuration && this.tarotPrepareSuccess == pixelPlasticPerformanceMob.tarotPrepareSuccess && this.applyModelStatus == pixelPlasticPerformanceMob.applyModelStatus && this.applyModelDuration == pixelPlasticPerformanceMob.applyModelDuration && this.prepareNeed == pixelPlasticPerformanceMob.prepareNeed && this.prepareSuccess == pixelPlasticPerformanceMob.prepareSuccess && Intrinsics.areEqual(this.prepareErrorMsg, pixelPlasticPerformanceMob.prepareErrorMsg) && this.prepareForPresetDuration == pixelPlasticPerformanceMob.prepareForPresetDuration && this.isNoteTemplate == pixelPlasticPerformanceMob.isNoteTemplate && this.timestampApplyTemplateStart == pixelPlasticPerformanceMob.timestampApplyTemplateStart && this.timestampApplyTemplateEnd == pixelPlasticPerformanceMob.timestampApplyTemplateEnd && Intrinsics.areEqual(this.mvAbility, pixelPlasticPerformanceMob.mvAbility) && this.aigcDuration == pixelPlasticPerformanceMob.aigcDuration && this.aigcSuccess == pixelPlasticPerformanceMob.aigcSuccess && Intrinsics.areEqual(this.aigcErrorMsg, pixelPlasticPerformanceMob.aigcErrorMsg) && this.timestampEditFirstFrame == pixelPlasticPerformanceMob.timestampEditFirstFrame && this.downloadStartTime == pixelPlasticPerformanceMob.downloadStartTime && this.downloadEndTime == pixelPlasticPerformanceMob.downloadEndTime && this.resourceSize == pixelPlasticPerformanceMob.resourceSize;
    }

    public int hashCode() {
        long j = this.startTimeToAlbum;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        long j2 = this.fetchModelInfo;
        int i2 = (i + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        long j3 = this.startAlbumToEdit;
        int i3 = (i2 + ((int) (j3 ^ (j3 >>> 32)))) * 31;
        long j4 = this.downloadModelDuration;
        int i4 = (i3 + ((int) (j4 ^ (j4 >>> 32)))) * 31;
        int i5 = this.downloadModelHitCache ? 1231 : 1237;
        long j5 = this.tarotPrepareDuration;
        int i6 = (((((((i4 + i5) * 31) + ((int) (j5 ^ (j5 >>> 32)))) * 31) + (this.tarotPrepareSuccess ? 1231 : 1237)) * 31) + this.applyModelStatus) * 31;
        long j6 = this.applyModelDuration;
        int iHashCode = (((((((i6 + ((int) (j6 ^ (j6 >>> 32)))) * 31) + (this.prepareNeed ? 1231 : 1237)) * 31) + (this.prepareSuccess ? 1231 : 1237)) * 31) + this.prepareErrorMsg.hashCode()) * 31;
        long j7 = this.prepareForPresetDuration;
        int i7 = (iHashCode + ((int) (j7 ^ (j7 >>> 32)))) * 31;
        int i8 = this.isNoteTemplate ? 1231 : 1237;
        long j8 = this.timestampApplyTemplateStart;
        int i9 = (((i7 + i8) * 31) + ((int) (j8 ^ (j8 >>> 32)))) * 31;
        long j9 = this.timestampApplyTemplateEnd;
        int i10 = (i9 + ((int) (j9 ^ (j9 >>> 32)))) * 31;
        String str = this.mvAbility;
        int iHashCode2 = str == null ? 0 : str.hashCode();
        long j10 = this.aigcDuration;
        int i11 = (((((i10 + iHashCode2) * 31) + ((int) (j10 ^ (j10 >>> 32)))) * 31) + (this.aigcSuccess ? 1231 : 1237)) * 31;
        String str2 = this.aigcErrorMsg;
        int iHashCode3 = str2 != null ? str2.hashCode() : 0;
        long j11 = this.timestampEditFirstFrame;
        int i12 = (((i11 + iHashCode3) * 31) + ((int) (j11 ^ (j11 >>> 32)))) * 31;
        long j12 = this.downloadStartTime;
        int i13 = (i12 + ((int) (j12 ^ (j12 >>> 32)))) * 31;
        long j13 = this.downloadEndTime;
        long j14 = this.resourceSize;
        return ((i13 + ((int) (j13 ^ (j13 >>> 32)))) * 31) + ((int) ((j14 >>> 32) ^ j14));
    }

    public String toString() {
        return "PixelPlasticPerformanceMob(startTimeToAlbum=" + this.startTimeToAlbum + ", fetchModelInfo=" + this.fetchModelInfo + ", startAlbumToEdit=" + this.startAlbumToEdit + ", downloadModelDuration=" + this.downloadModelDuration + ", downloadModelHitCache=" + this.downloadModelHitCache + ", tarotPrepareDuration=" + this.tarotPrepareDuration + ", tarotPrepareSuccess=" + this.tarotPrepareSuccess + ", applyModelStatus=" + this.applyModelStatus + ", applyModelDuration=" + this.applyModelDuration + ", prepareNeed=" + this.prepareNeed + ", prepareSuccess=" + this.prepareSuccess + ", prepareErrorMsg=" + this.prepareErrorMsg + ", prepareForPresetDuration=" + this.prepareForPresetDuration + ", isNoteTemplate=" + this.isNoteTemplate + ", timestampApplyTemplateStart=" + this.timestampApplyTemplateStart + ", timestampApplyTemplateEnd=" + this.timestampApplyTemplateEnd + ", mvAbility=" + this.mvAbility + ", aigcDuration=" + this.aigcDuration + ", aigcSuccess=" + this.aigcSuccess + ", aigcErrorMsg=" + this.aigcErrorMsg + ", timestampEditFirstFrame=" + this.timestampEditFirstFrame + ", downloadStartTime=" + this.downloadStartTime + ", downloadEndTime=" + this.downloadEndTime + ", resourceSize=" + this.resourceSize + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeLong(this.startTimeToAlbum);
        dest.writeLong(this.fetchModelInfo);
        dest.writeLong(this.startAlbumToEdit);
        dest.writeLong(this.downloadModelDuration);
        dest.writeInt(this.downloadModelHitCache ? 1 : 0);
        dest.writeLong(this.tarotPrepareDuration);
        dest.writeInt(this.tarotPrepareSuccess ? 1 : 0);
        dest.writeInt(this.applyModelStatus);
        dest.writeLong(this.applyModelDuration);
        dest.writeInt(this.prepareNeed ? 1 : 0);
        dest.writeInt(this.prepareSuccess ? 1 : 0);
        dest.writeString(this.prepareErrorMsg);
        dest.writeLong(this.prepareForPresetDuration);
        dest.writeInt(this.isNoteTemplate ? 1 : 0);
        dest.writeLong(this.timestampApplyTemplateStart);
        dest.writeLong(this.timestampApplyTemplateEnd);
        dest.writeString(this.mvAbility);
        dest.writeLong(this.aigcDuration);
        dest.writeInt(this.aigcSuccess ? 1 : 0);
        dest.writeString(this.aigcErrorMsg);
        dest.writeLong(this.timestampEditFirstFrame);
        dest.writeLong(this.downloadStartTime);
        dest.writeLong(this.downloadEndTime);
        dest.writeLong(this.resourceSize);
    }

    public final long getAigcDuration() {
        return this.aigcDuration;
    }

    public final String getAigcErrorMsg() {
        return this.aigcErrorMsg;
    }

    public final boolean getAigcSuccess() {
        return this.aigcSuccess;
    }

    public final long getApplyModelDuration() {
        return this.applyModelDuration;
    }

    public final int getApplyModelStatus() {
        return this.applyModelStatus;
    }

    public final long getDownloadEndTime() {
        return this.downloadEndTime;
    }

    public final long getDownloadModelDuration() {
        return this.downloadModelDuration;
    }

    public final boolean getDownloadModelHitCache() {
        return this.downloadModelHitCache;
    }

    public final long getDownloadStartTime() {
        return this.downloadStartTime;
    }

    public final long getFetchModelInfo() {
        return this.fetchModelInfo;
    }

    public final String getMvAbility() {
        return this.mvAbility;
    }

    public final String getPrepareErrorMsg() {
        return this.prepareErrorMsg;
    }

    public final long getPrepareForPresetDuration() {
        return this.prepareForPresetDuration;
    }

    public final boolean getPrepareNeed() {
        return this.prepareNeed;
    }

    public final boolean getPrepareSuccess() {
        return this.prepareSuccess;
    }

    public final long getResourceSize() {
        return this.resourceSize;
    }

    public final long getStartAlbumToEdit() {
        return this.startAlbumToEdit;
    }

    public final long getStartTimeToAlbum() {
        return this.startTimeToAlbum;
    }

    public final long getTarotPrepareDuration() {
        return this.tarotPrepareDuration;
    }

    public final boolean getTarotPrepareSuccess() {
        return this.tarotPrepareSuccess;
    }

    public final long getTimestampApplyTemplateEnd() {
        return this.timestampApplyTemplateEnd;
    }

    public final long getTimestampApplyTemplateStart() {
        return this.timestampApplyTemplateStart;
    }

    public final long getTimestampEditFirstFrame() {
        return this.timestampEditFirstFrame;
    }

    public final boolean isNoteTemplate() {
        return this.isNoteTemplate;
    }

    public PixelPlasticPerformanceMob() {
        this(0L, 0L, 0L, 0L, false, 0L, false, 0, 0L, false, false, "", 0L, false, 0L, 0L, "", 0L, false, "", 0L, 0L, 0L, -1L);
    }

    public final void setAigcDuration(long j) {
        this.aigcDuration = j;
    }

    public final void setAigcErrorMsg(String str) {
        this.aigcErrorMsg = str;
    }

    public final void setAigcSuccess(boolean z) {
        this.aigcSuccess = z;
    }

    public final void setApplyModelDuration(long j) {
        this.applyModelDuration = j;
    }

    public final void setApplyModelStatus(int i) {
        this.applyModelStatus = i;
    }

    public final void setDownloadEndTime(long j) {
        this.downloadEndTime = j;
    }

    public final void setDownloadModelDuration(long j) {
        this.downloadModelDuration = j;
    }

    public final void setDownloadModelHitCache(boolean z) {
        this.downloadModelHitCache = z;
    }

    public final void setDownloadStartTime(long j) {
        this.downloadStartTime = j;
    }

    public final void setFetchModelInfo(long j) {
        this.fetchModelInfo = j;
    }

    public final void setMvAbility(String str) {
        this.mvAbility = str;
    }

    public final void setNoteTemplate(boolean z) {
        this.isNoteTemplate = z;
    }

    public final void setPrepareForPresetDuration(long j) {
        this.prepareForPresetDuration = j;
    }

    public final void setPrepareNeed(boolean z) {
        this.prepareNeed = z;
    }

    public final void setPrepareSuccess(boolean z) {
        this.prepareSuccess = z;
    }

    public final void setResourceSize(long j) {
        this.resourceSize = j;
    }

    public final void setStartAlbumToEdit(long j) {
        this.startAlbumToEdit = j;
    }

    public final void setTarotPrepareDuration(long j) {
        this.tarotPrepareDuration = j;
    }

    public final void setTarotPrepareSuccess(boolean z) {
        this.tarotPrepareSuccess = z;
    }

    public final void setTimestampApplyTemplateEnd(long j) {
        this.timestampApplyTemplateEnd = j;
    }

    public final void setTimestampApplyTemplateStart(long j) {
        this.timestampApplyTemplateStart = j;
    }

    public final void setTimestampEditFirstFrame(long j) {
        this.timestampEditFirstFrame = j;
    }

    public final void setPrepareErrorMsg(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.prepareErrorMsg = str;
    }

    public PixelPlasticPerformanceMob(long j, long j2, long j3, long j4, boolean z, long j5, boolean z2, int i, long j6, boolean z3, boolean z4, String prepareErrorMsg, long j7, boolean z5, long j8, long j9, String str, long j10, boolean z6, String str2, long j11, long j12, long j13, long j14) {
        Intrinsics.checkNotNullParameter(prepareErrorMsg, "prepareErrorMsg");
        this.startTimeToAlbum = j;
        this.fetchModelInfo = j2;
        this.startAlbumToEdit = j3;
        this.downloadModelDuration = j4;
        this.downloadModelHitCache = z;
        this.tarotPrepareDuration = j5;
        this.tarotPrepareSuccess = z2;
        this.applyModelStatus = i;
        this.applyModelDuration = j6;
        this.prepareNeed = z3;
        this.prepareSuccess = z4;
        this.prepareErrorMsg = prepareErrorMsg;
        this.prepareForPresetDuration = j7;
        this.isNoteTemplate = z5;
        this.timestampApplyTemplateStart = j8;
        this.timestampApplyTemplateEnd = j9;
        this.mvAbility = str;
        this.aigcDuration = j10;
        this.aigcSuccess = z6;
        this.aigcErrorMsg = str2;
        this.timestampEditFirstFrame = j11;
        this.downloadStartTime = j12;
        this.downloadEndTime = j13;
        this.resourceSize = j14;
    }
}
