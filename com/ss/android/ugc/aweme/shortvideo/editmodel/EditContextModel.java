package com.ss.android.ugc.aweme.shortvideo.editmodel;

import com.ss.ugc.aweme.creative.ContextModel;
import java.util.LinkedHashMap;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* loaded from: classes11.dex */
public final class EditContextModel extends ContextModel {
    public boolean closeThumbnailByUser;
    public boolean editingThumbnailOpen;
    public boolean isNavi2PublishPage;
    public boolean openFilterPanel;
    public boolean packCountExceedLimit;
    public Boolean resetBizContext;

    public final boolean getCloseThumbnailByUser() {
        return this.closeThumbnailByUser;
    }

    public final boolean getEditingThumbnailOpen() {
        return this.editingThumbnailOpen;
    }

    public final boolean getOpenFilterPanel() {
        return this.openFilterPanel;
    }

    public final boolean getPackCountExceedLimit() {
        return this.packCountExceedLimit;
    }

    public final Boolean getResetBizContext() {
        return this.resetBizContext;
    }

    public final boolean isNavi2PublishPage() {
        return this.isNavi2PublishPage;
    }

    public final int getOrigin() {
        return getOriginal();
    }

    public final boolean getDontMergeVideoSegments() {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{-1, 1}).contains(Integer.valueOf(isVideoRecordToEditframeOptimized()));
    }

    public EditContextModel() {
        super(null, null, 0, -1, 0.0d, 0, false, -1, false, false, 0, 0, 0, 0, null, null, null, null, false, null, null, null, null, -1, 0, false, 0, null, null, 0, null, false, null, null, 0, null, null, null, null, null, null, new LinkedHashMap(), true);
    }

    public final void setCloseThumbnailByUser(boolean z) {
        this.closeThumbnailByUser = z;
    }

    public final void setDontMergeVideoSegments(boolean z) {
        setVideoRecordToEditframeOptimized(z ? 1 : 0);
    }

    public final void setEditingThumbnailOpen(boolean z) {
        this.editingThumbnailOpen = z;
    }

    public final void setNavi2PublishPage(boolean z) {
        this.isNavi2PublishPage = z;
    }

    public final void setOpenFilterPanel(boolean z) {
        this.openFilterPanel = z;
    }

    public final void setOrigin(int i) {
        setOriginal(i);
    }

    public final void setPackCountExceedLimit(boolean z) {
        this.packCountExceedLimit = z;
    }

    public final void setResetBizContext(Boolean bool) {
        this.resetBizContext = bool;
    }
}
