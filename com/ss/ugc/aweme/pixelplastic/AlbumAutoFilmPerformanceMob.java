package com.ss.ugc.aweme.pixelplastic;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.pixelplastic.AlbumAutoFilmPerformanceMob;
import com.ss.ugc.aweme.pixelplastic.GenericFeatureMobParams;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class AlbumAutoFilmPerformanceMob implements Parcelable, Serializable {
    public static final Parcelable.Creator<AlbumAutoFilmPerformanceMob> CREATOR = new Parcelable.Creator<AlbumAutoFilmPerformanceMob>() { // from class: X.0yo9
        @Override // android.os.Parcelable.Creator
        public final AlbumAutoFilmPerformanceMob[] newArray(int i) {
            return new AlbumAutoFilmPerformanceMob[i];
        }

        @Override // android.os.Parcelable.Creator
        public final AlbumAutoFilmPerformanceMob createFromParcel(Parcel parcel) {
            ArrayList arrayList;
            GenericFeatureMobParams genericFeatureMobParamsCreateFromParcel;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            long j = parcel.readLong();
            long j2 = parcel.readLong();
            long j3 = parcel.readLong();
            long j4 = parcel.readLong();
            long j5 = parcel.readLong();
            long j6 = parcel.readLong();
            long j7 = parcel.readLong();
            long j8 = parcel.readLong();
            long j9 = parcel.readLong();
            long j10 = parcel.readLong();
            long j11 = parcel.readLong();
            long j12 = parcel.readLong();
            long j13 = parcel.readLong();
            long j14 = parcel.readLong();
            long j15 = parcel.readLong();
            int i = parcel.readInt();
            int i2 = parcel.readInt();
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int i3 = parcel.readInt();
                arrayList = new ArrayList(i3);
                for (int i4 = 0; i4 != i3; i4++) {
                    arrayList.add(Integer.valueOf(parcel.readInt()));
                }
            }
            int i5 = parcel.readInt();
            int i6 = parcel.readInt();
            int i7 = parcel.readInt();
            int i8 = parcel.readInt();
            int i9 = parcel.readInt();
            if (parcel.readInt() == 0) {
                genericFeatureMobParamsCreateFromParcel = null;
            } else {
                genericFeatureMobParamsCreateFromParcel = GenericFeatureMobParams.CREATOR.createFromParcel(parcel);
            }
            return new AlbumAutoFilmPerformanceMob(j, j2, j3, j4, j5, j6, j7, j8, j9, j10, j11, j12, j13, j14, j15, i, i2, arrayList, i5, i6, i7, i8, i9, genericFeatureMobParamsCreateFromParcel, parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readLong());
        }
    };

    @SerializedName("force_use_cache")
    public int forceUseCache;

    @SerializedName("force_use_NO_preprocess")
    public int forceUseNoPreprocess;

    @SerializedName("feature_extract_params")
    public GenericFeatureMobParams genericFeatureMobParams;

    @SerializedName("is_tarot_feature_extract_fail")
    public int isTarotFeatureExtractFail;

    @SerializedName("is_tarot_feature_extract_timeout")
    public int isTarotFeatureExtractTimeout;

    @SerializedName("is_template_hit_cache")
    public int isTemplateHitCache;

    @SerializedName("is_use_tarot_feature_extract")
    public int isUseTarotFeatureExtract;

    @SerializedName("network_speed")
    public int networkSpeed;

    @SerializedName("network_type")
    public int networkType;

    @SerializedName("pic_cnt")
    public int picCnt;

    @SerializedName("template_resource_size")
    public long resourceSize;

    @SerializedName("retry_times")
    public int retryTimes;

    @SerializedName("timestamp_apply_template_end")
    public long timestampApplyTemplateEnd;

    @SerializedName("timestamp_apply_template_start")
    public long timestampApplyTemplateStart;

    @SerializedName("timestamp_download_first_end")
    public long timestampDownloadFirstEnd;

    @SerializedName("timestamp_download_first_start")
    public long timestampDownloadFirstStart;

    @SerializedName("timestamp_edit_first_frame")
    public long timestampEditFirstFrame;

    @SerializedName("timestamp_go_edit")
    public long timestampGoEdit;

    @SerializedName("timestamp_start")
    public long timestampStart;

    @SerializedName("timestamp_start_fetch_list_end")
    public long timestampStartFetchListEnd;

    @SerializedName("timestamp_start_fetch_list_feature_end")
    public long timestampStartFetchListFeatureEnd;

    @SerializedName("timestamp_start_fetch_list_feature_start")
    public long timestampStartFetchListFeatureStart;

    @SerializedName("timestamp_start_fetch_list_start")
    public long timestampStartFetchListStart;

    @SerializedName("timestamp_start_list_all_end")
    public long timestampStartListAllEnd;

    @SerializedName("timestamp_start_list_all_start")
    public long timestampStartListAllStart;

    @SerializedName("timestamp_tarot_process_end")
    public long timestampTarotProcessEnd;

    @SerializedName("timestamp_tarot_process_start")
    public long timestampTarotProcessStart;

    @SerializedName("video_cnt")
    public int videoCnt;

    @SerializedName("video_duration")
    public List<Integer> videoDuration;

    @SerializedName("weak_network_adjust_use_index")
    public int weakNetworkAdjustUseIndex;

    public final AlbumAutoFilmPerformanceMob copy(long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10, long j11, long j12, long j13, long j14, long j15, int i, int i2, List<Integer> list, int i3, int i4, int i5, int i6, int i7, GenericFeatureMobParams genericFeatureMobParams, int i8, int i9, int i10, int i11, int i12, long j16) {
        return new AlbumAutoFilmPerformanceMob(j, j2, j3, j4, j5, j6, j7, j8, j9, j10, j11, j12, j13, j14, j15, i, i2, list, i3, i4, i5, i6, i7, genericFeatureMobParams, i8, i9, i10, i11, i12, j16);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AlbumAutoFilmPerformanceMob)) {
            return false;
        }
        AlbumAutoFilmPerformanceMob albumAutoFilmPerformanceMob = (AlbumAutoFilmPerformanceMob) obj;
        return this.timestampStart == albumAutoFilmPerformanceMob.timestampStart && this.timestampTarotProcessStart == albumAutoFilmPerformanceMob.timestampTarotProcessStart && this.timestampTarotProcessEnd == albumAutoFilmPerformanceMob.timestampTarotProcessEnd && this.timestampStartFetchListFeatureStart == albumAutoFilmPerformanceMob.timestampStartFetchListFeatureStart && this.timestampStartFetchListFeatureEnd == albumAutoFilmPerformanceMob.timestampStartFetchListFeatureEnd && this.timestampStartFetchListStart == albumAutoFilmPerformanceMob.timestampStartFetchListStart && this.timestampStartFetchListEnd == albumAutoFilmPerformanceMob.timestampStartFetchListEnd && this.timestampStartListAllStart == albumAutoFilmPerformanceMob.timestampStartListAllStart && this.timestampStartListAllEnd == albumAutoFilmPerformanceMob.timestampStartListAllEnd && this.timestampDownloadFirstStart == albumAutoFilmPerformanceMob.timestampDownloadFirstStart && this.timestampDownloadFirstEnd == albumAutoFilmPerformanceMob.timestampDownloadFirstEnd && this.timestampApplyTemplateStart == albumAutoFilmPerformanceMob.timestampApplyTemplateStart && this.timestampApplyTemplateEnd == albumAutoFilmPerformanceMob.timestampApplyTemplateEnd && this.timestampEditFirstFrame == albumAutoFilmPerformanceMob.timestampEditFirstFrame && this.timestampGoEdit == albumAutoFilmPerformanceMob.timestampGoEdit && this.retryTimes == albumAutoFilmPerformanceMob.retryTimes && this.videoCnt == albumAutoFilmPerformanceMob.videoCnt && Intrinsics.areEqual(this.videoDuration, albumAutoFilmPerformanceMob.videoDuration) && this.picCnt == albumAutoFilmPerformanceMob.picCnt && this.weakNetworkAdjustUseIndex == albumAutoFilmPerformanceMob.weakNetworkAdjustUseIndex && this.networkType == albumAutoFilmPerformanceMob.networkType && this.networkSpeed == albumAutoFilmPerformanceMob.networkSpeed && this.isTemplateHitCache == albumAutoFilmPerformanceMob.isTemplateHitCache && Intrinsics.areEqual(this.genericFeatureMobParams, albumAutoFilmPerformanceMob.genericFeatureMobParams) && this.isTarotFeatureExtractFail == albumAutoFilmPerformanceMob.isTarotFeatureExtractFail && this.isTarotFeatureExtractTimeout == albumAutoFilmPerformanceMob.isTarotFeatureExtractTimeout && this.isUseTarotFeatureExtract == albumAutoFilmPerformanceMob.isUseTarotFeatureExtract && this.forceUseCache == albumAutoFilmPerformanceMob.forceUseCache && this.forceUseNoPreprocess == albumAutoFilmPerformanceMob.forceUseNoPreprocess && this.resourceSize == albumAutoFilmPerformanceMob.resourceSize;
    }

    public int hashCode() {
        long j = this.timestampStart;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        long j2 = this.timestampTarotProcessStart;
        int i2 = (i + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        long j3 = this.timestampTarotProcessEnd;
        int i3 = (i2 + ((int) (j3 ^ (j3 >>> 32)))) * 31;
        long j4 = this.timestampStartFetchListFeatureStart;
        int i4 = (i3 + ((int) (j4 ^ (j4 >>> 32)))) * 31;
        long j5 = this.timestampStartFetchListFeatureEnd;
        int i5 = (i4 + ((int) (j5 ^ (j5 >>> 32)))) * 31;
        long j6 = this.timestampStartFetchListStart;
        int i6 = (i5 + ((int) (j6 ^ (j6 >>> 32)))) * 31;
        long j7 = this.timestampStartFetchListEnd;
        int i7 = (i6 + ((int) (j7 ^ (j7 >>> 32)))) * 31;
        long j8 = this.timestampStartListAllStart;
        int i8 = (i7 + ((int) (j8 ^ (j8 >>> 32)))) * 31;
        long j9 = this.timestampStartListAllEnd;
        int i9 = (i8 + ((int) (j9 ^ (j9 >>> 32)))) * 31;
        long j10 = this.timestampDownloadFirstStart;
        int i10 = (i9 + ((int) (j10 ^ (j10 >>> 32)))) * 31;
        long j11 = this.timestampDownloadFirstEnd;
        int i11 = (i10 + ((int) (j11 ^ (j11 >>> 32)))) * 31;
        long j12 = this.timestampApplyTemplateStart;
        int i12 = (i11 + ((int) (j12 ^ (j12 >>> 32)))) * 31;
        long j13 = this.timestampApplyTemplateEnd;
        int i13 = (i12 + ((int) (j13 ^ (j13 >>> 32)))) * 31;
        long j14 = this.timestampEditFirstFrame;
        int i14 = (i13 + ((int) (j14 ^ (j14 >>> 32)))) * 31;
        long j15 = this.timestampGoEdit;
        int i15 = (((((i14 + ((int) (j15 ^ (j15 >>> 32)))) * 31) + this.retryTimes) * 31) + this.videoCnt) * 31;
        List<Integer> list = this.videoDuration;
        int iHashCode = (((((((((((i15 + (list == null ? 0 : list.hashCode())) * 31) + this.picCnt) * 31) + this.weakNetworkAdjustUseIndex) * 31) + this.networkType) * 31) + this.networkSpeed) * 31) + this.isTemplateHitCache) * 31;
        GenericFeatureMobParams genericFeatureMobParams = this.genericFeatureMobParams;
        int iHashCode2 = (((((((((((iHashCode + (genericFeatureMobParams != null ? genericFeatureMobParams.hashCode() : 0)) * 31) + this.isTarotFeatureExtractFail) * 31) + this.isTarotFeatureExtractTimeout) * 31) + this.isUseTarotFeatureExtract) * 31) + this.forceUseCache) * 31) + this.forceUseNoPreprocess) * 31;
        long j16 = this.resourceSize;
        return iHashCode2 + ((int) ((j16 >>> 32) ^ j16));
    }

    public String toString() {
        return "AlbumAutoFilmPerformanceMob(timestampStart=" + this.timestampStart + ", timestampTarotProcessStart=" + this.timestampTarotProcessStart + ", timestampTarotProcessEnd=" + this.timestampTarotProcessEnd + ", timestampStartFetchListFeatureStart=" + this.timestampStartFetchListFeatureStart + ", timestampStartFetchListFeatureEnd=" + this.timestampStartFetchListFeatureEnd + ", timestampStartFetchListStart=" + this.timestampStartFetchListStart + ", timestampStartFetchListEnd=" + this.timestampStartFetchListEnd + ", timestampStartListAllStart=" + this.timestampStartListAllStart + ", timestampStartListAllEnd=" + this.timestampStartListAllEnd + ", timestampDownloadFirstStart=" + this.timestampDownloadFirstStart + ", timestampDownloadFirstEnd=" + this.timestampDownloadFirstEnd + ", timestampApplyTemplateStart=" + this.timestampApplyTemplateStart + ", timestampApplyTemplateEnd=" + this.timestampApplyTemplateEnd + ", timestampEditFirstFrame=" + this.timestampEditFirstFrame + ", timestampGoEdit=" + this.timestampGoEdit + ", retryTimes=" + this.retryTimes + ", videoCnt=" + this.videoCnt + ", videoDuration=" + this.videoDuration + ", picCnt=" + this.picCnt + ", weakNetworkAdjustUseIndex=" + this.weakNetworkAdjustUseIndex + ", networkType=" + this.networkType + ", networkSpeed=" + this.networkSpeed + ", isTemplateHitCache=" + this.isTemplateHitCache + ", genericFeatureMobParams=" + this.genericFeatureMobParams + ", isTarotFeatureExtractFail=" + this.isTarotFeatureExtractFail + ", isTarotFeatureExtractTimeout=" + this.isTarotFeatureExtractTimeout + ", isUseTarotFeatureExtract=" + this.isUseTarotFeatureExtract + ", forceUseCache=" + this.forceUseCache + ", forceUseNoPreprocess=" + this.forceUseNoPreprocess + ", resourceSize=" + this.resourceSize + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeLong(this.timestampStart);
        dest.writeLong(this.timestampTarotProcessStart);
        dest.writeLong(this.timestampTarotProcessEnd);
        dest.writeLong(this.timestampStartFetchListFeatureStart);
        dest.writeLong(this.timestampStartFetchListFeatureEnd);
        dest.writeLong(this.timestampStartFetchListStart);
        dest.writeLong(this.timestampStartFetchListEnd);
        dest.writeLong(this.timestampStartListAllStart);
        dest.writeLong(this.timestampStartListAllEnd);
        dest.writeLong(this.timestampDownloadFirstStart);
        dest.writeLong(this.timestampDownloadFirstEnd);
        dest.writeLong(this.timestampApplyTemplateStart);
        dest.writeLong(this.timestampApplyTemplateEnd);
        dest.writeLong(this.timestampEditFirstFrame);
        dest.writeLong(this.timestampGoEdit);
        dest.writeInt(this.retryTimes);
        dest.writeInt(this.videoCnt);
        List<Integer> list = this.videoDuration;
        if (list == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(list.size());
            Iterator<Integer> it = list.iterator();
            while (it.hasNext()) {
                dest.writeInt(it.next().intValue());
            }
        }
        dest.writeInt(this.picCnt);
        dest.writeInt(this.weakNetworkAdjustUseIndex);
        dest.writeInt(this.networkType);
        dest.writeInt(this.networkSpeed);
        dest.writeInt(this.isTemplateHitCache);
        GenericFeatureMobParams genericFeatureMobParams = this.genericFeatureMobParams;
        if (genericFeatureMobParams == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            genericFeatureMobParams.writeToParcel(dest, i);
        }
        dest.writeInt(this.isTarotFeatureExtractFail);
        dest.writeInt(this.isTarotFeatureExtractTimeout);
        dest.writeInt(this.isUseTarotFeatureExtract);
        dest.writeInt(this.forceUseCache);
        dest.writeInt(this.forceUseNoPreprocess);
        dest.writeLong(this.resourceSize);
    }

    public final int getForceUseCache() {
        return this.forceUseCache;
    }

    public final int getForceUseNoPreprocess() {
        return this.forceUseNoPreprocess;
    }

    public final GenericFeatureMobParams getGenericFeatureMobParams() {
        return this.genericFeatureMobParams;
    }

    public final int getNetworkSpeed() {
        return this.networkSpeed;
    }

    public final int getNetworkType() {
        return this.networkType;
    }

    public final int getPicCnt() {
        return this.picCnt;
    }

    public final long getResourceSize() {
        return this.resourceSize;
    }

    public final int getRetryTimes() {
        return this.retryTimes;
    }

    public final long getTimestampApplyTemplateEnd() {
        return this.timestampApplyTemplateEnd;
    }

    public final long getTimestampApplyTemplateStart() {
        return this.timestampApplyTemplateStart;
    }

    public final long getTimestampDownloadFirstEnd() {
        return this.timestampDownloadFirstEnd;
    }

    public final long getTimestampDownloadFirstStart() {
        return this.timestampDownloadFirstStart;
    }

    public final long getTimestampEditFirstFrame() {
        return this.timestampEditFirstFrame;
    }

    public final long getTimestampGoEdit() {
        return this.timestampGoEdit;
    }

    public final long getTimestampStart() {
        return this.timestampStart;
    }

    public final long getTimestampStartFetchListEnd() {
        return this.timestampStartFetchListEnd;
    }

    public final long getTimestampStartFetchListFeatureEnd() {
        return this.timestampStartFetchListFeatureEnd;
    }

    public final long getTimestampStartFetchListFeatureStart() {
        return this.timestampStartFetchListFeatureStart;
    }

    public final long getTimestampStartFetchListStart() {
        return this.timestampStartFetchListStart;
    }

    public final long getTimestampStartListAllEnd() {
        return this.timestampStartListAllEnd;
    }

    public final long getTimestampStartListAllStart() {
        return this.timestampStartListAllStart;
    }

    public final long getTimestampTarotProcessEnd() {
        return this.timestampTarotProcessEnd;
    }

    public final long getTimestampTarotProcessStart() {
        return this.timestampTarotProcessStart;
    }

    public final int getVideoCnt() {
        return this.videoCnt;
    }

    public final List<Integer> getVideoDuration() {
        return this.videoDuration;
    }

    public final int getWeakNetworkAdjustUseIndex() {
        return this.weakNetworkAdjustUseIndex;
    }

    public final int isTarotFeatureExtractFail() {
        return this.isTarotFeatureExtractFail;
    }

    public final int isTarotFeatureExtractTimeout() {
        return this.isTarotFeatureExtractTimeout;
    }

    public final int isTemplateHitCache() {
        return this.isTemplateHitCache;
    }

    public final int isUseTarotFeatureExtract() {
        return this.isUseTarotFeatureExtract;
    }

    public AlbumAutoFilmPerformanceMob() {
        this(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0, 0, CollectionsKt__CollectionsKt.emptyList(), 0, -1, -1000, -1, 0, null, 0, 0, 0, 0, 0, -1L);
    }

    public final void setForceUseCache(int i) {
        this.forceUseCache = i;
    }

    public final void setForceUseNoPreprocess(int i) {
        this.forceUseNoPreprocess = i;
    }

    public final void setGenericFeatureMobParams(GenericFeatureMobParams genericFeatureMobParams) {
        this.genericFeatureMobParams = genericFeatureMobParams;
    }

    public final void setNetworkSpeed(int i) {
        this.networkSpeed = i;
    }

    public final void setNetworkType(int i) {
        this.networkType = i;
    }

    public final void setPicCnt(int i) {
        this.picCnt = i;
    }

    public final void setResourceSize(long j) {
        this.resourceSize = j;
    }

    public final void setRetryTimes(int i) {
        this.retryTimes = i;
    }

    public final void setTarotFeatureExtractFail(int i) {
        this.isTarotFeatureExtractFail = i;
    }

    public final void setTarotFeatureExtractTimeout(int i) {
        this.isTarotFeatureExtractTimeout = i;
    }

    public final void setTemplateHitCache(int i) {
        this.isTemplateHitCache = i;
    }

    public final void setTimestampApplyTemplateEnd(long j) {
        this.timestampApplyTemplateEnd = j;
    }

    public final void setTimestampApplyTemplateStart(long j) {
        this.timestampApplyTemplateStart = j;
    }

    public final void setTimestampDownloadFirstEnd(long j) {
        this.timestampDownloadFirstEnd = j;
    }

    public final void setTimestampDownloadFirstStart(long j) {
        this.timestampDownloadFirstStart = j;
    }

    public final void setTimestampEditFirstFrame(long j) {
        this.timestampEditFirstFrame = j;
    }

    public final void setTimestampGoEdit(long j) {
        this.timestampGoEdit = j;
    }

    public final void setTimestampStart(long j) {
        this.timestampStart = j;
    }

    public final void setTimestampStartFetchListEnd(long j) {
        this.timestampStartFetchListEnd = j;
    }

    public final void setTimestampStartFetchListFeatureEnd(long j) {
        this.timestampStartFetchListFeatureEnd = j;
    }

    public final void setTimestampStartFetchListFeatureStart(long j) {
        this.timestampStartFetchListFeatureStart = j;
    }

    public final void setTimestampStartFetchListStart(long j) {
        this.timestampStartFetchListStart = j;
    }

    public final void setTimestampStartListAllEnd(long j) {
        this.timestampStartListAllEnd = j;
    }

    public final void setTimestampStartListAllStart(long j) {
        this.timestampStartListAllStart = j;
    }

    public final void setTimestampTarotProcessEnd(long j) {
        this.timestampTarotProcessEnd = j;
    }

    public final void setTimestampTarotProcessStart(long j) {
        this.timestampTarotProcessStart = j;
    }

    public final void setUseTarotFeatureExtract(int i) {
        this.isUseTarotFeatureExtract = i;
    }

    public final void setVideoCnt(int i) {
        this.videoCnt = i;
    }

    public final void setVideoDuration(List<Integer> list) {
        this.videoDuration = list;
    }

    public final void setWeakNetworkAdjustUseIndex(int i) {
        this.weakNetworkAdjustUseIndex = i;
    }

    public AlbumAutoFilmPerformanceMob(long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10, long j11, long j12, long j13, long j14, long j15, int i, int i2, List<Integer> list, int i3, int i4, int i5, int i6, int i7, GenericFeatureMobParams genericFeatureMobParams, int i8, int i9, int i10, int i11, int i12, long j16) {
        this.timestampStart = j;
        this.timestampTarotProcessStart = j2;
        this.timestampTarotProcessEnd = j3;
        this.timestampStartFetchListFeatureStart = j4;
        this.timestampStartFetchListFeatureEnd = j5;
        this.timestampStartFetchListStart = j6;
        this.timestampStartFetchListEnd = j7;
        this.timestampStartListAllStart = j8;
        this.timestampStartListAllEnd = j9;
        this.timestampDownloadFirstStart = j10;
        this.timestampDownloadFirstEnd = j11;
        this.timestampApplyTemplateStart = j12;
        this.timestampApplyTemplateEnd = j13;
        this.timestampEditFirstFrame = j14;
        this.timestampGoEdit = j15;
        this.retryTimes = i;
        this.videoCnt = i2;
        this.videoDuration = list;
        this.picCnt = i3;
        this.weakNetworkAdjustUseIndex = i4;
        this.networkType = i5;
        this.networkSpeed = i6;
        this.isTemplateHitCache = i7;
        this.genericFeatureMobParams = genericFeatureMobParams;
        this.isTarotFeatureExtractFail = i8;
        this.isTarotFeatureExtractTimeout = i9;
        this.isUseTarotFeatureExtract = i10;
        this.forceUseCache = i11;
        this.forceUseNoPreprocess = i12;
        this.resourceSize = j16;
    }
}
