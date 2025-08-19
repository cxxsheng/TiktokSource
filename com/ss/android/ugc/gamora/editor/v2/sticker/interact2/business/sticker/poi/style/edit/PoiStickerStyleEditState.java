package com.ss.android.ugc.gamora.editor.v2.sticker.interact2.business.sticker.poi.style.edit;

import X.C693740R2z;
import com.bytedance.jedi.arch.JediBooleanEvent;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ui_component.UI;
import com.bytedance.ui_component.UiState;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class PoiStickerStyleEditState extends UiState {
    public final JediBooleanEvent enterEditPanel;
    public final UI ui;

    public final PoiStickerStyleEditState copy(UI ui, JediBooleanEvent jediBooleanEvent) {
        Intrinsics.checkNotNullParameter(ui, "ui");
        return new PoiStickerStyleEditState(ui, jediBooleanEvent);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PoiStickerStyleEditState)) {
            return false;
        }
        PoiStickerStyleEditState poiStickerStyleEditState = (PoiStickerStyleEditState) obj;
        return Intrinsics.areEqual(this.ui, poiStickerStyleEditState.ui) && Intrinsics.areEqual(this.enterEditPanel, poiStickerStyleEditState.enterEditPanel);
    }

    public int hashCode() {
        int iHashCode = this.ui.hashCode() * 31;
        JediBooleanEvent jediBooleanEvent = this.enterEditPanel;
        return iHashCode + (jediBooleanEvent == null ? 0 : jediBooleanEvent.hashCode());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PoiStickerStyleEditState(ui=");
        sb.append(this.ui);
        sb.append(", enterEditPanel=");
        sb.append(this.enterEditPanel);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final JediBooleanEvent getEnterEditPanel() {
        return this.enterEditPanel;
    }

    @Override // com.bytedance.ui_component.UiState
    public UI getUi() {
        return this.ui;
    }

    public PoiStickerStyleEditState() {
        this(new C693740R2z(), null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PoiStickerStyleEditState(UI ui, JediBooleanEvent jediBooleanEvent) {
        super(ui);
        Intrinsics.checkNotNullParameter(ui, "ui");
        this.ui = ui;
        this.enterEditPanel = jediBooleanEvent;
    }
}
