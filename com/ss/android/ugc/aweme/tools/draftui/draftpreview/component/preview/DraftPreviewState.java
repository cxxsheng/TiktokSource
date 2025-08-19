package com.ss.android.ugc.aweme.tools.draftui.draftpreview.component.preview;

import X.C693740R2z;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ui_component.UI;
import com.bytedance.ui_component.UiState;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class DraftPreviewState extends UiState {
    public final AwemeDraft currentDraft;
    public final VideoPublishEditModel currentEditModel;
    public final ArrayList<AwemeDraft> draftList;
    public final boolean hasRestoreDraft;
    public final UI ui;

    public final DraftPreviewState copy(UI ui, ArrayList<AwemeDraft> arrayList, AwemeDraft awemeDraft, VideoPublishEditModel videoPublishEditModel, boolean z) {
        Intrinsics.checkNotNullParameter(ui, "ui");
        return new DraftPreviewState(ui, arrayList, awemeDraft, videoPublishEditModel, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DraftPreviewState)) {
            return false;
        }
        DraftPreviewState draftPreviewState = (DraftPreviewState) obj;
        return Intrinsics.areEqual(this.ui, draftPreviewState.ui) && Intrinsics.areEqual(this.draftList, draftPreviewState.draftList) && Intrinsics.areEqual(this.currentDraft, draftPreviewState.currentDraft) && Intrinsics.areEqual(this.currentEditModel, draftPreviewState.currentEditModel) && this.hasRestoreDraft == draftPreviewState.hasRestoreDraft;
    }

    public int hashCode() {
        int iHashCode = this.ui.hashCode() * 31;
        ArrayList<AwemeDraft> arrayList = this.draftList;
        int iHashCode2 = (iHashCode + (arrayList == null ? 0 : arrayList.hashCode())) * 31;
        AwemeDraft awemeDraft = this.currentDraft;
        int iHashCode3 = (iHashCode2 + (awemeDraft == null ? 0 : awemeDraft.hashCode())) * 31;
        VideoPublishEditModel videoPublishEditModel = this.currentEditModel;
        return ((iHashCode3 + (videoPublishEditModel != null ? videoPublishEditModel.hashCode() : 0)) * 31) + (this.hasRestoreDraft ? 1231 : 1237);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DraftPreviewState(ui=");
        sb.append(this.ui);
        sb.append(", draftList=");
        sb.append(this.draftList);
        sb.append(", currentDraft=");
        sb.append(this.currentDraft);
        sb.append(", currentEditModel=");
        sb.append(this.currentEditModel);
        sb.append(", hasRestoreDraft=");
        sb.append(this.hasRestoreDraft);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final AwemeDraft getCurrentDraft() {
        return this.currentDraft;
    }

    public final VideoPublishEditModel getCurrentEditModel() {
        return this.currentEditModel;
    }

    public final ArrayList<AwemeDraft> getDraftList() {
        return this.draftList;
    }

    public final boolean getHasRestoreDraft() {
        return this.hasRestoreDraft;
    }

    @Override // com.bytedance.ui_component.UiState
    public UI getUi() {
        return this.ui;
    }

    public DraftPreviewState() {
        this(new C693740R2z(), null, null, null, false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DraftPreviewState(UI ui, ArrayList<AwemeDraft> arrayList, AwemeDraft awemeDraft, VideoPublishEditModel videoPublishEditModel, boolean z) {
        super(ui);
        Intrinsics.checkNotNullParameter(ui, "ui");
        this.ui = ui;
        this.draftList = arrayList;
        this.currentDraft = awemeDraft;
        this.currentEditModel = videoPublishEditModel;
        this.hasRestoreDraft = z;
    }
}
