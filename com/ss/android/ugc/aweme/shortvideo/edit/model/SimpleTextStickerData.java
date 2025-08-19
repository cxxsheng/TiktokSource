package com.ss.android.ugc.aweme.shortvideo.edit.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.shortvideo.edit.model.SimpleTextStickerData;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class SimpleTextStickerData implements Parcelable, Cloneable {
    public static final Parcelable.Creator<SimpleTextStickerData> CREATOR = new Parcelable.Creator<SimpleTextStickerData>() { // from class: X.0Sjw
        @Override // android.os.Parcelable.Creator
        public final SimpleTextStickerData[] newArray(int i) {
            return new SimpleTextStickerData[i];
        }

        @Override // android.os.Parcelable.Creator
        public final SimpleTextStickerData createFromParcel(Parcel parcel) {
            boolean z;
            Boolean boolValueOf;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            int i = parcel.readInt();
            boolean z2 = true;
            if (parcel.readInt() != 0) {
                z = true;
            } else {
                z = false;
            }
            int i2 = parcel.readInt();
            String string = parcel.readString();
            int i3 = parcel.readInt();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            String[] strArrCreateStringArray = parcel.createStringArray();
            ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
            String string4 = parcel.readString();
            String string5 = parcel.readString();
            if (parcel.readInt() == 0) {
                boolValueOf = null;
            } else {
                if (parcel.readInt() == 0) {
                    z2 = false;
                }
                boolValueOf = Boolean.valueOf(z2);
            }
            return new SimpleTextStickerData(i, z, i2, string, i3, string2, string3, strArrCreateStringArray, arrayListCreateStringArrayList, string4, string5, boolValueOf);
        }
    };

    @SerializedName("audio_path_list")
    public List<String> audioPathList;

    @SerializedName("old_text")
    public String audioText;

    @SerializedName("audio_track_duration")
    public int audioTrackDuration;

    @SerializedName("audio_track_file_path")
    public String audioTrackFilePath;

    @SerializedName("audio_track_index")
    public int audioTrackIndex;

    @SerializedName("has_read_text_audio")
    public boolean hasReadTextAudio;

    @SerializedName("is_self_tone")
    public Boolean isSelfTone;

    @SerializedName("selected_tab_name")
    public String selectTabName;

    @SerializedName("speaker_id")
    public String speakerID;

    @SerializedName("mStartTime")
    public int startTime;

    @SerializedName("text_str_ary")
    public String[] textStrAry;

    @SerializedName("voice_effect_id")
    public String voiceEffectId;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        int iBooleanValue;
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.startTime);
        dest.writeInt(this.hasReadTextAudio ? 1 : 0);
        dest.writeInt(this.audioTrackIndex);
        dest.writeString(this.audioTrackFilePath);
        dest.writeInt(this.audioTrackDuration);
        dest.writeString(this.audioText);
        dest.writeString(this.speakerID);
        dest.writeStringArray(this.textStrAry);
        dest.writeStringList(this.audioPathList);
        dest.writeString(this.voiceEffectId);
        dest.writeString(this.selectTabName);
        Boolean bool = this.isSelfTone;
        if (bool == null) {
            iBooleanValue = 0;
        } else {
            dest.writeInt(1);
            iBooleanValue = bool.booleanValue();
        }
        dest.writeInt(iBooleanValue);
    }

    public final List<String> getAudioPathList() {
        return this.audioPathList;
    }

    public final String getAudioText() {
        return this.audioText;
    }

    public final int getAudioTrackDuration() {
        return this.audioTrackDuration;
    }

    public final String getAudioTrackFilePath() {
        return this.audioTrackFilePath;
    }

    public final int getAudioTrackIndex() {
        return this.audioTrackIndex;
    }

    public final boolean getHasReadTextAudio() {
        return this.hasReadTextAudio;
    }

    public final String getSelectTabName() {
        return this.selectTabName;
    }

    public final String getSpeakerID() {
        return this.speakerID;
    }

    public final int getStartTime() {
        return this.startTime;
    }

    public final String[] getTextStrAry() {
        return this.textStrAry;
    }

    public final String getVoiceEffectId() {
        return this.voiceEffectId;
    }

    public final Boolean isSelfTone() {
        return this.isSelfTone;
    }

    public SimpleTextStickerData(int i, boolean z, int i2, String str, int i3, String str2, String str3, String[] strArr, List<String> audioPathList, String str4, String selectTabName, Boolean bool) {
        Intrinsics.checkNotNullParameter(audioPathList, "audioPathList");
        Intrinsics.checkNotNullParameter(selectTabName, "selectTabName");
        this.startTime = i;
        this.hasReadTextAudio = z;
        this.audioTrackIndex = i2;
        this.audioTrackFilePath = str;
        this.audioTrackDuration = i3;
        this.audioText = str2;
        this.speakerID = str3;
        this.textStrAry = strArr;
        this.audioPathList = audioPathList;
        this.voiceEffectId = str4;
        this.selectTabName = selectTabName;
        this.isSelfTone = bool;
    }

    public SimpleTextStickerData(int i) {
        this(i, false, -1, null, 0, null, null, null, new ArrayList(), null, "", Boolean.FALSE);
    }

    public SimpleTextStickerData(int i, boolean z, int i2) {
        this(i, z, i2, null, 0, null, null, null, new ArrayList(), null, "", Boolean.FALSE);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SimpleTextStickerData(int i, boolean z, int i2, String str, int i3, String str2, String str3, String[] strArr, List<String> audioPathList) {
        this(i, z, i2, str, i3, str2, str3, strArr, audioPathList, null, "", Boolean.FALSE);
        Intrinsics.checkNotNullParameter(audioPathList, "audioPathList");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SimpleTextStickerData(int i, boolean z, int i2, String str, int i3, String str2, String str3, String[] strArr, List<String> audioPathList, String str4) {
        this(i, z, i2, str, i3, str2, str3, strArr, audioPathList, str4, "", Boolean.FALSE);
        Intrinsics.checkNotNullParameter(audioPathList, "audioPathList");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SimpleTextStickerData(int i, boolean z, int i2, String str, int i3, String str2, String str3, String[] strArr, List<String> audioPathList, String str4, String selectTabName) {
        this(i, z, i2, str, i3, str2, str3, strArr, audioPathList, str4, selectTabName, Boolean.FALSE);
        Intrinsics.checkNotNullParameter(audioPathList, "audioPathList");
        Intrinsics.checkNotNullParameter(selectTabName, "selectTabName");
    }

    public Object clone() {
        return super.clone();
    }

    public SimpleTextStickerData() {
        this(0, false, -1, null, 0, null, null, null, new ArrayList(), null, "", Boolean.FALSE);
    }

    public final void setAudioText(String str) {
        this.audioText = str;
    }

    public final void setAudioTrackDuration(int i) {
        this.audioTrackDuration = i;
    }

    public final void setAudioTrackFilePath(String str) {
        this.audioTrackFilePath = str;
    }

    public final void setAudioTrackIndex(int i) {
        this.audioTrackIndex = i;
    }

    public final void setHasReadTextAudio(boolean z) {
        this.hasReadTextAudio = z;
    }

    public final void setSelfTone(Boolean bool) {
        this.isSelfTone = bool;
    }

    public final void setSpeakerID(String str) {
        this.speakerID = str;
    }

    public final void setStartTime(int i) {
        this.startTime = i;
    }

    public final void setTextStrAry(String[] strArr) {
        this.textStrAry = strArr;
    }

    public final void setVoiceEffectId(String str) {
        this.voiceEffectId = str;
    }

    public final void setAudioPathList(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.audioPathList = list;
    }

    public final void setSelectTabName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.selectTabName = str;
    }

    public SimpleTextStickerData(int i, boolean z) {
        this(i, z, -1, null, 0, null, null, null, new ArrayList(), null, "", Boolean.FALSE);
    }

    public SimpleTextStickerData(int i, boolean z, int i2, String str) {
        this(i, z, i2, str, 0, null, null, null, new ArrayList(), null, "", Boolean.FALSE);
    }

    public SimpleTextStickerData(int i, boolean z, int i2, String str, int i3) {
        this(i, z, i2, str, i3, null, null, null, new ArrayList(), null, "", Boolean.FALSE);
    }

    public SimpleTextStickerData(int i, boolean z, int i2, String str, int i3, String str2) {
        this(i, z, i2, str, i3, str2, null, null, new ArrayList(), null, "", Boolean.FALSE);
    }

    public SimpleTextStickerData(int i, boolean z, int i2, String str, int i3, String str2, String str3) {
        this(i, z, i2, str, i3, str2, str3, null, new ArrayList(), null, "", Boolean.FALSE);
    }

    public SimpleTextStickerData(int i, boolean z, int i2, String str, int i3, String str2, String str3, String[] strArr) {
        this(i, z, i2, str, i3, str2, str3, strArr, new ArrayList(), null, "", Boolean.FALSE);
    }
}
