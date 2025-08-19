package com.ss.android.ugc.aweme.shortvideo.infini;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class InfiniAudioEffectData implements Serializable {

    @SerializedName("effectPath")
    public String effectPath;

    @SerializedName("effectTag")
    public String effectTag;

    @SerializedName("is_voice_conversion")
    public int isVoiceConversion;

    @SerializedName("select_from_voice_tab")
    public String selectVoiceTab;

    @SerializedName("uploadId")
    public String uploadId;

    @SerializedName("voice_conversion_audio_path")
    public String voiceConversionAudioPath;

    public final InfiniAudioEffectData copy(String str, String str2, String str3, int i, String str4, String selectVoiceTab) {
        Intrinsics.checkNotNullParameter(selectVoiceTab, "selectVoiceTab");
        return new InfiniAudioEffectData(str, str2, str3, i, str4, selectVoiceTab);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof InfiniAudioEffectData)) {
            return false;
        }
        InfiniAudioEffectData infiniAudioEffectData = (InfiniAudioEffectData) obj;
        return Intrinsics.areEqual(this.uploadId, infiniAudioEffectData.uploadId) && Intrinsics.areEqual(this.effectPath, infiniAudioEffectData.effectPath) && Intrinsics.areEqual(this.effectTag, infiniAudioEffectData.effectTag) && this.isVoiceConversion == infiniAudioEffectData.isVoiceConversion && Intrinsics.areEqual(this.voiceConversionAudioPath, infiniAudioEffectData.voiceConversionAudioPath) && Intrinsics.areEqual(this.selectVoiceTab, infiniAudioEffectData.selectVoiceTab);
    }

    public int hashCode() {
        String str = this.uploadId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.effectPath;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.effectTag;
        int iHashCode3 = (((iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.isVoiceConversion) * 31;
        String str4 = this.voiceConversionAudioPath;
        return ((iHashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31) + this.selectVoiceTab.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InfiniAudioEffectData(uploadId=");
        sb.append(this.uploadId);
        sb.append(", effectPath=");
        sb.append(this.effectPath);
        sb.append(", effectTag=");
        sb.append(this.effectTag);
        sb.append(", isVoiceConversion=");
        sb.append(this.isVoiceConversion);
        sb.append(", voiceConversionAudioPath=");
        sb.append(this.voiceConversionAudioPath);
        sb.append(", selectVoiceTab=");
        sb.append(this.selectVoiceTab);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getEffectPath() {
        return this.effectPath;
    }

    public final String getEffectTag() {
        return this.effectTag;
    }

    public final String getSelectVoiceTab() {
        return this.selectVoiceTab;
    }

    public final String getUploadId() {
        return this.uploadId;
    }

    public final String getVoiceConversionAudioPath() {
        return this.voiceConversionAudioPath;
    }

    public final int isVoiceConversion() {
        return this.isVoiceConversion;
    }

    /* renamed from: isVoiceConversion, reason: collision with other method in class */
    public final boolean m971isVoiceConversion() {
        if (this.isVoiceConversion == 1) {
            return true;
        }
        return false;
    }

    public InfiniAudioEffectData() {
        this(null, null, null, 0, "", "");
    }

    public final void setEffectPath(String str) {
        this.effectPath = str;
    }

    public final void setEffectTag(String str) {
        this.effectTag = str;
    }

    public final void setUploadId(String str) {
        this.uploadId = str;
    }

    public final void setVoiceConversion(int i) {
        this.isVoiceConversion = i;
    }

    public final void setVoiceConversionAudioPath(String str) {
        this.voiceConversionAudioPath = str;
    }

    public final void setSelectVoiceTab(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.selectVoiceTab = str;
    }

    public InfiniAudioEffectData(String str, String str2, String str3, int i, String str4, String selectVoiceTab) {
        Intrinsics.checkNotNullParameter(selectVoiceTab, "selectVoiceTab");
        this.uploadId = str;
        this.effectPath = str2;
        this.effectTag = str3;
        this.isVoiceConversion = i;
        this.voiceConversionAudioPath = str4;
        this.selectVoiceTab = selectVoiceTab;
    }
}
