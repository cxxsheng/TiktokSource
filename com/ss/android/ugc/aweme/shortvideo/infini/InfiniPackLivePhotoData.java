package com.ss.android.ugc.aweme.shortvideo.infini;

import X.C1880810yw0;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackLivePhotoData;
import com.ss.android.ugc.aweme.shortvideo.infini.draft.CCG;
import com.ss.android.ugc.aweme.shortvideo.infini.draft.SuppressSaveToDraft;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.model.LivePhotoRuntimeMode;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class InfiniPackLivePhotoData implements Parcelable, Serializable {

    @CCG(draftName = "cover_present_timestamp", owner = "huangmingfeng.ashen")
    public Long coverPresentTimestampUS;

    @CCG(draftName = "effect_id", owner = "huangmingfeng.ashen")
    public String effectId;

    @CCG(draftName = "effect_path", owner = "huangmingfeng.ashen")
    public String effectPath;

    @CCG(draftName = "image_height", owner = "huangmingfeng.ashen")
    public int imageHeight;

    @CCG(draftName = "image_rotation", owner = "huangmingfeng.ashen")
    public int imageRotation;

    @CCG(draftName = "image_source", owner = "huangmingfeng.ashen")
    public final String imageSource;

    @CCG(draftName = "image_width", owner = "huangmingfeng.ashen")
    public int imageWidth;

    @SuppressSaveToDraft
    public volatile long infoStickerDuration;

    @CCG(draftName = "mode", owner = "huangmingfeng.ashen")
    public int mode;

    @SuppressSaveToDraft
    public volatile boolean notSetSaveLocalMetaInfo;

    @CCG(draftName = "origin_path", owner = "huangmingfeng.ashen")
    public final String originPath;

    @CCG(draftName = "live_version", owner = "huangmingfeng.ashen")
    public final int version;

    @CCG(draftName = "video_duration", owner = "huangmingfeng.ashen")
    public long videoDuration;

    @CCG(draftName = "video_height", owner = "huangmingfeng.ashen")
    public int videoHeight;

    @CCG(draftName = "video_rotation", owner = "huangmingfeng.ashen")
    public int videoRotation;

    @CCG(draftName = "video_source", owner = "huangmingfeng.ashen")
    public final String videoSource;

    @CCG(draftName = "video_width", owner = "huangmingfeng.ashen")
    public int videoWidth;
    public static final C1880810yw0 Companion = new C1880810yw0();
    public static final Parcelable.Creator<InfiniPackLivePhotoData> CREATOR = new Parcelable.Creator<InfiniPackLivePhotoData>() { // from class: X.0Glt
        @Override // android.os.Parcelable.Creator
        public final InfiniPackLivePhotoData[] newArray(int i) {
            return new InfiniPackLivePhotoData[i];
        }

        @Override // android.os.Parcelable.Creator
        public final InfiniPackLivePhotoData createFromParcel(Parcel parcel) {
            Long lValueOf;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            int i = parcel.readInt();
            int i2 = parcel.readInt();
            long j = parcel.readLong();
            int i3 = parcel.readInt();
            String string2 = parcel.readString();
            int i4 = parcel.readInt();
            int i5 = parcel.readInt();
            int i6 = parcel.readInt();
            if (parcel.readInt() == 0) {
                lValueOf = null;
            } else {
                lValueOf = Long.valueOf(parcel.readLong());
            }
            return new InfiniPackLivePhotoData(string, i, i2, j, i3, string2, i4, i5, i6, lValueOf, parcel.readString(), parcel.readString(), parcel.readInt(), parcel.readString(), parcel.readInt());
        }
    };

    public final InfiniPackLivePhotoData copy(String videoSource, int i, int i2, long j, int i3, String imageSource, int i4, int i5, int i6, Long l, String str, String str2, @LivePhotoRuntimeMode int i7, String str3, int i8) {
        Intrinsics.checkNotNullParameter(videoSource, "videoSource");
        Intrinsics.checkNotNullParameter(imageSource, "imageSource");
        return new InfiniPackLivePhotoData(videoSource, i, i2, j, i3, imageSource, i4, i5, i6, l, str, str2, i7, str3, i8);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof InfiniPackLivePhotoData)) {
            return false;
        }
        InfiniPackLivePhotoData infiniPackLivePhotoData = (InfiniPackLivePhotoData) obj;
        return Intrinsics.areEqual(this.videoSource, infiniPackLivePhotoData.videoSource) && this.videoWidth == infiniPackLivePhotoData.videoWidth && this.videoHeight == infiniPackLivePhotoData.videoHeight && this.videoDuration == infiniPackLivePhotoData.videoDuration && this.videoRotation == infiniPackLivePhotoData.videoRotation && Intrinsics.areEqual(this.imageSource, infiniPackLivePhotoData.imageSource) && this.imageWidth == infiniPackLivePhotoData.imageWidth && this.imageHeight == infiniPackLivePhotoData.imageHeight && this.imageRotation == infiniPackLivePhotoData.imageRotation && Intrinsics.areEqual(this.coverPresentTimestampUS, infiniPackLivePhotoData.coverPresentTimestampUS) && Intrinsics.areEqual(this.effectId, infiniPackLivePhotoData.effectId) && Intrinsics.areEqual(this.effectPath, infiniPackLivePhotoData.effectPath) && this.mode == infiniPackLivePhotoData.mode && Intrinsics.areEqual(this.originPath, infiniPackLivePhotoData.originPath) && this.version == infiniPackLivePhotoData.version;
    }

    public int hashCode() {
        int iHashCode = ((((this.videoSource.hashCode() * 31) + this.videoWidth) * 31) + this.videoHeight) * 31;
        long j = this.videoDuration;
        int iHashCode2 = (((((((((((iHashCode + ((int) (j ^ (j >>> 32)))) * 31) + this.videoRotation) * 31) + this.imageSource.hashCode()) * 31) + this.imageWidth) * 31) + this.imageHeight) * 31) + this.imageRotation) * 31;
        Long l = this.coverPresentTimestampUS;
        int iHashCode3 = (iHashCode2 + (l == null ? 0 : l.hashCode())) * 31;
        String str = this.effectId;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.effectPath;
        int iHashCode5 = (((iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.mode) * 31;
        String str3 = this.originPath;
        return ((iHashCode5 + (str3 != null ? str3.hashCode() : 0)) * 31) + this.version;
    }

    public String toString() {
        return "InfiniPackLivePhotoData(videoSource=" + this.videoSource + ", videoWidth=" + this.videoWidth + ", videoHeight=" + this.videoHeight + ", videoDuration=" + this.videoDuration + ", videoRotation=" + this.videoRotation + ", imageSource=" + this.imageSource + ", imageWidth=" + this.imageWidth + ", imageHeight=" + this.imageHeight + ", imageRotation=" + this.imageRotation + ", coverPresentTimestampUS=" + this.coverPresentTimestampUS + ", effectId=" + this.effectId + ", effectPath=" + this.effectPath + ", mode=" + this.mode + ", originPath=" + this.originPath + ", version=" + this.version + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.videoSource);
        dest.writeInt(this.videoWidth);
        dest.writeInt(this.videoHeight);
        dest.writeLong(this.videoDuration);
        dest.writeInt(this.videoRotation);
        dest.writeString(this.imageSource);
        dest.writeInt(this.imageWidth);
        dest.writeInt(this.imageHeight);
        dest.writeInt(this.imageRotation);
        Long l = this.coverPresentTimestampUS;
        if (l == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeLong(l.longValue());
        }
        dest.writeString(this.effectId);
        dest.writeString(this.effectPath);
        dest.writeInt(this.mode);
        dest.writeString(this.originPath);
        dest.writeInt(this.version);
    }

    public final Long getCoverPresentTimestampUS() {
        return this.coverPresentTimestampUS;
    }

    public final String getEffectId() {
        return this.effectId;
    }

    public final String getEffectPath() {
        return this.effectPath;
    }

    public final int getImageHeight() {
        return this.imageHeight;
    }

    public final int getImageRotation() {
        return this.imageRotation;
    }

    public final String getImageSource() {
        return this.imageSource;
    }

    public final int getImageWidth() {
        return this.imageWidth;
    }

    public final long getInfoStickerDuration() {
        return this.infoStickerDuration;
    }

    public final int getMode() {
        return this.mode;
    }

    public final boolean getNotSetSaveLocalMetaInfo() {
        return this.notSetSaveLocalMetaInfo;
    }

    public final String getOriginPath() {
        return this.originPath;
    }

    public final int getVersion() {
        return this.version;
    }

    public final long getVideoDuration() {
        return this.videoDuration;
    }

    public final int getVideoHeight() {
        return this.videoHeight;
    }

    public final int getVideoRotation() {
        return this.videoRotation;
    }

    public final String getVideoSource() {
        return this.videoSource;
    }

    public final int getVideoWidth() {
        return this.videoWidth;
    }

    public final boolean isNewSingleLive() {
        if (this.version == 1) {
            return true;
        }
        return false;
    }

    public InfiniPackLivePhotoData() {
        this("", 0, 0, 0L, 0, "", 0, 0, -1, null, null, null, 0, "", 0);
    }

    public final boolean checkValid() {
        if (this.mode != 0 && !TextUtils.isEmpty(this.imageSource) && !TextUtils.isEmpty(this.videoSource)) {
            return true;
        }
        return false;
    }

    public final void setCoverPresentTimestampUS(Long l) {
        this.coverPresentTimestampUS = l;
    }

    public final void setEffectId(String str) {
        this.effectId = str;
    }

    public final void setEffectPath(String str) {
        this.effectPath = str;
    }

    public final void setImageHeight(int i) {
        this.imageHeight = i;
    }

    public final void setImageRotation(int i) {
        this.imageRotation = i;
    }

    public final void setImageWidth(int i) {
        this.imageWidth = i;
    }

    public final void setInfoStickerDuration(long j) {
        this.infoStickerDuration = j;
    }

    public final void setMode(int i) {
        this.mode = i;
    }

    public final void setNotSetSaveLocalMetaInfo(boolean z) {
        this.notSetSaveLocalMetaInfo = z;
    }

    public final void setVideoDuration(long j) {
        this.videoDuration = j;
    }

    public final void setVideoHeight(int i) {
        this.videoHeight = i;
    }

    public final void setVideoRotation(int i) {
        this.videoRotation = i;
    }

    public final void setVideoWidth(int i) {
        this.videoWidth = i;
    }

    public InfiniPackLivePhotoData(String videoSource, int i, int i2, long j, int i3, String imageSource, int i4, int i5, int i6, Long l, String str, String str2, @LivePhotoRuntimeMode int i7, String str3, int i8) {
        Intrinsics.checkNotNullParameter(videoSource, "videoSource");
        Intrinsics.checkNotNullParameter(imageSource, "imageSource");
        this.videoSource = videoSource;
        this.videoWidth = i;
        this.videoHeight = i2;
        this.videoDuration = j;
        this.videoRotation = i3;
        this.imageSource = imageSource;
        this.imageWidth = i4;
        this.imageHeight = i5;
        this.imageRotation = i6;
        this.coverPresentTimestampUS = l;
        this.effectId = str;
        this.effectPath = str2;
        this.mode = i7;
        this.originPath = str3;
        this.version = i8;
    }
}
