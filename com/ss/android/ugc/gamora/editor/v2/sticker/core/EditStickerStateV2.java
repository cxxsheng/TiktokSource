package com.ss.android.ugc.gamora.editor.v2.sticker.core;

import X.C693630R2o;
import X.C693740R2z;
import X.C737260SpF;
import X.C737280SpH;
import X.C737920SqJ;
import com.bytedance.jedi.arch.JediUnitEvent;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ui_component.UI;
import com.bytedance.ui_component.UiState;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class EditStickerStateV2 extends UiState {
    public final C693630R2o<Boolean> enableTimeLineForTemplate;
    public final JediUnitEvent onInit;
    public final C693630R2o<C737280SpH> onStickerChooseEvent;
    public final JediUnitEvent restoreSticker;
    public final C693630R2o<C737260SpF> showAdvEditorTextSticker;
    public final C693630R2o<C737920SqJ> showTextSticker;
    public final UI ui;

    public final EditStickerStateV2 copy(UI ui, JediUnitEvent jediUnitEvent, C693630R2o<C737280SpH> c693630R2o, C693630R2o<C737920SqJ> c693630R2o2, JediUnitEvent jediUnitEvent2, C693630R2o<C737260SpF> c693630R2o3, C693630R2o<Boolean> c693630R2o4) {
        Intrinsics.checkNotNullParameter(ui, "ui");
        return new EditStickerStateV2(ui, jediUnitEvent, c693630R2o, c693630R2o2, jediUnitEvent2, c693630R2o3, c693630R2o4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EditStickerStateV2)) {
            return false;
        }
        EditStickerStateV2 editStickerStateV2 = (EditStickerStateV2) obj;
        return Intrinsics.areEqual(this.ui, editStickerStateV2.ui) && Intrinsics.areEqual(this.onInit, editStickerStateV2.onInit) && Intrinsics.areEqual(this.onStickerChooseEvent, editStickerStateV2.onStickerChooseEvent) && Intrinsics.areEqual(this.showTextSticker, editStickerStateV2.showTextSticker) && Intrinsics.areEqual(this.restoreSticker, editStickerStateV2.restoreSticker) && Intrinsics.areEqual(this.showAdvEditorTextSticker, editStickerStateV2.showAdvEditorTextSticker) && Intrinsics.areEqual(this.enableTimeLineForTemplate, editStickerStateV2.enableTimeLineForTemplate);
    }

    public int hashCode() {
        int iHashCode = this.ui.hashCode() * 31;
        JediUnitEvent jediUnitEvent = this.onInit;
        int iHashCode2 = (iHashCode + (jediUnitEvent == null ? 0 : jediUnitEvent.hashCode())) * 31;
        C693630R2o<C737280SpH> c693630R2o = this.onStickerChooseEvent;
        int iHashCode3 = (iHashCode2 + (c693630R2o == null ? 0 : c693630R2o.hashCode())) * 31;
        C693630R2o<C737920SqJ> c693630R2o2 = this.showTextSticker;
        int iHashCode4 = (iHashCode3 + (c693630R2o2 == null ? 0 : c693630R2o2.hashCode())) * 31;
        JediUnitEvent jediUnitEvent2 = this.restoreSticker;
        int iHashCode5 = (iHashCode4 + (jediUnitEvent2 == null ? 0 : jediUnitEvent2.hashCode())) * 31;
        C693630R2o<C737260SpF> c693630R2o3 = this.showAdvEditorTextSticker;
        int iHashCode6 = (iHashCode5 + (c693630R2o3 == null ? 0 : c693630R2o3.hashCode())) * 31;
        C693630R2o<Boolean> c693630R2o4 = this.enableTimeLineForTemplate;
        return iHashCode6 + (c693630R2o4 != null ? c693630R2o4.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EditStickerStateV2(ui=");
        sb.append(this.ui);
        sb.append(", onInit=");
        sb.append(this.onInit);
        sb.append(", onStickerChooseEvent=");
        sb.append(this.onStickerChooseEvent);
        sb.append(", showTextSticker=");
        sb.append(this.showTextSticker);
        sb.append(", restoreSticker=");
        sb.append(this.restoreSticker);
        sb.append(", showAdvEditorTextSticker=");
        sb.append(this.showAdvEditorTextSticker);
        sb.append(", enableTimeLineForTemplate=");
        sb.append(this.enableTimeLineForTemplate);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C693630R2o<Boolean> getEnableTimeLineForTemplate() {
        return this.enableTimeLineForTemplate;
    }

    public final JediUnitEvent getOnInit() {
        return this.onInit;
    }

    public final C693630R2o<C737280SpH> getOnStickerChooseEvent() {
        return this.onStickerChooseEvent;
    }

    public final JediUnitEvent getRestoreSticker() {
        return this.restoreSticker;
    }

    public final C693630R2o<C737260SpF> getShowAdvEditorTextSticker() {
        return this.showAdvEditorTextSticker;
    }

    public final C693630R2o<C737920SqJ> getShowTextSticker() {
        return this.showTextSticker;
    }

    @Override // com.bytedance.ui_component.UiState
    public UI getUi() {
        return this.ui;
    }

    public EditStickerStateV2() {
        this(new C693740R2z(), null, null, null, null, null, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EditStickerStateV2(UI ui, JediUnitEvent jediUnitEvent, C693630R2o<C737280SpH> c693630R2o, C693630R2o<C737920SqJ> c693630R2o2, JediUnitEvent jediUnitEvent2, C693630R2o<C737260SpF> c693630R2o3, C693630R2o<Boolean> c693630R2o4) {
        super(ui);
        Intrinsics.checkNotNullParameter(ui, "ui");
        this.ui = ui;
        this.onInit = jediUnitEvent;
        this.onStickerChooseEvent = c693630R2o;
        this.showTextSticker = c693630R2o2;
        this.restoreSticker = jediUnitEvent2;
        this.showAdvEditorTextSticker = c693630R2o3;
        this.enableTimeLineForTemplate = c693630R2o4;
    }
}
