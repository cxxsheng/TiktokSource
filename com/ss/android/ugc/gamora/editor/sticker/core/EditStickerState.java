package com.ss.android.ugc.gamora.editor.sticker.core;

import X.C693740R2z;
import com.bytedance.jedi.arch.JediUnitEvent;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ui_component.UI;
import com.bytedance.ui_component.UiState;
import kotlin.Deprecated;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.Intrinsics;

@Deprecated(message = "use EditStickerStateV2 instead", replaceWith = @ReplaceWith(expression = "EditStickerStateV2", imports = {}))
/* loaded from: classes10.dex */
public final class EditStickerState extends UiState {
    public final JediUnitEvent dismissStickerHintText;
    public final UI ui;

    public final EditStickerState copy(UI ui, JediUnitEvent jediUnitEvent) {
        Intrinsics.checkNotNullParameter(ui, "ui");
        return new EditStickerState(ui, jediUnitEvent);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EditStickerState)) {
            return false;
        }
        EditStickerState editStickerState = (EditStickerState) obj;
        return Intrinsics.areEqual(this.ui, editStickerState.ui) && Intrinsics.areEqual(this.dismissStickerHintText, editStickerState.dismissStickerHintText);
    }

    public int hashCode() {
        int iHashCode = this.ui.hashCode() * 31;
        JediUnitEvent jediUnitEvent = this.dismissStickerHintText;
        return iHashCode + (jediUnitEvent == null ? 0 : jediUnitEvent.hashCode());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EditStickerState(ui=");
        sb.append(this.ui);
        sb.append(", dismissStickerHintText=");
        sb.append(this.dismissStickerHintText);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final JediUnitEvent getDismissStickerHintText() {
        return this.dismissStickerHintText;
    }

    @Override // com.bytedance.ui_component.UiState
    public UI getUi() {
        return this.ui;
    }

    public EditStickerState() {
        this(new C693740R2z(), null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EditStickerState(UI ui, JediUnitEvent jediUnitEvent) {
        super(ui);
        Intrinsics.checkNotNullParameter(ui, "ui");
        this.ui = ui;
        this.dismissStickerHintText = jediUnitEvent;
    }
}
