package com.ss.android.ugc.aweme.poi.model.feed;

import X.C1912560zlD;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class TagRateSurveyFreqLimitInfo implements Serializable {
    public static final C1912560zlD Companion = new Object() { // from class: X.0zlD
    };
    public static final long serialVersionUID = 1;

    @SerializedName("freq_action_name")
    public final String freqActionName;

    @SerializedName("freq_action_type")
    public final Integer freqActionType;

    @SerializedName("freq_limit_seconds")
    public final Long freqLimitSeconds;

    public final TagRateSurveyFreqLimitInfo copy(Integer num, String str, Long l) {
        return new TagRateSurveyFreqLimitInfo(num, str, l);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TagRateSurveyFreqLimitInfo)) {
            return false;
        }
        TagRateSurveyFreqLimitInfo tagRateSurveyFreqLimitInfo = (TagRateSurveyFreqLimitInfo) obj;
        return Intrinsics.areEqual(this.freqActionType, tagRateSurveyFreqLimitInfo.freqActionType) && Intrinsics.areEqual(this.freqActionName, tagRateSurveyFreqLimitInfo.freqActionName) && Intrinsics.areEqual(this.freqLimitSeconds, tagRateSurveyFreqLimitInfo.freqLimitSeconds);
    }

    public int hashCode() {
        Integer num = this.freqActionType;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.freqActionName;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Long l = this.freqLimitSeconds;
        return iHashCode2 + (l != null ? l.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TagRateSurveyFreqLimitInfo(freqActionType=");
        sb.append(this.freqActionType);
        sb.append(", freqActionName=");
        sb.append(this.freqActionName);
        sb.append(", freqLimitSeconds=");
        sb.append(this.freqLimitSeconds);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getFreqActionName() {
        return this.freqActionName;
    }

    public final Integer getFreqActionType() {
        return this.freqActionType;
    }

    public final Long getFreqLimitSeconds() {
        return this.freqLimitSeconds;
    }

    public TagRateSurveyFreqLimitInfo() {
        this(0, "", 0L);
    }

    public TagRateSurveyFreqLimitInfo(Integer num, String str, Long l) {
        this.freqActionType = num;
        this.freqActionName = str;
        this.freqLimitSeconds = l;
    }
}
