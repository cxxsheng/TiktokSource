package com.ss.android.ugc.aweme.im.group.impl.business.join.config.settings;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes6.dex */
public final class GroupManagerPageConfig implements Serializable {

    @SerializedName("entry_apply_main_title")
    public String entryApplyMainTitle;

    @SerializedName("entry_approval_default_sub_title")
    public String entryApprovalDefaultSubTitle;

    @SerializedName("entry_approval_main_title")
    public String entryApprovalMainTitle;

    @SerializedName("entry_approval_question_sub_title")
    public String entryApprovalQuestionSubTitle;

    @SerializedName("entry_threshold_main_title")
    public String entryThresholdMainTitle;

    public final String getEntryApplyMainTitle() {
        return this.entryApplyMainTitle;
    }

    public final String getEntryApprovalDefaultSubTitle() {
        return this.entryApprovalDefaultSubTitle;
    }

    public final String getEntryApprovalMainTitle() {
        return this.entryApprovalMainTitle;
    }

    public final String getEntryApprovalQuestionSubTitle() {
        return this.entryApprovalQuestionSubTitle;
    }

    public final String getEntryThresholdMainTitle() {
        return this.entryThresholdMainTitle;
    }

    public final void setEntryApplyMainTitle(String str) {
        this.entryApplyMainTitle = str;
    }

    public final void setEntryApprovalDefaultSubTitle(String str) {
        this.entryApprovalDefaultSubTitle = str;
    }

    public final void setEntryApprovalMainTitle(String str) {
        this.entryApprovalMainTitle = str;
    }

    public final void setEntryApprovalQuestionSubTitle(String str) {
        this.entryApprovalQuestionSubTitle = str;
    }

    public final void setEntryThresholdMainTitle(String str) {
        this.entryThresholdMainTitle = str;
    }
}
