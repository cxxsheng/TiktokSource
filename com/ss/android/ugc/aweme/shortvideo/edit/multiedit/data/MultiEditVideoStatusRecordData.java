package com.ss.android.ugc.aweme.shortvideo.edit.multiedit.data;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.creativex.editor.preview.IMultiEditVideoStatusRecordData;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.draft.DraftTransMark;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.edit.multiedit.data.MultiEditVideoStatusRecordData;
import com.ss.android.ugc.aweme.shortvideo.ui.TimeSpeedModelExtension;
import java.io.Serializable;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class MultiEditVideoStatusRecordData implements IMultiEditVideoStatusRecordData, Parcelable, Serializable {
    public static final Parcelable.Creator<MultiEditVideoStatusRecordData> CREATOR = new Parcelable.Creator<MultiEditVideoStatusRecordData>() { // from class: X.0S7e
        @Override // android.os.Parcelable.Creator
        public final MultiEditVideoStatusRecordData[] newArray(int i) {
            return new MultiEditVideoStatusRecordData[i];
        }

        @Override // android.os.Parcelable.Creator
        public final MultiEditVideoStatusRecordData createFromParcel(Parcel parcel) {
            return new MultiEditVideoStatusRecordData(parcel);
        }
    };
    public static final int VERSION = 1;

    @SerializedName("cover_img_path")
    @DraftTransMark(absolute2Relative = false)
    public String coverImagePath;

    @SerializedName("cur_multi_edit_data")
    @DraftTransMark
    public MultiEditVideoRecordData curMultiEditVideoRecordData;

    @SerializedName("cur_select_index")
    public int currentEditIndex;

    @SerializedName("edit_cut_segments")
    public ArrayList<TimeSpeedModelExtension> editCutSegments;

    @SerializedName("edit_segments")
    public ArrayList<TimeSpeedModelExtension> editSegments;

    @SerializedName("is_multi_edit_retake")
    public boolean isMultiEditRetake;

    @SerializedName("is_support_multi_edit")
    public boolean isSupportMultiEdit;

    @SerializedName("is_use_multi_edit")
    public boolean isUseMultiEdit;

    @SerializedName("origin_multi_edit_data")
    public MultiEditVideoRecordData originMultiEditRecordData;

    @SerializedName("original_music_start")
    public int originalMusicStart;

    @SerializedName("original_segments")
    public ArrayList<TimeSpeedModelExtension> originalSegments;

    @SerializedName("record_music")
    public AVMusic recordMusic;

    @SerializedName("restore_multi_edit_data")
    public MultiEditVideoRecordData restoreMultiEditVideoRecordData;

    @SerializedName("restore_edit_segments")
    public ArrayList<TimeSpeedModelExtension> restoreSegments;

    @SerializedName("segment_size_change")
    public boolean segmentSizeChange;

    @SerializedName("single_restore_multi_edit_data")
    public MultiEditVideoRecordData singleRestoreMultiEditRecordData;

    @SerializedName("single_restore_segments")
    public ArrayList<TimeSpeedModelExtension> singleRestoreSegments;

    @SerializedName("version")
    public int version;

    @SerializedName("video_meta_data")
    public String videoMetaData;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean isMultiEditRetake() {
        return this.isMultiEditRetake;
    }

    public MultiEditVideoStatusRecordData() {
        this.currentEditIndex = -1;
    }

    public void setMultiEditRetake(boolean z) {
        this.isMultiEditRetake = z;
    }

    public MultiEditVideoStatusRecordData(Parcel parcel) {
        boolean z;
        boolean z2;
        boolean z3;
        this.currentEditIndex = -1;
        this.curMultiEditVideoRecordData = (MultiEditVideoRecordData) parcel.readParcelable(MultiEditVideoRecordData.class.getClassLoader());
        this.restoreMultiEditVideoRecordData = (MultiEditVideoRecordData) parcel.readParcelable(MultiEditVideoRecordData.class.getClassLoader());
        this.singleRestoreMultiEditRecordData = (MultiEditVideoRecordData) parcel.readParcelable(MultiEditVideoRecordData.class.getClassLoader());
        this.originMultiEditRecordData = (MultiEditVideoRecordData) parcel.readParcelable(MultiEditVideoRecordData.class.getClassLoader());
        this.currentEditIndex = parcel.readInt();
        if (parcel.readByte() == 1) {
            z = true;
        } else {
            z = false;
        }
        this.segmentSizeChange = z;
        Parcelable.Creator<TimeSpeedModelExtension> creator = TimeSpeedModelExtension.CREATOR;
        this.originalSegments = parcel.createTypedArrayList(creator);
        this.editSegments = parcel.createTypedArrayList(creator);
        this.restoreSegments = parcel.createTypedArrayList(creator);
        this.singleRestoreSegments = parcel.createTypedArrayList(creator);
        this.editCutSegments = parcel.createTypedArrayList(creator);
        if (parcel.readByte() == 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.isMultiEditRetake = z2;
        if (parcel.readByte() == 1) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.isUseMultiEdit = z3;
        this.coverImagePath = parcel.readString();
        this.recordMusic = (AVMusic) parcel.readSerializable();
        this.originalMusicStart = parcel.readInt();
        this.videoMetaData = parcel.readString();
        this.isSupportMultiEdit = parcel.readByte() == 1;
        this.version = parcel.readInt();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.curMultiEditVideoRecordData, i);
        parcel.writeParcelable(this.restoreMultiEditVideoRecordData, i);
        parcel.writeParcelable(this.singleRestoreMultiEditRecordData, i);
        parcel.writeParcelable(this.originMultiEditRecordData, i);
        parcel.writeInt(this.currentEditIndex);
        parcel.writeByte(this.segmentSizeChange ? (byte) 1 : (byte) 0);
        parcel.writeTypedList(this.originalSegments);
        parcel.writeTypedList(this.editSegments);
        parcel.writeTypedList(this.restoreSegments);
        parcel.writeTypedList(this.singleRestoreSegments);
        parcel.writeTypedList(this.editCutSegments);
        parcel.writeByte(this.isMultiEditRetake ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isUseMultiEdit ? (byte) 1 : (byte) 0);
        parcel.writeString(this.coverImagePath);
        parcel.writeSerializable(this.recordMusic);
        parcel.writeInt(this.originalMusicStart);
        parcel.writeString(this.videoMetaData);
        parcel.writeByte(this.isSupportMultiEdit ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.version);
    }
}
