package com.ss.android.ugc.aweme.session.pojo;

import com.ss.android.ugc.aweme.familiar.EditNextBtnConfig;
import com.ss.android.ugc.aweme.familiar.EditUiConfig;
import com.ss.android.ugc.aweme.familiar.QuickPublishBtnConfig;
import com.ss.android.ugc.aweme.familiar.SaveBtnConfig;
import com.ss.android.ugc.aweme.familiar.ShareBtnConfig;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes50.dex */
public final class EditUiConfigWrapper extends EditUiConfig {
    public final EditUiConfigSessionReference delegate;

    @Override // com.ss.android.ugc.aweme.familiar.EditUiConfig
    public List<String> getAllowList() {
        return this.delegate.getAllowList();
    }

    @Override // com.ss.android.ugc.aweme.familiar.EditUiConfig
    public Boolean getAutoFold() {
        return this.delegate.getAutoFold();
    }

    @Override // com.ss.android.ugc.aweme.familiar.EditUiConfig
    public List<String> getBlockList() {
        return this.delegate.getBlockList();
    }

    @Override // com.ss.android.ugc.aweme.familiar.EditUiConfig
    public boolean getDisableBegForStayDialog() {
        return this.delegate.getDisableBegForStayDialog();
    }

    @Override // com.ss.android.ugc.aweme.familiar.EditUiConfig
    public boolean getDropDraftOnExit() {
        return this.delegate.getDropDraftOnExit();
    }

    @Override // com.ss.android.ugc.aweme.familiar.EditUiConfig
    public boolean getEnableMusicSelection() {
        return this.delegate.getEnableMusicSelection();
    }

    @Override // com.ss.android.ugc.aweme.familiar.EditUiConfig
    public EditNextBtnConfig getNextBtnConfig() {
        return this.delegate.getNextBtnConfig();
    }

    @Override // com.ss.android.ugc.aweme.familiar.EditUiConfig
    public QuickPublishBtnConfig getQuickPublishBtnConfig() {
        return this.delegate.getQuickPublishBtnConfig();
    }

    @Override // com.ss.android.ugc.aweme.familiar.EditUiConfig
    public SaveBtnConfig getSaveBtnConfig() {
        return this.delegate.getSaveBtnConfig();
    }

    @Override // com.ss.android.ugc.aweme.familiar.EditUiConfig
    public String getSessionId() {
        return this.delegate.getSessionId();
    }

    @Override // com.ss.android.ugc.aweme.familiar.EditUiConfig
    public ShareBtnConfig getShareBtnConfig() {
        return this.delegate.getShareBtnConfig();
    }

    @Override // com.ss.android.ugc.aweme.familiar.EditUiConfig
    public ArrayList<Integer> getDisableToolbarList() {
        ArrayList<Integer> disableToolbarList = this.delegate.getDisableToolbarList();
        Intrinsics.checkNotNullExpressionValue(disableToolbarList, "getDisableToolbarList(...)");
        return disableToolbarList;
    }

    @Override // com.ss.android.ugc.aweme.familiar.EditUiConfig
    public void setAllowList(List<String> list) {
        this.delegate.setAllowList(list);
    }

    @Override // com.ss.android.ugc.aweme.familiar.EditUiConfig
    public void setAutoFold(Boolean bool) {
        this.delegate.setAutoFold(bool);
    }

    @Override // com.ss.android.ugc.aweme.familiar.EditUiConfig
    public void setBlockList(List<String> list) {
        this.delegate.setBlockList(list);
    }

    @Override // com.ss.android.ugc.aweme.familiar.EditUiConfig
    public void setDisableBegForStayDialog(boolean z) {
        this.delegate.setDisableBegForStayDialog(z);
    }

    @Override // com.ss.android.ugc.aweme.familiar.EditUiConfig
    public void setDropDraftOnExit(boolean z) {
        this.delegate.setDropDraftOnExit(z);
    }

    @Override // com.ss.android.ugc.aweme.familiar.EditUiConfig
    public void setEnableMusicSelection(boolean z) {
        this.delegate.setEnableMusicSelection(z);
    }

    @Override // com.ss.android.ugc.aweme.familiar.EditUiConfig
    public void setNextBtnConfig(EditNextBtnConfig editNextBtnConfig) {
        this.delegate.setNextBtnConfig(editNextBtnConfig);
    }

    @Override // com.ss.android.ugc.aweme.familiar.EditUiConfig
    public void setQuickPublishBtnConfig(QuickPublishBtnConfig quickPublishBtnConfig) {
        this.delegate.setQuickPublishBtnConfig(quickPublishBtnConfig);
    }

    @Override // com.ss.android.ugc.aweme.familiar.EditUiConfig
    public void setSaveBtnConfig(SaveBtnConfig saveBtnConfig) {
        this.delegate.setSaveBtnConfig(saveBtnConfig);
    }

    @Override // com.ss.android.ugc.aweme.familiar.EditUiConfig
    public void setSessionId(String str) {
        this.delegate.setSessionId(str);
    }

    @Override // com.ss.android.ugc.aweme.familiar.EditUiConfig
    public void setShareBtnConfig(ShareBtnConfig shareBtnConfig) {
        this.delegate.setShareBtnConfig(shareBtnConfig);
    }

    public EditUiConfigWrapper(EditUiConfigSessionReference delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.delegate = delegate;
    }

    @Override // com.ss.android.ugc.aweme.familiar.EditUiConfig
    public void setDisableToolbarList(ArrayList<Integer> value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.delegate.setDisableToolbarList(value);
    }
}
