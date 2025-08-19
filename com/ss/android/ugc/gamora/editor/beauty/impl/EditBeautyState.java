package com.ss.android.ugc.gamora.editor.beauty.impl;

import X.C693740R2z;
import com.bytedance.jedi.arch.JediBooleanEvent;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ui_component.UI;
import com.bytedance.ui_component.UiState;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class EditBeautyState extends UiState {
    public final JediBooleanEvent panelShow;
    public final UI ui;

    public final EditBeautyState copy(JediBooleanEvent jediBooleanEvent, UI ui) {
        Intrinsics.checkNotNullParameter(ui, "ui");
        return new EditBeautyState(jediBooleanEvent, ui);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EditBeautyState)) {
            return false;
        }
        EditBeautyState editBeautyState = (EditBeautyState) obj;
        return Intrinsics.areEqual(this.panelShow, editBeautyState.panelShow) && Intrinsics.areEqual(this.ui, editBeautyState.ui);
    }

    public int hashCode() {
        JediBooleanEvent jediBooleanEvent = this.panelShow;
        return ((jediBooleanEvent == null ? 0 : jediBooleanEvent.hashCode()) * 31) + this.ui.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EditBeautyState(panelShow=");
        sb.append(this.panelShow);
        sb.append(", ui=");
        sb.append(this.ui);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final JediBooleanEvent getPanelShow() {
        return this.panelShow;
    }

    @Override // com.bytedance.ui_component.UiState
    public UI getUi() {
        return this.ui;
    }

    public EditBeautyState() {
        this(null, new C693740R2z());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EditBeautyState(JediBooleanEvent jediBooleanEvent, UI ui) {
        super(ui);
        Intrinsics.checkNotNullParameter(ui, "ui");
        this.panelShow = jediBooleanEvent;
        this.ui = ui;
    }
}
