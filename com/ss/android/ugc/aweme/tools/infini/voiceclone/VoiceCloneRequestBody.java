package com.ss.android.ugc.aweme.tools.infini.voiceclone;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class VoiceCloneRequestBody {

    @SerializedName("action")
    public final Integer action;

    @SerializedName("prompt_audio_url")
    public final String audioUrl;

    @SerializedName("prompt_text")
    public final String promptText;

    @SerializedName("speaker")
    public final String speaker;

    @SerializedName("test_text")
    public final String testText;

    public final VoiceCloneRequestBody copy(String str, String str2, String str3, Integer num, String str4) {
        return new VoiceCloneRequestBody(str, str2, str3, num, str4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VoiceCloneRequestBody)) {
            return false;
        }
        VoiceCloneRequestBody voiceCloneRequestBody = (VoiceCloneRequestBody) obj;
        return Intrinsics.areEqual(this.audioUrl, voiceCloneRequestBody.audioUrl) && Intrinsics.areEqual(this.promptText, voiceCloneRequestBody.promptText) && Intrinsics.areEqual(this.testText, voiceCloneRequestBody.testText) && Intrinsics.areEqual(this.action, voiceCloneRequestBody.action) && Intrinsics.areEqual(this.speaker, voiceCloneRequestBody.speaker);
    }

    public int hashCode() {
        String str = this.audioUrl;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.promptText;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.testText;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num = this.action;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        String str4 = this.speaker;
        return iHashCode4 + (str4 != null ? str4.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VoiceCloneRequestBody(audioUrl=");
        sb.append(this.audioUrl);
        sb.append(", promptText=");
        sb.append(this.promptText);
        sb.append(", testText=");
        sb.append(this.testText);
        sb.append(", action=");
        sb.append(this.action);
        sb.append(", speaker=");
        sb.append(this.speaker);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer getAction() {
        return this.action;
    }

    public final String getAudioUrl() {
        return this.audioUrl;
    }

    public final String getPromptText() {
        return this.promptText;
    }

    public final String getSpeaker() {
        return this.speaker;
    }

    public final String getTestText() {
        return this.testText;
    }

    public VoiceCloneRequestBody() {
        this(null, null, null, null, null);
    }

    public VoiceCloneRequestBody(String str, String str2, String str3, Integer num, String str4) {
        this.audioUrl = str;
        this.promptText = str2;
        this.testText = str3;
        this.action = num;
        this.speaker = str4;
    }
}
