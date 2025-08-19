package com.ss.android.ugc.aweme.im.sdk.chatprofile.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.im.sdk.chat.HintNotice;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes31.dex */
public final class GroupUpgradeInfoResponse implements Serializable {

    @SerializedName("confirm_page")
    public PageConfig confirmPage;

    @SerializedName("confirm_upgrade_hint_msg")
    public HintNotice confirmUpgradeHintMsg;

    @SerializedName("next_group_member_limit")
    public int nextGroupMemberLimit;

    @SerializedName("next_step_hint_msg")
    public HintNotice nextStepHintMsg;

    @SerializedName("task_hint_msg")
    public HintNotice taskHintMsg;

    @SerializedName("task_list")
    public List<TaskListItem> taskList;

    @SerializedName("status_code")
    public Integer statusCode = 0;

    @SerializedName("status_msg")
    public String statusMsg = "";

    @SerializedName("allow_upgrade")
    public Boolean allowUpgrade = Boolean.TRUE;

    @SerializedName("reach_group_count_limit")
    public Boolean reachGroupCountLimit = Boolean.FALSE;

    public final Boolean getAllowUpgrade() {
        return this.allowUpgrade;
    }

    public final PageConfig getConfirmPage() {
        return this.confirmPage;
    }

    public final HintNotice getConfirmUpgradeHintMsg() {
        return this.confirmUpgradeHintMsg;
    }

    public final int getNextGroupMemberLimit() {
        return this.nextGroupMemberLimit;
    }

    public final HintNotice getNextStepHintMsg() {
        return this.nextStepHintMsg;
    }

    public final Boolean getReachGroupCountLimit() {
        return this.reachGroupCountLimit;
    }

    public final Integer getStatusCode() {
        return this.statusCode;
    }

    public final String getStatusMsg() {
        return this.statusMsg;
    }

    public final HintNotice getTaskHintMsg() {
        return this.taskHintMsg;
    }

    public final List<TaskListItem> getTaskList() {
        return this.taskList;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(super.toString());
        sb.append("taskList=");
        sb.append(this.taskList);
        sb.append(", allowUpgrade=");
        sb.append(this.allowUpgrade);
        sb.append(", taskHintMsg=");
        sb.append(this.taskHintMsg);
        sb.append(", confirmUpgradeHintMsg=");
        sb.append(this.confirmUpgradeHintMsg);
        sb.append(", nextStepHintMsg=");
        sb.append(this.nextStepHintMsg);
        sb.append(", confirmPage=");
        sb.append(this.confirmPage);
        return StringBuilderCache.release(sb);
    }

    public final void setAllowUpgrade(Boolean bool) {
        this.allowUpgrade = bool;
    }

    public final void setConfirmPage(PageConfig pageConfig) {
        this.confirmPage = pageConfig;
    }

    public final void setConfirmUpgradeHintMsg(HintNotice hintNotice) {
        this.confirmUpgradeHintMsg = hintNotice;
    }

    public final void setNextGroupMemberLimit(int i) {
        this.nextGroupMemberLimit = i;
    }

    public final void setNextStepHintMsg(HintNotice hintNotice) {
        this.nextStepHintMsg = hintNotice;
    }

    public final void setReachGroupCountLimit(Boolean bool) {
        this.reachGroupCountLimit = bool;
    }

    public final void setStatusCode(Integer num) {
        this.statusCode = num;
    }

    public final void setStatusMsg(String str) {
        this.statusMsg = str;
    }

    public final void setTaskHintMsg(HintNotice hintNotice) {
        this.taskHintMsg = hintNotice;
    }

    public final void setTaskList(List<TaskListItem> list) {
        this.taskList = list;
    }
}
