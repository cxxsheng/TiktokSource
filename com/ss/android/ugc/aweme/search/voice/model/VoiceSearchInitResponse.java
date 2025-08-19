package com.ss.android.ugc.aweme.search.voice.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class VoiceSearchInitResponse implements Serializable {

    @SerializedName("data")
    public final VoiceSearchInitData data;

    @SerializedName("error_code")
    public final Integer errorCode;

    @SerializedName("message")
    public final String message;

    public final VoiceSearchInitResponse copy(VoiceSearchInitData voiceSearchInitData, Integer num, String str) {
        return new VoiceSearchInitResponse(voiceSearchInitData, num, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VoiceSearchInitResponse)) {
            return false;
        }
        VoiceSearchInitResponse voiceSearchInitResponse = (VoiceSearchInitResponse) obj;
        return Intrinsics.areEqual(this.data, voiceSearchInitResponse.data) && Intrinsics.areEqual(this.errorCode, voiceSearchInitResponse.errorCode) && Intrinsics.areEqual(this.message, voiceSearchInitResponse.message);
    }

    public int hashCode() {
        VoiceSearchInitData voiceSearchInitData = this.data;
        int iHashCode = (voiceSearchInitData == null ? 0 : voiceSearchInitData.hashCode()) * 31;
        Integer num = this.errorCode;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.message;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VoiceSearchInitResponse(data=");
        sb.append(this.data);
        sb.append(", errorCode=");
        sb.append(this.errorCode);
        sb.append(", message=");
        sb.append(this.message);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final VoiceSearchInitData getData() {
        return this.data;
    }

    public final Integer getErrorCode() {
        return this.errorCode;
    }

    public final String getMessage() {
        return this.message;
    }

    public VoiceSearchInitResponse() {
        this(null, null, null);
    }

    public VoiceSearchInitResponse(VoiceSearchInitData voiceSearchInitData, Integer num, String str) {
        this.data = voiceSearchInitData;
        this.errorCode = num;
        this.message = str;
    }
}
