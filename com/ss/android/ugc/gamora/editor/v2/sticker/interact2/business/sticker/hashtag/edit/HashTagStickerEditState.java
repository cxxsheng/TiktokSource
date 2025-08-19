package com.ss.android.ugc.gamora.editor.v2.sticker.interact2.business.sticker.hashtag.edit;

import X.C693740R2z;
import com.bytedance.jedi.arch.JediUnitEvent;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ui_component.UI;
import com.bytedance.ui_component.UiState;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class HashTagStickerEditState extends UiState {
    public final JediUnitEvent enterEditPanel;
    public final UI ui;

    public final HashTagStickerEditState copy(UI ui, JediUnitEvent jediUnitEvent) {
        Intrinsics.checkNotNullParameter(ui, "ui");
        return new HashTagStickerEditState(ui, jediUnitEvent);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HashTagStickerEditState)) {
            return false;
        }
        HashTagStickerEditState hashTagStickerEditState = (HashTagStickerEditState) obj;
        return Intrinsics.areEqual(this.ui, hashTagStickerEditState.ui) && Intrinsics.areEqual(this.enterEditPanel, hashTagStickerEditState.enterEditPanel);
    }

    public int hashCode() {
        int iHashCode = this.ui.hashCode() * 31;
        JediUnitEvent jediUnitEvent = this.enterEditPanel;
        return iHashCode + (jediUnitEvent == null ? 0 : jediUnitEvent.hashCode());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HashTagStickerEditState(ui=");
        sb.append(this.ui);
        sb.append(", enterEditPanel=");
        sb.append(this.enterEditPanel);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final JediUnitEvent getEnterEditPanel() {
        return this.enterEditPanel;
    }

    @Override // com.bytedance.ui_component.UiState
    public UI getUi() {
        return this.ui;
    }

    public HashTagStickerEditState() {
        this(new C693740R2z(), null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HashTagStickerEditState(UI ui, JediUnitEvent jediUnitEvent) {
        super(ui);
        Intrinsics.checkNotNullParameter(ui, "ui");
        this.ui = ui;
        this.enterEditPanel = jediUnitEvent;
    }
}
