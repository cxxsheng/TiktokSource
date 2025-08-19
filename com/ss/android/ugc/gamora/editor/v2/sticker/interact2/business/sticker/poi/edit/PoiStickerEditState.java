package com.ss.android.ugc.gamora.editor.v2.sticker.interact2.business.sticker.poi.edit;

import X.C693740R2z;
import com.bytedance.jedi.arch.JediUnitEvent;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ui_component.UI;
import com.bytedance.ui_component.UiState;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class PoiStickerEditState extends UiState {
    public final JediUnitEvent changePoiEvent;
    public final JediUnitEvent enterEditPanel;
    public final UI ui;

    public final PoiStickerEditState copy(UI ui, JediUnitEvent jediUnitEvent, JediUnitEvent jediUnitEvent2) {
        Intrinsics.checkNotNullParameter(ui, "ui");
        return new PoiStickerEditState(ui, jediUnitEvent, jediUnitEvent2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PoiStickerEditState)) {
            return false;
        }
        PoiStickerEditState poiStickerEditState = (PoiStickerEditState) obj;
        return Intrinsics.areEqual(this.ui, poiStickerEditState.ui) && Intrinsics.areEqual(this.enterEditPanel, poiStickerEditState.enterEditPanel) && Intrinsics.areEqual(this.changePoiEvent, poiStickerEditState.changePoiEvent);
    }

    public int hashCode() {
        int iHashCode = this.ui.hashCode() * 31;
        JediUnitEvent jediUnitEvent = this.enterEditPanel;
        int iHashCode2 = (iHashCode + (jediUnitEvent == null ? 0 : jediUnitEvent.hashCode())) * 31;
        JediUnitEvent jediUnitEvent2 = this.changePoiEvent;
        return iHashCode2 + (jediUnitEvent2 != null ? jediUnitEvent2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PoiStickerEditState(ui=");
        sb.append(this.ui);
        sb.append(", enterEditPanel=");
        sb.append(this.enterEditPanel);
        sb.append(", changePoiEvent=");
        sb.append(this.changePoiEvent);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final JediUnitEvent getChangePoiEvent() {
        return this.changePoiEvent;
    }

    public final JediUnitEvent getEnterEditPanel() {
        return this.enterEditPanel;
    }

    @Override // com.bytedance.ui_component.UiState
    public UI getUi() {
        return this.ui;
    }

    public PoiStickerEditState() {
        this(new C693740R2z(), null, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PoiStickerEditState(UI ui, JediUnitEvent jediUnitEvent, JediUnitEvent jediUnitEvent2) {
        super(ui);
        Intrinsics.checkNotNullParameter(ui, "ui");
        this.ui = ui;
        this.enterEditPanel = jediUnitEvent;
        this.changePoiEvent = jediUnitEvent2;
    }
}
