package com.ss.android.ugc.aweme.poi.content.viewmodel;

import com.bytedance.ui_component.UI;
import com.bytedance.ui_component.UiState;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class PoiToolBarState extends UiState {
    public final UI ui;

    private Object[] getObjects() {
        return new Object[]{this.ui};
    }

    public final PoiToolBarState copy(UI ui) {
        Intrinsics.checkNotNullParameter(ui, "ui");
        return new PoiToolBarState(ui);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof PoiToolBarState) {
            return CheckNpe.checkEqual(((PoiToolBarState) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("PoiToolBarState:%s", getObjects());
    }

    @Override // com.bytedance.ui_component.UiState
    public UI getUi() {
        return this.ui;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PoiToolBarState(UI ui) {
        super(ui);
        Intrinsics.checkNotNullParameter(ui, "ui");
        this.ui = ui;
    }
}
