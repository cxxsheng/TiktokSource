package com.ss.android.ugc.aweme.im.sdk.chat.setting;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes6.dex */
public final class PhotoDetailContentConfigModel implements Serializable {
    public String title = "AI 合照";

    @SerializedName("gan_description")
    public String ganDescription = "上传照片，与朋友一起合照";

    @SerializedName("has_ai_avatar_content")
    public String hasAiAvatarContent = "我的 AI 形象";

    @SerializedName("no_ai_avatar_content")
    public String noAiAvatarContent = "上传你的数字形象，与朋友一起合照";

    @SerializedName("btn_join")
    public String btnJoin = "参与合照";

    @SerializedName("btn_remind_group_to_participate")
    public String btnRemindGroupToParticipate = "提醒群友参与合照";

    @SerializedName("btn_remind_private_to_participate")
    public String btnRemindPrivateToParticipant = "提醒朋友参与合照";

    @SerializedName("btn_i_know")
    public String btnIKnow = "我知道了";

    @SerializedName("btn_relaunch_photo")
    public String btnReLaunchPhoto = "重新发起合照";

    @SerializedName("status_wait_time_to_success")
    public String statusWaitTimeToSuccess = "预计等待 %s，完成会通知你";

    @SerializedName("status_wait_time_default")
    public String statusWaitTimeDefault = "生成完成将在聊天内通知你";

    @SerializedName("status_fail_title")
    public String statusFailTitle = "合照生成失败";

    @SerializedName("status_fail_description")
    public String statusFailDescription = "合照制作过程中出现问题，请重新发起";

    @SerializedName("status_expire_title")
    public String statusExpireTitle = "合照已过期";

    @SerializedName("status_expire_description")
    public String statusExpireDescription = "";

    public final String getBtnIKnow() {
        return this.btnIKnow;
    }

    public final String getBtnJoin() {
        return this.btnJoin;
    }

    public final String getBtnReLaunchPhoto() {
        return this.btnReLaunchPhoto;
    }

    public final String getBtnRemindGroupToParticipate() {
        return this.btnRemindGroupToParticipate;
    }

    public final String getBtnRemindPrivateToParticipant() {
        return this.btnRemindPrivateToParticipant;
    }

    public final String getGanDescription() {
        return this.ganDescription;
    }

    public final String getHasAiAvatarContent() {
        return this.hasAiAvatarContent;
    }

    public final String getNoAiAvatarContent() {
        return this.noAiAvatarContent;
    }

    public final String getStatusExpireDescription() {
        return this.statusExpireDescription;
    }

    public final String getStatusExpireTitle() {
        return this.statusExpireTitle;
    }

    public final String getStatusFailDescription() {
        return this.statusFailDescription;
    }

    public final String getStatusFailTitle() {
        return this.statusFailTitle;
    }

    public final String getStatusWaitTimeDefault() {
        return this.statusWaitTimeDefault;
    }

    public final String getStatusWaitTimeToSuccess() {
        return this.statusWaitTimeToSuccess;
    }

    public final String getTitle() {
        return this.title;
    }

    public final void setBtnIKnow(String str) {
        this.btnIKnow = str;
    }

    public final void setBtnJoin(String str) {
        this.btnJoin = str;
    }

    public final void setBtnReLaunchPhoto(String str) {
        this.btnReLaunchPhoto = str;
    }

    public final void setBtnRemindGroupToParticipate(String str) {
        this.btnRemindGroupToParticipate = str;
    }

    public final void setBtnRemindPrivateToParticipant(String str) {
        this.btnRemindPrivateToParticipant = str;
    }

    public final void setGanDescription(String str) {
        this.ganDescription = str;
    }

    public final void setHasAiAvatarContent(String str) {
        this.hasAiAvatarContent = str;
    }

    public final void setNoAiAvatarContent(String str) {
        this.noAiAvatarContent = str;
    }

    public final void setStatusExpireDescription(String str) {
        this.statusExpireDescription = str;
    }

    public final void setStatusExpireTitle(String str) {
        this.statusExpireTitle = str;
    }

    public final void setStatusFailDescription(String str) {
        this.statusFailDescription = str;
    }

    public final void setStatusFailTitle(String str) {
        this.statusFailTitle = str;
    }

    public final void setStatusWaitTimeDefault(String str) {
        this.statusWaitTimeDefault = str;
    }

    public final void setStatusWaitTimeToSuccess(String str) {
        this.statusWaitTimeToSuccess = str;
    }

    public final void setTitle(String str) {
        this.title = str;
    }
}
