package com.ss.android.ugc.gamora.editor.hint;

import X.C0R30;
import com.bytedance.ui_component.UI;
import com.bytedance.ui_component.UiState;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class EditHintState extends UiState {
    public final UI ui;

    private Object[] getObjects() {
        return new Object[]{this.ui};
    }

    public final EditHintState copy(UI ui) {
        Intrinsics.checkNotNullParameter(ui, "ui");
        return new EditHintState(ui);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof EditHintState) {
            return CheckNpe.checkEqual(((EditHintState) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("EditHintState:%s", getObjects());
    }

    @Override // com.bytedance.ui_component.UiState
    public UI getUi() {
        return this.ui;
    }

    public EditHintState() {
        this(new C0R30());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EditHintState(UI ui) {
        super(ui);
        Intrinsics.checkNotNullParameter(ui, "ui");
        this.ui = ui;
    }
}
