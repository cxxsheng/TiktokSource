package com.ss.android.ugc.aweme.audiorecord;

import X.C1765760vwR;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.audiorecord.AudioRecorderParam;
import com.ss.android.ugc.aweme.creative.CreativeSuppressCheck;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Stack;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

@CreativeSuppressCheck
/* loaded from: classes30.dex */
public final class AudioRecorderParam implements Serializable, Parcelable {
    public static final C1765760vwR CREATOR = new Parcelable.Creator<AudioRecorderParam>() { // from class: X.0vwR
        @Override // android.os.Parcelable.Creator
        public final AudioRecorderParam[] newArray(int i) {
            return new AudioRecorderParam[i];
        }

        @Override // android.os.Parcelable.Creator
        public final AudioRecorderParam createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new AudioRecorderParam(parcel);
        }
    };
    public int audioRecordIndex;

    @SerializedName("audiourl")
    public String audioUrl;

    @SerializedName("extraurl")
    public String extraUrl;
    public boolean hasDubVoiceConversion;
    public boolean hasOriginVoiceConversion;

    @SerializedName("hasoriginalsound")
    public boolean hasOriginalSound;

    @SerializedName("mstack")
    public Stack<Point> mStack;

    @SerializedName("multiTrackAudio")
    public List<String> multiTrackAudio;

    @SerializedName("mute_by_audio_copyright")
    public boolean muteByAudioCopyright;
    public boolean needDel;

    @SerializedName("needoriginalsound")
    public boolean needOriginalSound;

    @SerializedName("recordvolume")
    public float recordVolume;

    @SerializedName("voicevolume")
    public float voiceVolume;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public final int getAudioRecordIndex() {
        return this.audioRecordIndex;
    }

    public final String getAudioUrl() {
        return this.audioUrl;
    }

    public final String getExtraUrl() {
        return this.extraUrl;
    }

    public final boolean getHasDubVoiceConversion() {
        return this.hasDubVoiceConversion;
    }

    public final boolean getHasOriginVoiceConversion() {
        return this.hasOriginVoiceConversion;
    }

    public final boolean getHasOriginalSound() {
        return this.hasOriginalSound;
    }

    public final Stack<Point> getMStack() {
        return this.mStack;
    }

    public final List<String> getMultiTrackAudio() {
        return this.multiTrackAudio;
    }

    public final boolean getMuteByAudioCopyright() {
        return this.muteByAudioCopyright;
    }

    public final boolean getNeedDel() {
        return this.needDel;
    }

    public final boolean getNeedOriginalSound() {
        return this.needOriginalSound;
    }

    public final float getRecordVolume() {
        return this.recordVolume;
    }

    public final float getVoiceVolume() {
        return this.voiceVolume;
    }

    public final boolean hasRecord() {
        if (!TextUtils.isEmpty(this.audioUrl) && !this.mStack.empty()) {
            return true;
        }
        return false;
    }

    public AudioRecorderParam() {
        this.mStack = new Stack<>();
        this.needOriginalSound = true;
        this.hasOriginalSound = true;
        this.audioUrl = "";
        this.recordVolume = 1.0f;
        this.extraUrl = "";
        this.audioRecordIndex = -1;
        this.multiTrackAudio = CollectionsKt__CollectionsKt.emptyList();
    }

    public final void setAudioRecordIndex(int i) {
        this.audioRecordIndex = i;
    }

    public final void setHasDubVoiceConversion(boolean z) {
        this.hasDubVoiceConversion = z;
    }

    public final void setHasOriginVoiceConversion(boolean z) {
        this.hasOriginVoiceConversion = z;
    }

    public final void setHasOriginalSound(boolean z) {
        this.hasOriginalSound = z;
    }

    public final void setMuteByAudioCopyright(boolean z) {
        this.muteByAudioCopyright = z;
    }

    public final void setNeedDel(boolean z) {
        this.needDel = z;
    }

    public final void setNeedOriginalSound(boolean z) {
        this.needOriginalSound = z;
    }

    public final void setRecordVolume(float f) {
        this.recordVolume = f;
    }

    public final void setVoiceVolume(float f) {
        this.voiceVolume = f;
    }

    public final void setAudioUrl(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.audioUrl = str;
    }

    public final void setExtraUrl(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.extraUrl = str;
    }

    public final void setMStack(Stack<Point> stack) {
        Intrinsics.checkNotNullParameter(stack, "<set-?>");
        this.mStack = stack;
    }

    public final void setMultiTrackAudio(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.multiTrackAudio = list;
    }

    public final void copyFrom(AudioRecorderParam audioRecorderParam) {
        if (audioRecorderParam == null) {
            return;
        }
        this.voiceVolume = audioRecorderParam.voiceVolume;
        this.needOriginalSound = audioRecorderParam.needOriginalSound;
        this.hasOriginalSound = audioRecorderParam.hasOriginalSound;
        this.muteByAudioCopyright = audioRecorderParam.muteByAudioCopyright;
        this.needDel = audioRecorderParam.needDel;
        this.recordVolume = audioRecorderParam.recordVolume;
        this.audioRecordIndex = audioRecorderParam.audioRecordIndex;
        this.audioUrl = audioRecorderParam.audioUrl;
        this.extraUrl = audioRecorderParam.extraUrl;
        this.hasOriginVoiceConversion = audioRecorderParam.hasOriginVoiceConversion;
        this.hasDubVoiceConversion = audioRecorderParam.hasDubVoiceConversion;
        this.mStack.clear();
        this.mStack.addAll(audioRecorderParam.mStack);
        this.multiTrackAudio = audioRecorderParam.multiTrackAudio;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AudioRecorderParam(Parcel parcel) {
        boolean z;
        boolean z2;
        List<String> list;
        this();
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        Serializable serializable = parcel.readSerializable();
        Intrinsics.checkNotNull(serializable, "null cannot be cast to non-null type java.util.Stack<com.ss.android.ugc.aweme.audiorecord.Point>");
        this.mStack = (Stack) serializable;
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.needOriginalSound = z;
        if (parcel.readByte() != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.hasOriginalSound = z2;
        this.muteByAudioCopyright = parcel.readByte() != 0;
        String string = parcel.readString();
        this.audioUrl = string == null ? "" : string;
        this.voiceVolume = parcel.readFloat();
        this.recordVolume = parcel.readFloat();
        String string2 = parcel.readString();
        this.extraUrl = string2 != null ? string2 : "";
        ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
        this.multiTrackAudio = (arrayListCreateStringArrayList == null || (list = CollectionsKt___CollectionsKt.toList(arrayListCreateStringArrayList)) == null) ? CollectionsKt__CollectionsKt.emptyList() : list;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeSerializable(this.mStack);
        parcel.writeByte(this.needOriginalSound ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.hasOriginalSound ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.muteByAudioCopyright ? (byte) 1 : (byte) 0);
        parcel.writeString(this.audioUrl);
        parcel.writeFloat(this.voiceVolume);
        parcel.writeFloat(this.recordVolume);
        parcel.writeString(this.extraUrl);
        parcel.writeStringList(this.multiTrackAudio);
    }

    public final boolean hasChange(AudioRecorderParam audioRecorderParam, boolean z) {
        if (audioRecorderParam == null) {
            if (this.mStack.empty() && this.needOriginalSound == z) {
                return false;
            }
            return true;
        }
        Stack stack = new Stack();
        Stack stack2 = new Stack();
        stack.addAll(this.mStack);
        stack2.addAll(audioRecorderParam.mStack);
        if (stack.size() != stack2.size()) {
            return true;
        }
        while (!stack.isEmpty() && !stack2.empty()) {
            Point point = (Point) stack.pop();
            Point point2 = (Point) stack2.pop();
            Intrinsics.checkNotNull(point2);
            if (!point.isEqual(point2)) {
                return true;
            }
        }
        if (this.needOriginalSound == audioRecorderParam.needOriginalSound) {
            return false;
        }
        return true;
    }
}
