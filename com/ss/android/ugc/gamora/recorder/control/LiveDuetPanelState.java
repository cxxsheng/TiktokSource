package com.ss.android.ugc.gamora.recorder.control;

import X.C693740R2z;
import com.bytedance.ui_component.UI;
import com.bytedance.ui_component.UiState;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class LiveDuetPanelState extends UiState {
    public final UI ui;

    private Object[] getObjects() {
        return new Object[]{this.ui};
    }

    public final LiveDuetPanelState copy(UI ui) {
        Intrinsics.checkNotNullParameter(ui, "ui");
        return new LiveDuetPanelState(ui);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof LiveDuetPanelState) {
            return CheckNpe.checkEqual(((LiveDuetPanelState) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("LiveDuetPanelState:%s", getObjects());
    }

    @Override // com.bytedance.ui_component.UiState
    public UI getUi() {
        return this.ui;
    }

    public LiveDuetPanelState() {
        this(new C693740R2z());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiveDuetPanelState(UI ui) {
        super(ui);
        Intrinsics.checkNotNullParameter(ui, "ui");
        this.ui = ui;
    }
}
