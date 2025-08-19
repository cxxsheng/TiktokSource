package com.ss.android.ugc.aweme.shortvideo.subtitle;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class SubmitAudioBody implements Serializable {

    @SerializedName("language")
    public String language;

    @SerializedName("mandarin_translation_disabled")
    public Boolean mandarinTranslationDisabled;

    @SerializedName("status_code")
    public int statusCode;

    @SerializedName("status_msg")
    public String statusMsg;

    @SerializedName("video_caption")
    public QueryAudioResponse videoCaption;

    public final SubmitAudioBody copy(int i, QueryAudioResponse videoCaption, String statusMsg, Boolean bool, String str) {
        Intrinsics.checkNotNullParameter(videoCaption, "videoCaption");
        Intrinsics.checkNotNullParameter(statusMsg, "statusMsg");
        return new SubmitAudioBody(i, videoCaption, statusMsg, bool, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SubmitAudioBody)) {
            return false;
        }
        SubmitAudioBody submitAudioBody = (SubmitAudioBody) obj;
        return this.statusCode == submitAudioBody.statusCode && Intrinsics.areEqual(this.videoCaption, submitAudioBody.videoCaption) && Intrinsics.areEqual(this.statusMsg, submitAudioBody.statusMsg) && Intrinsics.areEqual(this.mandarinTranslationDisabled, submitAudioBody.mandarinTranslationDisabled) && Intrinsics.areEqual(this.language, submitAudioBody.language);
    }

    public int hashCode() {
        int iHashCode = ((((this.statusCode * 31) + this.videoCaption.hashCode()) * 31) + this.statusMsg.hashCode()) * 31;
        Boolean bool = this.mandarinTranslationDisabled;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        String str = this.language;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SubmitAudioBody(statusCode=");
        sb.append(this.statusCode);
        sb.append(", videoCaption=");
        sb.append(this.videoCaption);
        sb.append(", statusMsg=");
        sb.append(this.statusMsg);
        sb.append(", mandarinTranslationDisabled=");
        sb.append(this.mandarinTranslationDisabled);
        sb.append(", language=");
        sb.append(this.language);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getLanguage() {
        return this.language;
    }

    public final Boolean getMandarinTranslationDisabled() {
        return this.mandarinTranslationDisabled;
    }

    public final int getStatusCode() {
        return this.statusCode;
    }

    public final String getStatusMsg() {
        return this.statusMsg;
    }

    public final QueryAudioResponse getVideoCaption() {
        return this.videoCaption;
    }

    public SubmitAudioBody() {
        this(0, new QueryAudioResponse("", 0, "", new ArrayList()), "", null, null);
    }

    public final void setLanguage(String str) {
        this.language = str;
    }

    public final void setMandarinTranslationDisabled(Boolean bool) {
        this.mandarinTranslationDisabled = bool;
    }

    public final void setStatusCode(int i) {
        this.statusCode = i;
    }

    public final void setStatusMsg(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.statusMsg = str;
    }

    public final void setVideoCaption(QueryAudioResponse queryAudioResponse) {
        Intrinsics.checkNotNullParameter(queryAudioResponse, "<set-?>");
        this.videoCaption = queryAudioResponse;
    }

    public SubmitAudioBody(int i, QueryAudioResponse videoCaption, String statusMsg, Boolean bool, String str) {
        Intrinsics.checkNotNullParameter(videoCaption, "videoCaption");
        Intrinsics.checkNotNullParameter(statusMsg, "statusMsg");
        this.statusCode = i;
        this.videoCaption = videoCaption;
        this.statusMsg = statusMsg;
        this.mandarinTranslationDisabled = bool;
        this.language = str;
    }
}
