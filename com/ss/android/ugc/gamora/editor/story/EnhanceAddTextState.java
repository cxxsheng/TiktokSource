package com.ss.android.ugc.gamora.editor.story;

import com.bytedance.jedi.arch.JediBooleanEvent;
import com.bytedance.ui_component.UI;
import com.bytedance.ui_component.UiState;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class EnhanceAddTextState extends UiState {
    public final JediBooleanEvent interruptOnceEvent;
    public final UI ui;

    private Object[] getObjects() {
        return new Object[]{this.ui, this.interruptOnceEvent};
    }

    public final EnhanceAddTextState copy(UI ui, JediBooleanEvent interruptOnceEvent) {
        Intrinsics.checkNotNullParameter(ui, "ui");
        Intrinsics.checkNotNullParameter(interruptOnceEvent, "interruptOnceEvent");
        return new EnhanceAddTextState(ui, interruptOnceEvent);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof EnhanceAddTextState) {
            return CheckNpe.checkEqual(((EnhanceAddTextState) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("EnhanceAddTextState:%s,%s", getObjects());
    }

    public final JediBooleanEvent getInterruptOnceEvent() {
        return this.interruptOnceEvent;
    }

    @Override // com.bytedance.ui_component.UiState
    public UI getUi() {
        return this.ui;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EnhanceAddTextState(UI ui, JediBooleanEvent interruptOnceEvent) {
        super(ui);
        Intrinsics.checkNotNullParameter(ui, "ui");
        Intrinsics.checkNotNullParameter(interruptOnceEvent, "interruptOnceEvent");
        this.ui = ui;
        this.interruptOnceEvent = interruptOnceEvent;
    }
}
