package com.bytedance.creativex.recorder.sticker.panel;

import X.C693740R2z;
import com.bytedance.ui_component.UI;
import com.bytedance.ui_component.UiState;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class StickerPanelState extends UiState {
    public final UI ui;

    private Object[] getObjects() {
        return new Object[]{this.ui};
    }

    public final StickerPanelState copy(UI ui) {
        Intrinsics.checkNotNullParameter(ui, "ui");
        return new StickerPanelState(ui);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof StickerPanelState) {
            return CheckNpe.checkEqual(((StickerPanelState) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("StickerPanelState:%s", getObjects());
    }

    @Override // com.bytedance.ui_component.UiState
    public UI getUi() {
        return this.ui;
    }

    public StickerPanelState() {
        this(new C693740R2z());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StickerPanelState(UI ui) {
        super(ui);
        Intrinsics.checkNotNullParameter(ui, "ui");
        this.ui = ui;
    }
}
