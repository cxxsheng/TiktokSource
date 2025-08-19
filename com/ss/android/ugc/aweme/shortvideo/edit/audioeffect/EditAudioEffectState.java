package com.ss.android.ugc.aweme.shortvideo.edit.audioeffect;

import X.C693740R2z;
import com.bytedance.jedi.arch.JediUnitEvent;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ui_component.UI;
import com.bytedance.ui_component.UiState;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class EditAudioEffectState extends UiState {
    public final JediUnitEvent clearAudioEffect;
    public final UI ui;

    public final EditAudioEffectState copy(JediUnitEvent jediUnitEvent, UI ui) {
        Intrinsics.checkNotNullParameter(ui, "ui");
        return new EditAudioEffectState(jediUnitEvent, ui);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EditAudioEffectState)) {
            return false;
        }
        EditAudioEffectState editAudioEffectState = (EditAudioEffectState) obj;
        return Intrinsics.areEqual(this.clearAudioEffect, editAudioEffectState.clearAudioEffect) && Intrinsics.areEqual(this.ui, editAudioEffectState.ui);
    }

    public int hashCode() {
        JediUnitEvent jediUnitEvent = this.clearAudioEffect;
        return ((jediUnitEvent == null ? 0 : jediUnitEvent.hashCode()) * 31) + this.ui.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EditAudioEffectState(clearAudioEffect=");
        sb.append(this.clearAudioEffect);
        sb.append(", ui=");
        sb.append(this.ui);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final JediUnitEvent getClearAudioEffect() {
        return this.clearAudioEffect;
    }

    @Override // com.bytedance.ui_component.UiState
    public UI getUi() {
        return this.ui;
    }

    public EditAudioEffectState() {
        this(null, new C693740R2z());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EditAudioEffectState(JediUnitEvent jediUnitEvent, UI ui) {
        super(ui);
        Intrinsics.checkNotNullParameter(ui, "ui");
        this.clearAudioEffect = jediUnitEvent;
        this.ui = ui;
    }
}
