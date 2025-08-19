package com.ss.android.ugc.aweme.shortvideo.edit.multiedit.data;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Pair;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.draft.DraftTransMark;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.shortvideo.edit.multiedit.data.MultiEditVideoRecordData;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes10.dex */
public class MultiEditVideoRecordData implements Parcelable, Serializable {
    public static final Parcelable.Creator<MultiEditVideoRecordData> CREATOR = new Parcelable.Creator<MultiEditVideoRecordData>() { // from class: X.0S7Y
        @Override // android.os.Parcelable.Creator
        public final MultiEditVideoRecordData[] newArray(int i) {
            return new MultiEditVideoRecordData[i];
        }

        @Override // android.os.Parcelable.Creator
        public final MultiEditVideoRecordData createFromParcel(Parcel parcel) {
            return new MultiEditVideoRecordData(parcel);
        }
    };

    @SerializedName("concat_audio")
    public String concatAudio;

    @SerializedName("concat_video")
    public String concatVideo;

    @SerializedName("cover_path")
    public String coverPath;
    public String curRecordingDir;

    @SerializedName("end_time")
    public long endTime;
    public boolean fromAdvancedEdit;

    @SerializedName("from_cut")
    public boolean fromCut;

    @SerializedName("has_retake")
    public boolean hasRetake;
    public boolean isAdvancedEdited;

    @SerializedName("is_single_video")
    public boolean isSingleVideo;

    @SerializedName("is_sound_loop")
    public boolean isSoundLoop;

    @SerializedName("left_slide_x")
    public float leftSlideX;

    @SerializedName("mic_muted")
    public boolean micMuted;

    @SerializedName("music_duration")
    public int musicDuration;

    @SerializedName("music_index")
    public int musicIndex;

    @SerializedName("music_path")
    public String musicPath;

    @SerializedName("music_trimin")
    public int musicTrimIn;

    @SerializedName("music_volume")
    public float musicVolume;

    @SerializedName("need_remove_draft_path_compare")
    public boolean needRemoveDraftPathCompare;

    @SerializedName("not_swap_speed")
    public boolean notSwapAudioAndVideoSpeed;

    @SerializedName("origin_volume")
    public float originVolume;

    @SerializedName("video_duration")
    public int preVideoDuration;

    @SerializedName("right_slide_x")
    public float rightSlideX;

    @SerializedName("segment_list")
    @DraftTransMark
    public List<MultiEditVideoSegmentRecordData> segmentDataList;

    @SerializedName("start_time")
    public long startTime;

    @SerializedName("use_music")
    public boolean useMusic;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getCurRecordingDir() {
        return this.curRecordingDir;
    }

    public boolean isAdvancedEdited() {
        return this.isAdvancedEdited;
    }

    public boolean isFromAdvancedEdit() {
        return this.fromAdvancedEdit;
    }

    public MultiEditVideoRecordData() {
        this.originVolume = 0.5f;
        this.musicVolume = 0.5f;
        this.musicIndex = -1;
    }

    public boolean isPlaySingleSegmentMusic() {
        if (this.musicDuration + 1000 >= ((Integer) getPlayInOutTime().second).intValue() - ((Integer) getPlayInOutTime().first).intValue()) {
            return true;
        }
        return false;
    }

    public void resetTimeData() {
        List<MultiEditVideoSegmentRecordData> list = this.segmentDataList;
        if (list != null && !list.isEmpty()) {
            this.startTime = 0L;
            this.endTime = 0L;
            for (MultiEditVideoSegmentRecordData multiEditVideoSegmentRecordData : this.segmentDataList) {
                multiEditVideoSegmentRecordData.resetTime();
                this.endTime += multiEditVideoSegmentRecordData.videoLength / 1000;
            }
        }
    }

    public List<MediaModel> convertEnableMediaModelList() {
        List<MultiEditVideoSegmentRecordData> list = this.segmentDataList;
        if (list != null && !list.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            for (MultiEditVideoSegmentRecordData multiEditVideoSegmentRecordData : this.segmentDataList) {
                if (multiEditVideoSegmentRecordData.enable) {
                    arrayList.add(multiEditVideoSegmentRecordData.convertModel());
                }
            }
            if (this.isSingleVideo) {
                MediaModel mediaModel = (MediaModel) arrayList.get(0);
                mediaModel.setStartTime((int) this.startTime);
                mediaModel.setEndTime((int) this.endTime);
                mediaModel.setDuration(this.endTime - this.startTime);
            }
            return arrayList;
        }
        return new ArrayList();
    }

    public List<MediaModel> convertMediaModelList() {
        List<MultiEditVideoSegmentRecordData> list = this.segmentDataList;
        if (list != null && !list.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            Iterator<MultiEditVideoSegmentRecordData> it = this.segmentDataList.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().convertModel());
            }
            if (this.isSingleVideo) {
                MediaModel mediaModel = (MediaModel) arrayList.get(0);
                mediaModel.setStartTime((int) this.startTime);
                mediaModel.setEndTime((int) this.endTime);
                mediaModel.setDuration(this.endTime - this.startTime);
            }
            return arrayList;
        }
        return new ArrayList();
    }

    public Pair<Integer, Integer> getPlayInOutTime() {
        int i;
        long j;
        long j2 = this.startTime;
        int i2 = (int) j2;
        long j3 = this.endTime;
        if (((int) (j3 - j2)) > 0) {
            j = j3 - j2;
        } else {
            List<MultiEditVideoSegmentRecordData> list = this.segmentDataList;
            if (list != null && !list.isEmpty()) {
                j = 0;
                for (MultiEditVideoSegmentRecordData multiEditVideoSegmentRecordData : this.segmentDataList) {
                    j += multiEditVideoSegmentRecordData.endTime - multiEditVideoSegmentRecordData.startTime;
                }
            } else {
                i = 0;
                return new Pair<>(Integer.valueOf(i2), Integer.valueOf(i2 + i));
            }
        }
        i = (int) j;
        return new Pair<>(Integer.valueOf(i2), Integer.valueOf(i2 + i));
    }

    public MultiEditVideoRecordData cloneData() {
        MultiEditVideoRecordData multiEditVideoRecordData = new MultiEditVideoRecordData();
        multiEditVideoRecordData.concatVideo = this.concatVideo;
        multiEditVideoRecordData.concatAudio = this.concatAudio;
        multiEditVideoRecordData.useMusic = this.useMusic;
        multiEditVideoRecordData.startTime = this.startTime;
        multiEditVideoRecordData.endTime = this.endTime;
        multiEditVideoRecordData.leftSlideX = this.leftSlideX;
        multiEditVideoRecordData.rightSlideX = this.rightSlideX;
        multiEditVideoRecordData.setCurRecordingDir(getCurRecordingDir());
        multiEditVideoRecordData.segmentDataList = new ArrayList();
        Iterator<MultiEditVideoSegmentRecordData> it = this.segmentDataList.iterator();
        while (it.hasNext()) {
            multiEditVideoRecordData.segmentDataList.add(it.next().cloneData());
        }
        multiEditVideoRecordData.musicPath = this.musicPath;
        multiEditVideoRecordData.originVolume = this.originVolume;
        multiEditVideoRecordData.musicVolume = this.musicVolume;
        multiEditVideoRecordData.hasRetake = this.hasRetake;
        multiEditVideoRecordData.musicTrimIn = this.musicTrimIn;
        multiEditVideoRecordData.musicDuration = this.musicDuration;
        multiEditVideoRecordData.preVideoDuration = this.preVideoDuration;
        multiEditVideoRecordData.coverPath = this.coverPath;
        multiEditVideoRecordData.isSingleVideo = this.isSingleVideo;
        multiEditVideoRecordData.isSoundLoop = this.isSoundLoop;
        multiEditVideoRecordData.fromCut = this.fromCut;
        multiEditVideoRecordData.setFromAdvancedEdit(isFromAdvancedEdit());
        multiEditVideoRecordData.setAdvancedEdited(isAdvancedEdited());
        multiEditVideoRecordData.notSwapAudioAndVideoSpeed = this.notSwapAudioAndVideoSpeed;
        multiEditVideoRecordData.micMuted = this.micMuted;
        multiEditVideoRecordData.needRemoveDraftPathCompare = this.needRemoveDraftPathCompare;
        return multiEditVideoRecordData;
    }

    public void setAdvancedEdited(boolean z) {
        this.isAdvancedEdited = z;
    }

    public void setCurRecordingDir(String str) {
        this.curRecordingDir = str;
    }

    public void setFromAdvancedEdit(boolean z) {
        this.fromAdvancedEdit = z;
    }

    public void copyData(MultiEditVideoRecordData multiEditVideoRecordData) {
        if (multiEditVideoRecordData == null) {
            return;
        }
        this.startTime = multiEditVideoRecordData.startTime;
        this.endTime = multiEditVideoRecordData.endTime;
        this.leftSlideX = multiEditVideoRecordData.leftSlideX;
        this.rightSlideX = multiEditVideoRecordData.rightSlideX;
        this.useMusic = multiEditVideoRecordData.useMusic;
        this.concatVideo = multiEditVideoRecordData.concatVideo;
        this.concatAudio = multiEditVideoRecordData.concatAudio;
        this.musicIndex = multiEditVideoRecordData.musicIndex;
        this.musicVolume = multiEditVideoRecordData.musicVolume;
        this.originVolume = multiEditVideoRecordData.originVolume;
        this.musicPath = multiEditVideoRecordData.musicPath;
        this.hasRetake = multiEditVideoRecordData.hasRetake;
        this.musicTrimIn = multiEditVideoRecordData.musicTrimIn;
        this.musicDuration = multiEditVideoRecordData.musicDuration;
        this.preVideoDuration = multiEditVideoRecordData.preVideoDuration;
        this.coverPath = multiEditVideoRecordData.coverPath;
        this.isSingleVideo = multiEditVideoRecordData.isSingleVideo;
        this.isSoundLoop = multiEditVideoRecordData.isSoundLoop;
        this.fromCut = multiEditVideoRecordData.fromCut;
        setFromAdvancedEdit(multiEditVideoRecordData.isFromAdvancedEdit());
        setAdvancedEdited(multiEditVideoRecordData.isAdvancedEdited());
        this.notSwapAudioAndVideoSpeed = multiEditVideoRecordData.notSwapAudioAndVideoSpeed;
        this.micMuted = multiEditVideoRecordData.micMuted;
    }

    public boolean isEqualWithDeleteStatus(MultiEditVideoRecordData multiEditVideoRecordData) {
        List<MultiEditVideoSegmentRecordData> list;
        List<MultiEditVideoSegmentRecordData> list2;
        if (multiEditVideoRecordData == null || (list = multiEditVideoRecordData.segmentDataList) == null || list.isEmpty() || (list2 = this.segmentDataList) == null || list2.isEmpty() || this.segmentDataList.size() != multiEditVideoRecordData.segmentDataList.size()) {
            return false;
        }
        for (int i = 0; i < this.segmentDataList.size(); i++) {
            if (!this.segmentDataList.get(i).isEqual(multiEditVideoRecordData.segmentDataList.get(i), Boolean.FALSE) || this.segmentDataList.get(i).enable != multiEditVideoRecordData.segmentDataList.get(i).enable) {
                return false;
            }
        }
        return true;
    }

    public MultiEditVideoRecordData(Parcel parcel) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        this.originVolume = 0.5f;
        this.musicVolume = 0.5f;
        this.musicIndex = -1;
        this.segmentDataList = parcel.createTypedArrayList(MultiEditVideoSegmentRecordData.CREATOR);
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.useMusic = z;
        this.concatVideo = parcel.readString();
        this.concatAudio = parcel.readString();
        this.startTime = parcel.readLong();
        this.endTime = parcel.readLong();
        this.leftSlideX = parcel.readFloat();
        this.rightSlideX = parcel.readFloat();
        setCurRecordingDir(parcel.readString());
        if (parcel.readByte() == 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.hasRetake = z2;
        this.musicPath = parcel.readString();
        this.originVolume = parcel.readFloat();
        this.musicVolume = parcel.readFloat();
        this.musicTrimIn = parcel.readInt();
        this.musicDuration = parcel.readInt();
        this.preVideoDuration = parcel.readInt();
        this.coverPath = parcel.readString();
        if (parcel.readByte() == 1) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.isSingleVideo = z3;
        if (parcel.readByte() == 1) {
            z4 = true;
        } else {
            z4 = false;
        }
        this.isSoundLoop = z4;
        if (parcel.readByte() == 1) {
            z5 = true;
        } else {
            z5 = false;
        }
        this.fromCut = z5;
        if (parcel.readByte() == 1) {
            z6 = true;
        } else {
            z6 = false;
        }
        setFromAdvancedEdit(z6);
        if (parcel.readByte() == 1) {
            z7 = true;
        } else {
            z7 = false;
        }
        setAdvancedEdited(z7);
        if (parcel.readByte() == 1) {
            z8 = true;
        } else {
            z8 = false;
        }
        this.notSwapAudioAndVideoSpeed = z8;
        if (parcel.readByte() != 0) {
            z9 = true;
        } else {
            z9 = false;
        }
        this.micMuted = z9;
        this.needRemoveDraftPathCompare = parcel.readByte() != 0;
    }

    public boolean isEqual(MultiEditVideoRecordData multiEditVideoRecordData, Boolean bool) {
        List<MultiEditVideoSegmentRecordData> list;
        List<MultiEditVideoSegmentRecordData> list2;
        if (multiEditVideoRecordData == null || (list = multiEditVideoRecordData.segmentDataList) == null || list.isEmpty() || (list2 = this.segmentDataList) == null || list2.isEmpty() || this.segmentDataList.size() != multiEditVideoRecordData.segmentDataList.size()) {
            return false;
        }
        for (int i = 0; i < this.segmentDataList.size(); i++) {
            if (!this.segmentDataList.get(i).isEqual(multiEditVideoRecordData.segmentDataList.get(i), bool)) {
                return false;
            }
        }
        return true;
    }

    public boolean isEqualExceptRotate(MultiEditVideoRecordData multiEditVideoRecordData, Boolean bool) {
        List<MultiEditVideoSegmentRecordData> list;
        List<MultiEditVideoSegmentRecordData> list2;
        if (multiEditVideoRecordData == null || (list = multiEditVideoRecordData.segmentDataList) == null || list.isEmpty() || (list2 = this.segmentDataList) == null || list2.isEmpty() || this.segmentDataList.size() != multiEditVideoRecordData.segmentDataList.size()) {
            return false;
        }
        for (int i = 0; i < this.segmentDataList.size(); i++) {
            if (!this.segmentDataList.get(i).isEqualExceptRotate(multiEditVideoRecordData.segmentDataList.get(i), bool)) {
                return false;
            }
        }
        return true;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeTypedList(this.segmentDataList);
        parcel.writeByte(this.useMusic ? (byte) 1 : (byte) 0);
        parcel.writeString(this.concatVideo);
        parcel.writeString(this.concatAudio);
        parcel.writeLong(this.startTime);
        parcel.writeLong(this.endTime);
        parcel.writeFloat(this.leftSlideX);
        parcel.writeFloat(this.rightSlideX);
        parcel.writeString(getCurRecordingDir());
        parcel.writeByte(this.hasRetake ? (byte) 1 : (byte) 0);
        parcel.writeString(this.musicPath);
        parcel.writeFloat(this.originVolume);
        parcel.writeFloat(this.musicVolume);
        parcel.writeInt(this.musicTrimIn);
        parcel.writeInt(this.musicDuration);
        parcel.writeInt(this.preVideoDuration);
        parcel.writeString(this.coverPath);
        parcel.writeByte(this.isSingleVideo ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isSoundLoop ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.fromCut ? (byte) 1 : (byte) 0);
        parcel.writeByte(isFromAdvancedEdit() ? (byte) 1 : (byte) 0);
        parcel.writeByte(isAdvancedEdited() ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.notSwapAudioAndVideoSpeed ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.micMuted ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.needRemoveDraftPathCompare ? (byte) 1 : (byte) 0);
    }
}
