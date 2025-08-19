package com.ss.android.ugc.aweme.shortvideo.edit.audioeffect;

import X.C0TO9;
import X.C714420RtV;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.creativex.editor.preview.IAudioEffectParam;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.shortvideo.AVChallenge;
import com.ss.android.ugc.aweme.shortvideo.edit.audioeffect.AudioEffectParam;
import java.io.Serializable;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class AudioEffectParam implements IAudioEffectParam, Serializable, Parcelable {
    public static final C714420RtV CREATOR = new Parcelable.Creator<AudioEffectParam>() { // from class: X.0RtV
        @Override // android.os.Parcelable.Creator
        public final AudioEffectParam[] newArray(int i) {
            return new AudioEffectParam[i];
        }

        @Override // android.os.Parcelable.Creator
        public final AudioEffectParam createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new AudioEffectParam(parcel);
        }
    };

    @SerializedName("challenge")
    public AVChallenge challenge;
    public transient int effectColor;

    @SerializedName("effectPath")
    public String effectPath;

    @SerializedName("effectTag")
    public String effectTag;

    @SerializedName("is_voice_conversion")
    public int isVoiceConversion;
    public String panel;

    @SerializedName("preprocessResult")
    public byte[] preprocessResult;
    public String resId;

    @SerializedName("select_from_voice_tab")
    public String selectVoiceTab;

    @SerializedName("seqIn")
    public int seqIn;

    @SerializedName("seqOut")
    public int seqOut;
    public boolean showErrorToast;

    @SerializedName("trackIndex")
    public int trackIndex;

    @SerializedName("trackType")
    public int trackType;

    @SerializedName("uploadId")
    public String uploadId;

    @SerializedName("voice_conversion_audio_path")
    public String voiceConversionAudioPath;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public final AVChallenge getChallenge() {
        return this.challenge;
    }

    public final int getEffectColor() {
        return this.effectColor;
    }

    @Override // com.bytedance.creativex.editor.preview.IAudioEffectParam
    public String getEffectPath() {
        return this.effectPath;
    }

    @Override // com.bytedance.creativex.editor.preview.IAudioEffectParam
    public String getEffectTag() {
        return this.effectTag;
    }

    @Override // com.bytedance.creativex.editor.preview.IAudioEffectParam
    public String getPanel() {
        return this.panel;
    }

    public byte[] getPreprocessResult() {
        return this.preprocessResult;
    }

    @Override // com.bytedance.creativex.editor.preview.IAudioEffectParam
    public String getResId() {
        return this.resId;
    }

    public final String getSelectVoiceTab() {
        return this.selectVoiceTab;
    }

    @Override // com.bytedance.creativex.editor.preview.IAudioEffectParam
    public int getSeqIn() {
        return this.seqIn;
    }

    @Override // com.bytedance.creativex.editor.preview.IAudioEffectParam
    public int getSeqOut() {
        return this.seqOut;
    }

    public boolean getShowErrorToast() {
        return this.showErrorToast;
    }

    public int getTrackIndex() {
        return this.trackIndex;
    }

    @Override // com.bytedance.creativex.editor.preview.IAudioEffectParam
    public int getTrackType() {
        return this.trackType;
    }

    @Override // com.bytedance.creativex.editor.preview.IAudioEffectParam
    public String getUploadId() {
        return this.uploadId;
    }

    public final String getVoiceConversionAudioPath() {
        return this.voiceConversionAudioPath;
    }

    public final int isVoiceConversion() {
        return this.isVoiceConversion;
    }

    /* renamed from: isVoiceConversion, reason: collision with other method in class */
    public final boolean m970isVoiceConversion() {
        if (this.isVoiceConversion == 1) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return getUploadId().hashCode();
    }

    public AudioEffectParam() {
        this("", 0, 0, "", "", 0, 0, null, null, 0, "", "");
    }

    public final C0TO9 convertToDraft() {
        return new C0TO9(getUploadId(), getTrackType(), getTrackIndex(), getEffectPath(), getEffectTag(), getSeqIn(), getSeqOut(), this.challenge, this.isVoiceConversion, this.voiceConversionAudioPath, this.selectVoiceTab);
    }

    public final AudioEffectParam clone() {
        AudioEffectParam audioEffectParam = new AudioEffectParam("", 0, 0, "", "", 0, 0, null, null, 0, "", "");
        audioEffectParam.setUploadId(getUploadId());
        audioEffectParam.setTrackType(getTrackType());
        audioEffectParam.setTrackIndex(getTrackIndex());
        audioEffectParam.setEffectPath(getEffectPath());
        audioEffectParam.setEffectTag(getEffectTag());
        audioEffectParam.setSeqIn(getSeqIn());
        audioEffectParam.setSeqOut(getSeqOut());
        audioEffectParam.setPreprocessResult(getPreprocessResult());
        audioEffectParam.challenge = this.challenge;
        audioEffectParam.effectColor = this.effectColor;
        audioEffectParam.isVoiceConversion = this.isVoiceConversion;
        audioEffectParam.voiceConversionAudioPath = this.voiceConversionAudioPath;
        audioEffectParam.selectVoiceTab = this.selectVoiceTab;
        return audioEffectParam;
    }

    public final String toShortString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudioEffectParam(uploadId='");
        sb.append(getUploadId());
        sb.append("', effectPath='");
        sb.append(getEffectPath());
        sb.append("', seqIn=");
        sb.append(getSeqIn());
        sb.append(", seqOut=");
        sb.append(getSeqOut());
        sb.append(", effectColor=");
        sb.append(this.effectColor);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final void setChallenge(AVChallenge aVChallenge) {
        this.challenge = aVChallenge;
    }

    public final void setEffectColor(int i) {
        this.effectColor = i;
    }

    public void setPanel(String str) {
        this.panel = str;
    }

    @Override // com.bytedance.creativex.editor.preview.IAudioEffectParam
    public void setPreprocessResult(byte[] bArr) {
        this.preprocessResult = bArr;
    }

    public void setResId(String str) {
        this.resId = str;
    }

    @Override // com.bytedance.creativex.editor.preview.IAudioEffectParam
    public void setSeqIn(int i) {
        this.seqIn = i;
    }

    @Override // com.bytedance.creativex.editor.preview.IAudioEffectParam
    public void setSeqOut(int i) {
        this.seqOut = i;
    }

    public void setShowErrorToast(boolean z) {
        this.showErrorToast = z;
    }

    public void setTrackIndex(int i) {
        this.trackIndex = i;
    }

    public void setTrackType(int i) {
        this.trackType = i;
    }

    public final void setVoiceConversion(int i) {
        this.isVoiceConversion = i;
    }

    public void setEffectPath(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.effectPath = str;
    }

    public void setEffectTag(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.effectTag = str;
    }

    public final void setSelectVoiceTab(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.selectVoiceTab = str;
    }

    public void setUploadId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.uploadId = str;
    }

    public final void setVoiceConversionAudioPath(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.voiceConversionAudioPath = str;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AudioEffectParam)) {
            return false;
        }
        AudioEffectParam audioEffectParam = (AudioEffectParam) obj;
        if (Intrinsics.areEqual(getUploadId(), audioEffectParam.getUploadId()) && Intrinsics.areEqual(this.voiceConversionAudioPath, audioEffectParam.voiceConversionAudioPath)) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public AudioEffectParam(Parcel parcel) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        String string = parcel.readString();
        string = string == null ? "" : string;
        int i = parcel.readInt();
        int i2 = parcel.readInt();
        String string2 = parcel.readString();
        string2 = string2 == null ? "" : string2;
        String string3 = parcel.readString();
        string3 = string3 == null ? "" : string3;
        int i3 = parcel.readInt();
        int i4 = parcel.readInt();
        byte[] bArrCreateByteArray = parcel.createByteArray();
        AVChallenge aVChallenge = (AVChallenge) parcel.readParcelable(AVChallenge.class.getClassLoader());
        int i5 = parcel.readInt();
        String string4 = parcel.readString();
        string4 = string4 == null ? "" : string4;
        String string5 = parcel.readString();
        this(string, i, i2, string2, string3, i3, i4, bArrCreateByteArray, aVChallenge, i5, string4, string5 != null ? string5 : "");
    }

    @JvmStatic
    public static final AudioEffectParam createFromDraft(C0TO9 draft) {
        CREATOR.getClass();
        Intrinsics.checkNotNullParameter(draft, "draft");
        String strLJIJI = draft.LJIJI();
        String str = "";
        if (strLJIJI == null) {
            strLJIJI = "";
        }
        int iLJIJ = draft.LJIJ();
        int iLJIIZILJ = draft.LJIIZILJ();
        String strLJIIL = draft.LJIIL();
        if (strLJIIL == null) {
            strLJIIL = "";
        }
        String strLJIILIIL = draft.LJIILIIL();
        if (strLJIILIIL != null) {
            str = strLJIILIIL;
        }
        return new AudioEffectParam(strLJIJI, iLJIJ, iLJIIZILJ, strLJIIL, str, draft.LJIILL(), draft.LJIILLIIL(), null, draft.LJIIJJI(), draft.LJIJJLI(), draft.LJIJJ(), draft.LJIILJJIL());
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeString(getUploadId());
        parcel.writeInt(getTrackType());
        parcel.writeInt(getTrackIndex());
        parcel.writeString(getEffectPath());
        parcel.writeString(getEffectTag());
        parcel.writeInt(getSeqIn());
        parcel.writeInt(getSeqOut());
        parcel.writeByteArray(getPreprocessResult());
        parcel.writeParcelable(this.challenge, i);
        parcel.writeInt(this.isVoiceConversion);
        parcel.writeString(this.voiceConversionAudioPath);
        parcel.writeString(this.selectVoiceTab);
    }

    public AudioEffectParam(String uploadId, int i, int i2, String effectPath, String effectTag, int i3, int i4, byte[] bArr, AVChallenge aVChallenge, int i5, String voiceConversionAudioPath, String selectVoiceTab) {
        Intrinsics.checkNotNullParameter(uploadId, "uploadId");
        Intrinsics.checkNotNullParameter(effectPath, "effectPath");
        Intrinsics.checkNotNullParameter(effectTag, "effectTag");
        Intrinsics.checkNotNullParameter(voiceConversionAudioPath, "voiceConversionAudioPath");
        Intrinsics.checkNotNullParameter(selectVoiceTab, "selectVoiceTab");
        this.uploadId = uploadId;
        this.trackType = i;
        this.trackIndex = i2;
        this.effectPath = effectPath;
        this.effectTag = effectTag;
        this.seqIn = i3;
        this.seqOut = i4;
        this.preprocessResult = bArr;
        this.challenge = aVChallenge;
        this.isVoiceConversion = i5;
        this.voiceConversionAudioPath = voiceConversionAudioPath;
        this.selectVoiceTab = selectVoiceTab;
    }
}
