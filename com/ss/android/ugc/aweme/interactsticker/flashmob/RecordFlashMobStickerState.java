package com.ss.android.ugc.aweme.interactsticker.flashmob;

import X.C693740R2z;
import com.bytedance.jedi.arch.JediBooleanEvent;
import com.bytedance.jedi.arch.JediUnitEvent;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ui_component.UI;
import com.bytedance.ui_component.UiState;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class RecordFlashMobStickerState extends UiState {
    public final String createFlashMobById;
    public final JediUnitEvent enterEditPanel;
    public final JediUnitEvent initJoinMode;
    public final JediBooleanEvent showSticker;
    public final UI ui;

    public final RecordFlashMobStickerState copy(UI ui, JediUnitEvent jediUnitEvent, JediUnitEvent jediUnitEvent2, JediBooleanEvent jediBooleanEvent, String str) {
        Intrinsics.checkNotNullParameter(ui, "ui");
        return new RecordFlashMobStickerState(ui, jediUnitEvent, jediUnitEvent2, jediBooleanEvent, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RecordFlashMobStickerState)) {
            return false;
        }
        RecordFlashMobStickerState recordFlashMobStickerState = (RecordFlashMobStickerState) obj;
        return Intrinsics.areEqual(this.ui, recordFlashMobStickerState.ui) && Intrinsics.areEqual(this.enterEditPanel, recordFlashMobStickerState.enterEditPanel) && Intrinsics.areEqual(this.initJoinMode, recordFlashMobStickerState.initJoinMode) && Intrinsics.areEqual(this.showSticker, recordFlashMobStickerState.showSticker) && Intrinsics.areEqual(this.createFlashMobById, recordFlashMobStickerState.createFlashMobById);
    }

    public int hashCode() {
        int iHashCode = this.ui.hashCode() * 31;
        JediUnitEvent jediUnitEvent = this.enterEditPanel;
        int iHashCode2 = (iHashCode + (jediUnitEvent == null ? 0 : jediUnitEvent.hashCode())) * 31;
        JediUnitEvent jediUnitEvent2 = this.initJoinMode;
        int iHashCode3 = (iHashCode2 + (jediUnitEvent2 == null ? 0 : jediUnitEvent2.hashCode())) * 31;
        JediBooleanEvent jediBooleanEvent = this.showSticker;
        int iHashCode4 = (iHashCode3 + (jediBooleanEvent == null ? 0 : jediBooleanEvent.hashCode())) * 31;
        String str = this.createFlashMobById;
        return iHashCode4 + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RecordFlashMobStickerState(ui=");
        sb.append(this.ui);
        sb.append(", enterEditPanel=");
        sb.append(this.enterEditPanel);
        sb.append(", initJoinMode=");
        sb.append(this.initJoinMode);
        sb.append(", showSticker=");
        sb.append(this.showSticker);
        sb.append(", createFlashMobById=");
        sb.append(this.createFlashMobById);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getCreateFlashMobById() {
        return this.createFlashMobById;
    }

    public final JediUnitEvent getEnterEditPanel() {
        return this.enterEditPanel;
    }

    public final JediUnitEvent getInitJoinMode() {
        return this.initJoinMode;
    }

    public final JediBooleanEvent getShowSticker() {
        return this.showSticker;
    }

    @Override // com.bytedance.ui_component.UiState
    public UI getUi() {
        return this.ui;
    }

    public RecordFlashMobStickerState() {
        this(new C693740R2z(), null, null, null, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecordFlashMobStickerState(UI ui, JediUnitEvent jediUnitEvent, JediUnitEvent jediUnitEvent2, JediBooleanEvent jediBooleanEvent, String str) {
        super(ui);
        Intrinsics.checkNotNullParameter(ui, "ui");
        this.ui = ui;
        this.enterEditPanel = jediUnitEvent;
        this.initJoinMode = jediUnitEvent2;
        this.showSticker = jediBooleanEvent;
        this.createFlashMobById = str;
    }
}
