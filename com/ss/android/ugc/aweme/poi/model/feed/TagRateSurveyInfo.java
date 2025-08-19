package com.ss.android.ugc.aweme.poi.model.feed;

import X.C1915180zpR;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.poi.model.PoiLynxStruct;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class TagRateSurveyInfo implements Serializable {
    public static final C1915180zpR Companion = new Object() { // from class: X.0zpR
    };
    public static final long serialVersionUID = 1;

    @SerializedName("freq_limit_info")
    public final List<TagRateSurveyFreqLimitInfo> freqLimitInfo;

    @SerializedName("survey_position")
    public final int surveyPosition;

    @SerializedName("survey_question")
    public final PoiLynxStruct surveyQuestion;

    public final TagRateSurveyInfo copy(int i, PoiLynxStruct poiLynxStruct, List<TagRateSurveyFreqLimitInfo> list) {
        return new TagRateSurveyInfo(i, poiLynxStruct, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TagRateSurveyInfo)) {
            return false;
        }
        TagRateSurveyInfo tagRateSurveyInfo = (TagRateSurveyInfo) obj;
        return this.surveyPosition == tagRateSurveyInfo.surveyPosition && Intrinsics.areEqual(this.surveyQuestion, tagRateSurveyInfo.surveyQuestion) && Intrinsics.areEqual(this.freqLimitInfo, tagRateSurveyInfo.freqLimitInfo);
    }

    public int hashCode() {
        int i = this.surveyPosition * 31;
        PoiLynxStruct poiLynxStruct = this.surveyQuestion;
        int iHashCode = (i + (poiLynxStruct == null ? 0 : poiLynxStruct.hashCode())) * 31;
        List<TagRateSurveyFreqLimitInfo> list = this.freqLimitInfo;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TagRateSurveyInfo(surveyPosition=");
        sb.append(this.surveyPosition);
        sb.append(", surveyQuestion=");
        sb.append(this.surveyQuestion);
        sb.append(", freqLimitInfo=");
        sb.append(this.freqLimitInfo);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<TagRateSurveyFreqLimitInfo> getFreqLimitInfo() {
        return this.freqLimitInfo;
    }

    public final int getSurveyPosition() {
        return this.surveyPosition;
    }

    public final PoiLynxStruct getSurveyQuestion() {
        return this.surveyQuestion;
    }

    public TagRateSurveyInfo() {
        this(0, null, null);
    }

    public TagRateSurveyInfo(int i, PoiLynxStruct poiLynxStruct, List<TagRateSurveyFreqLimitInfo> list) {
        this.surveyPosition = i;
        this.surveyQuestion = poiLynxStruct;
        this.freqLimitInfo = list;
    }
}
