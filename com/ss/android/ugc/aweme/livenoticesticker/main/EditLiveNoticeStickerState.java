package com.ss.android.ugc.aweme.livenoticesticker.main;

import X.C693740R2z;
import com.bytedance.jedi.arch.JediUnitEvent;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ui_component.UI;
import com.bytedance.ui_component.UiState;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class EditLiveNoticeStickerState extends UiState {
    public final Boolean enableEdit;
    public final JediUnitEvent hideHelpBoxEvent;
    public final UI ui;
    public final float viewAlpha;

    public final EditLiveNoticeStickerState copy(JediUnitEvent jediUnitEvent, Boolean bool, float f, UI ui) {
        Intrinsics.checkNotNullParameter(ui, "ui");
        return new EditLiveNoticeStickerState(jediUnitEvent, bool, f, ui);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EditLiveNoticeStickerState)) {
            return false;
        }
        EditLiveNoticeStickerState editLiveNoticeStickerState = (EditLiveNoticeStickerState) obj;
        return Intrinsics.areEqual(this.hideHelpBoxEvent, editLiveNoticeStickerState.hideHelpBoxEvent) && Intrinsics.areEqual(this.enableEdit, editLiveNoticeStickerState.enableEdit) && Float.compare(this.viewAlpha, editLiveNoticeStickerState.viewAlpha) == 0 && Intrinsics.areEqual(this.ui, editLiveNoticeStickerState.ui);
    }

    public int hashCode() {
        JediUnitEvent jediUnitEvent = this.hideHelpBoxEvent;
        int iHashCode = (jediUnitEvent == null ? 0 : jediUnitEvent.hashCode()) * 31;
        Boolean bool = this.enableEdit;
        return ((((iHashCode + (bool != null ? bool.hashCode() : 0)) * 31) + Float.floatToIntBits(this.viewAlpha)) * 31) + this.ui.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EditLiveNoticeStickerState(hideHelpBoxEvent=");
        sb.append(this.hideHelpBoxEvent);
        sb.append(", enableEdit=");
        sb.append(this.enableEdit);
        sb.append(", viewAlpha=");
        sb.append(this.viewAlpha);
        sb.append(", ui=");
        sb.append(this.ui);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Boolean getEnableEdit() {
        return this.enableEdit;
    }

    public final JediUnitEvent getHideHelpBoxEvent() {
        return this.hideHelpBoxEvent;
    }

    @Override // com.bytedance.ui_component.UiState
    public UI getUi() {
        return this.ui;
    }

    public final float getViewAlpha() {
        return this.viewAlpha;
    }

    public EditLiveNoticeStickerState() {
        this(null, null, 1.0f, new C693740R2z());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EditLiveNoticeStickerState(JediUnitEvent jediUnitEvent, Boolean bool, float f, UI ui) {
        super(ui);
        Intrinsics.checkNotNullParameter(ui, "ui");
        this.hideHelpBoxEvent = jediUnitEvent;
        this.enableEdit = bool;
        this.viewAlpha = f;
        this.ui = ui;
    }
}
