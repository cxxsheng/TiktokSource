package com.ss.android.ugc.aweme.flower.packet;

import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* loaded from: classes44.dex */
public final class FlowerRedPacketButtonConfig implements Serializable {

    @SerializedName("auto_open")
    public int autoOpenDialogType;

    @SerializedName("ad_blk")
    public final List<String> blackListEventType;

    @SerializedName("delay")
    public long delay;

    @SerializedName("d_deny_btn")
    public String dialogDenyBtn;

    @SerializedName("d_deny_btn_flash")
    public String dialogDenyBtnFl;

    @SerializedName("d_deny_msg")
    public String dialogDenyMsg;

    @SerializedName("d_deny_msg_flash")
    public String dialogDenyMsgFl;

    @SerializedName("d_deny_title")
    public String dialogDenyTitle;

    @SerializedName("d_deny_title_flash")
    public String dialogDenyTitleFl;

    @SerializedName("d_follow_btn")
    public String dialogFollowBtn;

    @SerializedName("d_follow_btn_flash")
    public String dialogFollowBtnFl;

    @SerializedName("d_follow_msg")
    public String dialogFollowMsg;

    @SerializedName("d_follow_msg_flash")
    public String dialogFollowMsgFl;

    @SerializedName("d_follow_title")
    public String dialogFollowTitle;

    @SerializedName("d_follow_title_flash")
    public String dialogFollowTitleFl;

    @SerializedName("ad_down_scene")
    public List<String> downgradeSceneList;

    @SerializedName("s_exh")
    public BtnStateConfig exhaustedState;

    @SerializedName("s_exp")
    public BtnStateConfig expiredState;

    @SerializedName("font")
    public final int fontSize;

    @SerializedName("height")
    public final int height;

    @SerializedName("s_not_op")
    public BtnStateConfig notOpenState;

    @SerializedName("s_not_op_o")
    public BtnStateConfig notOpenStateSelf;

    @SerializedName("s_op")
    public BtnStateConfig openedState;

    @SerializedName("enable")
    public boolean isEnable = true;

    @SerializedName("v_len")
    public long minVideoLength = 5000;

    @SerializedName("tout")
    public long openTimeOut = ImSdkSlowDbOpCostLimitSettings.DEFAULT;

    @SerializedName("backup_user")
    public boolean needBackupUserAfterPublish = true;

    @SerializedName("open_type")
    public final List<Integer> autoOpenPacketTypeList = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{1, 0});

    @SerializedName("toast_type")
    public final List<Integer> toastPacketTypeList = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{1, 0});

    @SerializedName("toast_msg")
    public final String toastMsg = "视频红包发布成功";

    @SerializedName("private_auto")
    public final boolean isPrivateVideoShouldAutoOpen = true;

    @SerializedName("ad_mob")
    public final List<String> checkMobPageList = CollectionsKt__CollectionsJVMKt.listOf("homepage_familiar");

    @SerializedName("ad_dlg")
    public boolean enableCheckPacketDialogShowing = true;

    @SerializedName("ad_publish_open_interval")
    public long publishOpenInterval = 500;

    public final int getAutoOpenDialogType() {
        return this.autoOpenDialogType;
    }

    public final List<Integer> getAutoOpenPacketTypeList() {
        return this.autoOpenPacketTypeList;
    }

    public final List<String> getBlackListEventType() {
        return this.blackListEventType;
    }

    public final List<String> getCheckMobPageList() {
        return this.checkMobPageList;
    }

    public final long getDelay() {
        return this.delay;
    }

    public final String getDialogDenyBtn() {
        return this.dialogDenyBtn;
    }

    public final String getDialogDenyBtnFl() {
        return this.dialogDenyBtnFl;
    }

    public final String getDialogDenyMsg() {
        return this.dialogDenyMsg;
    }

    public final String getDialogDenyMsgFl() {
        return this.dialogDenyMsgFl;
    }

    public final String getDialogDenyTitle() {
        return this.dialogDenyTitle;
    }

    public final String getDialogDenyTitleFl() {
        return this.dialogDenyTitleFl;
    }

    public final String getDialogFollowBtn() {
        return this.dialogFollowBtn;
    }

    public final String getDialogFollowBtnFl() {
        return this.dialogFollowBtnFl;
    }

    public final String getDialogFollowMsg() {
        return this.dialogFollowMsg;
    }

    public final String getDialogFollowMsgFl() {
        return this.dialogFollowMsgFl;
    }

    public final String getDialogFollowTitle() {
        return this.dialogFollowTitle;
    }

    public final String getDialogFollowTitleFl() {
        return this.dialogFollowTitleFl;
    }

    public final List<String> getDowngradeSceneList() {
        return this.downgradeSceneList;
    }

    public final boolean getEnableCheckPacketDialogShowing() {
        return this.enableCheckPacketDialogShowing;
    }

    public final BtnStateConfig getExhaustedState() {
        return this.exhaustedState;
    }

    public final BtnStateConfig getExpiredState() {
        return this.expiredState;
    }

    public final int getFontSize() {
        return this.fontSize;
    }

    public final int getHeight() {
        return this.height;
    }

    public final long getMinVideoLength() {
        return this.minVideoLength;
    }

    public final boolean getNeedBackupUserAfterPublish() {
        return this.needBackupUserAfterPublish;
    }

    public final BtnStateConfig getNotOpenState() {
        return this.notOpenState;
    }

    public final BtnStateConfig getNotOpenStateSelf() {
        return this.notOpenStateSelf;
    }

    public final long getOpenTimeOut() {
        return this.openTimeOut;
    }

    public final BtnStateConfig getOpenedState() {
        return this.openedState;
    }

    public final long getPublishOpenInterval() {
        return this.publishOpenInterval;
    }

    public final String getToastMsg() {
        return this.toastMsg;
    }

    public final List<Integer> getToastPacketTypeList() {
        return this.toastPacketTypeList;
    }

    public final boolean isEnable() {
        return this.isEnable;
    }

    public final boolean isPrivateVideoShouldAutoOpen() {
        return this.isPrivateVideoShouldAutoOpen;
    }

    public final void setAutoOpenDialogType(int i) {
        this.autoOpenDialogType = i;
    }

    public final void setDelay(long j) {
        this.delay = j;
    }

    public final void setDialogDenyBtn(String str) {
        this.dialogDenyBtn = str;
    }

    public final void setDialogDenyBtnFl(String str) {
        this.dialogDenyBtnFl = str;
    }

    public final void setDialogDenyMsg(String str) {
        this.dialogDenyMsg = str;
    }

    public final void setDialogDenyMsgFl(String str) {
        this.dialogDenyMsgFl = str;
    }

    public final void setDialogDenyTitle(String str) {
        this.dialogDenyTitle = str;
    }

    public final void setDialogDenyTitleFl(String str) {
        this.dialogDenyTitleFl = str;
    }

    public final void setDialogFollowBtn(String str) {
        this.dialogFollowBtn = str;
    }

    public final void setDialogFollowBtnFl(String str) {
        this.dialogFollowBtnFl = str;
    }

    public final void setDialogFollowMsg(String str) {
        this.dialogFollowMsg = str;
    }

    public final void setDialogFollowMsgFl(String str) {
        this.dialogFollowMsgFl = str;
    }

    public final void setDialogFollowTitle(String str) {
        this.dialogFollowTitle = str;
    }

    public final void setDialogFollowTitleFl(String str) {
        this.dialogFollowTitleFl = str;
    }

    public final void setDowngradeSceneList(List<String> list) {
        this.downgradeSceneList = list;
    }

    public final void setEnable(boolean z) {
        this.isEnable = z;
    }

    public final void setEnableCheckPacketDialogShowing(boolean z) {
        this.enableCheckPacketDialogShowing = z;
    }

    public final void setExhaustedState(BtnStateConfig btnStateConfig) {
        this.exhaustedState = btnStateConfig;
    }

    public final void setExpiredState(BtnStateConfig btnStateConfig) {
        this.expiredState = btnStateConfig;
    }

    public final void setMinVideoLength(long j) {
        this.minVideoLength = j;
    }

    public final void setNeedBackupUserAfterPublish(boolean z) {
        this.needBackupUserAfterPublish = z;
    }

    public final void setNotOpenState(BtnStateConfig btnStateConfig) {
        this.notOpenState = btnStateConfig;
    }

    public final void setNotOpenStateSelf(BtnStateConfig btnStateConfig) {
        this.notOpenStateSelf = btnStateConfig;
    }

    public final void setOpenTimeOut(long j) {
        this.openTimeOut = j;
    }

    public final void setOpenedState(BtnStateConfig btnStateConfig) {
        this.openedState = btnStateConfig;
    }

    public final void setPublishOpenInterval(long j) {
        this.publishOpenInterval = j;
    }
}
