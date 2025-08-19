package com.ss.android.ugc.gamora.editor.filter.indicator;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ui_component.UI;
import com.bytedance.ui_component.UiState;
import com.ss.android.ugc.aweme.filter.FilterBean;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class EditFilterIndicatorState extends UiState {
    public final FilterBean currentFilter;
    public final boolean isAutoUse;
    public final boolean isShowPrompt;
    public final UI ui;

    public final EditFilterIndicatorState copy(boolean z, boolean z2, FilterBean filterBean, UI ui) {
        Intrinsics.checkNotNullParameter(ui, "ui");
        return new EditFilterIndicatorState(z, z2, filterBean, ui);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EditFilterIndicatorState)) {
            return false;
        }
        EditFilterIndicatorState editFilterIndicatorState = (EditFilterIndicatorState) obj;
        return this.isAutoUse == editFilterIndicatorState.isAutoUse && this.isShowPrompt == editFilterIndicatorState.isShowPrompt && Intrinsics.areEqual(this.currentFilter, editFilterIndicatorState.currentFilter) && Intrinsics.areEqual(this.ui, editFilterIndicatorState.ui);
    }

    public int hashCode() {
        int i = (((this.isAutoUse ? 1231 : 1237) * 31) + (this.isShowPrompt ? 1231 : 1237)) * 31;
        FilterBean filterBean = this.currentFilter;
        return ((i + (filterBean == null ? 0 : filterBean.hashCode())) * 31) + this.ui.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EditFilterIndicatorState(isAutoUse=");
        sb.append(this.isAutoUse);
        sb.append(", isShowPrompt=");
        sb.append(this.isShowPrompt);
        sb.append(", currentFilter=");
        sb.append(this.currentFilter);
        sb.append(", ui=");
        sb.append(this.ui);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final FilterBean getCurrentFilter() {
        return this.currentFilter;
    }

    @Override // com.bytedance.ui_component.UiState
    public UI getUi() {
        return this.ui;
    }

    public final boolean isAutoUse() {
        return this.isAutoUse;
    }

    public final boolean isShowPrompt() {
        return this.isShowPrompt;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EditFilterIndicatorState(boolean z, boolean z2, FilterBean filterBean, UI ui) {
        super(ui);
        Intrinsics.checkNotNullParameter(ui, "ui");
        this.isAutoUse = z;
        this.isShowPrompt = z2;
        this.currentFilter = filterBean;
        this.ui = ui;
    }
}
