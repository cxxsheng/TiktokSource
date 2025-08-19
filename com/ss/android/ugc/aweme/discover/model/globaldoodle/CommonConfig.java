package com.ss.android.ugc.aweme.discover.model.globaldoodle;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class CommonConfig implements Serializable {

    @SerializedName("byte_survey")
    public boolean byteSurvey;

    @SerializedName("byte_survey_url")
    public String byteSurveyUrl;

    public final CommonConfig copy(String str, boolean z) {
        return new CommonConfig(str, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CommonConfig)) {
            return false;
        }
        CommonConfig commonConfig = (CommonConfig) obj;
        return Intrinsics.areEqual(this.byteSurveyUrl, commonConfig.byteSurveyUrl) && this.byteSurvey == commonConfig.byteSurvey;
    }

    public int hashCode() {
        String str = this.byteSurveyUrl;
        return ((str == null ? 0 : str.hashCode()) * 31) + (this.byteSurvey ? 1231 : 1237);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommonConfig(byteSurveyUrl=");
        sb.append(this.byteSurveyUrl);
        sb.append(", byteSurvey=");
        sb.append(this.byteSurvey);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean getByteSurvey() {
        return this.byteSurvey;
    }

    public final String getByteSurveyUrl() {
        return this.byteSurveyUrl;
    }

    public CommonConfig() {
        this(null, false);
    }

    public final void setByteSurvey(boolean z) {
        this.byteSurvey = z;
    }

    public final void setByteSurveyUrl(String str) {
        this.byteSurveyUrl = str;
    }

    public CommonConfig(String str, boolean z) {
        this.byteSurveyUrl = str;
        this.byteSurvey = z;
    }
}
