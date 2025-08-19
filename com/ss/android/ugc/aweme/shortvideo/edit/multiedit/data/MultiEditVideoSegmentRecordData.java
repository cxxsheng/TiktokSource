package com.ss.android.ugc.aweme.shortvideo.edit.multiedit.data;

import android.graphics.BitmapFactory;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.draft.DraftTransMark;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.shortvideo.edit.multiedit.data.MultiEditVideoSegmentRecordData;
import com.ss.android.ugc.tools.utils.FileUtils;
import java.io.Serializable;

/* loaded from: classes10.dex */
public class MultiEditVideoSegmentRecordData implements Parcelable, Serializable {
    public static final Parcelable.Creator<MultiEditVideoSegmentRecordData> CREATOR = new Parcelable.Creator<MultiEditVideoSegmentRecordData>() { // from class: X.0S7Z
        @Override // android.os.Parcelable.Creator
        public final MultiEditVideoSegmentRecordData[] newArray(int i) {
            return new MultiEditVideoSegmentRecordData[i];
        }

        @Override // android.os.Parcelable.Creator
        public final MultiEditVideoSegmentRecordData createFromParcel(Parcel parcel) {
            return new MultiEditVideoSegmentRecordData(parcel);
        }
    };
    public transient Boolean a;

    @SerializedName("audio_length")
    public long audioLength;

    @SerializedName("audio_path")
    public String audioPath;

    @SerializedName("audio_speed")
    public float audioSpeed;

    @SerializedName("draft_audio_path")
    @DraftTransMark
    public String draftAudioPath;

    @SerializedName("draft_video_path")
    @DraftTransMark
    public String draftVideoPath;

    @SerializedName("enable")
    public boolean enable;

    @SerializedName("endTime")
    public long endTime;

    @SerializedName("height")
    public int height;

    @SerializedName("is_image")
    public boolean isImage;
    public boolean isMute;

    @SerializedName("music_sync_data")
    public MusicSyncData musicSyncData;
    public transient String muxPath;

    @SerializedName("rotate")
    public int rotate;

    @SerializedName("startTime")
    public long startTime;

    @SerializedName("video_key")
    public int videoKey;

    @SerializedName("video_length")
    public long videoLength;

    @SerializedName("video_path")
    public String videoPath;

    @SerializedName("speed")
    public float videoSpeed;

    @SerializedName("video_time_stamp")
    public long videoTimestamp;

    @SerializedName("width")
    public int width;

    @SerializedName("with_no_speed_both")
    public boolean withNoSpeedBoth;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public Boolean getHasAudio() {
        return this.a;
    }

    public boolean isMute() {
        return this.isMute;
    }

    public MultiEditVideoSegmentRecordData() {
        this.videoSpeed = 1.0f;
        this.audioSpeed = 1.0f;
        this.enable = true;
    }

    public void resetTime() {
        this.startTime = 0L;
        this.endTime = this.videoLength / 1000;
    }

    public MediaModel convertModel() {
        MediaModel mediaModel = new MediaModel(-1L);
        mediaModel.setFileLocalUriPath(this.videoPath);
        mediaModel.setDuration(this.videoLength / 1000);
        mediaModel.setWidth(this.width);
        mediaModel.setHeight(this.height);
        mediaModel.setStartTime((int) this.startTime);
        mediaModel.setEndTime((int) this.endTime);
        mediaModel.setSpeed(this.videoSpeed);
        return mediaModel;
    }

    public boolean isImgType() {
        if (!FileUtils.LIZJ(this.videoPath)) {
            return false;
        }
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(this.videoPath, options);
        String str = options.outMimeType;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        if (!str.contains("png") && !str.contains("jpg") && !str.contains("jpeg")) {
            return false;
        }
        return true;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MultiEditVideoSegmentRecordData{videoPath=");
        sb.append(this.videoPath);
        sb.append(", videoLength=");
        sb.append(this.videoLength);
        sb.append(", startTime=");
        sb.append(this.startTime);
        sb.append(", endTime=");
        sb.append(this.endTime);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public MultiEditVideoSegmentRecordData cloneData() {
        MultiEditVideoSegmentRecordData multiEditVideoSegmentRecordData = new MultiEditVideoSegmentRecordData();
        multiEditVideoSegmentRecordData.videoPath = this.videoPath;
        multiEditVideoSegmentRecordData.videoKey = this.videoKey;
        multiEditVideoSegmentRecordData.videoLength = this.videoLength;
        multiEditVideoSegmentRecordData.draftVideoPath = this.draftVideoPath;
        multiEditVideoSegmentRecordData.draftAudioPath = this.draftAudioPath;
        multiEditVideoSegmentRecordData.audioPath = this.audioPath;
        multiEditVideoSegmentRecordData.audioLength = this.audioLength;
        multiEditVideoSegmentRecordData.videoSpeed = this.videoSpeed;
        multiEditVideoSegmentRecordData.audioSpeed = this.audioSpeed;
        multiEditVideoSegmentRecordData.startTime = this.startTime;
        multiEditVideoSegmentRecordData.endTime = this.endTime;
        multiEditVideoSegmentRecordData.rotate = this.rotate;
        multiEditVideoSegmentRecordData.width = this.width;
        multiEditVideoSegmentRecordData.height = this.height;
        multiEditVideoSegmentRecordData.enable = this.enable;
        multiEditVideoSegmentRecordData.setMute(isMute());
        multiEditVideoSegmentRecordData.musicSyncData = this.musicSyncData;
        multiEditVideoSegmentRecordData.withNoSpeedBoth = this.withNoSpeedBoth;
        multiEditVideoSegmentRecordData.videoTimestamp = this.videoTimestamp;
        return multiEditVideoSegmentRecordData;
    }

    public void setHasAudio(Boolean bool) {
        this.a = bool;
    }

    public void setMute(boolean z) {
        this.isMute = z;
    }

    public void copyData(MultiEditVideoSegmentRecordData multiEditVideoSegmentRecordData) {
        if (multiEditVideoSegmentRecordData == null) {
            return;
        }
        this.videoPath = multiEditVideoSegmentRecordData.videoPath;
        this.videoKey = multiEditVideoSegmentRecordData.videoKey;
        this.audioPath = multiEditVideoSegmentRecordData.audioPath;
        this.videoLength = multiEditVideoSegmentRecordData.videoLength;
        this.audioLength = multiEditVideoSegmentRecordData.audioLength;
        this.startTime = multiEditVideoSegmentRecordData.startTime;
        this.endTime = multiEditVideoSegmentRecordData.endTime;
        this.videoSpeed = multiEditVideoSegmentRecordData.videoSpeed;
        this.audioSpeed = multiEditVideoSegmentRecordData.audioSpeed;
        this.rotate = multiEditVideoSegmentRecordData.rotate;
        this.width = multiEditVideoSegmentRecordData.width;
        this.height = multiEditVideoSegmentRecordData.height;
        this.enable = multiEditVideoSegmentRecordData.enable;
        setMute(multiEditVideoSegmentRecordData.isMute());
        this.musicSyncData = multiEditVideoSegmentRecordData.musicSyncData;
        this.withNoSpeedBoth = multiEditVideoSegmentRecordData.withNoSpeedBoth;
        this.videoTimestamp = multiEditVideoSegmentRecordData.videoTimestamp;
    }

    public MultiEditVideoSegmentRecordData(Parcel parcel) {
        boolean z;
        boolean z2;
        boolean z3;
        this.videoSpeed = 1.0f;
        this.audioSpeed = 1.0f;
        this.enable = true;
        this.videoPath = parcel.readString();
        this.videoKey = parcel.readInt();
        this.draftVideoPath = parcel.readString();
        this.audioPath = parcel.readString();
        this.draftAudioPath = parcel.readString();
        this.videoLength = parcel.readLong();
        this.audioLength = parcel.readLong();
        this.videoSpeed = parcel.readFloat();
        this.startTime = parcel.readLong();
        this.endTime = parcel.readLong();
        this.rotate = parcel.readInt();
        this.audioSpeed = parcel.readFloat();
        this.width = parcel.readInt();
        this.height = parcel.readInt();
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.enable = z;
        if (parcel.readByte() != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        setMute(z2);
        this.musicSyncData = (MusicSyncData) parcel.readSerializable();
        if (parcel.readByte() != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.withNoSpeedBoth = z3;
        this.isImage = parcel.readInt() == 1;
        this.videoTimestamp = parcel.readLong();
    }

    public boolean isEqual(MultiEditVideoSegmentRecordData multiEditVideoSegmentRecordData, Boolean bool) {
        if (multiEditVideoSegmentRecordData == null) {
            return false;
        }
        if ((!this.videoPath.equals(multiEditVideoSegmentRecordData.videoPath) && !bool.booleanValue()) || this.videoLength != multiEditVideoSegmentRecordData.videoLength || !TextUtils.equals(this.audioPath, multiEditVideoSegmentRecordData.audioPath) || this.audioLength != multiEditVideoSegmentRecordData.audioLength || this.videoSpeed != multiEditVideoSegmentRecordData.videoSpeed || this.audioSpeed != multiEditVideoSegmentRecordData.audioSpeed || this.startTime != multiEditVideoSegmentRecordData.startTime || this.endTime != multiEditVideoSegmentRecordData.endTime || this.rotate != multiEditVideoSegmentRecordData.rotate) {
            return false;
        }
        return true;
    }

    public boolean isEqualExceptRotate(MultiEditVideoSegmentRecordData multiEditVideoSegmentRecordData, Boolean bool) {
        if (multiEditVideoSegmentRecordData == null) {
            return false;
        }
        if ((!this.videoPath.equals(multiEditVideoSegmentRecordData.videoPath) && !bool.booleanValue()) || this.videoLength != multiEditVideoSegmentRecordData.videoLength || !TextUtils.equals(this.audioPath, multiEditVideoSegmentRecordData.audioPath) || this.audioLength != multiEditVideoSegmentRecordData.audioLength || this.videoSpeed != multiEditVideoSegmentRecordData.videoSpeed || this.audioSpeed != multiEditVideoSegmentRecordData.audioSpeed || this.startTime != multiEditVideoSegmentRecordData.startTime || this.endTime != multiEditVideoSegmentRecordData.endTime) {
            return false;
        }
        return true;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.videoPath);
        parcel.writeInt(this.videoKey);
        parcel.writeString(this.draftVideoPath);
        parcel.writeString(this.audioPath);
        parcel.writeString(this.draftAudioPath);
        parcel.writeLong(this.videoLength);
        parcel.writeLong(this.audioLength);
        parcel.writeFloat(this.videoSpeed);
        parcel.writeLong(this.startTime);
        parcel.writeLong(this.endTime);
        parcel.writeInt(this.rotate);
        parcel.writeFloat(this.audioSpeed);
        parcel.writeInt(this.width);
        parcel.writeInt(this.height);
        parcel.writeByte(this.enable ? (byte) 1 : (byte) 0);
        parcel.writeByte(isMute() ? (byte) 1 : (byte) 0);
        parcel.writeSerializable(this.musicSyncData);
        parcel.writeByte(this.withNoSpeedBoth ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.isImage ? 1 : 0);
        parcel.writeLong(this.videoTimestamp);
    }
}
