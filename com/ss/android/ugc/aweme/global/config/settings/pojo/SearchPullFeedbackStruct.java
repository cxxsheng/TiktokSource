package com.ss.android.ugc.aweme.global.config.settings.pojo;

import com.bytedance.ies.NullValueException;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes.dex */
public class SearchPullFeedbackStruct {

    @SerializedName("feedback_options")
    public SearchPullFeedbackOptions feedbackOptions;

    @SerializedName("is_open_feedback")
    public Boolean isOpenFeedback = Boolean.FALSE;

    @SerializedName("freq_per_query")
    public Integer freqPerQuery = 2;

    @SerializedName("freq_per_day")
    public Integer freqPerDay = 1000;

    public SearchPullFeedbackOptions getFeedbackOptions() throws NullValueException {
        SearchPullFeedbackOptions searchPullFeedbackOptions = this.feedbackOptions;
        if (searchPullFeedbackOptions != null) {
            return searchPullFeedbackOptions;
        }
        throw new NullValueException();
    }

    public Integer getFreqPerDay() throws NullValueException {
        Integer num = this.freqPerDay;
        if (num != null) {
            return num;
        }
        throw new NullValueException();
    }

    public Integer getFreqPerQuery() throws NullValueException {
        Integer num = this.freqPerQuery;
        if (num != null) {
            return num;
        }
        throw new NullValueException();
    }

    public Boolean getIsOpenFeedback() throws NullValueException {
        Boolean bool = this.isOpenFeedback;
        if (bool != null) {
            return bool;
        }
        throw new NullValueException();
    }
}
