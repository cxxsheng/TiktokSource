package com.ss.android.ugc.aweme.setting;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class TextMVTemplateLoadingResources {

    @SerializedName("loading_lottie_file")
    public final String loadingLottieFile;

    @SerializedName("loading_text")
    public final String loadingText;

    @SerializedName("loading_time_out")
    public final Long loadingTimeout;

    public final TextMVTemplateLoadingResources copy(String str, String str2, Long l) {
        return new TextMVTemplateLoadingResources(str, str2, l);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TextMVTemplateLoadingResources)) {
            return false;
        }
        TextMVTemplateLoadingResources textMVTemplateLoadingResources = (TextMVTemplateLoadingResources) obj;
        return Intrinsics.areEqual(this.loadingText, textMVTemplateLoadingResources.loadingText) && Intrinsics.areEqual(this.loadingLottieFile, textMVTemplateLoadingResources.loadingLottieFile) && Intrinsics.areEqual(this.loadingTimeout, textMVTemplateLoadingResources.loadingTimeout);
    }

    public int hashCode() {
        String str = this.loadingText;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.loadingLottieFile;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Long l = this.loadingTimeout;
        return iHashCode2 + (l != null ? l.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TextMVTemplateLoadingResources(loadingText=");
        sb.append(this.loadingText);
        sb.append(", loadingLottieFile=");
        sb.append(this.loadingLottieFile);
        sb.append(", loadingTimeout=");
        sb.append(this.loadingTimeout);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getLoadingLottieFile() {
        return this.loadingLottieFile;
    }

    public final String getLoadingText() {
        return this.loadingText;
    }

    public final Long getLoadingTimeout() {
        return this.loadingTimeout;
    }

    public TextMVTemplateLoadingResources() {
        this(null, null, null);
    }

    public TextMVTemplateLoadingResources(String str, String str2, Long l) {
        this.loadingText = str;
        this.loadingLottieFile = str2;
        this.loadingTimeout = l;
    }
}
