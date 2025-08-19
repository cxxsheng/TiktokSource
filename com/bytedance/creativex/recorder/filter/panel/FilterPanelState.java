package com.bytedance.creativex.recorder.filter.panel;

import com.bytedance.jedi.arch.JediUnitEvent;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ui_component.UI;
import com.bytedance.ui_component.UiState;
import com.ss.android.ugc.aweme.filter.FilterBean;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryResponse;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class FilterPanelState extends UiState {
    public final Map<EffectCategoryResponse, List<FilterBean>> data;
    public final boolean disableFilter;
    public final JediUnitEvent enterFilterBoxEvent;
    public final Pair<Integer, String> pendingSelected;
    public final FilterBean selectedFilter;
    public final UI ui;

    public final FilterPanelState copy(UI ui, FilterBean filterBean, boolean z, Map<EffectCategoryResponse, ? extends List<? extends FilterBean>> data, JediUnitEvent jediUnitEvent, Pair<Integer, String> pendingSelected) {
        Intrinsics.checkNotNullParameter(ui, "ui");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(pendingSelected, "pendingSelected");
        return new FilterPanelState(ui, filterBean, z, data, jediUnitEvent, pendingSelected);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FilterPanelState)) {
            return false;
        }
        FilterPanelState filterPanelState = (FilterPanelState) obj;
        return Intrinsics.areEqual(this.ui, filterPanelState.ui) && Intrinsics.areEqual(this.selectedFilter, filterPanelState.selectedFilter) && this.disableFilter == filterPanelState.disableFilter && Intrinsics.areEqual(this.data, filterPanelState.data) && Intrinsics.areEqual(this.enterFilterBoxEvent, filterPanelState.enterFilterBoxEvent) && Intrinsics.areEqual(this.pendingSelected, filterPanelState.pendingSelected);
    }

    public int hashCode() {
        int iHashCode = this.ui.hashCode() * 31;
        FilterBean filterBean = this.selectedFilter;
        int iHashCode2 = (((((iHashCode + (filterBean == null ? 0 : filterBean.hashCode())) * 31) + (this.disableFilter ? 1231 : 1237)) * 31) + this.data.hashCode()) * 31;
        JediUnitEvent jediUnitEvent = this.enterFilterBoxEvent;
        return ((iHashCode2 + (jediUnitEvent != null ? jediUnitEvent.hashCode() : 0)) * 31) + this.pendingSelected.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FilterPanelState(ui=");
        sb.append(this.ui);
        sb.append(", selectedFilter=");
        sb.append(this.selectedFilter);
        sb.append(", disableFilter=");
        sb.append(this.disableFilter);
        sb.append(", data=");
        sb.append(this.data);
        sb.append(", enterFilterBoxEvent=");
        sb.append(this.enterFilterBoxEvent);
        sb.append(", pendingSelected=");
        sb.append(this.pendingSelected);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Map<EffectCategoryResponse, List<FilterBean>> getData() {
        return this.data;
    }

    public final boolean getDisableFilter() {
        return this.disableFilter;
    }

    public final JediUnitEvent getEnterFilterBoxEvent() {
        return this.enterFilterBoxEvent;
    }

    public final Pair<Integer, String> getPendingSelected() {
        return this.pendingSelected;
    }

    public final FilterBean getSelectedFilter() {
        return this.selectedFilter;
    }

    @Override // com.bytedance.ui_component.UiState
    public UI getUi() {
        return this.ui;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public FilterPanelState(UI ui, FilterBean filterBean, boolean z, Map<EffectCategoryResponse, ? extends List<? extends FilterBean>> data, JediUnitEvent jediUnitEvent, Pair<Integer, String> pendingSelected) {
        super(ui);
        Intrinsics.checkNotNullParameter(ui, "ui");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(pendingSelected, "pendingSelected");
        this.ui = ui;
        this.selectedFilter = filterBean;
        this.disableFilter = z;
        this.data = data;
        this.enterFilterBoxEvent = jediUnitEvent;
        this.pendingSelected = pendingSelected;
    }
}
