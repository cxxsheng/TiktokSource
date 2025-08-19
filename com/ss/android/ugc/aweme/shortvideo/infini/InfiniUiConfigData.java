package com.ss.android.ugc.aweme.shortvideo.infini;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.familiar.EditNextBtnConfig;
import com.ss.android.ugc.aweme.familiar.QuickPublishBtnConfig;
import com.ss.android.ugc.aweme.familiar.SaveBtnConfig;
import com.ss.android.ugc.aweme.familiar.ShareBtnConfig;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class InfiniUiConfigData implements Serializable {
    public List<String> allowList;
    public Boolean autoFold;
    public List<String> blockList;
    public ArrayList<Integer> disableToolbarList;
    public boolean dropDraftOnExit;
    public boolean enableMusicSelection;
    public Boolean isShowRetainPopup;
    public EditNextBtnConfig nextBtnConfig;
    public QuickPublishBtnConfig quickPublishBtnConfig;
    public SaveBtnConfig saveBtnConfig;
    public ShareBtnConfig shareBtnConfig;
    public boolean showGenericTemplatePanel;
    public boolean showImageTemplatePanel;

    @Deprecated(message = "use allowList instead")
    public static /* synthetic */ void getDisableToolbarList$annotations() {
    }

    @Deprecated(message = "not work")
    public static /* synthetic */ void getDropDraftOnExit$annotations() {
    }

    public final InfiniUiConfigData copy(Boolean bool) {
        return new InfiniUiConfigData(bool);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof InfiniUiConfigData) && Intrinsics.areEqual(this.isShowRetainPopup, ((InfiniUiConfigData) obj).isShowRetainPopup);
    }

    public int hashCode() {
        Boolean bool = this.isShowRetainPopup;
        if (bool == null) {
            return 0;
        }
        return bool.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InfiniUiConfigData(isShowRetainPopup=");
        sb.append(this.isShowRetainPopup);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<String> getAllowList() {
        return this.allowList;
    }

    public final Boolean getAutoFold() {
        return this.autoFold;
    }

    public final List<String> getBlockList() {
        return this.blockList;
    }

    public final ArrayList<Integer> getDisableToolbarList() {
        return this.disableToolbarList;
    }

    public final boolean getDropDraftOnExit() {
        return this.dropDraftOnExit;
    }

    public final boolean getEnableMusicSelection() {
        return this.enableMusicSelection;
    }

    public final EditNextBtnConfig getNextBtnConfig() {
        return this.nextBtnConfig;
    }

    public final QuickPublishBtnConfig getQuickPublishBtnConfig() {
        return this.quickPublishBtnConfig;
    }

    public final SaveBtnConfig getSaveBtnConfig() {
        return this.saveBtnConfig;
    }

    public final ShareBtnConfig getShareBtnConfig() {
        return this.shareBtnConfig;
    }

    public final boolean getShowGenericTemplatePanel() {
        return this.showGenericTemplatePanel;
    }

    public final boolean getShowImageTemplatePanel() {
        return this.showImageTemplatePanel;
    }

    public final Boolean isShowRetainPopup() {
        return this.isShowRetainPopup;
    }

    public InfiniUiConfigData() {
        this(null);
    }

    public final void setAllowList(List<String> list) {
        this.allowList = list;
    }

    public final void setAutoFold(Boolean bool) {
        this.autoFold = bool;
    }

    public final void setBlockList(List<String> list) {
        this.blockList = list;
    }

    public final void setDropDraftOnExit(boolean z) {
        this.dropDraftOnExit = z;
    }

    public final void setEnableMusicSelection(boolean z) {
        this.enableMusicSelection = z;
    }

    public final void setNextBtnConfig(EditNextBtnConfig editNextBtnConfig) {
        this.nextBtnConfig = editNextBtnConfig;
    }

    public final void setQuickPublishBtnConfig(QuickPublishBtnConfig quickPublishBtnConfig) {
        this.quickPublishBtnConfig = quickPublishBtnConfig;
    }

    public final void setSaveBtnConfig(SaveBtnConfig saveBtnConfig) {
        this.saveBtnConfig = saveBtnConfig;
    }

    public final void setShareBtnConfig(ShareBtnConfig shareBtnConfig) {
        this.shareBtnConfig = shareBtnConfig;
    }

    public final void setShowGenericTemplatePanel(boolean z) {
        this.showGenericTemplatePanel = z;
    }

    public final void setShowImageTemplatePanel(boolean z) {
        this.showImageTemplatePanel = z;
    }

    public final void setShowRetainPopup(Boolean bool) {
        this.isShowRetainPopup = bool;
    }

    public final void setDisableToolbarList(ArrayList<Integer> arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "<set-?>");
        this.disableToolbarList = arrayList;
    }

    public InfiniUiConfigData(Boolean bool) {
        this.isShowRetainPopup = bool;
        this.enableMusicSelection = true;
        this.disableToolbarList = new ArrayList<>();
    }
}
