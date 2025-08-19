package com.ss.android.ugc.aweme.familiar;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes50.dex */
public class EditUiConfig implements Serializable {
    public List<String> allowList;
    public Boolean autoFold;
    public List<String> blockList;
    public boolean disableBegForStayDialog;
    public boolean dropDraftOnExit;
    public EditNextBtnConfig nextBtnConfig;
    public QuickPublishBtnConfig quickPublishBtnConfig;
    public QuickPublishSchoolCircleBtnConfig quickPublishSchoolCircleBtnConfig;
    public SaveBtnConfig saveBtnConfig;
    public String sessionId;
    public ShareBtnConfig shareBtnConfig;
    public boolean enableMusicSelection = true;
    public ArrayList<Integer> disableToolbarList = new ArrayList<>();

    @Deprecated(message = "use allowList instead")
    public static /* synthetic */ void getDisableToolbarList$annotations() {
    }

    public List<String> getAllowList() {
        return this.allowList;
    }

    public Boolean getAutoFold() {
        return this.autoFold;
    }

    public List<String> getBlockList() {
        return this.blockList;
    }

    public boolean getDisableBegForStayDialog() {
        return this.disableBegForStayDialog;
    }

    public ArrayList<Integer> getDisableToolbarList() {
        return this.disableToolbarList;
    }

    public boolean getDropDraftOnExit() {
        return this.dropDraftOnExit;
    }

    public boolean getEnableMusicSelection() {
        return this.enableMusicSelection;
    }

    public EditNextBtnConfig getNextBtnConfig() {
        return this.nextBtnConfig;
    }

    public QuickPublishBtnConfig getQuickPublishBtnConfig() {
        return this.quickPublishBtnConfig;
    }

    public QuickPublishSchoolCircleBtnConfig getQuickPublishSchoolCircleBtnConfig() {
        return this.quickPublishSchoolCircleBtnConfig;
    }

    public SaveBtnConfig getSaveBtnConfig() {
        return this.saveBtnConfig;
    }

    public String getSessionId() {
        return this.sessionId;
    }

    public ShareBtnConfig getShareBtnConfig() {
        return this.shareBtnConfig;
    }

    public void setAllowList(List<String> list) {
        this.allowList = list;
    }

    public void setAutoFold(Boolean bool) {
        this.autoFold = bool;
    }

    public void setBlockList(List<String> list) {
        this.blockList = list;
    }

    public void setDisableBegForStayDialog(boolean z) {
        this.disableBegForStayDialog = z;
    }

    public void setDropDraftOnExit(boolean z) {
        this.dropDraftOnExit = z;
    }

    public void setEnableMusicSelection(boolean z) {
        this.enableMusicSelection = z;
    }

    public void setNextBtnConfig(EditNextBtnConfig editNextBtnConfig) {
        this.nextBtnConfig = editNextBtnConfig;
    }

    public void setQuickPublishBtnConfig(QuickPublishBtnConfig quickPublishBtnConfig) {
        this.quickPublishBtnConfig = quickPublishBtnConfig;
    }

    public void setQuickPublishSchoolCircleBtnConfig(QuickPublishSchoolCircleBtnConfig quickPublishSchoolCircleBtnConfig) {
        this.quickPublishSchoolCircleBtnConfig = quickPublishSchoolCircleBtnConfig;
    }

    public void setSaveBtnConfig(SaveBtnConfig saveBtnConfig) {
        this.saveBtnConfig = saveBtnConfig;
    }

    public void setSessionId(String str) {
        this.sessionId = str;
    }

    public void setShareBtnConfig(ShareBtnConfig shareBtnConfig) {
        this.shareBtnConfig = shareBtnConfig;
    }

    public void setDisableToolbarList(ArrayList<Integer> arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "<set-?>");
        this.disableToolbarList = arrayList;
    }

    public EditNextBtnConfig nextBtnConfig(Function1<? super EditNextBtnConfig, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        EditNextBtnConfig editNextBtnConfig = new EditNextBtnConfig();
        init.invoke(editNextBtnConfig);
        setNextBtnConfig(editNextBtnConfig);
        return editNextBtnConfig;
    }

    public QuickPublishBtnConfig quickPublishConfig(Function1<? super QuickPublishBtnConfig, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        QuickPublishBtnConfig quickPublishBtnConfig = new QuickPublishBtnConfig();
        init.invoke(quickPublishBtnConfig);
        setQuickPublishBtnConfig(quickPublishBtnConfig);
        return quickPublishBtnConfig;
    }

    public SaveBtnConfig saveConfig(Function1<? super SaveBtnConfig, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        SaveBtnConfig saveBtnConfig = new SaveBtnConfig();
        init.invoke(saveBtnConfig);
        setSaveBtnConfig(saveBtnConfig);
        return saveBtnConfig;
    }

    public ShareBtnConfig shareBtnConfig(Function1<? super ShareBtnConfig, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        ShareBtnConfig shareBtnConfig = new ShareBtnConfig();
        init.invoke(shareBtnConfig);
        setShareBtnConfig(shareBtnConfig);
        return shareBtnConfig;
    }
}
