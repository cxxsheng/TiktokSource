package com.ss.android.ugc.gamora.editor.sticker.panel;

import X.C693740R2z;
import com.bytedance.jedi.arch.JediBooleanEvent;
import com.bytedance.jedi.arch.JediPairEvent;
import com.bytedance.jedi.arch.JediTripeEvent;
import com.bytedance.jedi.arch.JediUnitEvent;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ui_component.UI;
import com.bytedance.ui_component.UiState;
import com.ss.android.ugc.aweme.editSticker.model.StickerMobParams;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class EditStickerPanelState extends UiState {
    public final JediBooleanEvent hidePanelEvent;
    public final JediTripeEvent<Effect, String, Boolean> launchChooseImageActivityEvent;
    public final JediUnitEvent launchSearchPanel;
    public final JediUnitEvent locationErrorEvent;
    public final JediUnitEvent refreshCustomStickerEvent;
    public final JediTripeEvent<Effect, String, StickerMobParams> selectEffectEvent;
    public final JediPairEvent<Boolean, String> stickerViewVisibleEvent;
    public final JediUnitEvent temperatureErrorEvent;
    public final UI ui;

    public final EditStickerPanelState copy(JediPairEvent<Boolean, String> jediPairEvent, JediTripeEvent<Effect, String, StickerMobParams> jediTripeEvent, JediUnitEvent jediUnitEvent, JediUnitEvent jediUnitEvent2, JediTripeEvent<Effect, String, Boolean> jediTripeEvent2, JediUnitEvent jediUnitEvent3, JediBooleanEvent jediBooleanEvent, JediUnitEvent jediUnitEvent4, UI ui) {
        Intrinsics.checkNotNullParameter(ui, "ui");
        return new EditStickerPanelState(jediPairEvent, jediTripeEvent, jediUnitEvent, jediUnitEvent2, jediTripeEvent2, jediUnitEvent3, jediBooleanEvent, jediUnitEvent4, ui);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EditStickerPanelState)) {
            return false;
        }
        EditStickerPanelState editStickerPanelState = (EditStickerPanelState) obj;
        return Intrinsics.areEqual(this.stickerViewVisibleEvent, editStickerPanelState.stickerViewVisibleEvent) && Intrinsics.areEqual(this.selectEffectEvent, editStickerPanelState.selectEffectEvent) && Intrinsics.areEqual(this.locationErrorEvent, editStickerPanelState.locationErrorEvent) && Intrinsics.areEqual(this.temperatureErrorEvent, editStickerPanelState.temperatureErrorEvent) && Intrinsics.areEqual(this.launchChooseImageActivityEvent, editStickerPanelState.launchChooseImageActivityEvent) && Intrinsics.areEqual(this.launchSearchPanel, editStickerPanelState.launchSearchPanel) && Intrinsics.areEqual(this.hidePanelEvent, editStickerPanelState.hidePanelEvent) && Intrinsics.areEqual(this.refreshCustomStickerEvent, editStickerPanelState.refreshCustomStickerEvent) && Intrinsics.areEqual(this.ui, editStickerPanelState.ui);
    }

    public int hashCode() {
        JediPairEvent<Boolean, String> jediPairEvent = this.stickerViewVisibleEvent;
        int iHashCode = (jediPairEvent == null ? 0 : jediPairEvent.hashCode()) * 31;
        JediTripeEvent<Effect, String, StickerMobParams> jediTripeEvent = this.selectEffectEvent;
        int iHashCode2 = (iHashCode + (jediTripeEvent == null ? 0 : jediTripeEvent.hashCode())) * 31;
        JediUnitEvent jediUnitEvent = this.locationErrorEvent;
        int iHashCode3 = (iHashCode2 + (jediUnitEvent == null ? 0 : jediUnitEvent.hashCode())) * 31;
        JediUnitEvent jediUnitEvent2 = this.temperatureErrorEvent;
        int iHashCode4 = (iHashCode3 + (jediUnitEvent2 == null ? 0 : jediUnitEvent2.hashCode())) * 31;
        JediTripeEvent<Effect, String, Boolean> jediTripeEvent2 = this.launchChooseImageActivityEvent;
        int iHashCode5 = (iHashCode4 + (jediTripeEvent2 == null ? 0 : jediTripeEvent2.hashCode())) * 31;
        JediUnitEvent jediUnitEvent3 = this.launchSearchPanel;
        int iHashCode6 = (iHashCode5 + (jediUnitEvent3 == null ? 0 : jediUnitEvent3.hashCode())) * 31;
        JediBooleanEvent jediBooleanEvent = this.hidePanelEvent;
        int iHashCode7 = (iHashCode6 + (jediBooleanEvent == null ? 0 : jediBooleanEvent.hashCode())) * 31;
        JediUnitEvent jediUnitEvent4 = this.refreshCustomStickerEvent;
        return ((iHashCode7 + (jediUnitEvent4 != null ? jediUnitEvent4.hashCode() : 0)) * 31) + this.ui.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EditStickerPanelState(stickerViewVisibleEvent=");
        sb.append(this.stickerViewVisibleEvent);
        sb.append(", selectEffectEvent=");
        sb.append(this.selectEffectEvent);
        sb.append(", locationErrorEvent=");
        sb.append(this.locationErrorEvent);
        sb.append(", temperatureErrorEvent=");
        sb.append(this.temperatureErrorEvent);
        sb.append(", launchChooseImageActivityEvent=");
        sb.append(this.launchChooseImageActivityEvent);
        sb.append(", launchSearchPanel=");
        sb.append(this.launchSearchPanel);
        sb.append(", hidePanelEvent=");
        sb.append(this.hidePanelEvent);
        sb.append(", refreshCustomStickerEvent=");
        sb.append(this.refreshCustomStickerEvent);
        sb.append(", ui=");
        sb.append(this.ui);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final JediBooleanEvent getHidePanelEvent() {
        return this.hidePanelEvent;
    }

    public final JediTripeEvent<Effect, String, Boolean> getLaunchChooseImageActivityEvent() {
        return this.launchChooseImageActivityEvent;
    }

    public final JediUnitEvent getLaunchSearchPanel() {
        return this.launchSearchPanel;
    }

    public final JediUnitEvent getLocationErrorEvent() {
        return this.locationErrorEvent;
    }

    public final JediUnitEvent getRefreshCustomStickerEvent() {
        return this.refreshCustomStickerEvent;
    }

    public final JediTripeEvent<Effect, String, StickerMobParams> getSelectEffectEvent() {
        return this.selectEffectEvent;
    }

    public final JediPairEvent<Boolean, String> getStickerViewVisibleEvent() {
        return this.stickerViewVisibleEvent;
    }

    public final JediUnitEvent getTemperatureErrorEvent() {
        return this.temperatureErrorEvent;
    }

    @Override // com.bytedance.ui_component.UiState
    public UI getUi() {
        return this.ui;
    }

    public EditStickerPanelState() {
        this(null, null, null, null, null, null, null, null, new C693740R2z());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EditStickerPanelState(JediPairEvent<Boolean, String> jediPairEvent, JediTripeEvent<Effect, String, StickerMobParams> jediTripeEvent, JediUnitEvent jediUnitEvent, JediUnitEvent jediUnitEvent2, JediTripeEvent<Effect, String, Boolean> jediTripeEvent2, JediUnitEvent jediUnitEvent3, JediBooleanEvent jediBooleanEvent, JediUnitEvent jediUnitEvent4, UI ui) {
        super(ui);
        Intrinsics.checkNotNullParameter(ui, "ui");
        this.stickerViewVisibleEvent = jediPairEvent;
        this.selectEffectEvent = jediTripeEvent;
        this.locationErrorEvent = jediUnitEvent;
        this.temperatureErrorEvent = jediUnitEvent2;
        this.launchChooseImageActivityEvent = jediTripeEvent2;
        this.launchSearchPanel = jediUnitEvent3;
        this.hidePanelEvent = jediBooleanEvent;
        this.refreshCustomStickerEvent = jediUnitEvent4;
        this.ui = ui;
    }
}
