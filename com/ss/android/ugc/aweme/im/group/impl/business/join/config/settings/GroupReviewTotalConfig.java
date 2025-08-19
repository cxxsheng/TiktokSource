package com.ss.android.ugc.aweme.im.group.impl.business.join.config.settings;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes31.dex */
public final class GroupReviewTotalConfig implements Serializable {

    @SerializedName("answer_entry_group_question_page")
    public GroupQuestionPageConfig answerGroupQuestionPageConfig;

    @SerializedName("apply_to_group_card_page")
    public ApplyToGroupCardPageConfig applyToGroupCardPageConfig;

    @SerializedName("group_entry_limit_page")
    public GroupEntryLimitPageConfig groupEntryLimitPageConfig;

    @SerializedName("group_manage_page")
    public GroupManagerPageConfig groupManagerPageConfig;

    @SerializedName("set_entry_group_question_page")
    public GroupQuestionPageConfig setGroupQuestionPageConfig;

    public final GroupQuestionPageConfig getAnswerGroupQuestionPageConfig() {
        return this.answerGroupQuestionPageConfig;
    }

    public final ApplyToGroupCardPageConfig getApplyToGroupCardPageConfig() {
        return this.applyToGroupCardPageConfig;
    }

    public final GroupEntryLimitPageConfig getGroupEntryLimitPageConfig() {
        return this.groupEntryLimitPageConfig;
    }

    public final GroupManagerPageConfig getGroupManagerPageConfig() {
        return this.groupManagerPageConfig;
    }

    public final GroupQuestionPageConfig getSetGroupQuestionPageConfig() {
        return this.setGroupQuestionPageConfig;
    }

    public final void setAnswerGroupQuestionPageConfig(GroupQuestionPageConfig groupQuestionPageConfig) {
        this.answerGroupQuestionPageConfig = groupQuestionPageConfig;
    }

    public final void setApplyToGroupCardPageConfig(ApplyToGroupCardPageConfig applyToGroupCardPageConfig) {
        this.applyToGroupCardPageConfig = applyToGroupCardPageConfig;
    }

    public final void setGroupEntryLimitPageConfig(GroupEntryLimitPageConfig groupEntryLimitPageConfig) {
        this.groupEntryLimitPageConfig = groupEntryLimitPageConfig;
    }

    public final void setGroupManagerPageConfig(GroupManagerPageConfig groupManagerPageConfig) {
        this.groupManagerPageConfig = groupManagerPageConfig;
    }

    public final void setSetGroupQuestionPageConfig(GroupQuestionPageConfig groupQuestionPageConfig) {
        this.setGroupQuestionPageConfig = groupQuestionPageConfig;
    }
}
