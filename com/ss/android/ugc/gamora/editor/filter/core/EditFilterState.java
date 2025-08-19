package com.ss.android.ugc.gamora.editor.filter.core;

import X.C693630R2o;
import X.C693740R2z;
import com.bytedance.jedi.arch.JediBooleanEvent;
import com.bytedance.jedi.arch.JediUnitEvent;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ui_component.UI;
import com.bytedance.ui_component.UiState;
import com.ss.android.ugc.aweme.filter.FilterBean;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryResponse;
import java.util.List;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class EditFilterState extends UiState {
    public final JediUnitEvent cancelStatus;
    public final C693630R2o<FilterBean> curFilter;
    public final Map<EffectCategoryResponse, List<FilterBean>> data;
    public final JediBooleanEvent panelShow;
    public final UI ui;

    public final EditFilterState copy(JediBooleanEvent jediBooleanEvent, C693630R2o<? extends FilterBean> curFilter, JediUnitEvent jediUnitEvent, Map<EffectCategoryResponse, ? extends List<? extends FilterBean>> data, UI ui) {
        Intrinsics.checkNotNullParameter(curFilter, "curFilter");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(ui, "ui");
        return new EditFilterState(jediBooleanEvent, curFilter, jediUnitEvent, data, ui);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EditFilterState)) {
            return false;
        }
        EditFilterState editFilterState = (EditFilterState) obj;
        return Intrinsics.areEqual(this.panelShow, editFilterState.panelShow) && Intrinsics.areEqual(this.curFilter, editFilterState.curFilter) && Intrinsics.areEqual(this.cancelStatus, editFilterState.cancelStatus) && Intrinsics.areEqual(this.data, editFilterState.data) && Intrinsics.areEqual(this.ui, editFilterState.ui);
    }

    public int hashCode() {
        JediBooleanEvent jediBooleanEvent = this.panelShow;
        int iHashCode = (((jediBooleanEvent == null ? 0 : jediBooleanEvent.hashCode()) * 31) + this.curFilter.hashCode()) * 31;
        JediUnitEvent jediUnitEvent = this.cancelStatus;
        return ((((iHashCode + (jediUnitEvent != null ? jediUnitEvent.hashCode() : 0)) * 31) + this.data.hashCode()) * 31) + this.ui.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EditFilterState(panelShow=");
        sb.append(this.panelShow);
        sb.append(", curFilter=");
        sb.append(this.curFilter);
        sb.append(", cancelStatus=");
        sb.append(this.cancelStatus);
        sb.append(", data=");
        sb.append(this.data);
        sb.append(", ui=");
        sb.append(this.ui);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final JediUnitEvent getCancelStatus() {
        return this.cancelStatus;
    }

    public final C693630R2o<FilterBean> getCurFilter() {
        return this.curFilter;
    }

    public final Map<EffectCategoryResponse, List<FilterBean>> getData() {
        return this.data;
    }

    public final JediBooleanEvent getPanelShow() {
        return this.panelShow;
    }

    @Override // com.bytedance.ui_component.UiState
    public UI getUi() {
        return this.ui;
    }

    public EditFilterState() {
        this(null, new C693630R2o(null), null, MapsKt__MapsKt.emptyMap(), new C693740R2z());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public EditFilterState(JediBooleanEvent jediBooleanEvent, C693630R2o<? extends FilterBean> curFilter, JediUnitEvent jediUnitEvent, Map<EffectCategoryResponse, ? extends List<? extends FilterBean>> data, UI ui) {
        super(ui);
        Intrinsics.checkNotNullParameter(curFilter, "curFilter");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(ui, "ui");
        this.panelShow = jediBooleanEvent;
        this.curFilter = curFilter;
        this.cancelStatus = jediUnitEvent;
        this.data = data;
        this.ui = ui;
    }
}
